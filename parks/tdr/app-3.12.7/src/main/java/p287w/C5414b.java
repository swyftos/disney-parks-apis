package p287w;

import G.C0817u;
import android.util.Size;
import p261u.L;

/* JADX INFO: renamed from: w.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CaptureNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5414b extends C5432u.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f57825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f57827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f57828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L f57829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Size f57830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f57831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0817u<P> f57832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0817u<Z.b> f57833l;

    C5414b(Size size, int i10, int i11, boolean z10, L l10, Size size2, int i12, C0817u<P> c0817u, C0817u<Z.b> c0817u2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f57825d = size;
        this.f57826e = i10;
        this.f57827f = i11;
        this.f57828g = z10;
        this.f57829h = l10;
        this.f57830i = size2;
        this.f57831j = i12;
        if (c0817u == null) {
            throw new NullPointerException("Null requestEdge");
        }
        this.f57832k = c0817u;
        if (c0817u2 == null) {
            throw new NullPointerException("Null errorEdge");
        }
        this.f57833l = c0817u2;
    }

    @Override // p287w.C5432u.c
    C0817u<Z.b> b() {
        return this.f57833l;
    }

    @Override // p287w.C5432u.c
    L c() {
        return this.f57829h;
    }

    @Override // p287w.C5432u.c
    int d() {
        return this.f57826e;
    }

    @Override // p287w.C5432u.c
    int e() {
        return this.f57827f;
    }

    public boolean equals(Object obj) {
        L l10;
        Size size;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5432u.c) {
            C5432u.c cVar = (C5432u.c) obj;
            if (this.f57825d.equals(cVar.j()) && this.f57826e == cVar.d() && this.f57827f == cVar.e() && this.f57828g == cVar.l() && ((l10 = this.f57829h) != null ? l10.equals(cVar.c()) : cVar.c() == null) && ((size = this.f57830i) != null ? size.equals(cVar.g()) : cVar.g() == null) && this.f57831j == cVar.f() && this.f57832k.equals(cVar.i()) && this.f57833l.equals(cVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p287w.C5432u.c
    int f() {
        return this.f57831j;
    }

    @Override // p287w.C5432u.c
    Size g() {
        return this.f57830i;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f57825d.hashCode() ^ 1000003) * 1000003) ^ this.f57826e) * 1000003) ^ this.f57827f) * 1000003) ^ (this.f57828g ? 1231 : 1237)) * 1000003;
        L l10 = this.f57829h;
        int iHashCode2 = (iHashCode ^ (l10 == null ? 0 : l10.hashCode())) * 1000003;
        Size size = this.f57830i;
        return this.f57833l.hashCode() ^ ((((((iHashCode2 ^ (size != null ? size.hashCode() : 0)) * 1000003) ^ this.f57831j) * 1000003) ^ this.f57832k.hashCode()) * 1000003);
    }

    @Override // p287w.C5432u.c
    C0817u<P> i() {
        return this.f57832k;
    }

    @Override // p287w.C5432u.c
    Size j() {
        return this.f57825d;
    }

    @Override // p287w.C5432u.c
    boolean l() {
        return this.f57828g;
    }

    public String toString() {
        return "In{size=" + this.f57825d + ", inputFormat=" + this.f57826e + ", outputFormat=" + this.f57827f + ", virtualCamera=" + this.f57828g + ", imageReaderProxyProvider=" + this.f57829h + ", postviewSize=" + this.f57830i + ", postviewImageFormat=" + this.f57831j + ", requestEdge=" + this.f57832k + ", errorEdge=" + this.f57833l + "}";
    }
}
