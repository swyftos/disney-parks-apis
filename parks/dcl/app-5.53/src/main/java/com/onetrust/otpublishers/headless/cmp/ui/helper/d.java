package com.onetrust.otpublishers.headless.cmp.ui.helper;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.C0094b;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.B;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class d {
    public static void a(FragmentActivity fragmentActivity, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return;
        }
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
            b.g = 0;
            b.l = oTConfiguration;
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(fragmentActivity, b, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            C0094b.l.getClass();
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)});
            C0094b c0094b = new C0094b();
            c0094b.setArguments(bundleBundleOf);
            c0094b.d = aVar;
            c0094b.e = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                c0094b.a = oTPublishersHeadlessSDK;
            }
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(fragmentActivity, c0094b, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        }
        OTLogger.a("OneTrust", 4, "Showing Banner");
        OTLogger.a("OneTrust", 4, oTUIDisplayReason.logReason());
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(1);
        bVar.f = oTUIDisplayReason;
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
