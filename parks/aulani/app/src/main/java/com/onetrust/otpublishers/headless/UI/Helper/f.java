package com.onetrust.otpublishers.headless.UI.Helper;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.A;
import com.onetrust.otpublishers.headless.UI.fragment.C0206b;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f {
    public static void a(FragmentActivity fragmentActivity, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return;
        }
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity).a(fragmentActivity) != 101) {
            C0206b.l.getClass();
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
            Bundle bundleBundleOf = BundleKt.bundleOf(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)});
            C0206b c0206b = new C0206b();
            c0206b.setArguments(bundleBundleOf);
            c0206b.d = aVar;
            c0206b.e = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                c0206b.a = oTPublishersHeadlessSDK;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, c0206b, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
            int i = I.m;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, "fragmentTag");
            I i2 = new I();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            i2.setArguments(bundle);
            i2.a(aVar);
            i2.g = 0;
            i2.l = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, i2, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            A a = new A();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            a.setArguments(bundle2);
            a.f = aVar;
            a.g = 0;
            a.k = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, a, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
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
