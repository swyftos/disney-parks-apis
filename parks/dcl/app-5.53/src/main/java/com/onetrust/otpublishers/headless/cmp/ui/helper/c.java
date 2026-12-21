package com.onetrust.otpublishers.headless.cmp.ui.helper;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0093a;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class c implements LifecycleEventObserver {
    public final /* synthetic */ ViewOnClickListenerC0093a a;
    public final /* synthetic */ FragmentActivity b;

    public c(ViewOnClickListenerC0093a viewOnClickListenerC0093a, FragmentActivity fragmentActivity) {
        this.a = viewOnClickListenerC0093a;
        this.b = fragmentActivity;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            try {
                try {
                    com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(this.a, this.b.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
                } catch (Exception e) {
                    OTLogger.a("OneTrust", 6, "Failed to show AG fragment on resume: " + e.getMessage());
                }
            } finally {
                this.b.getLifecycle().removeObserver(this);
            }
        }
    }
}
