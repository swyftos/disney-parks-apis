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
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CircleImageView extends AppCompatImageView {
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

    public void setIconModeEnabled(boolean e) {
    }

    public CircleImageView(Context context, AttributeSet attrs) {
        this(context, attrs, R$styleable.CircularImageViewStyle_circularImageViewDefault);
    }

    public CircleImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs, defStyleAttr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init(Context context, AttributeSet attrs, int defStyle) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.CircleImageView, defStyle, 0);
        this.hasBorder = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleImageView_civ_border, false);
        this.hasSelector = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleImageView_civ_selector, false);
        this.shadowEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleImageView_civ_shadow, false);
        if (this.hasBorder) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.CircleImageView_civ_borderWidth, (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_borderColor, -1));
        }
        if (this.hasSelector) {
            int i = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
            setSelectorColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_selectorColor, 0));
            setSelectorStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.CircleImageView_civ_selectorStrokeWidth, i));
            setSelectorStrokeColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_selectorStrokeColor, -16776961));
        }
        if (this.shadowEnabled) {
            this.shadowRadius = typedArrayObtainStyledAttributes.getFloat(R$styleable.CircleImageView_civ_shadowRadius, 4.0f);
            this.shadowDx = typedArrayObtainStyledAttributes.getFloat(R$styleable.CircleImageView_civ_shadowDx, 0.0f);
            this.shadowDy = typedArrayObtainStyledAttributes.getFloat(R$styleable.CircleImageView_civ_shadowDy, 2.0f);
            this.shadowColor = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_shadowColor, -16777216);
            setShadowEnabled(true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderWidth(int borderWidth) {
        this.borderWidth = borderWidth;
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setStrokeWidth(borderWidth);
        }
        requestLayout();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBorderColor(int borderColor) {
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setColor(borderColor);
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorColor(int selectorColor) {
        this.selectorFilter = new PorterDuffColorFilter(selectorColor, PorterDuff.Mode.SRC_ATOP);
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorStrokeWidth(int selectorStrokeWidth) {
        this.selectorStrokeWidth = selectorStrokeWidth;
        requestLayout();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectorStrokeColor(int selectorStrokeColor) {
        Paint paint = this.paintSelectorBorder;
        if (paint != null) {
            paint.setColor(selectorStrokeColor);
        }
        invalidate();
    }

    public void setShadowEnabled(boolean enabled) {
        this.shadowEnabled = enabled;
        updateShadow();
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
            updateBitmapShader();
        }
        this.paint.setShader(this.shader);
        int i5 = this.canvasSize;
        int i6 = i5 / 2;
        if (this.hasSelector && this.isSelected) {
            i2 = this.selectorStrokeWidth;
            int i7 = i2 * 2;
            i3 = (i5 - i7) / 2;
            this.paint.setColorFilter(this.selectorFilter);
            float f = i2;
            float f2 = i3 + f;
            canvas.drawCircle(f2, f2, (((this.canvasSize - i7) / 2.0f) + f) - 4.0f, this.paintSelectorBorder);
            canvas2 = canvas;
        } else {
            if (this.hasBorder) {
                i2 = this.borderWidth;
                i3 = (i5 - (i2 * 2)) / 2;
                this.paint.setColorFilter(null);
                float f3 = i2 / 2.0f;
                float f4 = 0.0f + f3;
                int i8 = this.canvasSize;
                canvas2 = canvas;
                canvas2.drawArc(new RectF(f4, f4, i8 - f3, i8 - f3), 360.0f, 360.0f, false, this.paintBorder);
            } else {
                canvas2 = canvas;
                this.paint.setColorFilter(null);
                i = 0;
            }
            float f5 = i6 + i;
            canvas2.drawCircle(f5, f5, (this.canvasSize - (i * 2)) / 2.0f, this.paint);
        }
        i = i2;
        i6 = i3;
        float f6 = i6 + i;
        canvas2.drawCircle(f6, f6, (this.canvasSize - (i * 2)) / 2.0f, this.paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (!isClickable()) {
            this.isSelected = false;
            return super/*android.view.View*/.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.isSelected = true;
        } else if (action == 1 || action == 3 || action == 4 || action == 8) {
            this.isSelected = false;
        }
        invalidate();
        return super/*android.view.View*/.dispatchTouchEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    public void setImageBitmap(Bitmap bm) {
        super.setImageBitmap(bm);
        this.image = bm;
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(measureWidth(widthMeasureSpec), measureHeight(heightMeasureSpec));
    }

    private int measureWidth(int measureSpec) {
        int mode = View.MeasureSpec.getMode(measureSpec);
        return (mode == 1073741824 || mode == Integer.MIN_VALUE) ? View.MeasureSpec.getSize(measureSpec) : this.canvasSize;
    }

    private int measureHeight(int measureSpecHeight) {
        int mode = View.MeasureSpec.getMode(measureSpecHeight);
        int size = View.MeasureSpec.getSize(measureSpecHeight);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.canvasSize;
        }
        return size + 2;
    }

    private void updateShadow() {
        float f = this.shadowEnabled ? this.shadowRadius : 0.0f;
        this.paintBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
        this.paintSelectorBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
    }

    public Bitmap drawableToBitmap(Drawable drawable) {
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
                DLog.e(TAG, "Encountered OutOfMemoryError while generating bitmap!");
            }
        }
        return null;
    }

    public void updateBitmapShader() {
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
}
