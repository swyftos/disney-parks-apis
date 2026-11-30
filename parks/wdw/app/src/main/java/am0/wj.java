package am0;

/* JADX INFO: loaded from: classes31.dex */
public final class wj extends ip {
    public final String c;

    public wj(String str) {
        super(str == null ? "Empty message" : str, 0);
        this.c = str;
    }

    @Override // am0.ip, java.lang.Throwable
    public final String getMessage() {
        return this.c;
    }
}
