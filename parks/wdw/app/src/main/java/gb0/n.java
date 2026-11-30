package gb0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: classes30.dex */
public class n {
    public static final d m = new l(0.5f);
    e a;
    e b;
    e c;
    e d;
    d e;
    d f;
    d g;
    d h;
    g i;
    g j;
    g k;
    g l;

    public interface c {
        d a(d dVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i, int i2) {
        return c(context, i, i2, 0);
    }

    private static b c(Context context, int i, int i2, int i3) {
        return d(context, i, i2, new gb0.a(i3));
    }

    private static b d(Context context, int i, int i2, d dVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(qa0.m.ShapeAppearance);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(qa0.m.ShapeAppearance_cornerFamily, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(qa0.m.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(qa0.m.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(qa0.m.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(qa0.m.ShapeAppearance_cornerFamilyBottomLeft, i3);
            d dVarM = m(typedArrayObtainStyledAttributes, qa0.m.ShapeAppearance_cornerSize, dVar);
            d dVarM2 = m(typedArrayObtainStyledAttributes, qa0.m.ShapeAppearance_cornerSizeTopLeft, dVarM);
            d dVarM3 = m(typedArrayObtainStyledAttributes, qa0.m.ShapeAppearance_cornerSizeTopRight, dVarM);
            d dVarM4 = m(typedArrayObtainStyledAttributes, qa0.m.ShapeAppearance_cornerSizeBottomRight, dVarM);
            return new b().B(i4, dVarM2).F(i5, dVarM3).x(i6, dVarM4).t(i7, m(typedArrayObtainStyledAttributes, qa0.m.ShapeAppearance_cornerSizeBottomLeft, dVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i, int i2) {
        return f(context, attributeSet, i, i2, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        return g(context, attributeSet, i, i2, new gb0.a(i3));
    }

    public static b g(Context context, AttributeSet attributeSet, int i, int i2, d dVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qa0.m.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(qa0.m.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, dVar);
    }

    public static d m(TypedArray typedArray, int i, d dVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new gb0.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new l(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return dVar;
    }

    public g h() {
        return this.k;
    }

    public e i() {
        return this.d;
    }

    public d j() {
        return this.h;
    }

    public e k() {
        return this.c;
    }

    public d l() {
        return this.g;
    }

    public g n() {
        return this.l;
    }

    public g o() {
        return this.j;
    }

    public g p() {
        return this.i;
    }

    public e q() {
        return this.a;
    }

    public d r() {
        return this.e;
    }

    public e s() {
        return this.b;
    }

    public d t() {
        return this.f;
    }

    public String toString() {
        return "[" + r() + ", " + t() + ", " + l() + ", " + j() + "]";
    }

    public boolean u() {
        return (this.b instanceof m) && (this.a instanceof m) && (this.c instanceof m) && (this.d instanceof m);
    }

    public boolean v(RectF rectF) {
        boolean z = this.l.getClass().equals(g.class) && this.j.getClass().equals(g.class) && this.i.getClass().equals(g.class) && this.k.getClass().equals(g.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && u();
    }

    public b w() {
        return new b(this);
    }

    public n x(float f) {
        return w().o(f).m();
    }

    public n y(d dVar) {
        return w().p(dVar).m();
    }

    public n z(c cVar) {
        return w().E(cVar.a(r())).I(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }

    private n(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    public static final class b {
        private e a;
        private e b;
        private e c;
        private e d;
        private d e;
        private d f;
        private d g;
        private d h;
        private g i;
        private g j;
        private g k;
        private g l;

        public b() {
            this.a = j.b();
            this.b = j.b();
            this.c = j.b();
            this.d = j.b();
            this.e = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.f = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.g = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.h = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.i = j.c();
            this.j = j.c();
            this.k = j.c();
            this.l = j.c();
        }

        private static float n(e eVar) {
            if (eVar instanceof m) {
                return ((m) eVar).a;
            }
            if (eVar instanceof f) {
                return ((f) eVar).a;
            }
            return -1.0f;
        }

        public b A(d dVar) {
            this.g = dVar;
            return this;
        }

        public b B(int i, d dVar) {
            return C(j.a(i)).E(dVar);
        }

        public b C(e eVar) {
            this.a = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                D(fN);
            }
            return this;
        }

        public b D(float f) {
            this.e = new gb0.a(f);
            return this;
        }

        public b E(d dVar) {
            this.e = dVar;
            return this;
        }

        public b F(int i, d dVar) {
            return G(j.a(i)).I(dVar);
        }

        public b G(e eVar) {
            this.b = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                H(fN);
            }
            return this;
        }

        public b H(float f) {
            this.f = new gb0.a(f);
            return this;
        }

        public b I(d dVar) {
            this.f = dVar;
            return this;
        }

        public n m() {
            return new n(this);
        }

        public b o(float f) {
            return D(f).H(f).z(f).v(f);
        }

        public b p(d dVar) {
            return E(dVar).I(dVar).A(dVar).w(dVar);
        }

        public b q(int i, float f) {
            return r(j.a(i)).o(f);
        }

        public b r(e eVar) {
            return C(eVar).G(eVar).y(eVar).u(eVar);
        }

        public b s(g gVar) {
            this.k = gVar;
            return this;
        }

        public b t(int i, d dVar) {
            return u(j.a(i)).w(dVar);
        }

        public b u(e eVar) {
            this.d = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                v(fN);
            }
            return this;
        }

        public b v(float f) {
            this.h = new gb0.a(f);
            return this;
        }

        public b w(d dVar) {
            this.h = dVar;
            return this;
        }

        public b x(int i, d dVar) {
            return y(j.a(i)).A(dVar);
        }

        public b y(e eVar) {
            this.c = eVar;
            float fN = n(eVar);
            if (fN != -1.0f) {
                z(fN);
            }
            return this;
        }

        public b z(float f) {
            this.g = new gb0.a(f);
            return this;
        }

        public b(n nVar) {
            this.a = j.b();
            this.b = j.b();
            this.c = j.b();
            this.d = j.b();
            this.e = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.f = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.g = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.h = new gb0.a(BitmapDescriptorFactory.HUE_RED);
            this.i = j.c();
            this.j = j.c();
            this.k = j.c();
            this.l = j.c();
            this.a = nVar.a;
            this.b = nVar.b;
            this.c = nVar.c;
            this.d = nVar.d;
            this.e = nVar.e;
            this.f = nVar.f;
            this.g = nVar.g;
            this.h = nVar.h;
            this.i = nVar.i;
            this.j = nVar.j;
            this.k = nVar.k;
            this.l = nVar.l;
        }
    }

    public n() {
        this.a = j.b();
        this.b = j.b();
        this.c = j.b();
        this.d = j.b();
        this.e = new gb0.a(BitmapDescriptorFactory.HUE_RED);
        this.f = new gb0.a(BitmapDescriptorFactory.HUE_RED);
        this.g = new gb0.a(BitmapDescriptorFactory.HUE_RED);
        this.h = new gb0.a(BitmapDescriptorFactory.HUE_RED);
        this.i = j.c();
        this.j = j.c();
        this.k = j.c();
        this.l = j.c();
    }
}
