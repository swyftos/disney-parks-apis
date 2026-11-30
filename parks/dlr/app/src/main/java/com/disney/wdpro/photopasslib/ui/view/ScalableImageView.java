package com.disney.wdpro.photopasslib.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.ImageView;
import android.widget.OverScroller;
import androidx.core.view.n;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 k2\u00020\u0001:\u0007lmnopqkB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\fH\u0014¢\u0006\u0004\b2\u0010\u000fJ\u0017\u00105\u001a\u00020\f2\u0006\u00104\u001a\u000203H\u0014¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010<R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010ER\u0016\u0010G\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010H\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010ER\u0016\u0010I\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0016\u0010J\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010ER\u0016\u0010K\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010ER\u0016\u0010L\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010ER\u0016\u0010M\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010ER\u0016\u0010N\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010ER\u0016\u0010O\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010ER\u0016\u0010P\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010ER\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010WR\u0016\u0010Y\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ER\u0016\u0010Z\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010ER\u0016\u0010[\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010ER\u0016\u0010\\\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ER\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u00060`R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u00060cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010UR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010gR\u0016\u0010h\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010UR\u0016\u0010i\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010WR\u0016\u0010j\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010W¨\u0006r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "init", "initialFitInImage", "()V", "scaleAndScroll", "resetTransformation", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ImageZoomInListener;", "imageZoomInListener", "setImageZoomInListener", "(Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ImageZoomInListener;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Bitmap;", "bm", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setImageResource", "(I)V", "Landroid/net/Uri;", "uri", "setImageURI", "(Landroid/net/Uri;)V", "onDetachedFromWindow", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Landroid/view/ScaleGestureDetector;", "mScaleGestureDetector", "Landroid/view/ScaleGestureDetector;", "Landroidx/core/view/n;", "mGestureDetector", "Landroidx/core/view/n;", "", "mScaleFactor", "F", "mPreviousScaleFactor", "mAnimatedScaleFactor", "mScaleRate", "mMaxScaleFactor", "mMinScaleFactor", "mTotalTranslateX", "mTotalTranslateY", "mDeltaX", "mDeltaY", "mAnimatedDeltaX", "mAnimatedDeltaY", "Landroid/graphics/Matrix;", "mMatrix", "Landroid/graphics/Matrix;", "mFirstFitInDraw", "Z", "mDrawableIntrinsicWidth", "I", "mDrawableIntrinsicHeight", "mScalingPivotPointX", "mScalingPivotPointY", "mFlingLastPointX", "mFlingLastPointY", "Landroid/widget/OverScroller;", "mScroller", "Landroid/widget/OverScroller;", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$FlingAnimation;", "mScrollingAnimationRunnable", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$FlingAnimation;", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ZoomAnimation;", "mZoomAnimationRunnable", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ZoomAnimation;", "mIsRecoveringSavedState", "Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ImageZoomInListener;", "scaleEnabled", "mDisplayWidth", "mDisplayHeight", "Companion", "ScaleListener", "ScrollListener", "FlingAnimation", "ZoomAnimation", "SavedState", "ImageZoomInListener", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScalableImageView extends ImageView {
    private static final float HALF = 0.5f;
    private static final float MAX_SCALE_FACTOR = 3.0f;
    private static final float MIN_SCALE_FACTOR = 1.0f;

    @Nullable
    private ImageZoomInListener imageZoomInListener;
    private float mAnimatedDeltaX;
    private float mAnimatedDeltaY;
    private float mAnimatedScaleFactor;
    private float mDeltaX;
    private float mDeltaY;
    private int mDisplayHeight;
    private int mDisplayWidth;
    private int mDrawableIntrinsicHeight;
    private int mDrawableIntrinsicWidth;
    private boolean mFirstFitInDraw;
    private float mFlingLastPointX;
    private float mFlingLastPointY;

    @Nullable
    private n mGestureDetector;
    private boolean mIsRecoveringSavedState;

    @Nullable
    private Matrix mMatrix;
    private float mMaxScaleFactor;
    private float mMinScaleFactor;
    private float mPreviousScaleFactor;
    private float mScaleFactor;

    @Nullable
    private ScaleGestureDetector mScaleGestureDetector;
    private float mScaleRate;
    private float mScalingPivotPointX;
    private float mScalingPivotPointY;

    @Nullable
    private OverScroller mScroller;

    @NotNull
    private final FlingAnimation mScrollingAnimationRunnable;
    private float mTotalTranslateX;
    private float mTotalTranslateY;

    @NotNull
    private final ZoomAnimation mZoomAnimationRunnable;
    private boolean scaleEnabled;
    public static final int $stable = 8;
    private static final long DEFAULT_FRAME_DELAY = ValueAnimator.getFrameDelay();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$FlingAnimation;", "Ljava/lang/Runnable;", "<init>", "(Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;)V", "mIsCancelled", "", "run", "", "cancel", "reset", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class FlingAnimation implements Runnable {
        private boolean mIsCancelled;

        public FlingAnimation() {
        }

        public final void cancel() {
            this.mIsCancelled = true;
        }

        public final void reset() {
            this.mIsCancelled = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!Thread.interrupted() && !this.mIsCancelled) {
                try {
                    Thread.sleep(ScalableImageView.DEFAULT_FRAME_DELAY);
                    OverScroller overScroller = ScalableImageView.this.mScroller;
                    Intrinsics.checkNotNull(overScroller);
                    if (!overScroller.computeScrollOffset()) {
                        return;
                    }
                    OverScroller overScroller2 = ScalableImageView.this.mScroller;
                    Intrinsics.checkNotNull(overScroller2);
                    int currX = overScroller2.getCurrX();
                    OverScroller overScroller3 = ScalableImageView.this.mScroller;
                    Intrinsics.checkNotNull(overScroller3);
                    int currY = overScroller3.getCurrY();
                    float f = currX;
                    ScalableImageView.this.mAnimatedDeltaX += ScalableImageView.this.mFlingLastPointX - f;
                    float f2 = currY;
                    ScalableImageView.this.mAnimatedDeltaY += ScalableImageView.this.mFlingLastPointY - f2;
                    ScalableImageView.this.mFlingLastPointX = f;
                    ScalableImageView.this.mFlingLastPointY = f2;
                    ScalableImageView.this.postInvalidate();
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ImageZoomInListener;", "", "onImageTapped", "", "visibleDetails", "", "onImageZoomed", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ImageZoomInListener {
        void onImageTapped(boolean visibleDetails);

        void onImageZoomed();
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u001cH\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 ¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$SavedState;", "Landroid/view/View$BaseSavedState;", "superState", "Landroid/os/Parcelable;", "<init>", "(Landroid/os/Parcelable;)V", "in", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "mScaleFactor", "", "getMScaleFactor", "()F", "setMScaleFactor", "(F)V", "mTotalTranslationX", "getMTotalTranslationX", "setMTotalTranslationX", "mTotalTranslationY", "getMTotalTranslationY", "setMTotalTranslationY", "mMaxScaleFactor", "getMMaxScaleFactor", "setMMaxScaleFactor", "mMinScaleFactor", "getMMinScaleFactor", "setMMinScaleFactor", "mDrawableIntrinsicWidth", "", "getMDrawableIntrinsicWidth", "()I", "setMDrawableIntrinsicWidth", "(I)V", "mDrawableIntrinsicHeight", "getMDrawableIntrinsicHeight", "setMDrawableIntrinsicHeight", "writeToParcel", "", "out", "flags", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SavedState extends View.BaseSavedState {
        public static final int $stable = 8;
        private int mDrawableIntrinsicHeight;
        private int mDrawableIntrinsicWidth;
        private float mMaxScaleFactor;
        private float mMinScaleFactor;
        private float mScaleFactor;
        private float mTotalTranslationX;
        private float mTotalTranslationY;

        public SavedState(@Nullable Parcelable parcelable) {
            super(parcelable);
        }

        public final int getMDrawableIntrinsicHeight() {
            return this.mDrawableIntrinsicHeight;
        }

        public final int getMDrawableIntrinsicWidth() {
            return this.mDrawableIntrinsicWidth;
        }

        public final float getMMaxScaleFactor() {
            return this.mMaxScaleFactor;
        }

        public final float getMMinScaleFactor() {
            return this.mMinScaleFactor;
        }

        public final float getMScaleFactor() {
            return this.mScaleFactor;
        }

        public final float getMTotalTranslationX() {
            return this.mTotalTranslationX;
        }

        public final float getMTotalTranslationY() {
            return this.mTotalTranslationY;
        }

        public final void setMDrawableIntrinsicHeight(int i) {
            this.mDrawableIntrinsicHeight = i;
        }

        public final void setMDrawableIntrinsicWidth(int i) {
            this.mDrawableIntrinsicWidth = i;
        }

        public final void setMMaxScaleFactor(float f) {
            this.mMaxScaleFactor = f;
        }

        public final void setMMinScaleFactor(float f) {
            this.mMinScaleFactor = f;
        }

        public final void setMScaleFactor(float f) {
            this.mScaleFactor = f;
        }

        public final void setMTotalTranslationX(float f) {
            this.mTotalTranslationX = f;
        }

        public final void setMTotalTranslationY(float f) {
            this.mTotalTranslationY = f;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int flags) {
            Intrinsics.checkNotNullParameter(out, "out");
            super.writeToParcel(out, flags);
            out.writeFloat(this.mScaleFactor);
            out.writeFloat(this.mTotalTranslationX);
            out.writeFloat(this.mTotalTranslationY);
            out.writeFloat(this.mMaxScaleFactor);
            out.writeFloat(this.mMinScaleFactor);
            out.writeInt(this.mDrawableIntrinsicWidth);
            out.writeInt(this.mDrawableIntrinsicHeight);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(@NotNull Parcel parcel) {
            super(parcel);
            Intrinsics.checkNotNullParameter(parcel, "in");
            this.mScaleFactor = parcel.readFloat();
            this.mTotalTranslationX = parcel.readFloat();
            this.mTotalTranslationY = parcel.readFloat();
            this.mMaxScaleFactor = parcel.readFloat();
            this.mMinScaleFactor = parcel.readFloat();
            this.mDrawableIntrinsicWidth = parcel.readInt();
            this.mDrawableIntrinsicHeight = parcel.readInt();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;)V", "onScaleBegin", "", "detector", "Landroid/view/ScaleGestureDetector;", "onScaleEnd", "", "onScale", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            ImageZoomInListener imageZoomInListener = ScalableImageView.this.imageZoomInListener;
            if (imageZoomInListener != null) {
                imageZoomInListener.onImageZoomed();
            }
            if (ScalableImageView.this.mZoomAnimationRunnable.isRunning()) {
                return true;
            }
            ScalableImageView.this.mScaleRate = detector.getScaleFactor();
            if (ScalableImageView.this.mScaleRate != 1.0f) {
                ScalableImageView scalableImageView = ScalableImageView.this;
                scalableImageView.mPreviousScaleFactor = scalableImageView.mScaleFactor;
                ScalableImageView.this.mScaleFactor *= ScalableImageView.this.mScaleRate;
                ScalableImageView.this.mScalingPivotPointX = detector.getFocusX();
                ScalableImageView.this.mScalingPivotPointY = detector.getFocusY();
                ScalableImageView scalableImageView2 = ScalableImageView.this;
                scalableImageView2.mScaleFactor = (float) Math.max(scalableImageView2.mMinScaleFactor, Math.min(ScalableImageView.this.mScaleFactor, ScalableImageView.this.mMaxScaleFactor));
                ScalableImageView scalableImageView3 = ScalableImageView.this;
                scalableImageView3.mScaleRate = scalableImageView3.mScaleFactor / ScalableImageView.this.mPreviousScaleFactor;
                if (ScalableImageView.this.mScaleRate != 1.0f) {
                    ScalableImageView.this.postInvalidate();
                }
            }
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(@NotNull ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            super.onScaleEnd(detector);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J*\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J*\u0010\u0010\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ScrollListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;)V", "onDoubleTap", "", "e", "Landroid/view/MotionEvent;", "onSingleTapConfirmed", "onDown", "onScroll", "e1", "e2", "distanceX", "", "distanceY", "onFling", "velocityX", "velocityY", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ScrollListener extends GestureDetector.SimpleOnGestureListener {
        public ScrollListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            ImageZoomInListener imageZoomInListener = ScalableImageView.this.imageZoomInListener;
            if (imageZoomInListener != null) {
                imageZoomInListener.onImageZoomed();
            }
            if (!ScalableImageView.this.mZoomAnimationRunnable.isRunning()) {
                ScalableImageView scalableImageView = ScalableImageView.this;
                scalableImageView.mPreviousScaleFactor = scalableImageView.mScaleFactor;
                ScalableImageView.this.mScalingPivotPointX = (e.getX() - ScalableImageView.this.mTotalTranslateX) / ScalableImageView.this.mPreviousScaleFactor;
                ScalableImageView.this.mScalingPivotPointY = (e.getY() - ScalableImageView.this.mTotalTranslateY) / ScalableImageView.this.mPreviousScaleFactor;
                ScalableImageView scalableImageView2 = ScalableImageView.this;
                scalableImageView2.mAnimatedScaleFactor = scalableImageView2.mScaleFactor < ScalableImageView.this.mMaxScaleFactor ? ScalableImageView.this.mMaxScaleFactor : ScalableImageView.this.mMinScaleFactor;
                new Thread(ScalableImageView.this.mZoomAnimationRunnable).start();
            }
            return super.onDoubleTap(e);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            OverScroller overScroller = ScalableImageView.this.mScroller;
            Intrinsics.checkNotNull(overScroller);
            overScroller.forceFinished(true);
            ScalableImageView.this.mScrollingAnimationRunnable.cancel();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float velocityX, float velocityY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            super.onFling(e1, e2, velocityX, velocityY);
            OverScroller overScroller = ScalableImageView.this.mScroller;
            Intrinsics.checkNotNull(overScroller);
            overScroller.forceFinished(true);
            ScalableImageView.this.mScrollingAnimationRunnable.cancel();
            ScalableImageView.this.mFlingLastPointX = e2.getX();
            ScalableImageView.this.mFlingLastPointY = e2.getY();
            float f = ScalableImageView.this.mDrawableIntrinsicHeight * ScalableImageView.this.mScaleFactor;
            float f2 = ScalableImageView.this.mDrawableIntrinsicWidth * ScalableImageView.this.mScaleFactor;
            OverScroller overScroller2 = ScalableImageView.this.mScroller;
            Intrinsics.checkNotNull(overScroller2);
            overScroller2.fling((int) ScalableImageView.this.mFlingLastPointX, (int) ScalableImageView.this.mFlingLastPointY, (int) velocityX, (int) velocityY, (int) ScalableImageView.this.mTotalTranslateX, (int) (ScalableImageView.this.mTotalTranslateX + f2), (int) ScalableImageView.this.mTotalTranslateY, (int) (ScalableImageView.this.mTotalTranslateY + f));
            ScalableImageView.this.mScrollingAnimationRunnable.reset();
            new Thread(ScalableImageView.this.mScrollingAnimationRunnable).start();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent e1, @NotNull MotionEvent e2, float distanceX, float distanceY) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            if (distanceX == 0.0f && distanceY == 0.0f) {
                return true;
            }
            ScalableImageView.this.mDeltaX = distanceX;
            ScalableImageView.this.mDeltaY = distanceY;
            ScalableImageView.this.postInvalidate();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            if (ScalableImageView.this.imageZoomInListener != null) {
                ImageZoomInListener imageZoomInListener = ScalableImageView.this.imageZoomInListener;
                Intrinsics.checkNotNull(imageZoomInListener);
                imageZoomInListener.onImageTapped(true);
            }
            return super.onSingleTapConfirmed(e);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\u0004\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView$ZoomAnimation;", "Ljava/lang/Runnable;", "<init>", "(Lcom/disney/wdpro/photopasslib/ui/view/ScalableImageView;)V", "isRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsCancelled", "", "run", "", "cancel", "reset", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class ZoomAnimation implements Runnable {

        @NotNull
        private final AtomicBoolean isRunning = new AtomicBoolean(false);
        private boolean mIsCancelled;

        public ZoomAnimation() {
        }

        public final void cancel() {
            this.mIsCancelled = true;
        }

        public final boolean isRunning() {
            return this.isRunning.get();
        }

        public final void reset() {
            this.mIsCancelled = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.isRunning.set(true);
            float f = (ScalableImageView.this.mAnimatedScaleFactor - ScalableImageView.this.mScaleFactor) / 10;
            while (!Thread.interrupted() && !this.mIsCancelled) {
                try {
                    Thread.sleep(ScalableImageView.DEFAULT_FRAME_DELAY);
                    float unused = ScalableImageView.this.mScaleFactor;
                    float unused2 = ScalableImageView.this.mAnimatedScaleFactor;
                    if ((ScalableImageView.this.mScaleFactor >= ScalableImageView.this.mAnimatedScaleFactor || f <= 0.0f) && (ScalableImageView.this.mScaleFactor <= ScalableImageView.this.mAnimatedScaleFactor || f >= 0.0f)) {
                        break;
                    }
                    ScalableImageView scalableImageView = ScalableImageView.this;
                    scalableImageView.mPreviousScaleFactor = scalableImageView.mScaleFactor;
                    ScalableImageView.this.mScaleFactor += f;
                    if ((ScalableImageView.this.mScaleFactor > ScalableImageView.this.mAnimatedScaleFactor && f > 0.0f) || (ScalableImageView.this.mScaleFactor < ScalableImageView.this.mAnimatedScaleFactor && f < 0.0f)) {
                        ScalableImageView scalableImageView2 = ScalableImageView.this;
                        scalableImageView2.mScaleFactor = scalableImageView2.mAnimatedScaleFactor;
                    }
                    ScalableImageView scalableImageView3 = ScalableImageView.this;
                    scalableImageView3.mScaleRate = scalableImageView3.mScaleFactor / ScalableImageView.this.mPreviousScaleFactor;
                    ScalableImageView.this.postInvalidate();
                } catch (Exception unused3) {
                }
            }
            this.isRunning.set(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalableImageView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScaleFactor = 1.0f;
        this.mPreviousScaleFactor = 1.0f;
        this.mScaleRate = 1.0f;
        this.mMaxScaleFactor = 3.0f;
        this.mMinScaleFactor = 1.0f;
        this.mFirstFitInDraw = true;
        this.mScrollingAnimationRunnable = new FlingAnimation();
        this.mZoomAnimationRunnable = new ZoomAnimation();
        this.scaleEnabled = true;
        init(context, null, 0);
    }

    private final void init(Context context, AttributeSet attrs, int defStyle) {
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) applicationContext).getPhotoPassComponent().inject(this);
        this.mScaleGestureDetector = new ScaleGestureDetector(context, new ScaleListener());
        this.mGestureDetector = new n(context, new ScrollListener());
        setScaleType(ImageView.ScaleType.MATRIX);
        this.mMatrix = new Matrix();
        this.mScroller = new OverScroller(context);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.photopasslib.ui.view.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ScalableImageView.init$lambda$0(this.a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$0(ScalableImageView scalableImageView, View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent(true);
        if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() < 2 && scalableImageView.mScaleFactor == scalableImageView.mMinScaleFactor) {
            view.getParent().requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    private final void initialFitInImage() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        this.mFirstFitInDraw = false;
        this.mDrawableIntrinsicWidth = drawable.getIntrinsicWidth();
        this.mDrawableIntrinsicHeight = drawable.getIntrinsicHeight();
        this.mDisplayWidth = getWidth();
        int height = getHeight();
        this.mDisplayHeight = height;
        float fMin = (float) Math.min(this.mDisplayWidth / this.mDrawableIntrinsicWidth, height / this.mDrawableIntrinsicHeight);
        this.mMinScaleFactor = 1.0f * fMin;
        this.mMaxScaleFactor = 3.0f * fMin;
        this.mScaleFactor = fMin;
        this.mPreviousScaleFactor = fMin;
        this.mTotalTranslateX = (this.mDisplayWidth - (this.mDrawableIntrinsicWidth * fMin)) * 0.5f;
        this.mTotalTranslateY = (this.mDisplayHeight - (this.mDrawableIntrinsicHeight * fMin)) * 0.5f;
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.setScale(fMin, fMin);
        Matrix matrix2 = this.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.postTranslate(this.mTotalTranslateX, this.mTotalTranslateY);
        setImageMatrix(this.mMatrix);
    }

    private final void resetTransformation() {
        this.mFirstFitInDraw = true;
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        matrix.reset();
        this.mScaleFactor = 1.0f;
        this.mPreviousScaleFactor = 1.0f;
        this.mScaleRate = 1.0f;
        this.mDeltaX = 0.0f;
        this.mDeltaY = 0.0f;
        this.mTotalTranslateX = 0.0f;
        this.mTotalTranslateY = 0.0f;
        this.mMaxScaleFactor = 3.0f;
        this.mMinScaleFactor = 1.0f;
    }

    private final void scaleAndScroll() {
        float f = this.mAnimatedDeltaX;
        float f2 = this.mAnimatedDeltaY;
        float f3 = this.mDeltaX + f;
        this.mDeltaX = f3;
        float f4 = this.mDeltaY + f2;
        this.mDeltaY = f4;
        if ((!this.mIsRecoveringSavedState && this.mScaleRate == 1.0f && f3 == 0.0f && f4 == 0.0f) || getDrawable() == null) {
            return;
        }
        Matrix matrix = this.mMatrix;
        Intrinsics.checkNotNull(matrix);
        float f5 = this.mScaleFactor;
        matrix.setScale(f5, f5);
        this.mDisplayWidth = getWidth();
        this.mDisplayHeight = getHeight();
        float f6 = this.mDrawableIntrinsicHeight;
        float f7 = this.mScaleFactor;
        float f8 = f6 * f7;
        float f9 = this.mDrawableIntrinsicWidth * f7;
        int i = this.mDisplayWidth;
        if (i <= f9) {
            if (this.mZoomAnimationRunnable.isRunning()) {
                this.mTotalTranslateX = (this.mDisplayWidth / 2) - (this.mScalingPivotPointX * this.mScaleFactor);
            } else {
                float f10 = this.mTotalTranslateX;
                this.mTotalTranslateX = f10 - ((this.mScalingPivotPointX - f10) * (this.mScaleRate - 1));
            }
            float f11 = this.mTotalTranslateX;
            float f12 = this.mDeltaX;
            if (f11 - f12 > 0.0f) {
                this.mTotalTranslateX = 0.0f;
            } else {
                float f13 = f11 - f12;
                int i2 = this.mDisplayWidth;
                if (f13 < i2 - f9) {
                    this.mTotalTranslateX = i2 - f9;
                } else {
                    this.mTotalTranslateX = f11 - f12;
                }
            }
        } else {
            this.mTotalTranslateX = (i - f9) * 0.5f;
        }
        int i3 = this.mDisplayHeight;
        if (i3 <= f8) {
            if (this.mZoomAnimationRunnable.isRunning()) {
                this.mTotalTranslateY = (this.mDisplayHeight / 2) - (this.mScalingPivotPointY * this.mScaleFactor);
            } else {
                float f14 = this.mTotalTranslateY;
                this.mTotalTranslateY = f14 - ((this.mScalingPivotPointY - f14) * (this.mScaleRate - 1));
            }
            float f15 = this.mTotalTranslateY;
            float f16 = this.mDeltaY;
            if (f15 - f16 > 0.0f) {
                this.mTotalTranslateY = 0.0f;
            } else {
                float f17 = f15 - f16;
                int i4 = this.mDisplayHeight;
                if (f17 < i4 - f8) {
                    this.mTotalTranslateY = i4 - f8;
                } else {
                    this.mTotalTranslateY = f15 - f16;
                }
            }
        } else {
            this.mTotalTranslateY = (i3 - f8) * 0.5f;
        }
        Matrix matrix2 = this.mMatrix;
        Intrinsics.checkNotNull(matrix2);
        matrix2.postTranslate(this.mTotalTranslateX, this.mTotalTranslateY);
        this.mDeltaY = 0.0f;
        this.mDeltaX = 0.0f;
        this.mScaleRate = 1.0f;
        this.mPreviousScaleFactor = this.mScaleFactor;
        this.mAnimatedDeltaX -= f;
        this.mAnimatedDeltaY -= f2;
        this.mIsRecoveringSavedState = false;
        setImageMatrix(this.mMatrix);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.mFirstFitInDraw = true;
        postInvalidate();
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mScrollingAnimationRunnable.cancel();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.mFirstFitInDraw && !this.mIsRecoveringSavedState) {
            initialFitInImage();
        }
        scaleAndScroll();
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getMeasuredWidth() == this.mDisplayWidth && getMeasuredHeight() == this.mDisplayHeight) {
            return;
        }
        this.mFirstFitInDraw = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(@NotNull Parcelable state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof SavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        SavedState savedState = (SavedState) state;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.mScaleFactor = savedState.getMScaleFactor();
        this.mTotalTranslateX = savedState.getMTotalTranslationX();
        this.mTotalTranslateY = savedState.getMTotalTranslationY();
        this.mMaxScaleFactor = savedState.getMMaxScaleFactor();
        this.mMinScaleFactor = savedState.getMMinScaleFactor();
        this.mDrawableIntrinsicWidth = savedState.getMDrawableIntrinsicWidth();
        this.mDrawableIntrinsicHeight = savedState.getMDrawableIntrinsicHeight();
        this.mIsRecoveringSavedState = true;
        this.mFirstFitInDraw = false;
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.setMScaleFactor(this.mScaleFactor);
        savedState.setMTotalTranslationX(this.mTotalTranslateX);
        savedState.setMTotalTranslationY(this.mTotalTranslateY);
        savedState.setMMaxScaleFactor(this.mMaxScaleFactor);
        savedState.setMMinScaleFactor(this.mMinScaleFactor);
        savedState.setMDrawableIntrinsicWidth(this.mDrawableIntrinsicWidth);
        savedState.setMDrawableIntrinsicHeight(this.mDrawableIntrinsicHeight);
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.scaleEnabled || !isEnabled()) {
            return super.onTouchEvent(event);
        }
        ScaleGestureDetector scaleGestureDetector = this.mScaleGestureDetector;
        Intrinsics.checkNotNull(scaleGestureDetector);
        boolean zOnTouchEvent = scaleGestureDetector.onTouchEvent(event);
        n nVar = this.mGestureDetector;
        Intrinsics.checkNotNull(nVar);
        return nVar.a(event) || zOnTouchEvent;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(@NotNull Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        resetTransformation();
        super.setImageBitmap(bm);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        resetTransformation();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        resetTransformation();
        super.setImageResource(resId);
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri uri) {
        resetTransformation();
        super.setImageURI(uri);
    }

    public final void setImageZoomInListener(@Nullable ImageZoomInListener imageZoomInListener) {
        this.imageZoomInListener = imageZoomInListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalableImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScaleFactor = 1.0f;
        this.mPreviousScaleFactor = 1.0f;
        this.mScaleRate = 1.0f;
        this.mMaxScaleFactor = 3.0f;
        this.mMinScaleFactor = 1.0f;
        this.mFirstFitInDraw = true;
        this.mScrollingAnimationRunnable = new FlingAnimation();
        this.mZoomAnimationRunnable = new ZoomAnimation();
        this.scaleEnabled = true;
        init(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalableImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScaleFactor = 1.0f;
        this.mPreviousScaleFactor = 1.0f;
        this.mScaleRate = 1.0f;
        this.mMaxScaleFactor = 3.0f;
        this.mMinScaleFactor = 1.0f;
        this.mFirstFitInDraw = true;
        this.mScrollingAnimationRunnable = new FlingAnimation();
        this.mZoomAnimationRunnable = new ZoomAnimation();
        this.scaleEnabled = true;
        init(context, attributeSet, i);
    }
}
