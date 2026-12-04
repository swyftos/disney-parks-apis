package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.appcompat.R$attr;

/* JADX INFO: renamed from: androidx.appcompat.widget.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatImageButton.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0789p extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0778e f7114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0790q f7115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7116c;

    public C0789p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            c0778e.b();
        }
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            c0790q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            return c0778e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            return c0778e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            return c0790q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            return c0790q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f7115b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            c0778e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i5) {
        super.setBackgroundResource(i5);
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            c0778e.g(i5);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            c0790q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0790q c0790q = this.f7115b;
        if (c0790q != null && drawable != null && !this.f7116c) {
            c0790q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C0790q c0790q2 = this.f7115b;
        if (c0790q2 != null) {
            c0790q2.c();
            if (this.f7116c) {
                return;
            }
            this.f7115b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i5) {
        super.setImageLevel(i5);
        this.f7116c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i5) {
        this.f7115b.i(i5);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            c0790q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            c0778e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0778e c0778e = this.f7114a;
        if (c0778e != null) {
            c0778e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            c0790q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0790q c0790q = this.f7115b;
        if (c0790q != null) {
            c0790q.k(mode);
        }
    }

    public C0789p(Context context, AttributeSet attributeSet, int i5) {
        super(V.b(context), attributeSet, i5);
        this.f7116c = false;
        T.a(this, getContext());
        C0778e c0778e = new C0778e(this);
        this.f7114a = c0778e;
        c0778e.e(attributeSet, i5);
        C0790q c0790q = new C0790q(this);
        this.f7115b = c0790q;
        c0790q.g(attributeSet, i5);
    }
}
