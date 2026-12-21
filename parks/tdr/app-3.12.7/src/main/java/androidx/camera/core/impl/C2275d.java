package androidx.camera.core.impl;

import java.util.List;
import p261u.C5151x;

/* JADX INFO: renamed from: androidx.camera.core.impl.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2275d extends w.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeferrableSurface f16784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DeferrableSurface> f16785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f16787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f16788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C5151x f16789f;

    /* JADX INFO: renamed from: androidx.camera.core.impl.d$b */
    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    static final class b extends w.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeferrableSurface f16790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<DeferrableSurface> f16791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f16792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f16793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f16794e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C5151x f16795f;

        b() {
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f a() {
            String str = "";
            if (this.f16790a == null) {
                str = " surface";
            }
            if (this.f16791b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f16793d == null) {
                str = str + " mirrorMode";
            }
            if (this.f16794e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f16795f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new C2275d(this.f16790a, this.f16791b, this.f16792c, this.f16793d.intValue(), this.f16794e.intValue(), this.f16795f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a b(C5151x c5151x) {
            if (c5151x == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f16795f = c5151x;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a c(int i10) {
            this.f16793d = Integer.valueOf(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a d(String str) {
            this.f16792c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a e(List<DeferrableSurface> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f16791b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a f(int i10) {
            this.f16794e = Integer.valueOf(i10);
            return this;
        }

        public w.f.a g(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f16790a = deferrableSurface;
            return this;
        }
    }

    @Override // androidx.camera.core.impl.w.f
    public C5151x b() {
        return this.f16789f;
    }

    @Override // androidx.camera.core.impl.w.f
    public int c() {
        return this.f16787d;
    }

    @Override // androidx.camera.core.impl.w.f
    public String d() {
        return this.f16786c;
    }

    @Override // androidx.camera.core.impl.w.f
    public List<DeferrableSurface> e() {
        return this.f16785b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w.f) {
            w.f fVar = (w.f) obj;
            if (this.f16784a.equals(fVar.f()) && this.f16785b.equals(fVar.e()) && ((str = this.f16786c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f16787d == fVar.c() && this.f16788e == fVar.g() && this.f16789f.equals(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w.f
    public DeferrableSurface f() {
        return this.f16784a;
    }

    @Override // androidx.camera.core.impl.w.f
    public int g() {
        return this.f16788e;
    }

    public int hashCode() {
        int iHashCode = (((this.f16784a.hashCode() ^ 1000003) * 1000003) ^ this.f16785b.hashCode()) * 1000003;
        String str = this.f16786c;
        return this.f16789f.hashCode() ^ ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f16787d) * 1000003) ^ this.f16788e) * 1000003);
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f16784a + ", sharedSurfaces=" + this.f16785b + ", physicalCameraId=" + this.f16786c + ", mirrorMode=" + this.f16787d + ", surfaceGroupId=" + this.f16788e + ", dynamicRange=" + this.f16789f + "}";
    }

    private C2275d(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, String str, int i10, int i11, C5151x c5151x) {
        this.f16784a = deferrableSurface;
        this.f16785b = list;
        this.f16786c = str;
        this.f16787d = i10;
        this.f16788e = i11;
        this.f16789f = c5151x;
    }
}
