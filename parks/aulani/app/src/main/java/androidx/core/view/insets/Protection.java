package androidx.core.view.insets;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.graphics.Insets;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public abstract class Protection {
    private static final long DEFAULT_DURATION_IN = 333;
    private static final long DEFAULT_DURATION_OUT = 166;
    private static final Interpolator DEFAULT_INTERPOLATOR_FADE_IN = null;
    private static final Interpolator DEFAULT_INTERPOLATOR_FADE_OUT = null;
    private static final Interpolator DEFAULT_INTERPOLATOR_MOVE_IN = null;
    private static final Interpolator DEFAULT_INTERPOLATOR_MOVE_OUT = null;
    private final Attributes mAttributes;
    private Object mController;
    private Insets mInsets;
    private Insets mInsetsIgnoringVisibility;
    private final int mSide;
    private float mSystemAlpha;
    private float mSystemInsetAmount;
    private float mUserAlpha;
    private ValueAnimator mUserAlphaAnimator;
    private float mUserInsetAmount;
    private ValueAnimator mUserInsetAmountAnimator;

    static class Attributes {
        private static final int UNSPECIFIED = -1;
        private float mAlpha;
        private Callback mCallback;
        private Drawable mDrawable;
        private int mHeight;
        private Insets mMargin;
        private float mTranslationX;
        private float mTranslationY;
        private boolean mVisible;
        private int mWidth;

        interface Callback {
            default void onAlphaChanged(float r1) {
            }

            default void onDrawableChanged(Drawable r1) {
            }

            default void onHeightChanged(int r1) {
            }

            default void onMarginChanged(Insets r1) {
            }

            default void onTranslationXChanged(float r1) {
            }

            default void onTranslationYChanged(float r1) {
            }

            default void onVisibilityChanged(boolean r1) {
            }

            default void onWidthChanged(int r1) {
            }
        }

        Attributes() {
            this.mWidth = -1;
            this.mHeight = -1;
            this.mMargin = Insets.NONE;
            this.mVisible = false;
            this.mDrawable = null;
            this.mTranslationX = 0.0f;
            this.mTranslationY = 0.0f;
            this.mAlpha = 1.0f;
        }

        static /* synthetic */ void access$000(Attributes r0, Insets r1) {
            r0.setMargin(r1);
        }

        static /* synthetic */ void access$100(Attributes r0, int r1) {
            r0.setWidth(r1);
        }

        static /* synthetic */ void access$200(Attributes r0, int r1) {
            r0.setHeight(r1);
        }

        static /* synthetic */ void access$300(Attributes r0, boolean r1) {
            r0.setVisible(r1);
        }

        static /* synthetic */ void access$400(Attributes r0, float r1) {
            r0.setAlpha(r1);
        }

        static /* synthetic */ int access$500(Attributes r0) {
            return r0.mWidth;
        }

        static /* synthetic */ void access$600(Attributes r0, float r1) {
            r0.setTranslationX(r1);
        }

        static /* synthetic */ int access$700(Attributes r0) {
            return r0.mHeight;
        }

        static /* synthetic */ void access$800(Attributes r0, float r1) {
            r0.setTranslationY(r1);
        }

        static /* synthetic */ void access$900(Attributes r0, Drawable r1) {
            r0.setDrawable(r1);
        }

        int getWidth() {
            return this.mWidth;
        }

        int getHeight() {
            return this.mHeight;
        }

        Insets getMargin() {
            return this.mMargin;
        }

        boolean isVisible() {
            return this.mVisible;
        }

        Drawable getDrawable() {
            return this.mDrawable;
        }

        float getTranslationX() {
            return this.mTranslationX;
        }

        float getTranslationY() {
            return this.mTranslationY;
        }

        float getAlpha() {
            return this.mAlpha;
        }

        private void setWidth(int r2) {
            if (this.mWidth == r2) goto L8;
            this.mWidth = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onWidthChanged(r2);
            return;
        L9:
            return;
        }

        private void setHeight(int r2) {
            if (this.mHeight == r2) goto L8;
            this.mHeight = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onHeightChanged(r2);
            return;
        L9:
            return;
        }

        private void setMargin(Insets r2) {
            if (this.mMargin.equals(r2) == true) goto L8;
            this.mMargin = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onMarginChanged(r2);
            return;
        L9:
            return;
        }

        private void setVisible(boolean r2) {
            if (this.mVisible == r2) goto L8;
            this.mVisible = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onVisibilityChanged(r2);
            return;
        L9:
            return;
        }

        private void setDrawable(Drawable r1) {
            this.mDrawable = r1;
            Callback r0 = this.mCallback;
            if (r0 == null) goto L6;
            r0.onDrawableChanged(r1);
            return;
        }

        private void setTranslationX(float r2) {
            if (this.mTranslationX == r2) goto L8;
            this.mTranslationX = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onTranslationXChanged(r2);
            return;
        L9:
            return;
        }

        private void setTranslationY(float r2) {
            if (this.mTranslationY == r2) goto L8;
            this.mTranslationY = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onTranslationYChanged(r2);
            return;
        L9:
            return;
        }

        private void setAlpha(float r2) {
            if (this.mAlpha == r2) goto L8;
            this.mAlpha = r2;
            Callback r1 = this.mCallback;
            if (r1 == null) goto L9;
            r1.onAlphaChanged(r2);
            return;
        L9:
            return;
        }

        void setCallback(Callback r2) {
            if (this.mCallback == null) goto L8;
            if (r2 == null) goto L8;
            throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
        L8:
            this.mCallback = r2;
        }
    }

    void dispatchColorHint(int r1) {
    }

    int getThickness(int r1) {
        return r1;
    }

    boolean occupiesCorners() {
        return false;
    }

    static {
        DEFAULT_INTERPOLATOR_MOVE_IN = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        DEFAULT_INTERPOLATOR_MOVE_OUT = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        DEFAULT_INTERPOLATOR_FADE_IN = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        DEFAULT_INTERPOLATOR_FADE_OUT = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    public Protection(int r3) {
        this.mAttributes = new Attributes();
        this.mInsets = Insets.NONE;
        this.mInsetsIgnoringVisibility = Insets.NONE;
        this.mSystemAlpha = 1.0f;
        this.mUserAlpha = 1.0f;
        this.mSystemInsetAmount = 1.0f;
        this.mUserInsetAmount = 1.0f;
        this.mController = null;
        this.mUserAlphaAnimator = null;
        this.mUserInsetAmountAnimator = null;
        if (r3 != 1) goto L5;
    L13:
        this.mSide = r3;
        return;
    L5:
        if (r3 == 2) goto L13;
        if (r3 == 4) goto L13;
        if (r3 == 8) goto L13;
        throw new IllegalArgumentException("Unexpected side: " + r3);
    }

    public int getSide() {
        return this.mSide;
    }

    Attributes getAttributes() {
        return this.mAttributes;
    }

    Insets dispatchInsets(Insets r1, Insets r2, Insets r3) {
        this.mInsets = r1;
        this.mInsetsIgnoringVisibility = r2;
        Attributes.access$000(this.mAttributes, r3);
        return updateLayout();
    }

    Insets updateLayout() {
        Insets r0 = Insets.NONE;
        int r1 = this.mSide;
        boolean r2 = false;
        if (r1 != 1) goto L5;
        int r3 = this.mInsets.left;
        Attributes.access$100(this.mAttributes, getThickness(this.mInsetsIgnoringVisibility.left));
        if (occupiesCorners() == false) goto L23;
        r0 = Insets.of(getThickness(r3), 0, 0, 0);
    L23:
        if (r3 <= 0) goto L25;
        r2 = true;
    L25:
        setSystemVisible(r2);
        float r4 = 1.0f;
        if (r3 <= 0) goto L28;
        float r5 = 1.0f;
    L29:
        setSystemAlpha(r5);
        if (r3 > 0) goto L33;
        r4 = 0.0f;
    L33:
        setSystemInsetAmount(r4);
        return r0;
    L28:
        r5 = 0.0f;
        goto L29
    L5:
        if (r1 != 2) goto L7;
        r3 = this.mInsets.top;
        Attributes.access$200(this.mAttributes, getThickness(this.mInsetsIgnoringVisibility.top));
        if (occupiesCorners() == false) goto L23;
        r0 = Insets.of(0, getThickness(r3), 0, 0);
        goto L23
    L7:
        if (r1 != 4) goto L9;
        r3 = this.mInsets.right;
        Attributes.access$100(this.mAttributes, getThickness(this.mInsetsIgnoringVisibility.right));
        if (occupiesCorners() == false) goto L23;
        r0 = Insets.of(0, 0, getThickness(r3), 0);
        goto L23
    L9:
        if (r1 == 8) goto L11;
        r3 = 0;
        goto L23
    L11:
        r3 = this.mInsets.bottom;
        Attributes.access$200(this.mAttributes, getThickness(this.mInsetsIgnoringVisibility.bottom));
        if (occupiesCorners() == false) goto L23;
        r0 = Insets.of(0, 0, 0, getThickness(r3));
        goto L23
    }

    Object getController() {
        return this.mController;
    }

    void setController(Object r1) {
        this.mController = r1;
    }

    void setSystemVisible(boolean r1) {
        Attributes.access$300(this.mAttributes, r1);
    }

    void setSystemAlpha(float r1) {
        this.mSystemAlpha = r1;
        updateAlpha();
    }

    public void setAlpha(float r3) {
        if (r3 < 0.0f) goto L9;
        if (r3 > 1.0f) goto L9;
        cancelUserAlphaAnimation();
        setAlphaInternal(r3);
        return;
    L9:
        throw new IllegalArgumentException("Alpha must in a range of [0, 1]. Got: " + r3);
    }

    private void setAlphaInternal(float r1) {
        this.mUserAlpha = r1;
        updateAlpha();
    }

    public float getAlpha() {
        return this.mUserAlpha;
    }

    private void updateAlpha() {
        Attributes.access$400(this.mAttributes, this.mSystemAlpha * this.mUserAlpha);
    }

    private void cancelUserAlphaAnimation() {
        ValueAnimator r0 = this.mUserAlphaAnimator;
        if (r0 == null) goto L6;
        r0.cancel();
        this.mUserAlphaAnimator = null;
        return;
    }

    public void animateAlpha(float r4) {
        cancelUserAlphaAnimation();
        float r0 = this.mUserAlpha;
        if (r4 != r0) goto L5;
        return;
    L5:
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{r0, r4});
        this.mUserAlphaAnimator = r1;
        if (this.mUserAlpha >= r4) goto L8;
        r1.setDuration(DEFAULT_DURATION_IN);
        this.mUserAlphaAnimator.setInterpolator(DEFAULT_INTERPOLATOR_FADE_IN);
    L9:
        this.mUserAlphaAnimator.addUpdateListener(new Protection$$ExternalSyntheticLambda1(this));
        this.mUserAlphaAnimator.start();
        return;
    L8:
        r1.setDuration(DEFAULT_DURATION_OUT);
        this.mUserAlphaAnimator.setInterpolator(DEFAULT_INTERPOLATOR_FADE_OUT);
        goto L9
    }

    /* JADX INFO: renamed from: lambda$animateAlpha$0$androidx-core-view-insets-Protection, reason: not valid java name */
    /* synthetic */ void m2605lambda$animateAlpha$0$androidxcoreviewinsetsProtection(ValueAnimator r1) {
        setAlphaInternal(((Float) r1.getAnimatedValue()).floatValue());
    }

    void setSystemInsetAmount(float r1) {
        this.mSystemInsetAmount = r1;
        updateInsetAmount();
    }

    public void setInsetAmount(float r3) {
        if (r3 < 0.0f) goto L9;
        if (r3 > 1.0f) goto L9;
        cancelUserInsetsAmountAnimation();
        setInsetAmountInternal(r3);
        return;
    L9:
        throw new IllegalArgumentException("Inset amount must in a range of [0, 1]. Got: " + r3);
    }

    private void setInsetAmountInternal(float r1) {
        this.mUserInsetAmount = r1;
        updateInsetAmount();
    }

    public float getInsetAmount() {
        return this.mUserInsetAmount;
    }

    private void updateInsetAmount() {
        float r0 = this.mUserInsetAmount * this.mSystemInsetAmount;
        int r1 = this.mSide;
        if (r1 != 1) goto L5;
        Attributes r4 = this.mAttributes;
        Attributes.access$600(r4, (-(1.0f - r0)) * Attributes.access$500(r4));
        return;
    L5:
        if (r1 != 2) goto L7;
        Attributes r5 = this.mAttributes;
        Attributes.access$800(r5, (-(1.0f - r0)) * Attributes.access$700(r5));
        return;
    L7:
        if (r1 != 4) goto L9;
        Attributes r6 = this.mAttributes;
        Attributes.access$600(r6, (1.0f - r0) * Attributes.access$500(r6));
        return;
    L9:
        if (r1 == 8) goto L11;
        return;
    L11:
        Attributes r7 = this.mAttributes;
        Attributes.access$800(r7, (1.0f - r0) * Attributes.access$700(r7));
    }

    private void cancelUserInsetsAmountAnimation() {
        ValueAnimator r0 = this.mUserInsetAmountAnimator;
        if (r0 == null) goto L6;
        r0.cancel();
        this.mUserInsetAmountAnimator = null;
        return;
    }

    public void animateInsetsAmount(float r4) {
        cancelUserInsetsAmountAnimation();
        float r0 = this.mUserInsetAmount;
        if (r4 != r0) goto L5;
        return;
    L5:
        ValueAnimator r1 = ValueAnimator.ofFloat(new float[]{r0, r4});
        this.mUserInsetAmountAnimator = r1;
        if (this.mUserInsetAmount >= r4) goto L8;
        r1.setDuration(DEFAULT_DURATION_IN);
        this.mUserInsetAmountAnimator.setInterpolator(DEFAULT_INTERPOLATOR_MOVE_IN);
    L9:
        this.mUserInsetAmountAnimator.addUpdateListener(new Protection$$ExternalSyntheticLambda0(this));
        this.mUserInsetAmountAnimator.start();
        return;
    L8:
        r1.setDuration(DEFAULT_DURATION_OUT);
        this.mUserInsetAmountAnimator.setInterpolator(DEFAULT_INTERPOLATOR_MOVE_OUT);
        goto L9
    }

    /* JADX INFO: renamed from: lambda$animateInsetsAmount$1$androidx-core-view-insets-Protection, reason: not valid java name */
    /* synthetic */ void m2606x124db077(ValueAnimator r1) {
        setAlphaInternal(((Float) r1.getAnimatedValue()).floatValue());
    }

    void setDrawable(Drawable r1) {
        Attributes.access$900(this.mAttributes, r1);
    }
}
