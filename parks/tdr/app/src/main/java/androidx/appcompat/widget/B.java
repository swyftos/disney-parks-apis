package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f6589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W f6590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private W f6591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f6592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private W f6593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W f6594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private W f6595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private W f6596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C f6597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6598j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6599k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f6600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6601m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f6606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f6607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f6608c;

        b(TextView textView, Typeface typeface, int i5) {
            this.f6606a = textView;
            this.f6607b = typeface;
            this.f6608c = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6606a.setTypeface(this.f6607b, this.f6608c);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class c {
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class d {
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class e {
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        static void b(TextView textView, int i5, int i6, int i7, int i8) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
        }

        static void c(TextView textView, int[] iArr, int i5) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class f {
        static Typeface a(Typeface typeface, int i5, boolean z4) {
            return Typeface.create(typeface, i5, z4);
        }
    }

    B(TextView textView) {
        this.f6589a = textView;
        this.f6597i = new C(textView);
    }

    private void B(int i5, float f5) {
        this.f6597i.t(i5, f5);
    }

    private void C(Context context, Y y4) {
        String strO;
        this.f6598j = y4.k(R$styleable.TextAppearance_android_textStyle, this.f6598j);
        int iK = y4.k(R$styleable.TextAppearance_android_textFontWeight, -1);
        this.f6599k = iK;
        if (iK != -1) {
            this.f6598j &= 2;
        }
        if (!y4.s(R$styleable.TextAppearance_android_fontFamily) && !y4.s(R$styleable.TextAppearance_fontFamily)) {
            if (y4.s(R$styleable.TextAppearance_android_typeface)) {
                this.f6601m = false;
                int iK2 = y4.k(R$styleable.TextAppearance_android_typeface, 1);
                if (iK2 == 1) {
                    this.f6600l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f6600l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f6600l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f6600l = null;
        int i5 = y4.s(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i6 = this.f6599k;
        int i7 = this.f6598j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = y4.j(i5, this.f6598j, new a(i6, i7, new WeakReference(this.f6589a)));
                if (typefaceJ != null) {
                    if (this.f6599k != -1) {
                        this.f6600l = f.a(Typeface.create(typefaceJ, 0), this.f6599k, (this.f6598j & 2) != 0);
                    } else {
                        this.f6600l = typefaceJ;
                    }
                }
                this.f6601m = this.f6600l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f6600l != null || (strO = y4.o(i5)) == null) {
            return;
        }
        if (this.f6599k != -1) {
            this.f6600l = f.a(Typeface.create(strO, 0), this.f6599k, (this.f6598j & 2) != 0);
        } else {
            this.f6600l = Typeface.create(strO, this.f6598j);
        }
    }

    private void a(Drawable drawable, W w4) {
        if (drawable == null || w4 == null) {
            return;
        }
        C0784k.i(drawable, w4, this.f6589a.getDrawableState());
    }

    private static W d(Context context, C0784k c0784k, int i5) {
        ColorStateList colorStateListF = c0784k.f(context, i5);
        if (colorStateListF == null) {
            return null;
        }
        W w4 = new W();
        w4.f6986d = true;
        w4.f6983a = colorStateListF;
        return w4;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.f6589a);
            TextView textView = this.f6589a;
            if (drawable5 == null) {
                drawable5 = drawableArrA[0];
            }
            if (drawable2 == null) {
                drawable2 = drawableArrA[1];
            }
            if (drawable6 == null) {
                drawable6 = drawableArrA[2];
            }
            if (drawable4 == null) {
                drawable4 = drawableArrA[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] drawableArrA2 = c.a(this.f6589a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.f6589a;
            if (drawable2 == null) {
                drawable2 = drawableArrA2[1];
            }
            Drawable drawable8 = drawableArrA2[2];
            if (drawable4 == null) {
                drawable4 = drawableArrA2[3];
            }
            c.b(textView2, drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f6589a.getCompoundDrawables();
        TextView textView3 = this.f6589a;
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
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        W w4 = this.f6596h;
        this.f6590b = w4;
        this.f6591c = w4;
        this.f6592d = w4;
        this.f6593e = w4;
        this.f6594f = w4;
        this.f6595g = w4;
    }

    void A(int i5, float f5) {
        if (f0.f7073b || l()) {
            return;
        }
        B(i5, f5);
    }

    void b() {
        if (this.f6590b != null || this.f6591c != null || this.f6592d != null || this.f6593e != null) {
            Drawable[] compoundDrawables = this.f6589a.getCompoundDrawables();
            a(compoundDrawables[0], this.f6590b);
            a(compoundDrawables[1], this.f6591c);
            a(compoundDrawables[2], this.f6592d);
            a(compoundDrawables[3], this.f6593e);
        }
        if (this.f6594f == null && this.f6595g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.f6589a);
        a(drawableArrA[0], this.f6594f);
        a(drawableArrA[2], this.f6595g);
    }

    void c() {
        this.f6597i.a();
    }

    int e() {
        return this.f6597i.f();
    }

    int f() {
        return this.f6597i.g();
    }

    int g() {
        return this.f6597i.h();
    }

    int[] h() {
        return this.f6597i.i();
    }

    int i() {
        return this.f6597i.j();
    }

    ColorStateList j() {
        W w4 = this.f6596h;
        if (w4 != null) {
            return w4.f6983a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        W w4 = this.f6596h;
        if (w4 != null) {
            return w4.f6984b;
        }
        return null;
    }

    boolean l() {
        return this.f6597i.n();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i5) {
        boolean zA;
        boolean z4;
        String strO;
        String strO2;
        Context context = this.f6589a.getContext();
        C0784k c0784kB = C0784k.b();
        Y yV = Y.v(context, attributeSet, R$styleable.AppCompatTextHelper, i5, 0);
        TextView textView = this.f6589a;
        Ta.Q.i0(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, yV.r(), i5, 0);
        int iN = yV.n(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f6590b = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f6591c = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f6592d = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f6593e = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f6594f = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.f6595g = d(context, c0784kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        yV.w();
        boolean z5 = this.f6589a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z6 = true;
        if (iN != -1) {
            Y yT = Y.t(context, iN, R$styleable.TextAppearance);
            if (z5 || !yT.s(R$styleable.TextAppearance_textAllCaps)) {
                zA = false;
                z4 = false;
            } else {
                zA = yT.a(R$styleable.TextAppearance_textAllCaps, false);
                z4 = true;
            }
            C(context, yT);
            strO = yT.s(R$styleable.TextAppearance_textLocale) ? yT.o(R$styleable.TextAppearance_textLocale) : null;
            strO2 = yT.s(R$styleable.TextAppearance_fontVariationSettings) ? yT.o(R$styleable.TextAppearance_fontVariationSettings) : null;
            yT.w();
        } else {
            zA = false;
            z4 = false;
            strO = null;
            strO2 = null;
        }
        Y yV2 = Y.v(context, attributeSet, R$styleable.TextAppearance, i5, 0);
        if (z5 || !yV2.s(R$styleable.TextAppearance_textAllCaps)) {
            z6 = z4;
        } else {
            zA = yV2.a(R$styleable.TextAppearance_textAllCaps, false);
        }
        if (yV2.s(R$styleable.TextAppearance_textLocale)) {
            strO = yV2.o(R$styleable.TextAppearance_textLocale);
        }
        if (yV2.s(R$styleable.TextAppearance_fontVariationSettings)) {
            strO2 = yV2.o(R$styleable.TextAppearance_fontVariationSettings);
        }
        if (yV2.s(R$styleable.TextAppearance_android_textSize) && yV2.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f6589a.setTextSize(0, 0.0f);
        }
        C(context, yV2);
        yV2.w();
        if (!z5 && z6) {
            s(zA);
        }
        Typeface typeface = this.f6600l;
        if (typeface != null) {
            if (this.f6599k == -1) {
                this.f6589a.setTypeface(typeface, this.f6598j);
            } else {
                this.f6589a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            e.d(this.f6589a, strO2);
        }
        if (strO != null) {
            d.b(this.f6589a, d.a(strO));
        }
        this.f6597i.o(attributeSet, i5);
        if (f0.f7073b && this.f6597i.j() != 0) {
            int[] iArrI = this.f6597i.i();
            if (iArrI.length > 0) {
                if (e.a(this.f6589a) != -1.0f) {
                    e.b(this.f6589a, this.f6597i.g(), this.f6597i.f(), this.f6597i.h(), 0);
                } else {
                    e.c(this.f6589a, iArrI, 0);
                }
            }
        }
        Y yU = Y.u(context, attributeSet, R$styleable.AppCompatTextView);
        int iN2 = yU.n(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableC = iN2 != -1 ? c0784kB.c(context, iN2) : null;
        int iN3 = yU.n(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iN3 != -1 ? c0784kB.c(context, iN3) : null;
        int iN4 = yU.n(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iN4 != -1 ? c0784kB.c(context, iN4) : null;
        int iN5 = yU.n(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iN5 != -1 ? c0784kB.c(context, iN5) : null;
        int iN6 = yU.n(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iN6 != -1 ? c0784kB.c(context, iN6) : null;
        int iN7 = yU.n(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? c0784kB.c(context, iN7) : null);
        if (yU.s(R$styleable.AppCompatTextView_drawableTint)) {
            androidx.core.widget.i.g(this.f6589a, yU.c(R$styleable.AppCompatTextView_drawableTint));
        }
        if (yU.s(R$styleable.AppCompatTextView_drawableTintMode)) {
            androidx.core.widget.i.h(this.f6589a, G.e(yU.k(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iF = yU.f(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iF2 = yU.f(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int iF3 = yU.f(R$styleable.AppCompatTextView_lineHeight, -1);
        yU.w();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f6589a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f6589a, iF2);
        }
        if (iF3 != -1) {
            androidx.core.widget.i.l(this.f6589a, iF3);
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f6601m) {
            this.f6600l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (Ta.Q.O(textView)) {
                    textView.post(new b(textView, typeface, this.f6598j));
                } else {
                    textView.setTypeface(typeface, this.f6598j);
                }
            }
        }
    }

    void o(boolean z4, int i5, int i6, int i7, int i8) {
        if (f0.f7073b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i5) {
        String strO;
        Y yT = Y.t(context, i5, R$styleable.TextAppearance);
        if (yT.s(R$styleable.TextAppearance_textAllCaps)) {
            s(yT.a(R$styleable.TextAppearance_textAllCaps, false));
        }
        if (yT.s(R$styleable.TextAppearance_android_textSize) && yT.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f6589a.setTextSize(0, 0.0f);
        }
        C(context, yT);
        if (yT.s(R$styleable.TextAppearance_fontVariationSettings) && (strO = yT.o(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            e.d(this.f6589a, strO);
        }
        yT.w();
        Typeface typeface = this.f6600l;
        if (typeface != null) {
            this.f6589a.setTypeface(typeface, this.f6598j);
        }
    }

    void s(boolean z4) {
        this.f6589a.setAllCaps(z4);
    }

    void t(int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        this.f6597i.p(i5, i6, i7, i8);
    }

    void u(int[] iArr, int i5) throws IllegalArgumentException {
        this.f6597i.q(iArr, i5);
    }

    void v(int i5) {
        this.f6597i.r(i5);
    }

    void w(ColorStateList colorStateList) {
        if (this.f6596h == null) {
            this.f6596h = new W();
        }
        W w4 = this.f6596h;
        w4.f6983a = colorStateList;
        w4.f6986d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f6596h == null) {
            this.f6596h = new W();
        }
        W w4 = this.f6596h;
        w4.f6984b = mode;
        w4.f6985c = mode != null;
        z();
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends b0.f.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f6604c;

        a(int i5, int i6, WeakReference weakReference) {
            this.f6602a = i5;
            this.f6603b = i6;
            this.f6604c = weakReference;
        }

        @Override // b0.f.e
        public void g(Typeface typeface) {
            int i5 = this.f6602a;
            if (i5 != -1) {
                typeface = f.a(typeface, i5, (this.f6603b & 2) != 0);
            }
            B.this.n(this.f6604c, typeface);
        }

        @Override // b0.f.e
        public void f(int i5) {
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
    }
}
