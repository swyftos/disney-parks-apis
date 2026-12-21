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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C2262p extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2251e f16466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2263q f16467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16468c;

    public C2262p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            c2251e.b();
        }
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            c2263q.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            return c2251e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            return c2251e.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            return c2263q.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            return c2263q.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f16467b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            c2251e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            c2251e.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            c2263q.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C2263q c2263q = this.f16467b;
        if (c2263q != null && drawable != null && !this.f16468c) {
            c2263q.h(drawable);
        }
        super.setImageDrawable(drawable);
        C2263q c2263q2 = this.f16467b;
        if (c2263q2 != null) {
            c2263q2.c();
            if (this.f16468c) {
                return;
            }
            this.f16467b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f16468c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f16467b.i(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            c2263q.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            c2251e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2251e c2251e = this.f16466a;
        if (c2251e != null) {
            c2251e.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            c2263q.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C2263q c2263q = this.f16467b;
        if (c2263q != null) {
            c2263q.k(mode);
        }
    }

    public C2262p(Context context, AttributeSet attributeSet, int i10) {
        super(V.b(context), attributeSet, i10);
        this.f16468c = false;
        T.a(this, getContext());
        C2251e c2251e = new C2251e(this);
        this.f16466a = c2251e;
        c2251e.e(attributeSet, i10);
        C2263q c2263q = new C2263q(this);
        this.f16467b = c2263q;
        c2263q.g(attributeSet, i10);
    }
}
