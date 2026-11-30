package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class b {
    public final com.onetrust.otpublishers.headless.gcm.firebase.a a = new com.onetrust.otpublishers.headless.gcm.firebase.a();

    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!com.onetrust.otpublishers.headless.gcm.firebase.a.a()) {
            OTLogger.a("Firebase Analytics SDK not found in dependencies");
            return;
        }
        OTGoogleConsentModeData oTGoogleConsentModeDataA = a.a(context);
        if (oTGoogleConsentModeDataA.getSdkStatus() == OTSDKStatus.NOT_INITIALIZED) {
            OTLogger.a("Set Firebase Analytics Consent failed, OneTrust SDK not initialized");
            return;
        }
        com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0039a abstractC0039aA = this.a.a(context);
        if (abstractC0039aA instanceof com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0039a.C0040a) {
            OTLogger.a("Failed to initialize Firebase Analytics: " + ((com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0039a.C0040a) abstractC0039aA).a());
        } else {
            boolean z = this.a.b(MapsKt.mapOf(new Pair[]{TuplesKt.to("ANALYTICS_STORAGE", oTGoogleConsentModeDataA.getConsentType().getAnalyticsStorage()), TuplesKt.to("AD_STORAGE", oTGoogleConsentModeDataA.getConsentType().getAdStorage()), TuplesKt.to("AD_USER_DATA", oTGoogleConsentModeDataA.getConsentType().getAdUserData()), TuplesKt.to("AD_PERSONALIZATION", oTGoogleConsentModeDataA.getConsentType().getAdPersonalization())})) instanceof com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0039a.b;
        }
    }
}
