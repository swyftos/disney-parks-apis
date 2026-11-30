package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.view.r0;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f1816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f0 f1817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f0 f1818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f0 f1819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f0 f1820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f0 f1821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f0 f1822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f1823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1824j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1825k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1827m;

    class a extends l4.h.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1830c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1828a = i6;
            this.f1829b = i7;
            this.f1830c = weakReference;
        }

        @Override // l4.h.c
        public void f(int i6) {
        }

        @Override // l4.h.c
        public void g(Typeface typeface) {
            int i6 = this.f1828a;
            if (i6 != -1) {
                typeface = e.a(typeface, i6, (this.f1829b & 2) != 0);
            }
            o.this.n(this.f1830c, typeface);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f1832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1834c;

        b(TextView textView, Typeface typeface, int i6) {
            this.f1832a = textView;
            this.f1833b = typeface;
            this.f1834c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1832a.setTypeface(this.f1833b, this.f1834c);
        }
    }

    static class c {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    static class d {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i6, int i7, int i8, int i9) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i6, i7, i8, i9);
        }

        static void c(TextView textView, int[] iArr, int i6) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i6);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    static class e {
        static Typeface a(Typeface typeface, int i6, boolean z5) {
            return Typeface.create(typeface, i6, z5);
        }
    }

    o(TextView textView) {
        this.f1815a = textView;
        this.f1823i = new p(textView);
    }

    private void B(int i6, float f6) {
        this.f1823i.t(i6, f6);
    }

    private void C(Context context, h0 h0Var) {
        String strO;
        this.f1824j = h0Var.k(i.j.V2, this.f1824j);
        int iK = h0Var.k(i.j.f12310e3, -1);
        this.f1825k = iK;
        if (iK != -1) {
            this.f1824j &= 2;
        }
        if (!h0Var.s(i.j.f12305d3) && !h0Var.s(i.j.f12315f3)) {
            if (h0Var.s(i.j.U2)) {
                this.f1827m = false;
                int iK2 = h0Var.k(i.j.U2, 1);
                if (iK2 == 1) {
                    this.f1826l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f1826l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f1826l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1826l = null;
        int i6 = h0Var.s(i.j.f12315f3) ? i.j.f12315f3 : i.j.f12305d3;
        int i7 = this.f1825k;
        int i8 = this.f1824j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = h0Var.j(i6, this.f1824j, new a(i7, i8, new WeakReference(this.f1815a)));
                if (typefaceJ != null) {
                    if (this.f1825k != -1) {
                        this.f1826l = e.a(Typeface.create(typefaceJ, 0), this.f1825k, (this.f1824j & 2) != 0);
                    } else {
                        this.f1826l = typefaceJ;
                    }
                }
                this.f1827m = this.f1826l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1826l != null || (strO = h0Var.o(i6)) == null) {
            return;
        }
        if (this.f1825k != -1) {
            this.f1826l = e.a(Typeface.create(strO, 0), this.f1825k, (this.f1824j & 2) != 0);
        } else {
            this.f1826l = Typeface.create(strO, this.f1824j);
        }
    }

    private void a(Drawable drawable, f0 f0Var) {
        if (drawable == null || f0Var == null) {
            return;
        }
        androidx.appcompat.widget.e.i(drawable, f0Var, this.f1815a.getDrawableState());
    }

    private static f0 d(Context context, androidx.appcompat.widget.e eVar, int i6) {
        ColorStateList colorStateListF = eVar.f(context, i6);
        if (colorStateListF == null) {
            return null;
        }
        f0 f0Var = new f0();
        f0Var.f1764d = true;
        f0Var.f1761a = colorStateListF;
        return f0Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1815a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1815a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1815a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1815a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1815a.getCompoundDrawables();
        TextView textView2 = this.f1815a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        f0 f0Var = this.f1822h;
        this.f1816b = f0Var;
        this.f1817c = f0Var;
        this.f1818d = f0Var;
        this.f1819e = f0Var;
        this.f1820f = f0Var;
        this.f1821g = f0Var;
    }

    void A(int i6, float f6) {
        if (o0.f1836a || l()) {
            return;
        }
        B(i6, f6);
    }

    void b() {
        if (this.f1816b != null || this.f1817c != null || this.f1818d != null || this.f1819e != null) {
            Drawable[] compoundDrawables = this.f1815a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1816b);
            a(compoundDrawables[1], this.f1817c);
            a(compoundDrawables[2], this.f1818d);
            a(compoundDrawables[3], this.f1819e);
        }
        if (this.f1820f == null && this.f1821g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1815a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f1820f);
        a(compoundDrawablesRelative[2], this.f1821g);
    }

    void c() {
        this.f1823i.a();
    }

    int e() {
        return this.f1823i.f();
    }

    int f() {
        return this.f1823i.g();
    }

    int g() {
        return this.f1823i.h();
    }

    int[] h() {
        return this.f1823i.i();
    }

    int i() {
        return this.f1823i.j();
    }

    ColorStateList j() {
        f0 f0Var = this.f1822h;
        if (f0Var != null) {
            return f0Var.f1761a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        f0 f0Var = this.f1822h;
        if (f0Var != null) {
            return f0Var.f1762b;
        }
        return null;
    }

    boolean l() {
        return this.f1823i.n();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i6) {
        boolean zA;
        boolean z5;
        String strO;
        String strO2;
        int iA;
        float f6;
        Context context = this.f1815a.getContext();
        androidx.appcompat.widget.e eVarB = androidx.appcompat.widget.e.b();
        h0 h0VarV = h0.v(context, attributeSet, i.j.Y, i6, 0);
        TextView textView = this.f1815a;
        r0.l0(textView, textView.getContext(), i.j.Y, attributeSet, h0VarV.r(), i6, 0);
        int iN = h0VarV.n(i.j.Z, -1);
        if (h0VarV.s(i.j.f12297c0)) {
            this.f1816b = d(context, eVarB, h0VarV.n(i.j.f12297c0, 0));
        }
        if (h0VarV.s(i.j.f12287a0)) {
            this.f1817c = d(context, eVarB, h0VarV.n(i.j.f12287a0, 0));
        }
        if (h0VarV.s(i.j.f12302d0)) {
            this.f1818d = d(context, eVarB, h0VarV.n(i.j.f12302d0, 0));
        }
        if (h0VarV.s(i.j.f12292b0)) {
            this.f1819e = d(context, eVarB, h0VarV.n(i.j.f12292b0, 0));
        }
        if (h0VarV.s(i.j.f12307e0)) {
            this.f1820f = d(context, eVarB, h0VarV.n(i.j.f12307e0, 0));
        }
        if (h0VarV.s(i.j.f12312f0)) {
            this.f1821g = d(context, eVarB, h0VarV.n(i.j.f12312f0, 0));
        }
        h0VarV.x();
        boolean z6 = this.f1815a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z7 = true;
        if (iN != -1) {
            h0 h0VarT = h0.t(context, iN, i.j.S2);
            if (z6 || !h0VarT.s(i.j.f12325h3)) {
                zA = false;
                z5 = false;
            } else {
                zA = h0VarT.a(i.j.f12325h3, false);
                z5 = true;
            }
            C(context, h0VarT);
            strO = h0VarT.s(i.j.f12330i3) ? h0VarT.o(i.j.f12330i3) : null;
            strO2 = h0VarT.s(i.j.f12320g3) ? h0VarT.o(i.j.f12320g3) : null;
            h0VarT.x();
        } else {
            zA = false;
            z5 = false;
            strO = null;
            strO2 = null;
        }
        h0 h0VarV2 = h0.v(context, attributeSet, i.j.S2, i6, 0);
        if (z6 || !h0VarV2.s(i.j.f12325h3)) {
            z7 = z5;
        } else {
            zA = h0VarV2.a(i.j.f12325h3, false);
        }
        if (h0VarV2.s(i.j.f12330i3)) {
            strO = h0VarV2.o(i.j.f12330i3);
        }
        if (h0VarV2.s(i.j.f12320g3)) {
            strO2 = h0VarV2.o(i.j.f12320g3);
        }
        if (h0VarV2.s(i.j.T2) && h0VarV2.f(i.j.T2, -1) == 0) {
            this.f1815a.setTextSize(0, 0.0f);
        }
        C(context, h0VarV2);
        h0VarV2.x();
        if (!z6 && z7) {
            s(zA);
        }
        Typeface typeface = this.f1826l;
        if (typeface != null) {
            if (this.f1825k == -1) {
                this.f1815a.setTypeface(typeface, this.f1824j);
            } else {
                this.f1815a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            d.d(this.f1815a, strO2);
        }
        if (strO != null) {
            c.b(this.f1815a, c.a(strO));
        }
        this.f1823i.o(attributeSet, i6);
        if (o0.f1836a && this.f1823i.j() != 0) {
            int[] iArrI = this.f1823i.i();
            if (iArrI.length > 0) {
                if (d.a(this.f1815a) != -1.0f) {
                    d.b(this.f1815a, this.f1823i.g(), this.f1823i.f(), this.f1823i.h(), 0);
                } else {
                    d.c(this.f1815a, iArrI, 0);
                }
            }
        }
        h0 h0VarU = h0.u(context, attributeSet, i.j.f12317g0);
        int iN2 = h0VarU.n(i.j.f12357o0, -1);
        Drawable drawableC = iN2 != -1 ? eVarB.c(context, iN2) : null;
        int iN3 = h0VarU.n(i.j.f12382t0, -1);
        Drawable drawableC2 = iN3 != -1 ? eVarB.c(context, iN3) : null;
        int iN4 = h0VarU.n(i.j.f12362p0, -1);
        Drawable drawableC3 = iN4 != -1 ? eVarB.c(context, iN4) : null;
        int iN5 = h0VarU.n(i.j.f12347m0, -1);
        Drawable drawableC4 = iN5 != -1 ? eVarB.c(context, iN5) : null;
        int iN6 = h0VarU.n(i.j.f12367q0, -1);
        Drawable drawableC5 = iN6 != -1 ? eVarB.c(context, iN6) : null;
        int iN7 = h0VarU.n(i.j.f12352n0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? eVarB.c(context, iN7) : null);
        if (h0VarU.s(i.j.f12372r0)) {
            androidx.core.widget.i.g(this.f1815a, h0VarU.c(i.j.f12372r0));
        }
        if (h0VarU.s(i.j.f12377s0)) {
            androidx.core.widget.i.h(this.f1815a, s.e(h0VarU.k(i.j.f12377s0, -1), null));
        }
        int iF = h0VarU.f(i.j.f12392v0, -1);
        int iF2 = h0VarU.f(i.j.f12397w0, -1);
        if (h0VarU.s(i.j.f12402x0)) {
            TypedValue typedValueW = h0VarU.w(i.j.f12402x0);
            if (typedValueW == null || typedValueW.type != 5) {
                f6 = h0VarU.f(i.j.f12402x0, -1);
                iA = -1;
            } else {
                iA = x4.n.a(typedValueW.data);
                f6 = TypedValue.complexToFloat(typedValueW.data);
            }
        } else {
            iA = -1;
            f6 = -1.0f;
        }
        h0VarU.x();
        if (iF != -1) {
            androidx.core.widget.i.i(this.f1815a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.j(this.f1815a, iF2);
        }
        if (f6 != -1.0f) {
            if (iA == -1) {
                androidx.core.widget.i.k(this.f1815a, (int) f6);
            } else {
                androidx.core.widget.i.l(this.f1815a, iA, f6);
            }
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1827m) {
            this.f1826l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f1824j));
                } else {
                    textView.setTypeface(typeface, this.f1824j);
                }
            }
        }
    }

    void o(boolean z5, int i6, int i7, int i8, int i9) {
        if (o0.f1836a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i6) {
        String strO;
        h0 h0VarT = h0.t(context, i6, i.j.S2);
        if (h0VarT.s(i.j.f12325h3)) {
            s(h0VarT.a(i.j.f12325h3, false));
        }
        if (h0VarT.s(i.j.T2) && h0VarT.f(i.j.T2, -1) == 0) {
            this.f1815a.setTextSize(0, 0.0f);
        }
        C(context, h0VarT);
        if (h0VarT.s(i.j.f12320g3) && (strO = h0VarT.o(i.j.f12320g3)) != null) {
            d.d(this.f1815a, strO);
        }
        h0VarT.x();
        Typeface typeface = this.f1826l;
        if (typeface != null) {
            this.f1815a.setTypeface(typeface, this.f1824j);
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        a5.a.e(editorInfo, textView.getText());
    }

    void s(boolean z5) {
        this.f1815a.setAllCaps(z5);
    }

    void t(int i6, int i7, int i8, int i9) throws IllegalArgumentException {
        this.f1823i.p(i6, i7, i8, i9);
    }

    void u(int[] iArr, int i6) throws IllegalArgumentException {
        this.f1823i.q(iArr, i6);
    }

    void v(int i6) {
        this.f1823i.r(i6);
    }

    void w(ColorStateList colorStateList) {
        if (this.f1822h == null) {
            this.f1822h = new f0();
        }
        f0 f0Var = this.f1822h;
        f0Var.f1761a = colorStateList;
        f0Var.f1764d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f1822h == null) {
            this.f1822h = new f0();
        }
        f0 f0Var = this.f1822h;
        f0Var.f1762b = mode;
        f0Var.f1763c = mode != null;
        z();
    }
}
