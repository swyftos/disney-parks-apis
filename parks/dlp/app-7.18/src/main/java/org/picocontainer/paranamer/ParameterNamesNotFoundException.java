package org.picocontainer.paranamer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class ParameterNamesNotFoundException extends RuntimeException {
    public static final String __PARANAMER_DATA = "v1.0 \n<init> java.lang.String message \n";
    private Exception cause;

    public ParameterNamesNotFoundException(String str, Exception exc) {
        super(str);
        this.cause = exc;
    }

    public ParameterNamesNotFoundException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
