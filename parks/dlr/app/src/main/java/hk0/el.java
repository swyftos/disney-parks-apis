package hk0;

import android.media.MediaCodec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class el {
    public final kg a;
    public final int b;
    public final MediaCodec.BufferInfo c;
    public final long d;
    public final long e;

    public el(kg codec, int i, MediaCodec.BufferInfo info, long j, long j2) {
        Intrinsics.checkNotNullParameter(codec, "codec");
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = codec;
        this.b = i;
        this.c = info;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el)) {
            return false;
        }
        el elVar = (el) obj;
        return Intrinsics.areEqual(this.a, elVar.a) && this.b == elVar.b && Intrinsics.areEqual(this.c, elVar.c) && this.d == elVar.d && this.e == elVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ((Long.hashCode(this.d) + ((this.c.hashCode() + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EncodedOutput(codecIndex=" + this.b + ", info=" + ih.a(this.c) + ", originalPtsUs=" + this.d;
    }
}
