package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.f;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f6803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f6805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f6806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Path f6810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ViewOutlineProvider f6811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    RectF f6812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Drawable[] f6813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LayerDrawable f6814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f6815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    float f6816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    float f6817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f6818p;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterView.this.getWidth();
            int height = ImageFilterView.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f6808f) / 2.0f);
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f6809g);
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float[] f6821a = new float[20];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ColorMatrix f6822b = new ColorMatrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorMatrix f6823c = new ColorMatrix();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f6824d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f6825e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f6826f = 1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f6827g = 1.0f;

        c() {
        }

        private void a(float f6) {
            float[] fArr = this.f6821a;
            fArr[0] = f6;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f6;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void b(float f6) {
            float f7 = 1.0f - f6;
            float f8 = 0.2999f * f7;
            float f9 = 0.587f * f7;
            float f10 = f7 * 0.114f;
            float[] fArr = this.f6821a;
            fArr[0] = f8 + f6;
            fArr[1] = f9;
            fArr[2] = f10;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f8;
            fArr[6] = f9 + f6;
            fArr[7] = f10;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f8;
            fArr[11] = f9;
            fArr[12] = f10 + f6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        private void d(float f6) {
            float fLog;
            float fPow;
            float fLog2;
            if (f6 <= 0.0f) {
                f6 = 0.01f;
            }
            float f7 = (5000.0f / f6) / 100.0f;
            if (f7 > 66.0f) {
                double d6 = f7 - 60.0f;
                fPow = ((float) Math.pow(d6, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d6, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f7)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f7 < 66.0f) {
                fLog2 = f7 > 19.0f ? (((float) Math.log(f7 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f6821a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        void c(ImageView imageView) {
            boolean z5;
            this.f6822b.reset();
            float f6 = this.f6825e;
            boolean z6 = true;
            if (f6 != 1.0f) {
                b(f6);
                this.f6822b.set(this.f6821a);
                z5 = true;
            } else {
                z5 = false;
            }
            float f7 = this.f6826f;
            if (f7 != 1.0f) {
                this.f6823c.setScale(f7, f7, f7, 1.0f);
                this.f6822b.postConcat(this.f6823c);
                z5 = true;
            }
            float f8 = this.f6827g;
            if (f8 != 1.0f) {
                d(f8);
                this.f6823c.set(this.f6821a);
                this.f6822b.postConcat(this.f6823c);
                z5 = true;
            }
            float f9 = this.f6824d;
            if (f9 != 1.0f) {
                a(f9);
                this.f6823c.set(this.f6821a);
                this.f6822b.postConcat(this.f6823c);
            } else {
                z6 = z5;
            }
            if (z6) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f6822b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6803a = new c();
        this.f6804b = true;
        this.f6805c = null;
        this.f6806d = null;
        this.f6807e = 0.0f;
        this.f6808f = 0.0f;
        this.f6809g = Float.NaN;
        this.f6813k = new Drawable[2];
        this.f6815m = Float.NaN;
        this.f6816n = Float.NaN;
        this.f6817o = Float.NaN;
        this.f6818p = Float.NaN;
        e(context, attributeSet);
    }

    private void e(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.f6805c = typedArrayObtainStyledAttributes.getDrawable(f.ImageFilterView_altSrc);
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == f.ImageFilterView_crossfade) {
                    this.f6807e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == f.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == f.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == f.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == f.ImageFilterView_brightness) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == f.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == f.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == f.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f6804b));
                } else if (index == f.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f6815m));
                } else if (index == f.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f6816n));
                } else if (index == f.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f6818p));
                } else if (index == f.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f6817o));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f6806d = drawable;
            if (this.f6805c == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f6806d = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.f6813k;
                    Drawable drawableMutate = drawable2.mutate();
                    this.f6806d = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.f6813k;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f6806d = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.f6813k[1] = this.f6805c.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.f6813k);
            this.f6814l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f6807e * 255.0f));
            if (!this.f6804b) {
                this.f6814l.getDrawable(0).setAlpha((int) ((1.0f - this.f6807e) * 255.0f));
            }
            super.setImageDrawable(this.f6814l);
        }
    }

    private void f() {
        if (Float.isNaN(this.f6815m) && Float.isNaN(this.f6816n) && Float.isNaN(this.f6817o) && Float.isNaN(this.f6818p)) {
            return;
        }
        float f6 = Float.isNaN(this.f6815m) ? 0.0f : this.f6815m;
        float f7 = Float.isNaN(this.f6816n) ? 0.0f : this.f6816n;
        float f8 = Float.isNaN(this.f6817o) ? 1.0f : this.f6817o;
        float f9 = Float.isNaN(this.f6818p) ? 0.0f : this.f6818p;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f10 = f8 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f10, f10);
        float f11 = intrinsicWidth * f10;
        float f12 = f10 * intrinsicHeight;
        matrix.postTranslate((((f6 * (width - f11)) + width) - f11) * 0.5f, (((f7 * (height - f12)) + height) - f12) * 0.5f);
        matrix.postRotate(f9, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void g() {
        if (Float.isNaN(this.f6815m) && Float.isNaN(this.f6816n) && Float.isNaN(this.f6817o) && Float.isNaN(this.f6818p)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            f();
        }
    }

    private void setOverlay(boolean z5) {
        this.f6804b = z5;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f6803a.f6824d;
    }

    public float getContrast() {
        return this.f6803a.f6826f;
    }

    public float getCrossfade() {
        return this.f6807e;
    }

    public float getImagePanX() {
        return this.f6815m;
    }

    public float getImagePanY() {
        return this.f6816n;
    }

    public float getImageRotate() {
        return this.f6818p;
    }

    public float getImageZoom() {
        return this.f6817o;
    }

    public float getRound() {
        return this.f6809g;
    }

    public float getRoundPercent() {
        return this.f6808f;
    }

    public float getSaturation() {
        return this.f6803a.f6825e;
    }

    public float getWarmth() {
        return this.f6803a.f6827g;
    }

    @Override // android.view.View
    public void layout(int i6, int i7, int i8, int i9) {
        super.layout(i6, i7, i8, i9);
        f();
    }

    public void setAltImageResource(int i6) {
        Drawable drawableMutate = j.a.b(getContext(), i6).mutate();
        this.f6805c = drawableMutate;
        Drawable[] drawableArr = this.f6813k;
        drawableArr[0] = this.f6806d;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f6813k);
        this.f6814l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f6807e);
    }

    public void setBrightness(float f6) {
        c cVar = this.f6803a;
        cVar.f6824d = f6;
        cVar.c(this);
    }

    public void setContrast(float f6) {
        c cVar = this.f6803a;
        cVar.f6826f = f6;
        cVar.c(this);
    }

    public void setCrossfade(float f6) {
        this.f6807e = f6;
        if (this.f6813k != null) {
            if (!this.f6804b) {
                this.f6814l.getDrawable(0).setAlpha((int) ((1.0f - this.f6807e) * 255.0f));
            }
            this.f6814l.getDrawable(1).setAlpha((int) (this.f6807e * 255.0f));
            super.setImageDrawable(this.f6814l);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f6805c == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f6806d = drawableMutate;
        Drawable[] drawableArr = this.f6813k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f6805c;
        LayerDrawable layerDrawable = new LayerDrawable(this.f6813k);
        this.f6814l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f6807e);
    }

    public void setImagePanX(float f6) {
        this.f6815m = f6;
        g();
    }

    public void setImagePanY(float f6) {
        this.f6816n = f6;
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i6) {
        if (this.f6805c == null) {
            super.setImageResource(i6);
            return;
        }
        Drawable drawableMutate = j.a.b(getContext(), i6).mutate();
        this.f6806d = drawableMutate;
        Drawable[] drawableArr = this.f6813k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f6805c;
        LayerDrawable layerDrawable = new LayerDrawable(this.f6813k);
        this.f6814l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f6807e);
    }

    public void setImageRotate(float f6) {
        this.f6818p = f6;
        g();
    }

    public void setImageZoom(float f6) {
        this.f6817o = f6;
        g();
    }

    public void setRound(float f6) {
        if (Float.isNaN(f6)) {
            this.f6809g = f6;
            float f7 = this.f6808f;
            this.f6808f = -1.0f;
            setRoundPercent(f7);
            return;
        }
        boolean z5 = this.f6809g != f6;
        this.f6809g = f6;
        if (f6 != 0.0f) {
            if (this.f6810h == null) {
                this.f6810h = new Path();
            }
            if (this.f6812j == null) {
                this.f6812j = new RectF();
            }
            if (this.f6811i == null) {
                b bVar = new b();
                this.f6811i = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.f6812j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f6810h.reset();
            Path path = this.f6810h;
            RectF rectF = this.f6812j;
            float f8 = this.f6809g;
            path.addRoundRect(rectF, f8, f8, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f6) {
        boolean z5 = this.f6808f != f6;
        this.f6808f = f6;
        if (f6 != 0.0f) {
            if (this.f6810h == null) {
                this.f6810h = new Path();
            }
            if (this.f6812j == null) {
                this.f6812j = new RectF();
            }
            if (this.f6811i == null) {
                a aVar = new a();
                this.f6811i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f6808f) / 2.0f;
            this.f6812j.set(0.0f, 0.0f, width, height);
            this.f6810h.reset();
            this.f6810h.addRoundRect(this.f6812j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z5) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f6) {
        c cVar = this.f6803a;
        cVar.f6825e = f6;
        cVar.c(this);
    }

    public void setWarmth(float f6) {
        c cVar = this.f6803a;
        cVar.f6827g = f6;
        cVar.c(this);
    }
}
