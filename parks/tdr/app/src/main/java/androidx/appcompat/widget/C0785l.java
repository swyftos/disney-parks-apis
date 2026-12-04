package androidx.appcompat.widget;

import Ta.C1295d;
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

/* JADX INFO: renamed from: androidx.appcompat.widget.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatEditText.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0785l extends EditText implements Ta.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f7103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f7104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A f7105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.core.widget.j f7106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0786m f7107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f7108f;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l$a */
    /* JADX INFO: compiled from: AppCompatEditText.java */
    class a {
        a() {
        }

        public TextClassifier a() {
            return C0785l.super.getTextClassifier();
        }

        public void b(TextClassifier textClassifier) {
            C0785l.super.setTextClassifier(textClassifier);
        }
    }

    public C0785l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.editTextStyle);
    }

    private a getSuperCaller() {
        if (this.f7108f == null) {
            this.f7108f = new a();
        }
        return this.f7108f;
    }

    @Override // Ta.I
    public C1295d a(C1295d c1295d) {
        return this.f7106d.a(this, c1295d);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            c0778e.b();
        }
        B b5 = this.f7104b;
        if (b5 != null) {
            b5.b();
        }
    }

    void f(C0786m c0786m) {
        KeyListener keyListener = getKeyListener();
        if (c0786m.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = c0786m.a(keyListener);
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
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f7104b.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f7104b.k();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return getSuperCaller().a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrB;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f7104b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = C0788o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionA != null && Build.VERSION.SDK_INT <= 30 && (strArrB = Ta.Q.B(this)) != null) {
            p080q0.a.a(editorInfo, strArrB);
            inputConnectionA = p080q0.c.c(this, inputConnectionA, editorInfo);
        }
        return this.f7107e.d(inputConnectionA, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (C0795w.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i5) {
        if (C0795w.b(this, i5)) {
            return true;
        }
        return super.onTextContextMenuItem(i5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f7104b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b5 = this.f7104b;
        if (b5 != null) {
            b5.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        this.f7107e.e(z4);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f7107e.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f7103a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f7104b.w(colorStateList);
        this.f7104b.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f7104b.x(mode);
        this.f7104b.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i5) {
        super.setTextAppearance(context, i5);
        B b5 = this.f7104b;
        if (b5 != null) {
            b5.q(context, i5);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        getSuperCaller().b(textClassifier);
    }

    public C0785l(Context context, AttributeSet attributeSet, int i5) {
        super(V.b(context), attributeSet, i5);
        T.a(this, getContext());
        C0778e c0778e = new C0778e(this);
        this.f7103a = c0778e;
        c0778e.e(attributeSet, i5);
        B b5 = new B(this);
        this.f7104b = b5;
        b5.m(attributeSet, i5);
        b5.b();
        this.f7105c = new A(this);
        this.f7106d = new androidx.core.widget.j();
        C0786m c0786m = new C0786m(this);
        this.f7107e = c0786m;
        c0786m.c(attributeSet, i5);
        f(c0786m);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return super.getText();
    }
}
