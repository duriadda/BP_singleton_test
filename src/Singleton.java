/**
 * Singleton 패턴 구현 클래스.
 * 프로그램 전체에서 단 하나의 인스턴스만 존재하도록 보장한다.
 * (과제 기준: 단일 프로세스·단일 스레드 환경)
 */
public class Singleton {

    // 유일한 인스턴스를 보관하는 정적(static) 필드 — 클래스 자체에 속하므로 프로그램 실행 동안 유지된다
    private static Singleton instance;

    // 생성자가 실제로 몇 번 호출되었는지 기록 (새 객체가 만들어지지 않음을 확인하기 위한 용도)
    private static int creationCount = 0;

    // 공유 상태: 간단한 카운터
    private int counter = 0;

    // private 생성자 — 클래스 외부에서 new Singleton()으로 임의 생성하는 것을 컴파일 단계에서 막는다
    private Singleton() {
        creationCount++;
    }

    /**
     * 인스턴스를 반환한다.
     * 처음 호출될 때만 객체를 생성하고(지연 초기화), 이후에는 보관해 둔 같은 객체를 돌려준다.
     */
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    // 카운터 값을 1 증가시킨다
    public void increment() {
        counter++;
    }

    // 현재 카운터 값을 반환한다
    public int getCounter() {
        return counter;
    }

    // 생성자 호출 횟수를 반환한다
    public static int getCreationCount() {
        return creationCount;
    }
}
