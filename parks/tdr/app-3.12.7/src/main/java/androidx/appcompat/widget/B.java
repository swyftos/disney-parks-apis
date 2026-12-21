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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f15941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private W f15942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private W f15943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W f15944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private W f15945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private W f15946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private W f15947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private W f15948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C f15949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15950j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15951k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f15952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f15953m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f15958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f15959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f15960c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f15958a = textView;
            this.f15959b = typeface;
            this.f15960c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15958a.setTypeface(this.f15959b, this.f15960c);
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

        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    static class f {
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    B(TextView textView) {
        this.f15941a = textView;
        this.f15949i = new C(textView);
    }

    private void B(int i10, float f10) {
        this.f15949i.t(i10, f10);
    }

    private void C(Context context, Y y10) {
        String strO;
        this.f15950j = y10.k(R$styleable.TextAppearance_android_textStyle, this.f15950j);
        int iK = y10.k(R$styleable.TextAppearance_android_textFontWeight, -1);
        this.f15951k = iK;
        if (iK != -1) {
            this.f15950j &= 2;
        }
        if (!y10.s(R$styleable.TextAppearance_android_fontFamily) && !y10.s(R$styleable.TextAppearance_fontFamily)) {
            if (y10.s(R$styleable.TextAppearance_android_typeface)) {
                this.f15953m = false;
                int iK2 = y10.k(R$styleable.TextAppearance_android_typeface, 1);
                if (iK2 == 1) {
                    this.f15952l = Typeface.SANS_SERIF;
                    return;
                } else if (iK2 == 2) {
                    this.f15952l = Typeface.SERIF;
                    return;
                } else {
                    if (iK2 != 3) {
                        return;
                    }
                    this.f15952l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f15952l = null;
        int i10 = y10.s(R$styleable.TextAppearance_fontFamily) ? R$styleable.TextAppearance_fontFamily : R$styleable.TextAppearance_android_fontFamily;
        int i11 = this.f15951k;
        int i12 = this.f15950j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = y10.j(i10, this.f15950j, new a(i11, i12, new WeakReference(this.f15941a)));
                if (typefaceJ != null) {
                    if (this.f15951k != -1) {
                        this.f15952l = f.a(Typeface.create(typefaceJ, 0), this.f15951k, (this.f15950j & 2) != 0);
                    } else {
                        this.f15952l = typefaceJ;
                    }
                }
                this.f15953m = this.f15952l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f15952l != null || (strO = y10.o(i10)) == null) {
            return;
        }
        if (this.f15951k != -1) {
            this.f15952l = f.a(Typeface.create(strO, 0), this.f15951k, (this.f15950j & 2) != 0);
        } else {
            this.f15952l = Typeface.create(strO, this.f15950j);
        }
    }

    private void a(Drawable drawable, W w10) {
        if (drawable == null || w10 == null) {
            return;
        }
        C2257k.i(drawable, w10, this.f15941a.getDrawableState());
    }

    private static W d(Context context, C2257k c2257k, int i10) {
        ColorStateList colorStateListF = c2257k.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        W w10 = new W();
        w10.f16338d = true;
        w10.f16335a = colorStateListF;
        return w10;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] drawableArrA = c.a(this.f15941a);
            TextView textView = this.f15941a;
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
        Drawable[] drawableArrA2 = c.a(this.f15941a);
        Drawable drawable7 = drawableArrA2[0];
        if (drawable7 != null || drawableArrA2[2] != null) {
            TextView textView2 = this.f15941a;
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
        Drawable[] compoundDrawables = this.f15941a.getCompoundDrawables();
        TextView textView3 = this.f15941a;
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
        W w10 = this.f15948h;
        this.f15942b = w10;
        this.f15943c = w10;
        this.f15944d = w10;
        this.f15945e = w10;
        this.f15946f = w10;
        this.f15947g = w10;
    }

    void A(int i10, float f10) {
        if (f0.f16425b || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f15942b != null || this.f15943c != null || this.f15944d != null || this.f15945e != null) {
            Drawable[] compoundDrawables = this.f15941a.getCompoundDrawables();
            a(compoundDrawables[0], this.f15942b);
            a(compoundDrawables[1], this.f15943c);
            a(compoundDrawables[2], this.f15944d);
            a(compoundDrawables[3], this.f15945e);
        }
        if (this.f15946f == null && this.f15947g == null) {
            return;
        }
        Drawable[] drawableArrA = c.a(this.f15941a);
        a(drawableArrA[0], this.f15946f);
        a(drawableArrA[2], this.f15947g);
    }

    void c() {
        this.f15949i.a();
    }

    int e() {
        return this.f15949i.f();
    }

    int f() {
        return this.f15949i.g();
    }

    int g() {
        return this.f15949i.h();
    }

    int[] h() {
        return this.f15949i.i();
    }

    int i() {
        return this.f15949i.j();
    }

    ColorStateList j() {
        W w10 = this.f15948h;
        if (w10 != null) {
            return w10.f16335a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        W w10 = this.f15948h;
        if (w10 != null) {
            return w10.f16336b;
        }
        return null;
    }

    boolean l() {
        return this.f15949i.n();
    }

    @SuppressLint({"NewApi"})
    void m(AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strO;
        String strO2;
        Context context = this.f15941a.getContext();
        C2257k c2257kB = C2257k.b();
        Y yV = Y.v(context, attributeSet, R$styleable.AppCompatTextHelper, i10, 0);
        TextView textView = this.f15941a;
        p159m0.Q.i0(textView, textView.getContext(), R$styleable.AppCompatTextHelper, attributeSet, yV.r(), i10, 0);
        int iN = yV.n(R$styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableLeft)) {
            this.f15942b = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableTop)) {
            this.f15943c = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableRight)) {
            this.f15944d = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableBottom)) {
            this.f15945e = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableStart)) {
            this.f15946f = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (yV.s(R$styleable.AppCompatTextHelper_android_drawableEnd)) {
            this.f15947g = d(context, c2257kB, yV.n(R$styleable.AppCompatTextHelper_android_drawableEnd, 0));
        }
        yV.w();
        boolean z11 = this.f15941a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iN != -1) {
            Y yT = Y.t(context, iN, R$styleable.TextAppearance);
            if (z11 || !yT.s(R$styleable.TextAppearance_textAllCaps)) {
                zA = false;
                z10 = false;
            } else {
                zA = yT.a(R$styleable.TextAppearance_textAllCaps, false);
                z10 = true;
            }
            C(context, yT);
            strO = yT.s(R$styleable.TextAppearance_textLocale) ? yT.o(R$styleable.TextAppearance_textLocale) : null;
            strO2 = yT.s(R$styleable.TextAppearance_fontVariationSettings) ? yT.o(R$styleable.TextAppearance_fontVariationSettings) : null;
            yT.w();
        } else {
            zA = false;
            z10 = false;
            strO = null;
            strO2 = null;
        }
        Y yV2 = Y.v(context, attributeSet, R$styleable.TextAppearance, i10, 0);
        if (z11 || !yV2.s(R$styleable.TextAppearance_textAllCaps)) {
            z12 = z10;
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
            this.f15941a.setTextSize(0, 0.0f);
        }
        C(context, yV2);
        yV2.w();
        if (!z11 && z12) {
            s(zA);
        }
        Typeface typeface = this.f15952l;
        if (typeface != null) {
            if (this.f15951k == -1) {
                this.f15941a.setTypeface(typeface, this.f15950j);
            } else {
                this.f15941a.setTypeface(typeface);
            }
        }
        if (strO2 != null) {
            e.d(this.f15941a, strO2);
        }
        if (strO != null) {
            d.b(this.f15941a, d.a(strO));
        }
        this.f15949i.o(attributeSet, i10);
        if (f0.f16425b && this.f15949i.j() != 0) {
            int[] iArrI = this.f15949i.i();
            if (iArrI.length > 0) {
                if (e.a(this.f15941a) != -1.0f) {
                    e.b(this.f15941a, this.f15949i.g(), this.f15949i.f(), this.f15949i.h(), 0);
                } else {
                    e.c(this.f15941a, iArrI, 0);
                }
            }
        }
        Y yU = Y.u(context, attributeSet, R$styleable.AppCompatTextView);
        int iN2 = yU.n(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableC = iN2 != -1 ? c2257kB.c(context, iN2) : null;
        int iN3 = yU.n(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableC2 = iN3 != -1 ? c2257kB.c(context, iN3) : null;
        int iN4 = yU.n(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableC3 = iN4 != -1 ? c2257kB.c(context, iN4) : null;
        int iN5 = yU.n(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableC4 = iN5 != -1 ? c2257kB.c(context, iN5) : null;
        int iN6 = yU.n(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableC5 = iN6 != -1 ? c2257kB.c(context, iN6) : null;
        int iN7 = yU.n(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? c2257kB.c(context, iN7) : null);
        if (yU.s(R$styleable.AppCompatTextView_drawableTint)) {
            androidx.core.widget.i.g(this.f15941a, yU.c(R$styleable.AppCompatTextView_drawableTint));
        }
        if (yU.s(R$styleable.AppCompatTextView_drawableTintMode)) {
            androidx.core.widget.i.h(this.f15941a, G.e(yU.k(R$styleable.AppCompatTextView_drawableTintMode, -1), null));
        }
        int iF = yU.f(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iF2 = yU.f(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int iF3 = yU.f(R$styleable.AppCompatTextView_lineHeight, -1);
        yU.w();
        if (iF != -1) {
            androidx.core.widget.i.j(this.f15941a, iF);
        }
        if (iF2 != -1) {
            androidx.core.widget.i.k(this.f15941a, iF2);
        }
        if (iF3 != -1) {
            androidx.core.widget.i.l(this.f15941a, iF3);
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f15953m) {
            this.f15952l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (p159m0.Q.O(textView)) {
                    textView.post(new b(textView, typeface, this.f15950j));
                } else {
                    textView.setTypeface(typeface, this.f15950j);
                }
            }
        }
    }

    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (f0.f16425b) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strO;
        Y yT = Y.t(context, i10, R$styleable.TextAppearance);
        if (yT.s(R$styleable.TextAppearance_textAllCaps)) {
            s(yT.a(R$styleable.TextAppearance_textAllCaps, false));
        }
        if (yT.s(R$styleable.TextAppearance_android_textSize) && yT.f(R$styleable.TextAppearance_android_textSize, -1) == 0) {
            this.f15941a.setTextSize(0, 0.0f);
        }
        C(context, yT);
        if (yT.s(R$styleable.TextAppearance_fontVariationSettings) && (strO = yT.o(R$styleable.TextAppearance_fontVariationSettings)) != null) {
            e.d(this.f15941a, strO);
        }
        yT.w();
        Typeface typeface = this.f15952l;
        if (typeface != null) {
            this.f15941a.setTypeface(typeface, this.f15950j);
        }
    }

    void s(boolean z10) {
        this.f15941a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        this.f15949i.p(i10, i11, i12, i13);
    }

    void u(int[] iArr, int i10) throws IllegalArgumentException {
        this.f15949i.q(iArr, i10);
    }

    void v(int i10) {
        this.f15949i.r(i10);
    }

    void w(ColorStateList colorStateList) {
        if (this.f15948h == null) {
            this.f15948h = new W();
        }
        W w10 = this.f15948h;
        w10.f16335a = colorStateList;
        w10.f16338d = colorStateList != null;
        z();
    }

    void x(PorterDuff.Mode mode) {
        if (this.f15948h == null) {
            this.f15948h = new W();
        }
        W w10 = this.f15948h;
        w10.f16336b = mode;
        w10.f16337c = mode != null;
        z();
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends a0.f.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f15954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f15955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f15956c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f15954a = i10;
            this.f15955b = i11;
            this.f15956c = weakReference;
        }

        @Override // a0.f.e
        public void g(Typeface typeface) {
            int i10 = this.f15954a;
            if (i10 != -1) {
                typeface = f.a(typeface, i10, (this.f15955b & 2) != 0);
            }
            B.this.n(this.f15956c, typeface);
        }

        @Override // a0.f.e
        public void f(int i10) {
        }
    }

    void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
    }
}
