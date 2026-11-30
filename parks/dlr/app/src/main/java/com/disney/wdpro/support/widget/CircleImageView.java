package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class CircleImageView extends AppCompatImageView {
    private static final int SHADOW_COLOR = -16777216;
    private static final float SHADOW_DX = 0.0f;
    private static final float SHADOW_DY = 2.0f;
    private static final boolean SHADOW_ENABLED = false;
    private static final float SHADOW_RADIUS = 4.0f;
    private static final String TAG = "CircleImageView";
    private int borderWidth;
    private int canvasSize;
    private boolean hasBorder;
    private boolean hasSelector;
    private Bitmap image;
    private boolean isSelected;
    private Paint paint;
    private Paint paintBorder;
    private Paint paintSelectorBorder;
    private ColorFilter selectorFilter;
    private int selectorStrokeWidth;
    private BitmapShader shader;
    private int shadowColor;
    private float shadowDx;
    private float shadowDy;
    private boolean shadowEnabled;
    private float shadowRadius;

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h70.n.CircularImageViewStyle_circularImageViewDefault);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(Context context, AttributeSet attributeSet, int i) {
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.paintBorder = paint2;
        paint2.setAntiAlias(true);
        this.paintBorder.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.paintSelectorBorder = paint3;
        paint3.setAntiAlias(true);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h70.n.CircleImageView, i, 0);
        this.hasBorder = typedArrayObtainStyledAttributes.getBoolean(h70.n.CircleImageView_civ_border, false);
        this.hasSelector = typedArrayObtainStyledAttributes.getBoolean(h70.n.CircleImageView_civ_selector, false);
        this.shadowEnabled = typedArrayObtainStyledAttributes.getBoolean(h70.n.CircleImageView_civ_shadow, false);
        if (this.hasBorder) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(h70.n.CircleImageView_civ_borderWidth, (int) ((context.getResources().getDisplayMetrics().density * SHADOW_DY) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(h70.n.CircleImageView_civ_borderColor, -1));
        }
        if (this.hasSelector) {
            int i2 = (int) ((context.getResources().getDisplayMetrics().density * SHADOW_DY) + 0.5f);
            setSelectorColor(typedArrayObtainStyledAttributes.getColor(h70.n.CircleImageView_civ_selectorColor, 0));
            setSelectorStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(h70.n.CircleImageView_civ_selectorStrokeWidth, i2));
            setSelectorStrokeColor(typedArrayObtainStyledAttributes.getColor(h70.n.CircleImageView_civ_selectorStrokeColor, -16776961));
        }
        if (this.shadowEnabled) {
            this.shadowRadius = typedArrayObtainStyledAttributes.getFloat(h70.n.CircleImageView_civ_shadowRadius, 4.0f);
            this.shadowDx = typedArrayObtainStyledAttributes.getFloat(h70.n.CircleImageView_civ_shadowDx, 0.0f);
            this.shadowDy = typedArrayObtainStyledAttributes.getFloat(h70.n.CircleImageView_civ_shadowDy, SHADOW_DY);
            this.shadowColor = typedArrayObtainStyledAttributes.getColor(h70.n.CircleImageView_civ_shadowColor, SHADOW_COLOR);
            setShadowEnabled(true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private int e(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.canvasSize;
        }
        return size + 2;
    }

    private int f(int i) {
        int mode = View.MeasureSpec.getMode(i);
        return (mode == 1073741824 || mode == Integer.MIN_VALUE) ? View.MeasureSpec.getSize(i) : this.canvasSize;
    }

    private void h() {
        float f = this.shadowEnabled ? this.shadowRadius : 0.0f;
        this.paintBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
        this.paintSelectorBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
    }

    public Bitmap c(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            this.isSelected = false;
            return super/*android.view.View*/.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.isSelected = true;
        } else if (action == 1 || action == 3 || action == 4 || action == 8) {
            this.isSelected = false;
        }
        invalidate();
        return super/*android.view.View*/.dispatchTouchEvent(motionEvent);
    }

    public void g() {
        if (this.image == null) {
            return;
        }
        Bitmap bitmap = this.image;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.shader = new BitmapShader(bitmap, tileMode, tileMode);
        if (this.canvasSize == this.image.getWidth() && this.canvasSize == this.image.getHeight()) {
            return;
        }
        Matrix matrix = new Matrix();
        float width = this.canvasSize / this.image.getWidth();
        matrix.setScale(width, width);
        this.shader.setLocalMatrix(matrix);
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        Bitmap bitmap = this.image;
        if (bitmap == null || bitmap.getHeight() == 0 || this.image.getWidth() == 0) {
            return;
        }
        int i4 = this.canvasSize;
        int iMin = Math.min(getWidth(), getHeight());
        this.canvasSize = iMin;
        if (i4 != iMin) {
            g();
        }
        this.paint.setShader(this.shader);
        int i5 = this.canvasSize;
        int i6 = i5 / 2;
        if (!this.hasSelector || !this.isSelected) {
            if (this.hasBorder) {
                i2 = this.borderWidth;
                i3 = (i5 - (i2 * 2)) / 2;
                this.paint.setColorFilter(null);
                float f = i2 / SHADOW_DY;
                float f2 = 0.0f + f;
                int i7 = this.canvasSize;
                canvas2 = canvas;
                canvas2.drawArc(new RectF(f2, f2, i7 - f, i7 - f), 360.0f, 360.0f, false, this.paintBorder);
            } else {
                canvas2 = canvas;
                this.paint.setColorFilter(null);
                i = 0;
            }
            float f3 = i6 + i;
            canvas2.drawCircle(f3, f3, (this.canvasSize - (i * 2)) / SHADOW_DY, this.paint);
        }
        i2 = this.selectorStrokeWidth;
        int i8 = i2 * 2;
        i3 = (i5 - i8) / 2;
        this.paint.setColorFilter(this.selectorFilter);
        float f4 = i2;
        float f5 = i3 + f4;
        canvas.drawCircle(f5, f5, (((this.canvasSize - i8) / SHADOW_DY) + f4) - 4.0f, this.paintSelectorBorder);
        canvas2 = canvas;
        i = i2;
        i6 = i3;
        float f6 = i6 + i;
        canvas2.drawCircle(f6, f6, (this.canvasSize - (i * 2)) / SHADOW_DY, this.paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(f(i), e(i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderColor(int i) {
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderWidth(int i) {
        this.borderWidth = i;
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setStrokeWidth(i);
        }
        requestLayout();
        invalidate();
    }

    public void setIconModeEnabled(boolean z) {
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.image = bitmap;
        if (this.canvasSize > 0) {
            g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.image = c(getDrawable());
        if (this.canvasSize > 0) {
            g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.image = c(getDrawable());
        if (this.canvasSize > 0) {
            g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.image = c(getDrawable());
        if (this.canvasSize > 0) {
            g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorColor(int i) {
        this.selectorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorStrokeColor(int i) {
        Paint paint = this.paintSelectorBorder;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorStrokeWidth(int i) {
        this.selectorStrokeWidth = i;
        requestLayout();
        invalidate();
    }

    public void setShadowEnabled(boolean z) {
        this.shadowEnabled = z;
        h();
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(context, attributeSet, i);
    }
}
