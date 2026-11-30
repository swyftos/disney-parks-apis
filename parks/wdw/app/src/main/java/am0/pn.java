package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class pn extends RuntimeException {
    public pn(String str, Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }
}
