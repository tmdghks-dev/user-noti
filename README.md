# user-noti

회원 가입(user-service) → RabbitMQ → 알림(notification-service)

## 실행

```bash
docker compose up -d
./gradlew :user-service:bootRun           # http://localhost:8080/graphql
./gradlew :notification-service:bootRun
./gradlew test
```

## 흐름

1. `createUser`로 가입하면 MongoDB에 저장
2. 저장이 성공한 뒤에 `user.created.v1`으로 메시지 발행
3. notification-service가 받아서 "이메일 발송 완료" 로그 출력

메시지는 버전이 바뀔 때를 대비해 `metadata`(eventId, version 등)와 `payload`(userId, name, email)로 나눴습니다.

## MQ 장애 대응 (설계)

지금은 저장 후 MQ가 죽어 있으면 메시지가 사라집니다. 아래처럼 하면 막을 수 있습니다.

- **Outbox**: 회원 저장할 때 보낼 메시지도 같은 트랜잭션으로 DB에 같이 저장하고, 스케줄러가 꺼내서 보냅니다. MQ가 죽어 있어도 DB에 남아 있다가 살아나면 다시 보냅니다. (MongoDB 트랜잭션은 Replica Set 필요)
- **Publisher Confirm**: 브로커가 받았다고 응답했을 때만 보낸 걸로 처리합니다.
- **durable / persistent**: RabbitMQ가 재시작돼도 큐와 메시지가 남게 합니다.
- **중복 방지**: 같은 메시지가 두 번 올 수 있어서 `eventId`로 이미 처리한 건 건너뜁니다.
- **DLQ**: 계속 실패하는 메시지는 DLQ로 보내서 따로 확인합니다.
