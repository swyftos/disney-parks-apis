package androidx.test.uiautomator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum Direction {
    LEFT,
    RIGHT,
    UP,
    DOWN;

    private Direction mOpposite;

    static {
        Direction direction = LEFT;
        Direction direction2 = RIGHT;
        Direction direction3 = UP;
        Direction direction4 = DOWN;
        direction.mOpposite = direction2;
        direction2.mOpposite = direction;
        direction3.mOpposite = direction4;
        direction4.mOpposite = direction3;
    }

    public static Direction reverse(Direction direction) {
        return direction.mOpposite;
    }
}
