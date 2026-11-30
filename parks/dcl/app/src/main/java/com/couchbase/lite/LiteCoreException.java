package com.couchbase.lite;

/* JADX INFO: loaded from: classes3.dex */
public class LiteCoreException extends Exception {
    public final int code;
    public final int domain;

    public static void throwException(int i, int i2, String str) throws LiteCoreException {
        throw new LiteCoreException(i, i2, str);
    }

    public LiteCoreException(int i, int i2, String str) {
        super(str);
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
    public String getMessage() {
        return super.getMessage() + " [" + this.domain + ", " + this.code + "]";
    }
}
