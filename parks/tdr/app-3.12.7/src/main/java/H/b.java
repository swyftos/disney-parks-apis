package H;

import G.N;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f2396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f2397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f2398c;

    b(N n10, N n11, List<d> list) {
        if (n10 == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f2396a = n10;
        if (n11 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f2397b = n11;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f2398c = list;
    }

    @Override // H.r.b
    public List<d> a() {
        return this.f2398c;
    }

    @Override // H.r.b
    public N b() {
        return this.f2396a;
    }

    @Override // H.r.b
    public N c() {
        return this.f2397b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r.b) {
            r.b bVar = (r.b) obj;
            if (this.f2396a.equals(bVar.b()) && this.f2397b.equals(bVar.c()) && this.f2398c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2398c.hashCode() ^ ((((this.f2396a.hashCode() ^ 1000003) * 1000003) ^ this.f2397b.hashCode()) * 1000003);
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f2396a + ", secondarySurfaceEdge=" + this.f2397b + ", outConfigs=" + this.f2398c + "}";
    }
}
