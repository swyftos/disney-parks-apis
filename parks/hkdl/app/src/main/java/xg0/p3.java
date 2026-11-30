package xg0;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class p3 extends Exception {
    public p3(Exception exc) {
        super(exc);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return (IOException) super.getCause();
    }
}
