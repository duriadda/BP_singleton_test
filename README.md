# Singleton 패턴 구현

## 1. 언어 및 실행 환경

| 항목 | 내용 |
|------|------|
| 언어 | Java |
| JDK 버전 | Java 21 (`java version "21.0.12.1" 2026-08-18 LTS`) |
| OS | macOS |

## 2. 파일 구성

```
.
├── src/
│   ├── Singleton.java   # Singleton 클래스 구현
│   └── Main.java        # 동일 인스턴스 / 상태 공유 확인용 실행 코드
└── README.md
```

## 3. 실행 방법

프로젝트 루트에서 다음 명령을 실행한다.

```bash
javac -d out src/*.java
java -cp out Main
```

## 4. 구현 내용

- `private static Singleton instance` — 유일한 인스턴스를 보관하는 정적 필드
- `private Singleton()` — 생성자를 `private`으로 선언해 외부에서 `new Singleton()`을 호출할 수 없도록 제한
- `public static Singleton getInstance()` — `instance`가 `null`일 때만 객체를 생성하고, 이후에는 보관된 객체를 반환
- `counter`, `increment()`, `getCounter()` — 공유 상태 확인용 카운터
- `getCreationCount()` — 생성자가 실제로 호출된 횟수 (새 객체가 만들어지지 않았음을 확인하는 용도)

외부에서 생성자를 직접 호출하면 다음과 같이 컴파일 오류가 발생한다.

```
error: Singleton() has private access in Singleton
        Singleton s = new Singleton();
                      ^
```

## 5. 실행 결과

```
=== 1. Same instance check ===
first  identityHashCode : 2018699554
second identityHashCode : 2018699554
first == second         : true
constructor call count  : 1

=== 2. Shared state check ===
before - second.getCounter() : 0
first.increment() x 3
after  - first.getCounter()  : 3
after  - second.getCounter() : 3
shared state                 : true
```

- **동일 인스턴스 비교**: `getInstance()`를 두 번 호출해 `first`, `second`에 저장한 뒤 `==`로 참조를 비교한 결과 `true`이고, 두 변수의 `identityHashCode`도 같다. 생성자 호출 횟수도 1회이다.
- **상태 공유 확인**: `first`로 카운터를 3번 증가시킨 뒤 `second`로 읽어도 3이 출력된다.

## 6. 설명

인스턴스는 `Singleton` 클래스의 `private static` 필드인 `instance`에 보관되는데, static 필드는 객체가 아니라 클래스에 속하기 때문에 프로그램이 실행되는 동안 하나만 존재한다. `getInstance()`는 `instance`가 `null`인 최초 호출에서만 `new Singleton()`을 실행하고, 그 다음 호출부터는 이미 저장된 객체를 그대로 반환하므로 반복해서 요청해도 새 객체가 만들어지지 않는다. 또한 생성자가 `private`이라 클래스 외부에서는 `new`로 객체를 만들 방법 자체가 없다. 두 변수가 하나의 인스턴스를 공유한다는 근거는, Java의 `==`가 값이 아닌 참조(메모리상의 객체)를 비교하는데 `first == second`가 `true`로 나왔고 생성자 호출 횟수도 1회였다는 점이다. 실제로 `first`로 바꾼 카운터 값을 `second`로 읽었을 때 그대로 반영된 것도 두 변수가 같은 객체를 가리키기 때문이다.
