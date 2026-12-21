package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0104l;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class g {
    public static void a(FragmentActivity fragmentActivity, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return;
        }
        OTLogger.a("OneTrust", 4, "Showing Preference Center");
        OTLogger.a("OneTrust", 4, oTUIDisplayReason.logReason());
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER");
        if (com.onetrust.otpublishers.headless.Internal.Preferences.f.a(fragmentActivity) == 101) {
            int i = B.$r8$clinit;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, "fragmentTag");
            B b = new B();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            b.setArguments(bundle);
            b.a(aVar);
            b.g = 1;
            b.l = oTConfiguration;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(fragmentActivity, b, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            return;
        }
        int i2 = ViewOnClickListenerC0104l.$r8$clinit;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
        ViewOnClickListenerC0104l viewOnClickListenerC0104l = new ViewOnClickListenerC0104l();
        Bundle bundle2 = new Bundle();
        bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        viewOnClickListenerC0104l.setArguments(bundle2);
        viewOnClickListenerC0104l.C = aVar;
        viewOnClickListenerC0104l.D = oTConfiguration;
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(fragmentActivity, viewOnClickListenerC0104l, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        if (com.onetrust.otpublishers.headless.Internal.d.a((Context) fragmentActivity) < 1) {
            com.onetrust.otpublishers.headless.Internal.d.a(1, (Context) fragmentActivity);
        }
    }
}
