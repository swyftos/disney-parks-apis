package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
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
