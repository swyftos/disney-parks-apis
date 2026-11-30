package com.disney.wdpro.tangram_ui.basicCell.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import com.disney.wdpro.tangram_ui.R;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\u0014H\u0002J\u0018\u0010,\u001a\u00020*2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0014J(\u0010/\u001a\u00020*2\u0006\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\nH\u0014J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u000206H\u0014J\b\u00107\u001a\u00020*H\u0002J\u0012\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;H\u0002J\u0010\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\nH\u0002J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\nJ\u000e\u0010C\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010D\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010E\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010F\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010G\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010H\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010I\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\nJ\u0018\u0010J\u001a\u00020*2\u0006\u0010K\u001a\u00020\n2\b\b\u0001\u0010L\u001a\u00020\nR\u0014\u0010\f\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/widget/RoundedCornerWithBorderImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageTypeCircle", "getImageTypeCircle", "()I", "imageTypeRound", "getImageTypeRound", "imageTypeOval", "getImageTypeOval", "leftTopCornerRadius", "", "rightTopCornerRadius", "leftBottomCornerRadius", "rightBottomCornerRadius", "roundRadius", UIProperty.borderWidth, UIProperty.cornerRadius, "progressColor", UIProperty.borderColor, "viewWidth", "borderProgress", "imageViewType", "bitmapPaint", "Landroid/graphics/Paint;", "borderPaint", "bitmapShader", "Landroid/graphics/BitmapShader;", "roundRect", "Landroid/graphics/RectF;", "matrixClass", "Landroid/graphics/Matrix;", "initPaint", "", "getHalfBorderWidth", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "w", "h", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setUpShader", "drawableToBitmap", "Landroid/graphics/Bitmap;", "drawable", "Landroid/graphics/drawable/Drawable;", "setRoundPath", "roundPath", "Landroid/graphics/Path;", "dp2px", "dpVal", "setType", "imageType", "setCornerRadius", "setLeftTopCornerRadius", "setRightTopCornerRadius", "setLeftBottomCornerRadius", "setRightBottomCornerRadius", "setBorderWidth", "setBorderColor", "setProgress", NotificationCompat.CATEGORY_PROGRESS, "color", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RoundedCornerWithBorderImageView extends AppCompatImageView {
    private Paint bitmapPaint;
    private BitmapShader bitmapShader;
    private int borderColor;
    private Paint borderPaint;
    private int borderProgress;
    private float borderWidth;
    private float cornerRadius;
    private final int imageTypeCircle;
    private final int imageTypeOval;
    private final int imageTypeRound;
    private int imageViewType;
    private float leftBottomCornerRadius;
    private float leftTopCornerRadius;
    private Matrix matrixClass;
    private int progressColor;
    private float rightBottomCornerRadius;
    private float rightTopCornerRadius;
    private float roundRadius;
    private RectF roundRect;
    private int viewWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedCornerWithBorderImageView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageTypeRound = 1;
        this.imageTypeOval = 2;
        this.borderWidth = dp2px(2);
        this.cornerRadius = dp2px(8);
        this.imageViewType = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedCornerWithBorderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageTypeRound = 1;
        this.imageTypeOval = 2;
        this.borderWidth = dp2px(2);
        this.cornerRadius = dp2px(8);
        this.imageViewType = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"CustomViewStyleable"})
    public RoundedCornerWithBorderImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageTypeRound = 1;
        this.imageTypeOval = 2;
        this.borderWidth = dp2px(2);
        this.cornerRadius = dp2px(8);
        this.imageViewType = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundedCornerWithBorderImageViewStyle, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.imageViewType = typedArrayObtainStyledAttributes.getInt(R.styleable.RoundedCornerWithBorderImageViewStyle_imageViewStyle, 1);
        this.borderColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundedCornerWithBorderImageViewStyle_border_color, 0);
        this.borderWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_border_width, dp2px(4));
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_corner_radius, dp2px(8));
        this.leftTopCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_leftTop_corner_radius, 0.0f);
        this.leftBottomCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_leftBottom_corner_radius, 0.0f);
        this.rightTopCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_rightTop_corner_radius, 0.0f);
        this.rightBottomCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedCornerWithBorderImageViewStyle_rightBottom_corner_radius, 0.0f);
        this.progressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundedCornerWithBorderImageViewStyle_progress_color, -1);
        this.borderProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.RoundedCornerWithBorderImageViewStyle_progress_border, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final int dp2px(int dpVal) {
        return (int) TypedValue.applyDimension(1, dpVal, getResources().getDisplayMetrics());
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private final float getHalfBorderWidth() {
        return this.borderWidth / 2;
    }

    private final void initPaint() {
        Paint paint = new Paint();
        this.bitmapPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.borderPaint = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = this.borderPaint;
        Paint paint4 = null;
        if (paint3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint3 = null;
        }
        paint3.setStyle(Paint.Style.STROKE);
        Paint paint5 = this.borderPaint;
        if (paint5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint5 = null;
        }
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = this.borderPaint;
        if (paint6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint6 = null;
        }
        paint6.setColor(this.borderColor);
        Paint paint7 = this.borderPaint;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
        } else {
            paint4 = paint7;
        }
        paint4.setStrokeWidth(this.borderWidth);
    }

    private final void setRoundPath(Path roundPath) {
        roundPath.reset();
        RectF rectF = null;
        if (this.leftTopCornerRadius == 0.0f && this.leftBottomCornerRadius == 0.0f && this.rightTopCornerRadius == 0.0f && this.rightBottomCornerRadius == 0.0f) {
            RectF rectF2 = this.roundRect;
            if (rectF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roundRect");
            } else {
                rectF = rectF2;
            }
            float f = this.cornerRadius;
            roundPath.addRoundRect(rectF, new float[]{f, f, f, f, f, f, f, f}, Path.Direction.CW);
            return;
        }
        RectF rectF3 = this.roundRect;
        if (rectF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roundRect");
        } else {
            rectF = rectF3;
        }
        float f2 = this.leftTopCornerRadius;
        float f3 = this.rightTopCornerRadius;
        float f4 = this.rightBottomCornerRadius;
        float f5 = this.leftBottomCornerRadius;
        roundPath.addRoundRect(rectF, new float[]{f2, f2, f3, f3, f4, f4, f5, f5}, Path.Direction.CW);
    }

    private final void setUpShader() {
        Bitmap bitmapDrawableToBitmap;
        Drawable drawable = getDrawable();
        if (drawable == null || (bitmapDrawableToBitmap = drawableToBitmap(drawable)) == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.bitmapShader = new BitmapShader(bitmapDrawableToBitmap, tileMode, tileMode);
        this.matrixClass = new Matrix();
        int i = this.imageViewType;
        float fMax = 1.0f;
        BitmapShader bitmapShader = null;
        if (i == this.imageTypeCircle) {
            fMax = (this.viewWidth * 1.0f) / Math.min(bitmapDrawableToBitmap.getWidth(), bitmapDrawableToBitmap.getHeight());
            float f = 2;
            float width = ((bitmapDrawableToBitmap.getWidth() * fMax) - this.viewWidth) / f;
            float height = ((bitmapDrawableToBitmap.getHeight() * fMax) - this.viewWidth) / f;
            Matrix matrix = this.matrixClass;
            if (matrix == null) {
                Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
                matrix = null;
            }
            matrix.setTranslate(-width, -height);
        } else if ((i == this.imageTypeRound || i == this.imageTypeOval) && (bitmapDrawableToBitmap.getWidth() != getWidth() || bitmapDrawableToBitmap.getHeight() != getHeight())) {
            fMax = Math.max((getWidth() * 1.0f) / bitmapDrawableToBitmap.getWidth(), (getHeight() * 1.0f) / bitmapDrawableToBitmap.getHeight());
            float f2 = 2;
            float width2 = ((bitmapDrawableToBitmap.getWidth() * fMax) - getWidth()) / f2;
            float height2 = ((bitmapDrawableToBitmap.getHeight() * fMax) - getHeight()) / f2;
            Matrix matrix2 = this.matrixClass;
            if (matrix2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
                matrix2 = null;
            }
            float f3 = -width2;
            float f4 = -height2;
            matrix2.setTranslate(f3, f4);
            Matrix matrix3 = this.matrixClass;
            if (matrix3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
                matrix3 = null;
            }
            matrix3.setTranslate(f3, f4);
        }
        Matrix matrix4 = this.matrixClass;
        if (matrix4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
            matrix4 = null;
        }
        matrix4.preScale(fMax, fMax);
        BitmapShader bitmapShader2 = this.bitmapShader;
        if (bitmapShader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapShader");
            bitmapShader2 = null;
        }
        Matrix matrix5 = this.matrixClass;
        if (matrix5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
            matrix5 = null;
        }
        bitmapShader2.setLocalMatrix(matrix5);
        BitmapShader bitmapShader3 = this.bitmapShader;
        if (bitmapShader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapShader");
            bitmapShader3 = null;
        }
        Matrix matrix6 = this.matrixClass;
        if (matrix6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("matrixClass");
            matrix6 = null;
        }
        bitmapShader3.setLocalMatrix(matrix6);
        Paint paint = this.bitmapPaint;
        if (paint == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
            paint = null;
        }
        BitmapShader bitmapShader4 = this.bitmapShader;
        if (bitmapShader4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapShader");
        } else {
            bitmapShader = bitmapShader4;
        }
        paint.setShader(bitmapShader);
    }

    public final int getImageTypeCircle() {
        return this.imageTypeCircle;
    }

    public final int getImageTypeOval() {
        return this.imageTypeOval;
    }

    public final int getImageTypeRound() {
        return this.imageTypeRound;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() == null) {
            return;
        }
        initPaint();
        setUpShader();
        int i = this.imageViewType;
        Paint paint2 = null;
        if (i == this.imageTypeRound) {
            Path path = new Path();
            setRoundPath(path);
            Paint paint3 = this.bitmapPaint;
            if (paint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
                paint3 = null;
            }
            canvas.drawPath(path, paint3);
            Paint paint4 = this.borderPaint;
            if (paint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            } else {
                paint2 = paint4;
            }
            canvas.drawPath(path, paint2);
            return;
        }
        if (i != this.imageTypeCircle) {
            RectF rectF = this.roundRect;
            if (rectF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roundRect");
                rectF = null;
            }
            Paint paint5 = this.bitmapPaint;
            if (paint5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
                paint5 = null;
            }
            canvas.drawOval(rectF, paint5);
            RectF rectF2 = this.roundRect;
            if (rectF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roundRect");
                rectF2 = null;
            }
            Paint paint6 = this.borderPaint;
            if (paint6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            } else {
                paint2 = paint6;
            }
            canvas.drawOval(rectF2, paint2);
            return;
        }
        float halfBorderWidth = this.roundRadius + getHalfBorderWidth();
        float halfBorderWidth2 = this.roundRadius + getHalfBorderWidth();
        float f = this.roundRadius;
        Paint paint7 = this.bitmapPaint;
        if (paint7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bitmapPaint");
            paint7 = null;
        }
        canvas.drawCircle(halfBorderWidth, halfBorderWidth2, f, paint7);
        float halfBorderWidth3 = this.roundRadius + getHalfBorderWidth();
        float halfBorderWidth4 = this.roundRadius + getHalfBorderWidth();
        float f2 = this.roundRadius;
        Paint paint8 = this.borderPaint;
        if (paint8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint8 = null;
        }
        canvas.drawCircle(halfBorderWidth3, halfBorderWidth4, f2, paint8);
        Paint paint9 = this.borderPaint;
        if (paint9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint9 = null;
        }
        paint9.setColor(this.progressColor);
        float f3 = 2;
        RectF rectF3 = new RectF(getHalfBorderWidth(), getHalfBorderWidth(), (this.roundRadius * f3) + getHalfBorderWidth(), (this.roundRadius * f3) + getHalfBorderWidth());
        float f4 = this.borderProgress;
        Paint paint10 = this.borderPaint;
        if (paint10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("borderPaint");
            paint = null;
        } else {
            paint = paint10;
        }
        canvas.drawArc(rectF3, -90.0f, f4, false, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.imageViewType == this.imageTypeCircle) {
            int iMin = Math.min(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            this.viewWidth = iMin;
            this.roundRadius = (iMin / 2) - getHalfBorderWidth();
            int i = this.viewWidth;
            setMeasuredDimension(i, i);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        int i = this.imageViewType;
        if (i == this.imageTypeRound || i == this.imageTypeOval) {
            this.roundRect = new RectF(getHalfBorderWidth(), getHalfBorderWidth(), w - getHalfBorderWidth(), h - getHalfBorderWidth());
        }
    }

    public final RoundedCornerWithBorderImageView setBorderColor(int borderColor) {
        if (this.borderColor != borderColor) {
            this.borderColor = borderColor;
            invalidate();
        }
        return this;
    }

    public final RoundedCornerWithBorderImageView setBorderWidth(int borderWidth) {
        if (this.borderWidth == dp2px(borderWidth)) {
            return this;
        }
        this.borderWidth = dp2px(borderWidth);
        invalidate();
        return this;
    }

    public final RoundedCornerWithBorderImageView setCornerRadius(int cornerRadius) {
        if (this.cornerRadius == dp2px(cornerRadius)) {
            return this;
        }
        this.cornerRadius = dp2px(cornerRadius);
        invalidate();
        return this;
    }

    public final RoundedCornerWithBorderImageView setLeftBottomCornerRadius(int cornerRadius) {
        if (this.leftBottomCornerRadius == dp2px(cornerRadius)) {
            return this;
        }
        this.leftBottomCornerRadius = dp2px(cornerRadius);
        invalidate();
        return this;
    }

    public final RoundedCornerWithBorderImageView setLeftTopCornerRadius(int cornerRadius) {
        if (this.leftTopCornerRadius == dp2px(cornerRadius)) {
            return this;
        }
        this.leftTopCornerRadius = dp2px(cornerRadius);
        invalidate();
        return this;
    }

    public final void setProgress(int progress, int color) {
        this.borderProgress = progress;
        this.progressColor = color;
        invalidate();
    }

    public final RoundedCornerWithBorderImageView setRightBottomCornerRadius(int cornerRadius) {
        if (this.rightBottomCornerRadius == dp2px(cornerRadius)) {
            return this;
        }
        this.rightBottomCornerRadius = dp2px(cornerRadius);
        invalidate();
        return this;
    }

    public final RoundedCornerWithBorderImageView setRightTopCornerRadius(int cornerRadius) {
        if (this.rightTopCornerRadius == dp2px(cornerRadius)) {
            return this;
        }
        this.rightTopCornerRadius = dp2px(cornerRadius);
        invalidate();
        return this;
    }

    public final RoundedCornerWithBorderImageView setType(int imageType) {
        if (this.imageViewType != imageType) {
            this.imageViewType = imageType;
            int i = this.imageTypeRound;
            if (imageType != i && imageType != this.imageTypeCircle && imageType != this.imageTypeOval) {
                this.imageViewType = i;
            }
            requestLayout();
        }
        return this;
    }
}
