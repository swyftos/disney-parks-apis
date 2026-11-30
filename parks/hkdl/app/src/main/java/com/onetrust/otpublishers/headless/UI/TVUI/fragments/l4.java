package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public final class l4 extends View.AccessibilityDelegate {
    public final /* synthetic */ r4 a;

    public l4(r4 r4Var) {
        this.a = r4Var;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (i != 16) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        r4 r4Var = this.a;
        if (r4Var.y.o()) {
            boolean z = !r4Var.Q.isChecked();
            r4Var.Q.setChecked(z);
            LogInstrumentation.d("TVPCDetail", "updateStatusForConsentCheckBox: " + z);
            r4Var.A2(z);
        } else if (!r4Var.S.isChecked()) {
            r4Var.A2(true);
            r4Var.S.setChecked(true);
            r4Var.T.setChecked(false);
        }
        return true;
    }
}
