package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import p098u.C1402x;

/* JADX INFO: renamed from: androidx.camera.core.impl.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0803e extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f7444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1402x f7445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f7446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f7447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7448f;

    /* JADX INFO: renamed from: androidx.camera.core.impl.e$b */
    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    static final class b extends x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f7449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C1402x f7450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Range<Integer> f7451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private k f7452d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f7453e;

        @Override // androidx.camera.core.impl.x.a
        public x a() {
            String str = "";
            if (this.f7449a == null) {
                str = " resolution";
            }
            if (this.f7450b == null) {
                str = str + " dynamicRange";
            }
            if (this.f7451c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f7453e == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new C0803e(this.f7449a, this.f7450b, this.f7451c, this.f7452d, this.f7453e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a b(C1402x c1402x) {
            if (c1402x == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f7450b = c1402x;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f7451c = range;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a d(k kVar) {
            this.f7452d = kVar;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f7449a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a f(boolean z4) {
            this.f7453e = Boolean.valueOf(z4);
            return this;
        }

        b() {
        }

        private b(x xVar) {
            this.f7449a = xVar.e();
            this.f7450b = xVar.b();
            this.f7451c = xVar.c();
            this.f7452d = xVar.d();
            this.f7453e = Boolean.valueOf(xVar.f());
        }
    }

    @Override // androidx.camera.core.impl.x
    public C1402x b() {
        return this.f7445c;
    }

    @Override // androidx.camera.core.impl.x
    public Range<Integer> c() {
        return this.f7446d;
    }

    @Override // androidx.camera.core.impl.x
    public k d() {
        return this.f7447e;
    }

    @Override // androidx.camera.core.impl.x
    public Size e() {
        return this.f7444b;
    }

    public boolean equals(Object obj) {
        k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f7444b.equals(xVar.e()) && this.f7445c.equals(xVar.b()) && this.f7446d.equals(xVar.c()) && ((kVar = this.f7447e) != null ? kVar.equals(xVar.d()) : xVar.d() == null) && this.f7448f == xVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.x
    public boolean f() {
        return this.f7448f;
    }

    @Override // androidx.camera.core.impl.x
    public x.a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f7444b.hashCode() ^ 1000003) * 1000003) ^ this.f7445c.hashCode()) * 1000003) ^ this.f7446d.hashCode()) * 1000003;
        k kVar = this.f7447e;
        return (this.f7448f ? 1231 : 1237) ^ ((iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f7444b + ", dynamicRange=" + this.f7445c + ", expectedFrameRateRange=" + this.f7446d + ", implementationOptions=" + this.f7447e + ", zslDisabled=" + this.f7448f + "}";
    }

    private C0803e(Size size, C1402x c1402x, Range<Integer> range, k kVar, boolean z4) {
        this.f7444b = size;
        this.f7445c = c1402x;
        this.f7446d = range;
        this.f7447e = kVar;
        this.f7448f = z4;
    }
}
