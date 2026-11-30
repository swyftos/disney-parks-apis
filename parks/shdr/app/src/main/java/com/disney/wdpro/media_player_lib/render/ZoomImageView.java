package com.disney.wdpro.media_player_lib.render;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ZoomImageView extends AppCompatImageView {
    private int mDispatchOuterMatrixChangedLock;
    private FlingAnimator mFlingAnimator;
    private GestureDetector mGestureDetector;
    private PointF mLastMovePoint;
    private RectF mMask;
    private View.OnClickListener mOnClickListener;
    private View.OnLongClickListener mOnLongClickListener;
    private Matrix mOuterMatrix;
    private List<Object> mOuterMatrixChangedListeners;
    private List<Object> mOuterMatrixChangedListenersCopy;
    private int mPinchMode;
    private ScaleAnimator mScaleAnimator;
    private float mScaleBase;
    private PointF mScaleCenter;

    private class FlingAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
        private float[] mVector;

        public FlingAnimator(float f, float f2) {
            setFloatValues(0.0f, 1.0f);
            setDuration(1000000L);
            addUpdateListener(this);
            this.mVector = new float[]{f, f2};
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ZoomImageView zoomImageView = ZoomImageView.this;
            float[] fArr = this.mVector;
            boolean zScrollBy = zoomImageView.scrollBy(fArr[0], fArr[1]);
            float[] fArr2 = this.mVector;
            float f = fArr2[0] * 0.9f;
            fArr2[0] = f;
            float f2 = fArr2[1] * 0.9f;
            fArr2[1] = f2;
            if (!zScrollBy || MathUtils.getDistance(0.0f, 0.0f, f, f2) < 1.0f) {
                valueAnimator.cancel();
            }
        }
    }

    public static class MathUtils {
        private static MatrixPool mMatrixPool = new MatrixPool(16);
        private static RectFPool mRectFPool = new RectFPool(16);

        public static float[] getCenterPoint(float f, float f2, float f3, float f4) {
            return new float[]{(f + f3) / 2.0f, (f2 + f4) / 2.0f};
        }

        public static float getDistance(float f, float f2, float f3, float f4) {
            float f5 = f - f3;
            float f6 = f2 - f4;
            return (float) Math.sqrt((f5 * f5) + (f6 * f6));
        }

        public static float[] getMatrixScale(Matrix matrix) {
            if (matrix == null) {
                return new float[2];
            }
            float[] fArr = new float[9];
            matrix.getValues(fArr);
            return new float[]{fArr[0], fArr[4]};
        }

        public static float[] inverseMatrixPoint(float[] fArr, Matrix matrix) {
            if (fArr == null || matrix == null) {
                return new float[2];
            }
            float[] fArr2 = new float[2];
            Matrix matrixMatrixTake = matrixTake();
            matrix.invert(matrixMatrixTake);
            matrixMatrixTake.mapPoints(fArr2, fArr);
            matrixGiven(matrixMatrixTake);
            return fArr2;
        }

        public static void matrixGiven(Matrix matrix) {
            mMatrixPool.given(matrix);
        }

        public static Matrix matrixTake() {
            return (Matrix) mMatrixPool.take();
        }

        public static Matrix matrixTake(Matrix matrix) {
            Matrix matrix2 = (Matrix) mMatrixPool.take();
            if (matrix != null) {
                matrix2.set(matrix);
            }
            return matrix2;
        }

        public static void rectFGiven(RectF rectF) {
            mRectFPool.given(rectF);
        }

        public static RectF rectFTake() {
            return (RectF) mRectFPool.take();
        }

        public static RectF rectFTake(float f, float f2, float f3, float f4) {
            RectF rectF = (RectF) mRectFPool.take();
            rectF.set(f, f2, f3, f4);
            return rectF;
        }
    }

    private static class MatrixPool extends ObjectsPool {
        public MatrixPool(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.media_player_lib.render.ZoomImageView.ObjectsPool
        public Matrix newInstance() {
            return new Matrix();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.media_player_lib.render.ZoomImageView.ObjectsPool
        public Matrix resetInstance(Matrix matrix) {
            matrix.reset();
            return matrix;
        }
    }

    private static abstract class ObjectsPool {
        private Queue<Object> mQueue = new LinkedList();
        private int mSize;

        public ObjectsPool(int i) {
            this.mSize = i;
        }

        public void given(Object obj) {
            if (obj == null || this.mQueue.size() >= this.mSize) {
                return;
            }
            this.mQueue.offer(obj);
        }

        protected abstract Object newInstance();

        protected abstract Object resetInstance(Object obj);

        public Object take() {
            return this.mQueue.size() == 0 ? newInstance() : resetInstance(this.mQueue.poll());
        }
    }

    private static class RectFPool extends ObjectsPool {
        public RectFPool(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.media_player_lib.render.ZoomImageView.ObjectsPool
        public RectF newInstance() {
            return new RectF();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.media_player_lib.render.ZoomImageView.ObjectsPool
        public RectF resetInstance(RectF rectF) {
            rectF.setEmpty();
            return rectF;
        }
    }

    private class ScaleAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
        private float[] mEnd;
        private float[] mResult;
        private float[] mStart;

        public ScaleAnimator(ZoomImageView zoomImageView, Matrix matrix, Matrix matrix2) {
            this(matrix, matrix2, 200L);
        }

        public ScaleAnimator(Matrix matrix, Matrix matrix2, long j) {
            this.mStart = new float[9];
            this.mEnd = new float[9];
            this.mResult = new float[9];
            setFloatValues(0.0f, 1.0f);
            setDuration(j);
            addUpdateListener(this);
            matrix.getValues(this.mStart);
            matrix2.getValues(this.mEnd);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.mResult;
                float f = this.mStart[i];
                fArr[i] = f + ((this.mEnd[i] - f) * fFloatValue);
            }
            ZoomImageView.this.mOuterMatrix.setValues(this.mResult);
            ZoomImageView.this.dispatchOuterMatrixChanged();
            ZoomImageView.this.invalidate();
        }
    }

    public ZoomImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOuterMatrix = new Matrix();
        this.mPinchMode = 2;
        this.mLastMovePoint = new PointF();
        this.mScaleCenter = new PointF();
        this.mScaleBase = 0.0f;
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.disney.wdpro.media_player_lib.render.ZoomImageView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (ZoomImageView.this.mPinchMode == 1 && (ZoomImageView.this.mScaleAnimator == null || !ZoomImageView.this.mScaleAnimator.isRunning())) {
                    ZoomImageView.this.doubleTap(motionEvent.getX(), motionEvent.getY());
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (ZoomImageView.this.mPinchMode != 0) {
                    return true;
                }
                if (ZoomImageView.this.mScaleAnimator != null && ZoomImageView.this.mScaleAnimator.isRunning()) {
                    return true;
                }
                ZoomImageView.this.fling(f, f2);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                if (ZoomImageView.this.mOnLongClickListener != null) {
                    ZoomImageView.this.mOnLongClickListener.onLongClick(ZoomImageView.this);
                }
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (ZoomImageView.this.mOnClickListener == null) {
                    return true;
                }
                ZoomImageView.this.mOnClickListener.onClick(ZoomImageView.this);
                return true;
            }
        });
        initView();
    }

    private void cancelAllAnimator() {
        ScaleAnimator scaleAnimator = this.mScaleAnimator;
        if (scaleAnimator != null) {
            scaleAnimator.cancel();
            this.mScaleAnimator = null;
        }
        FlingAnimator flingAnimator = this.mFlingAnimator;
        if (flingAnimator != null) {
            flingAnimator.cancel();
            this.mFlingAnimator = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchOuterMatrixChanged() {
        List<Object> list;
        List<Object> list2 = this.mOuterMatrixChangedListeners;
        if (list2 == null) {
            return;
        }
        this.mDispatchOuterMatrixChangedLock++;
        Iterator<Object> it = list2.iterator();
        if (it.hasNext()) {
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$.ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
        int i = this.mDispatchOuterMatrixChangedLock - 1;
        this.mDispatchOuterMatrixChangedLock = i;
        if (i != 0 || (list = this.mOuterMatrixChangedListenersCopy) == null) {
            return;
        }
        this.mOuterMatrixChangedListeners = list;
        this.mOuterMatrixChangedListenersCopy = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doubleTap(float f, float f2) {
        float f3;
        if (isReady()) {
            Matrix matrixMatrixTake = MathUtils.matrixTake();
            getInnerMatrix(matrixMatrixTake);
            float f4 = MathUtils.getMatrixScale(matrixMatrixTake)[0];
            float f5 = MathUtils.getMatrixScale(this.mOuterMatrix)[0];
            float f6 = f4 * f5;
            float width = getWidth();
            float height = getHeight();
            float maxScale = getMaxScale();
            float fCalculateNextScale = calculateNextScale(f4, f5);
            if (fCalculateNextScale <= maxScale) {
                maxScale = fCalculateNextScale;
            }
            if (maxScale >= f4) {
                f4 = maxScale;
            }
            Matrix matrixMatrixTake2 = MathUtils.matrixTake(this.mOuterMatrix);
            float f7 = f4 / f6;
            matrixMatrixTake2.postScale(f7, f7, f, f2);
            float f8 = width / 2.0f;
            float f9 = height / 2.0f;
            matrixMatrixTake2.postTranslate(f8 - f, f9 - f2);
            Matrix matrixMatrixTake3 = MathUtils.matrixTake(matrixMatrixTake);
            matrixMatrixTake3.postConcat(matrixMatrixTake2);
            float f10 = 0.0f;
            RectF rectFRectFTake = MathUtils.rectFTake(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixMatrixTake3.mapRect(rectFRectFTake);
            float f11 = rectFRectFTake.right;
            float f12 = rectFRectFTake.left;
            if (f11 - f12 < width) {
                f3 = f8 - ((f11 + f12) / 2.0f);
            } else if (f12 > 0.0f) {
                f3 = -f12;
            } else {
                f3 = f11 < width ? width - f11 : 0.0f;
            }
            float f13 = rectFRectFTake.bottom;
            float f14 = rectFRectFTake.top;
            if (f13 - f14 < height) {
                f10 = f9 - ((f13 + f14) / 2.0f);
            } else if (f14 > 0.0f) {
                f10 = -f14;
            } else if (f13 < height) {
                f10 = height - f13;
            }
            matrixMatrixTake2.postTranslate(f3, f10);
            cancelAllAnimator();
            ScaleAnimator scaleAnimator = new ScaleAnimator(this, this.mOuterMatrix, matrixMatrixTake2);
            this.mScaleAnimator = scaleAnimator;
            scaleAnimator.start();
            MathUtils.rectFGiven(rectFRectFTake);
            MathUtils.matrixGiven(matrixMatrixTake3);
            MathUtils.matrixGiven(matrixMatrixTake2);
            MathUtils.matrixGiven(matrixMatrixTake);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fling(float f, float f2) {
        if (isReady()) {
            cancelAllAnimator();
            FlingAnimator flingAnimator = new FlingAnimator(f / 60.0f, f2 / 60.0f);
            this.mFlingAnimator = flingAnimator;
            flingAnimator.start();
        }
    }

    private void initView() {
        super.setScaleType(ImageView.ScaleType.MATRIX);
    }

    private boolean isReady() {
        return getDrawable() != null && getDrawable().getIntrinsicWidth() > 0 && getDrawable().getIntrinsicHeight() > 0 && getWidth() > 0 && getHeight() > 0;
    }

    private void saveScaleContext(float f, float f2, float f3, float f4) {
        this.mScaleBase = MathUtils.getMatrixScale(this.mOuterMatrix)[0] / MathUtils.getDistance(f, f2, f3, f4);
        float[] fArrInverseMatrixPoint = MathUtils.inverseMatrixPoint(MathUtils.getCenterPoint(f, f2, f3, f4), this.mOuterMatrix);
        this.mScaleCenter.set(fArrInverseMatrixPoint[0], fArrInverseMatrixPoint[1]);
    }

    private void scale(PointF pointF, float f, float f2, PointF pointF2) {
        if (isReady()) {
            float f3 = f * f2;
            Matrix matrixMatrixTake = MathUtils.matrixTake();
            matrixMatrixTake.postScale(f3, f3, pointF.x, pointF.y);
            matrixMatrixTake.postTranslate(pointF2.x - pointF.x, pointF2.y - pointF.y);
            this.mOuterMatrix.set(matrixMatrixTake);
            MathUtils.matrixGiven(matrixMatrixTake);
            dispatchOuterMatrixChanged();
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    private void scaleEnd() {
        float f;
        float f2;
        float f3;
        float f4;
        if (isReady()) {
            Matrix matrixMatrixTake = MathUtils.matrixTake();
            getCurrentImageMatrix(matrixMatrixTake);
            float f5 = MathUtils.getMatrixScale(matrixMatrixTake)[0];
            float f6 = MathUtils.getMatrixScale(this.mOuterMatrix)[0];
            float width = getWidth();
            float height = getHeight();
            float maxScale = getMaxScale();
            float f7 = f5 > maxScale ? maxScale / f5 : 1.0f;
            if (f6 * f7 < 1.0f) {
                f7 = 1.0f / f6;
            }
            boolean z = true;
            boolean z2 = f7 != 1.0f;
            Matrix matrixMatrixTake2 = MathUtils.matrixTake(matrixMatrixTake);
            PointF pointF = this.mLastMovePoint;
            matrixMatrixTake2.postScale(f7, f7, pointF.x, pointF.y);
            RectF rectFRectFTake = MathUtils.rectFTake(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixMatrixTake2.mapRect(rectFRectFTake);
            float f8 = rectFRectFTake.right;
            float f9 = rectFRectFTake.left;
            if (f8 - f9 >= width) {
                if (f9 > 0.0f) {
                    f = -f9;
                } else if (f8 >= width) {
                    f = 0.0f;
                }
                f2 = rectFRectFTake.bottom;
                f3 = rectFRectFTake.top;
                if (f2 - f3 < height) {
                    if (f3 > 0.0f) {
                        f4 = -f3;
                    } else if (f2 < height) {
                        f4 = 0.0f;
                    }
                    if (f == 0.0f && f4 == 0.0f) {
                        z = z2;
                    }
                    if (z) {
                        Matrix matrixMatrixTake3 = MathUtils.matrixTake(this.mOuterMatrix);
                        PointF pointF2 = this.mLastMovePoint;
                        matrixMatrixTake3.postScale(f7, f7, pointF2.x, pointF2.y);
                        matrixMatrixTake3.postTranslate(f, f4);
                        cancelAllAnimator();
                        ScaleAnimator scaleAnimator = new ScaleAnimator(this, this.mOuterMatrix, matrixMatrixTake3);
                        this.mScaleAnimator = scaleAnimator;
                        scaleAnimator.start();
                        MathUtils.matrixGiven(matrixMatrixTake3);
                    }
                    MathUtils.rectFGiven(rectFRectFTake);
                    MathUtils.matrixGiven(matrixMatrixTake2);
                    MathUtils.matrixGiven(matrixMatrixTake);
                }
                height /= 2.0f;
                f2 = (f2 + f3) / 2.0f;
                f4 = height - f2;
                if (f == 0.0f) {
                    z = z2;
                }
                if (z) {
                    Matrix matrixMatrixTake4 = MathUtils.matrixTake(this.mOuterMatrix);
                    PointF pointF3 = this.mLastMovePoint;
                    matrixMatrixTake4.postScale(f7, f7, pointF3.x, pointF3.y);
                    matrixMatrixTake4.postTranslate(f, f4);
                    cancelAllAnimator();
                    ScaleAnimator scaleAnimator2 = new ScaleAnimator(this, this.mOuterMatrix, matrixMatrixTake4);
                    this.mScaleAnimator = scaleAnimator2;
                    scaleAnimator2.start();
                    MathUtils.matrixGiven(matrixMatrixTake4);
                }
                MathUtils.rectFGiven(rectFRectFTake);
                MathUtils.matrixGiven(matrixMatrixTake2);
                MathUtils.matrixGiven(matrixMatrixTake);
            }
            width /= 2.0f;
            f8 = (f8 + f9) / 2.0f;
            f = width - f8;
            f2 = rectFRectFTake.bottom;
            f3 = rectFRectFTake.top;
            if (f2 - f3 < height) {
                if (f3 > 0.0f) {
                    f4 = -f3;
                } else if (f2 < height) {
                    f4 = 0.0f;
                }
                if (f == 0.0f) {
                    z = z2;
                }
                if (z) {
                    Matrix matrixMatrixTake5 = MathUtils.matrixTake(this.mOuterMatrix);
                    PointF pointF4 = this.mLastMovePoint;
                    matrixMatrixTake5.postScale(f7, f7, pointF4.x, pointF4.y);
                    matrixMatrixTake5.postTranslate(f, f4);
                    cancelAllAnimator();
                    ScaleAnimator scaleAnimator3 = new ScaleAnimator(this, this.mOuterMatrix, matrixMatrixTake5);
                    this.mScaleAnimator = scaleAnimator3;
                    scaleAnimator3.start();
                    MathUtils.matrixGiven(matrixMatrixTake5);
                }
                MathUtils.rectFGiven(rectFRectFTake);
                MathUtils.matrixGiven(matrixMatrixTake2);
                MathUtils.matrixGiven(matrixMatrixTake);
            }
            height /= 2.0f;
            f2 = (f2 + f3) / 2.0f;
            f4 = height - f2;
            if (f == 0.0f) {
                z = z2;
            }
            if (z) {
                Matrix matrixMatrixTake6 = MathUtils.matrixTake(this.mOuterMatrix);
                PointF pointF5 = this.mLastMovePoint;
                matrixMatrixTake6.postScale(f7, f7, pointF5.x, pointF5.y);
                matrixMatrixTake6.postTranslate(f, f4);
                cancelAllAnimator();
                ScaleAnimator scaleAnimator4 = new ScaleAnimator(this, this.mOuterMatrix, matrixMatrixTake6);
                this.mScaleAnimator = scaleAnimator4;
                scaleAnimator4.start();
                MathUtils.matrixGiven(matrixMatrixTake6);
            }
            MathUtils.rectFGiven(rectFRectFTake);
            MathUtils.matrixGiven(matrixMatrixTake2);
            MathUtils.matrixGiven(matrixMatrixTake);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public boolean scrollBy(float f, float f2) {
        if (!isReady()) {
            return false;
        }
        RectF rectFRectFTake = MathUtils.rectFTake();
        getImageBound(rectFRectFTake);
        float width = getWidth();
        float height = getHeight();
        float f3 = rectFRectFTake.right;
        float f4 = rectFRectFTake.left;
        if (f3 - f4 < width) {
            f = 0.0f;
        } else if (f4 + f > 0.0f) {
            if (f4 < 0.0f) {
                f = -f4;
            } else {
                f = 0.0f;
            }
        } else if (f3 + f < width) {
            if (f3 > width) {
                f = width - f3;
            } else {
                f = 0.0f;
            }
        }
        float f5 = rectFRectFTake.bottom;
        float f6 = rectFRectFTake.top;
        if (f5 - f6 < height) {
            f2 = 0.0f;
        } else if (f6 + f2 > 0.0f) {
            if (f6 < 0.0f) {
                f2 = -f6;
            } else {
                f2 = 0.0f;
            }
        } else if (f5 + f2 < height) {
            if (f5 > height) {
                f2 = height - f5;
            } else {
                f2 = 0.0f;
            }
        }
        MathUtils.rectFGiven(rectFRectFTake);
        this.mOuterMatrix.postTranslate(f, f2);
        dispatchOuterMatrixChanged();
        invalidate();
        return (f == 0.0f && f2 == 0.0f) ? false : true;
    }

    protected float calculateNextScale(float f, float f2) {
        if (f2 * f < 4.0f) {
            return 4.0f;
        }
        return f;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.mPinchMode == 2) {
            return true;
        }
        RectF imageBound = getImageBound(null);
        if (imageBound == null || imageBound.isEmpty()) {
            return false;
        }
        if (i > 0) {
            return imageBound.right > ((float) getWidth());
        }
        return imageBound.left < 0.0f;
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (this.mPinchMode == 2) {
            return true;
        }
        RectF imageBound = getImageBound(null);
        if (imageBound == null || imageBound.isEmpty()) {
            return false;
        }
        if (i > 0) {
            return imageBound.bottom > ((float) getHeight());
        }
        return imageBound.top < 0.0f;
    }

    public Matrix getCurrentImageMatrix(Matrix matrix) {
        Matrix innerMatrix = getInnerMatrix(matrix);
        innerMatrix.postConcat(this.mOuterMatrix);
        return innerMatrix;
    }

    public RectF getImageBound(RectF rectF) {
        if (rectF == null) {
            rectF = new RectF();
        } else {
            rectF.setEmpty();
        }
        if (isReady()) {
            Matrix matrixMatrixTake = MathUtils.matrixTake();
            getCurrentImageMatrix(matrixMatrixTake);
            rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            matrixMatrixTake.mapRect(rectF);
            MathUtils.matrixGiven(matrixMatrixTake);
        }
        return rectF;
    }

    public Matrix getInnerMatrix(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        } else {
            matrix.reset();
        }
        if (isReady()) {
            RectF rectFRectFTake = MathUtils.rectFTake(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
            RectF rectFRectFTake2 = MathUtils.rectFTake(0.0f, 0.0f, getWidth(), getHeight());
            matrix.setRectToRect(rectFRectFTake, rectFRectFTake2, Matrix.ScaleToFit.CENTER);
            MathUtils.rectFGiven(rectFRectFTake2);
            MathUtils.rectFGiven(rectFRectFTake);
        }
        return matrix;
    }

    public RectF getMask() {
        if (this.mMask != null) {
            return new RectF(this.mMask);
        }
        return null;
    }

    protected float getMaxScale() {
        return 4.0f;
    }

    public int getPinchMode() {
        return this.mPinchMode;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (isReady()) {
            Matrix matrixMatrixTake = MathUtils.matrixTake();
            setImageMatrix(getCurrentImageMatrix(matrixMatrixTake));
            MathUtils.matrixGiven(matrixMatrixTake);
        }
        if (this.mMask == null) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(this.mMask);
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ScaleAnimator scaleAnimator;
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 1 || action == 3) {
            if (this.mPinchMode == 2) {
                scaleEnd();
            }
            this.mPinchMode = 0;
        } else if (action == 6) {
            if (this.mPinchMode == 2 && motionEvent.getPointerCount() > 2) {
                if ((motionEvent.getAction() >> 8) == 0) {
                    saveScaleContext(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                } else if ((motionEvent.getAction() >> 8) == 1) {
                    saveScaleContext(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                }
            }
        } else if (action == 0) {
            ScaleAnimator scaleAnimator2 = this.mScaleAnimator;
            if (scaleAnimator2 == null || !scaleAnimator2.isRunning()) {
                cancelAllAnimator();
                this.mPinchMode = 1;
                this.mLastMovePoint.set(motionEvent.getX(), motionEvent.getY());
            }
        } else if (action == 5) {
            cancelAllAnimator();
            this.mPinchMode = 2;
            saveScaleContext(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
        } else if (action == 2 && ((scaleAnimator = this.mScaleAnimator) == null || !scaleAnimator.isRunning())) {
            int i = this.mPinchMode;
            if (i == 1) {
                scrollBy(motionEvent.getX() - this.mLastMovePoint.x, motionEvent.getY() - this.mLastMovePoint.y);
                this.mLastMovePoint.set(motionEvent.getX(), motionEvent.getY());
            } else if (i == 2 && motionEvent.getPointerCount() > 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
                float distance = MathUtils.getDistance(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                float[] centerPoint = MathUtils.getCenterPoint(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                this.mLastMovePoint.set(centerPoint[0], centerPoint[1]);
                scale(this.mScaleCenter, this.mScaleBase, distance, this.mLastMovePoint);
            }
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mOnLongClickListener = onLongClickListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
    }
}
