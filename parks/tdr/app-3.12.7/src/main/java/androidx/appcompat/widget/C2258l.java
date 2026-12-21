package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.appcompat.R$attr;
import p159m0.C4509d;

/* JADX INFO: renamed from: androidx.appcompat.widget.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2258l extends EditText implements p159m0.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2251e f16455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f16456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A f16457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.core.widget.j f16458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2259m f16459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f16460f;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l$a */
    /* JADX INFO: compiled from: AppCompatEditText.java */
    class a {
        a() {
        }

        public TextClassifier a() {
            return C2258l.super.getTextClassifier();
        }

        public void b(TextClassifier textClassifier) {
            C2258l.super.setTextClassifier(textClassifier);
        }
    }

    public C2258l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.editTextStyle);
    }

    private a getSuperCaller() {
        if (this.f16460f == null) {
            this.f16460f = new a();
        }
        return this.f16460f;
    }

    @Override // p159m0.I
    public C4509d a(C4509d c4509d) {
        return this.f16458d.a(this, c4509d);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            c2251e.b();
        }
        B b10 = this.f16456b;
        if (b10 != null) {
            b10.b();
        }
    }

    void f(C2259m c2259m) {
        KeyListener keyListener = getKeyListener();
        if (c2259m.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = c2259m.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            return c2251e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            return c2251e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f16456b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f16456b.k();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrB;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f16456b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = C2261o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionA != null && Build.VERSION.SDK_INT <= 30 && (strArrB = p159m0.Q.B(this)) != null) {
            p197p0.a.a(editorInfo, strArrB);
            inputConnectionA = p197p0.c.c(this, inputConnectionA, editorInfo);
        }
        return this.f16459e.d(inputConnectionA, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C2268w.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (C2268w.b(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            c2251e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            c2251e.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f16456b;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.f16456b;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.f16459e.e(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f16459e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            c2251e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2251e c2251e = this.f16455a;
        if (c2251e != null) {
            c2251e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f16456b.w(colorStateList);
        this.f16456b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f16456b.x(mode);
        this.f16456b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.f16456b;
        if (b10 != null) {
            b10.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().b(textClassifier);
    }

    public C2258l(Context context, AttributeSet attributeSet, int i10) {
        super(V.b(context), attributeSet, i10);
        T.a(this, getContext());
        C2251e c2251e = new C2251e(this);
        this.f16455a = c2251e;
        c2251e.e(attributeSet, i10);
        B b10 = new B(this);
        this.f16456b = b10;
        b10.m(attributeSet, i10);
        b10.b();
        this.f16457c = new A(this);
        this.f16458d = new androidx.core.widget.j();
        C2259m c2259m = new C2259m(this);
        this.f16459e = c2259m;
        c2259m.c(attributeSet, i10);
        f(c2259m);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }
}
