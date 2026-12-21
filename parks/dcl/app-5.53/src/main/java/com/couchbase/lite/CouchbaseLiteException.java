package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4;
import com.couchbase.lite.internal.core.CBLVersion;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CouchbaseLiteException extends Exception {
    private final int code;
    private final String domain;
    private final Map<String, Object> info;

    public static CouchbaseLiteException convertException(LiteCoreException liteCoreException) {
        if (liteCoreException == null) {
            return new CouchbaseLiteException("Unknown LiteCore exception");
        }
        return toCouchbaseLiteException(liteCoreException.domain, liteCoreException.code, null, liteCoreException);
    }

    public static CouchbaseLiteException convertException(LiteCoreException liteCoreException, String str) {
        if (liteCoreException == null) {
            return new CouchbaseLiteException(str);
        }
        return toCouchbaseLiteException(liteCoreException.domain, liteCoreException.code, str, liteCoreException);
    }

    public static CouchbaseLiteException toCouchbaseLiteException(int i, int i2, int i3) {
        if (i == 0 || i2 == 0) {
            return toCouchbaseLiteException(i, i2, null, null);
        }
        return toCouchbaseLiteException(i, i2, C4.getMessage(i, i2, i3), null);
    }

    public static CouchbaseLiteException toCouchbaseLiteException(int i, int i2, String str, Exception exc) {
        if (exc instanceof LiteCoreException) {
            com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Lite Core exception", exc);
        }
        String str2 = CBLError.Domain.CBLITE;
        switch (i) {
            case 1:
                break;
            case 2:
                str2 = CBLError.Domain.POSIX;
                break;
            case 3:
                str2 = CBLError.Domain.SQLITE;
                break;
            case 4:
                str2 = CBLError.Domain.FLEECE;
                break;
            case 5:
                i2 += 5000;
                break;
            case 6:
                i2 += CBLError.Code.HTTP_BASE;
                break;
            default:
                com.couchbase.lite.internal.logging.Log.w(LogDomain.DATABASE, "Unable to map C4Error(%d,%d) to an CouchbaseLiteException", Integer.valueOf(i), Integer.valueOf(i2));
                break;
        }
        return new CouchbaseLiteException(str, exc, str2, i2, null);
    }

    static boolean isConflict(CouchbaseLiteException couchbaseLiteException) {
        return couchbaseLiteException != null && CBLError.Domain.CBLITE.equals(couchbaseLiteException.getDomain()) && 8 == couchbaseLiteException.getCode();
    }

    static String getErrorMessage(String str, Exception exc) {
        if (str == null && exc != null) {
            str = exc.getMessage();
        }
        return com.couchbase.lite.internal.logging.Log.lookupStandardMessage(str);
    }

    public CouchbaseLiteException(String str) {
        this(str, null, null, 0, null);
    }

    @Deprecated
    public CouchbaseLiteException(Exception exc) {
        this(null, exc, null, 0, null);
    }

    public CouchbaseLiteException(String str, Exception exc) {
        this(str, exc, null, 0, null);
    }

    @Deprecated
    public CouchbaseLiteException(String str, int i) {
        this(null, null, str, i, null);
    }

    public CouchbaseLiteException(String str, String str2, int i) {
        this(str, null, str2, i, null);
    }

    @Deprecated
    public CouchbaseLiteException(String str, int i, Exception exc) {
        this(null, exc, str, i, null);
    }

    @Deprecated
    public CouchbaseLiteException(String str, int i, Map<String, Object> map) {
        this(null, null, str, i, map);
    }

    public CouchbaseLiteException(String str, Exception exc, String str2, int i) {
        this(str, exc, str2, i, null);
    }

    public CouchbaseLiteException(String str, Exception exc, String str2, int i, Map<String, Object> map) {
        super(getErrorMessage(str, exc), exc);
        this.domain = str2 == null ? CBLError.Domain.CBLITE : str2;
        this.code = i <= 0 ? 10 : i;
        this.info = map;
    }

    public String getDomain() {
        return this.domain;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, Object> getInfo() {
        return this.info;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + " (" + this.domain + ", " + this.code + ")  [" + CBLVersion.getVersionInfo() + "]";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CouchbaseLiteException{" + this.domain + ", " + this.code + ": " + super.getMessage();
    }

    public int hashCode() {
        return (this.domain.hashCode() * 37) + this.code;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouchbaseLiteException)) {
            return false;
        }
        CouchbaseLiteException couchbaseLiteException = (CouchbaseLiteException) obj;
        return this.code == couchbaseLiteException.code && this.domain.equals(couchbaseLiteException.domain);
    }
}
