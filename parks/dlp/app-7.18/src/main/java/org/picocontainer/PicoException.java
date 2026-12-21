package org.picocontainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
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
