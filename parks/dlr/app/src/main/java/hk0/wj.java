package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wj extends ip {
    public final String c;

    public wj(String str) {
        super(str == null ? "Empty message" : str, 0);
        this.c = str;
    }

    @Override // hk0.ip, java.lang.Throwable
    public final String getMessage() {
        return this.c;
    }
}
