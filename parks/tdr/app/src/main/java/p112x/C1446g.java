package p112x;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: x.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1446g extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f21183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Size> f21184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f21185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size> f21186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f21187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, Size> f21188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Size> f21189g;

    C1446g(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f21183a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f21184b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f21185c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f21186d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f21187e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f21188f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f21189g = map4;
    }

    @Override // p112x.v0
    public Size b() {
        return this.f21183a;
    }

    @Override // p112x.v0
    public Map<Integer, Size> d() {
        return this.f21188f;
    }

    @Override // p112x.v0
    public Size e() {
        return this.f21185c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f21183a.equals(v0Var.b()) && this.f21184b.equals(v0Var.j()) && this.f21185c.equals(v0Var.e()) && this.f21186d.equals(v0Var.h()) && this.f21187e.equals(v0Var.f()) && this.f21188f.equals(v0Var.d()) && this.f21189g.equals(v0Var.l())) {
                return true;
            }
        }
        return false;
    }

    @Override // p112x.v0
    public Size f() {
        return this.f21187e;
    }

    @Override // p112x.v0
    public Map<Integer, Size> h() {
        return this.f21186d;
    }

    public int hashCode() {
        return this.f21189g.hashCode() ^ ((((((((((((this.f21183a.hashCode() ^ 1000003) * 1000003) ^ this.f21184b.hashCode()) * 1000003) ^ this.f21185c.hashCode()) * 1000003) ^ this.f21186d.hashCode()) * 1000003) ^ this.f21187e.hashCode()) * 1000003) ^ this.f21188f.hashCode()) * 1000003);
    }

    @Override // p112x.v0
    public Map<Integer, Size> j() {
        return this.f21184b;
    }

    @Override // p112x.v0
    public Map<Integer, Size> l() {
        return this.f21189g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f21183a + ", s720pSizeMap=" + this.f21184b + ", previewSize=" + this.f21185c + ", s1440pSizeMap=" + this.f21186d + ", recordSize=" + this.f21187e + ", maximumSizeMap=" + this.f21188f + ", ultraMaximumSizeMap=" + this.f21189g + "}";
    }
}
