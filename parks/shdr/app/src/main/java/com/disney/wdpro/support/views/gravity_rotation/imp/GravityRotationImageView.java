package com.disney.wdpro.support.views.gravity_rotation.imp;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Scroller;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.views.gravity_rotation.RotationHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0002\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0002J\u0018\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0014J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/disney/wdpro/support/views/gravity_rotation/imp/GravityRotationImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/disney/wdpro/support/views/gravity_rotation/RotationHandler;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "uuid", "", "getUuid", "()J", "maxMovingRangeX", "getMaxMovingRangeX", "()I", "setMaxMovingRangeX", "(I)V", "maxMovingRangeY", "getMaxMovingRangeY", "setMaxMovingRangeY", "moveDirection", "getMoveDirection", "setMoveDirection", "rotationAngleX", "rotationAngleY", "mScroller", "Landroid/widget/Scroller;", "computeScroll", "", "smoothScroll", "dx", "dy", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "handRotateChanged", "orientationValues", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GravityRotationImageView extends AppCompatImageView implements RotationHandler {
    private static final int MAX_ROTATION_ANGLE_X = 90;
    private static final int MAX_ROTATION_ANGLE_Y = 90;
    private static final int RESPONSE_ANGLE_CHANGE_MAX = 45;
    private static final int RESPONSE_ANGLE_CHANGE_MIN = 5;
    private final Scroller mScroller;
    private int maxMovingRangeX;
    private int maxMovingRangeY;
    private int moveDirection;
    private int rotationAngleX;
    private int rotationAngleY;
    private final long uuid;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GravityRotationImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GravityRotationImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GravityRotationImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.uuid = ViewExtensionKt.generateUUid();
        this.moveDirection = 1;
        this.mScroller = new Scroller(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.GravityRotation, i, -1);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.moveDirection = typedArrayObtainStyledAttributes.getInt(R.styleable.GravityRotation_direction, 1);
        this.maxMovingRangeX = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.GravityRotation_max_range_x, 30.0f);
        this.maxMovingRangeY = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.GravityRotation_max_range_y, 10.0f);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ GravityRotationImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    private final void smoothScroll(int dx, int dy) {
        Scroller scroller = this.mScroller;
        scroller.startScroll(scroller.getCurrX(), this.mScroller.getCurrY(), dx, dy, 600);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            postInvalidate();
        }
    }

    public final int getMaxMovingRangeX() {
        return this.maxMovingRangeX;
    }

    public final int getMaxMovingRangeY() {
        return this.maxMovingRangeY;
    }

    public final int getMoveDirection() {
        return this.moveDirection;
    }

    @Override // com.disney.wdpro.support.views.gravity_rotation.RotationHandler
    public long getUuid() {
        return this.uuid;
    }

    @Override // com.disney.wdpro.support.views.gravity_rotation.RotationHandler
    public void handRotateChanged(float[] orientationValues) {
        Intrinsics.checkNotNullParameter(orientationValues, "orientationValues");
        if (getVisibility() == 0 && isAttachedToWindow()) {
            int i = (int) orientationValues[1];
            int i2 = (int) orientationValues[2];
            int iAbs = Math.abs(i - this.rotationAngleX);
            int iAbs2 = Math.abs(i2 - this.rotationAngleY);
            int finalX = this.mScroller.getFinalX();
            int finalY = this.mScroller.getFinalY();
            IntRange intRange = new IntRange(5, 45);
            int first = intRange.getFirst();
            if (iAbs2 > intRange.getLast() || first > iAbs2) {
                int first2 = intRange.getFirst();
                if (iAbs > intRange.getLast() || first2 > iAbs) {
                    return;
                }
            }
            if (-90 <= i && i < 91) {
                finalY = (int) ((((this.maxMovingRangeY * this.moveDirection) * i) / 90) / getScaleY());
            }
            if (-90 <= i2 && i2 < 91) {
                finalX = (int) ((((this.maxMovingRangeX * this.moveDirection) * i2) / 90) / getScaleX());
            }
            int currX = finalX - this.mScroller.getCurrX();
            int currY = finalY - this.mScroller.getCurrY();
            if (currX == 0 && currY == 0) {
                return;
            }
            smoothScroll(currX, currY);
            this.rotationAngleX = i;
            this.rotationAngleY = i2;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        float measuredWidth = ((this.maxMovingRangeX * 2.0f) + getMeasuredWidth()) / getMeasuredWidth();
        float measuredHeight = ((this.maxMovingRangeY * 2.0f) + getMeasuredHeight()) / getMeasuredHeight();
        if (measuredHeight > measuredWidth) {
            measuredWidth = measuredHeight;
        }
        if (measuredWidth > 3.0f) {
            return;
        }
        setScaleX(measuredWidth);
        setScaleY(measuredWidth);
    }

    public final void setMaxMovingRangeX(int i) {
        this.maxMovingRangeX = i;
    }

    public final void setMaxMovingRangeY(int i) {
        this.maxMovingRangeY = i;
    }

    public final void setMoveDirection(int i) {
        this.moveDirection = i;
    }
}
