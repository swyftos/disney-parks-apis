package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatCheckedTextView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2254h extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2255i f16430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2251e f16431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f16432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C2260n f16433d;

    public C2254h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkedTextViewStyle);
    }

    private C2260n getEmojiTextViewHelper() {
        if (this.f16433d == null) {
            this.f16433d = new C2260n(this);
        }
        return this.f16433d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        B b10 = this.f16432c;
        if (b10 != null) {
            b10.b();
        }
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            c2251e.b();
        }
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            c2255i.a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            return c2251e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            return c2251e.d();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            return c2255i.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            return c2255i.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f16432c.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f16432c.k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C2261o.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            c2251e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            c2251e.g(i10);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            c2255i.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f16432c;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f16432c;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            c2251e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2251e c2251e = this.f16431b;
        if (c2251e != null) {
            c2251e.j(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            c2255i.f(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C2255i c2255i = this.f16430a;
        if (c2255i != null) {
            c2255i.g(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f16432c.w(colorStateList);
        this.f16432c.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f16432c.x(mode);
        this.f16432c.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f16432c;
        if (b10 != null) {
            b10.q(context, i10);
        }
    }

    public C2254h(Context context, AttributeSet attributeSet, int i10) {
        super(V.b(context), attributeSet, i10);
        T.a(this, getContext());
        B b10 = new B(this);
        this.f16432c = b10;
        b10.m(attributeSet, i10);
        b10.b();
        C2251e c2251e = new C2251e(this);
        this.f16431b = c2251e;
        c2251e.e(attributeSet, i10);
        C2255i c2255i = new C2255i(this);
        this.f16430a = c2255i;
        c2255i.d(attributeSet, i10);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(p053e.a.b(getContext(), i10));
    }
}
