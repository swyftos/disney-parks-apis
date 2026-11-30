package com.onetrust.otpublishers.headless.UI.Helper;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class g {

    public class a implements LifecycleEventObserver {
        public final /* synthetic */ BottomSheetDialogFragment a;
        public final /* synthetic */ FragmentActivity b;

        public a(FragmentActivity fragmentActivity, BottomSheetDialogFragment bottomSheetDialogFragment) {
            this.a = bottomSheetDialogFragment;
            this.b = fragmentActivity;
        }

        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                this.a.show(this.b.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                this.b.getLifecycle().removeObserver(this);
            }
        }
    }

    public static void a(FragmentActivity fragmentActivity, BottomSheetDialogFragment bottomSheetDialogFragment) {
        if (fragmentActivity == null) {
            OTLogger.a("OneTrust", 6, "showUIOnForeground UCP: Activity is null");
        } else if (fragmentActivity.isDestroyed()) {
            OTLogger.a("OneTrust", 6, "showUIOnForeground UCP: Activity is destroyed");
        } else {
            fragmentActivity.getLifecycle().addObserver(new a(fragmentActivity, bottomSheetDialogFragment));
        }
    }
}
