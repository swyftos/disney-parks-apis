package dd;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class q {
    public static final q d = new q(true);
    private final boolean a;
    private final String b;
    private final a c;

    public enum a {
        UNKNOWN,
        CONDITION_FAILED,
        TYPE_MISMATCHED,
        MISSING_OPERATOR,
        INVALID_OPERAND
    }

    public q(a aVar, String str) {
        this.a = false;
        this.b = str;
        this.c = aVar;
    }

    public boolean a() {
        return this.a;
    }

    private q(boolean z) {
        this.a = z;
        this.b = null;
        this.c = null;
    }
}
