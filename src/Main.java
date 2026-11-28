/**
 * Singleton 동작 확인용 실행 코드.
 */
public class Main {
    public static void main(String[] args) {
        // Singleton s = new Singleton();  // 컴파일 오류: Singleton() has private access in Singleton

        // 인스턴스를 두 번 요청하여 서로 다른 변수에 저장
        Singleton first = Singleton.getInstance();
        Singleton second = Singleton.getInstance();

        // 1. 동일 인스턴스 확인 (참조 비교)
        System.out.println("=== 1. Same instance check ===");
        System.out.println("first  identityHashCode : " + System.identityHashCode(first));
        System.out.println("second identityHashCode : " + System.identityHashCode(second));
        System.out.println("first == second         : " + (first == second));
        System.out.println("constructor call count  : " + Singleton.getCreationCount());

        // 2. 상태 공유 확인: first로 값을 바꾸고 second로 읽는다
        System.out.println();
        System.out.println("=== 2. Shared state check ===");
        System.out.println("before - second.getCounter() : " + second.getCounter());
        first.increment();
        first.increment();
        first.increment();
        System.out.println("first.increment() x 3");
        System.out.println("after  - first.getCounter()  : " + first.getCounter());
        System.out.println("after  - second.getCounter() : " + second.getCounter());
        System.out.println("shared state                 : " + (second.getCounter() == 3));
    }
}
