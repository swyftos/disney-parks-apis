package com.disney.wdpro.support.widget;

import android.annotation.TargetApi;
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
import android.widget.ImageView;
import com.disney.wdpro.support.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class CircleImageView extends ImageView {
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
    private boolean isUnCircle;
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

    public CircleImageView(Context context) {
        this(context, null, R.styleable.CircularImageViewStyle_circularImageViewDefault);
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.styleable.CircularImageViewStyle_circularImageViewDefault);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i);
    }

    @TargetApi(21)
    public CircleImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleImageView, i, 0);
        this.hasBorder = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civ_border, false);
        this.hasSelector = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civ_selector, false);
        this.shadowEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civ_shadow, false);
        if (this.hasBorder) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.CircleImageView_civ_borderWidth, (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_borderColor, -1));
        }
        if (this.hasSelector) {
            int i2 = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
            setSelectorColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_selectorColor, 0));
            setSelectorStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.CircleImageView_civ_selectorStrokeWidth, i2));
            setSelectorStrokeColor(typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_selectorStrokeColor, -16776961));
        }
        if (this.shadowEnabled) {
            this.shadowRadius = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircleImageView_civ_shadowRadius, 4.0f);
            this.shadowDx = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircleImageView_civ_shadowDx, 0.0f);
            this.shadowDy = typedArrayObtainStyledAttributes.getFloat(R.styleable.CircleImageView_civ_shadowDy, 2.0f);
            this.shadowColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_shadowColor, SHADOW_COLOR);
            setShadowEnabled(true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.canvasSize;
        }
        return size + 2;
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        return (mode == 1073741824 || mode == Integer.MIN_VALUE) ? View.MeasureSpec.getSize(i) : this.canvasSize;
    }

    private void updateShadow() {
        float f = this.shadowEnabled ? this.shadowRadius : 0.0f;
        this.paintBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
        this.paintSelectorBorder.setShadowLayer(f, this.shadowDx, this.shadowDy, this.shadowColor);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            this.isSelected = false;
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.isSelected = true;
        } else if (action == 1 || action == 3 || action == 4 || action == 8) {
            this.isSelected = false;
        }
        invalidate();
        return super.dispatchTouchEvent(motionEvent);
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
            }
        }
        return null;
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.isSelected;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int i2;
        int i3;
        if (this.isUnCircle) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmap = this.image;
        if (bitmap == null || bitmap.getHeight() == 0 || this.image.getWidth() == 0) {
            return;
        }
        int i4 = this.canvasSize;
        int width = getWidth() < getHeight() ? getWidth() : getHeight();
        this.canvasSize = width;
        if (i4 != width) {
            updateBitmapShader();
        }
        this.paint.setShader(this.shader);
        int i5 = this.canvasSize;
        int i6 = i5 / 2;
        if (!this.hasSelector || !this.isSelected) {
            if (this.hasBorder) {
                i2 = this.borderWidth;
                i3 = (i5 - (i2 * 2)) / 2;
                this.paint.setColorFilter(null);
                int i7 = i2 / 2;
                float f = i7;
                int i8 = this.canvasSize;
                canvas2 = canvas;
                canvas2.drawArc(new RectF(f, f, i8 - i7, i8 - i7), 360.0f, 360.0f, false, this.paintBorder);
            } else {
                canvas2 = canvas;
                this.paint.setColorFilter(null);
                i = 0;
            }
            float f2 = i6 + i;
            canvas2.drawCircle(f2, f2, (this.canvasSize - (i * 2)) / 2.0f, this.paint);
        }
        i2 = this.selectorStrokeWidth;
        int i9 = i2 * 2;
        i3 = (i5 - i9) / 2;
        this.paint.setColorFilter(this.selectorFilter);
        float f3 = i3 + i2;
        canvas.drawCircle(f3, f3, (((this.canvasSize - i9) / 2.0f) + i2) - 4.0f, this.paintSelectorBorder);
        canvas2 = canvas;
        i = i2;
        i6 = i3;
        float f4 = i6 + i;
        canvas2.drawCircle(f4, f4, (this.canvasSize - (i * 2)) / 2.0f, this.paint);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    public void setBorderColor(int i) {
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.borderWidth = i;
        Paint paint = this.paintBorder;
        if (paint != null) {
            paint.setStrokeWidth(i);
        }
        requestLayout();
        invalidate();
    }

    public void setHasBorder(boolean z) {
        this.hasBorder = z;
    }

    public void setIconModeEnabled(boolean z) {
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.image = bitmap;
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.image = drawableToBitmap(getDrawable());
        if (this.canvasSize > 0) {
            updateBitmapShader();
        }
    }

    public void setSelectorColor(int i) {
        this.selectorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        invalidate();
    }

    public void setSelectorStrokeColor(int i) {
        Paint paint = this.paintSelectorBorder;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidate();
    }

    public void setSelectorStrokeWidth(int i) {
        this.selectorStrokeWidth = i;
        requestLayout();
        invalidate();
    }

    public void setShadow(float f, float f2, float f3, int i) {
        this.shadowRadius = f;
        this.shadowDx = f2;
        this.shadowDy = f3;
        this.shadowColor = i;
        updateShadow();
    }

    public void setShadowEnabled(boolean z) {
        this.shadowEnabled = z;
        updateShadow();
    }

    public void setUnCircle(boolean z) {
        this.isUnCircle = z;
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
}
