package com.onetrust.otpublishers.headless.Public;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Event.a;
import com.onetrust.otpublishers.headless.Internal.Helper.g;
import com.onetrust.otpublishers.headless.Internal.Helper.i;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Internal.profile.c;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRange;
import com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRangeCallback;
import com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRangeInterface;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.cmp.api.k;
import com.onetrust.otpublishers.headless.cmp.api.p;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.C0094b;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0093a;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0101i;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0103k;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.ViewOnClickListenerC0104l;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.m;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.u;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.v;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.A;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.y;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";
    public final Context a;
    public g b;
    public OTVendorUtils c;
    public n d;
    public final a e;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$2, reason: invalid class name */
    class AnonymousClass2 implements OTCallback {
        public final /* synthetic */ Handler a;
        public final /* synthetic */ OTCallback b;

        public AnonymousClass2(Handler handler, OTCallback oTCallback) {
            this.a = handler;
            this.b = oTCallback;
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onFailure(final OTResponse oTResponse) {
            Handler handler = this.a;
            final OTCallback oTCallback = this.b;
            handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    oTCallback.onFailure(oTResponse);
                }
            });
        }

        @Override // com.onetrust.otpublishers.headless.Public.OTCallback
        public void onSuccess(final OTResponse oTResponse) {
            Handler handler = this.a;
            final OTCallback oTCallback = this.b;
            handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$2$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    oTCallback.onSuccess(oTResponse);
                }
            });
        }
    }

    @Keep
    public enum AppPermissionType {
        AGE_GATE;

        private OTPublishersHeadlessSDK sdk;

        /* JADX INFO: Access modifiers changed from: private */
        public void setSdk(OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.sdk = oTPublishersHeadlessSDK;
        }

        @Keep
        public void checkAndLogConsent(final OTCallback oTCallback) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK;
            if (this != AGE_GATE || (oTPublishersHeadlessSDK = this.sdk) == null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, -2, "SDK instance not initialized", null));
            } else {
                oTPublishersHeadlessSDK.a(true, new OTCallback() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.AppPermissionType.1
                    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                    public void onFailure(OTResponse oTResponse) {
                        oTCallback.onFailure(oTResponse);
                    }

                    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                    public void onSuccess(OTResponse oTResponse) {
                        oTCallback.onSuccess(oTResponse);
                    }
                });
            }
        }
    }

    public OTPublishersHeadlessSDK(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new g(applicationContext);
        this.c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        this.e = new a();
        this.d = new n(applicationContext);
        AppPermissionType.AGE_GATE.setSdk(this);
    }

    @Keep
    public static void enableOTSDKLog(int i) {
        OTLogger.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0115  */
    /* JADX WARN: Code duplicated, block: B:35:0x0119  */
    /* JADX WARN: Code duplicated, block: B:36:0x0120  */
    /* JADX WARN: Code duplicated, block: B:39:0x0132  */
    /* JADX WARN: Code duplicated, block: B:40:0x0141  */
    public final void a(final String str, final String str2, final String str3, OTSdkParams oTSdkParams, final boolean z, final OTCallback oTCallback) {
        boolean multiProfileConfig;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        if (d.a(str) || d.a(str2)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.a.getResources().getString(R$string.err_ott_empty_parameters), ""));
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.a).b();
        new b(this.a).a(oTSdkParams);
        d.a(this.a, str, str2, str3, this);
        c cVar = new c(this.a);
        if (d.a(cVar.c()) || cVar.g() == 0) {
            OTLogger.a("MultiprofileConsent", 3, "Setting first profile configuration.");
            if (cVar.g(cVar.a(oTSdkParams)) >= 0 && !cVar.h()) {
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,calling enableMultiProfile.");
                new c(this.a).b();
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            multiProfileConfig = setMultiProfileConfig(oTSdkParams, oTCallback, cVar);
        }
        if (multiProfileConfig) {
            d.a(this.a, oTSdkParams, z);
            d.e(this.a);
            if (h.a && oTSdkParams != null) {
                String uCPurposeFlowEnabled = oTSdkParams.getUCPurposeFlowEnabled();
                Context context = this.a;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z3 = h.a;
                com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
                if (z3) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    } else {
                        if (h.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            aVar = null;
                            z2 = false;
                        }
                    }
                    z2 = true;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z2 = true;
                    } else {
                        aVar = null;
                        z2 = false;
                    }
                }
                if (h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = gVar;
                }
                h.a(uCPurposeFlowEnabled, sharedPreferences);
                if (sharedPreferences.getBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", false)) {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
                    boolean z4 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                    OTLogger.a("NWUtils", 4, "isConnected = " + z4);
                    if (z4) {
                        new p(this.a).a(oTCallback, this);
                        return;
                    }
                }
            }
            NetworkInfo activeNetworkInfo2 = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
            final boolean z5 = activeNetworkInfo2 != null && activeNetworkInfo2.isConnectedOrConnecting();
            OTLogger.a("NWUtils", 4, "isConnected = " + z5);
            final Runnable runnable = new Runnable() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(z5, z, str, str2, str3, oTCallback);
                }
            };
            a(false, new OTCallback() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK.1
                @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                public void onFailure(OTResponse oTResponse) {
                    OTLogger.a("OTPublishersHeadlessSDK", 6, "AgeGate consent log failed: " + oTResponse.getResponseMessage());
                    runnable.run();
                }

                @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                public void onSuccess(OTResponse oTResponse) {
                    OTLogger.a("OTPublishersHeadlessSDK", 3, "AgeGate consent log success: " + oTResponse.getResponseMessage());
                    runnable.run();
                }
            });
        }
    }

    @Keep
    public void addEventListener(OTEventListener oTEventListener) {
        a aVar = this.e;
        aVar.getClass();
        OTLogger.a("EventListenerSetter", 3, "clear OTEventListener.");
        aVar.a.clear();
        a aVar2 = this.e;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a("EventListenerSetter", 3, "OtEventListener set with null called.");
            return;
        }
        OTLogger.a("EventListenerSetter", 3, "Add OtEventListener, value = " + oTEventListener);
        aVar2.a.add(oTEventListener);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0051  */
    /* JADX WARN: Code duplicated, block: B:13:0x0055  */
    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    @Keep
    public void appendCustomDataElements(JSONObject jSONObject) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        sharedPreferences.edit().putString("OT_DS_DATA_ELEMENT_OBJECT", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
    }

    public void callSetupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        if (a(fragmentActivity, "setupUI")) {
            if (i == 0 && shouldShowBanner()) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.d.a(fragmentActivity, this.e, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.b(this.a).a(this.a, true), this);
            }
            if (i == 1 && shouldShowBanner()) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.g.a(fragmentActivity, this.e, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.b(this.a).a(this.a, false));
            }
        }
    }

    public void callShowConsentPreferencesUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        if (!d.a(new f(this.a).b()) || h.a) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.f.a(fragmentActivity, this);
        } else {
            OTLogger.a("OneTrust", 6, this.a.getString(R$string.str_ot_renderui_error_msg));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009b  */
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    public void callShowPreferenceCenterUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        if (a(fragmentActivity, "showPreferenceCenterUI")) {
            if (!d.a(new f(this.a).b())) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.g.a(fragmentActivity, this.e, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED)));
                return;
            }
            if (h.a) {
                Context context = this.a;
                Intrinsics.checkNotNullParameter(context, "ctx");
                new JSONObject();
                new JSONObject();
                LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z = h.a;
                boolean z2 = true;
                if (z) {
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        gVar = null;
                    } else {
                        if (h.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                        } else {
                            z2 = false;
                            aVar = null;
                            gVar = null;
                        }
                    }
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        gVar = null;
                    }
                }
                if (h.a && z2) {
                    sharedPreferences = aVar;
                } else if (z2) {
                    sharedPreferences = gVar;
                }
                String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
                String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
                if (strA != null && strA.length() != 0) {
                    new JSONObject(strA);
                }
                if (string2 != null && string2.length() != 0) {
                    new JSONObject(string2);
                }
                Intrinsics.checkNotNull(sharedPreferences);
                String string3 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
                if (!com.onetrust.otpublishers.headless.Internal.a.a((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3))) {
                    com.onetrust.otpublishers.headless.cmp.ui.helper.g.a(fragmentActivity, this.e, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.b(this.a).a(this.a, false));
                    return;
                }
            }
            OTLogger.a("OneTrust", 6, this.a.getString(R$string.str_ot_renderui_error_msg));
        }
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        new e(this.a, "OT_SDK_APP_CONFIGURATION", 0).a();
    }

    @Keep
    public void clearOTSDKData() {
        d.d(this.a);
        reInitiateLocalVariable();
    }

    @Keep
    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || d.a(str)) {
            OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zA = new c(this.a).a(str, this, null, false);
        reInitiateLocalVariable();
        return zA;
    }

    @Keep
    public void dismissUI(FragmentActivity fragmentActivity) {
        if (!isOTUIPresent(fragmentActivity)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "No OneTrust UI is present.");
            return;
        }
        try {
            if (d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                C0094b c0094bFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (c0094bFindFragmentByTag instanceof C0094b) {
                    c0094bFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                ViewOnClickListenerC0104l viewOnClickListenerC0104lFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (viewOnClickListenerC0104lFindFragmentByTag instanceof ViewOnClickListenerC0104l) {
                    viewOnClickListenerC0104lFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0103k) {
                    ((ViewOnClickListenerC0103k) fragmentFindFragmentByTag).dismiss();
                }
                if (fragmentFindFragmentByTag instanceof A) {
                    ((A) fragmentFindFragmentByTag).dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                v vVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (vVarFindFragmentByTag instanceof v) {
                    vVarFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                ViewOnClickListenerC0101i viewOnClickListenerC0101iFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (viewOnClickListenerC0101iFindFragmentByTag instanceof ViewOnClickListenerC0101i) {
                    viewOnClickListenerC0101iFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n nVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (nVarFindFragmentByTag instanceof com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.n) {
                    nVarFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                m mVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (mVarFindFragmentByTag instanceof m) {
                    mVarFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                u uVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (uVarFindFragmentByTag instanceof u) {
                    uVarFindFragmentByTag.dismiss();
                }
            }
            l.a(fragmentActivity);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Something went wrong while closing UI: "), 6, "UIUtils");
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:15:0x007b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    /* JADX WARN: Code duplicated, block: B:20:0x009e  */
    @Keep
    public void fetchBannerCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        if (!isSDKInitialized()) {
            Context context = this.a;
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
            Intrinsics.checkNotNullParameter("", "environment");
            aVar2.a(context, (LifecycleOwner) null, new com.onetrust.otpublishers.headless.cmp.api.g(aVar2, "", this, oTCallback));
            return;
        }
        if (oTCallback != null) {
            Context context2 = this.a;
            Intrinsics.checkNotNullParameter(context2, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context2));
            Intrinsics.checkNotNull(context2);
            boolean z = false;
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                    z = true;
                    gVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        gVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Banner data retrieved", JSONObjectInstrumentation.toString((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3))));
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        Context context = this.a;
        int i = (h.a ? new e(context, ".OT_CMP_DEFAULT_USER") : new e(context, "OTT_DEFAULT_USER")).b().getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a("AgeGateConsentHandler", 3, "Age Gate Consent status :" + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    @Keep
    public JSONObject getBannerData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        Intrinsics.checkNotNull(sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
        JSONObject jSONObject = (string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3);
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Banner Data: " + jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0123  */
    /* JADX WARN: Code duplicated, block: B:36:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:43:0x0159  */
    /* JADX WARN: Code duplicated, block: B:44:0x0160  */
    /* JADX WARN: Code duplicated, block: B:47:0x0172  */
    /* JADX WARN: Code duplicated, block: B:48:0x017f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x018b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0214  */
    /* JADX WARN: Code duplicated, block: B:95:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x013a, please report this as an issue */
    @Keep
    public int getConsentStatusForGroupId(String str, String str2) {
        int i;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z2;
        e eVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        e eVar2;
        if (d.a(str)) {
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("Invalid custom group Id passed - ", 4, str, "OTPublishersHeadlessSDK");
            return -1;
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.consent.a.C0064a(context));
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                c cVar = new c(context);
                String strD = cVar.d(string7);
                if (strD == null) {
                    strD = cVar.d();
                }
                sb.append(strD);
                String string8 = sb.toString();
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(string8, 0));
            } else {
                i = 0;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = h.a;
            gVar = null;
            if (z) {
                if (z) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string9);
                } else {
                    if (h.a) {
                        z2 = false;
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                z3 = true;
            } else {
                if (h.a) {
                    z2 = false;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!h.a && z3) {
                sharedPreferences = aVar;
            } else if (z3) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
            if (string != null && string.length() != 0) {
                jSONObject = new JSONObject(string);
            }
            string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
            if (string4 != null && string4.length() != 0) {
                new JSONObject(string4);
            }
            string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
            if (string5 != null && string5.length() != 0) {
                new JSONObject(string5);
            }
            string6 = sharedPreferences.getString("OT_CMP_NO_TOGGLE_SDKS", "");
            if (string6 != null && string6.length() != 0) {
                new JSONObject(string6);
            }
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (jSONObject2.has(str)) {
                return jSONObject2.optBoolean(str) ? 1 : 0;
            }
            if (jSONObject.has(str)) {
                return jSONObject.getInt(str);
            }
            return -1;
        }
        i = 0;
        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            c cVar2 = new c(context);
            String strD2 = cVar2.d(string10);
            if (strD2 == null) {
                strD2 = cVar2.d();
            }
            sb2.append(strD2);
            String string11 = sb2.toString();
            i2 = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(string11, 0));
        } else {
            i2 = 0;
        }
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
        z = h.a;
        gVar = null;
        if (z) {
            if (h.a) {
                z2 = false;
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z3 = true;
            } else {
                z3 = z2;
                aVar = null;
            }
        } else {
            if (z) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", i2);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string12);
            } else {
                if (h.a) {
                    z2 = false;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            z3 = true;
        }
        if (!h.a) {
            if (z3) {
                sharedPreferences = gVar;
            }
        } else if (z3) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
        if (string != null) {
            jSONObject = new JSONObject(string);
        }
        string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
        if (string2 != null) {
            new JSONObject(string2);
        }
        string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
        if (string3 != null) {
            new JSONObject(string3);
        }
        string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
        if (string4 != null) {
            new JSONObject(string4);
        }
        string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
        if (string5 != null) {
            new JSONObject(string5);
        }
        string6 = sharedPreferences.getString("OT_CMP_NO_TOGGLE_SDKS", "");
        if (string6 != null) {
            new JSONObject(string6);
        }
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (jSONObject2.has(str)) {
            return jSONObject2.optBoolean(str) ? 1 : 0;
        }
        if (jSONObject.has(str)) {
            return jSONObject.getInt(str);
        }
        return -1;
    }

    @Keep
    public int getConsentStatusForSDKId(String str) {
        if (!d.a(str)) {
            return this.b.e.a(str);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid sdkId passed to get SDK Consent Status");
        return -1;
    }

    @Keep
    public String getCurrentActiveProfile() {
        Context context = this.a;
        return (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @Keep
    public OTGeolocationModel getLastDataDownloadedLocation() {
        return new i(this.a).a(2);
    }

    @Keep
    public OTGeolocationModel getLastUserConsentedLocation() {
        return new i(this.a).a(3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0058  */
    /* JADX WARN: Code duplicated, block: B:12:0x005c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0062  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    @Deprecated
    public JSONObject getLegacyBannerData() throws JSONException {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zOptBoolean;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z5 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = h.a;
        String strOptString = "";
        if (z6) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        String string2 = sharedPreferences.getString("OT_CMP_BANNER_DATA", null);
        if (string2 != null && string2.length() > 1) {
            JSONObject jSONObject = new JSONObject(string2);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appConfig");
            if (jSONObjectOptJSONObject != null) {
                String strOptString2 = jSONObjectOptJSONObject.optString("templateType", "");
                boolean zEquals = StringsKt.equals(strOptString2, "IAB2V2", true);
                String str = zEquals ? "IAB2V2" : null;
                if (StringsKt.equals(strOptString2, "IAB2", true)) {
                    str = "IAB2";
                    zEquals = true;
                }
                jSONObject2.put("IsIabEnabled", zEquals);
                jSONObject2.put("IabType", str);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("bannerUIData");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(OTVendorListMode.GENERAL);
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString3 = jSONObjectOptJSONObject3.optString("additionalDescriptionPlacement", "AfterDescription");
                    if (!d.a(strOptString3)) {
                        jSONObject2.put("BannerAdditionalDescPlacement", strOptString3);
                    }
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("logo");
                if (jSONObjectOptJSONObject4 != null && jSONObjectOptJSONObject4.has("logoVoiceOverText")) {
                    jSONObject2.put("BannerLogoAriaLabel", jSONObjectOptJSONObject4.optString("logoVoiceOverText", ""));
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObjectOptJSONObject5 != null) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(OTUXParamsKeys.OT_UX_TITLE);
                    if (jSONObjectOptJSONObject6 != null) {
                        jSONObject2.put("BannerTitle", jSONObjectOptJSONObject6.optString("text"));
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("description");
                    if (jSONObjectOptJSONObject7 != null) {
                        jSONObject2.put("AlertNoticeText", jSONObjectOptJSONObject7.optString("text"));
                    }
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject5.optJSONObject("dpdTitle");
                    if (jSONObjectOptJSONObject8 != null) {
                        jSONObject2.put("BannerDPDTitle", jSONObjectOptJSONObject8.optString("text"));
                    }
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject5.optJSONObject("dpdDescription");
                    if (jSONObjectOptJSONObject9 != null) {
                        jSONObject2.put("BannerDPDDescription", jSONObjectOptJSONObject9.optString("text"));
                    }
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObjectOptJSONObject10 != null) {
                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    if (jSONObjectOptJSONObject11 != null) {
                        String strOptString4 = jSONObjectOptJSONObject11.optString("text", "");
                        if (d.a(strOptString4)) {
                            zOptBoolean = false;
                            z3 = false;
                        } else {
                            zOptBoolean = jSONObjectOptJSONObject11.optBoolean("showAsLink", false);
                            z3 = true;
                        }
                        jSONObject2.put("AlertMoreInfoText", strOptString4);
                    } else {
                        zOptBoolean = false;
                        z3 = false;
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL);
                    if (jSONObjectOptJSONObject12 != null) {
                        String strOptString5 = jSONObjectOptJSONObject12.optString("text", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        z4 = !d.a(strOptString5);
                        jSONObject2.put("AlertAllowCookiesText", strOptString5);
                    } else {
                        z4 = false;
                    }
                    JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL);
                    if (jSONObjectOptJSONObject13 != null) {
                        strOptString = jSONObjectOptJSONObject13.optString("text", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (!d.a(strOptString)) {
                            z5 = true;
                        }
                    }
                    jSONObject2.put("BannerRejectAllButtonText", strOptString);
                    z2 = z5;
                    z5 = zOptBoolean;
                } else {
                    z2 = false;
                    z3 = false;
                    z4 = false;
                }
                jSONObject2.put("BannerSettingsButtonDisplayLink", z5);
                jSONObject2.put("ShowBannerCookieSettings", z3);
                jSONObject2.put("ShowBannerAcceptButton", z4);
                jSONObject2.put("BannerShowRejectAllButton", z2);
                return jSONObject2;
            }
        }
        return null;
    }

    @Keep
    @Deprecated
    public OTCache getOTCache() {
        OTLogger.a("OTPublishersHeadlessSDK", 5, "This method will get removed in future release. Please use getCurrentActiveProfile() to get the DSID.");
        return OTCache.OTCacheBuilder.newInstance().build();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f A[Catch: JSONException -> 0x0044, TryCatch #0 {JSONException -> 0x0044, blocks: (B:7:0x0021, B:11:0x003e, B:15:0x004c, B:17:0x0060, B:27:0x00b6, B:33:0x00c2, B:35:0x00ce, B:38:0x00df, B:62:0x0167, B:65:0x0191, B:67:0x01c0, B:68:0x01c6, B:72:0x01ce, B:73:0x01d2, B:39:0x00ef, B:40:0x00f5, B:42:0x00fb, B:44:0x0109, B:46:0x010f, B:48:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x013e, B:57:0x0144, B:58:0x014b, B:59:0x0150, B:60:0x0155, B:14:0x0047, B:19:0x007f, B:21:0x0083, B:23:0x0090, B:25:0x00a4, B:22:0x008a), top: B:78:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[Catch: JSONException -> 0x0044, TryCatch #0 {JSONException -> 0x0044, blocks: (B:7:0x0021, B:11:0x003e, B:15:0x004c, B:17:0x0060, B:27:0x00b6, B:33:0x00c2, B:35:0x00ce, B:38:0x00df, B:62:0x0167, B:65:0x0191, B:67:0x01c0, B:68:0x01c6, B:72:0x01ce, B:73:0x01d2, B:39:0x00ef, B:40:0x00f5, B:42:0x00fb, B:44:0x0109, B:46:0x010f, B:48:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x013e, B:57:0x0144, B:58:0x014b, B:59:0x0150, B:60:0x0155, B:14:0x0047, B:19:0x007f, B:21:0x0083, B:23:0x0090, B:25:0x00a4, B:22:0x008a), top: B:78:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x008a A[Catch: JSONException -> 0x0044, TryCatch #0 {JSONException -> 0x0044, blocks: (B:7:0x0021, B:11:0x003e, B:15:0x004c, B:17:0x0060, B:27:0x00b6, B:33:0x00c2, B:35:0x00ce, B:38:0x00df, B:62:0x0167, B:65:0x0191, B:67:0x01c0, B:68:0x01c6, B:72:0x01ce, B:73:0x01d2, B:39:0x00ef, B:40:0x00f5, B:42:0x00fb, B:44:0x0109, B:46:0x010f, B:48:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x013e, B:57:0x0144, B:58:0x014b, B:59:0x0150, B:60:0x0155, B:14:0x0047, B:19:0x007f, B:21:0x0083, B:23:0x0090, B:25:0x00a4, B:22:0x008a), top: B:78:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4 A[Catch: JSONException -> 0x0044, TryCatch #0 {JSONException -> 0x0044, blocks: (B:7:0x0021, B:11:0x003e, B:15:0x004c, B:17:0x0060, B:27:0x00b6, B:33:0x00c2, B:35:0x00ce, B:38:0x00df, B:62:0x0167, B:65:0x0191, B:67:0x01c0, B:68:0x01c6, B:72:0x01ce, B:73:0x01d2, B:39:0x00ef, B:40:0x00f5, B:42:0x00fb, B:44:0x0109, B:46:0x010f, B:48:0x011b, B:51:0x0128, B:53:0x012e, B:55:0x013e, B:57:0x0144, B:58:0x014b, B:59:0x0150, B:60:0x0155, B:14:0x0047, B:19:0x007f, B:21:0x0083, B:23:0x0090, B:25:0x00a4, B:22:0x008a), top: B:78:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
    @Keep
    public String getOTConsentJSForWebView() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z;
        Context context;
        String strReplace;
        Context context2 = this.a;
        boolean z2 = h.b(context2) != 0;
        JSONObject jSONObject = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
        try {
            JSONArray jSONArray = new JSONArray();
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z3 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
            String str = "";
            if (z3) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z3 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                } else {
                    if (h.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        z = false;
                    }
                }
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    z = false;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            String string2 = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
            if (d.a(string2)) {
                context = context2;
                strReplace = "";
            } else {
                JSONObject jSONObject2 = new JSONObject(string2);
                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                    strReplace = com.onetrust.otpublishers.headless.Internal.Helper.p.a(jSONObject2).replace("{", "").replace("}", "");
                    context = context2;
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    int i = 0;
                    while (i < jSONArray.length()) {
                        JSONObject jSONObject4 = jSONArray.getJSONObject(i);
                        String strOptString = jSONObject4.optString("groupId");
                        if (!jSONObject4.optBoolean("isIabPurpose") && jSONObject2.has(strOptString)) {
                            jSONObject3.put(strOptString, jSONObject2.getInt(strOptString));
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("children");
                        if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                            int i2 = 0;
                            while (i2 < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObject5 = jSONArrayOptJSONArray.getJSONObject(i2);
                                JSONArray jSONArray2 = jSONArrayOptJSONArray;
                                String strOptString2 = jSONObject5.optString("groupId");
                                if (!jSONObject5.optBoolean("isIabPurpose") && jSONObject2.has(strOptString2)) {
                                    jSONObject3.put(strOptString2, jSONObject2.getInt(strOptString2));
                                }
                                i2++;
                                jSONArrayOptJSONArray = jSONArray2;
                            }
                        }
                        i++;
                        context2 = context2;
                    }
                    context = context2;
                    strReplace = JSONObjectInstrumentation.toString(jSONObject3).replace("{", "").replace("}", "");
                }
            }
            jSONObject.put("groups", strReplace.replace("\"", ""));
            jSONObject.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
            jSONObject.put("gppString", defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, ""));
            if (z2) {
                jSONObject.put("consentedDate", d.a(h.b(context), false, TimeZone.getTimeZone("GMT")));
                jSONObject.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                String string3 = defaultSharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
                if (d.a(string3)) {
                    string3 = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, "");
                }
                if (!d.a(string3)) {
                    str = string3;
                }
                jSONObject.put("tcString", str);
            } else {
                jSONObject.put("consentedDate", "");
                jSONObject.put("addtlString", "");
                jSONObject.put("tcString", "");
            }
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on constructing webviewConsentObject. Error msg = "), 6, "WebviewConsentHelper");
        }
        String str2 = "var OTExternalConsent = " + JSONObjectInstrumentation.toString(jSONObject);
        com.onetrust.otpublishers.headless.Internal.Helper.b.a("ConsentForWebView :", 3, str2, "WebviewConsentHelper");
        return str2;
    }

    @Keep
    public OTGoogleConsentModeData getOTGoogleConsentModeData() {
        OTGoogleConsentModeData oTGoogleConsentModeDataA = com.onetrust.otpublishers.headless.gcm.a.a(this.a);
        OTLogger.a("OneTrust", 3, "getOTGoogleConsentModeData: " + oTGoogleConsentModeDataA);
        return oTGoogleConsentModeDataA;
    }

    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    @Keep
    public JSONObject getPreferenceCenterData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        Intrinsics.checkNotNull(sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
        JSONObject jSONObject = (string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3);
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Preference Center Data: " + jSONObject);
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Keep
    public int getPurposeConsentLocal(String str) {
        ?? OptBoolean;
        ?? r1 = -1;
        r1 = -1;
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose Consent Update");
            return -1;
        }
        g gVar = this.b;
        gVar.getClass();
        try {
            com.onetrust.otpublishers.headless.cmp.consent.a aVar = gVar.e;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (!aVar.b.has(str)) {
                if (aVar.d.has(str)) {
                    OptBoolean = aVar.d.getInt(str);
                }
                OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Consent Update for id " + str + " : " + r1);
                return r1;
            }
            OptBoolean = aVar.b.optBoolean(str);
            r1 = OptBoolean;
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error while getting updated value of Purpose Consent "), 6, "CustomGroupDetails");
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Consent Update for id " + str + " : " + r1);
        return r1;
    }

    @Keep
    public int getPurposeLegitInterestLocal(String str) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose LegitInterest update.");
            return -1;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Legitimate Interest Update for id " + str + " : -1, Invalid purposeId");
            return -1;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Legit Interest Update for id " + str + " : " + this.b.c(str));
        return this.b.c(str);
    }

    @Keep
    public int getUCPurposeConsent(String str) {
        if (!d.a(str)) {
            return this.d.a(str);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    @Keep
    public JSONObject getUCPurposeData() {
        JSONObject jSONObjectI = new com.onetrust.otpublishers.headless.cmp.b(this.a).i();
        OTLogger.a("OTPublishersHeadlessSDK", 4, "UCP Data : " + jSONObjectI);
        return jSONObjectI;
    }

    public n getUcpHandler() {
        return this.d;
    }

    @Keep
    public int getVendorCount(String str) {
        String string;
        JSONObject jSONObjectG = h.g(this.a);
        if (jSONObjectG.length() == 0) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Vendor count data not found");
            return -1;
        }
        if (d.a(str) || !jSONObjectG.has(str)) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Invalid group id passed ");
            return -1;
        }
        if (d.a(str) || !jSONObjectG.has(str)) {
            string = "";
        } else {
            try {
                string = jSONObjectG.getString(str);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on getting vendor count for category : "), 6, "UIUtils");
                string = "";
            }
        }
        int i = (d.a(string) || !jSONObjectG.has(str)) ? 0 : Integer.parseInt(string);
        OTLogger.a("OneTrust", 4, "getVendorCount: Vendor count for group " + str + " - " + i);
        return i;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(String str, int i) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return getVendorDetails(str, String.valueOf(i));
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return getVendorDetails(i);
        }
        return null;
    }

    @Keep
    public JSONObject getVendorListData(String str) {
        if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            return OTVendorListMode.GOOGLE.equalsIgnoreCase(str) ? new com.onetrust.otpublishers.headless.cmp.b(this.a).d() : getVendorListData();
        }
        JSONObject jSONObjectC = new com.onetrust.otpublishers.headless.cmp.b(this.a).c();
        OTLogger.a("OTPublishersHeadlessSDK", 4, "Saved General Vendors : " + jSONObjectC);
        return jSONObjectC;
    }

    @Keep
    public JSONObject getVendorListUI(String str) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            JSONObject vendorListWithUserSelection = this.c.getVendorListWithUserSelection(str);
            if (vendorListWithUserSelection.length() > 0) {
                return vendorListWithUserSelection;
            }
            JSONObject vendorListData = getVendorListData(str);
            return vendorListData == null ? new JSONObject() : vendorListData;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            return getVendorListUI();
        }
        JSONObject vendorListWithUserSelection2 = this.c.getVendorListWithUserSelection(OTVendorListMode.GENERAL);
        if (!com.onetrust.otpublishers.headless.Internal.a.a(vendorListWithUserSelection2)) {
            return vendorListWithUserSelection2;
        }
        JSONObject vendorListData2 = getVendorListData(OTVendorListMode.GENERAL);
        return vendorListData2 == null ? new JSONObject() : vendorListData2;
    }

    @Keep
    public int isBannerShown(Context context) {
        int iA = d.a(context);
        OTLogger.a("OneTrust", 4, "Banner shown status : " + iA);
        return iA;
    }

    @Keep
    public boolean isOTUIPresent(FragmentActivity fragmentActivity) {
        return d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || d.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    @Keep
    public boolean isSDKInitialized() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        Intrinsics.checkNotNull(sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
        boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.a((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3));
        OTLogger.a("OTPublishersHeadlessSDK", 4, "SDK initialized with Banner data : " + z3);
        return z3;
    }

    public void loadData(String str, String str2, String str3, OTCallback oTCallback, boolean z) {
        if (z) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Starting OT SDK network call.");
            startOtSdkNetworkCall(str, str2, str3, oTCallback);
        } else {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Network not available. Loading available offline/cached data.");
            a(oTCallback);
        }
    }

    public void reInitVendorArray() {
        this.c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.b = new g(this.a);
        this.d = new n(this.a);
        reInitVendorArray();
    }

    @Keep
    public void refreshUI(AppCompatActivity appCompatActivity) {
        if (h.a) {
            return;
        }
        l.b(appCompatActivity);
    }

    @Keep
    @Deprecated
    public void renameProfile(String str, String str2, OTCallback oTCallback) {
        renameProfile(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(str).setNewProfileID(str2).build(), oTCallback);
    }

    @Keep
    public void resetUpdatedConsent() {
        OTLogger.a("OTPublishersHeadlessSDK", 4, "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    public void saveAllowAll() {
        this.b.e.a(1, false, false);
        saveCMPConsentValueForVendors(false, true, false);
        reInitiateLocalVariable();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0069  */
    /* JADX WARN: Code duplicated, block: B:16:0x006d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    public void saveCMPConsentValueForVendors(boolean z, boolean z2, boolean z3) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        if (!z) {
            updateAllVendorsConsentLocal(OTVendorListMode.IAB, z2, z3);
            updateAllVendorsConsentLocal(OTVendorListMode.GOOGLE, z2);
            updateAllVendorsConsentLocal(OTVendorListMode.GENERAL, z2);
        }
        OTVendorUtils oTVendorUtils = this.c;
        Context context = this.a;
        boolean z4 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z5) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z5 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z4 = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z4 = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z4) {
            sharedPreferences = aVar;
        } else if (z4) {
            sharedPreferences = gVar;
        }
        oTVendorUtils.saveCMPVendorConsentStatus(sharedPreferences, getVendorListUI(OTVendorListMode.IAB), getVendorListUI(OTVendorListMode.GOOGLE));
        this.c.clearValues(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    /* JADX WARN: Code duplicated, block: B:13:0x0068  */
    /* JADX WARN: Code duplicated, block: B:14:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x007f  */
    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    @Keep
    public void saveConsent(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        new j(this.a).a(str);
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        boolean zEquals = StringsKt.equals(sharedPreferences.getString("OT_CMP_REJECT_BUTTON_LI_BEHAVIOUR", ""), "LIActiveIfLegalBasis", true);
        str.getClass();
        switch (str) {
            case "SDK_LIST_CONTINUE_WITHOUT_ACCEPTING":
            case "SDK_LIST_CLOSE":
            case "PREFERENCE_CENTER_CLOSE":
            case "Banner - Continue Without Accepting":
            case "Banner - Close":
            case "PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING":
            case "VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING":
            case "VENDOR_LIST_CLOSE":
                reInitiateLocalVariable();
                z2 = false;
                break;
            case "SDKList - Reject All":
            case "Preference Center - Reject All":
            case "VendorList - Reject All":
            case "Banner - Reject All":
                saveRejectAll(zEquals);
                z2 = false;
                break;
            case "VendorList - Confirm":
            case "Preference Center - Confirm":
            case "SDKList - Confirm":
                this.b.e.a(0, true, zEquals);
                saveCMPConsentValueForVendors(true, false, false);
                new p(this.a).a(str, h.b, true, true);
                z2 = true;
                break;
            case "VendorList - Allow All":
            case "SDKList - Allow All":
            case "Banner - Allow All":
            case "Preference Center - Allow All":
                saveAllowAll();
                z2 = false;
                break;
            case "UC Preference Center - Confirm":
                try {
                    this.d.a();
                    this.d = new n(this.a);
                    break;
                } catch (JSONException unused) {
                    OTLogger.a("OTCMP", 3, "Saving UCP Consents for CMP Flow failed.");
                }
                z2 = true;
                break;
            default:
                z2 = false;
                break;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        h.c = str;
        if (!z2) {
            new p(this.a).a(str, h.b, false, true);
        }
        reInitVendorArray();
    }

    public void saveRejectAll(boolean z) {
        this.b.e.a(0, false, z);
        saveCMPConsentValueForVendors(false, false, z);
        reInitiateLocalVariable();
    }

    @Keep
    public void setEnvironment(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        h.b = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, OTCallback oTCallback, c cVar) {
        String strA = cVar.a(oTSdkParams);
        if (!cVar.f(strA)) {
            cVar.g(cVar.a(oTSdkParams));
            OTLogger.a("MultiprofileConsent", 3, "Downloading the data for dsid = " + cVar.c());
            return true;
        }
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        if (!dVar.a.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            String strC = cVar.c();
            OTLogger.a("MultiprofileConsent", 4, "Multi Profile Consent is disabled.");
            if (cVar.g(cVar.a(oTSdkParams)) <= 0) {
                return true;
            }
            dVar.a(strC);
            return true;
        }
        int iG = cVar.g();
        int i = dVar.a.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
        if (iG < i) {
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("setMultiProfileConfig: profile created and set to ", 3, strA, "MultiprofileConsent");
            cVar.g(cVar.a(oTSdkParams));
            return true;
        }
        OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
        OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iG + ", multiProfileLimit = " + i);
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.a.getResources().getString(R$string.err_ott_multi_profile_max_limit), ""));
        return false;
    }

    @Keep
    @Deprecated
    public boolean setOTCache(OTCache oTCache) {
        OTLogger.a("OTCacheHandler", 5, "This method is now deprecated and replaced with renameProfile().");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008b A[Catch: JSONException -> 0x0015, TryCatch #0 {JSONException -> 0x0015, blocks: (B:3:0x0009, B:5:0x000f, B:9:0x0018, B:13:0x004c, B:15:0x0057, B:17:0x006b, B:26:0x00bd, B:32:0x00c8, B:34:0x00dc, B:37:0x00e3, B:39:0x00ea, B:42:0x00f1, B:43:0x00f6, B:45:0x0109, B:48:0x0110, B:50:0x011b, B:56:0x0128, B:58:0x013a, B:60:0x0140, B:49:0x0116, B:14:0x0052, B:18:0x008b, B:20:0x008f, B:22:0x009a, B:24:0x00ae, B:21:0x0095), top: B:64:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x008f A[Catch: JSONException -> 0x0015, TryCatch #0 {JSONException -> 0x0015, blocks: (B:3:0x0009, B:5:0x000f, B:9:0x0018, B:13:0x004c, B:15:0x0057, B:17:0x006b, B:26:0x00bd, B:32:0x00c8, B:34:0x00dc, B:37:0x00e3, B:39:0x00ea, B:42:0x00f1, B:43:0x00f6, B:45:0x0109, B:48:0x0110, B:50:0x011b, B:56:0x0128, B:58:0x013a, B:60:0x0140, B:49:0x0116, B:14:0x0052, B:18:0x008b, B:20:0x008f, B:22:0x009a, B:24:0x00ae, B:21:0x0095), top: B:64:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0095 A[Catch: JSONException -> 0x0015, TryCatch #0 {JSONException -> 0x0015, blocks: (B:3:0x0009, B:5:0x000f, B:9:0x0018, B:13:0x004c, B:15:0x0057, B:17:0x006b, B:26:0x00bd, B:32:0x00c8, B:34:0x00dc, B:37:0x00e3, B:39:0x00ea, B:42:0x00f1, B:43:0x00f6, B:45:0x0109, B:48:0x0110, B:50:0x011b, B:56:0x0128, B:58:0x013a, B:60:0x0140, B:49:0x0116, B:14:0x0052, B:18:0x008b, B:20:0x008f, B:22:0x009a, B:24:0x00ae, B:21:0x0095), top: B:64:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ae A[Catch: JSONException -> 0x0015, TryCatch #0 {JSONException -> 0x0015, blocks: (B:3:0x0009, B:5:0x000f, B:9:0x0018, B:13:0x004c, B:15:0x0057, B:17:0x006b, B:26:0x00bd, B:32:0x00c8, B:34:0x00dc, B:37:0x00e3, B:39:0x00ea, B:42:0x00f1, B:43:0x00f6, B:45:0x0109, B:48:0x0110, B:50:0x011b, B:56:0x0128, B:58:0x013a, B:60:0x0140, B:49:0x0116, B:14:0x0052, B:18:0x008b, B:20:0x008f, B:22:0x009a, B:24:0x00ae, B:21:0x0095), top: B:64:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    @Keep
    public void setOTOfflineData(JSONObject jSONObject) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        try {
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                OTLogger.a("OTPublishersHeadlessSDK", 6, "Invalid offline data passed to setOfflineData");
                return;
            }
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (com.onetrust.otpublishers.headless.Internal.b.b((z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    gVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        gVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", null);
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            long j = sharedPreferences.getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
            Intrinsics.checkNotNull(sharedPreferences);
            String string4 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.a((string4 == null || string4.length() == 0) ? new JSONObject() : new JSONObject(string4)) && j > 0;
            OTLogger.a("OTPublishersHeadlessSDK", 3, "CMP Flow - hasPreviouslyFetchedData: " + z3);
            if (z3) {
                OTLogger.a("OTPublishersHeadlessSDK", 4, "SDK already has data from previous fetches. Ignoring setOfflineData call.");
                return;
            }
            com.onetrust.otpublishers.headless.Internal.Network.c.a(this.a, this, jSONObject);
            h.a(this.a, true);
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Offline data set successfully.");
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on setting offline data: "), 6, "OTPublishersHeadlessSDK");
            OTLogger.a("OTPublishersHeadlessSDK", 3, "Setting OfflineDataSetFlag to false.");
            h.a(this.a, false);
        }
    }

    @Keep
    public boolean setOTUXParams(OTUXParams oTUXParams) {
        boolean z;
        Context context = this.a;
        if (oTUXParams.getUxParam() != null) {
            d.a(context, oTUXParams.getUxParam());
            z = true;
        } else {
            z = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            d.b(context, oTUXParams.getOTSDKTheme());
        }
        d.a(context, oTUXParams.getAlwaysOpenUrlsInBrowser());
        return z;
    }

    @Keep
    public void setupUI(AppCompatActivity appCompatActivity, int i) {
        callSetupUI(appCompatActivity, i, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0070  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:16:0x0087  */
    /* JADX WARN: Code duplicated, block: B:17:0x0092  */
    @Keep
    public boolean shouldShowBanner() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        if (z) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z2 = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        return sharedPreferences.getBoolean("OT_CMP_SHOW_BANNER", false);
    }

    @Keep
    public void showBannerUI(AppCompatActivity appCompatActivity) {
        a((FragmentActivity) appCompatActivity, (OTConfiguration) null);
    }

    @Keep
    public void showConsentPurposesUI(FragmentActivity fragmentActivity) {
        callShowConsentPreferencesUI(fragmentActivity, null);
    }

    @Keep
    public void showConsentUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.p pVarA;
        if (i != 0) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        OTLogger.a("OneTrust", 2, "Rendering age gate UI.");
        try {
            pVarA = new y(fragmentActivity).a();
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error in getting age gate data :"), 6, "OneTrust");
            pVarA = null;
        }
        if (d.a(fragmentActivity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
            return;
        }
        if (pVarA == null || d.a(pVarA.a) || !"true".equals(pVarA.a)) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, you need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        ViewOnClickListenerC0093a viewOnClickListenerC0093a = new ViewOnClickListenerC0093a();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        viewOnClickListenerC0093a.j = oTConfiguration;
        viewOnClickListenerC0093a.m = oTConsentUICallback;
        viewOnClickListenerC0093a.setArguments(bundle);
        try {
            com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a(viewOnClickListenerC0093a, fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        } catch (Exception e2) {
            OTLogger.a("OneTrust", 3, "Error showing AG fragment, will retry on foreground: " + e2.toString());
            fragmentActivity.getLifecycle().addObserver(new com.onetrust.otpublishers.headless.cmp.ui.helper.c(viewOnClickListenerC0093a, fragmentActivity));
        }
        OTLogger.a("OneTrust", 4, "Showing Age-Gate Consent UI");
    }

    @Keep
    public void showPreferenceCenterUI(AppCompatActivity appCompatActivity) {
        callShowPreferenceCenterUI(appCompatActivity, null);
    }

    public void startOtSdkNetworkCall(String str, String str2, String str3, OTCallback oTCallback) {
        if (!d.d(str3)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, this.a.getResources().getString(R$string.warn_invalid_lang));
        }
        com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
        String str4 = h.b;
        Intrinsics.checkNotNullParameter(str4, "environment");
        aVar.a(aVar.a, (LifecycleOwner) null, new com.onetrust.otpublishers.headless.cmp.api.g(aVar, str4, this, oTCallback));
    }

    @Keep
    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    @Deprecated
    public boolean switchUserProfile(String str) {
        boolean zB = new c(this.a).b(str, this, null, false);
        if (zB) {
            reInitiateLocalVariable();
        }
        return zB;
    }

    public void updateAllSDKConsentStatus(JSONArray jSONArray, boolean z) {
        this.b.e.a(jSONArray, z);
    }

    @Keep
    public void updateAllVendorsConsentLocal(String str, boolean z) {
        updateAllVendorsConsentLocal(str, z, false);
    }

    @Keep
    public void updatePurposeLegitInterest(String str, boolean z) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (str.startsWith("IABV2") || str.startsWith("IAB2V2")) {
            this.b.e.b(str, z);
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid ID " + str + " passed to update Purpose LegitInterest");
    }

    public void updateSDKConsentStatus(String str, boolean z) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid sdkId passed to update SDK Consent Status");
        } else {
            this.b.e.c(str, z);
        }
    }

    @Keep
    public void updateUCPurposeConsent(String str, boolean z) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Purposes");
        } else {
            this.d.a(str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0148  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00e7, please report this as an issue */
    @Keep
    public void updateVendorConsent(String str, String str2, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        SharedPreferences sharedPreferences;
        boolean z3;
        e eVar;
        SharedPreferences sharedPreferences2;
        e eVar2;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (d.a(str2)) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            } else {
                this.c.updateVendorConsentStatus(str, str2, z);
                return;
            }
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            String str3 = "GeneralVendors";
            if (d.a(str2)) {
                OTLogger.a("GeneralVendors", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = null;
            if (z4) {
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                    z2 = true;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = h.a;
                if (z3) {
                    if (z3) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    } else {
                        if (h.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (!h.a && z2) {
                    sharedPreferences2 = aVar;
                } else if (z2) {
                    sharedPreferences2 = gVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                    if (!h.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = gVar;
                    }
                    if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                        this.c.updateVendorConsentStatus(str, str2, z);
                        return;
                    }
                }
                OTLogger.a(str3, 5, "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
            }
            str3 = "GeneralVendors";
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                z2 = true;
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                aVar = null;
                z2 = false;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z3 = h.a;
            if (z3) {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            } else {
                if (z3) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            }
            if (!h.a) {
                if (z2) {
                    sharedPreferences2 = gVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
            } else if (z2) {
                sharedPreferences2 = gVar;
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                if (!h.a) {
                    if (z2) {
                        sharedPreferences3 = gVar;
                    }
                } else if (z2) {
                    sharedPreferences3 = gVar;
                }
                if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                    this.c.updateVendorConsentStatus(str, str2, z);
                    return;
                }
            }
            OTLogger.a(str3, 5, "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
        }
    }

    @Keep
    public void updateVendorLegitInterest(String str, String str2, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z);
        }
    }

    @Keep
    public void writeLogsToFile(boolean z, boolean z2) {
        if (z) {
            OTLogger.open(this.a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, 1000000);
        } else if (z2 && !z) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Write To File Should be Enabled!");
        }
        OTLogger.g = z;
        OTLogger.h = z2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0073  */
    /* JADX WARN: Code duplicated, block: B:12:0x0077  */
    /* JADX WARN: Code duplicated, block: B:13:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x008e  */
    /* JADX WARN: Code duplicated, block: B:17:0x009b  */
    @Keep
    public void fetchPreferencesCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        OTLogger.a("OneTrust", 3, "fetchPreferencesCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    gVar = null;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                gVar = null;
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        Intrinsics.checkNotNull(sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_PC_DATA", "");
        JSONObject jSONObject = (string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3);
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) >= 2 && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "PC data retrieved", JSONObjectInstrumentation.toString(jSONObject)));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
            Intrinsics.checkNotNullParameter("", "environment");
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("PC", AnalyticsAttribute.TYPE_ATTRIBUTE);
            aVar2.a(aVar2.a, (LifecycleOwner) null, new k(aVar2, "PC", this, oTCallback));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0074  */
    /* JADX WARN: Code duplicated, block: B:12:0x0078  */
    /* JADX WARN: Code duplicated, block: B:13:0x007e  */
    /* JADX WARN: Code duplicated, block: B:16:0x008f  */
    /* JADX WARN: Code duplicated, block: B:17:0x009b  */
    @Keep
    public void fetchVendorsCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        OTLogger.a("OneTrust", 3, "fetchVendorsCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        String string3 = sharedPreferences.getString("OT_CMP_VENDOR_DATA", "");
        if (string3 == null) {
            string3 = "";
        }
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) == 3 && !d.a(string3)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Vendor data retrieved", string3));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
            Intrinsics.checkNotNullParameter("", "environment");
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("VL", AnalyticsAttribute.TYPE_ATTRIBUTE);
            aVar2.a(aVar2.a, (LifecycleOwner) null, new k(aVar2, "VL", this, oTCallback));
        }
    }

    @Keep
    public void setupUI(FragmentActivity fragmentActivity, int i) {
        callSetupUI(fragmentActivity, i, null);
    }

    @Keep
    public void showBannerUI(FragmentActivity fragmentActivity) {
        a(fragmentActivity, (OTConfiguration) null);
    }

    @Keep
    public void showPreferenceCenterUI(FragmentActivity fragmentActivity) {
        callShowPreferenceCenterUI(fragmentActivity, null);
    }

    @Keep
    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, z, oTCallback);
    }

    public void updateAllVendorsConsentLocal(String str, boolean z, boolean z2) {
        this.c.updateAllVendorsConsentLocal(str, z, z2);
        this.c.updateVendorObjectLocalState(str);
    }

    @Keep
    public void updatePurposeConsent(String str, boolean z) {
        OTLogger.a("OTPublishersHeadlessSDK", 2, "updatePurposeConsent");
        this.b.e.a(str, z);
        OTLogger.a("OTPublishersHeadlessSDK", 2, "updated purpose consent - " + str + " status - " + z + "\n");
        try {
            OTLogger.a("OTPublishersHeadlessSDK", 2, "updating general vendor status");
            this.b.a(this, str, z);
        } catch (Exception unused) {
            OTLogger.a("OTPublishersHeadlessSDK", 6, "Error on updating general vendor status.");
        }
    }

    @Keep
    public void refreshUI(FragmentActivity fragmentActivity) {
        if (h.a) {
            return;
        }
        l.b(fragmentActivity);
    }

    @Keep
    public void setupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        callSetupUI(fragmentActivity, i, oTConfiguration);
    }

    public void showBannerUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        a(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void showPreferenceCenterUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        callShowPreferenceCenterUI(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z) {
        this.c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z, false);
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2) {
        int i = -1;
        if (!d.a(str2) && !d.a(str)) {
            n nVar = this.d;
            nVar.getClass();
            String str3 = str.trim() + str2.trim();
            JSONObject jSONObject = nVar.c;
            OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str3 + " : " + jSONObject);
            if (jSONObject.has(str3)) {
                String strOptString = jSONObject.optJSONObject(str3).optString("userConsentStatus");
                i = ("ACTIVE".equalsIgnoreCase(strOptString) || "OPT_IN".equalsIgnoreCase(strOptString)) ? 1 : 0;
                OTLogger.a("UCPurposesDataHandler", 4, "getConsentStatus: " + str3 + " : " + i);
            }
            OTLogger.a("UCPurposesDataHandler", 4, "UCP: Consent Status for Topic id " + str + " : " + i);
            return i;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

    @Keep
    public JSONObject getVendorDetails(String str, String str2) {
        try {
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                JSONObject vendorDetails = getVendorDetails(Integer.parseInt(str2));
                OTLogger.a("OTPublishersHeadlessSDK", 3, "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorDetails);
                return vendorDetails;
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
                JSONObject vendorListWithUserSelectionWithoutFallback = this.c.getVendorListWithUserSelectionWithoutFallback(str);
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = getVendorListData(str);
                }
                if (vendorListWithUserSelectionWithoutFallback == null) {
                    vendorListWithUserSelectionWithoutFallback = new JSONObject();
                }
                JSONObject vendorsListObject = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, str2);
                OTLogger.a("OTPublishersHeadlessSDK", 3, "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject);
                return vendorsListObject;
            }
            JSONObject vendorListWithUserSelectionWithoutFallback2 = this.c.getVendorListWithUserSelectionWithoutFallback(str);
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = getVendorListData(str);
            }
            if (vendorListWithUserSelectionWithoutFallback2 == null) {
                vendorListWithUserSelectionWithoutFallback2 = new JSONObject();
            }
            JSONObject vendorsListObject2 = OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback2, str2);
            OTLogger.a("OTPublishersHeadlessSDK", 3, "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject2);
            return vendorsListObject2;
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }

    @Keep
    public void switchUserProfile(String str, OTCallback oTCallback) {
        e eVar;
        c cVar = new c(this.a);
        Context context = this.a;
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (cVar.b(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false))) {
            reInitiateLocalVariable();
        }
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, boolean z) {
        if (!d.a(str2) && !d.a(str)) {
            if (getUCPurposeConsent(str2) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
                return;
            }
            String str3 = str.trim() + str2.trim();
            n nVar = this.d;
            nVar.getClass();
            try {
                if (nVar.c.has(str3)) {
                    JSONObject jSONObjectOptJSONObject = nVar.c.optJSONObject(str3);
                    String str4 = "OPT_IN";
                    if (str.equalsIgnoreCase(jSONObjectOptJSONObject.optString(DistributedTracing.NR_ID_ATTRIBUTE))) {
                        if (!z) {
                            str4 = "OPT_OUT";
                        }
                        jSONObjectOptJSONObject.put("userConsentStatus", str4);
                    } else {
                        OTLogger.a("UCPurposesDataHandler", 5, "Invalid ID passed to update UCP Consent values");
                    }
                    OTLogger.a("UCPurposesDataHandler", 3, "Updated topic id: " + str + " with status: " + z);
                    return;
                }
                OTLogger.a("UCPurposesDataHandler", 5, "Invalid id passed to update topics");
                return;
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error in updating consent for topics :"), 6, "UCPurposesDataHandler");
                return;
            }
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Topics");
    }

    @Keep
    @Deprecated
    public void updateVendorLegitInterest(String str, boolean z) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.e.a(e, new StringBuilder("Error while checking LI feature toggle"), 6, "OTPublishersHeadlessSDK");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a9  */
    @Keep
    public void renameProfile(OTRenameProfileParams oTRenameProfileParams, OTCallback oTCallback) {
        boolean z;
        String string;
        c cVar = new c(this.a);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        if (d.a(oldProfileID)) {
            OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  using the generic profile Id as oldProfileID.");
            oldProfileID = cVar.c();
            oTRenameProfileParams = OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(oldProfileID).setNewProfileID(oTRenameProfileParams.getNewProfileID()).setIdentifierType(oTRenameProfileParams.getIdentifierType()).build();
        }
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        boolean zA = false;
        if (d.a(oldProfileID)) {
            OTLogger.a("OneTrust", 5, "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed.");
        } else {
            if (d.a(newProfileID)) {
                OTLogger.a("OneTrust", 5, "Empty newProfileID passed,  Please pass a valid user ID to update.");
            } else {
                z = true;
            }
            string = cVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
            if (z && !d.a(string)) {
                try {
                    zA = cVar.a(oTRenameProfileParams, string);
                } catch (JSONException e) {
                    com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("JSON error on renameProfile. Error = "), 6, "MultiprofileConsent");
                }
            }
            if (zA) {
                this.b = new g(this.a);
                reInitVendorArray();
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.a.getResources().getString(R$string.ott_profile_rename_profile_success), ""));
                return;
            }
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.a.getResources().getString(R$string.ott_profile_rename_profile_error), ""));
        }
        z = false;
        string = cVar.a.b().getString("OT_MULTI_PROFILE_ID_MAP", null);
        if (z) {
            zA = cVar.a(oTRenameProfileParams, string);
        }
        if (zA) {
            this.b = new g(this.a);
            reInitVendorArray();
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.a.getResources().getString(R$string.ott_profile_rename_profile_success), ""));
            return;
        }
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.a.getResources().getString(R$string.ott_profile_rename_profile_error), ""));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    @Keep
    @Deprecated
    public final JSONObject getVendorListData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        e eVar2;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (z2) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                gVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        Intrinsics.checkNotNull(sharedPreferences);
        String string3 = sharedPreferences.getString("OT_CMP_ACTIVE_VL", "");
        if (!d.a(string3)) {
            try {
                return new JSONObject(string3);
            } catch (JSONException e) {
                com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on Json object creation, error msg = "), 6, "OTPublishersHeadlessSDK");
            }
        }
        return null;
    }

    @Keep
    public void addEventListener(FragmentActivity fragmentActivity, OTEventListener oTEventListener) {
        if (!com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) fragmentActivity, "OTPublishersHeadlessSDK")) {
            OTLogger.a("OneTrust", 5, "addEventListener: activity passed - null");
            return;
        }
        addEventListener(oTEventListener);
        a aVar = this.e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
        arrayList.add(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            Fragment fragmentFindFragmentByTag = d.a(fragmentActivity, str) ? fragmentActivity.getSupportFragmentManager().findFragmentByTag(str) : null;
            if (fragmentFindFragmentByTag instanceof C0094b) {
                C0094b c0094b = (C0094b) fragmentFindFragmentByTag;
                c0094b.getClass();
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                c0094b.d = aVar;
            }
            if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0104l) {
                ((ViewOnClickListenerC0104l) fragmentFindFragmentByTag).C = aVar;
            }
            if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0103k) {
                ((ViewOnClickListenerC0103k) fragmentFindFragmentByTag).a0 = aVar;
            }
            if (fragmentFindFragmentByTag instanceof v) {
                v vVar = (v) fragmentFindFragmentByTag;
                vVar.getClass();
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                vVar.c = aVar;
            }
        }
    }

    @Keep
    public void deleteProfile(String str, OTCallback oTCallback) {
        e eVar;
        if (str != null && !d.a(str)) {
            c cVar = new c(this.a);
            Context context = this.a;
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            cVar.a(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false));
            reInitiateLocalVariable();
            return;
        }
        OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.a.getResources().getString(R$string.ott_profile_delete_profile_error), ""));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0078 A[Catch: JSONException -> 0x00ce, TryCatch #1 {JSONException -> 0x00ce, blocks: (B:6:0x001a, B:10:0x003a, B:12:0x0045, B:14:0x0059, B:24:0x00ac, B:30:0x00b8, B:32:0x00c3, B:35:0x00cb, B:11:0x0040, B:16:0x0078, B:18:0x007c, B:20:0x0087, B:22:0x009b, B:19:0x0082), top: B:57:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x007c A[Catch: JSONException -> 0x00ce, TryCatch #1 {JSONException -> 0x00ce, blocks: (B:6:0x001a, B:10:0x003a, B:12:0x0045, B:14:0x0059, B:24:0x00ac, B:30:0x00b8, B:32:0x00c3, B:35:0x00cb, B:11:0x0040, B:16:0x0078, B:18:0x007c, B:20:0x0087, B:22:0x009b, B:19:0x0082), top: B:57:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0082 A[Catch: JSONException -> 0x00ce, TryCatch #1 {JSONException -> 0x00ce, blocks: (B:6:0x001a, B:10:0x003a, B:12:0x0045, B:14:0x0059, B:24:0x00ac, B:30:0x00b8, B:32:0x00c3, B:35:0x00cb, B:11:0x0040, B:16:0x0078, B:18:0x007c, B:20:0x0087, B:22:0x009b, B:19:0x0082), top: B:57:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009b A[Catch: JSONException -> 0x00ce, TryCatch #1 {JSONException -> 0x00ce, blocks: (B:6:0x001a, B:10:0x003a, B:12:0x0045, B:14:0x0059, B:24:0x00ac, B:30:0x00b8, B:32:0x00c3, B:35:0x00cb, B:11:0x0040, B:16:0x0078, B:18:0x007c, B:20:0x0087, B:22:0x009b, B:19:0x0082), top: B:57:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    @Keep
    public void updatePurposeConsent(String str, boolean z, boolean z2) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        if (z2) {
            g gVar = this.b;
            gVar.e.a(str, z);
            if (d.a(gVar.c)) {
                try {
                    Context context = gVar.a;
                    Intrinsics.checkNotNullParameter(context, "context");
                    boolean z3 = false;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z4 = h.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2 = null;
                    if (z4) {
                        if (z4) {
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar2.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                            aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                        } else {
                            if (h.a) {
                                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar = null;
                            } else {
                                aVar = null;
                            }
                        }
                        z3 = true;
                    } else {
                        if (h.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (com.onetrust.otpublishers.headless.Internal.b.b(eVar.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar = null;
                            z3 = true;
                        } else {
                            aVar = null;
                        }
                    }
                    if (h.a && z3) {
                        sharedPreferences = aVar;
                    } else if (z3) {
                        sharedPreferences = gVar2;
                    }
                    String string2 = sharedPreferences.getString("OT_CMP_PARENT_SUBGROUP_MAP_WITH_TOGGLES", "{}");
                    if (string2 == null || string2.length() == 0) {
                        string2 = "[]";
                    }
                    gVar.c = string2;
                } catch (JSONException unused) {
                    OTLogger.a("CustomGroupDetails", 6, "Error on creating valid consent able parent child map.");
                }
            }
            String str2 = gVar.c;
            if (!d.a(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.has(str)) {
                        gVar.a(jSONObject.getJSONArray(str), z);
                    } else {
                        gVar.a(str, jSONObject);
                    }
                } catch (JSONException e) {
                    com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder("Error on getting parent child JSON. Error message = "), 6, "CustomGroupDetails");
                }
            }
            try {
                gVar.a(this, str, z);
                return;
            } catch (Exception unused2) {
                OTLogger.a("CustomGroupDetails", 6, "Error on updating general vendor status.");
                return;
            }
        }
        updatePurposeConsent(str, z);
    }

    @Keep
    @Deprecated
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "getVendorListUI: " + vendorListWithUserSelection.length() + "," + vendorListWithUserSelection);
        return vendorListWithUserSelection;
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2, String str3) {
        if (!d.a(str3) && !d.a(str2) && !d.a(str)) {
            return this.d.a(str, str3);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
    }

    @Keep
    @Deprecated
    public void updateVendorConsent(String str, boolean z) {
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z);
        }
    }

    public final void a(boolean z, boolean z2, String str, String str2, String str3, OTCallback oTCallback) {
        if (z && !z2) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Device is online. Fetching data from network.");
            loadData(str, str2, str3, oTCallback, true);
        } else {
            if (z2) {
                OTLogger.a("OTPublishersHeadlessSDK", 4, "Loading offline data as loadOffline flag is set as true.");
                if (new c(this.a).a(oTCallback, this)) {
                    reInitiateLocalVariable();
                    return;
                }
                return;
            }
            a(oTCallback);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0073  */
    /* JADX WARN: Code duplicated, block: B:14:0x0079  */
    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x012d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0156  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e2  */
    public final void a(OTCallback oTCallback) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        boolean z3;
        e eVar3;
        boolean z4;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        e eVar4;
        e eVar5;
        e eVar6;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = h.a;
        if (z5) {
            if (z5) {
                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            gVar = null;
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                gVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        if (sharedPreferences.getBoolean("OT_CMP_DATA_FROM_OFFLINE_SOURCE", false)) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            if (new c(this.a).a(oTCallback, this)) {
                reInitiateLocalVariable();
                return;
            }
            return;
        }
        Context context2 = this.a;
        SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = h.a;
        if (z6) {
            if (z6) {
                eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences2, string3);
                z2 = true;
            } else {
                if (h.a) {
                    eVar2 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z2 = true;
                } else {
                    aVar2 = null;
                    z2 = false;
                }
            }
            gVar2 = null;
        } else {
            if (h.a) {
                eVar2 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                aVar2 = null;
                z2 = false;
                gVar2 = null;
            }
        }
        if (h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
        }
        if (!d.a(sharedPreferences2.getString("OT_CMP_BANNER_DATA", ""))) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Network not reachable. Loading from cached data.");
            Context context3 = this.a;
            SharedPreferences sharedPreferences3 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z7 = h.a;
            if (z7) {
                if (z7) {
                    eVar4 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences3, string4);
                    z4 = true;
                    gVar3 = null;
                } else {
                    if (h.a) {
                        z3 = false;
                        eVar3 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z3 = false;
                        eVar3 = new e(context3, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z4 = true;
                    } else {
                        z4 = z3;
                        gVar3 = null;
                    }
                    aVar3 = null;
                }
            } else {
                if (h.a) {
                    z3 = false;
                    eVar3 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z3 = false;
                    eVar3 = new e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context3, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = z3;
                    gVar3 = null;
                }
                aVar3 = null;
            }
            if (h.a && z4) {
                sharedPreferences3 = aVar3;
            } else if (z4) {
                sharedPreferences3 = gVar3;
            }
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 19, "SDK initialized with cached data as network is not available.", sharedPreferences3.getString("OT_CMP_BANNER_DATA", "")));
            return;
        }
        if (com.onetrust.otpublishers.headless.Internal.Network.c.b(this.a)) {
            OTLogger.a("OTPublishersHeadlessSDK", 6, "Offline data was set but is corrupted or missing required fields.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, -2, "Failed to load offline data. Banner data is missing or corrupted.", ""));
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 6, "Server not reachable and no cached data available.");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.a.getResources().getString(R$string.err_ott_callback_failure) + " as server was not reachable", ""));
    }

    public static boolean a(FragmentActivity fragmentActivity, String str) {
        if (!fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
            return true;
        }
        OTLogger.a("OneTrust", 6, str.concat(": Activity is destroyed or finishing, cannot show UI"));
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:15:0x007a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    public final void a(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        JSONObject jSONObject;
        e eVar2;
        if (a(fragmentActivity, "showBannerUI")) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(context));
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (z2) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    gVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        gVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = gVar;
            }
            String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA != null && strA.length() != 0) {
                new JSONObject(strA);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            Intrinsics.checkNotNull(sharedPreferences);
            String string3 = sharedPreferences.getString("OT_CMP_BANNER_DATA", "");
            if (string3 != null && string3.length() != 0) {
                jSONObject = new JSONObject(string3);
            } else {
                jSONObject = new JSONObject();
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                com.onetrust.otpublishers.headless.cmp.ui.helper.d.a(fragmentActivity, this.e, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.b(this.a).a(this.a, true), this);
            } else {
                OTLogger.a("OneTrust", 6, this.a.getString(R$string.str_ot_renderui_error_msg));
            }
        }
    }

    public final void a(final boolean z, final OTCallback oTCallback) {
        e eVar;
        ProfileAgeRangeInterface profileAgeRangeManager = OTCustomConfigurator.getProfileAgeRangeManager();
        if (profileAgeRangeManager == null) {
            OTLogger.a("OTPublishersHeadlessSDK", 3, "AgeGate: no ProfileAgeRangeInterface registered; skipping refresh");
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "AgeGate: no provider registered", ""));
            return;
        }
        Context context = this.a;
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        String string = eVar.b().getString("OT_ACTIVE_PROFILE_ID", "");
        profileAgeRangeManager.getProfileAgeRange(string != null ? string : "", new ProfileAgeRangeCallback() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$$ExternalSyntheticLambda0
            @Override // com.onetrust.otpublishers.headless.Public.DataModel.ProfileAgeRangeCallback
            public final void completion(ProfileAgeRange profileAgeRange) {
                this.f$0.a(z, oTCallback, profileAgeRange);
            }
        });
    }

    public final void a(final boolean z, final OTCallback oTCallback, ProfileAgeRange profileAgeRange) {
        if (new com.onetrust.otpublishers.headless.cmp.a(this.a).a(profileAgeRange) && profileAgeRange != null) {
            OTLogger.a("OTPublishersHeadlessSDK", 3, "AgeGate: logging AGEGATE_RANGE interaction");
            final Handler handler = new Handler(Looper.getMainLooper());
            new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(z, handler, oTCallback);
                }
            }).start();
            return;
        }
        oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "AgeGate: range unchanged", ""));
    }

    public final void a(boolean z, Handler handler, OTCallback oTCallback) {
        p pVar = new p(this.a);
        com.onetrust.otpublishers.headless.cmp.i[] iVarArr = com.onetrust.otpublishers.headless.cmp.i.a;
        pVar.a("AGEGATE_RANGE", h.b, (com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a) null, z, new AnonymousClass2(handler, oTCallback));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0123  */
    /* JADX WARN: Code duplicated, block: B:36:0x0129  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:43:0x0159  */
    /* JADX WARN: Code duplicated, block: B:44:0x0160  */
    /* JADX WARN: Code duplicated, block: B:47:0x0172  */
    /* JADX WARN: Code duplicated, block: B:48:0x017f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x018b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0214  */
    /* JADX WARN: Code duplicated, block: B:95:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x021f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x013a, please report this as an issue */
    @Keep
    public int getConsentStatusForGroupId(String str) {
        int i;
        e eVar;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        boolean z2;
        e eVar2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        e eVar3;
        e eVar4;
        if (d.a(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid custom group Id passed to get Consent Status");
            return -1;
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        JSONObject jSONObject = new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.consent.a.C0064a(context));
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (z4) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                c cVar = new c(context);
                String strD = cVar.d(string7);
                if (strD == null) {
                    strD = cVar.d();
                }
                sb.append(strD);
                String string8 = sb.toString();
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(string8, 0));
            } else {
                i = 0;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = h.a;
            gVar = null;
            if (!z) {
                if (z) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string9);
                } else {
                    if (h.a) {
                        z2 = false;
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                z3 = true;
            } else {
                if (h.a) {
                    z2 = false;
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!h.a && z3) {
                sharedPreferences = aVar;
            } else if (z3) {
                sharedPreferences = gVar;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
            if (string != null && string.length() != 0) {
                jSONObject = new JSONObject(string);
            }
            string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
            if (string3 != null && string3.length() != 0) {
                new JSONObject(string3);
            }
            string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
            if (string4 != null && string4.length() != 0) {
                new JSONObject(string4);
            }
            string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
            if (string5 != null && string5.length() != 0) {
                new JSONObject(string5);
            }
            string6 = sharedPreferences.getString("OT_CMP_NO_TOGGLE_SDKS", "");
            if (string6 != null && string6.length() != 0) {
                new JSONObject(string6);
            }
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (jSONObject2.has(str)) {
                return jSONObject2.optBoolean(str) ? 1 : 0;
            }
            if (jSONObject.has(str)) {
                return jSONObject.getInt(str);
            }
            return -1;
        }
        i = 0;
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", i);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", i);
        }
        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string10 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            c cVar2 = new c(context);
            String strD2 = cVar2.d(string10);
            if (strD2 == null) {
                strD2 = cVar2.d();
            }
            sb2.append(strD2);
            String string11 = sb2.toString();
            i2 = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context.getSharedPreferences(string11, 0));
        } else {
            i2 = 0;
        }
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
        z = h.a;
        gVar = null;
        if (!z) {
            if (z) {
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
            } else {
                eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string12 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string12);
            } else {
                if (h.a) {
                    z2 = false;
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            z3 = true;
        } else {
            if (h.a) {
                z2 = false;
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z3 = true;
            } else {
                z3 = z2;
                aVar = null;
            }
        }
        if (!h.a) {
            if (z3) {
                sharedPreferences = gVar;
            }
        } else if (z3) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        string = sharedPreferences.getString("OT_CMP_CONSENT_STATUS_MAP", "");
        if (string != null) {
            jSONObject = new JSONObject(string);
        }
        string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", "");
        if (string2 != null) {
            new JSONObject(string2);
        }
        string3 = sharedPreferences.getString("OT_CMP_SDK_IDS", "");
        if (string3 != null) {
            new JSONObject(string3);
        }
        string4 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_GROUPS", "");
        if (string4 != null) {
            new JSONObject(string4);
        }
        string5 = sharedPreferences.getString("OT_CMP_ALWAYS_ACTIVE_SDKS", "");
        if (string5 != null) {
            new JSONObject(string5);
        }
        string6 = sharedPreferences.getString("OT_CMP_NO_TOGGLE_SDKS", "");
        if (string6 != null) {
            new JSONObject(string6);
        }
        Intrinsics.checkNotNullParameter(str, "groupId");
        if (jSONObject2.has(str)) {
            return jSONObject2.optBoolean(str) ? 1 : 0;
        }
        if (jSONObject.has(str)) {
            return jSONObject.getInt(str);
        }
        return -1;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorDetails(int i) {
        try {
            JSONObject vendorListWithUserSelectionWithoutFallback = this.c.getVendorListWithUserSelectionWithoutFallback(OTVendorListMode.IAB);
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = getVendorListData(OTVendorListMode.IAB);
            }
            if (vendorListWithUserSelectionWithoutFallback == null) {
                vendorListWithUserSelectionWithoutFallback = new JSONObject();
            }
            return this.c.getCMPVendorDetails(this.a, OTVendorListMode.IAB, String.valueOf(i), OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
        } catch (JSONException e) {
            com.onetrust.otpublishers.headless.Internal.Helper.f.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, String str3, boolean z) {
        if (!d.a(str3) && !d.a(str2) && !d.a(str)) {
            if (getUCPurposeConsent(str3) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
                return;
            }
            this.d.a(str3, str, z);
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Custom Preference Options");
    }
}
