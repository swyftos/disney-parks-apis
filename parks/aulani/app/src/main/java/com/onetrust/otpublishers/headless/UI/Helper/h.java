package com.onetrust.otpublishers.headless.UI.Helper;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.A;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0213i;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.I;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class h {
    public static void a(FragmentActivity fragmentActivity, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (com.onetrust.otpublishers.headless.Internal.d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return;
        }
        OTLogger.a("OneTrust", 4, "Showing Preference Center");
        OTLogger.a("OneTrust", 4, oTUIDisplayReason.logReason());
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity).a(fragmentActivity) != 101) {
            ViewOnClickListenerC0213i viewOnClickListenerC0213i = new ViewOnClickListenerC0213i();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            viewOnClickListenerC0213i.setArguments(bundle);
            viewOnClickListenerC0213i.C = aVar;
            viewOnClickListenerC0213i.D = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                viewOnClickListenerC0213i.y = oTPublishersHeadlessSDK;
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                int i = com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f.W;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f fVar = new com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                fVar.setArguments(bundle2);
                fVar.C = aVar;
                fVar.D = oTConfiguration;
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, fVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (aVar != null) {
                    aVar.a(bVar);
                } else {
                    OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
                }
                if (com.onetrust.otpublishers.headless.Internal.d.a((Context) fragmentActivity) < 1) {
                    com.onetrust.otpublishers.headless.Internal.d.a(1, (Context) fragmentActivity);
                    return;
                }
                return;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, viewOnClickListenerC0213i, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        } else if (com.onetrust.otpublishers.headless.cmp.g.a) {
            int i2 = I.m;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, "fragmentTag");
            I i3 = new I();
            Bundle bundle3 = new Bundle();
            bundle3.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            i3.setArguments(bundle3);
            i3.a(aVar);
            i3.g = 1;
            i3.l = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, i3, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            A a = new A();
            Bundle bundle4 = new Bundle();
            bundle4.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            a.setArguments(bundle4);
            a.f = aVar;
            a.g = 1;
            a.k = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(fragmentActivity, a, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        }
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
