package com.disney.wdpro.support.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.AnimUtils;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class ProgressWheel extends View {
    private static final float FULL_CIRCLE = 360.0f;
    private static final float SPEED = 7.0f;
    private static final float START_ANGLE = -90.0f;
    private RectF circleBounds;
    private Bar grayBar;
    private boolean infiniteModeEnabled;
    private Bar primaryBar;
    private int primaryBarColor;
    private boolean runningFirstLoop;
    private Bar separator;
    private float sizeFactor;
    private boolean sizeFactorChanged;
    private int strokeWidth;

    public ProgressWheel(Context context) {
        super(context);
        this.circleBounds = new RectF();
        this.infiniteModeEnabled = true;
        this.runningFirstLoop = true;
        initialize(context, null);
    }

    public ProgressWheel(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.circleBounds = new RectF();
        this.infiniteModeEnabled = true;
        this.runningFirstLoop = true;
        initialize(context, attrs);
    }

    public ProgressWheel(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.circleBounds = new RectF();
        this.infiniteModeEnabled = true;
        this.runningFirstLoop = true;
        initialize(context, attrs);
    }

    protected void initialize(Context context, AttributeSet attrs) {
        Resources resources = context.getResources();
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.progress_wheel_default_size_factor, typedValue, true);
        this.sizeFactor = typedValue.getFloat();
        this.sizeFactorChanged = false;
        this.strokeWidth = resources.getDimensionPixelSize(R.dimen.loader_stroke_width);
        this.primaryBarColor = ContextCompat.getColor(context, R.color.loader_blue_bar);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.ProgressWheel, 0, 0);
            this.strokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ProgressWheel_stroke_width, this.strokeWidth);
            this.primaryBarColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressWheel_primary_color, this.primaryBarColor);
        }
        if (Boolean.TRUE.equals(Boolean.valueOf(!AnimUtils.isSystemAnimationDurationEnabled(context).booleanValue())) && Boolean.TRUE.equals(Boolean.valueOf(!AnimUtils.isSystemAnimationTransitionEnabled(context).booleanValue()))) {
            disableAnimationLoop();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.sizeFactorChanged) {
            setBounds((int) (getWidth() * this.sizeFactor), (int) (getHeight() * this.sizeFactor));
            this.sizeFactorChanged = false;
        }
        if (this.runningFirstLoop) {
            runIntroAnimation(canvas);
        } else {
            runLoop(canvas);
        }
        if (this.infiniteModeEnabled || this.runningFirstLoop) {
            invalidate();
        }
    }

    private void runIntroAnimation(Canvas canvas) {
        Bar.access$016(this.grayBar, 14.0f);
        this.primaryBar.length = (float) (((double) this.grayBar.length) * 0.5d);
        updateCanvas(canvas, this.grayBar, this.primaryBar);
        if (this.primaryBar.length == FULL_CIRCLE) {
            this.runningFirstLoop = false;
        }
    }

    private void runLoop(Canvas canvas) {
        if (this.primaryBar.length == FULL_CIRCLE) {
            if (this.infiniteModeEnabled) {
                Bar.access$016(this.grayBar, SPEED);
                updateCanvas(canvas, this.primaryBar, this.grayBar);
                return;
            }
            return;
        }
        Bar.access$016(this.primaryBar, SPEED);
        updateCanvas(canvas, this.grayBar, this.primaryBar);
    }

    public void disableAnimationLoop() {
        this.infiniteModeEnabled = false;
    }

    public void enableAnimationLoop() {
        this.infiniteModeEnabled = true;
        invalidate();
    }

    private void updateCanvas(Canvas canvas, Bar belowBar, Bar aboveBar) {
        canvas.drawArc(this.circleBounds, -90.0f, belowBar.length, false, belowBar.paint);
        canvas.drawArc(this.circleBounds, -90.0f, aboveBar.length, false, aboveBar.paint);
        canvas.drawArc(this.circleBounds, aboveBar.length - 90.0f, this.separator.length, false, this.separator.paint);
        if (aboveBar.length >= FULL_CIRCLE) {
            aboveBar.length = FULL_CIRCLE;
            belowBar.length = 0.0f;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        setBounds(width, height);
        configureBars();
        invalidate();
    }

    private void setBounds(int layoutWidth, int layoutHeight) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        float width = getWidth() - layoutWidth;
        float height = getHeight() - layoutHeight;
        float f = width + paddingLeft;
        int i = this.strokeWidth;
        this.circleBounds = new RectF(f + i, height + paddingTop + i, (layoutWidth - paddingRight) - i, (layoutHeight - paddingBottom) - i);
    }

    private void configureBars() {
        Paint paint = new Paint();
        paint.setColor(this.primaryBarColor);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.strokeWidth);
        Paint paint2 = new Paint();
        paint2.setColor(ContextCompat.getColor(getContext(), R.color.loader_gray_bar));
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.strokeWidth);
        Paint paint3 = new Paint();
        paint3.setColor(ContextCompat.getColor(getContext(), R.color.loader_separator));
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(this.strokeWidth);
        this.primaryBar = new Bar(paint, 0.0f);
        this.grayBar = new Bar(paint2, 0.0f);
        this.separator = new Bar(paint3, 16.0f);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int paddingLeft = getPaddingLeft() + 28 + getPaddingRight();
        int paddingTop = getPaddingTop() + 28 + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (mode == 1073741824) {
            paddingLeft = size;
        } else if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    public void reset() {
        this.runningFirstLoop = true;
        this.primaryBar.length = 0.0f;
        this.grayBar.length = 0.0f;
    }

    public void changeSizeFactor(float sizeFactor) {
        this.sizeFactorChanged = true;
        this.sizeFactor = sizeFactor;
    }

    public void setSpinnerColor(int spinnerColor) {
        this.primaryBarColor = spinnerColor;
    }

    private class Bar {
        private float length;
        private Paint paint;

        static /* synthetic */ float access$016(Bar bar, float f) {
            float f2 = bar.length + f;
            bar.length = f2;
            return f2;
        }

        public Bar(Paint paint, float length) {
            this.paint = paint;
            this.length = length;
        }
    }
}
