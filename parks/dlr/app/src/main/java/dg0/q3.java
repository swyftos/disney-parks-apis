package dg0;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public final class q3 extends Exception {
    public q3(Exception exc) {
        super(exc);
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return (IOException) super.getCause();
    }
}
