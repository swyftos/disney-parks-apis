package p287w;

import G.C0817u;

/* JADX INFO: renamed from: w.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_ProcessingNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5417e extends O.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0817u<O.b> f57844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0817u<O.b> f57845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f57846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57847d;

    C5417e(C0817u<O.b> c0817u, C0817u<O.b> c0817u2, int i10, int i11) {
        if (c0817u == null) {
            throw new NullPointerException("Null edge");
        }
        this.f57844a = c0817u;
        if (c0817u2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f57845b = c0817u2;
        this.f57846c = i10;
        this.f57847d = i11;
    }

    @Override // w.O.a
    C0817u<O.b> a() {
        return this.f57844a;
    }

    @Override // w.O.a
    int b() {
        return this.f57846c;
    }

    @Override // w.O.a
    int c() {
        return this.f57847d;
    }

    @Override // w.O.a
    C0817u<O.b> d() {
        return this.f57845b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O.a) {
            O.a aVar = (O.a) obj;
            if (this.f57844a.equals(aVar.a()) && this.f57845b.equals(aVar.d()) && this.f57846c == aVar.b() && this.f57847d == aVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57847d ^ ((((((this.f57844a.hashCode() ^ 1000003) * 1000003) ^ this.f57845b.hashCode()) * 1000003) ^ this.f57846c) * 1000003);
    }

    public String toString() {
        return "In{edge=" + this.f57844a + ", postviewEdge=" + this.f57845b + ", inputFormat=" + this.f57846c + ", outputFormat=" + this.f57847d + "}";
    }
}
