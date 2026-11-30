package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pn extends RuntimeException {
    public pn(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
