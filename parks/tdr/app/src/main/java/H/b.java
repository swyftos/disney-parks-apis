package H;

import G.N;
import java.util.List;

/* JADX INFO: compiled from: AutoValue_DualSurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b extends r.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f1119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f1120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f1121c;

    b(N n5, N n6, List<d> list) {
        if (n5 == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f1119a = n5;
        if (n6 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f1120b = n6;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f1121c = list;
    }

    @Override // H.r.b
    public List<d> a() {
        return this.f1121c;
    }

    @Override // H.r.b
    public N b() {
        return this.f1119a;
    }

    @Override // H.r.b
    public N c() {
        return this.f1120b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r.b) {
            r.b bVar = (r.b) obj;
            if (this.f1119a.equals(bVar.b()) && this.f1120b.equals(bVar.c()) && this.f1121c.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1121c.hashCode() ^ ((((this.f1119a.hashCode() ^ 1000003) * 1000003) ^ this.f1120b.hashCode()) * 1000003);
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f1119a + ", secondarySurfaceEdge=" + this.f1120b + ", outConfigs=" + this.f1121c + "}";
    }
}
