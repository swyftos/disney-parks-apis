package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f6 {
    public final v a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public f6(v pcmBuffer, int i, long j) {
        Intrinsics.checkNotNullParameter(pcmBuffer, "pcmBuffer");
        this.a = pcmBuffer;
        this.b = 0;
        this.c = i;
        this.d = j;
        this.e = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return Intrinsics.areEqual(this.a, f6Var.a) && this.b == f6Var.b && this.c == f6Var.c && this.d == f6Var.d && this.e == f6Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((Long.hashCode(this.d) + ((Integer.hashCode(this.c) + ((Integer.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioData(pcmBuffer=" + this.a + ", offset=" + this.b + ", size=" + this.c + ", presentationTimeUs=" + this.d + ", flags=" + this.e + ')';
    }
}
