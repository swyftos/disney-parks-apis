package co.ujet.android.common;

/* JADX INFO: loaded from: classes2.dex */
public class UjetException extends RuntimeException {
    public UjetException() {
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return getMessage();
    }

    public UjetException(String str) {
        super(str);
    }
}
