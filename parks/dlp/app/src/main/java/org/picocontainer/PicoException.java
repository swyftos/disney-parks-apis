package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public abstract class PicoException extends RuntimeException {
    protected PicoException() {
    }

    protected PicoException(String str) {
        super(str);
    }

    protected PicoException(Throwable th) {
        super(th);
    }

    protected PicoException(String str, Throwable th) {
        super(str, th);
    }
}
