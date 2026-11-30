package com.go.disney.disneycruise.onboard.util;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public class AccessibilityUtil {
    private AccessibilityUtil() {
    }

    public static void requestAccessibilityWindowsFocus(Activity activity) {
        final View decorView = activity.getWindow().getDecorView();
        decorView.post(new Runnable() { // from class: com.go.disney.disneycruise.onboard.util.AccessibilityUtil$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilityUtil.$r8$lambda$fq9N4E7dozPqMddSWLtdysS_e4o(decorView);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$fq9N4E7dozPqMddSWLtdysS_e4o(View view) {
        view.sendAccessibilityEvent(8);
        view.performAccessibilityAction(128, null);
    }
}
