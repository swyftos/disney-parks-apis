package p300x;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: x.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SurfaceSizeDefinition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5659g extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Size f59978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Size> f59979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Size f59980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size> f59981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Size f59982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<Integer, Size> f59983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Integer, Size> f59984g;

    C5659g(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f59978a = size;
        if (map == null) {
            throw new NullPointerException("Null s720pSizeMap");
        }
        this.f59979b = map;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f59980c = size2;
        if (map2 == null) {
            throw new NullPointerException("Null s1440pSizeMap");
        }
        this.f59981d = map2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f59982e = size3;
        if (map3 == null) {
            throw new NullPointerException("Null maximumSizeMap");
        }
        this.f59983f = map3;
        if (map4 == null) {
            throw new NullPointerException("Null ultraMaximumSizeMap");
        }
        this.f59984g = map4;
    }

    @Override // p300x.v0
    public Size b() {
        return this.f59978a;
    }

    @Override // p300x.v0
    public Map<Integer, Size> d() {
        return this.f59983f;
    }

    @Override // p300x.v0
    public Size e() {
        return this.f59980c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v0) {
            v0 v0Var = (v0) obj;
            if (this.f59978a.equals(v0Var.b()) && this.f59979b.equals(v0Var.j()) && this.f59980c.equals(v0Var.e()) && this.f59981d.equals(v0Var.h()) && this.f59982e.equals(v0Var.f()) && this.f59983f.equals(v0Var.d()) && this.f59984g.equals(v0Var.l())) {
                return true;
            }
        }
        return false;
    }

    @Override // p300x.v0
    public Size f() {
        return this.f59982e;
    }

    @Override // p300x.v0
    public Map<Integer, Size> h() {
        return this.f59981d;
    }

    public int hashCode() {
        return this.f59984g.hashCode() ^ ((((((((((((this.f59978a.hashCode() ^ 1000003) * 1000003) ^ this.f59979b.hashCode()) * 1000003) ^ this.f59980c.hashCode()) * 1000003) ^ this.f59981d.hashCode()) * 1000003) ^ this.f59982e.hashCode()) * 1000003) ^ this.f59983f.hashCode()) * 1000003);
    }

    @Override // p300x.v0
    public Map<Integer, Size> j() {
        return this.f59979b;
    }

    @Override // p300x.v0
    public Map<Integer, Size> l() {
        return this.f59984g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f59978a + ", s720pSizeMap=" + this.f59979b + ", previewSize=" + this.f59980c + ", s1440pSizeMap=" + this.f59981d + ", recordSize=" + this.f59982e + ", maximumSizeMap=" + this.f59983f + ", ultraMaximumSizeMap=" + this.f59984g + "}";
    }
}
