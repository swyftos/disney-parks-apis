package d8;

import h6.q0;
import j7.r0;

/* JADX INFO: loaded from: classes13.dex */
public final class a implements r0 {
    public final int a;
    public final long b;
    public final int c;

    public a(int i, long j, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }

    public String toString() {
        return "AtomSizeTooSmall{type=" + q0.w1(this.a) + ", size=" + this.b + ", minHeaderSize=" + this.c + "}";
    }
}
