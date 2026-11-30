package com.onetrust.otpublishers.headless.UI.Helper;

import android.os.Bundle;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.s;
import com.onetrust.otpublishers.headless.UI.fragment.i0;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class g {
    public static void a(r rVar, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
            return;
        }
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(rVar).a(rVar) != 101) {
            i0.l.getClass();
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_BANNER_FRAGMENT_TAG, "fragmentTag");
            Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
            Bundle bundleA = p4.e.a(new Pair[]{TuplesKt.to(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)});
            i0 i0Var = new i0();
            i0Var.setArguments(bundleA);
            i0Var.d = aVar;
            i0Var.e = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
                i0Var.a = oTPublishersHeadlessSDK;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, i0Var, OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
            int i = t.m;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, "fragmentTag");
            t tVar = new t();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            tVar.setArguments(bundle);
            tVar.s2(aVar);
            tVar.g = 0;
            tVar.l = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, tVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            s sVar = new s();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            sVar.setArguments(bundle2);
            sVar.f = aVar;
            sVar.g = 0;
            sVar.k = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, sVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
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
        if (com.onetrust.otpublishers.headless.Internal.d.a(rVar) < 1) {
            com.onetrust.otpublishers.headless.Internal.d.e(1, rVar);
        }
    }
}
