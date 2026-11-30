package com.onetrust.otpublishers.headless.UI.Helper;

import android.os.Bundle;
import androidx.fragment.app.r;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.s;
import com.onetrust.otpublishers.headless.UI.fragment.e1;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class i {
    public static void a(r rVar, com.onetrust.otpublishers.headless.Internal.Event.a aVar, OTConfiguration oTConfiguration, OTUIDisplayReason oTUIDisplayReason, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        if (com.onetrust.otpublishers.headless.Internal.d.l(rVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            return;
        }
        OTLogger.a("OneTrust", 4, "Showing Preference Center");
        OTLogger.a("OneTrust", 4, oTUIDisplayReason.logReason());
        com.onetrust.otpublishers.headless.Internal.Event.b bVar = new com.onetrust.otpublishers.headless.Internal.Event.b(5);
        bVar.f = oTUIDisplayReason;
        if (new com.onetrust.otpublishers.headless.Internal.Preferences.g(rVar).a(rVar) != 101) {
            e1 e1Var = new e1();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
            e1Var.setArguments(bundle);
            e1Var.C = aVar;
            e1Var.D = oTConfiguration;
            if (oTConfiguration != null && oTConfiguration.issSncOTUIWithBYOUIMethodsEnabled()) {
                e1Var.y = oTPublishersHeadlessSDK;
            }
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                int i = a0.W;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG, "fragmentTag");
                a0 a0Var = new a0();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                a0Var.setArguments(bundle2);
                a0Var.C = aVar;
                a0Var.D = oTConfiguration;
                com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, a0Var, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (aVar != null) {
                    aVar.a(bVar);
                } else {
                    OTLogger.a("OneTrust", 6, "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
                }
                if (com.onetrust.otpublishers.headless.Internal.d.a(rVar) < 1) {
                    com.onetrust.otpublishers.headless.Internal.d.e(1, rVar);
                    return;
                }
                return;
            }
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, e1Var, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        } else if (com.onetrust.otpublishers.headless.cmp.h.a) {
            int i2 = t.m;
            Intrinsics.checkNotNullParameter(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG, "fragmentTag");
            t tVar = new t();
            Bundle bundle3 = new Bundle();
            bundle3.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            tVar.setArguments(bundle3);
            tVar.s2(aVar);
            tVar.g = 1;
            tVar.l = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, tVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        } else {
            s sVar = new s();
            Bundle bundle4 = new Bundle();
            bundle4.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
            sVar.setArguments(bundle4);
            sVar.f = aVar;
            sVar.g = 1;
            sVar.k = oTConfiguration;
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.d(rVar, sVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        }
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
