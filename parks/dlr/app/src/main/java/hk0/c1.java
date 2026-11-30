package hk0;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c1 {
    public final String a;
    public final jd b;
    public final int c;
    public final ByteBuffer d;
    public final int e;
    public final int f;

    public c1(String key, jd type, ByteBuffer buffer, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.a = key;
        this.b = type;
        this.c = 0;
        this.d = buffer;
        this.e = 0;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return Intrinsics.areEqual(this.a, c1Var.a) && this.b == c1Var.b && this.c == c1Var.c && Intrinsics.areEqual(this.d, c1Var.d) && this.e == c1Var.e && this.f == c1Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + ((Integer.hashCode(this.e) + ((this.d.hashCode() + ((Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "UserMetadata(key=" + this.a + ", type=" + this.b + ", local=" + this.c + ", buffer=" + this.d + ", offset=" + this.e + ", size=" + this.f + ')';
    }
}
