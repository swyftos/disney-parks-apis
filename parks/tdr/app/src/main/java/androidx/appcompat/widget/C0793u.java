package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatRadioButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0793u extends RadioButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0783j f7131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0778e f7132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f7133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C0787n f7134d;

    public C0793u(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.radioButtonStyle);
    }

    private C0787n getEmojiTextViewHelper() {
        if (this.f7134d == null) {
            this.f7134d = new C0787n(this);
        }
        return this.f7134d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            c0778e.b();
        }
        B b5 = this.f7133c;
        if (b5 != null) {
            b5.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0783j c0783j = this.f7131a;
        return c0783j != null ? c0783j.b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        C0783j c0783j = this.f7131a;
        if (c0783j != null) {
            return c0783j.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0783j c0783j = this.f7131a;
        if (c0783j != null) {
            return c0783j.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7133c.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7133c.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0783j c0783j = this.f7131a;
        if (c0783j != null) {
            c0783j.f();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f7133c;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f7133c;
        if (b5 != null) {
            b5.p();
        }
    }

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().e(z4);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f7132b;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0783j c0783j = this.f7131a;
        if (c0783j != null) {
            c0783j.g(colorStateList);
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0783j c0783j = this.f7131a;
        if (c0783j != null) {
            c0783j.h(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7133c.w(colorStateList);
        this.f7133c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7133c.x(mode);
        this.f7133c.b();
    }

    public C0793u(Context context, AttributeSet attributeSet, int i5) {
        super(V.b(context), attributeSet, i5);
        T.a(this, getContext());
        C0783j c0783j = new C0783j(this);
        this.f7131a = c0783j;
        c0783j.e(attributeSet, i5);
        C0778e c0778e = new C0778e(this);
        this.f7132b = c0778e;
        c0778e.e(attributeSet, i5);
        B b5 = new B(this);
        this.f7133c = b5;
        b5.m(attributeSet, i5);
        getEmojiTextViewHelper().c(attributeSet, i5);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i5) {
        setButtonDrawable(p021e.a.b(getContext(), i5));
    }
}
