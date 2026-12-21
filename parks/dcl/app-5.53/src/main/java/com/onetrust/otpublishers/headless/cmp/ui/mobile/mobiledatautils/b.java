package com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b implements LifecycleEventObserver {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ BottomSheetDialogFragment c;

    public b(FragmentActivity fragmentActivity, BottomSheetDialogFragment bottomSheetDialogFragment, String str) {
        this.a = fragmentActivity;
        this.b = str;
        this.c = bottomSheetDialogFragment;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) != 0) {
            return;
        }
        try {
            try {
                if (!this.a.isDestroyed() && !this.a.isFinishing()) {
                    FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
                    if (supportFragmentManager.isDestroyed()) {
                        OTLogger.a("OneTrust", 6, "showUIOnForeground, onResume : FragmentManager is destroyed - ".concat(this.b));
                        return;
                    } else {
                        this.c.show(supportFragmentManager, this.b);
                        return;
                    }
                }
                OTLogger.a("OneTrust", 6, "showUIOnForeground, onResume : Activity is destroyed - ".concat(this.b));
            } catch (IllegalStateException e) {
                OTLogger.a("OneTrust", 6, "showUIOnForeground, Failed to show fragment: " + e.getMessage());
            }
        } finally {
            this.a.getLifecycle().removeObserver(this);
        }
    }
}
