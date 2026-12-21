package com.couchbase.lite.internal.sockets;

import com.couchbase.lite.internal.utils.ClassUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CloseStatus {
    public final int code;
    public final int domain;
    public final String message;

    public CloseStatus(int i, String str) {
        this(0, i, str);
    }

    public CloseStatus(int i, int i2, String str) {
        this.domain = i;
        this.code = i2;
        this.message = str;
    }

    public String toString() {
        return "CloseStatus{" + this.domain + ":" + this.code + ", " + this.message + "}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseStatus)) {
            return false;
        }
        CloseStatus closeStatus = (CloseStatus) obj;
        return this.domain == closeStatus.domain && this.code == closeStatus.code && ClassUtils.isEqual(this.message, closeStatus.message);
    }

    public int hashCode() {
        return ClassUtils.hash(Integer.valueOf(this.domain), Integer.valueOf(this.code), this.message);
    }
}
