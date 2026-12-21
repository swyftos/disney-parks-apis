package p333z6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.google.maps.android.R$drawable;

/* JADX INFO: compiled from: BubbleDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f61321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Drawable f61322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61323c = -1;

    public a(Context context) {
        this.f61322b = androidx.core.content.a.e(context, R$drawable.amu_bubble_mask);
        this.f61321a = androidx.core.content.a.e(context, R$drawable.amu_bubble_shadow);
    }

    public void a(int i10) {
        this.f61323c = i10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f61322b.draw(canvas);
        canvas.drawColor(this.f61323c, PorterDuff.Mode.SRC_IN);
        this.f61321a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f61322b.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        this.f61322b.setBounds(i10, i11, i12, i13);
        this.f61321a.setBounds(i10, i11, i12, i13);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        this.f61322b.setBounds(rect);
        this.f61321a.setBounds(rect);
    }
}
