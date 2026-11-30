package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.R;
import androidx.core.graphics.Insets;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class WindowInsetsAnimationCompat {
    private static final boolean DEBUG = false;
    private static final String TAG = "WindowInsetsAnimCompat";
    private Impl mImpl;

    public static final class BoundsCompat {
        private final Insets mLowerBound;
        private final Insets mUpperBound;

        public BoundsCompat(Insets r1, Insets r2) {
            this.mLowerBound = r1;
            this.mUpperBound = r2;
        }

        private BoundsCompat(WindowInsetsAnimation.Bounds r2) {
            this.mLowerBound = Impl30.getLowerBounds(r2);
            this.mUpperBound = Impl30.getHigherBounds(r2);
        }

        public Insets getLowerBound() {
            return this.mLowerBound;
        }

        public Insets getUpperBound() {
            return this.mUpperBound;
        }

        public BoundsCompat inset(Insets r7) {
            return new BoundsCompat(WindowInsetsCompat.insetInsets(this.mLowerBound, r7.left, r7.top, r7.right, r7.bottom), WindowInsetsCompat.insetInsets(this.mUpperBound, r7.left, r7.top, r7.right, r7.bottom));
        }

        public String toString() {
            return "Bounds{lower=" + this.mLowerBound + " upper=" + this.mUpperBound + "}";
        }

        public WindowInsetsAnimation.Bounds toBounds() {
            return Impl30.createPlatformBounds(this);
        }

        public static BoundsCompat toBoundsCompat(WindowInsetsAnimation.Bounds r1) {
            return new BoundsCompat(r1);
        }
    }

    public static abstract class Callback {
        public static final int DISPATCH_MODE_CONTINUE_ON_SUBTREE = 1;
        public static final int DISPATCH_MODE_STOP = 0;
        WindowInsetsCompat mDispachedInsets;
        private final int mDispatchMode;

        @Retention(RetentionPolicy.SOURCE)
        public @interface DispatchMode {
        }

        public void onEnd(WindowInsetsAnimationCompat r1) {
        }

        public void onPrepare(WindowInsetsAnimationCompat r1) {
        }

        public abstract WindowInsetsCompat onProgress(WindowInsetsCompat r1, List<WindowInsetsAnimationCompat> r2);

        public BoundsCompat onStart(WindowInsetsAnimationCompat r1, BoundsCompat r2) {
            return r2;
        }

        public Callback(int r1) {
            this.mDispatchMode = r1;
        }

        public final int getDispatchMode() {
            return this.mDispatchMode;
        }
    }

    private static class Impl {
        private float mAlpha;
        private final long mDurationMillis;
        private float mFraction;
        private final Interpolator mInterpolator;
        private final int mTypeMask;

        Impl(int r2, Interpolator r3, long r4) {
            this.mAlpha = 1.0f;
            this.mTypeMask = r2;
            this.mInterpolator = r3;
            this.mDurationMillis = r4;
        }

        public int getTypeMask() {
            return this.mTypeMask;
        }

        public float getFraction() {
            return this.mFraction;
        }

        public float getInterpolatedFraction() {
            Interpolator r0 = this.mInterpolator;
            if (r0 == null) goto L7;
            return r0.getInterpolation(this.mFraction);
        L7:
            return this.mFraction;
        }

        public Interpolator getInterpolator() {
            return this.mInterpolator;
        }

        public long getDurationMillis() {
            return this.mDurationMillis;
        }

        public float getAlpha() {
            return this.mAlpha;
        }

        public void setFraction(float r1) {
            this.mFraction = r1;
        }

        public void setAlpha(float r1) {
            this.mAlpha = r1;
        }
    }

    private static class Impl21 extends Impl {
        private static final Interpolator HIDE_IME_INTERPOLATOR = null;
        private static final Interpolator HIDE_SYSTEM_BAR_INTERPOLATOR = null;
        private static final Interpolator SHOW_IME_INTERPOLATOR = null;
        private static final Interpolator SHOW_SYSTEM_BAR_INTERPOLATOR = null;

        private static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {
            private static final int COMPAT_ANIMATION_DURATION_IME = 160;
            private static final int COMPAT_ANIMATION_DURATION_SYSTEM_BAR = 250;
            final Callback mCallback;
            private WindowInsetsCompat mLastInsets;

            Impl21OnApplyWindowInsetsListener(View r1, Callback r2) {
                this.mCallback = r2;
                WindowInsetsCompat r3 = ViewCompat.getRootWindowInsets(r1);
                if (r3 == null) goto L5;
                WindowInsetsCompat r4 = new WindowInsetsCompat.Builder(r3).build();
            L6:
                this.mLastInsets = r4;
                return;
            L5:
                r4 = null;
                goto L6
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(final View r13, WindowInsets r14) {
                if (r13.isLaidOut() == true) goto L6;
                this.mLastInsets = WindowInsetsCompat.toWindowInsetsCompat(r14, r13);
                return Impl21.forwardToViewIfNeeded(r13, r14);
            L6:
                final WindowInsetsCompat r3 = WindowInsetsCompat.toWindowInsetsCompat(r14, r13);
                if (this.mLastInsets != null) goto L10;
                this.mLastInsets = ViewCompat.getRootWindowInsets(r13);
            L10:
                if (this.mLastInsets != null) goto L13;
                this.mLastInsets = r3;
                return Impl21.forwardToViewIfNeeded(r13, r14);
            L13:
                Callback r0 = Impl21.getCallback(r13);
                if (r0 != null) goto L16;
            L19:
                int[] r1 = new int[1];
                int[] r2 = new int[1];
                Impl21.buildAnimationMask(r3, this.mLastInsets, r1, r2);
                int r4 = r1[0];
                int r5 = r2[0];
                final int r6 = r4 | r5;
                if (r6 != 0) goto L23;
                this.mLastInsets = r3;
                return Impl21.forwardToViewIfNeeded(r13, r14);
            L23:
                final WindowInsetsCompat r7 = this.mLastInsets;
                Interpolator r8 = Impl21.createInsetInterpolator(r4, r5);
                if ((WindowInsetsCompat.Type.ime() & r6) == 0) goto L26;
                long r9 = 160;
            L27:
                final WindowInsetsAnimationCompat r10 = new WindowInsetsAnimationCompat(r6, r8, r9);
                r10.setFraction(0.0f);
                final ValueAnimator r11 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(r10.getDurationMillis());
                final BoundsCompat r12 = Impl21.computeAnimationBounds(r3, r7, r6);
                Impl21.dispatchOnPrepare(r13, r10, r3, false);
                r11.addUpdateListener(new AnonymousClass1(this, r10, r3, r7, r6, r13));
                r11.addListener(new AnonymousClass2(this, r10, r13));
                OneShotPreDrawListener.add(r13, new AnonymousClass3(this, r13, r10, r12, r11));
                this.mLastInsets = r3;
                return Impl21.forwardToViewIfNeeded(r13, r14);
            L26:
                r9 = 250;
                goto L27
            L16:
                if (Objects.equals(r0.mDispachedInsets, r3) == false) goto L19;
                return Impl21.forwardToViewIfNeeded(r13, r14);
            }
        }

        static {
            SHOW_IME_INTERPOLATOR = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
            HIDE_IME_INTERPOLATOR = new FastOutLinearInInterpolator();
            SHOW_SYSTEM_BAR_INTERPOLATOR = new DecelerateInterpolator(1.5f);
            HIDE_SYSTEM_BAR_INTERPOLATOR = new AccelerateInterpolator(1.5f);
        }

        Impl21(int r1, Interpolator r2, long r3) {
            super(r1, r2, r3);
        }

        static void setCallback(View r1, Callback r2) {
            if (r2 == null) goto L4;
            View.OnApplyWindowInsetsListener r3 = createProxyListener(r1, r2);
        L5:
            r1.setTag(R.id.tag_window_insets_animation_callback, r3);
            if (r1.getTag(R.id.tag_compat_insets_dispatch) == null) goto L8;
            return;
        L8:
            if (r1.getTag(R.id.tag_on_apply_window_listener) != null) goto L12;
            r1.setOnApplyWindowInsetsListener(r3);
            return;
        L12:
            return;
        L4:
            r3 = null;
            goto L5
        }

        private static View.OnApplyWindowInsetsListener createProxyListener(View r1, Callback r2) {
            return new Impl21OnApplyWindowInsetsListener(r1, r2);
        }

        static BoundsCompat computeAnimationBounds(WindowInsetsCompat r4, WindowInsetsCompat r5, int r6) {
            Insets r7 = r4.getInsets(r6);
            Insets r8 = r5.getInsets(r6);
            return new BoundsCompat(Insets.of(Math.min(r7.left, r8.left), Math.min(r7.top, r8.top), Math.min(r7.right, r8.right), Math.min(r7.bottom, r8.bottom)), Insets.of(Math.max(r7.left, r8.left), Math.max(r7.top, r8.top), Math.max(r7.right, r8.right), Math.max(r7.bottom, r8.bottom)));
        }

        static void buildAnimationMask(WindowInsetsCompat r8, WindowInsetsCompat r9, int[] r10, int[] r11) {
            int r1 = 1;
        L4:
            if (r1 > 512) goto L32;
            Insets r2 = r8.getInsets(r1);
            Insets r3 = r9.getInsets(r1);
            if (r2.left <= r3.left) goto L8;
        L15:
            boolean r4 = true;
        L17:
            if (r2.left >= r3.left) goto L19;
        L26:
            boolean r5 = true;
        L27:
            if (r4 == r5) goto L31;
            if (r4 == false) goto L30;
            r10[0] = r10[0] | r1;
            goto L31
        L30:
            r11[0] = r11[0] | r1;
        L31:
            r1 = r1 << 1;
            goto L4
        L19:
            if (r2.top < r3.top) goto L26;
            if (r2.right < r3.right) goto L26;
            if (r2.bottom < r3.bottom) goto L26;
            r5 = false;
            goto L27
        L8:
            if (r2.top > r3.top) goto L15;
            if (r2.right > r3.right) goto L15;
            if (r2.bottom > r3.bottom) goto L15;
            r4 = false;
            goto L17
        }

        static Interpolator createInsetInterpolator(int r1, int r2) {
            if ((WindowInsetsCompat.Type.ime() & r1) == 0) goto L7;
            return SHOW_IME_INTERPOLATOR;
        L7:
            if ((WindowInsetsCompat.Type.ime() & r2) == 0) goto L11;
            return HIDE_IME_INTERPOLATOR;
        L11:
            if ((r1 & WindowInsetsCompat.Type.systemBars()) == 0) goto L15;
            return SHOW_SYSTEM_BAR_INTERPOLATOR;
        L15:
            if ((WindowInsetsCompat.Type.systemBars() & r2) != 0) goto L17;
            return null;
        L17:
            return HIDE_SYSTEM_BAR_INTERPOLATOR;
        }

        static WindowInsetsCompat interpolateInsets(WindowInsetsCompat r12, WindowInsetsCompat r13, float r14, int r15) {
            WindowInsetsCompat.Builder r0 = new WindowInsetsCompat.Builder(r12);
            int r1 = 1;
        L4:
            if (r1 > 512) goto L11;
            if ((r15 & r1) != 0) goto L8;
            r0.setInsets(r1, r12.getInsets(r1));
        L9:
            r1 = r1 << 1;
            goto L4
        L8:
            Insets r2 = r12.getInsets(r1);
            Insets r3 = r13.getInsets(r1);
            float r5 = 1.0f - r14;
            r0.setInsets(r1, WindowInsetsCompat.insetInsets(r2, (int) (((double) ((r2.left - r3.left) * r5)) + 0.5d), (int) (((double) ((r2.top - r3.top) * r5)) + 0.5d), (int) (((double) ((r2.right - r3.right) * r5)) + 0.5d), (int) (((double) ((r2.bottom - r3.bottom) * r5)) + 0.5d)));
            goto L9
        L11:
            return r0.build();
        }

        static WindowInsets forwardToViewIfNeeded(View r1, WindowInsets r2) {
            if (r1.getTag(R.id.tag_on_apply_window_listener) == null) goto L6;
            return r2;
        L6:
            return r1.onApplyWindowInsets(r2);
        }

        static void dispatchOnPrepare(View r2, WindowInsetsAnimationCompat r3, WindowInsetsCompat r4, boolean r5) {
            Callback r0 = getCallback(r2);
            int r1 = 0;
            if (r0 == null) goto L11;
            r0.mDispachedInsets = r4;
            if (r5 == true) goto L11;
            r0.onPrepare(r3);
            if (r0.getDispatchMode() != 0) goto L9;
            r5 = true;
            goto L11
        L9:
            r5 = false;
        L11:
            if ((r2 instanceof ViewGroup) == false) goto L16;
            ViewGroup r6 = (ViewGroup) r2;
        L14:
            if (r1 >= r6.getChildCount()) goto L18;
            dispatchOnPrepare(r6.getChildAt(r1), r3, r4, r5);
            r1 = r1 + 1;
            goto L14
        L18:
            return;
        }

        static void dispatchOnStart(View r2, WindowInsetsAnimationCompat r3, BoundsCompat r4) {
            Callback r0 = getCallback(r2);
            if (r0 == null) goto L8;
            r0.onStart(r3, r4);
            if (r0.getDispatchMode() != 0) goto L8;
            return;
        L8:
            if ((r2 instanceof ViewGroup) == false) goto L13;
            ViewGroup r5 = (ViewGroup) r2;
            int r1 = 0;
        L11:
            if (r1 >= r5.getChildCount()) goto L16;
            dispatchOnStart(r5.getChildAt(r1), r3, r4);
            r1 = r1 + 1;
            goto L11
        L16:
            return;
        }

        static void dispatchOnProgress(View r2, WindowInsetsCompat r3, List<WindowInsetsAnimationCompat> r4) {
            Callback r0 = getCallback(r2);
            if (r0 == null) goto L8;
            r3 = r0.onProgress(r3, r4);
            if (r0.getDispatchMode() != 0) goto L8;
            return;
        L8:
            if ((r2 instanceof ViewGroup) == false) goto L13;
            ViewGroup r5 = (ViewGroup) r2;
            int r1 = 0;
        L11:
            if (r1 >= r5.getChildCount()) goto L16;
            dispatchOnProgress(r5.getChildAt(r1), r3, r4);
            r1 = r1 + 1;
            goto L11
        L16:
            return;
        }

        static void dispatchOnEnd(View r2, WindowInsetsAnimationCompat r3) {
            Callback r0 = getCallback(r2);
            if (r0 == null) goto L8;
            r0.onEnd(r3);
            if (r0.getDispatchMode() != 0) goto L8;
            return;
        L8:
            if ((r2 instanceof ViewGroup) == false) goto L13;
            ViewGroup r4 = (ViewGroup) r2;
            int r1 = 0;
        L11:
            if (r1 >= r4.getChildCount()) goto L16;
            dispatchOnEnd(r4.getChildAt(r1), r3);
            r1 = r1 + 1;
            goto L11
        L16:
            return;
        }

        static Callback getCallback(View r1) {
            Object r2 = r1.getTag(R.id.tag_window_insets_animation_callback);
            if ((r2 instanceof Impl21OnApplyWindowInsetsListener) == true) goto L5;
            return null;
        L5:
            return ((Impl21OnApplyWindowInsetsListener) r2).mCallback;
        }
    }

    private static class Impl30 extends Impl {
        private final WindowInsetsAnimation mWrapped;

        private static class ProxyCallback extends WindowInsetsAnimation.Callback {
            private final HashMap<WindowInsetsAnimation, WindowInsetsAnimationCompat> mAnimations;
            private final Callback mCompat;
            private List<WindowInsetsAnimationCompat> mRORunningAnimations;
            private ArrayList<WindowInsetsAnimationCompat> mTmpRunningAnimations;

            ProxyCallback(Callback r2) {
                super(r2.getDispatchMode());
                this.mAnimations = new HashMap();
                this.mCompat = r2;
            }

            private WindowInsetsAnimationCompat getWindowInsetsAnimationCompat(WindowInsetsAnimation r2) {
                WindowInsetsAnimationCompat r0 = this.mAnimations.get(r2);
                if (r0 != null) goto L6;
                WindowInsetsAnimationCompat r1 = WindowInsetsAnimationCompat.toWindowInsetsAnimationCompat(r2);
                this.mAnimations.put(r2, r1);
                return r1;
            L6:
                return r0;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation r2) {
                this.mCompat.onPrepare(getWindowInsetsAnimationCompat(r2));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation r2, WindowInsetsAnimation.Bounds r3) {
                return this.mCompat.onStart(getWindowInsetsAnimationCompat(r2), BoundsCompat.toBoundsCompat(r3)).toBounds();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets r4, List<WindowInsetsAnimation> r5) {
                ArrayList<WindowInsetsAnimationCompat> r0 = this.mTmpRunningAnimations;
                if (r0 != null) goto L5;
                ArrayList<WindowInsetsAnimationCompat> r1 = new ArrayList(r5.size());
                this.mTmpRunningAnimations = r1;
                this.mRORunningAnimations = Collections.unmodifiableList(r1);
            L6:
                int r2 = r5.size() - 1;
            L7:
                if (r2 < 0) goto L10;
                WindowInsetsAnimation r3 = r5.get(r2);
                WindowInsetsAnimationCompat r6 = getWindowInsetsAnimationCompat(r3);
                r6.setFraction(r3.getFraction());
                this.mTmpRunningAnimations.add(r6);
                r2 = r2 - 1;
                goto L7
            L10:
                return this.mCompat.onProgress(WindowInsetsCompat.toWindowInsetsCompat(r4), this.mRORunningAnimations).toWindowInsets();
            L5:
                r0.clear();
                goto L6
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation r3) {
                this.mCompat.onEnd(getWindowInsetsAnimationCompat(r3));
                this.mAnimations.remove(r3);
            }
        }

        Impl30(WindowInsetsAnimation r5) {
            super(0, null, 0);
            this.mWrapped = r5;
        }

        Impl30(int r2, Interpolator r3, long r4) {
            this(new WindowInsetsAnimation(r2, r3, r4));
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public int getTypeMask() {
            return this.mWrapped.getTypeMask();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public Interpolator getInterpolator() {
            return this.mWrapped.getInterpolator();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public long getDurationMillis() {
            return this.mWrapped.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float getFraction() {
            return this.mWrapped.getFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public void setFraction(float r1) {
            this.mWrapped.setFraction(r1);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float getInterpolatedFraction() {
            return this.mWrapped.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public float getAlpha() {
            return this.mWrapped.getAlpha();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        public void setAlpha(float r1) {
            this.mWrapped.setAlpha(r1);
        }

        public static void setCallback(View r1, Callback r2) {
            if (r2 == null) goto L4;
            ProxyCallback r0 = new ProxyCallback(r2);
        L5:
            r1.setWindowInsetsAnimationCallback(r0);
            return;
        L4:
            r0 = null;
            goto L5
        }

        public static WindowInsetsAnimation.Bounds createPlatformBounds(BoundsCompat r2) {
            return new WindowInsetsAnimation.Bounds(r2.getLowerBound().toPlatformInsets(), r2.getUpperBound().toPlatformInsets());
        }

        public static Insets getLowerBounds(WindowInsetsAnimation.Bounds r0) {
            return Insets.toCompatInsets(r0.getLowerBound());
        }

        public static Insets getHigherBounds(WindowInsetsAnimation.Bounds r0) {
            return Insets.toCompatInsets(r0.getUpperBound());
        }
    }

    public WindowInsetsAnimationCompat(int r2, Interpolator r3, long r4) {
        this.mImpl = new Impl30(r2, r3, r4);
    }

    private WindowInsetsAnimationCompat(WindowInsetsAnimation r5) {
        this(0, null, 0);
        this.mImpl = new Impl30(r5);
    }

    public int getTypeMask() {
        return this.mImpl.getTypeMask();
    }

    public float getFraction() {
        return this.mImpl.getFraction();
    }

    public float getInterpolatedFraction() {
        return this.mImpl.getInterpolatedFraction();
    }

    public Interpolator getInterpolator() {
        return this.mImpl.getInterpolator();
    }

    public long getDurationMillis() {
        return this.mImpl.getDurationMillis();
    }

    public void setFraction(float r1) {
        this.mImpl.setFraction(r1);
    }

    public float getAlpha() {
        return this.mImpl.getAlpha();
    }

    public void setAlpha(float r1) {
        this.mImpl.setAlpha(r1);
    }

    static WindowInsetsAnimationCompat toWindowInsetsAnimationCompat(WindowInsetsAnimation r1) {
        return new WindowInsetsAnimationCompat(r1);
    }

    static void setCallback(View r0, Callback r1) {
        Impl30.setCallback(r0, r1);
    }
}
