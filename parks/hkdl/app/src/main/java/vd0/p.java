package vd0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class p extends Exception {
    protected static boolean a;
    protected static final StackTraceElement[] b;

    static {
        a = System.getProperty("surefire.test.class.path") != null;
        b = new StackTraceElement[0];
    }

    p() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    p(Throwable th) {
        super(th);
    }
}
