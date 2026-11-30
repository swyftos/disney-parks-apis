package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class SoftwareKeyboardControllerCompat {
    private final Impl mImpl;

    private static class Impl {
        void hide() {
        }

        void show() {
        }

        Impl() {
        }
    }

    private static class Impl20 extends Impl {
        private final View mView;

        Impl20(View r1) {
            this.mView = r1;
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void show() {
            final View r0 = this.mView;
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.isInEditMode() == false) goto L8;
        L11:
            r0.requestFocus();
        L12:
            if (r0 != null) goto L14;
            r0 = this.mView.getRootView().findViewById(R.id.content);
        L14:
            if (r0 != null) goto L16;
            return;
        L16:
            if (r0.hasWindowFocus() == false) goto L20;
            r0.post(new SoftwareKeyboardControllerCompat$Impl20$$ExternalSyntheticLambda0(r0));
            return;
        L20:
            return;
        L8:
            if (r0.onCheckIsTextEditor() == true) goto L11;
            r0 = r0.getRootView().findFocus();
            goto L12
        }

        static /* synthetic */ void lambda$show$0(View r2) {
            ((InputMethodManager) r2.getContext().getSystemService("input_method")).showSoftInput(r2, 0);
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void hide() {
            View r0 = this.mView;
            if (r0 == null) goto L6;
            ((InputMethodManager) r0.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
            return;
        }
    }

    private static class Impl30 extends Impl20 {
        private View mView;
        private WindowInsetsController mWindowInsetsController;

        Impl30(View r1) {
            super(r1);
            this.mView = r1;
        }

        Impl30(WindowInsetsController r2) {
            super(null);
            this.mWindowInsetsController = r2;
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void show() {
            if (this.mView != null) goto L5;
        L7:
            WindowInsetsController r0 = this.mWindowInsetsController;
            if (r0 != null) goto L14;
            View r1 = this.mView;
            if (r1 == null) goto L13;
            r0 = r1.getWindowInsetsController();
            goto L14
        L13:
            r0 = null;
        L14:
            if (r0 == null) goto L16;
            r0.show(WindowInsets.Type.ime());
        L16:
            super.show();
            return;
        L5:
            if (Build.VERSION.SDK_INT >= 33) goto L7;
            ((InputMethodManager) this.mView.getContext().getSystemService("input_method")).isActive();
            goto L7
        }

        @Override // androidx.core.view.SoftwareKeyboardControllerCompat.Impl20, androidx.core.view.SoftwareKeyboardControllerCompat.Impl
        void hide() {
            WindowInsetsController r0 = this.mWindowInsetsController;
            if (r0 != null) goto L9;
            View r1 = this.mView;
            if (r1 == null) goto L8;
            r0 = r1.getWindowInsetsController();
            goto L9
        L8:
            r0 = null;
        L9:
            if (r0 == null) goto L17;
            final AtomicBoolean r2 = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener r3 = new SoftwareKeyboardControllerCompat$Impl30$$ExternalSyntheticLambda0(r2);
            r0.addOnControllableInsetsChangedListener(r3);
            if (r2.get() == true) goto L15;
            View r4 = this.mView;
            if (r4 == null) goto L15;
            ((InputMethodManager) r4.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
        L15:
            r0.removeOnControllableInsetsChangedListener(r3);
            r0.hide(WindowInsets.Type.ime());
            return;
        L17:
            super.hide();
        }

        static /* synthetic */ void lambda$hide$0(AtomicBoolean r0, WindowInsetsController r1, int r2) {
            if ((r2 & 8) == 0) goto L5;
            boolean r3 = true;
        L6:
            r0.set(r3);
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    public SoftwareKeyboardControllerCompat(View r2) {
        this.mImpl = new Impl30(r2);
    }

    @Deprecated
    SoftwareKeyboardControllerCompat(WindowInsetsController r2) {
        this.mImpl = new Impl30(r2);
    }

    public void show() {
        this.mImpl.show();
    }

    public void hide() {
        this.mImpl.hide();
    }
}
