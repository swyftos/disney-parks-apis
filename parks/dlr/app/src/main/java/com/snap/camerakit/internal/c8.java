package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c8 {
    public final String a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final String e;
    public final Map f;
    public final boolean g;

    public c8(String str, String str2, String str3, byte[] bArr, String str4, Map map, boolean z) {
        vc0.j(str, "id");
        vc0.j(str2, "lensId");
        vc0.j(map, "metadata");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = bArr;
        this.e = str4;
        this.f = map;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c8.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        vc0.g(obj, "null cannot be cast to non-null type com.snap.camerakit.lenses.websocket.WebSocketHandler.Request");
        c8 c8Var = (c8) obj;
        return Objects.equals(this.a, c8Var.a) && Objects.equals(this.b, c8Var.b) && Objects.equals(this.c, c8Var.c) && Objects.equals(this.f, c8Var.f) && Arrays.equals(this.d, c8Var.d) && Objects.equals(this.e, c8Var.e) && Boolean.valueOf(this.g).equals(Boolean.valueOf(c8Var.g));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + c21.a(this.e, (Arrays.hashCode(this.d) + ((this.f.hashCode() + c21.a(this.c, c21.a(this.b, this.a.hashCode() * 31, 31), 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(url='");
        sb.append(this.c);
        sb.append("', metadata=");
        sb.append(this.f);
        sb.append(", data=byte[");
        byte[] bArr = this.d;
        sb.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb.append("])");
        return sb.toString();
    }
}
