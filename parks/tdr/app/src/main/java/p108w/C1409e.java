package p108w;

import G.C0363u;

/* JADX INFO: renamed from: w.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1409e extends O.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0363u<O.b> f20529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0363u<O.b> f20530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20532d;

    C1409e(C0363u<O.b> c0363u, C0363u<O.b> c0363u2, int i5, int i6) {
        if (c0363u == null) {
            throw new NullPointerException("Null edge");
        }
        this.f20529a = c0363u;
        if (c0363u2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f20530b = c0363u2;
        this.f20531c = i5;
        this.f20532d = i6;
    }

    @Override // w.O.a
    C0363u<O.b> a() {
        return this.f20529a;
    }

    @Override // w.O.a
    int b() {
        return this.f20531c;
    }

    @Override // w.O.a
    int c() {
        return this.f20532d;
    }

    @Override // w.O.a
    C0363u<O.b> d() {
        return this.f20530b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O.a) {
            O.a aVar = (O.a) obj;
            if (this.f20529a.equals(aVar.a()) && this.f20530b.equals(aVar.d()) && this.f20531c == aVar.b() && this.f20532d == aVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20532d ^ ((((((this.f20529a.hashCode() ^ 1000003) * 1000003) ^ this.f20530b.hashCode()) * 1000003) ^ this.f20531c) * 1000003);
    }

    public String toString() {
        return "In{edge=" + this.f20529a + ", postviewEdge=" + this.f20530b + ", inputFormat=" + this.f20531c + ", outputFormat=" + this.f20532d + "}";
    }
}
