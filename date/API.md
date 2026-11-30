1. 일정 생성

- Method : POST
- URL : /dates
- 설명 : 새로운 일정을 추가한다.
- Request Body
  - Query Parameter : 없음
  - Content-Type: application/json
```json
{
  "title": "크리스마스",
  "content": "12/25",
  "name": "홍길동",
  "secret": "1234"
}
```
- Response
  - 상태 코드 : 201 Created
  - 응답 데이터 :
```json
{
  "id": 1,
  "title": "크리스마스",
  "content": "12/25",
  "name": "홍길동",
  "createdAt": "생성 날짜/시간",
  "modifiedAt": "수정 날짜/시간"
}
```

- 상태 코드 : 400 Bad Request
  - 잘못된 요청 데이터

2. 전체 일정 조회

- Method : GET
- URL : /dates
- 설명 : 등록된 데이터를 조회한다. 작성자명을 입력할 경우 작성자명을 기준으로 등록된 일정 목록을 조회한다.
- Request
  - Query Parameter : 선택적
    - String name
  - Content-Type : application/json

- Response(전체 조회)
  - 상태 코드 : 200 OK
```json
[
  {
    "id": 1,
    "title": "크리스마스",
    "content": "12/25",
    "name": "홍길동",
    "createdAt": "생성 날짜/시간",
    "modifiedAt": "수정 날짜/시간"
  },
  {
    "id": 2,
    "title": "송년회",
    "content": "12/31",
    "name": "김삿갓",
    "createdAt": "생성 날짜/시간",
    "modifiedAt": "수정 날짜/시간"
  }
]
  ```

- Response(적성자 기준으로 조회)
  - 예시 : dates?name=홍길동
  - 상태 코드 : 200 OK
```json
[
  {
    "id": 1,
    "title": "크리스마스",
    "content": "12/25",
    "name": "홍길동",
    "createdAt": "생성 날짜/시간",
    "modifiedAt": "수정 날짜/시간"
  }
]
```

- 상태 코드 : 400 Bad Request
  - 잘못된 요청 데이터
- 상태 코드 : 404 Not Found
  - 찾을 수 없음

3. 일정 단건 조회
- Method : GET
- URL : /dates/{dateId}
- 설명 : 등록된 데이터 중 Id를 기준으로 한 건을 조회한다.
- Request
  - Query Parameter : 없음
  - Content-Type : application/json
- Response
  - 상태 코드 : 200 OK
```json
{
  "id": 1,
  "title": "크리스마스",
  "content": "12/25",
  "name": "홍길동",
  "createdAt": "생성 날짜/시간",
  "modifiedAt": "수정 날짜/시간"
}
```

- 상태 코드 : 400 Bad Request
  - 잘못된 요청 형식
- 상태 코드 : 404 Not Found
  - 찾을 수 없음

4. 일정 수정
- Method : PUT
- URL : /dates/{dateId}
- 설명 : 등록된 데이터 중 Id를 기준으로 한 건을 조회하여 수정한다. 일정 제목, 작성자명만 수정할 수 있다.
- Request Body(일정 제목 수정)
  - Quesry Parameter : 없음
  - Content-Type : application/json
```json
{
  "title": "목포여행",
  "secret": "1234",
}
```
- Response
  - 상태 코드 : 200 OK
```json
{
  "id": 1,
  "title": "목포여행",
  "content": "12/25",
  "name": "홍길동",
  "createdAt": "생성 날짜/시간",
  "modifiedAt": "수정 날짜/시간"
}
```
- Request Body(작성자명 수정)
  - Query Parameter : 없음
  - Content-Type : application/json
```json
{
  "name": "다마고치",
  "secret": "1234",
}
```
- Response
  - 상태 코드 : 200 OK
```json
{
  "id": 1,
  "title": "크리스마스",
  "content": "12/25",
  "name": "다마고치",
  "createdAt": "생성 날짜/시간",
  "modifiedAt": "수정 날짜/시간"
}
```

- 상태 코드 : 400 Bad Request
  - 잘못된 요청 형식
- 상태 코드 : 403 접근 제한
- 상태 코드 : 404 Not Found
  - 찾을 수 없음

5. 일정 삭제
- Method : DELETE
- URL : /dates/{dateId}
- 설명 : 등록된 데이터 중 한 건을 조회하여 삭제한다.
- Request Body
  - QueryParameter : 없음
  - Content-Type : application/json
```json
{
  "secret": "1234"
}
```
- Response
  - 상태 코드 : 204 No Content
  - 상태 코드 : 403 접근 제한


