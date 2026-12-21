package p189o5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p189o5.c f49385m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f49386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f49387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f49388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f49389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    p189o5.c f49390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    p189o5.c f49391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    p189o5.c f49392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    p189o5.c f49393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f49394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f49395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f49396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f49397l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public interface c {
        p189o5.c a(p189o5.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new p189o5.a(i12));
    }

    private static b d(Context context, int i10, int i11, p189o5.c cVar) {
        if (i11 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
            i10 = i11;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.ShapeAppearance);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamily, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopLeft, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyTopRight, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomRight, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.ShapeAppearance_cornerFamilyBottomLeft, i12);
            p189o5.c cVarM = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSize, cVar);
            p189o5.c cVarM2 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopLeft, cVarM);
            p189o5.c cVarM3 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeTopRight, cVarM);
            p189o5.c cVarM4 = m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomRight, cVarM);
            return new b().y(i13, cVarM2).C(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, R$styleable.ShapeAppearance_cornerSizeBottomLeft, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new p189o5.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, p189o5.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static p189o5.c m(TypedArray typedArray, int i10, p189o5.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new p189o5.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public f h() {
        return this.f49396k;
    }

    public d i() {
        return this.f49389d;
    }

    public p189o5.c j() {
        return this.f49393h;
    }

    public d k() {
        return this.f49388c;
    }

    public p189o5.c l() {
        return this.f49392g;
    }

    public f n() {
        return this.f49397l;
    }

    public f o() {
        return this.f49395j;
    }

    public f p() {
        return this.f49394i;
    }

    public d q() {
        return this.f49386a;
    }

    public p189o5.c r() {
        return this.f49390e;
    }

    public d s() {
        return this.f49387b;
    }

    public p189o5.c t() {
        return this.f49391f;
    }

    public boolean u(RectF rectF) {
        boolean z10 = this.f49397l.getClass().equals(f.class) && this.f49395j.getClass().equals(f.class) && this.f49394i.getClass().equals(f.class) && this.f49396k.getClass().equals(f.class);
        float fA = this.f49390e.a(rectF);
        return z10 && ((this.f49391f.a(rectF) > fA ? 1 : (this.f49391f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f49393h.a(rectF) > fA ? 1 : (this.f49393h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f49392g.a(rectF) > fA ? 1 : (this.f49392g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f49387b instanceof j) && (this.f49386a instanceof j) && (this.f49388c instanceof j) && (this.f49389d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(p189o5.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f49386a = bVar.f49398a;
        this.f49387b = bVar.f49399b;
        this.f49388c = bVar.f49400c;
        this.f49389d = bVar.f49401d;
        this.f49390e = bVar.f49402e;
        this.f49391f = bVar.f49403f;
        this.f49392g = bVar.f49404g;
        this.f49393h = bVar.f49405h;
        this.f49394i = bVar.f49406i;
        this.f49395j = bVar.f49407j;
        this.f49396k = bVar.f49408k;
        this.f49397l = bVar.f49409l;
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f49398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f49399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f49400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f49401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p189o5.c f49402e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private p189o5.c f49403f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p189o5.c f49404g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private p189o5.c f49405h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f49406i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f49407j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f49408k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f49409l;

        public b() {
            this.f49398a = h.b();
            this.f49399b = h.b();
            this.f49400c = h.b();
            this.f49401d = h.b();
            this.f49402e = new p189o5.a(0.0f);
            this.f49403f = new p189o5.a(0.0f);
            this.f49404g = new p189o5.a(0.0f);
            this.f49405h = new p189o5.a(0.0f);
            this.f49406i = h.c();
            this.f49407j = h.c();
            this.f49408k = h.c();
            this.f49409l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f49384a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f49332a;
            }
            return -1.0f;
        }

        public b A(float f10) {
            this.f49402e = new p189o5.a(f10);
            return this;
        }

        public b B(p189o5.c cVar) {
            this.f49402e = cVar;
            return this;
        }

        public b C(int i10, p189o5.c cVar) {
            return D(h.a(i10)).F(cVar);
        }

        public b D(d dVar) {
            this.f49399b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f10) {
            this.f49403f = new p189o5.a(f10);
            return this;
        }

        public b F(p189o5.c cVar) {
            this.f49403f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return A(f10).E(f10).w(f10).s(f10);
        }

        public b p(p189o5.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, p189o5.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f49401d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f10) {
            this.f49405h = new p189o5.a(f10);
            return this;
        }

        public b t(p189o5.c cVar) {
            this.f49405h = cVar;
            return this;
        }

        public b u(int i10, p189o5.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f49400c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f10) {
            this.f49404g = new p189o5.a(f10);
            return this;
        }

        public b x(p189o5.c cVar) {
            this.f49404g = cVar;
            return this;
        }

        public b y(int i10, p189o5.c cVar) {
            return z(h.a(i10)).B(cVar);
        }

        public b z(d dVar) {
            this.f49398a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                A(fN);
            }
            return this;
        }

        public b(k kVar) {
            this.f49398a = h.b();
            this.f49399b = h.b();
            this.f49400c = h.b();
            this.f49401d = h.b();
            this.f49402e = new p189o5.a(0.0f);
            this.f49403f = new p189o5.a(0.0f);
            this.f49404g = new p189o5.a(0.0f);
            this.f49405h = new p189o5.a(0.0f);
            this.f49406i = h.c();
            this.f49407j = h.c();
            this.f49408k = h.c();
            this.f49409l = h.c();
            this.f49398a = kVar.f49386a;
            this.f49399b = kVar.f49387b;
            this.f49400c = kVar.f49388c;
            this.f49401d = kVar.f49389d;
            this.f49402e = kVar.f49390e;
            this.f49403f = kVar.f49391f;
            this.f49404g = kVar.f49392g;
            this.f49405h = kVar.f49393h;
            this.f49406i = kVar.f49394i;
            this.f49407j = kVar.f49395j;
            this.f49408k = kVar.f49396k;
            this.f49409l = kVar.f49397l;
        }
    }

    public k() {
        this.f49386a = h.b();
        this.f49387b = h.b();
        this.f49388c = h.b();
        this.f49389d = h.b();
        this.f49390e = new p189o5.a(0.0f);
        this.f49391f = new p189o5.a(0.0f);
        this.f49392g = new p189o5.a(0.0f);
        this.f49393h = new p189o5.a(0.0f);
        this.f49394i = h.c();
        this.f49395j = h.c();
        this.f49396k = h.c();
        this.f49397l = h.c();
    }
}
