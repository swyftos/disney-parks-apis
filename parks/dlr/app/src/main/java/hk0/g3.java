package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g3 extends RuntimeException {
    public g3(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
