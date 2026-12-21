package com.couchbase.lite.internal.sockets;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CBLSocketException extends RuntimeException {
    private final int code;
    private final int domain;

    public CBLSocketException(int i, int i2, String str) {
        this(i, i2, str, null);
    }

    public CBLSocketException(int i, int i2, String str, Throwable th) {
        super(str, th);
        this.domain = i;
        this.code = i2;
    }

    public int getDomain() {
        return this.domain;
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "[" + this.domain + ", " + this.code + "]: " + super.toString();
    }
}
