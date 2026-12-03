package p033g1;

import N0.G;
import N0.m;
import N0.v;

/* JADX INFO: compiled from: AviStreamHeaderChunk.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17373f;

    private d(int i5, int i6, int i7, int i8, int i9, int i10) {
        this.f17368a = i5;
        this.f17369b = i6;
        this.f17370c = i7;
        this.f17371d = i8;
        this.f17372e = i9;
        this.f17373f = i10;
    }

    public static d c(v vVar) {
        int iU = vVar.u();
        vVar.V(12);
        int iU2 = vVar.u();
        int iU3 = vVar.u();
        int iU4 = vVar.u();
        vVar.V(4);
        int iU5 = vVar.u();
        int iU6 = vVar.u();
        vVar.V(8);
        return new d(iU, iU2, iU3, iU4, iU5, iU6);
    }

    public long a() {
        return G.U0(this.f17372e, ((long) this.f17370c) * 1000000, this.f17371d);
    }

    public int b() {
        int i5 = this.f17368a;
        if (i5 == 1935960438) {
            return 2;
        }
        if (i5 == 1935963489) {
            return 1;
        }
        if (i5 == 1937012852) {
            return 3;
        }
        m.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f17368a));
        return -1;
    }

    @Override // p033g1.a
    public int getType() {
        return 1752331379;
    }
}
