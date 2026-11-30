package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jt2 implements Comparable {
    public final Runnable a;
    public final long b;
    public final int c;
    public volatile boolean d;

    public jt2(Runnable runnable, Long l, int i) {
        this.a = runnable;
        this.b = l.longValue();
        this.c = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        jt2 jt2Var = (jt2) obj;
        int iCompare = Long.compare(this.b, jt2Var.b);
        return iCompare == 0 ? Integer.compare(this.c, jt2Var.c) : iCompare;
    }
}
