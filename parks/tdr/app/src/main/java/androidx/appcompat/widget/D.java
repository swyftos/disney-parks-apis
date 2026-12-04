package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: AppCompatToggleButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class D extends ToggleButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f6635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f6636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0787n f6637c;

    public D(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    private C0787n getEmojiTextViewHelper() {
        if (this.f6637c == null) {
            this.f6637c = new C0787n(this);
        }
        return this.f6637c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            c0778e.b();
        }
        B b5 = this.f6636b;
        if (b5 != null) {
            b5.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f6636b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f6636b.k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6636b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f6636b;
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
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f6635a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f6636b.w(colorStateList);
        this.f6636b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f6636b.x(mode);
        this.f6636b.b();
    }

    public D(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        T.a(this, getContext());
        C0778e c0778e = new C0778e(this);
        this.f6635a = c0778e;
        c0778e.e(attributeSet, i5);
        B b5 = new B(this);
        this.f6636b = b5;
        b5.m(attributeSet, i5);
        getEmojiTextViewHelper().c(attributeSet, i5);
    }
}
