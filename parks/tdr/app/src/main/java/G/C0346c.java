package G;

import java.util.List;

/* JADX INFO: renamed from: G.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0346c extends W.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f1025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<I.f> f1026b;

    C0346c(N n5, List<I.f> list) {
        if (n5 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f1025a = n5;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f1026b = list;
    }

    @Override // G.W.b
    public List<I.f> a() {
        return this.f1026b;
    }

    @Override // G.W.b
    public N b() {
        return this.f1025a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W.b) {
            W.b bVar = (W.b) obj;
            if (this.f1025a.equals(bVar.b()) && this.f1026b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1026b.hashCode() ^ ((this.f1025a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f1025a + ", outConfigs=" + this.f1026b + "}";
    }
}
