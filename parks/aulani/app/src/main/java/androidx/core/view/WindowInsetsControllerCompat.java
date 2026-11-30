package androidx.core.view;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.accessibility.AccessibilityEventCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class WindowInsetsControllerCompat {
    public static final int BEHAVIOR_DEFAULT = 1;

    @Deprecated
    public static final int BEHAVIOR_SHOW_BARS_BY_SWIPE = 1;

    @Deprecated
    public static final int BEHAVIOR_SHOW_BARS_BY_TOUCH = 0;
    public static final int BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE = 2;
    private final Impl mImpl;

    private static class Impl {
        static final int KEY_BEHAVIOR = 356039078;

        void addOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        }

        void controlWindowInsetsAnimation(int r1, long r2, Interpolator r4, CancellationSignal r5, WindowInsetsAnimationControlListenerCompat r6) {
        }

        int getSystemBarsBehavior() {
            return 1;
        }

        void hide(int r1) {
        }

        public boolean isAppearanceLightNavigationBars() {
            return false;
        }

        public boolean isAppearanceLightStatusBars() {
            return false;
        }

        void removeOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        }

        public void setAppearanceLightNavigationBars(boolean r1) {
        }

        public void setAppearanceLightStatusBars(boolean r1) {
        }

        void setSystemBarsBehavior(int r1) {
        }

        void show(int r1) {
        }

        Impl() {
        }
    }

    private static class Impl20 extends Impl {
        private final SoftwareKeyboardControllerCompat mSoftwareKeyboardControllerCompat;
        protected final Window mWindow;

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void addOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void controlWindowInsetsAnimation(int r1, long r2, Interpolator r4, CancellationSignal r5, WindowInsetsAnimationControlListenerCompat r6) {
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void removeOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        }

        Impl20(Window r1, SoftwareKeyboardControllerCompat r2) {
            this.mWindow = r1;
            this.mSoftwareKeyboardControllerCompat = r2;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void show(int r3) {
            int r0 = 1;
        L4:
            if (r0 > 512) goto L10;
            if ((r3 & r0) == 0) goto L9;
            showForType(r0);
        L9:
            r0 = r0 << 1;
            goto L4
        }

        private void showForType(int r2) {
            if (r2 != 1) goto L5;
            unsetSystemUiFlag(4);
            unsetWindowFlag(1024);
            return;
        L5:
            if (r2 != 2) goto L7;
            unsetSystemUiFlag(2);
            return;
        L7:
            if (r2 == 8) goto L9;
            return;
        L9:
            this.mSoftwareKeyboardControllerCompat.show();
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void hide(int r3) {
            int r0 = 1;
        L4:
            if (r0 > 512) goto L10;
            if ((r3 & r0) == 0) goto L9;
            hideForType(r0);
        L9:
            r0 = r0 << 1;
            goto L4
        }

        private void hideForType(int r2) {
            if (r2 != 1) goto L5;
            setSystemUiFlag(4);
            return;
        L5:
            if (r2 != 2) goto L7;
            setSystemUiFlag(2);
            return;
        L7:
            if (r2 == 8) goto L9;
            return;
        L9:
            this.mSoftwareKeyboardControllerCompat.hide();
        }

        protected void setSystemUiFlag(int r2) {
            View r1 = this.mWindow.getDecorView();
            r1.setSystemUiVisibility(r2 | r1.getSystemUiVisibility());
        }

        protected void unsetSystemUiFlag(int r2) {
            View r1 = this.mWindow.getDecorView();
            int r0 = r1.getSystemUiVisibility();
            r1.setSystemUiVisibility((~r2) & r0);
        }

        protected void setWindowFlag(int r1) {
            this.mWindow.addFlags(r1);
        }

        protected void unsetWindowFlag(int r1) {
            this.mWindow.clearFlags(r1);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void setSystemBarsBehavior(int r4) {
            this.mWindow.getDecorView().setTag(356039078, Integer.valueOf(r4));
            if (r4 != 0) goto L5;
            unsetSystemUiFlag(6144);
            return;
        L5:
            if (r4 != 1) goto L7;
            unsetSystemUiFlag(4096);
            setSystemUiFlag(2048);
            return;
        L7:
            if (r4 == 2) goto L9;
            return;
        L9:
            unsetSystemUiFlag(2048);
            setSystemUiFlag(4096);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        int getSystemBarsBehavior() {
            Object r1 = this.mWindow.getDecorView().getTag(356039078);
            if (r1 != null) goto L5;
            return 1;
        L5:
            return ((Integer) r1).intValue();
        }
    }

    private static class Impl23 extends Impl20 {
        Impl23(Window r1, SoftwareKeyboardControllerCompat r2) {
            super(r1, r2);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightStatusBars() {
            if ((this.mWindow.getDecorView().getSystemUiVisibility() & 8192) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void setAppearanceLightStatusBars(boolean r2) {
            if (r2 == false) goto L6;
            unsetWindowFlag(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
            setWindowFlag(Integer.MIN_VALUE);
            setSystemUiFlag(8192);
            return;
        L6:
            unsetSystemUiFlag(8192);
        }
    }

    private static class Impl26 extends Impl23 {
        Impl26(Window r1, SoftwareKeyboardControllerCompat r2) {
            super(r1, r2);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightNavigationBars() {
            if ((this.mWindow.getDecorView().getSystemUiVisibility() & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void setAppearanceLightNavigationBars(boolean r2) {
            if (r2 == false) goto L6;
            unsetWindowFlag(134217728);
            setWindowFlag(Integer.MIN_VALUE);
            setSystemUiFlag(16);
            return;
        L6:
            unsetSystemUiFlag(16);
        }
    }

    private static class Impl30 extends Impl {
        final WindowInsetsControllerCompat mCompatController;
        final WindowInsetsController mInsetsController;
        private final SimpleArrayMap<OnControllableInsetsChangedListener, WindowInsetsController.OnControllableInsetsChangedListener> mListeners;
        final SoftwareKeyboardControllerCompat mSoftwareKeyboardControllerCompat;
        protected Window mWindow;

        Impl30(Window r2, WindowInsetsControllerCompat r3, SoftwareKeyboardControllerCompat r4) {
            this(r2.getInsetsController(), r3, r4);
            this.mWindow = r2;
        }

        Impl30(WindowInsetsController r2, WindowInsetsControllerCompat r3, SoftwareKeyboardControllerCompat r4) {
            this.mListeners = new SimpleArrayMap();
            this.mInsetsController = r2;
            this.mCompatController = r3;
            this.mSoftwareKeyboardControllerCompat = r4;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void show(int r2) {
            if ((r2 & 8) == 0) goto L5;
            this.mSoftwareKeyboardControllerCompat.show();
        L5:
            this.mInsetsController.show(r2 & (-9));
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void hide(int r2) {
            if ((r2 & 8) == 0) goto L5;
            this.mSoftwareKeyboardControllerCompat.hide();
        L5:
            this.mInsetsController.hide(r2 & (-9));
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightStatusBars() {
            this.mInsetsController.setSystemBarsAppearance(0, 0);
            if ((this.mInsetsController.getSystemBarsAppearance() & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void setAppearanceLightStatusBars(boolean r3) {
            if (r3 == false) goto L10;
            if (this.mWindow == null) goto L7;
            setSystemUiFlag(8192);
        L7:
            this.mInsetsController.setSystemBarsAppearance(8, 8);
            return;
        L10:
            if (this.mWindow == null) goto L12;
            unsetSystemUiFlag(8192);
        L12:
            this.mInsetsController.setSystemBarsAppearance(0, 8);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightNavigationBars() {
            this.mInsetsController.setSystemBarsAppearance(0, 0);
            if ((this.mInsetsController.getSystemBarsAppearance() & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        public void setAppearanceLightNavigationBars(boolean r2) {
            if (r2 == false) goto L10;
            if (this.mWindow == null) goto L7;
            setSystemUiFlag(16);
        L7:
            this.mInsetsController.setSystemBarsAppearance(16, 16);
            return;
        L10:
            if (this.mWindow == null) goto L12;
            unsetSystemUiFlag(16);
        L12:
            this.mInsetsController.setSystemBarsAppearance(0, 16);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void controlWindowInsetsAnimation(int r2, long r3, Interpolator r5, CancellationSignal r6, final WindowInsetsAnimationControlListenerCompat r7) {
            WindowInsetsAnimationControlListener r8 = new AnonymousClass1(this, r7);
            this.mInsetsController.controlWindowInsetsAnimation(r2, r3, r5, r6, r8);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void setSystemBarsBehavior(int r4) {
            Window r0 = this.mWindow;
            if (r0 == null) goto L17;
            r0.getDecorView().setTag(356039078, Integer.valueOf(r4));
            if (r4 != 0) goto L7;
            unsetSystemUiFlag(6144);
            return;
        L7:
            if (r4 != 1) goto L9;
            unsetSystemUiFlag(4096);
            setSystemUiFlag(2048);
            return;
        L9:
            if (r4 == 2) goto L11;
            return;
        L11:
            unsetSystemUiFlag(2048);
            setSystemUiFlag(4096);
            return;
        L17:
            this.mInsetsController.setSystemBarsBehavior(r4);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        int getSystemBarsBehavior() {
            Window r0 = this.mWindow;
            if (r0 == null) goto L11;
            Object r1 = r0.getDecorView().getTag(356039078);
            if (r1 != null) goto L7;
            return 1;
        L7:
            return ((Integer) r1).intValue();
        L11:
            return this.mInsetsController.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void addOnControllableInsetsChangedListener(final OnControllableInsetsChangedListener r3) {
            if (this.mListeners.containsKey(r3) == false) goto L5;
            return;
        L5:
            WindowInsetsController.OnControllableInsetsChangedListener r0 = new WindowInsetsControllerCompat$Impl30$$ExternalSyntheticLambda0(this, r3);
            this.mListeners.put(r3, r0);
            this.mInsetsController.addOnControllableInsetsChangedListener(r0);
        }

        /* JADX INFO: renamed from: lambda$addOnControllableInsetsChangedListener$0$androidx-core-view-WindowInsetsControllerCompat$Impl30, reason: not valid java name */
        /* synthetic */ void m2604xe96d8c51(OnControllableInsetsChangedListener r2, WindowInsetsController r3, int r4) {
            if (this.mInsetsController != r3) goto L6;
            r2.onControllableInsetsChanged(this.mCompatController, r4);
            return;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl
        void removeOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r2) {
            WindowInsetsController.OnControllableInsetsChangedListener r3 = this.mListeners.remove(r2);
            if (r3 == null) goto L6;
            this.mInsetsController.removeOnControllableInsetsChangedListener(r3);
            return;
        }

        protected void unsetSystemUiFlag(int r2) {
            View r1 = this.mWindow.getDecorView();
            int r0 = r1.getSystemUiVisibility();
            r1.setSystemUiVisibility((~r2) & r0);
        }

        protected void setSystemUiFlag(int r2) {
            View r1 = this.mWindow.getDecorView();
            r1.setSystemUiVisibility(r2 | r1.getSystemUiVisibility());
        }
    }

    private static class Impl31 extends Impl30 {
        Impl31(Window r1, WindowInsetsControllerCompat r2, SoftwareKeyboardControllerCompat r3) {
            super(r1, r2, r3);
        }

        Impl31(WindowInsetsController r1, WindowInsetsControllerCompat r2, SoftwareKeyboardControllerCompat r3) {
            super(r1, r2, r3);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl30, androidx.core.view.WindowInsetsControllerCompat.Impl
        void setSystemBarsBehavior(int r1) {
            this.mInsetsController.setSystemBarsBehavior(r1);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl30, androidx.core.view.WindowInsetsControllerCompat.Impl
        int getSystemBarsBehavior() {
            return this.mInsetsController.getSystemBarsBehavior();
        }
    }

    private static class Impl35 extends Impl31 {
        Impl35(Window r1, WindowInsetsControllerCompat r2, SoftwareKeyboardControllerCompat r3) {
            super(r1, r2, r3);
        }

        Impl35(WindowInsetsController r1, WindowInsetsControllerCompat r2, SoftwareKeyboardControllerCompat r3) {
            super(r1, r2, r3);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl30, androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightStatusBars() {
            if ((this.mInsetsController.getSystemBarsAppearance() & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.Impl30, androidx.core.view.WindowInsetsControllerCompat.Impl
        public boolean isAppearanceLightNavigationBars() {
            if ((this.mInsetsController.getSystemBarsAppearance() & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface OnControllableInsetsChangedListener {
        void onControllableInsetsChanged(WindowInsetsControllerCompat r1, int r2);
    }

    @Deprecated
    private WindowInsetsControllerCompat(WindowInsetsController r3) {
        if (Build.VERSION.SDK_INT < 35) goto L6;
        this.mImpl = new Impl35(r3, this, new SoftwareKeyboardControllerCompat(r3));
        return;
    L6:
        this.mImpl = new Impl30(r3, this, new SoftwareKeyboardControllerCompat(r3));
    }

    public WindowInsetsControllerCompat(Window r3, View r4) {
        SoftwareKeyboardControllerCompat r0 = new SoftwareKeyboardControllerCompat(r4);
        if (Build.VERSION.SDK_INT < 35) goto L6;
        this.mImpl = new Impl35(r3, this, r0);
        return;
    L6:
        this.mImpl = new Impl30(r3, this, r0);
    }

    @Deprecated
    public static WindowInsetsControllerCompat toWindowInsetsControllerCompat(WindowInsetsController r1) {
        return new WindowInsetsControllerCompat(r1);
    }

    public void show(int r1) {
        this.mImpl.show(r1);
    }

    public void hide(int r1) {
        this.mImpl.hide(r1);
    }

    public boolean isAppearanceLightStatusBars() {
        return this.mImpl.isAppearanceLightStatusBars();
    }

    public void setAppearanceLightStatusBars(boolean r1) {
        this.mImpl.setAppearanceLightStatusBars(r1);
    }

    public boolean isAppearanceLightNavigationBars() {
        return this.mImpl.isAppearanceLightNavigationBars();
    }

    public void setAppearanceLightNavigationBars(boolean r1) {
        this.mImpl.setAppearanceLightNavigationBars(r1);
    }

    public void controlWindowInsetsAnimation(int r1, long r2, Interpolator r4, CancellationSignal r5, WindowInsetsAnimationControlListenerCompat r6) {
        this.mImpl.controlWindowInsetsAnimation(r1, r2, r4, r5, r6);
    }

    public void setSystemBarsBehavior(int r1) {
        this.mImpl.setSystemBarsBehavior(r1);
    }

    public int getSystemBarsBehavior() {
        return this.mImpl.getSystemBarsBehavior();
    }

    public void addOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        this.mImpl.addOnControllableInsetsChangedListener(r1);
    }

    public void removeOnControllableInsetsChangedListener(OnControllableInsetsChangedListener r1) {
        this.mImpl.removeOnControllableInsetsChangedListener(r1);
    }
}
