package p108w;

import G.C0363u;
import android.util.Size;
import p098u.L;

/* JADX INFO: renamed from: w.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1406b extends C1424u.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f20510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f20513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L f20514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Size f20515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f20516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0363u<P> f20517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0363u<Z.b> f20518l;

    C1406b(Size size, int i5, int i6, boolean z4, L l5, Size size2, int i7, C0363u<P> c0363u, C0363u<Z.b> c0363u2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f20510d = size;
        this.f20511e = i5;
        this.f20512f = i6;
        this.f20513g = z4;
        this.f20514h = l5;
        this.f20515i = size2;
        this.f20516j = i7;
        if (c0363u == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f20517k = c0363u;
        if (c0363u2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f20518l = c0363u2;
    }

    @Override // p108w.C1424u.c
    C0363u<Z.b> b() {
        return this.f20518l;
    }

    @Override // p108w.C1424u.c
    L c() {
        return this.f20514h;
    }

    @Override // p108w.C1424u.c
    int d() {
        return this.f20511e;
    }

    @Override // p108w.C1424u.c
    int e() {
        return this.f20512f;
    }

    public boolean equals(Object obj) {
        L l5;
        Size size;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1424u.c) {
            C1424u.c cVar = (C1424u.c) obj;
            if (this.f20510d.equals(cVar.j()) && this.f20511e == cVar.d() && this.f20512f == cVar.e() && this.f20513g == cVar.l() && ((l5 = this.f20514h) != null ? l5.equals(cVar.c()) : cVar.c() == null) && ((size = this.f20515i) != null ? size.equals(cVar.g()) : cVar.g() == null) && this.f20516j == cVar.f() && this.f20517k.equals(cVar.i()) && this.f20518l.equals(cVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p108w.C1424u.c
    int f() {
        return this.f20516j;
    }

    @Override // p108w.C1424u.c
    Size g() {
        return this.f20515i;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f20510d.hashCode() ^ 1000003) * 1000003) ^ this.f20511e) * 1000003) ^ this.f20512f) * 1000003) ^ (this.f20513g ? 1231 : 1237)) * 1000003;
        L l5 = this.f20514h;
        int iHashCode2 = (iHashCode ^ (l5 == null ? 0 : l5.hashCode())) * 1000003;
        Size size = this.f20515i;
        return this.f20518l.hashCode() ^ ((((((iHashCode2 ^ (size != null ? size.hashCode() : 0)) * 1000003) ^ this.f20516j) * 1000003) ^ this.f20517k.hashCode()) * 1000003);
    }

    @Override // p108w.C1424u.c
    C0363u<P> i() {
        return this.f20517k;
    }

    @Override // p108w.C1424u.c
    Size j() {
        return this.f20510d;
    }

    @Override // p108w.C1424u.c
    boolean l() {
        return this.f20513g;
    }

    public String toString() {
        return "In{size=" + this.f20510d + ", inputFormat=" + this.f20511e + ", outputFormat=" + this.f20512f + ", virtualCamera=" + this.f20513g + ", imageReaderProxyProvider=" + this.f20514h + ", postviewSize=" + this.f20515i + ", postviewImageFormat=" + this.f20516j + ", requestEdge=" + this.f20517k + ", errorEdge=" + this.f20518l + "}";
    }
}
