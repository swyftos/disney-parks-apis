package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f1475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1476c;

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i.a.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        b bVar = this.f1474a;
        if (bVar != null) {
            bVar.b();
        }
        i iVar = this.f1475b;
        if (iVar != null) {
            iVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        b bVar = this.f1474a;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b bVar = this.f1474a;
        if (bVar != null) {
            return bVar.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        i iVar = this.f1475b;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        i iVar = this.f1475b;
        if (iVar != null) {
            return iVar.e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1475b.f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b bVar = this.f1474a;
        if (bVar != null) {
            bVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        b bVar = this.f1474a;
        if (bVar != null) {
            bVar.g(i6);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        i iVar = this.f1475b;
        if (iVar != null) {
            iVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i iVar = this.f1475b;
        if (iVar != null && drawable != null && !this.f1476c) {
            iVar.h(drawable);
        }
        super.setImageDrawable(drawable);
        i iVar2 = this.f1475b;
        if (iVar2 != null) {
            iVar2.c();
            if (this.f1476c) {
                return;
            }
            this.f1475b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i6) {
        super.setImageLevel(i6);
        this.f1476c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i6) {
        this.f1475b.i(i6);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        i iVar = this.f1475b;
        if (iVar != null) {
            iVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b bVar = this.f1474a;
        if (bVar != null) {
            bVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b bVar = this.f1474a;
        if (bVar != null) {
            bVar.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        i iVar = this.f1475b;
        if (iVar != null) {
            iVar.j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        i iVar = this.f1475b;
        if (iVar != null) {
            iVar.k(mode);
        }
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i6) {
        super(e0.b(context), attributeSet, i6);
        this.f1476c = false;
        c0.a(this, getContext());
        b bVar = new b(this);
        this.f1474a = bVar;
        bVar.e(attributeSet, i6);
        i iVar = new i(this);
        this.f1475b = iVar;
        iVar.g(attributeSet, i6);
    }
}
