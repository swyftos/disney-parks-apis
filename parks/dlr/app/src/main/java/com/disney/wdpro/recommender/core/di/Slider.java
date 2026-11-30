package com.disney.wdpro.recommender.core.di;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.PositionData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0002]^B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ(\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0007H\u0002J(\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0007H\u0014J\u0010\u0010C\u001a\u0002092\u0006\u0010D\u001a\u00020EH\u0014J\u0010\u0010F\u001a\u0002042\u0006\u0010G\u001a\u00020HH\u0014J\u0010\u0010I\u001a\u0002092\u0006\u0010G\u001a\u00020HH\u0002J\u0018\u0010J\u001a\u0002092\u0006\u0010G\u001a\u00020H2\u0006\u0010K\u001a\u00020\u0018H\u0002J\u0018\u0010L\u001a\u0002092\u0006\u0010G\u001a\u00020H2\u0006\u0010K\u001a\u00020\u0018H\u0002J\u0010\u0010M\u001a\u0002042\u0006\u0010G\u001a\u00020HH\u0016J\u0018\u0010N\u001a\u0002092\u0006\u0010O\u001a\u00020\u00182\u0006\u0010G\u001a\u00020HH\u0002J\u0010\u0010P\u001a\u0002092\u0006\u0010O\u001a\u00020\u0018H\u0002J\u0006\u0010Q\u001a\u00020\u0018J\u000e\u0010R\u001a\u0002092\u0006\u0010S\u001a\u00020\u0018J\u0006\u0010T\u001a\u00020\u0018J\u000e\u0010U\u001a\u0002092\u0006\u0010S\u001a\u00020\u0018J\u0010\u0010V\u001a\u0002092\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010W\u001a\u0002092\u0006\u0010D\u001a\u00020EH\u0002J'\u0010X\u001a\u0002042\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00180\u00112\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011¢\u0006\u0002\u0010[J\u0006\u0010\\\u001a\u000209R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010)\"\u0004\b2\u0010+R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/Slider;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sliderInterface", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "getSliderInterface", "()Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "setSliderInterface", "(Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;)V", "gutterDimensions", "", "getGutterDimensions", "()[Ljava/lang/Integer;", "setGutterDimensions", "([Ljava/lang/Integer;)V", "[Ljava/lang/Integer;", "thumbRadius", "", "thumbStroke", "thumbSeparationDistance", "getThumbSeparationDistance", "()F", "setThumbSeparationDistance", "(F)V", "gutterCornerRadius", "minXPosition", "maxXPosition", "rightThumbPosition", "[Ljava/lang/Float;", "leftThumbPosition", "leftColor", "rightColor", "sliderBackgroundColor", "getSliderBackgroundColor", "()I", "setSliderBackgroundColor", "(I)V", "startTouchX", "startSwipeTouchY", "minSwipeYDelta", "offsetX", "initialMaxIncrements", "getInitialMaxIncrements", "setInitialMaxIncrements", "isSlidingRightThumb", "", "isSlidingLeftThumb", "isHoverSwiping", "isCurrentlySwiping", "setDrawDimensions", "", "padLeft", "padTop", "padRight", "padBottom", "onSizeChanged", "viewWidth", "viewHeight", "oldw", "oldh", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dispatchHoverEvent", "event", "Landroid/view/MotionEvent;", "processHoverExit", "rightThumbUpdate", "incrementXPos", "leftThumbUpdate", "onTouchEvent", "processActionDown", "coordinate", "processActionMove", "getLeftThumbSlidePercent", "setLeftThumbSlidePercent", "percent", "getRightThumbSlidePercent", "setRightThumbSlidePercent", "drawThumbs", "drawGutter", "isInside", "point1", "point2", "([Ljava/lang/Float;[Ljava/lang/Float;)Z", "reset", "SliderUpdateInterface", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Slider extends View {
    public static final int VERTICAL = 1;
    private float gutterCornerRadius;

    @NotNull
    private Integer[] gutterDimensions;
    private int initialMaxIncrements;
    private boolean isCurrentlySwiping;
    private boolean isHoverSwiping;
    private boolean isSlidingLeftThumb;
    private boolean isSlidingRightThumb;
    private int leftColor;

    @NotNull
    private Float[] leftThumbPosition;
    private float maxXPosition;
    private float minSwipeYDelta;
    private float minXPosition;
    private float offsetX;
    private int rightColor;

    @NotNull
    private Float[] rightThumbPosition;
    private int sliderBackgroundColor;

    @Nullable
    private SliderUpdateInterface sliderInterface;
    private float startSwipeTouchY;
    private float startTouchX;
    private float thumbRadius;
    private float thumbSeparationDistance;
    private float thumbStroke;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0002\u0010\u0007J\u001b\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0002\u0010\u0007J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "", "onLeftThumbUpdate", "", PositionData.KEY, "", "", "([Ljava/lang/Float;)V", "onRightThumbUpdate", "onDrawDimensionsSet", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface SliderUpdateInterface {
        void onDrawDimensionsSet();

        void onLeftThumbUpdate(@NotNull Float[] position);

        void onRightThumbUpdate(@NotNull Float[] position);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Slider(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void drawGutter(Canvas canvas) {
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

    private final void drawThumbs(Canvas canvas) {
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

    private final void leftThumbUpdate(MotionEvent event, float incrementXPos) {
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
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onLeftThumbUpdate(this.leftThumbPosition);
        }
    }

    private final void processActionDown(float coordinate, MotionEvent event) {
        this.startTouchX = coordinate;
        this.isSlidingLeftThumb = isInside(this.leftThumbPosition, new Float[]{Float.valueOf(event.getX()), Float.valueOf(event.getY())});
        boolean zIsInside = isInside(this.rightThumbPosition, new Float[]{Float.valueOf(event.getX()), Float.valueOf(event.getY())});
        this.isSlidingRightThumb = zIsInside;
        if (this.isSlidingLeftThumb) {
            float fFloatValue = this.leftThumbPosition[0].floatValue();
            this.offsetX = fFloatValue;
            this.leftThumbPosition[0] = Float.valueOf((coordinate - this.startTouchX) + fFloatValue);
        } else if (zIsInside) {
            float fFloatValue2 = this.rightThumbPosition[0].floatValue();
            this.offsetX = fFloatValue2;
            this.rightThumbPosition[0] = Float.valueOf((coordinate - this.startTouchX) + fFloatValue2);
        }
    }

    private final void processActionMove(float coordinate) {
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

    private final void processHoverExit(MotionEvent event) {
        if (this.isCurrentlySwiping) {
            float f = (this.maxXPosition - this.minXPosition) / this.initialMaxIncrements;
            if (event.getPointerCount() > 1) {
                rightThumbUpdate(event, f);
            } else {
                leftThumbUpdate(event, f);
            }
            this.isCurrentlySwiping = false;
        }
        this.isHoverSwiping = false;
    }

    private final void rightThumbUpdate(MotionEvent event, float incrementXPos) {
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
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onRightThumbUpdate(this.rightThumbPosition);
        }
    }

    private final void setDrawDimensions(int padLeft, int padTop, int padRight, int padBottom) {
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
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onLeftThumbUpdate(this.leftThumbPosition);
        }
        SliderUpdateInterface sliderUpdateInterface2 = this.sliderInterface;
        if (sliderUpdateInterface2 != null) {
            sliderUpdateInterface2.onRightThumbUpdate(this.rightThumbPosition);
        }
        SliderUpdateInterface sliderUpdateInterface3 = this.sliderInterface;
        if (sliderUpdateInterface3 != null) {
            sliderUpdateInterface3.onDrawDimensionsSet();
        }
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 9) {
                this.isHoverSwiping = true;
                this.startSwipeTouchY = event.getY();
            } else if (actionMasked == 10) {
                processHoverExit(event);
            }
        } else if (Math.abs(event.getY() - this.startSwipeTouchY) > this.minSwipeYDelta) {
            this.isCurrentlySwiping = true;
        }
        return super.dispatchHoverEvent(event);
    }

    @NotNull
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

    @Nullable
    public final SliderUpdateInterface getSliderInterface() {
        return this.sliderInterface;
    }

    public final float getThumbSeparationDistance() {
        return this.thumbSeparationDistance;
    }

    public final boolean isInside(@NotNull Float[] point1, @NotNull Float[] point2) {
        Intrinsics.checkNotNullParameter(point1, "point1");
        Intrinsics.checkNotNullParameter(point2, "point2");
        float fFloatValue = point2[1].floatValue() - point1[1].floatValue();
        float fFloatValue2 = point2[0].floatValue() - point1[0].floatValue();
        float f = (fFloatValue2 * fFloatValue2) + (fFloatValue * fFloatValue);
        float f2 = this.thumbRadius;
        return f <= f2 * f2;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawGutter(canvas);
        drawThumbs(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int viewWidth, int viewHeight, int oldw, int oldh) {
        setDrawDimensions(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onTouchEvent(event);
        float x = event.getX();
        if (event.getAction() == 0) {
            processActionDown(x, event);
        }
        if (event.getAction() == 2) {
            processActionMove(x);
        }
        if (event.getAction() == 1) {
            this.isSlidingLeftThumb = false;
            this.isSlidingRightThumb = false;
        }
        if (!this.isSlidingLeftThumb && !this.isSlidingRightThumb) {
            return false;
        }
        invalidate();
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            if (this.isSlidingLeftThumb) {
                if (sliderUpdateInterface != null) {
                    sliderUpdateInterface.onLeftThumbUpdate(this.leftThumbPosition);
                }
            } else if (sliderUpdateInterface != null) {
                sliderUpdateInterface.onRightThumbUpdate(this.rightThumbPosition);
            }
        }
        return true;
    }

    public final void reset() {
        this.leftThumbPosition[0] = Float.valueOf(this.minXPosition);
        this.rightThumbPosition[0] = Float.valueOf(this.maxXPosition);
        invalidate();
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onLeftThumbUpdate(this.leftThumbPosition);
        }
        SliderUpdateInterface sliderUpdateInterface2 = this.sliderInterface;
        if (sliderUpdateInterface2 != null) {
            sliderUpdateInterface2.onRightThumbUpdate(this.rightThumbPosition);
        }
    }

    public final void setGutterDimensions(@NotNull Integer[] numArr) {
        Intrinsics.checkNotNullParameter(numArr, "<set-?>");
        this.gutterDimensions = numArr;
    }

    public final void setInitialMaxIncrements(int i) {
        this.initialMaxIncrements = i;
    }

    public final void setLeftThumbSlidePercent(float percent) {
        this.leftThumbPosition[0] = Float.valueOf(((this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue()) * percent) + this.gutterDimensions[0].intValue());
        invalidate();
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onLeftThumbUpdate(this.leftThumbPosition);
        }
    }

    public final void setRightThumbSlidePercent(float percent) {
        this.rightThumbPosition[0] = Float.valueOf(((this.gutterDimensions[2].intValue() - this.gutterDimensions[0].intValue()) * percent) + this.gutterDimensions[0].intValue());
        invalidate();
        SliderUpdateInterface sliderUpdateInterface = this.sliderInterface;
        if (sliderUpdateInterface != null) {
            sliderUpdateInterface.onRightThumbUpdate(this.rightThumbPosition);
        }
    }

    public final void setSliderBackgroundColor(int i) {
        this.sliderBackgroundColor = i;
    }

    public final void setSliderInterface(@Nullable SliderUpdateInterface sliderUpdateInterface) {
        this.sliderInterface = sliderUpdateInterface;
    }

    public final void setThumbSeparationDistance(float f) {
        this.thumbSeparationDistance = f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Slider(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Slider(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.gutterDimensions = new Integer[]{Integer.valueOf(PriorityOrderConstantsGenieCards.DEFAULT_ORDER_LEVEL), 100, Integer.valueOf(RecommenderConstants.RECOMMENDATION_VIEW_TYPE), 125};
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
        setDrawDimensions(0, 0, 1, 1);
        this.leftColor = l4.h.d(context.getResources(), R.color.time_slider_left, (Resources.Theme) null);
        this.rightColor = l4.h.d(context.getResources(), R.color.time_slider_right, (Resources.Theme) null);
        this.sliderBackgroundColor = l4.h.d(context.getResources(), R.color.time_slider_background, (Resources.Theme) null);
    }

    public /* synthetic */ Slider(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
