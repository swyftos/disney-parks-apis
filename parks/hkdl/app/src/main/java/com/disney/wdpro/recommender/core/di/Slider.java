package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import h4.h;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b.\b\u0007\u0018\u0000 f2\u00020\u0001:\u0002!#B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010\"J/\u0010(\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010\u0010J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b)\u0010\"J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020\u0015¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0015¢\u0006\u0004\b1\u0010\u001eJ\r\u00102\u001a\u00020\u0015¢\u0006\u0004\b2\u0010/J\u0015\u00103\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0015¢\u0006\u0004\b3\u0010\u001eJ)\u00107\u001a\u00020*2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0015042\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001504¢\u0006\u0004\b7\u00108R$\u0010:\u001a\u0004\u0018\u0001098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\u0006048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010GR\"\u0010I\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010G\u001a\u0004\bJ\u0010/\"\u0004\bK\u0010\u001eR\u0016\u0010L\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010GR\u0016\u0010M\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010GR\u0016\u0010N\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010GR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u0015048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u0015048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\"\u0010U\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010S\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010GR\u0016\u0010[\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010GR\u0016\u0010\\\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010GR\u0016\u0010]\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010GR\"\u0010^\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010S\u001a\u0004\b_\u0010W\"\u0004\b`\u0010YR\u0016\u0010a\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010e\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010b¨\u0006g"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/Slider;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "padLeft", "padTop", "padRight", "padBottom", "", "i", "(IIII)V", "Landroid/view/MotionEvent;", "event", "g", "(Landroid/view/MotionEvent;)V", "", "incrementXPos", "h", "(Landroid/view/MotionEvent;F)V", "d", "coordinate", "e", "(FLandroid/view/MotionEvent;)V", "f", "(F)V", "Landroid/graphics/Canvas;", "canvas", "b", "(Landroid/graphics/Canvas;)V", "a", "viewWidth", "viewHeight", "oldw", "oldh", "onSizeChanged", "onDraw", "", "dispatchHoverEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "getLeftThumbSlidePercent", "()F", "percent", "setLeftThumbSlidePercent", "getRightThumbSlidePercent", "setRightThumbSlidePercent", "", "point1", "point2", "c", "([Ljava/lang/Float;[Ljava/lang/Float;)Z", "Lcom/disney/wdpro/recommender/core/di/Slider$b;", "sliderInterface", "Lcom/disney/wdpro/recommender/core/di/Slider$b;", "getSliderInterface", "()Lcom/disney/wdpro/recommender/core/di/Slider$b;", "setSliderInterface", "(Lcom/disney/wdpro/recommender/core/di/Slider$b;)V", "gutterDimensions", "[Ljava/lang/Integer;", "getGutterDimensions", "()[Ljava/lang/Integer;", "setGutterDimensions", "([Ljava/lang/Integer;)V", "thumbRadius", "F", "thumbStroke", "thumbSeparationDistance", "getThumbSeparationDistance", "setThumbSeparationDistance", "gutterCornerRadius", "minXPosition", "maxXPosition", "rightThumbPosition", "[Ljava/lang/Float;", "leftThumbPosition", "leftColor", "I", "rightColor", "sliderBackgroundColor", "getSliderBackgroundColor", "()I", "setSliderBackgroundColor", "(I)V", "startTouchX", "startSwipeTouchY", "minSwipeYDelta", "offsetX", "initialMaxIncrements", "getInitialMaxIncrements", "setInitialMaxIncrements", "isSlidingRightThumb", "Z", "isSlidingLeftThumb", "isHoverSwiping", "isCurrentlySwiping", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Slider extends View {
    private float gutterCornerRadius;
    private Integer[] gutterDimensions;
    private int initialMaxIncrements;
    private boolean isCurrentlySwiping;
    private boolean isHoverSwiping;
    private boolean isSlidingLeftThumb;
    private boolean isSlidingRightThumb;
    private int leftColor;
    private Float[] leftThumbPosition;
    private float maxXPosition;
    private float minSwipeYDelta;
    private float minXPosition;
    private float offsetX;
    private int rightColor;
    private Float[] rightThumbPosition;
    private int sliderBackgroundColor;
    private b sliderInterface;
    private float startSwipeTouchY;
    private float startTouchX;
    private float thumbRadius;
    private float thumbSeparationDistance;
    private float thumbStroke;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/Slider$b;", "", "", "", "position", "", "f", "([Ljava/lang/Float;)V", "g", "a", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void f(Float[] position);

        void g(Float[] position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void a(Canvas canvas) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setCornerRadius(this.gutterCornerRadius);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setBounds(this.gutterDimensions[0].intValue(), this.gutterDimensions[1].intValue(), this.gutterDimensions[2].intValue(), this.gutterDimensions[3].intValue());
        gradientDrawable.setColors(new int[]{this.leftColor, this.rightColor});
        gradientDrawable.draw(canvas);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(this.gutterCornerRadius);
        gradientDrawable2.setGradientType(0);
        gradientDrawable2.setBounds(this.gutterDimensions[0].intValue(), this.gutterDimensions[1].intValue(), (int) this.leftThumbPosition[0].floatValue(), this.gutterDimensions[3].intValue());
        int i = this.sliderBackgroundColor;
        gradientDrawable2.setColors(new int[]{i, i});
        gradientDrawable2.draw(canvas);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(0);
        gradientDrawable3.setCornerRadius(this.gutterCornerRadius);
        gradientDrawable3.setGradientType(0);
        gradientDrawable3.setBounds((int) this.rightThumbPosition[0].floatValue(), this.gutterDimensions[1].intValue(), this.gutterDimensions[2].intValue(), this.gutterDimensions[3].intValue());
        int i2 = this.sliderBackgroundColor;
        gradientDrawable3.setColors(new int[]{i2, i2});
        gradientDrawable3.draw(canvas);
    }

    private final void b(Canvas canvas) {
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-1);
        canvas.drawCircle(this.leftThumbPosition[0].floatValue(), this.leftThumbPosition[1].floatValue(), this.thumbRadius, paint);
        Paint.Style style2 = Paint.Style.STROKE;
        paint.setStyle(style2);
        paint.setStrokeWidth(this.thumbStroke);
        paint.setColor(this.leftColor);
        canvas.drawCircle(this.leftThumbPosition[0].floatValue(), this.leftThumbPosition[1].floatValue(), this.thumbRadius, paint);
        paint.setStyle(style);
        paint.setColor(-1);
        canvas.drawCircle(this.rightThumbPosition[0].floatValue(), this.rightThumbPosition[1].floatValue(), this.thumbRadius, paint);
        paint.setStyle(style2);
        paint.setStrokeWidth(this.thumbStroke);
        paint.setColor(this.rightColor);
        canvas.drawCircle(this.rightThumbPosition[0].floatValue(), this.rightThumbPosition[1].floatValue(), this.thumbRadius, paint);
    }

    private final void d(MotionEvent event, float incrementXPos) {
        float fFloatValue;
        float f;
        if (event.getY() < this.startSwipeTouchY) {
            fFloatValue = this.leftThumbPosition[0].floatValue() + incrementXPos;
            f = this.thumbRadius;
        } else {
            fFloatValue = this.leftThumbPosition[0].floatValue() - incrementXPos;
            f = this.thumbRadius;
        }
        float fFloatValue2 = fFloatValue + (f / 2);
        float f2 = this.minXPosition;
        if (fFloatValue2 < f2) {
            fFloatValue2 = f2;
        }
        float f3 = this.maxXPosition;
        if (fFloatValue2 > f3) {
            fFloatValue2 = f3;
        }
        if (fFloatValue2 > this.rightThumbPosition[0].floatValue() - incrementXPos) {
            fFloatValue2 = this.rightThumbPosition[0].floatValue() - this.thumbSeparationDistance;
        }
        this.leftThumbPosition[0] = Float.valueOf(fFloatValue2);
        invalidate();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            bVar.f(this.leftThumbPosition);
        }
    }

    private final void e(float coordinate, MotionEvent event) {
        this.startTouchX = coordinate;
        this.isSlidingLeftThumb = c(this.leftThumbPosition, new Float[]{Float.valueOf(event.getX()), Float.valueOf(event.getY())});
        boolean zC = c(this.rightThumbPosition, new Float[]{Float.valueOf(event.getX()), Float.valueOf(event.getY())});
        this.isSlidingRightThumb = zC;
        if (this.isSlidingLeftThumb) {
            float fFloatValue = this.leftThumbPosition[0].floatValue();
            this.offsetX = fFloatValue;
            this.leftThumbPosition[0] = Float.valueOf((coordinate - this.startTouchX) + fFloatValue);
        } else if (zC) {
            float fFloatValue2 = this.rightThumbPosition[0].floatValue();
            this.offsetX = fFloatValue2;
            this.rightThumbPosition[0] = Float.valueOf((coordinate - this.startTouchX) + fFloatValue2);
        }
    }

    private final void f(float coordinate) {
        float fFloatValue = (coordinate - this.startTouchX) + this.offsetX;
        float f = this.minXPosition;
        if (fFloatValue < f) {
            fFloatValue = f;
        }
        float f2 = this.maxXPosition;
        if (fFloatValue > f2) {
            fFloatValue = f2;
        }
        if (this.isSlidingLeftThumb && fFloatValue > this.rightThumbPosition[0].floatValue() - this.thumbSeparationDistance) {
            fFloatValue = this.rightThumbPosition[0].floatValue() - this.thumbSeparationDistance;
        } else if (this.isSlidingRightThumb && fFloatValue < this.leftThumbPosition[0].floatValue() + this.thumbSeparationDistance) {
            fFloatValue = this.leftThumbPosition[0].floatValue() + this.thumbSeparationDistance;
        }
        if (this.isSlidingLeftThumb) {
            this.leftThumbPosition[0] = Float.valueOf(fFloatValue);
        } else if (this.isSlidingRightThumb) {
            this.rightThumbPosition[0] = Float.valueOf(fFloatValue);
        }
    }

    private final void g(MotionEvent event) {
        if (this.isCurrentlySwiping) {
            float f = (this.maxXPosition - this.minXPosition) / this.initialMaxIncrements;
            if (event.getPointerCount() > 1) {
                h(event, f);
            } else {
                d(event, f);
            }
            this.isCurrentlySwiping = false;
        }
        this.isHoverSwiping = false;
    }

    private final void h(MotionEvent event, float incrementXPos) {
        float fFloatValue;
        float f;
        if (event.getY() < this.startSwipeTouchY) {
            fFloatValue = this.rightThumbPosition[0].floatValue() + incrementXPos;
            f = this.thumbRadius;
        } else {
            fFloatValue = this.rightThumbPosition[0].floatValue() - incrementXPos;
            f = this.thumbRadius;
        }
        float fFloatValue2 = fFloatValue + (f / 2);
        float f2 = this.minXPosition;
        if (fFloatValue2 < f2) {
            fFloatValue2 = f2;
        }
        float f3 = this.maxXPosition;
        if (fFloatValue2 > f3) {
            fFloatValue2 = f3;
        }
        if (fFloatValue2 < this.leftThumbPosition[0].floatValue() + incrementXPos) {
            fFloatValue2 = this.leftThumbPosition[0].floatValue() + incrementXPos;
        }
        this.rightThumbPosition[0] = Float.valueOf(fFloatValue2);
        invalidate();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            bVar.g(this.rightThumbPosition);
        }
    }

    private final void i(int padLeft, int padTop, int padRight, int padBottom) {
        int width = getWidth() - padRight;
        int height = (padTop + (getHeight() - padBottom)) / 2;
        this.gutterDimensions[0] = Integer.valueOf(padLeft);
        this.gutterDimensions[1] = Integer.valueOf(height - (((int) this.thumbRadius) / 2));
        this.gutterDimensions[2] = Integer.valueOf(width);
        this.gutterDimensions[3] = Integer.valueOf(height + (((int) this.thumbRadius) / 2));
        float fIntValue = (this.gutterDimensions[3].intValue() - this.gutterDimensions[1].intValue()) / 2.0f;
        this.rightThumbPosition = new Float[]{Float.valueOf(this.gutterDimensions[2].intValue()), Float.valueOf(this.gutterDimensions[1].intValue() + fIntValue)};
        this.leftThumbPosition = new Float[]{Float.valueOf(this.gutterDimensions[0].intValue()), Float.valueOf(this.gutterDimensions[1].intValue() + fIntValue)};
        this.minXPosition = this.gutterDimensions[0].intValue();
        this.maxXPosition = this.gutterDimensions[2].intValue();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            bVar.f(this.leftThumbPosition);
        }
        b bVar2 = this.sliderInterface;
        if (bVar2 != null) {
            bVar2.g(this.rightThumbPosition);
        }
        b bVar3 = this.sliderInterface;
        if (bVar3 != null) {
            bVar3.a();
        }
    }

    public final boolean c(Float[] point1, Float[] point2) {
        Intrinsics.checkNotNullParameter(point1, "point1");
        Intrinsics.checkNotNullParameter(point2, "point2");
        float fFloatValue = point2[1].floatValue() - point1[1].floatValue();
        float fFloatValue2 = point2[0].floatValue() - point1[0].floatValue();
        float f = (fFloatValue2 * fFloatValue2) + (fFloatValue * fFloatValue);
        float f2 = this.thumbRadius;
        return f <= f2 * f2;
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 9) {
                this.isHoverSwiping = true;
                this.startSwipeTouchY = event.getY();
            } else if (actionMasked == 10) {
                g(event);
            }
        } else if (Math.abs(event.getY() - this.startSwipeTouchY) > this.minSwipeYDelta) {
            this.isCurrentlySwiping = true;
        }
        return super.dispatchHoverEvent(event);
    }

    public final Integer[] getGutterDimensions() {
        return this.gutterDimensions;
    }

    public final int getInitialMaxIncrements() {
        return this.initialMaxIncrements;
    }

    public final float getLeftThumbSlidePercent() {
        return (this.leftThumbPosition[0].floatValue() - this.gutterDimensions[0].intValue()) / (this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue());
    }

    public final float getRightThumbSlidePercent() {
        return (this.rightThumbPosition[0].floatValue() - this.gutterDimensions[0].intValue()) / (this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue());
    }

    public final int getSliderBackgroundColor() {
        return this.sliderBackgroundColor;
    }

    public final b getSliderInterface() {
        return this.sliderInterface;
    }

    public final float getThumbSeparationDistance() {
        return this.thumbSeparationDistance;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int viewWidth, int viewHeight, int oldw, int oldh) {
        i(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        float x = event.getX();
        if (event.getAction() == 0) {
            e(x, event);
        }
        if (event.getAction() == 2) {
            f(x);
        }
        if (event.getAction() == 1) {
            this.isSlidingLeftThumb = false;
            this.isSlidingRightThumb = false;
        }
        if (!this.isSlidingLeftThumb && !this.isSlidingRightThumb) {
            return false;
        }
        invalidate();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            if (this.isSlidingLeftThumb) {
                if (bVar != null) {
                    bVar.f(this.leftThumbPosition);
                }
            } else if (bVar != null) {
                bVar.g(this.rightThumbPosition);
            }
        }
        return true;
    }

    public final void setGutterDimensions(Integer[] numArr) {
        Intrinsics.checkNotNullParameter(numArr, "<set-?>");
        this.gutterDimensions = numArr;
    }

    public final void setInitialMaxIncrements(int i) {
        this.initialMaxIncrements = i;
    }

    public final void setLeftThumbSlidePercent(float percent) {
        this.leftThumbPosition[0] = Float.valueOf(((this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue()) * percent) + this.gutterDimensions[0].intValue());
        invalidate();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            bVar.f(this.leftThumbPosition);
        }
    }

    public final void setRightThumbSlidePercent(float percent) {
        this.rightThumbPosition[0] = Float.valueOf(((this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue()) * percent) + this.gutterDimensions[0].intValue());
        invalidate();
        b bVar = this.sliderInterface;
        if (bVar != null) {
            bVar.g(this.rightThumbPosition);
        }
    }

    public final void setSliderBackgroundColor(int i) {
        this.sliderBackgroundColor = i;
    }

    public final void setSliderInterface(b bVar) {
        this.sliderInterface = bVar;
    }

    public final void setThumbSeparationDistance(float f) {
        this.thumbSeparationDistance = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Slider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gutterDimensions = new Integer[]{250, 100, 1000, Integer.valueOf(ProfilePreference.SHOW_QR_REQUEST_CODE)};
        this.thumbRadius = 30.0f;
        this.thumbStroke = 5.0f;
        this.thumbSeparationDistance = 100.0f;
        this.gutterCornerRadius = 12.0f;
        this.rightThumbPosition = new Float[0];
        this.leftThumbPosition = new Float[0];
        this.leftColor = -1;
        this.rightColor = -1;
        this.sliderBackgroundColor = -1;
        this.minSwipeYDelta = 5.0f;
        i(0, 0, 1, 1);
        this.leftColor = h.d(context.getResources(), b40.b.time_slider_left, (Resources.Theme) null);
        this.rightColor = h.d(context.getResources(), b40.b.time_slider_right, (Resources.Theme) null);
        this.sliderBackgroundColor = h.d(context.getResources(), b40.b.time_slider_background, (Resources.Theme) null);
    }

    public /* synthetic */ Slider(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
