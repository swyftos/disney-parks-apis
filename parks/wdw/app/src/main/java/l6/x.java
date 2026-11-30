package l6;

/* JADX INFO: loaded from: classes13.dex */
public final class x extends RuntimeException {
    public final int a;

    public x(int i) {
        super(a(i));
        this.a = i;
    }

    private static String a(int i) {
        if (i == 1) {
            return "Player release timed out.";
        }
        if (i != 2) {
            return i != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
