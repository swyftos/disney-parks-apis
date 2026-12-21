package com.go.disney.disneycruise.onboard.content.widget.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.OverScroller;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PhotoViewAttacher implements View.OnTouchListener, CustomGestureDetector.OnGestureDetectedListener, View.OnLayoutChangeListener {
    private static final float DEFAULT_MAX_SCALE = 3.0f;
    private static final float DEFAULT_MIN_SCALE = 1.0f;
    private static final int EDGE_BOTH = 2;
    private static final int EDGE_LEFT = 0;
    private static final int EDGE_NONE = -1;
    private static final int EDGE_RIGHT = 1;
    private static final int SIXTY_FPS_INTERVAL = 16;
    private static final int ZOOM_ANIMATION_DURATION = 200;
    private FlingRunnable mCurrentFlingRunnable;
    private GestureDetector mGestureDetector;
    private ImageView mImageView;
    private View.OnClickListener mOnClickListener;
    private CustomGestureDetector mScaleDragDetector;
    private ImageView.ScaleType mScaleType;
    private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
    private float mMinScale = 1.0f;
    private float mMaxScale = DEFAULT_MAX_SCALE;
    private boolean mAllowParentInterceptOnEdge = true;
    private boolean mBlockParentIntercept = false;
    private final Matrix mInitMatrix = new Matrix();
    private final Matrix mBaseMatrix = new Matrix();
    private final Matrix mDrawMatrix = new Matrix();
    private final Matrix mSuppMatrix = new Matrix();
    private final RectF mDisplayRect = new RectF();
    private int mScrollEdge = 2;
    private boolean mZoomEnabled = true;
    private boolean updateWhenLayoutChanged = true;

    public PhotoViewAttacher(ImageView imageView) {
        this.mImageView = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        this.mImageView.setOnTouchListener(this);
        this.mImageView.addOnLayoutChangeListener(this);
        this.mScaleType = this.mImageView.getScaleType();
        if (this.mImageView.isInEditMode()) {
            return;
        }
        this.mScaleDragDetector = new CustomGestureDetector(this.mImageView.getContext(), this);
        GestureDetector gestureDetector = new GestureDetector(this.mImageView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent e) {
            }
        });
        this.mGestureDetector = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher.2
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTapEvent(MotionEvent e) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e) {
                if (PhotoViewAttacher.this.mOnClickListener != null) {
                    PhotoViewAttacher.this.mOnClickListener.onClick(PhotoViewAttacher.this.mImageView);
                }
                RectF displayRect = PhotoViewAttacher.this.getDisplayRect();
                if (displayRect != null) {
                    return displayRect.contains(e.getX(), e.getY());
                }
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent ev) {
                try {
                    float scale = PhotoViewAttacher.this.getScale();
                    float x = ev.getX();
                    float y = ev.getY();
                    if (scale > PhotoViewAttacher.this.getMinimumScale()) {
                        PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                        photoViewAttacher.setScale(photoViewAttacher.getMinimumScale(), x, y, true);
                    } else {
                        PhotoViewAttacher photoViewAttacher2 = PhotoViewAttacher.this;
                        photoViewAttacher2.setScale(photoViewAttacher2.getMaximumScale(), x, y, true);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                return true;
            }
        });
    }

    private static void checkZoomLevels(float minZoom, float maxZoom) {
        if (minZoom >= maxZoom) {
            throw new IllegalArgumentException("Minimum zoom has to be less than Maximum zoom.");
        }
    }

    private static boolean hasDrawable(ImageView imageView) {
        return imageView.getDrawable() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postOnAnimation(View view, Runnable runnable) {
        postOnAnimationJellyBean(view, runnable);
    }

    @TargetApi(16)
    private static void postOnAnimationJellyBean(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private static int getImageViewWidth(ImageView imageView) {
        return (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight();
    }

    private static int getImageViewHeight(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    private static float getValue(Matrix matrix, int whichValue) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return fArr[whichValue];
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener newOnDoubleTapListener) {
        this.mGestureDetector.setOnDoubleTapListener(newOnDoubleTapListener);
    }

    public void setOnClickListener(View.OnClickListener listener) {
        this.mOnClickListener = listener;
    }

    public RectF getDisplayRect() {
        checkMatrixBounds();
        return getDisplayRect(getDrawMatrix());
    }

    public void setInitialMatrix(Matrix matrix) {
        this.mInitMatrix.set(matrix);
    }

    public boolean setDisplayMatrix(Matrix finalMatrix) {
        if (finalMatrix == null) {
            throw new IllegalArgumentException("Matrix cannot be null");
        }
        if (this.mImageView.getDrawable() == null) {
            return false;
        }
        this.mSuppMatrix.set(finalMatrix);
        setImageViewMatrix(getDrawMatrix());
        checkMatrixBounds();
        return true;
    }

    public float getMinimumScale() {
        return this.mMinScale;
    }

    public void setMinimumScale(float minimumScale) {
        setScaleLevels(minimumScale, this.mMaxScale);
    }

    public float getMaximumScale() {
        return this.mMaxScale;
    }

    public void setMaximumScale(float maximumScale) {
        setScaleLevels(this.mMinScale, maximumScale);
    }

    public void setScaleLevels(float minimumScale, float maximumScale) {
        checkZoomLevels(minimumScale, maximumScale);
        this.mMinScale = minimumScale;
        this.mMaxScale = maximumScale;
    }

    public float getScale() {
        return (float) Math.sqrt(((float) Math.pow(getValue(this.mDrawMatrix, 0), 2.0d)) + ((float) Math.pow(getValue(this.mDrawMatrix, 3), 2.0d)));
    }

    public void setScale(float scale) {
        setScale(scale, false);
    }

    public void setScale(float scale, boolean animate) {
        setScale(scale, this.mImageView.getRight() / 2, this.mImageView.getBottom() / 2, animate);
    }

    public void setScale(float scale, float focalX, float focalY, boolean animate) {
        if (scale < this.mMinScale || scale > this.mMaxScale) {
            throw new IllegalArgumentException("Scale must be within the range of minScale and maxScale");
        }
        if (animate) {
            this.mImageView.post(new AnimatedZoomRunnable(getScale(), scale, focalX, focalY));
        } else {
            this.mSuppMatrix.setScale(scale, scale, focalX, focalY);
            checkAndDisplayMatrix();
        }
    }

    public ImageView.ScaleType getScaleType() {
        return this.mScaleType;
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.mScaleType != scaleType) {
            this.mScaleType = scaleType;
            update();
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.widget.photoview.CustomGestureDetector.OnGestureDetectedListener
    public void onDrag(float dx, float dy) {
        if (this.mScaleDragDetector.isScaling()) {
            return;
        }
        this.mSuppMatrix.postTranslate(dx, dy);
        checkAndDisplayMatrix();
        ViewParent parent = this.mImageView.getParent();
        if (!this.mAllowParentInterceptOnEdge || this.mScaleDragDetector.isScaling() || this.mBlockParentIntercept) {
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        int i = this.mScrollEdge;
        if ((i == 2 || ((i == 0 && dx >= 1.0f) || (i == 1 && dx <= -1.0f))) && parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.widget.photoview.CustomGestureDetector.OnGestureDetectedListener
    public void onFling(float startX, float startY, float velocityX, float velocityY) {
        FlingRunnable flingRunnable = new FlingRunnable(this.mImageView.getContext());
        this.mCurrentFlingRunnable = flingRunnable;
        flingRunnable.fling(getImageViewWidth(this.mImageView), getImageViewHeight(this.mImageView), (int) velocityX, (int) velocityY);
        this.mImageView.post(this.mCurrentFlingRunnable);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        if (this.updateWhenLayoutChanged) {
            updateBaseMatrix(this.mImageView.getDrawable());
        }
    }

    @Override // com.go.disney.disneycruise.onboard.content.widget.photoview.CustomGestureDetector.OnGestureDetectedListener
    public void onScale(float scaleFactor, float focusX, float focusY) {
        if (getScale() < this.mMaxScale || scaleFactor < 1.0f) {
            if (getScale() > this.mMinScale || scaleFactor > 1.0f) {
                this.mSuppMatrix.postScale(scaleFactor, scaleFactor, focusX, focusY);
                checkAndDisplayMatrix();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent ev) {
        PhotoViewAttacher photoViewAttacher;
        boolean z;
        CustomGestureDetector customGestureDetector;
        GestureDetector gestureDetector;
        boolean zIsScaling;
        boolean zIsDragging;
        boolean z2;
        boolean z3;
        RectF displayRect;
        boolean z4 = false;
        if (!this.mZoomEnabled || !hasDrawable((ImageView) v)) {
            return false;
        }
        int action = ev.getAction();
        if (action == 0) {
            photoViewAttacher = this;
            ViewParent parent = v.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            photoViewAttacher.cancelFling();
        } else {
            if ((action == 1 || action == 3) && getScale() < this.mMinScale && (displayRect = getDisplayRect()) != null) {
                photoViewAttacher = this;
                v.post(photoViewAttacher.new AnimatedZoomRunnable(getScale(), this.mMinScale, displayRect.centerX(), displayRect.centerY()));
                z = true;
            } else {
                photoViewAttacher = this;
            }
            customGestureDetector = photoViewAttacher.mScaleDragDetector;
            if (customGestureDetector != null) {
                zIsScaling = customGestureDetector.isScaling();
                zIsDragging = photoViewAttacher.mScaleDragDetector.isDragging();
                boolean zOnTouchEvent = photoViewAttacher.mScaleDragDetector.onTouchEvent(ev);
                if (!zIsScaling || photoViewAttacher.mScaleDragDetector.isScaling()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!zIsDragging || photoViewAttacher.mScaleDragDetector.isDragging()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z2 && z3) {
                    z4 = true;
                }
                photoViewAttacher.mBlockParentIntercept = z4;
                z = zOnTouchEvent;
            }
            gestureDetector = photoViewAttacher.mGestureDetector;
            if (gestureDetector == null && gestureDetector.onTouchEvent(ev)) {
                return true;
            }
            return z;
        }
        z = false;
        customGestureDetector = photoViewAttacher.mScaleDragDetector;
        if (customGestureDetector != null) {
            zIsScaling = customGestureDetector.isScaling();
            zIsDragging = photoViewAttacher.mScaleDragDetector.isDragging();
            boolean zOnTouchEvent2 = photoViewAttacher.mScaleDragDetector.onTouchEvent(ev);
            if (zIsScaling) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (zIsDragging) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z2) {
                z4 = true;
            }
            photoViewAttacher.mBlockParentIntercept = z4;
            z = zOnTouchEvent2;
        }
        gestureDetector = photoViewAttacher.mGestureDetector;
        if (gestureDetector == null) {
        }
        return z;
    }

    public void setAllowParentInterceptOnEdge(boolean allow) {
        this.mAllowParentInterceptOnEdge = allow;
    }

    public boolean isZoomable() {
        return this.mZoomEnabled;
    }

    public void setZoomable(boolean zoomable) {
        this.mZoomEnabled = zoomable;
        update();
    }

    public void update() {
        if (this.mZoomEnabled) {
            updateBaseMatrix(this.mImageView.getDrawable());
        } else {
            resetMatrix();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Matrix getDrawMatrix() {
        this.mDrawMatrix.set(this.mBaseMatrix);
        this.mDrawMatrix.postConcat(this.mSuppMatrix);
        return this.mDrawMatrix;
    }

    private void resetMatrix() {
        this.mSuppMatrix.reset();
        setImageViewMatrix(getDrawMatrix());
        checkMatrixBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageViewMatrix(Matrix matrix) {
        this.mImageView.setImageMatrix(matrix);
    }

    private void checkAndDisplayMatrix() {
        if (checkMatrixBounds()) {
            setImageViewMatrix(getDrawMatrix());
        }
    }

    private RectF getDisplayRect(Matrix matrix) {
        Drawable drawable = this.mImageView.getDrawable();
        if (drawable == null) {
            return null;
        }
        this.mDisplayRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.mDisplayRect);
        return this.mDisplayRect;
    }

    private void updateBaseMatrix(Drawable drawable) {
        float f;
        float f2;
        if (drawable == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int imageViewWidth = getImageViewWidth(this.mImageView);
        int imageViewHeight = getImageViewHeight(this.mImageView);
        float fMin = (intrinsicWidth > imageViewWidth || intrinsicHeight > imageViewHeight) ? Math.min(imageViewWidth / intrinsicWidth, imageViewHeight / intrinsicHeight) : 1.0f;
        setMinimumScale(fMin);
        ImageView.ScaleType scaleType = this.mScaleType;
        if (scaleType == ImageView.ScaleType.MATRIX) {
            float f3 = fMin * 5.0f;
            setMaximumScale(f3);
            this.mBaseMatrix.set(this.mInitMatrix);
            this.mBaseMatrix.postScale(f3, f3);
        } else if (scaleType == ImageView.ScaleType.CENTER) {
            this.mBaseMatrix.setTranslate(Math.round((imageViewWidth - intrinsicWidth) * 0.5f), Math.round((imageViewHeight - intrinsicHeight) * 0.5f));
        } else {
            float f4 = 0.0f;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                if (intrinsicWidth * imageViewHeight > imageViewWidth * intrinsicHeight) {
                    f2 = imageViewHeight / intrinsicHeight;
                    float f5 = (imageViewWidth - (intrinsicWidth * f2)) * 0.5f;
                    f = 0.0f;
                    f4 = f5;
                } else {
                    float f6 = imageViewWidth / intrinsicWidth;
                    f = (imageViewHeight - (intrinsicHeight * f6)) * 0.5f;
                    f2 = f6;
                }
                this.mBaseMatrix.setScale(f2, f2);
                this.mBaseMatrix.postTranslate(Math.round(f4), Math.round(f));
            } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                float fMin2 = (intrinsicWidth > imageViewWidth || intrinsicHeight > imageViewHeight) ? Math.min(imageViewWidth / intrinsicWidth, imageViewHeight / intrinsicHeight) : 1.0f;
                float fRound = Math.round((imageViewWidth - (intrinsicWidth * fMin2)) * 0.5f);
                float fRound2 = Math.round((imageViewHeight - (intrinsicHeight * fMin2)) * 0.5f);
                this.mBaseMatrix.setScale(fMin2, fMin2);
                this.mBaseMatrix.postTranslate(fRound, fRound2);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                RectF rectF2 = new RectF(0.0f, 0.0f, imageViewWidth, imageViewHeight);
                int i = AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
                if (i == 1) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                } else if (i == 2) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                } else if (i == 3) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                } else if (i == 4) {
                    this.mBaseMatrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                }
            }
        }
        resetMatrix();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.content.widget.photoview.PhotoViewAttacher$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            $SwitchMap$android$widget$ImageView$ScaleType = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private boolean checkMatrixBounds() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        RectF displayRect = getDisplayRect(getDrawMatrix());
        if (displayRect == null) {
            return false;
        }
        float fHeight = displayRect.height();
        float fWidth = displayRect.width();
        float imageViewHeight = getImageViewHeight(this.mImageView);
        float f6 = 0.0f;
        if (fHeight <= imageViewHeight) {
            int i = AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i != 2) {
                if (i == 3) {
                    imageViewHeight -= fHeight;
                    f2 = displayRect.top;
                } else {
                    imageViewHeight = (imageViewHeight - fHeight) / 2.0f;
                    f2 = displayRect.top;
                }
            } else {
                f = displayRect.top;
                f3 = -f;
            }
        } else {
            f = displayRect.top;
            if (f > 0.0f) {
                f3 = -f;
            } else {
                f2 = displayRect.bottom;
                f3 = f2 < imageViewHeight ? imageViewHeight - f2 : 0.0f;
            }
        }
        float imageViewWidth = getImageViewWidth(this.mImageView);
        if (fWidth <= imageViewWidth) {
            int i2 = AnonymousClass3.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()];
            if (i2 != 2) {
                if (i2 == 3) {
                    f4 = imageViewWidth - fWidth;
                    f5 = displayRect.left;
                } else {
                    f4 = (imageViewWidth - fWidth) / 2.0f;
                    f5 = displayRect.left;
                }
                f6 = f4 - f5;
            } else {
                f6 = -displayRect.left;
            }
            this.mScrollEdge = 2;
        } else {
            float f7 = displayRect.left;
            if (f7 > 0.0f) {
                this.mScrollEdge = 0;
                f6 = -f7;
            } else {
                float f8 = displayRect.right;
                if (f8 < imageViewWidth) {
                    f6 = imageViewWidth - f8;
                    this.mScrollEdge = 1;
                } else {
                    this.mScrollEdge = -1;
                }
            }
        }
        this.mSuppMatrix.postTranslate(f6, f3);
        return true;
    }

    private void cancelFling() {
        FlingRunnable flingRunnable = this.mCurrentFlingRunnable;
        if (flingRunnable != null) {
            flingRunnable.cancelFling();
            this.mCurrentFlingRunnable = null;
        }
    }

    public boolean isUpdateWhenLayoutChanged() {
        return this.updateWhenLayoutChanged;
    }

    public void setUpdateWhenLayoutChanged(boolean updateWhenLayoutChanged) {
        this.updateWhenLayoutChanged = updateWhenLayoutChanged;
    }

    private class AnimatedZoomRunnable implements Runnable {
        private final float mFocalX;
        private final float mFocalY;
        private final long mStartTime = System.currentTimeMillis();
        private final float mZoomEnd;
        private final float mZoomStart;

        public AnimatedZoomRunnable(final float currentZoom, final float targetZoom, final float focalX, final float focalY) {
            this.mFocalX = focalX;
            this.mFocalY = focalY;
            this.mZoomStart = currentZoom;
            this.mZoomEnd = targetZoom;
        }

        @Override // java.lang.Runnable
        public void run() {
            float fInterpolate = interpolate();
            float f = this.mZoomStart;
            PhotoViewAttacher.this.onScale((f + ((this.mZoomEnd - f) * fInterpolate)) / PhotoViewAttacher.this.getScale(), this.mFocalX, this.mFocalY);
            if (fInterpolate < 1.0f) {
                PhotoViewAttacher.postOnAnimation(PhotoViewAttacher.this.mImageView, this);
            }
        }

        private float interpolate() {
            return PhotoViewAttacher.this.mInterpolator.getInterpolation(Math.min(1.0f, ((System.currentTimeMillis() - this.mStartTime) * 1.0f) / 200.0f));
        }
    }

    private class FlingRunnable implements Runnable {
        private int mCurrentX;
        private int mCurrentY;
        private final OverScroller mScroller;

        public FlingRunnable(Context context) {
            this.mScroller = new OverScroller(context);
        }

        public void cancelFling() {
            this.mScroller.forceFinished(true);
        }

        public void fling(int viewWidth, int viewHeight, int velocityX, int velocityY) {
            int i;
            int iRound;
            int i2;
            int iRound2;
            RectF displayRect = PhotoViewAttacher.this.getDisplayRect();
            if (displayRect == null) {
                return;
            }
            int iRound3 = Math.round(-displayRect.left);
            float f = viewWidth;
            if (f < displayRect.width()) {
                iRound = Math.round(displayRect.width() - f);
                i = 0;
            } else {
                i = iRound3;
                iRound = i;
            }
            int iRound4 = Math.round(-displayRect.top);
            float f2 = viewHeight;
            if (f2 < displayRect.height()) {
                iRound2 = Math.round(displayRect.height() - f2);
                i2 = 0;
            } else {
                i2 = iRound4;
                iRound2 = i2;
            }
            this.mCurrentX = iRound3;
            this.mCurrentY = iRound4;
            if (iRound3 == iRound && iRound4 == iRound2) {
                return;
            }
            this.mScroller.fling(iRound3, iRound4, velocityX, velocityY, i, iRound, i2, iRound2, 0, 0);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.mScroller.isFinished() && this.mScroller.computeScrollOffset()) {
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                PhotoViewAttacher.this.mSuppMatrix.postTranslate(this.mCurrentX - currX, this.mCurrentY - currY);
                PhotoViewAttacher photoViewAttacher = PhotoViewAttacher.this;
                photoViewAttacher.setImageViewMatrix(photoViewAttacher.getDrawMatrix());
                this.mCurrentX = currX;
                this.mCurrentY = currY;
                PhotoViewAttacher.postOnAnimation(PhotoViewAttacher.this.mImageView, this);
            }
        }
    }
}
