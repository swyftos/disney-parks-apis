package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.n;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public class b extends n implements TraceFieldInterface {
    public Trace _nr_trace;
    private boolean waitingForDismissAllowingStateLoss;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b, reason: collision with other inner class name */
    private class C0006b extends BottomSheetBehavior.g {
        private C0006b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onStateChanged(View view, int i) {
            if (i == 5) {
                b.this.dismissAfterAnimation();
            }
        }
    }

    public b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAfterAnimation() {
        if (this.waitingForDismissAllowingStateLoss) {
            super/*androidx.fragment.app.l*/.dismissAllowingStateLoss();
        } else {
            super/*androidx.fragment.app.l*/.dismiss();
        }
    }

    private void dismissWithAnimation(BottomSheetBehavior<?> bottomSheetBehavior, boolean z) {
        this.waitingForDismissAllowingStateLoss = z;
        if (bottomSheetBehavior.getState() == 5) {
            dismissAfterAnimation();
            return;
        }
        if (getDialog() instanceof com.google.android.material.bottomsheet.a) {
            ((com.google.android.material.bottomsheet.a) getDialog()).l();
        }
        bottomSheetBehavior.addBottomSheetCallback(new C0006b());
        bottomSheetBehavior.setState(5);
    }

    private boolean tryDismissWithAnimation(boolean z) {
        Object dialog = getDialog();
        if (!(dialog instanceof com.google.android.material.bottomsheet.a)) {
            return false;
        }
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialog;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorI = aVar.i();
        if (!bottomSheetBehaviorI.isHideable() || !aVar.j()) {
            return false;
        }
        dismissWithAnimation(bottomSheetBehaviorI, z);
        return true;
    }

    public void dismiss() {
        if (tryDismissWithAnimation(false)) {
            return;
        }
        super/*androidx.fragment.app.l*/.dismiss();
    }

    public void dismissAllowingStateLoss() {
        if (tryDismissWithAnimation(true)) {
            return;
        }
        super/*androidx.fragment.app.l*/.dismissAllowingStateLoss();
    }

    public Dialog onCreateDialog(Bundle bundle) {
        return new com.google.android.material.bottomsheet.a(getContext(), getTheme());
    }

    protected void onStart() {
        super/*androidx.fragment.app.l*/.onStart();
    }

    protected void onStop() {
        super/*androidx.fragment.app.l*/.onStop();
    }

    @SuppressLint({"ValidFragment"})
    public b(int i) {
        super(i);
    }
}
