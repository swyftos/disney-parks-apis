package am0;

/* JADX INFO: loaded from: classes31.dex */
public enum so {
    HIGH("(HIGH)"),
    DEFAULT("(DEFAULT)"),
    LOW("(LOW)");

    private final String traceTag;

    so(String str) {
        this.traceTag = str;
    }

    public final String a() {
        return this.traceTag;
    }
}
