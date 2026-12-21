package G;

import java.util.List;

/* JADX INFO: renamed from: G.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceProcessorNode_In.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C0800c extends W.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f2166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<I.f> f2167b;

    C0800c(N n10, List<I.f> list) {
        if (n10 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f2166a = n10;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f2167b = list;
    }

    @Override // G.W.b
    public List<I.f> a() {
        return this.f2167b;
    }

    @Override // G.W.b
    public N b() {
        return this.f2166a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W.b) {
            W.b bVar = (W.b) obj;
            if (this.f2166a.equals(bVar.b()) && this.f2167b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f2167b.hashCode() ^ ((this.f2166a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f2166a + ", outConfigs=" + this.f2167b + "}";
    }
}
