package com.google.android.material.circularreveal.cardview;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.b;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class CircularRevealCardView extends MaterialCardView implements b {
    @Override // com.google.android.material.circularreveal.b
    public void a() {
        throw null;
    }

    @Override // com.google.android.material.circularreveal.b
    public void b() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void draw(Canvas canvas) {
        super/*android.view.View*/.draw(canvas);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        throw null;
    }

    @Override // com.google.android.material.circularreveal.b
    public int getCircularRevealScrimColor() {
        throw null;
    }

    @Override // com.google.android.material.circularreveal.b
    public b.e getRevealInfo() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isOpaque() {
        return super/*android.view.View*/.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.b
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        throw null;
    }

    @Override // com.google.android.material.circularreveal.b
    public void setCircularRevealScrimColor(int i) {
        throw null;
    }

    @Override // com.google.android.material.circularreveal.b
    public void setRevealInfo(b.e eVar) {
        throw null;
    }
}
