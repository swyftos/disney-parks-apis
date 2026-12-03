package androidx.camera.core.impl;

import java.util.List;
import p098u.C1402x;

/* JADX INFO: renamed from: androidx.camera.core.impl.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0802d extends w.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeferrableSurface f7432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DeferrableSurface> f7433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C1402x f7437f;

    /* JADX INFO: renamed from: androidx.camera.core.impl.d$b */
    /* JADX INFO: compiled from: AutoValue_SessionConfig_OutputConfig.java */
    static final class b extends w.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeferrableSurface f7438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<DeferrableSurface> f7439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f7440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f7441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f7442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C1402x f7443f;

        b() {
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f a() {
            String str = "";
            if (this.f7438a == null) {
                str = " surface";
            }
            if (this.f7439b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f7441d == null) {
                str = str + " mirrorMode";
            }
            if (this.f7442e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f7443f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new C0802d(this.f7438a, this.f7439b, this.f7440c, this.f7441d.intValue(), this.f7442e.intValue(), this.f7443f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a b(C1402x c1402x) {
            if (c1402x == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f7443f = c1402x;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a c(int i5) {
            this.f7441d = Integer.valueOf(i5);
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a d(String str) {
            this.f7440c = str;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a e(List<DeferrableSurface> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f7439b = list;
            return this;
        }

        @Override // androidx.camera.core.impl.w.f.a
        public w.f.a f(int i5) {
            this.f7442e = Integer.valueOf(i5);
            return this;
        }

        public w.f.a g(DeferrableSurface deferrableSurface) {
            if (deferrableSurface == null) {
                throw new NullPointerException("Null surface");
            }
            this.f7438a = deferrableSurface;
            return this;
        }
    }

    @Override // androidx.camera.core.impl.w.f
    public C1402x b() {
        return this.f7437f;
    }

    @Override // androidx.camera.core.impl.w.f
    public int c() {
        return this.f7435d;
    }

    @Override // androidx.camera.core.impl.w.f
    public String d() {
        return this.f7434c;
    }

    @Override // androidx.camera.core.impl.w.f
    public List<DeferrableSurface> e() {
        return this.f7433b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w.f) {
            w.f fVar = (w.f) obj;
            if (this.f7432a.equals(fVar.f()) && this.f7433b.equals(fVar.e()) && ((str = this.f7434c) != null ? str.equals(fVar.d()) : fVar.d() == null) && this.f7435d == fVar.c() && this.f7436e == fVar.g() && this.f7437f.equals(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.w.f
    public DeferrableSurface f() {
        return this.f7432a;
    }

    @Override // androidx.camera.core.impl.w.f
    public int g() {
        return this.f7436e;
    }

    public int hashCode() {
        int iHashCode = (((this.f7432a.hashCode() ^ 1000003) * 1000003) ^ this.f7433b.hashCode()) * 1000003;
        String str = this.f7434c;
        return this.f7437f.hashCode() ^ ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f7435d) * 1000003) ^ this.f7436e) * 1000003);
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f7432a + ", sharedSurfaces=" + this.f7433b + ", physicalCameraId=" + this.f7434c + ", mirrorMode=" + this.f7435d + ", surfaceGroupId=" + this.f7436e + ", dynamicRange=" + this.f7437f + "}";
    }

    private C0802d(DeferrableSurface deferrableSurface, List<DeferrableSurface> list, String str, int i5, int i6, C1402x c1402x) {
        this.f7432a = deferrableSurface;
        this.f7433b = list;
        this.f7434c = str;
        this.f7435d = i5;
        this.f7436e = i6;
        this.f7437f = c1402x;
    }
}
