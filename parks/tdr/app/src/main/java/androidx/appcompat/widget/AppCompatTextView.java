package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class AppCompatTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f6580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f6581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A f6582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0787n f6583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f6585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Future<p057l0.c> f6586g;

    private interface a {
        void a(int[] iArr, int i5);

        void b(int i5);

        int c();

        int d();

        int[] e();

        TextClassifier f();

        int g();

        void h(TextClassifier textClassifier);

        void i(int i5, int i6, int i7, int i8);

        void j(int i5);

        int k();

        void l(int i5);
    }

    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void a(int[] iArr, int i5) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int c() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int d() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int[] e() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public TextClassifier f() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int g() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void h(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void i(int i5, int i6, int i7, int i8) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int k() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void l(int i5) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i5);
        }
    }

    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void b(int i5) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i5);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void j(int i5) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i5);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private C0787n getEmojiTextViewHelper() {
        if (this.f6583d == null) {
            this.f6583d = new C0787n(this);
        }
        return this.f6583d;
    }

    private void q() {
        Future<p057l0.c> future = this.f6586g;
        if (future != null) {
            try {
                this.f6586g = null;
                androidx.core.widget.i.m(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            c0778e.b();
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (f0.f7073b) {
            return getSuperCaller().g();
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            return b5.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (f0.f7073b) {
            return getSuperCaller().d();
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            return b5.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (f0.f7073b) {
            return getSuperCaller().k();
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            return b5.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (f0.f7073b) {
            return getSuperCaller().e();
        }
        B b5 = this.f6581b;
        return b5 != null ? b5.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (f0.f7073b) {
            return getSuperCaller().c() == 1 ? 1 : 0;
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            return b5.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.i.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.i.c(this);
    }

    a getSuperCaller() {
        if (this.f6585f == null) {
            this.f6585f = new c();
        }
        return this.f6585f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6581b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6581b.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        q();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().f();
    }

    public l0.c.a getTextMetricsParamsCompat() {
        return androidx.core.widget.i.f(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f6581b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C0788o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.o(z4, i5, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i5, int i6) {
        q();
        super.onMeasure(i5, i6);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        super.onTextChanged(charSequence, i5, i6, i7);
        B b5 = this.f6581b;
        if (b5 == null || f0.f7073b || !b5.l()) {
            return;
        }
        this.f6581b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        if (f0.f7073b) {
            getSuperCaller().i(i5, i6, i7, i8);
            return;
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.t(i5, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i5) throws IllegalArgumentException {
        if (f0.f7073b) {
            getSuperCaller().a(iArr, i5);
            return;
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.u(iArr, i5);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i5) {
        if (f0.f7073b) {
            getSuperCaller().l(i5);
            return;
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.v(i5);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().e(z4);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i5) {
        getSuperCaller().j(i5);
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i5) {
        getSuperCaller().b(i5);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i5) {
        androidx.core.widget.i.l(this, i5);
    }

    public void setPrecomputedText(p057l0.c cVar) {
        androidx.core.widget.i.m(this, cVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f6580a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f6581b.w(colorStateList);
        this.f6581b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f6581b.x(mode);
        this.f6581b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.q(context, i5);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().h(textClassifier);
    }

    public void setTextFuture(Future<p057l0.c> future) {
        this.f6586g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(l0.c.a aVar) {
        androidx.core.widget.i.o(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i5, float f5) {
        if (f0.f7073b) {
            super.setTextSize(i5, f5);
            return;
        }
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.A(i5, f5);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i5) {
        if (this.f6584e) {
            return;
        }
        Typeface typefaceA = (typeface == null || i5 <= 0) ? null : p012c0.i.a(getContext(), typeface, i5);
        this.f6584e = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i5);
        } finally {
            this.f6584e = false;
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i5) {
        super(V.b(context), attributeSet, i5);
        this.f6584e = false;
        this.f6585f = null;
        T.a(this, getContext());
        C0778e c0778e = new C0778e(this);
        this.f6580a = c0778e;
        c0778e.e(attributeSet, i5);
        B b5 = new B(this);
        this.f6581b = b5;
        b5.m(attributeSet, i5);
        b5.b();
        this.f6582c = new A(this);
        getEmojiTextViewHelper().c(attributeSet, i5);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i5 != 0 ? p021e.a.b(context, i5) : null, i6 != 0 ? p021e.a.b(context, i6) : null, i7 != 0 ? p021e.a.b(context, i7) : null, i8 != 0 ? p021e.a.b(context, i8) : null);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i5, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i5 != 0 ? p021e.a.b(context, i5) : null, i6 != 0 ? p021e.a.b(context, i6) : null, i7 != 0 ? p021e.a.b(context, i7) : null, i8 != 0 ? p021e.a.b(context, i8) : null);
        B b5 = this.f6581b;
        if (b5 != null) {
            b5.p();
        }
    }
}
