package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fi {
    public final c8 a;
    public final int b;
    public final String c;
    public final Object d;
    public final byte[] e;
    public final String f;

    public fi(c8 c8Var, int i, String str, Map map, byte[] bArr, String str2) {
        this.a = c8Var;
        this.b = i;
        this.c = str;
        this.d = map;
        this.e = bArr;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fi.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.websocket.WebSocketHandler.Response");
        fi fiVar = (fi) obj;
        return this.a.equals(fiVar.a) && this.b == fiVar.b && this.c.equals(fiVar.c) && this.d.equals(fiVar.d) && Arrays.equals(this.e, fiVar.e) && this.f.equals(fiVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((Arrays.hashCode(this.e) + ((this.d.hashCode() + c21.a(this.c, ((this.a.hashCode() * 31) + this.b) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Response(status=");
        sb.append(this.b);
        sb.append(", metadata=");
        sb.append(this.d);
        sb.append(", data=byte[");
        byte[] bArr = this.e;
        sb.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb.append("])");
        return sb.toString();
    }
}
