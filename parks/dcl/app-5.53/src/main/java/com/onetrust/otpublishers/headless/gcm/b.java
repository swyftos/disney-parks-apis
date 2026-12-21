package com.onetrust.otpublishers.headless.gcm;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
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
        com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0077a abstractC0077aA = this.a.a(context);
        if (!(abstractC0077aA instanceof com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0077a.C0078a)) {
            this.a.b(MapsKt.mapOf(new Pair[]{TuplesKt.to("ANALYTICS_STORAGE", oTGoogleConsentModeDataA.getConsentType().getAnalyticsStorage()), TuplesKt.to("AD_STORAGE", oTGoogleConsentModeDataA.getConsentType().getAdStorage()), TuplesKt.to("AD_USER_DATA", oTGoogleConsentModeDataA.getConsentType().getAdUserData()), TuplesKt.to("AD_PERSONALIZATION", oTGoogleConsentModeDataA.getConsentType().getAdPersonalization())}));
            return;
        }
        OTLogger.a("Failed to initialize Firebase Analytics: " + ((com.onetrust.otpublishers.headless.gcm.firebase.a.AbstractC0077a.C0078a) abstractC0077aA).a());
    }
}
