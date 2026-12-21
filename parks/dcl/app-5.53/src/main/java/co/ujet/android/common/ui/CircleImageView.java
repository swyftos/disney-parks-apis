package co.ujet.android.common.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import co.ujet.android.R;
import co.ujet.android.internal.Configuration;
import co.ujet.android.ui.util.DesignUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CircleImageView extends AppCompatImageView {
    public static final ImageView.ScaleType u = ImageView.ScaleType.CENTER_CROP;
    public final RectF a;
    public final RectF b;
    public final Matrix c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public int g;
    public int h;
    public final int i;
    public Bitmap j;
    public BitmapShader k;
    public int l;
    public int m;
    public float n;
    public float o;
    public ColorFilter p;
    public final boolean q;
    public boolean r;
    public boolean s;
    public boolean t;

    /* JADX WARN: Multi-variable type inference failed */
    public CircleImageView(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Paint();
        this.e = new Paint();
        this.f = new Paint();
        this.g = -16777216;
        this.h = 0;
        this.i = 0;
        super/*android.widget.ImageView*/.setScaleType(u);
        this.q = true;
        if (this.r) {
            b();
            this.r = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        this.j = this.t ? null : DesignUtil.getBitmapFromDrawable(getDrawable());
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float fWidth;
        float fWidth2;
        int i;
        if (!this.q) {
            this.r = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.j == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.j;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.k = new BitmapShader(bitmap, tileMode, tileMode);
        this.d.setAntiAlias(true);
        this.d.setShader(this.k);
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setAntiAlias(true);
        this.e.setColor(this.g);
        this.e.setStrokeWidth(this.h);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setAntiAlias(true);
        this.f.setColor(this.i);
        this.m = this.j.getHeight();
        this.l = this.j.getWidth();
        RectF rectF = this.b;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMin = Math.min(width, height);
        float paddingLeft = ((width - iMin) / 2.0f) + getPaddingLeft();
        float paddingTop = ((height - iMin) / 2.0f) + getPaddingTop();
        float f = iMin;
        rectF.set(new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop));
        this.o = Math.min((this.b.height() - this.h) / 2.0f, (this.b.width() - this.h) / 2.0f);
        this.a.set(this.b);
        if (!this.s && (i = this.h) > 0) {
            float f2 = i - 1.0f;
            this.a.inset(f2, f2);
        }
        this.n = Math.min(this.a.height() / 2.0f, this.a.width() / 2.0f);
        Paint paint = this.d;
        if (paint != null) {
            paint.setColorFilter(this.p);
        }
        this.c.set(null);
        float fHeight = 0.0f;
        if (this.a.height() * this.l > this.a.width() * this.m) {
            fWidth = this.a.height() / this.m;
            fWidth2 = (this.a.width() - (this.l * fWidth)) * 0.5f;
        } else {
            fWidth = this.a.width() / this.l;
            fWidth2 = 0.0f;
            fHeight = (this.a.height() - (this.m * fWidth)) * 0.5f;
        }
        this.c.setScale(fWidth, fWidth);
        Matrix matrix = this.c;
        RectF rectF2 = this.a;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF2.left, ((int) (fHeight + 0.5f)) + rectF2.top);
        this.k.setLocalMatrix(this.c);
        invalidate();
    }

    public int getBorderColor() {
        return this.g;
    }

    public int getBorderWidth() {
        return this.h;
    }

    public ColorFilter getColorFilter() {
        return this.p;
    }

    public ImageView.ScaleType getScaleType() {
        return u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onDraw(Canvas canvas) {
        if (this.t) {
            super/*android.view.View*/.onDraw(canvas);
            return;
        }
        if (this.j == null) {
            return;
        }
        if (Configuration.Companion.a().o) {
            canvas.drawBitmap(this.j, this.c, this.d);
            return;
        }
        if (this.i != 0) {
            canvas.drawCircle(this.a.centerX(), this.a.centerY(), this.n, this.f);
        }
        canvas.drawCircle(this.a.centerX(), this.a.centerY(), this.n, this.d);
        if (this.h > 0) {
            canvas.drawCircle(this.b.centerX(), this.b.centerY(), this.o, this.e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.onSizeChanged(i, i2, i3, i4);
        b();
    }

    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderColor(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        this.e.setColor(i);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.s) {
            return;
        }
        this.s = z;
        b();
    }

    public void setBorderWidth(int i) {
        if (i == this.h) {
            return;
        }
        this.h = i;
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.p) {
            return;
        }
        this.p = colorFilter;
        Paint paint = this.d;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.t == z) {
            return;
        }
        this.t = z;
        a();
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    public void setImageResource(int i) {
        super.setImageResource(i);
        a();
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPadding(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.setPadding(i, i2, i3, i4);
        b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.setPaddingRelative(i, i2, i3, i4);
        b();
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == u) {
            return;
        }
        throw new IllegalArgumentException("ScaleType " + scaleType + " not supported.");
    }

    public void setTint(int i) {
        setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(i, BlendModeCompat.SRC_IN));
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Paint();
        this.e = new Paint();
        this.f = new Paint();
        this.g = -16777216;
        this.h = 0;
        this.i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UjetCircleImageView, i, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.UjetCircleImageView_ujet_civ_border_width, 0);
        this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetCircleImageView_ujet_civ_border_color, -16777216);
        this.s = typedArrayObtainStyledAttributes.getBoolean(R.styleable.UjetCircleImageView_ujet_civ_border_overlay, false);
        this.i = typedArrayObtainStyledAttributes.getColor(R.styleable.UjetCircleImageView_ujet_civ_fill_color, 0);
        typedArrayObtainStyledAttributes.recycle();
        super/*android.widget.ImageView*/.setScaleType(u);
        this.q = true;
        if (this.r) {
            b();
            this.r = false;
        }
    }
}
