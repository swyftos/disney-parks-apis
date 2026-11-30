package y7;

import e7.r0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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
        return "AtomSizeTooSmall{type=" + t0.A1(this.a) + ", size=" + this.b + ", minHeaderSize=" + this.c + "}";
    }
}
