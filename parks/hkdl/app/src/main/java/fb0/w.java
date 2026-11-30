package fb0;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class w extends RuntimeException {
    public w(String str) {
        super(str);
    }

    public w(String str, Throwable th) {
        super("Failed to initialize FileStorage", th);
    }
}
