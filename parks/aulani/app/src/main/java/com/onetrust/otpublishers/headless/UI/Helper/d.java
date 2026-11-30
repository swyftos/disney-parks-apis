package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0205a;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class d implements LifecycleEventObserver {
    public final /* synthetic */ ViewOnClickListenerC0205a a;
    public final /* synthetic */ FragmentActivity b;

    public d(ViewOnClickListenerC0205a viewOnClickListenerC0205a, FragmentActivity fragmentActivity) {
        this.a = viewOnClickListenerC0205a;
        this.b = fragmentActivity;
    }

    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
            this.a.show(this.b.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
            this.b.getLifecycle().removeObserver(this);
        }
    }
}
