package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import p261u.C5151x;

/* JADX INFO: renamed from: androidx.camera.core.impl.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2276e extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f16796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5151x f16797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f16798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f16799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f16800f;

    /* JADX INFO: renamed from: androidx.camera.core.impl.e$b */
    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    static final class b extends x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f16801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C5151x f16802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Range<Integer> f16803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private k f16804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f16805e;

        @Override // androidx.camera.core.impl.x.a
        public x a() {
            String str = "";
            if (this.f16801a == null) {
                str = " resolution";
            }
            if (this.f16802b == null) {
                str = str + " dynamicRange";
            }
            if (this.f16803c == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f16805e == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new C2276e(this.f16801a, this.f16802b, this.f16803c, this.f16804d, this.f16805e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a b(C5151x c5151x) {
            if (c5151x == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f16802b = c5151x;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f16803c = range;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a d(k kVar) {
            this.f16804d = kVar;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f16801a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.x.a
        public x.a f(boolean z10) {
            this.f16805e = Boolean.valueOf(z10);
            return this;
        }

        b() {
        }

        private b(x xVar) {
            this.f16801a = xVar.e();
            this.f16802b = xVar.b();
            this.f16803c = xVar.c();
            this.f16804d = xVar.d();
            this.f16805e = Boolean.valueOf(xVar.f());
        }
    }

    @Override // androidx.camera.core.impl.x
    public C5151x b() {
        return this.f16797c;
    }

    @Override // androidx.camera.core.impl.x
    public Range<Integer> c() {
        return this.f16798d;
    }

    @Override // androidx.camera.core.impl.x
    public k d() {
        return this.f16799e;
    }

    @Override // androidx.camera.core.impl.x
    public Size e() {
        return this.f16796b;
    }

    public boolean equals(Object obj) {
        k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            if (this.f16796b.equals(xVar.e()) && this.f16797c.equals(xVar.b()) && this.f16798d.equals(xVar.c()) && ((kVar = this.f16799e) != null ? kVar.equals(xVar.d()) : xVar.d() == null) && this.f16800f == xVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.core.impl.x
    public boolean f() {
        return this.f16800f;
    }

    @Override // androidx.camera.core.impl.x
    public x.a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f16796b.hashCode() ^ 1000003) * 1000003) ^ this.f16797c.hashCode()) * 1000003) ^ this.f16798d.hashCode()) * 1000003;
        k kVar = this.f16799e;
        return (this.f16800f ? 1231 : 1237) ^ ((iHashCode ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f16796b + ", dynamicRange=" + this.f16797c + ", expectedFrameRateRange=" + this.f16798d + ", implementationOptions=" + this.f16799e + ", zslDisabled=" + this.f16800f + "}";
    }

    private C2276e(Size size, C5151x c5151x, Range<Integer> range, k kVar, boolean z10) {
        this.f16796b = size;
        this.f16797c = c5151x;
        this.f16798d = range;
        this.f16799e = kVar;
        this.f16800f = z10;
    }
}
