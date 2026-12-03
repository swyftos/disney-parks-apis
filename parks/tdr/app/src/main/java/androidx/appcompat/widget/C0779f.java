package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0779f extends Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f7069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f7070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0787n f7071c;

    public C0779f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.buttonStyle);
    }

    private C0787n getEmojiTextViewHelper() {
        if (this.f7071c == null) {
            this.f7071c = new C0787n(this);
        }
        return this.f7071c;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            c0778e.b();
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (f0.f7073b) {
            return super.getAutoSizeMaxTextSize();
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            return b5.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (f0.f7073b) {
            return super.getAutoSizeMinTextSize();
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            return b5.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (f0.f7073b) {
            return super.getAutoSizeStepGranularity();
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            return b5.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (f0.f7073b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        B b5 = this.f7070b;
        return b5 != null ? b5.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (f0.f7073b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            return b5.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7070b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7070b.k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        super.onLayout(z4, i5, i6, i7, i8);
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.o(z4, i5, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        super.onTextChanged(charSequence, i5, i6, i7);
        B b5 = this.f7070b;
        if (b5 == null || f0.f7073b || !b5.l()) {
            return;
        }
        this.f7070b.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        if (f0.f7073b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i5, i6, i7, i8);
            return;
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.t(i5, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i5) throws IllegalArgumentException {
        if (f0.f7073b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i5);
            return;
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.u(iArr, i5);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i5) {
        if (f0.f7073b) {
            super.setAutoSizeTextTypeWithDefaults(i5);
            return;
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.v(i5);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            c0778e.g(i5);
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

    public void setSupportAllCaps(boolean z4) {
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.s(z4);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f7069a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7070b.w(colorStateList);
        this.f7070b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7070b.x(mode);
        this.f7070b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.q(context, i5);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i5, float f5) {
        if (f0.f7073b) {
            super.setTextSize(i5, f5);
            return;
        }
        B b5 = this.f7070b;
        if (b5 != null) {
            b5.A(i5, f5);
        }
    }

    public C0779f(Context context, AttributeSet attributeSet, int i5) {
        super(V.b(context), attributeSet, i5);
        T.a(this, getContext());
        C0778e c0778e = new C0778e(this);
        this.f7069a = c0778e;
        c0778e.e(attributeSet, i5);
        B b5 = new B(this);
        this.f7070b = b5;
        b5.m(attributeSet, i5);
        b5.b();
        getEmojiTextViewHelper().c(attributeSet, i5);
    }
}
