package com.onetrust.otpublishers.headless.Public;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.onetrust.otpublishers.headless.Internal.Event.a;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.g0;
import com.onetrust.otpublishers.headless.Internal.Helper.l0;
import com.onetrust.otpublishers.headless.Internal.Helper.m0;
import com.onetrust.otpublishers.headless.Internal.Helper.n0;
import com.onetrust.otpublishers.headless.Internal.Helper.o;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Internal.Helper.q;
import com.onetrust.otpublishers.headless.Internal.Helper.r0;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.w;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Helper.y;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.c;
import com.onetrust.otpublishers.headless.Internal.Network.n;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.g;
import com.onetrust.otpublishers.headless.Internal.b;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Internal.syncnotif.k;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.Helper.i;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.c0;
import com.onetrust.otpublishers.headless.UI.UIProperty.d0;
import com.onetrust.otpublishers.headless.UI.fragment.a2;
import com.onetrust.otpublishers.headless.UI.fragment.b1;
import com.onetrust.otpublishers.headless.UI.fragment.e1;
import com.onetrust.otpublishers.headless.UI.fragment.e2;
import com.onetrust.otpublishers.headless.UI.fragment.h1;
import com.onetrust.otpublishers.headless.UI.fragment.i0;
import com.onetrust.otpublishers.headless.UI.fragment.r1;
import com.onetrust.otpublishers.headless.UI.fragment.s;
import com.onetrust.otpublishers.headless.UI.fragment.v2;
import com.onetrust.otpublishers.headless.cmp.api.l;
import com.onetrust.otpublishers.headless.cmp.api.v;
import com.onetrust.otpublishers.headless.cmp.h;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentType;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh0.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";
    public final Context a;
    public r0 b;
    public OTVendorUtils c;
    public p d;
    public String e;
    public String f;
    public final a g;

    public OTPublishersHeadlessSDK(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new r0(applicationContext);
        this.c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        this.g = new a();
        this.d = new p(applicationContext);
    }

    public static void enableCMPFlow(boolean z) {
        h.a = z;
    }

    @Keep
    public static void enableOTSDKLog(int i) {
        OTLogger.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0203  */
    /* JADX WARN: Code duplicated, block: B:84:0x020a  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c  */
    /* JADX WARN: Code duplicated, block: B:88:0x022b  */
    public final void a(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        boolean multiProfileConfig;
        boolean z2;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        OTProfileSyncParams otProfileSyncParams;
        long jA;
        if (d.v(str) || d.v(str2)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.a.getResources().getString(f.b), ""));
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.a).c();
        Context context = this.a;
        g gVar = new g(context);
        String str4 = "0";
        if (oTSdkParams != null && b.b(oTSdkParams.getCreateProfile()) && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null && b.b(otProfileSyncParams.getSyncProfile()) && !d.v(otProfileSyncParams.getSyncProfileAuth())) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!d.v(identifier)) {
                e eVar2 = h.a ? new e(context, ".OT_CMP_DEFAULT_USER") : new e(context, "OTT_DEFAULT_USER");
                e eVar3 = eVar2;
                String string = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                String string2 = eVar3.b().getString("OT_ACTIVE_PROFILE_ID", "");
                if (h.a) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0005a.a(new e(context, ".OT_CMP_DEFAULT_USER"));
                } else {
                    String string3 = gVar.a.b().getString("OTT_LAST_GIVEN_CONSENT", "0");
                    jA = d.v(string3) ? 0L : Long.parseLong(string3);
                }
                if (jA > 0 && !d.v(string2) && string2 != null && !d.v(string) && string2.equalsIgnoreCase(string) && !identifier.equalsIgnoreCase(string)) {
                    str4 = "1";
                } else if (jA > 0 && !d.v(string2) && identifier.equalsIgnoreCase(string2)) {
                    String string4 = eVar3.b().getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
                    String string5 = eVar3.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    String string6 = eVar3.b().getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                    if (!b.b(string4) || !b.b(string5) || d.v(string6)) {
                        str4 = "2";
                    }
                }
            }
        }
        gVar.n(str4);
        d.h(this.a, str, str2, str3, this);
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        if (d.v(dVar.m()) || dVar.q() == 0) {
            OTLogger.a("MultiprofileConsent", 3, "Setting first profile configuration.");
            if (dVar.s(dVar.a(oTSdkParams)) >= 0 && !dVar.t()) {
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,calling enableMultiProfile.");
                new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).j();
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            multiProfileConfig = setMultiProfileConfig(oTSdkParams, oTCallback, dVar);
        }
        if (multiProfileConfig) {
            d.f(this.a, oTSdkParams, z);
            d.G(this.a);
            if (!h.a || oTSdkParams == null) {
                z2 = false;
            } else {
                String uCPurposeFlowEnabled = oTSdkParams.getUCPurposeFlowEnabled();
                Context context2 = this.a;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z4 = h.a;
                if (z4) {
                    if (a0.a(Boolean.FALSE, (z4 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string7);
                        z3 = true;
                    } else {
                        if (h.a) {
                            eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z3 = true;
                            aVar = null;
                        } else {
                            aVar = null;
                            z3 = false;
                        }
                    }
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        z3 = false;
                        hVar = null;
                    }
                }
                if (h.a && z3) {
                    sharedPreferences = aVar;
                } else if (z3) {
                    sharedPreferences = hVar;
                }
                h.n(uCPurposeFlowEnabled, sharedPreferences);
                z2 = false;
                if (sharedPreferences.getBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", false)) {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
                    boolean z5 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                    x.a("isConnected = ", z5, 4, "NWUtils");
                    if (z5) {
                        new v(this.a).i(oTCallback);
                        return;
                    }
                }
            }
            if (z) {
                OTLogger.a("OTPublishersHeadlessSDK", 4, "Loading offline data.");
                if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).g(this, oTCallback)) {
                    reInitiateLocalVariable();
                    return;
                }
                return;
            }
            NetworkInfo activeNetworkInfo2 = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean z6 = (activeNetworkInfo2 == null || !activeNetworkInfo2.isConnectedOrConnecting()) ? z2 : true;
            x.a("isConnected = ", z6, 4, "NWUtils");
            loadData(str, str2, str3, oTCallback, z6);
        }
    }

    @Keep
    public void addEventListener(OTEventListener oTEventListener) {
        a aVar = this.g;
        aVar.getClass();
        OTLogger.a("EventListenerSetter", 3, "clear OTEventListener.");
        aVar.a.clear();
        a aVar2 = this.g;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a("EventListenerSetter", 3, "OtEventListener set with null called.");
            return;
        }
        OTLogger.a("EventListenerSetter", 3, "Add OtEventListener, value = " + oTEventListener);
        aVar2.a.add(oTEventListener);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    @Keep
    public void appendCustomDataElements(JSONObject jSONObject) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        c cVar = new c(this.a);
        if (!h.a) {
            z.a(jSONObject, cVar.b.b().edit(), "OT_DS_DATA_ELEMENT_OBJECT");
            return;
        }
        Context context = cVar.c;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        z.a(jSONObject, sharedPreferences.edit(), "OT_DS_DATA_ELEMENT_OBJECT");
    }

    public void callSetupUI(r rVar, int i, OTConfiguration oTConfiguration) {
        int iShowBannerReason = showBannerReason();
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(iShowBannerReason, OTUIDisplayReason.getResponseMessage(iShowBannerReason));
        int i2 = iShowBannerReason + 100;
        OTUIDisplayReason oTUIDisplayReason2 = new OTUIDisplayReason(i2, OTUIDisplayReason.getResponseMessage(i2));
        if (h.a) {
            if (i == 0 && shouldShowBanner()) {
                com.onetrust.otpublishers.headless.UI.Helper.g.a(rVar, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, true), this);
            }
            if (i == 1 && shouldShowBanner()) {
                i.a(rVar, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, false), this);
                return;
            }
            return;
        }
        if (iShowBannerReason > -1 && i == 0) {
            com.onetrust.otpublishers.headless.UI.Helper.g.a(rVar, this.g, oTConfiguration, oTUIDisplayReason, this);
        } else if (iShowBannerReason > -1 && i == 1) {
            i.a(rVar, this.g, oTConfiguration, oTUIDisplayReason2, this);
        } else {
            OTLogger.a("OneTrust", 5, "Not Showing UI, this could be because the consent has been taken already or its configured not to show UI.");
            new k().b(rVar, oTConfiguration, this);
        }
    }

    public void callShowConsentPreferencesUI(r rVar, OTConfiguration oTConfiguration) {
        c0 c0VarD;
        if (d.v(new g(this.a).x()) && !h.a) {
            OTLogger.a("OneTrust", 6, this.a.getString(f.w));
            return;
        }
        try {
            d0 d0Var = new d0(rVar);
            if (h.a) {
                Intrinsics.checkNotNullParameter(rVar, "context");
                c0VarD = com.onetrust.otpublishers.headless.cmp.e.c(rVar);
            } else {
                c0VarD = d0Var.d(getUcpHandler(), 22);
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error in getting consent preferences data :"), 6, "OneTrust");
            c0VarD = null;
        }
        if (d.l(rVar, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
            return;
        }
        if (c0VarD != null && b.b(c0VarD.a)) {
            if (c0VarD.h.size() > 0) {
                if (!h.a) {
                    e2 e2Var = new e2();
                    Bundle bundle = new Bundle();
                    bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                    e2Var.setArguments(bundle);
                    e2Var.m = this;
                    try {
                        e2Var.show(rVar.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                    } catch (IllegalStateException e2) {
                        OTLogger.a("OneTrust", 3, "Activity in illegal state to add a UCP fragment " + e2);
                        com.onetrust.otpublishers.headless.UI.Helper.h.a(rVar, e2Var);
                    }
                    OTLogger.a("OneTrust", 4, "Showing Consent Preferences");
                    return;
                }
                int i = com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d.o;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(this, "otPublishersHeadlessSDK1");
                com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d dVar = new com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                dVar.setArguments(bundle2);
                Intrinsics.checkNotNullParameter(this, "otPublishersHeadlessSDK");
                dVar.k = this;
                try {
                    dVar.show(rVar.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                } catch (IllegalStateException e3) {
                    OTLogger.a("OneTrust", 3, "Activity in illegal state to add a UCP fragment " + e3);
                    com.onetrust.otpublishers.headless.UI.Helper.h.a(rVar, dVar);
                }
                OTLogger.a("OTCMP", 4, "Showing Consent Preferences");
                return;
            }
            OTLogger.a("OneTrust", 6, "Please enable to Universal Consent Purposes from Template Configuration and add purposes to display the UC Purposes Preference Center.");
        }
        OTLogger.a("OneTrust", 6, "Consent Preferences UI is not configured to show for this app id.\n Please enable it from admin UI and try again");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008a  */
    /* JADX WARN: Code duplicated, block: B:18:0x008e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0094  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
    public void callShowPreferenceCenterUI(r rVar, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        if (!d.v(new g(this.a).x())) {
            i.a(rVar, this.g, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED)), this);
            return;
        }
        if (h.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = h.a;
            boolean z2 = true;
            if (z) {
                if (a0.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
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
            if (!com.onetrust.otpublishers.headless.Internal.a.d((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3))) {
                i.a(rVar, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, false), this);
                return;
            }
        }
        OTLogger.a("OneTrust", 6, this.a.getString(f.w));
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        new e(this.a, "OT_SDK_APP_CONFIGURATION", 0).a();
    }

    @Keep
    public void clearOTSDKData() {
        d.F(this.a);
        reInitiateLocalVariable();
    }

    @Keep
    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || d.v(str)) {
            OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zI = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).i(str, this, null, false, this.e, this.f);
        reInitiateLocalVariable();
        return zI;
    }

    @Keep
    public void dismissUI(r rVar) {
        if (!isOTUIPresent(rVar)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "No OneTrust UI is present.");
            return;
        }
        try {
            if (d.l(rVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                i0 i0VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (i0VarO0 instanceof i0) {
                    i0VarO0.dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment fragmentO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (fragmentO0 instanceof e1) {
                    ((e1) fragmentO0).dismiss();
                }
                if (fragmentO0 instanceof com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0) {
                    ((com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.a0) fragmentO0).dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentO1 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentO1 instanceof b1) {
                    ((b1) fragmentO1).dismiss();
                }
                if (fragmentO1 instanceof com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x) {
                    ((com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.x) fragmentO1).dismiss();
                }
                if (fragmentO1 instanceof com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0) {
                    ((com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0) fragmentO1).dismiss();
                }
                if (fragmentO1 instanceof com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p) {
                    ((com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.p) fragmentO1).dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                v2 v2VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (v2VarO0 instanceof v2) {
                    v2VarO0.dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                s sVarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (sVarO0 instanceof s) {
                    sVarO0.dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                r1 r1VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (r1VarO0 instanceof r1) {
                    r1VarO0.dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                h1 h1VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (h1VarO0 instanceof h1) {
                    h1VarO0.dismiss();
                }
            }
            if (d.l(rVar, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                a2 a2VarO0 = rVar.getSupportFragmentManager().o0(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (a2VarO0 instanceof a2) {
                    a2VarO0.dismiss();
                }
            }
            m.t(rVar);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("Something went wrong while closing UI: "), 6, "UIUtils");
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0079  */
    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0096  */
    @Keep
    public void fetchBannerCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        if (!isSDKInitialized()) {
            Context context = this.a;
            com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(context);
            Intrinsics.checkNotNullParameter("", "environment");
            bVar.e(context, null, new com.onetrust.otpublishers.headless.cmp.api.h(bVar, "", oTCallback));
            return;
        }
        if (oTCallback != null) {
            Context context2 = this.a;
            Intrinsics.checkNotNullParameter(context2, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context2);
            boolean z = false;
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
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

    /* JADX WARN: Code duplicated, block: B:10:0x006b  */
    /* JADX WARN: Code duplicated, block: B:12:0x006f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0075  */
    /* JADX WARN: Code duplicated, block: B:16:0x0086  */
    /* JADX WARN: Code duplicated, block: B:17:0x0093  */
    @Keep
    public void fetchPreferencesCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        OTLogger.a("OneTrust", 3, "fetchPreferencesCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    hVar = null;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                hVar = null;
                aVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) >= 2 && !com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "PC data retrieved", JSONObjectInstrumentation.toString(jSONObject)));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(this.a);
            Intrinsics.checkNotNullParameter("", "environment");
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("PC", AnalyticsAttribute.TYPE_ATTRIBUTE);
            bVar.e(bVar.a, null, new l(bVar, "PC", this, oTCallback));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0070  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:16:0x0087  */
    /* JADX WARN: Code duplicated, block: B:17:0x0093  */
    @Keep
    public void fetchVendorsCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        OTLogger.a("OneTrust", 3, "fetchVendorsCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) == 3 && !d.v(string3)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Vendor data retrieved", string3));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(this.a);
            Intrinsics.checkNotNullParameter("", "environment");
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("VL", AnalyticsAttribute.TYPE_ATTRIBUTE);
            bVar.e(bVar.a, null, new l(bVar, "VL", this, oTCallback));
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        Context context = this.a;
        int i = (h.a ? new e(context, ".OT_CMP_DEFAULT_USER") : new e(context, "OTT_DEFAULT_USER")).b().getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a("AgeGateConsentHandler", 3, "Age Gate Consent status :" + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0065  */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    @Keep
    @Deprecated
    public JSONObject getBannerData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Banner Data: " + JSONObjectInstrumentation.toString(jSONObject));
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    @Keep
    @Deprecated
    public JSONObject getCommonData() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!d.v(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x011e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0122  */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:45:0x013b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0154  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d9 A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0103, please report this as an issue */
    @Keep
    public int getConsentStatusForGroupId(String str) {
        int i;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z2;
        e eVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        e eVar2;
        if (!h.a) {
            return new g(this.a).b(str);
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
        JSONObject jSONObject2 = new JSONObject();
        new JSONObject();
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP = dVar.p(string6);
                if (strP == null) {
                    strP = dVar.o();
                }
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP, context, 0));
            } else {
                i = 0;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = h.a;
            hVar = null;
            if (z) {
                if (z) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                } else {
                    if (h.a) {
                        z2 = false;
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!h.a && z3) {
                sharedPreferences = aVar;
            } else if (z3) {
                sharedPreferences = hVar;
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
        if (a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strP2 = dVar2.p(string8);
            if (strP2 == null) {
                strP2 = dVar2.o();
            }
            i2 = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP2, context, 0));
        } else {
            i2 = 0;
        }
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
        z = h.a;
        hVar = null;
        if (z) {
            if (h.a) {
                z2 = false;
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            z3 = true;
        }
        if (!h.a) {
            if (z3) {
                sharedPreferences = hVar;
            }
        } else if (z3) {
            sharedPreferences = hVar;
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
        r0 r0Var = this.b;
        return h.a ? r0Var.h.a(str) : r0Var.g.b(str, false);
    }

    @Keep
    public String getCurrentActiveProfile() {
        Context context = this.a;
        return (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @Keep
    @Deprecated
    public JSONObject getDomainGroupData() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!d.v(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    @Keep
    @Deprecated
    public JSONObject getDomainInfo() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_DOMAIN_DATA", "");
        if (!d.v(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    @Keep
    public OTGeolocationModel getLastDataDownloadedLocation() {
        return new com.onetrust.otpublishers.headless.Internal.Helper.a(this.a).a(2);
    }

    @Keep
    public OTGeolocationModel getLastUserConsentedLocation() {
        return new com.onetrust.otpublishers.headless.Internal.Helper.a(this.a).a(3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0228  */
    /* JADX WARN: Code duplicated, block: B:102:0x022c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0232  */
    /* JADX WARN: Code duplicated, block: B:106:0x0243  */
    /* JADX WARN: Code duplicated, block: B:107:0x024e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0297  */
    /* JADX WARN: Code duplicated, block: B:118:0x029b  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:13:0x005d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c3 A[PHI: r10
  0x01c3: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:82:0x01b3, B:84:0x01c0] A[DONT_GENERATE, DONT_INLINE]] */
    @Deprecated
    public JSONObject getLegacyBannerData() throws JSONException {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        e eVar2;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zOptBoolean;
        String strOptString = "";
        boolean z4 = true;
        boolean z5 = false;
        if (!h.a) {
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = h.a;
            if (z6) {
                if (a0.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z4 = false;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                    z4 = false;
                }
            }
            new e(context, "OTT_DEFAULT_USER");
            new e(context, ".OT_CMP_DEFAULT_USER");
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z7 = h.a;
            if (z7) {
                if (a0.a(Boolean.FALSE, (z7 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                } else {
                    if (h.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            if (h.a && z4) {
                sharedPreferences = aVar;
            } else if (z4) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OTT_BANNER_DATA", null);
            if (d.v(string3)) {
                return null;
            }
            return new JSONObject(string3);
        }
        Context context2 = this.a;
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z8 = h.a;
        if (z8) {
            if (a0.a(Boolean.FALSE, (z8 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string4);
                hVar2 = null;
            } else {
                if (h.a) {
                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    aVar2 = null;
                    hVar2 = null;
                    z = false;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z = true;
            } else {
                aVar2 = null;
                hVar2 = null;
                z = false;
            }
        }
        if (h.a && z) {
            sharedPreferences3 = aVar2;
        } else if (z) {
            sharedPreferences3 = hVar2;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences3, "getSharedPreferences(...)");
        String string5 = sharedPreferences3.getString("OT_CMP_BANNER_DATA", null);
        if (string5 != null && string5.length() > 1) {
            JSONObject jSONObject = new JSONObject(string5);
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
                    if (!d.v(strOptString3)) {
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
                        jSONObject2.put("BannerTitle", jSONObjectOptJSONObject6.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("description");
                    if (jSONObjectOptJSONObject7 != null) {
                        jSONObject2.put("AlertNoticeText", jSONObjectOptJSONObject7.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject5.optJSONObject("dpdTitle");
                    if (jSONObjectOptJSONObject8 != null) {
                        jSONObject2.put("BannerDPDTitle", jSONObjectOptJSONObject8.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject5.optJSONObject("dpdDescription");
                    if (jSONObjectOptJSONObject9 != null) {
                        jSONObject2.put("BannerDPDDescription", jSONObjectOptJSONObject9.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT));
                    }
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObjectOptJSONObject10 != null) {
                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    if (jSONObjectOptJSONObject11 != null) {
                        String strOptString4 = jSONObjectOptJSONObject11.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                        if (d.v(strOptString4)) {
                            zOptBoolean = false;
                            z2 = false;
                        } else {
                            zOptBoolean = jSONObjectOptJSONObject11.optBoolean("showAsLink", false);
                            z2 = true;
                        }
                        jSONObject2.put("AlertMoreInfoText", strOptString4);
                    } else {
                        zOptBoolean = false;
                        z2 = false;
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL);
                    if (jSONObjectOptJSONObject12 != null) {
                        String strOptString5 = jSONObjectOptJSONObject12.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        z3 = !d.v(strOptString5);
                        jSONObject2.put("AlertAllowCookiesText", strOptString5);
                    } else {
                        z3 = false;
                    }
                    JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL);
                    if (jSONObjectOptJSONObject13 != null) {
                        strOptString = jSONObjectOptJSONObject13.optString(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        z4 = d.v(strOptString) ? false : true;
                    }
                    jSONObject2.put("BannerRejectAllButtonText", strOptString);
                    z5 = zOptBoolean;
                } else {
                    z2 = false;
                    z3 = false;
                    z4 = false;
                }
                jSONObject2.put("BannerSettingsButtonDisplayLink", z5);
                jSONObject2.put("ShowBannerCookieSettings", z2);
                jSONObject2.put("ShowBannerAcceptButton", z3);
                jSONObject2.put("BannerShowRejectAllButton", z4);
                return jSONObject2;
            }
        }
        return null;
    }

    @Deprecated
    public JSONObject getLegacyPreferenceCenterData() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_PC_DATA", null);
        if (d.v(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0056  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0060  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0124  */
    @Keep
    public OTCache getOTCache() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        Context context = this.a;
        OTCache.OTCacheBuilder oTCacheBuilderNewInstance = OTCache.OTCacheBuilder.newInstance();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = h.a;
        boolean z2 = true;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = u.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP = dVar.p(string2);
                if (strP == null) {
                    strP = dVar.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP, context, 0));
            } else {
                i = 0;
            }
            if (!h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
            oTCacheBuilderNewInstance.setDataSubjectIdentifier(string3 != null ? string3 : "");
            return oTCacheBuilderNewInstance.build();
        }
        i = 0;
        if (a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strP2 = dVar2.p(string4);
            if (strP2 == null) {
                strP2 = dVar2.o();
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP2, context, 0));
        }
        if (!h.a) {
            if (z2) {
                sharedPreferences = hVar;
            }
        } else if (z2) {
            sharedPreferences = hVar;
        }
        String string5 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        oTCacheBuilderNewInstance.setDataSubjectIdentifier(string5 != null ? string5 : "");
        return oTCacheBuilderNewInstance.build();
    }

    /* JADX WARN: Code duplicated, block: B:128:0x030a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x030c  */
    /* JADX WARN: Code duplicated, block: B:130:0x030e  */
    /* JADX WARN: Code duplicated, block: B:133:0x031e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0324  */
    /* JADX WARN: Code duplicated, block: B:141:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5 A[Catch: JSONException -> 0x006c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0104 A[Catch: JSONException -> 0x006c, TRY_ENTER, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0111 A[Catch: JSONException -> 0x006c, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x011d A[Catch: JSONException -> 0x006c, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:63:0x014b A[Catch: JSONException -> 0x006c, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0179  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0 A[Catch: JSONException -> 0x006c, TRY_LEAVE, TryCatch #1 {JSONException -> 0x006c, blocks: (B:18:0x005a, B:21:0x0064, B:25:0x0076, B:27:0x008a, B:38:0x00de, B:44:0x00e9, B:46:0x00f5, B:49:0x0104, B:72:0x017a, B:76:0x01a5, B:77:0x01d0, B:50:0x0111, B:51:0x0117, B:53:0x011d, B:55:0x012b, B:57:0x0131, B:58:0x0138, B:61:0x0145, B:63:0x014b, B:65:0x0159, B:67:0x015f, B:68:0x0166, B:69:0x0169, B:70:0x016c, B:30:0x00aa, B:32:0x00ae, B:34:0x00bb, B:36:0x00cf, B:33:0x00b5, B:24:0x006f), top: B:139:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0245  */
    /* JADX WARN: Code duplicated, block: B:93:0x0249  */
    /* JADX WARN: Code duplicated, block: B:94:0x0250  */
    /* JADX WARN: Code duplicated, block: B:97:0x0262  */
    /* JADX WARN: Code duplicated, block: B:98:0x026d  */
    @Keep
    public String getOTConsentJSForWebView() {
        int i;
        e eVar;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        int i3;
        SharedPreferences sharedPreferences;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        boolean z;
        String string;
        String strReplace;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i4;
        JSONObject jSONObject3;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        int i5;
        JSONObject jSONObject4;
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Helper.s sVar = new com.onetrust.otpublishers.headless.Internal.Helper.s(context);
        String str2 = "WebviewConsentHelper";
        if (!h.a) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                    i = 0;
                    hVar = null;
                } else {
                    if (h.a) {
                        i = 0;
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i = 0;
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        i2 = i;
                        aVar = null;
                        hVar = null;
                    }
                }
                i2 = 1;
            } else {
                if (h.a) {
                    i = 0;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    i2 = 1;
                } else {
                    i2 = i;
                    aVar = null;
                    hVar = null;
                }
            }
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
            boolean z3 = h.a;
            if (z3) {
                if (a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = u.a("activeprofileId = ", string3, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP = dVar.p(string3);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences3, n0.a(sbA, strP, context, 0));
                } else {
                    i3 = 0;
                }
                if (!h.a && i2 != 0) {
                    sharedPreferences = aVar;
                } else if (i2 != 0) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences2;
                }
                if (!"0".equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0"))) {
                    return sVar.b(true);
                }
                OTLogger.a("WebviewConsentHelper", 3, "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
                return sVar.b(false);
            }
            sharedPreferences2 = sharedPreferences2;
            i3 = i;
            if (a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", i3) : new e(context, "OTT_DEFAULT_USER", i3)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP2 = dVar2.p(string4);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences3, n0.a(sb, strP2, context, 0));
            }
            if (!h.a) {
                if (i2 != 0) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences2;
                }
            } else if (i2 != 0) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences2;
            }
            if (!"0".equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0"))) {
                return sVar.b(true);
            }
            OTLogger.a("WebviewConsentHelper", 3, "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
            return sVar.b(false);
        }
        boolean z4 = h.o(context) != 0;
        JSONObject jSONObject5 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        boolean z5 = z4;
        try {
            JSONArray jSONArray = new JSONArray();
            if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArray) || h.a) {
                str = "WebviewConsentHelper";
                try {
                    SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z6 = h.a;
                    if (z6) {
                        if (b.b((z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string5 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string5);
                            hVar2 = null;
                        }
                        z = true;
                        if (!h.a && z) {
                            sharedPreferences4 = aVar2;
                        } else if (z) {
                            sharedPreferences4 = hVar2;
                        }
                        string = sharedPreferences4.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                        if (d.v(string)) {
                            strReplace = "";
                        } else {
                            jSONObject = new JSONObject(string);
                            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                                strReplace = com.onetrust.otpublishers.headless.Internal.Helper.s.e(jSONObject).replace("{", "").replace("}", "");
                            } else {
                                jSONObject2 = new JSONObject();
                                for (i4 = 0; i4 < jSONArray.length(); i4++) {
                                    jSONObject3 = jSONArray.getJSONObject(i4);
                                    strOptString = jSONObject3.optString("groupId");
                                    if (!jSONObject3.optBoolean("isIabPurpose") && jSONObject.has(strOptString)) {
                                        jSONObject2.put(strOptString, jSONObject.getInt(strOptString));
                                    }
                                    jSONArrayOptJSONArray = jSONObject3.optJSONArray("children");
                                    if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                                        for (i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                                            jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i5);
                                            String strOptString2 = jSONObject4.optString("groupId");
                                            if (jSONObject4.optBoolean("isIabPurpose") && jSONObject.has(strOptString2)) {
                                                jSONObject2.put(strOptString2, jSONObject.getInt(strOptString2));
                                            }
                                        }
                                    }
                                }
                                strReplace = JSONObjectInstrumentation.toString(jSONObject2).replace("{", "").replace("}", "");
                            }
                        }
                        jSONObject5.put("groups", strReplace.replace("\"", ""));
                        jSONObject5.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                        jSONObject5.put("gppString", defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, ""));
                        if (z5) {
                            com.onetrust.otpublishers.headless.Internal.Helper.s sVar2 = sVar;
                            jSONObject5.put("consentedDate", d.c(h.o(sVar2.a), false, TimeZone.getTimeZone("GMT")));
                            jSONObject5.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject5.put("tcString", d.r(sVar2.a));
                        } else {
                            jSONObject5.put("consentedDate", "");
                            jSONObject5.put("addtlString", "");
                            jSONObject5.put("tcString", "");
                        }
                        str2 = str;
                    } else {
                        sVar = sVar;
                    }
                    if (b.b((h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z = true;
                    } else {
                        aVar2 = null;
                        hVar2 = null;
                        z = false;
                    }
                    if (!h.a) {
                        if (z) {
                            sharedPreferences4 = hVar2;
                        }
                    } else if (z) {
                        sharedPreferences4 = hVar2;
                    }
                    string = sharedPreferences4.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                    if (d.v(string)) {
                        jSONObject = new JSONObject(string);
                        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                            strReplace = com.onetrust.otpublishers.headless.Internal.Helper.s.e(jSONObject).replace("{", "").replace("}", "");
                        } else {
                            jSONObject2 = new JSONObject();
                            while (i4 < jSONArray.length()) {
                                jSONObject3 = jSONArray.getJSONObject(i4);
                                strOptString = jSONObject3.optString("groupId");
                                if (!jSONObject3.optBoolean("isIabPurpose")) {
                                    jSONObject2.put(strOptString, jSONObject.getInt(strOptString));
                                }
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("children");
                                if (!com.onetrust.otpublishers.headless.Internal.a.c(jSONArrayOptJSONArray)) {
                                    while (i5 < jSONArrayOptJSONArray.length()) {
                                        jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i5);
                                        String strOptString3 = jSONObject4.optString("groupId");
                                        if (jSONObject4.optBoolean("isIabPurpose")) {
                                        }
                                    }
                                }
                            }
                            strReplace = JSONObjectInstrumentation.toString(jSONObject2).replace("{", "").replace("}", "");
                        }
                    } else {
                        strReplace = "";
                    }
                    jSONObject5.put("groups", strReplace.replace("\"", ""));
                    jSONObject5.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                    jSONObject5.put("gppString", defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, ""));
                    if (z5) {
                        com.onetrust.otpublishers.headless.Internal.Helper.s sVar3 = sVar;
                        jSONObject5.put("consentedDate", d.c(h.o(sVar3.a), false, TimeZone.getTimeZone("GMT")));
                        jSONObject5.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                        jSONObject5.put("tcString", d.r(sVar3.a));
                    } else {
                        jSONObject5.put("consentedDate", "");
                        jSONObject5.put("addtlString", "");
                        jSONObject5.put("tcString", "");
                    }
                    str2 = str;
                } catch (JSONException e) {
                    e = e;
                    str2 = str;
                    b0.a(e, new StringBuilder("Error on constructing webviewConsentObject. Error msg = "), 6, str2);
                }
            } else {
                OTLogger.a("WebviewConsentHelper", 5, "Consent for WebView: No app data found, returning empty JSON.");
            }
        } catch (JSONException e2) {
            e = e2;
            str = "WebviewConsentHelper";
        }
        String str3 = "var OTExternalConsent = " + JSONObjectInstrumentation.toString(jSONObject5);
        w.a("ConsentForWebView :", 3, str3, str2);
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x0300  */
    /* JADX WARN: Code duplicated, block: B:114:0x0307  */
    /* JADX WARN: Code duplicated, block: B:117:0x0319  */
    /* JADX WARN: Code duplicated, block: B:118:0x0325  */
    /* JADX WARN: Code duplicated, block: B:121:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0330 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0332  */
    /* JADX WARN: Code duplicated, block: B:127:0x0341  */
    /* JADX WARN: Code duplicated, block: B:128:0x0344  */
    /* JADX WARN: Code duplicated, block: B:12:0x0080  */
    /* JADX WARN: Code duplicated, block: B:131:0x034e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0362  */
    /* JADX WARN: Code duplicated, block: B:136:0x0368  */
    /* JADX WARN: Code duplicated, block: B:139:0x0379  */
    /* JADX WARN: Code duplicated, block: B:141:0x039a  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:144:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:14:0x0084  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x03da  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:159:0x0407  */
    /* JADX WARN: Code duplicated, block: B:15:0x008a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0416  */
    /* JADX WARN: Code duplicated, block: B:162:0x041a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0423  */
    /* JADX WARN: Code duplicated, block: B:166:0x0429  */
    /* JADX WARN: Code duplicated, block: B:169:0x043a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0452  */
    /* JADX WARN: Code duplicated, block: B:176:0x0464 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x0469 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x046b  */
    /* JADX WARN: Code duplicated, block: B:180:0x046d  */
    /* JADX WARN: Code duplicated, block: B:183:0x047b A[Catch: JSONException -> 0x0481, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0481, blocks: (B:174:0x0460, B:181:0x046f, B:183:0x047b), top: B:228:0x0460 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x048d  */
    /* JADX WARN: Code duplicated, block: B:18:0x009c  */
    /* JADX WARN: Code duplicated, block: B:190:0x049d  */
    /* JADX WARN: Code duplicated, block: B:195:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:197:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:201:0x04cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:203:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:208:0x0502  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:210:0x0506  */
    /* JADX WARN: Code duplicated, block: B:211:0x050d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0520  */
    /* JADX WARN: Code duplicated, block: B:215:0x052b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0532 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x0536 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0538  */
    /* JADX WARN: Code duplicated, block: B:224:0x0542  */
    /* JADX WARN: Code duplicated, block: B:230:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x0202  */
    /* JADX WARN: Code duplicated, block: B:69:0x021c  */
    /* JADX WARN: Code duplicated, block: B:71:0x022b  */
    /* JADX WARN: Code duplicated, block: B:72:0x022f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0238  */
    /* JADX WARN: Code duplicated, block: B:76:0x023e  */
    /* JADX WARN: Code duplicated, block: B:79:0x024f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:86:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0280  */
    /* JADX WARN: Code duplicated, block: B:90:0x0283  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a8  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x02dc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x0379, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:206:0x04e5, please report this as an issue */
    @Keep
    public OTGoogleConsentModeData getOTGoogleConsentModeData() throws JSONException {
        String str;
        int i;
        e eVar;
        int i2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        SharedPreferences sharedPreferences;
        boolean z;
        int i3;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        SharedPreferences sharedPreferences2;
        String string;
        String str2;
        JSONObject jSONObject;
        SharedPreferences sharedPreferences3;
        boolean z2;
        String str3;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z3;
        String string2;
        long j;
        OTGoogleConsentType consentType;
        SharedPreferences sharedPreferences4;
        boolean z4;
        OTGoogleConsentModeData oTGoogleConsentModeData;
        int i4;
        e eVar4;
        int i5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3;
        SharedPreferences sharedPreferences5;
        boolean z5;
        int i6;
        e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        OTGoogleConsentModeData oTGoogleConsentModeData2;
        SharedPreferences sharedPreferences6;
        boolean z6;
        boolean z7;
        e eVar6;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4;
        String string3;
        e eVar7;
        SharedPreferences sharedPreferences7;
        String string4;
        e eVar8;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strP3;
        e eVar9;
        e eVar10;
        e eVar11;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strP4;
        e eVar12;
        boolean z9;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5;
        String str4 = "adPersonalization";
        if (h.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            oTGoogleConsentModeData2 = new OTGoogleConsentModeData(null, null, 3, null);
            SharedPreferences sharedPreferences8 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z10 = h.a;
            if (z10) {
                if (a0.a(Boolean.FALSE, (z10 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences8, string5);
                    hVar5 = null;
                    z9 = true;
                } else {
                    if (h.a) {
                        eVar12 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar12 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z9 = true;
                    } else {
                        z9 = false;
                        hVar5 = null;
                    }
                    aVar5 = null;
                }
            } else {
                if (h.a) {
                    eVar12 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar12 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar12.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z9 = true;
                } else {
                    z9 = false;
                    hVar5 = null;
                }
                aVar5 = null;
            }
            if (h.a && z9) {
                sharedPreferences8 = aVar5;
            } else if (z9) {
                sharedPreferences8 = hVar5;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences8, "getSharedPreferences(...)");
            String string6 = sharedPreferences8.getString("OT_CMP_GCM_DATA", "");
            if (string6 != null && string6.length() != 0) {
                JSONObject jSONObject4 = new JSONObject(string6);
                oTGoogleConsentModeData2.setSdkStatus(jSONObject4.optBoolean("userConsented") ? OTSDKStatus.CONSENT_GIVEN : OTSDKStatus.NOT_CONSENTED);
                JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("gcmConsents");
                if (jSONObjectOptJSONObject != null) {
                    oTGoogleConsentModeData2.getConsentType().setAdStorage(com.onetrust.otpublishers.headless.gcm.a.b("adStorage", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setAdUserData(com.onetrust.otpublishers.headless.gcm.a.b("adUserData", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.b("adPersonalization", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.b("functionalityStorage", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.b("personalizationStorage", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.b("securityStorage", jSONObjectOptJSONObject));
                    oTGoogleConsentModeData2.getConsentType().setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.b("analyticsStorage", jSONObjectOptJSONObject));
                }
            }
            str2 = "OneTrust";
        } else {
            Context context2 = this.a;
            Intrinsics.checkNotNullParameter(context2, "context");
            OTGoogleConsentModeData oTGoogleConsentModeData3 = new OTGoogleConsentModeData(null, null, 3, null);
            SharedPreferences sharedPreferences9 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z11 = h.a;
            try {
                if (z11) {
                    if (a0.a(Boolean.FALSE, (z11 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "adStorage";
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences9, string7);
                        hVar = null;
                        i = 0;
                    }
                    i2 = 1;
                    sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
                    z = h.a;
                    if (z) {
                        if (z) {
                            eVar11 = new e(context2, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar11 = new e(context2, "OTT_DEFAULT_USER", i);
                        }
                        if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            aVar = aVar;
                            StringBuilder sbA = u.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP4 = dVar4.p(string8);
                            if (strP4 == null) {
                                strP4 = dVar4.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, n0.a(sbA, strP4, context2, 0));
                        } else {
                            i3 = 0;
                        }
                        if (!h.a && i2 != 0) {
                            sharedPreferences2 = aVar;
                        } else if (i2 != 0) {
                            sharedPreferences2 = hVar;
                        } else {
                            sharedPreferences2 = sharedPreferences9;
                        }
                        string = sharedPreferences2.getString("OTT_DOMAIN_DATA", "");
                        if (d.v(string)) {
                            str2 = "OneTrust";
                        } else {
                            try {
                                jSONObject = new JSONObject(string);
                                str2 = "OneTrust";
                            } catch (JSONException e) {
                                str2 = "OneTrust";
                                b0.a(e, new StringBuilder("error while returning domain data, err: "), 6, str2);
                                jSONObject = new JSONObject();
                            }
                            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                                oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                            }
                            sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z2 = h.a;
                            if (z2) {
                                if (z2) {
                                    eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                    str3 = "adUserData";
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string9);
                                    hVar2 = null;
                                } else {
                                    str3 = "adUserData";
                                    if (h.a) {
                                        eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar2 = null;
                                    } else {
                                        hVar2 = null;
                                        aVar2 = null;
                                        z3 = false;
                                    }
                                }
                                z3 = true;
                            } else {
                                str3 = "adUserData";
                                if (h.a) {
                                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                    z3 = true;
                                } else {
                                    hVar2 = null;
                                    aVar2 = null;
                                    z3 = false;
                                }
                            }
                            if (!h.a && z3) {
                                sharedPreferences3 = aVar2;
                            } else if (z3) {
                                sharedPreferences3 = hVar2;
                            }
                            string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                            if (d.v(string2)) {
                                j = 0;
                            } else {
                                j = Long.parseLong(string2);
                            }
                            if (j != 0) {
                                oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                            }
                            consentType = oTGoogleConsentModeData3.getConsentType();
                            sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z4 = h.a;
                            if (z4) {
                                if (z4) {
                                    eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string10);
                                    i4 = 0;
                                    hVar3 = null;
                                } else {
                                    oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                    if (h.a) {
                                        i4 = 0;
                                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        i4 = 0;
                                        eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar3 = null;
                                    } else {
                                        i5 = i4;
                                        aVar3 = null;
                                        hVar3 = null;
                                    }
                                }
                                i5 = 1;
                            } else {
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                if (h.a) {
                                    i4 = 0;
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                    i5 = 1;
                                } else {
                                    i5 = i4;
                                    aVar3 = null;
                                    hVar3 = null;
                                }
                            }
                            sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                            z5 = h.a;
                            if (z5) {
                                if (z5) {
                                    eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                                } else {
                                    eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                                }
                                if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    aVar3 = aVar3;
                                    StringBuilder sbA2 = u.a("activeprofileId = ", string11, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strP3 = dVar3.p(string11);
                                    if (strP3 == null) {
                                        strP3 = dVar3.o();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA2, strP3, context2, 0));
                                } else {
                                    i6 = 0;
                                }
                                if (!h.a && i5 != 0) {
                                    sharedPreferences7 = aVar3;
                                } else if (i5 != 0) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                                string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                                if (d.v(string4)) {
                                    jSONObject2 = new JSONObject();
                                } else {
                                    jSONObject2 = new JSONObject(string4);
                                }
                                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                                if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2) && jSONObject2.has("gcmData")) {
                                    JSONObject jSONObject5 = jSONObject2.getJSONObject("gcmData");
                                    if (jSONObject5.has("categoryIds")) {
                                        jSONObject3 = jSONObject5.getJSONObject("categoryIds");
                                    } else {
                                        jSONObject3 = null;
                                    }
                                } else {
                                    jSONObject3 = null;
                                }
                                if (jSONObject3 != null && com.onetrust.otpublishers.headless.gcm.a.d(context2)) {
                                    sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                    z6 = h.a;
                                    if (z6) {
                                        if (z6) {
                                            eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            String string12 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string12);
                                            hVar4 = null;
                                        } else {
                                            if (h.a) {
                                                z7 = false;
                                                eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                z7 = false;
                                                eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar4 = null;
                                            } else {
                                                z8 = z7;
                                                aVar4 = null;
                                                hVar4 = null;
                                            }
                                        }
                                        z8 = true;
                                    } else {
                                        if (h.a) {
                                            z7 = false;
                                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z7 = false;
                                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar4 = null;
                                            z8 = true;
                                        } else {
                                            z8 = z7;
                                            aVar4 = null;
                                            hVar4 = null;
                                        }
                                    }
                                    if (!h.a && z8) {
                                        sharedPreferences6 = aVar4;
                                    } else if (z8) {
                                        sharedPreferences6 = hVar4;
                                    }
                                    string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                                    if (string3 != null) {
                                        consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                        consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                        consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                        consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                        consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                        consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                        consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                                    }
                                }
                                oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                            } else {
                                sharedPreferences4 = sharedPreferences4;
                                i6 = i4;
                            }
                            if (h.a) {
                                eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                            } else {
                                eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                            }
                            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string13 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP2 = dVar2.p(string13);
                                if (strP2 == null) {
                                    strP2 = dVar2.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb, strP2, context2, 0));
                            }
                            if (!h.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (d.v(string4)) {
                                jSONObject2 = new JSONObject(string4);
                            } else {
                                jSONObject2 = new JSONObject();
                            }
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                                jSONObject3 = null;
                            } else {
                                jSONObject3 = null;
                            }
                            if (jSONObject3 != null) {
                                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z6 = h.a;
                                if (z6) {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                        z8 = true;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                } else {
                                    if (z6) {
                                        eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string14 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string14);
                                        hVar4 = null;
                                    } else {
                                        if (h.a) {
                                            z7 = false;
                                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z7 = false;
                                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar4 = null;
                                        } else {
                                            z8 = z7;
                                            aVar4 = null;
                                            hVar4 = null;
                                        }
                                    }
                                    z8 = true;
                                }
                                if (!h.a) {
                                    if (z8) {
                                        sharedPreferences6 = hVar4;
                                    }
                                } else if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                                string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                                if (string3 != null) {
                                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                                }
                            }
                            oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                        }
                        jSONObject = new JSONObject();
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                        }
                        sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = h.a;
                        if (z2) {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z3 = true;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        } else {
                            if (z2) {
                                eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string15 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = "adUserData";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string15);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string15);
                                hVar2 = null;
                            } else {
                                str3 = "adUserData";
                                if (h.a) {
                                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    hVar2 = null;
                                    aVar2 = null;
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                        if (!h.a) {
                            if (z3) {
                                sharedPreferences3 = hVar2;
                            }
                        } else if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                        string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (d.v(string2)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string2);
                        }
                        if (j != 0) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                        }
                        consentType = oTGoogleConsentModeData3.getConsentType();
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = h.a;
                        if (z4) {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        } else {
                            if (z4) {
                                eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string16 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string16);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string16);
                                i4 = 0;
                                hVar3 = null;
                            } else {
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                if (h.a) {
                                    i4 = 0;
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    i5 = i4;
                                    aVar3 = null;
                                    hVar3 = null;
                                }
                            }
                            i5 = 1;
                        }
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                        z5 = h.a;
                        if (z5) {
                            if (z5) {
                                eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string17 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                aVar3 = aVar3;
                                StringBuilder sbA3 = u.a("activeprofileId = ", string17, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP3 = dVar3.p(string17);
                                if (strP3 == null) {
                                    strP3 = dVar3.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA3, strP3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!h.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (d.v(string4)) {
                                jSONObject2 = new JSONObject(string4);
                            } else {
                                jSONObject2 = new JSONObject();
                            }
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                                jSONObject3 = null;
                            } else {
                                jSONObject3 = null;
                            }
                            if (jSONObject3 != null) {
                                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z6 = h.a;
                                if (z6) {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                        z8 = true;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                } else {
                                    if (z6) {
                                        eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string18 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string18);
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string18);
                                        hVar4 = null;
                                    } else {
                                        if (h.a) {
                                            z7 = false;
                                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z7 = false;
                                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar4 = null;
                                        } else {
                                            z8 = z7;
                                            aVar4 = null;
                                            hVar4 = null;
                                        }
                                    }
                                    z8 = true;
                                }
                                if (!h.a) {
                                    if (z8) {
                                        sharedPreferences6 = hVar4;
                                    }
                                } else if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                                string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                                if (string3 != null) {
                                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                                }
                            }
                            oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                            i6 = i4;
                        }
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string19 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP2 = dVar2.p(string19);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb2, strP2, context2, 0));
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string110 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string110);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string110);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        hVar = hVar;
                        i3 = i;
                    }
                    if (h.a) {
                        eVar2 = new e(context2, ".OT_CMP_DEFAULT_USER", i3);
                    } else {
                        eVar2 = new e(context2, "OTT_DEFAULT_USER", i3);
                    }
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string20 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP = dVar.p(string20);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, n0.a(sb3, strP, context2, 0));
                    }
                    if (!h.a) {
                        if (i2 != 0) {
                            sharedPreferences2 = hVar;
                        } else {
                            sharedPreferences2 = sharedPreferences9;
                        }
                    } else if (i2 != 0) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences9;
                    }
                    string = sharedPreferences2.getString("OTT_DOMAIN_DATA", "");
                    if (d.v(string)) {
                        jSONObject = new JSONObject(string);
                        str2 = "OneTrust";
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                        }
                        sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = h.a;
                        if (z2) {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z3 = true;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        } else {
                            if (z2) {
                                eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = "adUserData";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string111);
                                hVar2 = null;
                            } else {
                                str3 = "adUserData";
                                if (h.a) {
                                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    hVar2 = null;
                                    aVar2 = null;
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                        if (!h.a) {
                            if (z3) {
                                sharedPreferences3 = hVar2;
                            }
                        } else if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                        string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (d.v(string2)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string2);
                        }
                        if (j != 0) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                        }
                        consentType = oTGoogleConsentModeData3.getConsentType();
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = h.a;
                        if (z4) {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        } else {
                            if (z4) {
                                eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string112 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string112);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string112);
                                i4 = 0;
                                hVar3 = null;
                            } else {
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                if (h.a) {
                                    i4 = 0;
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    i5 = i4;
                                    aVar3 = null;
                                    hVar3 = null;
                                }
                            }
                            i5 = 1;
                        }
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                        z5 = h.a;
                        if (z5) {
                            if (z5) {
                                eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string113 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                aVar3 = aVar3;
                                StringBuilder sbA4 = u.a("activeprofileId = ", string113, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP3 = dVar3.p(string113);
                                if (strP3 == null) {
                                    strP3 = dVar3.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA4, strP3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!h.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (d.v(string4)) {
                                jSONObject2 = new JSONObject(string4);
                            } else {
                                jSONObject2 = new JSONObject();
                            }
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                                jSONObject3 = null;
                            } else {
                                jSONObject3 = null;
                            }
                            if (jSONObject3 != null) {
                                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z6 = h.a;
                                if (z6) {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                        z8 = true;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                } else {
                                    if (z6) {
                                        eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string114 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string114);
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string114);
                                        hVar4 = null;
                                    } else {
                                        if (h.a) {
                                            z7 = false;
                                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z7 = false;
                                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar4 = null;
                                        } else {
                                            z8 = z7;
                                            aVar4 = null;
                                            hVar4 = null;
                                        }
                                    }
                                    z8 = true;
                                }
                                if (!h.a) {
                                    if (z8) {
                                        sharedPreferences6 = hVar4;
                                    }
                                } else if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                                string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                                if (string3 != null) {
                                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                                }
                            }
                            oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                            i6 = i4;
                        }
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP2 = dVar2.p(string115);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb4, strP2, context2, 0));
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string116 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string116);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string116);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        str2 = "OneTrust";
                    }
                    jSONObject = new JSONObject();
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                    }
                    sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z2 = h.a;
                    if (z2) {
                        str3 = "adUserData";
                        if (h.a) {
                            eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            hVar2 = null;
                            aVar2 = null;
                            z3 = false;
                        }
                    } else {
                        if (z2) {
                            eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string117 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "adUserData";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string117);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string117);
                            hVar2 = null;
                        } else {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!h.a) {
                        if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                    } else if (z3) {
                        sharedPreferences3 = hVar2;
                    }
                    string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                    if (d.v(string2)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string2);
                    }
                    if (j != 0) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                    }
                    consentType = oTGoogleConsentModeData3.getConsentType();
                    sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = h.a;
                    if (z4) {
                        oTGoogleConsentModeData = oTGoogleConsentModeData3;
                        if (h.a) {
                            i4 = 0;
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i4 = 0;
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i5 = 1;
                        } else {
                            i5 = i4;
                            aVar3 = null;
                            hVar3 = null;
                        }
                    } else {
                        if (z4) {
                            eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string118 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string118);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string118);
                            i4 = 0;
                            hVar3 = null;
                        } else {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        i5 = 1;
                    }
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                    z5 = h.a;
                    if (z5) {
                        if (z5) {
                            eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                        } else {
                            eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string119 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            aVar3 = aVar3;
                            StringBuilder sbA5 = u.a("activeprofileId = ", string119, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP3 = dVar3.p(string119);
                            if (strP3 == null) {
                                strP3 = dVar3.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA5, strP3, context2, 0));
                        } else {
                            i6 = 0;
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string1110 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1110);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1110);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                        i6 = i4;
                    }
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string1111 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP2 = dVar2.p(string1111);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb5, strP2, context2, 0));
                    }
                    if (!h.a) {
                        if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                    string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                    if (d.v(string4)) {
                        jSONObject2 = new JSONObject(string4);
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z6 = h.a;
                        if (z6) {
                            if (h.a) {
                                z7 = false;
                                eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1112 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1112);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1112);
                                hVar4 = null;
                            } else {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!h.a) {
                            if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences6 = hVar4;
                        }
                        string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                } else {
                    str4 = "adPersonalization";
                }
                if (z) {
                    if (z) {
                        eVar11 = new e(context2, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar11 = new e(context2, "OTT_DEFAULT_USER", i);
                    }
                    if (a0.a(Boolean.FALSE, eVar11.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string21 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        aVar = aVar;
                        StringBuilder sbA6 = u.a("activeprofileId = ", string21, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP4 = dVar4.p(string21);
                        if (strP4 == null) {
                            strP4 = dVar4.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, n0.a(sbA6, strP4, context2, 0));
                    } else {
                        i3 = 0;
                    }
                    if (!h.a) {
                        if (i2 != 0) {
                            sharedPreferences2 = hVar;
                        } else {
                            sharedPreferences2 = sharedPreferences9;
                        }
                    } else if (i2 != 0) {
                        sharedPreferences2 = hVar;
                    } else {
                        sharedPreferences2 = sharedPreferences9;
                    }
                    string = sharedPreferences2.getString("OTT_DOMAIN_DATA", "");
                    if (d.v(string)) {
                        jSONObject = new JSONObject(string);
                        str2 = "OneTrust";
                        if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                        }
                        sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z2 = h.a;
                        if (z2) {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                                z3 = true;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        } else {
                            if (z2) {
                                eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str3 = "adUserData";
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1113);
                                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string1113);
                                hVar2 = null;
                            } else {
                                str3 = "adUserData";
                                if (h.a) {
                                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar2 = null;
                                } else {
                                    hVar2 = null;
                                    aVar2 = null;
                                    z3 = false;
                                }
                            }
                            z3 = true;
                        }
                        if (!h.a) {
                            if (z3) {
                                sharedPreferences3 = hVar2;
                            }
                        } else if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                        string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                        if (d.v(string2)) {
                            j = 0;
                        } else {
                            j = Long.parseLong(string2);
                        }
                        if (j != 0) {
                            oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                        }
                        consentType = oTGoogleConsentModeData3.getConsentType();
                        sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z4 = h.a;
                        if (z4) {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                                i5 = 1;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        } else {
                            if (z4) {
                                eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1114 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string1114);
                                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string1114);
                                i4 = 0;
                                hVar3 = null;
                            } else {
                                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                                if (h.a) {
                                    i4 = 0;
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    i4 = 0;
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar3 = null;
                                } else {
                                    i5 = i4;
                                    aVar3 = null;
                                    hVar3 = null;
                                }
                            }
                            i5 = 1;
                        }
                        sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                        z5 = h.a;
                        if (z5) {
                            if (z5) {
                                eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                            } else {
                                eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                            }
                            if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string1115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                aVar3 = aVar3;
                                StringBuilder sbA7 = u.a("activeprofileId = ", string1115, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                strP3 = dVar3.p(string1115);
                                if (strP3 == null) {
                                    strP3 = dVar3.o();
                                }
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA7, strP3, context2, 0));
                            } else {
                                i6 = 0;
                            }
                            if (!h.a) {
                                if (i5 != 0) {
                                    sharedPreferences7 = hVar3;
                                } else {
                                    sharedPreferences7 = sharedPreferences4;
                                }
                            } else if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                            string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                            if (d.v(string4)) {
                                jSONObject2 = new JSONObject(string4);
                            } else {
                                jSONObject2 = new JSONObject();
                            }
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                                jSONObject3 = null;
                            } else {
                                jSONObject3 = null;
                            }
                            if (jSONObject3 != null) {
                                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                z6 = h.a;
                                if (z6) {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                        z8 = true;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                } else {
                                    if (z6) {
                                        eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string1116 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string1116);
                                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1116);
                                        hVar4 = null;
                                    } else {
                                        if (h.a) {
                                            z7 = false;
                                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                        } else {
                                            z7 = false;
                                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                        }
                                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                            aVar4 = null;
                                        } else {
                                            z8 = z7;
                                            aVar4 = null;
                                            hVar4 = null;
                                        }
                                    }
                                    z8 = true;
                                }
                                if (!h.a) {
                                    if (z8) {
                                        sharedPreferences6 = hVar4;
                                    }
                                } else if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                                string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                                if (string3 != null) {
                                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                                }
                            }
                            oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                        } else {
                            sharedPreferences4 = sharedPreferences4;
                            i6 = i4;
                        }
                        if (h.a) {
                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                        } else {
                            eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                        }
                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1117 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb6 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP2 = dVar2.p(string1117);
                            if (strP2 == null) {
                                strP2 = dVar2.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb6, strP2, context2, 0));
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string1118 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string1118);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string1118);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        str2 = "OneTrust";
                    }
                    jSONObject = new JSONObject();
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                    }
                    sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z2 = h.a;
                    if (z2) {
                        str3 = "adUserData";
                        if (h.a) {
                            eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            hVar2 = null;
                            aVar2 = null;
                            z3 = false;
                        }
                    } else {
                        if (z2) {
                            eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string1119 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "adUserData";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string1119);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string1119);
                            hVar2 = null;
                        } else {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!h.a) {
                        if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                    } else if (z3) {
                        sharedPreferences3 = hVar2;
                    }
                    string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                    if (d.v(string2)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string2);
                    }
                    if (j != 0) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                    }
                    consentType = oTGoogleConsentModeData3.getConsentType();
                    sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = h.a;
                    if (z4) {
                        oTGoogleConsentModeData = oTGoogleConsentModeData3;
                        if (h.a) {
                            i4 = 0;
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i4 = 0;
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i5 = 1;
                        } else {
                            i5 = i4;
                            aVar3 = null;
                            hVar3 = null;
                        }
                    } else {
                        if (z4) {
                            eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11110 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11110);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string11110);
                            i4 = 0;
                            hVar3 = null;
                        } else {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        i5 = 1;
                    }
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                    z5 = h.a;
                    if (z5) {
                        if (z5) {
                            eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                        } else {
                            eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11111 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            aVar3 = aVar3;
                            StringBuilder sbA8 = u.a("activeprofileId = ", string11111, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP3 = dVar3.p(string11111);
                            if (strP3 == null) {
                                strP3 = dVar3.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA8, strP3, context2, 0));
                        } else {
                            i6 = 0;
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11112 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string11112);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string11112);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                        i6 = i4;
                    }
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11113 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP2 = dVar2.p(string11113);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb7, strP2, context2, 0));
                    }
                    if (!h.a) {
                        if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                    string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                    if (d.v(string4)) {
                        jSONObject2 = new JSONObject(string4);
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z6 = h.a;
                        if (z6) {
                            if (h.a) {
                                z7 = false;
                                eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string11114 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11114);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string11114);
                                hVar4 = null;
                            } else {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!h.a) {
                            if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences6 = hVar4;
                        }
                        string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                } else {
                    hVar = hVar;
                    i3 = i;
                }
                if (d.v(string)) {
                    jSONObject = new JSONObject(string);
                    str2 = "OneTrust";
                    if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                    }
                    sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z2 = h.a;
                    if (z2) {
                        str3 = "adUserData";
                        if (h.a) {
                            eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            hVar2 = null;
                            aVar2 = null;
                            z3 = false;
                        }
                    } else {
                        if (z2) {
                            eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11115 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "adUserData";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11115);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string11115);
                            hVar2 = null;
                        } else {
                            str3 = "adUserData";
                            if (h.a) {
                                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                            } else {
                                hVar2 = null;
                                aVar2 = null;
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!h.a) {
                        if (z3) {
                            sharedPreferences3 = hVar2;
                        }
                    } else if (z3) {
                        sharedPreferences3 = hVar2;
                    }
                    string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
                    if (d.v(string2)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string2);
                    }
                    if (j != 0) {
                        oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                    }
                    consentType = oTGoogleConsentModeData3.getConsentType();
                    sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    z4 = h.a;
                    if (z4) {
                        oTGoogleConsentModeData = oTGoogleConsentModeData3;
                        if (h.a) {
                            i4 = 0;
                            eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i4 = 0;
                            eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            i5 = 1;
                        } else {
                            i5 = i4;
                            aVar3 = null;
                            hVar3 = null;
                        }
                    } else {
                        if (z4) {
                            eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11116 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string11116);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string11116);
                            i4 = 0;
                            hVar3 = null;
                        } else {
                            oTGoogleConsentModeData = oTGoogleConsentModeData3;
                            if (h.a) {
                                i4 = 0;
                                eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i4 = 0;
                                eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                i5 = i4;
                                aVar3 = null;
                                hVar3 = null;
                            }
                        }
                        i5 = 1;
                    }
                    sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
                    z5 = h.a;
                    if (z5) {
                        if (z5) {
                            eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                        } else {
                            eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                        }
                        if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string11117 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                            aVar3 = aVar3;
                            StringBuilder sbA9 = u.a("activeprofileId = ", string11117, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                            strP3 = dVar3.p(string11117);
                            if (strP3 == null) {
                                strP3 = dVar3.o();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA9, strP3, context2, 0));
                        } else {
                            i6 = 0;
                        }
                        if (!h.a) {
                            if (i5 != 0) {
                                sharedPreferences7 = hVar3;
                            } else {
                                sharedPreferences7 = sharedPreferences4;
                            }
                        } else if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                        string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                        if (d.v(string4)) {
                            jSONObject2 = new JSONObject(string4);
                        } else {
                            jSONObject2 = new JSONObject();
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                            jSONObject3 = null;
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null) {
                            sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            z6 = h.a;
                            if (z6) {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            } else {
                                if (z6) {
                                    eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string11118 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string11118);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string11118);
                                    hVar4 = null;
                                } else {
                                    if (h.a) {
                                        z7 = false;
                                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar4;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                            string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                    } else {
                        sharedPreferences4 = sharedPreferences4;
                        i6 = i4;
                    }
                    if (h.a) {
                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
                    } else {
                        eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
                    }
                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11119 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP2 = dVar2.p(string11119);
                        if (strP2 == null) {
                            strP2 = dVar2.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb8, strP2, context2, 0));
                    }
                    if (!h.a) {
                        if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                    string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                    if (d.v(string4)) {
                        jSONObject2 = new JSONObject(string4);
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z6 = h.a;
                        if (z6) {
                            if (h.a) {
                                z7 = false;
                                eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111110 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111110);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string111110);
                                hVar4 = null;
                            } else {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!h.a) {
                            if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences6 = hVar4;
                        }
                        string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                } else {
                    str2 = "OneTrust";
                }
                if (z5) {
                    if (z5) {
                        eVar8 = new e(context2, ".OT_CMP_DEFAULT_USER", i4);
                    } else {
                        eVar8 = new e(context2, "OTT_DEFAULT_USER", i4);
                    }
                    if (a0.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string111111 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        aVar3 = aVar3;
                        StringBuilder sbA10 = u.a("activeprofileId = ", string111111, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP3 = dVar3.p(string111111);
                        if (strP3 == null) {
                            strP3 = dVar3.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sbA10, strP3, context2, 0));
                    } else {
                        i6 = 0;
                    }
                    if (!h.a) {
                        if (i5 != 0) {
                            sharedPreferences7 = hVar3;
                        } else {
                            sharedPreferences7 = sharedPreferences4;
                        }
                    } else if (i5 != 0) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                    string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                    if (d.v(string4)) {
                        jSONObject2 = new JSONObject(string4);
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z6 = h.a;
                        if (z6) {
                            if (h.a) {
                                z7 = false;
                                eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string111112 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string111112);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string111112);
                                hVar4 = null;
                            } else {
                                if (h.a) {
                                    z7 = false;
                                    eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!h.a) {
                            if (z8) {
                                sharedPreferences6 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences6 = hVar4;
                        }
                        string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeData2 = oTGoogleConsentModeData;
                } else {
                    sharedPreferences4 = sharedPreferences4;
                    i6 = i4;
                }
                if (!h.a) {
                    if (i5 != 0) {
                        sharedPreferences7 = hVar3;
                    } else {
                        sharedPreferences7 = sharedPreferences4;
                    }
                } else if (i5 != 0) {
                    sharedPreferences7 = hVar3;
                } else {
                    sharedPreferences7 = sharedPreferences4;
                }
                string4 = sharedPreferences7.getString("OT_MOBILE_DATA", "");
                if (d.v(string4)) {
                    jSONObject2 = new JSONObject(string4);
                } else {
                    jSONObject2 = new JSONObject();
                }
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("error while getting mobile data json, err: "), 6, str2);
            }
            str = "adStorage";
            if (h.a) {
                i = 0;
                eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                i2 = 1;
            } else {
                sharedPreferences9 = sharedPreferences9;
                i2 = i;
                hVar = null;
                aVar = null;
            }
            sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
            z = h.a;
            if (h.a) {
                eVar2 = new e(context2, ".OT_CMP_DEFAULT_USER", i3);
            } else {
                eVar2 = new e(context2, "OTT_DEFAULT_USER", i3);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string22 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                strP = dVar.p(string22);
                if (strP == null) {
                    strP = dVar.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences, n0.a(sb9, strP, context2, 0));
            }
            if (!h.a) {
                if (i2 != 0) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences9;
                }
            } else if (i2 != 0) {
                sharedPreferences2 = hVar;
            } else {
                sharedPreferences2 = sharedPreferences9;
            }
            string = sharedPreferences2.getString("OTT_DOMAIN_DATA", "");
            jSONObject = new JSONObject();
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
            }
            sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z2 = h.a;
            if (z2) {
                str3 = "adUserData";
                if (h.a) {
                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z3 = true;
                } else {
                    hVar2 = null;
                    aVar2 = null;
                    z3 = false;
                }
            } else {
                if (z2) {
                    eVar10 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar10 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar10.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string111113 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    str3 = "adUserData";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111113);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string111113);
                    hVar2 = null;
                } else {
                    str3 = "adUserData";
                    if (h.a) {
                        eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        hVar2 = null;
                        aVar2 = null;
                        z3 = false;
                    }
                }
                z3 = true;
            }
            if (!h.a) {
                if (z3) {
                    sharedPreferences3 = hVar2;
                }
            } else if (z3) {
                sharedPreferences3 = hVar2;
            }
            string2 = sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", "0");
            if (d.v(string2)) {
                j = 0;
            } else {
                j = Long.parseLong(string2);
            }
            if (j != 0) {
                oTGoogleConsentModeData3.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
            }
            consentType = oTGoogleConsentModeData3.getConsentType();
            sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            z4 = h.a;
            if (z4) {
                oTGoogleConsentModeData = oTGoogleConsentModeData3;
                if (h.a) {
                    i4 = 0;
                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i4 = 0;
                    eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar3 = null;
                    i5 = 1;
                } else {
                    i5 = i4;
                    aVar3 = null;
                    hVar3 = null;
                }
            } else {
                if (z4) {
                    eVar9 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string111114 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                    oTGoogleConsentModeData = oTGoogleConsentModeData3;
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string111114);
                    aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string111114);
                    i4 = 0;
                    hVar3 = null;
                } else {
                    oTGoogleConsentModeData = oTGoogleConsentModeData3;
                    if (h.a) {
                        i4 = 0;
                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i4 = 0;
                        eVar4 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar3 = null;
                    } else {
                        i5 = i4;
                        aVar3 = null;
                        hVar3 = null;
                    }
                }
                i5 = 1;
            }
            sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i4);
            z5 = h.a;
            if (h.a) {
                eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", i6);
            } else {
                eVar5 = new e(context2, "OTT_DEFAULT_USER", i6);
            }
            if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string111115 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                strP2 = dVar2.p(string111115);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences5, n0.a(sb10, strP2, context2, 0));
            }
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
            if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject2)) {
                jSONObject3 = null;
            } else {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                z6 = h.a;
                if (z6) {
                    if (h.a) {
                        z7 = false;
                        eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z7 = false;
                        eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z8 = true;
                    } else {
                        z8 = z7;
                        aVar4 = null;
                        hVar4 = null;
                    }
                } else {
                    if (z6) {
                        eVar7 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar7 = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string111116 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string111116);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string111116);
                        hVar4 = null;
                    } else {
                        if (h.a) {
                            z7 = false;
                            eVar6 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z7 = false;
                            eVar6 = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            z8 = z7;
                            aVar4 = null;
                            hVar4 = null;
                        }
                    }
                    z8 = true;
                }
                if (!h.a) {
                    if (z8) {
                        sharedPreferences6 = hVar4;
                    }
                } else if (z8) {
                    sharedPreferences6 = hVar4;
                }
                string3 = sharedPreferences6.getString("OT_UI_VALID_GROUP_IDS", null);
                if (string3 != null) {
                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "analyticsStorage", string3, jSONObject3));
                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context2, str3, string3, jSONObject3));
                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, str, string3, jSONObject3));
                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context2, str4, string3, jSONObject3));
                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "functionalityStorage", string3, jSONObject3));
                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "personalizationStorage", string3, jSONObject3));
                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context2, "securityStorage", string3, jSONObject3));
                }
            }
            oTGoogleConsentModeData2 = oTGoogleConsentModeData;
        }
        OTLogger.a(str2, 3, "getOTGoogleConsentModeData: " + oTGoogleConsentModeData2);
        return oTGoogleConsentModeData2;
    }

    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0065  */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    @Keep
    @Deprecated
    public JSONObject getPreferenceCenterData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Preference Center Data: " + JSONObjectInstrumentation.toString(jSONObject));
        if (com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    @Keep
    public int getPurposeConsentLocal(String str) {
        if (h.a) {
            return this.b.k(str);
        }
        if (d.v(new g(this.a).x())) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Consent Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose Consent Update");
            return -1;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Consent Update for id " + str + " : " + this.b.k(str));
        return this.b.k(str);
    }

    @Keep
    public int getPurposeLegitInterestLocal(String str) {
        if (h.a) {
            return this.b.p(str);
        }
        if (d.v(new g(this.a).x())) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Legitimate Interest Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose LegitInterest update.");
            return -1;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Legitimate Interest Update for id " + str + " : -1, Invalid purposeId");
            return -1;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Legit Interest Update for id " + str + " : " + this.b.p(str));
        return this.b.p(str);
    }

    @Keep
    public int getUCPurposeConsent(String str) {
        if (!d.v(str)) {
            return this.d.v(str);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    @Keep
    public JSONObject getUCPurposeData() {
        if (!h.a) {
            return null;
        }
        JSONObject jSONObjectZ = new com.onetrust.otpublishers.headless.cmp.a(this.a).z();
        OTLogger.a("OTPublishersHeadlessSDK", 4, "UCP Data : " + jSONObjectZ);
        return jSONObjectZ;
    }

    public p getUcpHandler() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005a  */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    @Keep
    public int getVendorCount(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        e eVar2;
        JSONObject jSONObject;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                i = 0;
            } else {
                if (h.a) {
                    i = 0;
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                i = 0;
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string3);
        if (d.v(string3)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string3);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on getting vendor count for categories : "), 6, "OTSPUtils");
                jSONObject = new JSONObject();
            }
        }
        if (h.a) {
            jSONObject = h.t(this.a);
        }
        if (jSONObject.length() == 0) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Vendor count data not found");
            return -1;
        }
        if (d.v(str) || !jSONObject.has(str)) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Invalid group id passed ");
            return -1;
        }
        String strH = m.h(str, jSONObject);
        if (!d.v(strH) && jSONObject.has(str)) {
            i = Integer.parseInt(strH);
        }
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

    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    @Keep
    @Deprecated
    public final JSONObject getVendorListData() {
        String strB;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        if (h.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = h.a;
            if (z2) {
                if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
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
            strB = sharedPreferences.getString("OT_CMP_ACTIVE_VL", "");
        } else {
            strB = new com.onetrust.otpublishers.headless.Internal.Helper.f(this.a).b();
        }
        if (!d.v(strB)) {
            try {
                return new JSONObject(strB);
            } catch (JSONException e) {
                b0.a(e, new StringBuilder("Error on Json object creation, error msg = "), 6, "OTPublishersHeadlessSDK");
            }
        }
        return null;
    }

    @Keep
    public JSONObject getVendorListUI(String str) {
        if (!OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            return OTVendorListMode.IAB.equalsIgnoreCase(str) ? getVendorListUI() : this.c.getVendorListWithUserSelection(OTVendorListMode.GENERAL);
        }
        JSONObject vendorListWithUserSelection = this.c.getVendorListWithUserSelection(str);
        if (vendorListWithUserSelection.length() > 0) {
            return vendorListWithUserSelection;
        }
        JSONObject vendorListData = getVendorListData(str);
        return vendorListData == null ? new JSONObject() : vendorListData;
    }

    @Keep
    public int isBannerShown(Context context) {
        int iA = d.a(context);
        OTLogger.a("OneTrust", 4, "Banner shown status : " + iA);
        return iA;
    }

    @Keep
    public boolean isOTUIPresent(r rVar) {
        return d.l(rVar, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || d.l(rVar, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || d.l(rVar, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0065  */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:13:0x006f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    @Keep
    public boolean isSDKInitialized() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.d((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3));
        x.a("SDK initialized with Banner data : ", z3, 4, "OTPublishersHeadlessSDK");
        return z3;
    }

    public void loadData(String str, String str2, String str3, OTCallback oTCallback, boolean z) {
        if (z) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Starting OT SDK network call.");
            startOtSdkNetworkCall(str, str2, str3, oTCallback);
            return;
        }
        if (n.c(this.a)) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).g(this, oTCallback)) {
                reInitiateLocalVariable();
                return;
            }
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 6, "Server not reachable");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.a.getResources().getString(f.a) + " as server was not reachable", ""));
    }

    @Keep
    @Deprecated
    public void optIntoSaleOfData() {
        new com.onetrust.otpublishers.headless.Internal.Helper.h(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        if (new m0(this.a).c(true, true)) {
            new l0(this.a).b(OTConsentInteractionType.PC_CONFIRM);
        }
    }

    @Keep
    @Deprecated
    public void optOutOfSaleOfData() {
        new com.onetrust.otpublishers.headless.Internal.Helper.h(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        if (new m0(this.a).c(false, true)) {
            new l0(this.a).b(OTConsentInteractionType.PC_CONFIRM);
        }
    }

    public void reInitVendorArray() {
        this.c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.b = new r0(this.a);
        this.d = new p(this.a);
        reInitVendorArray();
    }

    @Keep
    public void refreshUI(androidx.appcompat.app.d dVar) {
        if (h.a) {
            return;
        }
        m.A(dVar);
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

    public void saveAllowAll(boolean z) {
        if (h.a && !z) {
            this.b.h.b(1, false);
            saveCMPConsentValueForVendors(false, true);
        }
        if (!h.a) {
            this.b.m(true, false);
        }
        reInitiateLocalVariable();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    public void saveCMPConsentValueForVendors(boolean z, boolean z2) {
        e eVar;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        if (!z) {
            updateAllVendorsConsentLocal(OTVendorListMode.IAB, z2, true);
            updateAllVendorsConsentLocal(OTVendorListMode.GOOGLE, z2);
            updateAllVendorsConsentLocal(OTVendorListMode.GENERAL, z2);
        }
        OTVendorUtils oTVendorUtils = this.c;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z3 = false;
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
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z3 = true;
            } else {
                z3 = false;
                aVar = null;
            }
        }
        if (h.a && z3) {
            sharedPreferences = aVar;
        } else if (z3) {
            sharedPreferences = hVar;
        }
        oTVendorUtils.saveCMPVendorConsentStatus(sharedPreferences, getVendorListUI(OTVendorListMode.IAB), getVendorListUI(OTVendorListMode.GOOGLE));
        this.c.clearValues(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x006d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0228  */
    /* JADX WARN: Code duplicated, block: B:128:0x022c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0233  */
    /* JADX WARN: Code duplicated, block: B:132:0x0245  */
    /* JADX WARN: Code duplicated, block: B:133:0x0251  */
    /* JADX WARN: Code duplicated, block: B:13:0x0071  */
    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:163:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0302  */
    /* JADX WARN: Code duplicated, block: B:165:0x0305  */
    /* JADX WARN: Code duplicated, block: B:172:0x0327  */
    /* JADX WARN: Code duplicated, block: B:175:0x034f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0355  */
    /* JADX WARN: Code duplicated, block: B:179:0x0368  */
    /* JADX WARN: Code duplicated, block: B:17:0x0088  */
    /* JADX WARN: Code duplicated, block: B:184:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x037d  */
    /* JADX WARN: Code duplicated, block: B:189:0x038e A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0094  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a9 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:203:0x03de A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03f8 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0407  */
    /* JADX WARN: Code duplicated, block: B:210:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0418 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0420 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x043b A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0461  */
    /* JADX WARN: Code duplicated, block: B:218:0x0462 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x047b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0482 A[Catch: JSONException -> 0x03db, TRY_ENTER, TRY_LEAVE, TryCatch #3 {JSONException -> 0x03db, blocks: (B:224:0x0482, B:198:0x03d4), top: B:358:0x03d4 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x0489 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x04a3 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:233:0x04b8 A[Catch: JSONException -> 0x0385, TryCatch #0 {JSONException -> 0x0385, blocks: (B:186:0x037f, B:190:0x0395, B:192:0x03a9, B:208:0x040e, B:211:0x0418, B:213:0x0427, B:215:0x043b, B:219:0x0466, B:235:0x04cd, B:242:0x04dd, B:245:0x04e6, B:218:0x0462, B:222:0x047e, B:226:0x0485, B:228:0x048f, B:230:0x04a3, B:234:0x04bc, B:233:0x04b8, B:227:0x0489, B:212:0x0420, B:196:0x03d0, B:200:0x03d7, B:204:0x03e4, B:206:0x03f8, B:203:0x03de, B:189:0x038e), top: B:352:0x0379 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x04d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:241:0x04db  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:260:0x052b  */
    /* JADX WARN: Code duplicated, block: B:263:0x053f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0541  */
    /* JADX WARN: Code duplicated, block: B:265:0x0549  */
    /* JADX WARN: Code duplicated, block: B:268:0x055c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0572  */
    /* JADX WARN: Code duplicated, block: B:273:0x057b  */
    /* JADX WARN: Code duplicated, block: B:274:0x057d  */
    /* JADX WARN: Code duplicated, block: B:277:0x0583  */
    /* JADX WARN: Code duplicated, block: B:278:0x0589  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:281:0x059a  */
    /* JADX WARN: Code duplicated, block: B:284:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:289:0x05c9 A[Catch: JSONException -> 0x05cf, TryCatch #6 {JSONException -> 0x05cf, blocks: (B:287:0x05ba, B:289:0x05c9, B:294:0x05d8, B:296:0x05e6, B:298:0x05ef, B:297:0x05eb, B:293:0x05d3), top: B:364:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:293:0x05d3 A[Catch: JSONException -> 0x05cf, TryCatch #6 {JSONException -> 0x05cf, blocks: (B:287:0x05ba, B:289:0x05c9, B:294:0x05d8, B:296:0x05e6, B:298:0x05ef, B:297:0x05eb, B:293:0x05d3), top: B:364:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:296:0x05e6 A[Catch: JSONException -> 0x05cf, TryCatch #6 {JSONException -> 0x05cf, blocks: (B:287:0x05ba, B:289:0x05c9, B:294:0x05d8, B:296:0x05e6, B:298:0x05ef, B:297:0x05eb, B:293:0x05d3), top: B:364:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:297:0x05eb A[Catch: JSONException -> 0x05cf, TryCatch #6 {JSONException -> 0x05cf, blocks: (B:287:0x05ba, B:289:0x05c9, B:294:0x05d8, B:296:0x05e6, B:298:0x05ef, B:297:0x05eb, B:293:0x05d3), top: B:364:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:322:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:324:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:325:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:328:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:329:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:346:0x0748  */
    /* JADX WARN: Code duplicated, block: B:349:0x0756 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:354:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x03d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x03a9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:215:0x043b, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    @Keep
    public void saveConsent(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        byte b;
        String str2;
        boolean z2;
        boolean z3;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        boolean z4;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        boolean z5;
        String str3;
        SharedPreferences sharedPreferences;
        String string;
        JSONObject jSONObject;
        com.onetrust.otpublishers.headless.Internal.Helper.n nVar;
        Context context;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String str4;
        JSONObject jSONObject4;
        String str5;
        com.onetrust.otpublishers.headless.Internal.Helper.n nVar2;
        Context context2;
        int i;
        SharedPreferences sharedPreferences2;
        boolean z6;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strP;
        String str6;
        JSONObject jSONObject5;
        String string2;
        JSONObject jSONObject6;
        String string3;
        e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strP2;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String str7;
        SharedPreferences sharedPreferences3;
        boolean z7;
        String str8;
        e eVar6;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        int i2;
        boolean z8;
        SharedPreferences sharedPreferences4;
        boolean z9;
        SharedPreferences sharedPreferences5;
        e eVar7;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strP3;
        SharedPreferences sharedPreferences6;
        String string4;
        e eVar8;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strP4;
        e eVar9;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this;
        String str9 = "ConsentLogging";
        new com.onetrust.otpublishers.headless.Internal.Helper.h(oTPublishersHeadlessSDK.a).a(str);
        Context context3 = oTPublishersHeadlessSDK.a;
        Intrinsics.checkNotNullParameter(context3, "context");
        SharedPreferences sharedPreferences7 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z10 = h.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar3 = null;
        if (z10) {
            if (a0.a(Boolean.FALSE, (z10 ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences7, string5);
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context3, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z = true;
        } else {
            if (h.a) {
                eVar = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context3, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context3, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences7 = aVar;
        } else if (z) {
            sharedPreferences7 = hVar;
        }
        boolean z11 = sharedPreferences7.getBoolean("OT_CMP_PC_DATA_FETCH_REQUIRED", false);
        str.getClass();
        switch (str) {
            case "SDK_LIST_CONTINUE_WITHOUT_ACCEPTING":
                b = 0;
                break;
            case "SDK_LIST_CLOSE":
                b = 1;
                break;
            case "SDKList - Reject All":
                b = 2;
                break;
            case "PREFERENCE_CENTER_CLOSE":
                b = 3;
                break;
            case "Banner - Continue Without Accepting":
                b = 4;
                break;
            case "Preference Center - Reject All":
                b = 5;
                break;
            case "VendorList - Confirm":
                b = 6;
                break;
            case "VendorList - Allow All":
                b = 7;
                break;
            case "Banner - Close":
                b = 8;
                break;
            case "VendorList - Reject All":
                b = 9;
                break;
            case "PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING":
                b = 10;
                break;
            case "VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING":
                b = 11;
                break;
            case "VENDOR_LIST_CLOSE":
                b = 12;
                break;
            case "SDKList - Allow All":
                b = 13;
                break;
            case "Banner - Reject All":
                b = 14;
                break;
            case "Preference Center - Confirm":
                b = 15;
                break;
            case "Banner - Allow All":
                b = 16;
                break;
            case "Preference Center - Allow All":
                b = 17;
                break;
            case "SDKList - Confirm":
                b = 18;
                break;
            case "UC Preference Center - Confirm":
                b = 19;
                break;
            default:
                b = -1;
                break;
        }
        String str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        switch (b) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 8:
            case 10:
            case OTResponseCode.MULTI_PROFILE_SDK_NOT_INITIALIZED /* 11 */:
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                str2 = str;
                if (!h.a) {
                    oTPublishersHeadlessSDK.b.m(false, true);
                }
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                z3 = false;
                break;
            case 2:
            case 5:
            case 9:
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                str2 = str;
                oTPublishersHeadlessSDK.saveRejectAll(z11);
                z3 = false;
                break;
            case 6:
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAME_FAILED /* 15 */:
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                if (h.a) {
                    oTPublishersHeadlessSDK.b.h.b(0, true);
                    oTPublishersHeadlessSDK.saveCMPConsentValueForVendors(true, false);
                    str2 = str;
                    new v(oTPublishersHeadlessSDK.a).m(str2, h.b, true, true);
                    z2 = true;
                } else {
                    str2 = str;
                    z2 = false;
                }
                if (!h.a) {
                    OTVendorUtils oTVendorUtils = oTPublishersHeadlessSDK.c;
                    Context context4 = oTPublishersHeadlessSDK.a;
                    SharedPreferences sharedPreferences8 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z12 = h.a;
                    if (z12) {
                        if (a0.a(Boolean.FALSE, (z12 ? new e(context4, ".OT_CMP_DEFAULT_USER", 0) : new e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string6 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences8, string6);
                        } else {
                            if (h.a) {
                                eVar2 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new e(context4, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                            } else {
                                aVar2 = null;
                                z4 = false;
                            }
                        }
                        z4 = true;
                    } else {
                        if (h.a) {
                            eVar2 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context4, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z4 = true;
                        } else {
                            aVar2 = null;
                            z4 = false;
                        }
                    }
                    if (h.a && z4) {
                        sharedPreferences8 = aVar2;
                    } else if (z4) {
                        sharedPreferences8 = hVar3;
                    }
                    oTVendorUtils.saveVendorConsentStatus(sharedPreferences8, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GOOGLE));
                    oTPublishersHeadlessSDK.c.clearValues(oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GOOGLE), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GENERAL));
                    oTPublishersHeadlessSDK.b.g(false, false);
                    new q(oTPublishersHeadlessSDK.a).b();
                    oTPublishersHeadlessSDK.reInitiateLocalVariable();
                }
                z3 = z2;
                break;
            case 7:
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETE_FAILED /* 13 */:
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                oTPublishersHeadlessSDK.saveAllowAll(z11);
                str2 = str;
                z3 = false;
                break;
            case 19:
                if (h.a) {
                    try {
                        oTPublishersHeadlessSDK.d.o();
                        oTPublishersHeadlessSDK.d = new p(oTPublishersHeadlessSDK.a);
                    } catch (JSONException unused) {
                        OTLogger.a("OTCMP", 3, "Saving UCP Consents for CMP Flow failed.");
                    }
                    str2 = str;
                    z3 = true;
                } else {
                    p pVar = oTPublishersHeadlessSDK.d;
                    o.b(pVar.a, pVar.d, pVar.f, pVar.e);
                    Context context5 = pVar.c;
                    SharedPreferences sharedPreferences9 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z13 = h.a;
                    if (z13) {
                        if (a0.a(Boolean.FALSE, (z13 ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string7 = sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                            aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences9, string7);
                            hVar2 = null;
                        } else {
                            if (h.a) {
                                eVar3 = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar3 = new e(context5, "OTT_DEFAULT_USER", 0);
                            }
                            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar3 = null;
                            } else {
                                hVar2 = null;
                                aVar3 = null;
                                z5 = false;
                            }
                        }
                        z5 = true;
                    } else {
                        if (h.a) {
                            eVar3 = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context5, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context5, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar3 = null;
                            z5 = true;
                        } else {
                            hVar2 = null;
                            aVar3 = null;
                            z5 = false;
                        }
                    }
                    com.onetrust.otpublishers.headless.Internal.Preferences.h hVar4 = hVar2;
                    SharedPreferences sharedPreferences10 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z14 = h.a;
                    boolean z15 = z5;
                    try {
                        try {
                            if (z14) {
                                if (a0.a(Boolean.FALSE, (z14 ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string8 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                                    StringBuilder sbA = u.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    com.onetrust.otpublishers.headless.Internal.profile.d dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                    String strP5 = dVar5.p(string8);
                                    if (strP5 == null) {
                                        strP5 = dVar5.o();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences10, n0.a(sbA, strP5, context5, 0));
                                }
                                if (!h.a && z15) {
                                    sharedPreferences = aVar3;
                                } else if (z15) {
                                    sharedPreferences = hVar4;
                                } else {
                                    sharedPreferences = sharedPreferences9;
                                }
                                string = sharedPreferences.getString("OTT_CULTURE_COMMON_DATA", "");
                                if (d.v(string)) {
                                    jSONObject = new JSONObject();
                                } else {
                                    try {
                                        jSONObject = new JSONObject(string);
                                    } catch (JSONException e) {
                                        b0.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
                                        jSONObject = new JSONObject();
                                    }
                                }
                                context = pVar.c;
                                nVar = new com.onetrust.otpublishers.headless.Internal.Helper.n(context);
                                jSONObject2 = new JSONObject();
                                jSONObject3 = new JSONObject();
                                if (jSONObject.has("ConsentIntegration")) {
                                    jSONObjectOptJSONObject = jSONObject.optJSONObject("ConsentIntegration");
                                    if (jSONObjectOptJSONObject != null) {
                                        String strOptString2 = jSONObjectOptJSONObject.optString("RequestInformation");
                                        strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                                        str7 = strOptString2;
                                    } else {
                                        strOptString = null;
                                        str7 = null;
                                    }
                                    String str11 = strOptString;
                                    try {
                                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                        z7 = h.a;
                                        try {
                                            try {
                                                try {
                                                    if (z7) {
                                                        if (z7) {
                                                            eVar9 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar9 = new e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                            String string9 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            str8 = str7;
                                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                                                            aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string9);
                                                        }
                                                        i2 = 0;
                                                        z8 = true;
                                                        sharedPreferences4 = context.getSharedPreferences(str3, i2);
                                                        z9 = h.a;
                                                        if (z9) {
                                                            if (z9) {
                                                                eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                                                            } else {
                                                                eVar8 = new e(context, "OTT_DEFAULT_USER", i2);
                                                            }
                                                            if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                                String string10 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                                sharedPreferences5 = sharedPreferences3;
                                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                                                                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                                strP4 = dVar4.p(string10);
                                                                if (strP4 != null) {
                                                                    strP4 = dVar4.o();
                                                                }
                                                                sb.append(strP4);
                                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb.toString(), 0));
                                                            }
                                                            if (!h.a && z8) {
                                                                sharedPreferences6 = aVar4;
                                                            } else if (z8) {
                                                                sharedPreferences6 = hVar3;
                                                            } else {
                                                                sharedPreferences6 = sharedPreferences5;
                                                            }
                                                            string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                                            if (string4 == null) {
                                                                string4 = "";
                                                            }
                                                            jSONObject2.put("identifier", string4);
                                                            jSONObject2.put("purposes", nVar.a());
                                                            jSONObject2.put("requestInformation", str8);
                                                            str5 = "consentApi";
                                                            jSONObject4 = jSONObject3;
                                                            jSONObject4.put(str5, str11);
                                                            str4 = "consentPayload";
                                                            jSONObject4.put(str4, jSONObject2);
                                                        } else {
                                                            aVar4 = aVar4;
                                                        }
                                                        sharedPreferences5 = sharedPreferences3;
                                                        if (h.a) {
                                                            eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                            String string11 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strP3 = dVar3.p(string11);
                                                            if (strP3 != null) {
                                                                strP3 = dVar3.o();
                                                            }
                                                            sb2.append(strP3);
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb2.toString(), 0));
                                                        }
                                                        if (!h.a) {
                                                            if (z8) {
                                                                sharedPreferences6 = hVar3;
                                                            } else {
                                                                sharedPreferences6 = sharedPreferences5;
                                                            }
                                                        } else if (z8) {
                                                            sharedPreferences6 = hVar3;
                                                        } else {
                                                            sharedPreferences6 = sharedPreferences5;
                                                        }
                                                        string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                                        if (string4 == null) {
                                                            string4 = "";
                                                        }
                                                        jSONObject2.put("identifier", string4);
                                                        jSONObject2.put("purposes", nVar.a());
                                                        jSONObject2.put("requestInformation", str8);
                                                        str5 = "consentApi";
                                                        jSONObject4 = jSONObject3;
                                                        jSONObject4.put(str5, str11);
                                                        str4 = "consentPayload";
                                                        jSONObject4.put(str4, jSONObject2);
                                                    } else {
                                                        str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                                    }
                                                    if (z9) {
                                                        if (z9) {
                                                            eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                                                        } else {
                                                            eVar8 = new e(context, "OTT_DEFAULT_USER", i2);
                                                        }
                                                        if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                            String string12 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            sharedPreferences5 = sharedPreferences3;
                                                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                                            StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                            dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strP4 = dVar4.p(string12);
                                                            if (strP4 != null) {
                                                                strP4 = dVar4.o();
                                                            }
                                                            sb3.append(strP4);
                                                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb3.toString(), 0));
                                                        }
                                                        if (!h.a) {
                                                            if (z8) {
                                                                sharedPreferences6 = hVar3;
                                                            } else {
                                                                sharedPreferences6 = sharedPreferences5;
                                                            }
                                                        } else if (z8) {
                                                            sharedPreferences6 = hVar3;
                                                        } else {
                                                            sharedPreferences6 = sharedPreferences5;
                                                        }
                                                        string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                                        if (string4 == null) {
                                                            string4 = "";
                                                        }
                                                        jSONObject2.put("identifier", string4);
                                                        jSONObject2.put("purposes", nVar.a());
                                                        jSONObject2.put("requestInformation", str8);
                                                        str5 = "consentApi";
                                                        jSONObject4 = jSONObject3;
                                                        jSONObject4.put(str5, str11);
                                                        str4 = "consentPayload";
                                                        jSONObject4.put(str4, jSONObject2);
                                                    } else {
                                                        aVar4 = aVar4;
                                                    }
                                                    jSONObject4.put(str4, jSONObject2);
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    b0.a(e, new StringBuilder("Error in creating UCP CL payload :"), 6, "UCPConsentLoggingData");
                                                }
                                                jSONObject4.put(str5, str11);
                                                str4 = "consentPayload";
                                            } catch (JSONException e3) {
                                                e = e3;
                                                str4 = "consentPayload";
                                            }
                                            str8 = str7;
                                            if (h.a) {
                                                try {
                                                    eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                } catch (JSONException e4) {
                                                    e = e4;
                                                    str4 = "consentPayload";
                                                    str5 = "consentApi";
                                                    jSONObject4 = jSONObject3;
                                                    b0.a(e, new StringBuilder("Error in creating UCP CL payload :"), 6, "UCPConsentLoggingData");
                                                    nVar2 = nVar;
                                                    context2 = nVar2.a;
                                                    i = 0;
                                                    sharedPreferences2 = context2.getSharedPreferences(str10, 0);
                                                    z6 = h.a;
                                                    if (z6) {
                                                        if (z6) {
                                                            eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string13 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sbA2 = u.a("activeprofileId = ", string13, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                                            strP2 = dVar2.p(string13);
                                                            if (strP2 == null) {
                                                                strP2 = dVar2.o();
                                                            }
                                                            y.a(sbA2, strP2, context2, 0, sharedPreferences2);
                                                        } else {
                                                            i = 0;
                                                        }
                                                        com.onetrust.otpublishers.headless.Internal.Network.h hVar5 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                                                        String string14 = jSONObject4.getString(str5);
                                                        jSONObject5 = jSONObject4.getJSONObject(str4);
                                                        if (jSONObject5 == null) {
                                                            string2 = jSONObject5.toString();
                                                        } else {
                                                            string2 = JSONObjectInstrumentation.toString(jSONObject5);
                                                        }
                                                        hVar5.f(string14, 2, string2);
                                                        StringBuilder sb4 = new StringBuilder("ucp consent obj");
                                                        jSONObject6 = jSONObject4.getJSONObject(str4);
                                                        if (jSONObject6 == null) {
                                                            string3 = jSONObject6.toString();
                                                        } else {
                                                            string3 = JSONObjectInstrumentation.toString(jSONObject6);
                                                        }
                                                        sb4.append(string3);
                                                        str6 = str9;
                                                        OTLogger.a(str6, 4, sb4.toString());
                                                        String string15 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                                        q qVar = new q(pVar.c);
                                                        nVar2.b(qVar.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string15);
                                                        pVar.s(pVar.d);
                                                        pVar.s(pVar.f);
                                                        pVar.s(pVar.e);
                                                        qVar.a();
                                                        reInitiateLocalVariable();
                                                        oTPublishersHeadlessSDK = this;
                                                        str2 = str;
                                                        z3 = false;
                                                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                                        h.c = str2;
                                                        if (!h.a) {
                                                            new l0(oTPublishersHeadlessSDK.a).b(str2);
                                                        }
                                                        if (h.a) {
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    nVar2 = nVar2;
                                                    if (h.a) {
                                                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", i);
                                                    } else {
                                                        eVar4 = new e(context2, "OTT_DEFAULT_USER", i);
                                                    }
                                                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                        String string16 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                        StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                                        strP = dVar.p(string16);
                                                        if (strP == null) {
                                                            strP = dVar.o();
                                                        }
                                                        y.a(sb5, strP, context2, 0, sharedPreferences2);
                                                    }
                                                    com.onetrust.otpublishers.headless.Internal.Network.h hVar6 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                                                    String string17 = jSONObject4.getString(str5);
                                                    jSONObject5 = jSONObject4.getJSONObject(str4);
                                                    if (jSONObject5 == null) {
                                                        string2 = jSONObject5.toString();
                                                    } else {
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject5);
                                                    }
                                                    hVar6.f(string17, 2, string2);
                                                    StringBuilder sb6 = new StringBuilder("ucp consent obj");
                                                    jSONObject6 = jSONObject4.getJSONObject(str4);
                                                    if (jSONObject6 == null) {
                                                        string3 = jSONObject6.toString();
                                                    } else {
                                                        string3 = JSONObjectInstrumentation.toString(jSONObject6);
                                                    }
                                                    sb6.append(string3);
                                                    str6 = str9;
                                                    OTLogger.a(str6, 4, sb6.toString());
                                                    String string18 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                                    q qVar2 = new q(pVar.c);
                                                    nVar2.b(qVar2.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string18);
                                                    pVar.s(pVar.d);
                                                    pVar.s(pVar.f);
                                                    pVar.s(pVar.e);
                                                    qVar2.a();
                                                    reInitiateLocalVariable();
                                                    oTPublishersHeadlessSDK = this;
                                                    str2 = str;
                                                    z3 = false;
                                                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                                    h.c = str2;
                                                    if (!h.a) {
                                                        new l0(oTPublishersHeadlessSDK.a).b(str2);
                                                    }
                                                    if (h.a) {
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                                aVar4 = null;
                                                i2 = 0;
                                                z8 = true;
                                            } else {
                                                aVar4 = null;
                                                i2 = 0;
                                                z8 = false;
                                            }
                                            sharedPreferences4 = context.getSharedPreferences(str3, i2);
                                            z9 = h.a;
                                            sharedPreferences5 = sharedPreferences3;
                                            if (h.a) {
                                                eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string19 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strP3 = dVar3.p(string19);
                                                if (strP3 != null) {
                                                    strP3 = dVar3.o();
                                                }
                                                sb7.append(strP3);
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb7.toString(), 0));
                                            }
                                            if (!h.a) {
                                                if (z8) {
                                                    sharedPreferences6 = hVar3;
                                                } else {
                                                    sharedPreferences6 = sharedPreferences5;
                                                }
                                            } else if (z8) {
                                                sharedPreferences6 = hVar3;
                                            } else {
                                                sharedPreferences6 = sharedPreferences5;
                                            }
                                            string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                            if (string4 == null) {
                                                string4 = "";
                                            }
                                            jSONObject2.put("identifier", string4);
                                            jSONObject2.put("purposes", nVar.a());
                                            jSONObject2.put("requestInformation", str8);
                                            str5 = "consentApi";
                                            jSONObject4 = jSONObject3;
                                        } catch (JSONException e5) {
                                            e = e5;
                                        }
                                    } catch (JSONException e6) {
                                        e = e6;
                                        str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                    }
                                } else {
                                    str4 = "consentPayload";
                                    str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                    jSONObject4 = jSONObject3;
                                    str5 = "consentApi";
                                }
                                nVar2 = nVar;
                                context2 = nVar2.a;
                                i = 0;
                                sharedPreferences2 = context2.getSharedPreferences(str10, 0);
                                z6 = h.a;
                                if (z6) {
                                    if (z6) {
                                        eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        String string110 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                        StringBuilder sbA3 = u.a("activeprofileId = ", string110, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                        strP2 = dVar2.p(string110);
                                        if (strP2 == null) {
                                            strP2 = dVar2.o();
                                        }
                                        y.a(sbA3, strP2, context2, 0, sharedPreferences2);
                                    } else {
                                        i = 0;
                                    }
                                    com.onetrust.otpublishers.headless.Internal.Network.h hVar7 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                                    String string111 = jSONObject4.getString(str5);
                                    jSONObject5 = jSONObject4.getJSONObject(str4);
                                    if (jSONObject5 == null) {
                                        string2 = jSONObject5.toString();
                                    } else {
                                        string2 = JSONObjectInstrumentation.toString(jSONObject5);
                                    }
                                    hVar7.f(string111, 2, string2);
                                    StringBuilder sb8 = new StringBuilder("ucp consent obj");
                                    jSONObject6 = jSONObject4.getJSONObject(str4);
                                    if (jSONObject6 == null) {
                                        string3 = jSONObject6.toString();
                                    } else {
                                        string3 = JSONObjectInstrumentation.toString(jSONObject6);
                                    }
                                    sb8.append(string3);
                                    str6 = str9;
                                    OTLogger.a(str6, 4, sb8.toString());
                                    String string112 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                    q qVar3 = new q(pVar.c);
                                    nVar2.b(qVar3.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string112);
                                    pVar.s(pVar.d);
                                    pVar.s(pVar.f);
                                    pVar.s(pVar.e);
                                    qVar3.a();
                                    reInitiateLocalVariable();
                                    oTPublishersHeadlessSDK = this;
                                    str2 = str;
                                    z3 = false;
                                } else {
                                    nVar2 = nVar2;
                                }
                                if (h.a) {
                                    eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", i);
                                } else {
                                    eVar4 = new e(context2, "OTT_DEFAULT_USER", i);
                                }
                                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string113 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strP = dVar.p(string113);
                                    if (strP == null) {
                                        strP = dVar.o();
                                    }
                                    y.a(sb9, strP, context2, 0, sharedPreferences2);
                                }
                                com.onetrust.otpublishers.headless.Internal.Network.h hVar8 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                                String string114 = jSONObject4.getString(str5);
                                jSONObject5 = jSONObject4.getJSONObject(str4);
                                if (jSONObject5 == null) {
                                    string2 = jSONObject5.toString();
                                } else {
                                    string2 = JSONObjectInstrumentation.toString(jSONObject5);
                                }
                                hVar8.f(string114, 2, string2);
                                StringBuilder sb10 = new StringBuilder("ucp consent obj");
                                jSONObject6 = jSONObject4.getJSONObject(str4);
                                if (jSONObject6 == null) {
                                    string3 = jSONObject6.toString();
                                } else {
                                    string3 = JSONObjectInstrumentation.toString(jSONObject6);
                                }
                                sb10.append(string3);
                                str6 = str9;
                                OTLogger.a(str6, 4, sb10.toString());
                                String string115 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                q qVar4 = new q(pVar.c);
                                nVar2.b(qVar4.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string115);
                                pVar.s(pVar.d);
                                pVar.s(pVar.f);
                                pVar.s(pVar.e);
                                qVar4.a();
                                reInitiateLocalVariable();
                                oTPublishersHeadlessSDK = this;
                                str2 = str;
                                z3 = false;
                            } else {
                                str9 = "ConsentLogging";
                            }
                            if (z6) {
                                if (z6) {
                                    eVar5 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar5 = new e(context2, "OTT_DEFAULT_USER", 0);
                                }
                                if (a0.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string116 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sbA4 = u.a("activeprofileId = ", string116, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                                    strP2 = dVar2.p(string116);
                                    if (strP2 == null) {
                                        strP2 = dVar2.o();
                                    }
                                    y.a(sbA4, strP2, context2, 0, sharedPreferences2);
                                } else {
                                    i = 0;
                                }
                                com.onetrust.otpublishers.headless.Internal.Network.h hVar9 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                                String string117 = jSONObject4.getString(str5);
                                jSONObject5 = jSONObject4.getJSONObject(str4);
                                if (jSONObject5 == null) {
                                    string2 = jSONObject5.toString();
                                } else {
                                    string2 = JSONObjectInstrumentation.toString(jSONObject5);
                                }
                                hVar9.f(string117, 2, string2);
                                StringBuilder sb11 = new StringBuilder("ucp consent obj");
                                jSONObject6 = jSONObject4.getJSONObject(str4);
                                if (jSONObject6 == null) {
                                    string3 = jSONObject6.toString();
                                } else {
                                    string3 = JSONObjectInstrumentation.toString(jSONObject6);
                                }
                                sb11.append(string3);
                                str6 = str9;
                                OTLogger.a(str6, 4, sb11.toString());
                                String string118 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                q qVar5 = new q(pVar.c);
                                nVar2.b(qVar5.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string118);
                                pVar.s(pVar.d);
                                pVar.s(pVar.f);
                                pVar.s(pVar.e);
                                qVar5.a();
                                reInitiateLocalVariable();
                                oTPublishersHeadlessSDK = this;
                                str2 = str;
                                z3 = false;
                            } else {
                                nVar2 = nVar2;
                            }
                            OTLogger.a(str6, 4, sb11.toString());
                        } catch (JSONException e7) {
                            e = e7;
                            b0.a(e, new StringBuilder("Error while logging consent for UCP."), 5, str6);
                        }
                        com.onetrust.otpublishers.headless.Internal.Network.h hVar10 = new com.onetrust.otpublishers.headless.Internal.Network.h(context2);
                        String string119 = jSONObject4.getString(str5);
                        jSONObject5 = jSONObject4.getJSONObject(str4);
                        if (jSONObject5 == null) {
                            string2 = jSONObject5.toString();
                        } else {
                            string2 = JSONObjectInstrumentation.toString(jSONObject5);
                        }
                        hVar10.f(string119, 2, string2);
                        StringBuilder sb12 = new StringBuilder("ucp consent obj");
                        jSONObject6 = jSONObject4.getJSONObject(str4);
                        if (jSONObject6 == null) {
                            string3 = jSONObject6.toString();
                        } else {
                            string3 = JSONObjectInstrumentation.toString(jSONObject6);
                        }
                        sb12.append(string3);
                        str6 = str9;
                    } catch (JSONException e8) {
                        e = e8;
                        str6 = str9;
                    }
                    str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                    if (a0.a(Boolean.FALSE, (h.a ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string20 = sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb13 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                        String strP6 = dVar6.p(string20);
                        if (strP6 == null) {
                            strP6 = dVar6.o();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences10, n0.a(sb13, strP6, context5, 0));
                    }
                    if (!h.a) {
                        if (z15) {
                            sharedPreferences = hVar4;
                        } else {
                            sharedPreferences = sharedPreferences9;
                        }
                    } else if (z15) {
                        sharedPreferences = hVar4;
                    } else {
                        sharedPreferences = sharedPreferences9;
                    }
                    string = sharedPreferences.getString("OTT_CULTURE_COMMON_DATA", "");
                    if (d.v(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    context = pVar.c;
                    nVar = new com.onetrust.otpublishers.headless.Internal.Helper.n(context);
                    jSONObject2 = new JSONObject();
                    jSONObject3 = new JSONObject();
                    if (jSONObject.has("ConsentIntegration")) {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject("ConsentIntegration");
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString3 = jSONObjectOptJSONObject.optString("RequestInformation");
                            strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                            str7 = strOptString3;
                        } else {
                            strOptString = null;
                            str7 = null;
                        }
                        String str12 = strOptString;
                        sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        z7 = h.a;
                        if (z7) {
                            if (z7) {
                                eVar9 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar9 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string21 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                                str8 = str7;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string21);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string21);
                            }
                            i2 = 0;
                            z8 = true;
                            sharedPreferences4 = context.getSharedPreferences(str3, i2);
                            z9 = h.a;
                            if (z9) {
                                if (z9) {
                                    eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                                } else {
                                    eVar8 = new e(context, "OTT_DEFAULT_USER", i2);
                                }
                                if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string120 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                    sharedPreferences5 = sharedPreferences3;
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string120);
                                    StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                    strP4 = dVar4.p(string120);
                                    if (strP4 != null) {
                                        strP4 = dVar4.o();
                                    }
                                    sb14.append(strP4);
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb14.toString(), 0));
                                }
                                if (!h.a) {
                                    if (z8) {
                                        sharedPreferences6 = hVar3;
                                    } else {
                                        sharedPreferences6 = sharedPreferences5;
                                    }
                                } else if (z8) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences5;
                                }
                                string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                if (string4 == null) {
                                    string4 = "";
                                }
                                jSONObject2.put("identifier", string4);
                                jSONObject2.put("purposes", nVar.a());
                                jSONObject2.put("requestInformation", str8);
                                str5 = "consentApi";
                                jSONObject4 = jSONObject3;
                                jSONObject4.put(str5, str12);
                                str4 = "consentPayload";
                                jSONObject4.put(str4, jSONObject2);
                            } else {
                                aVar4 = aVar4;
                            }
                            sharedPreferences5 = sharedPreferences3;
                            if (h.a) {
                                eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string121 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb15 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strP3 = dVar3.p(string121);
                                if (strP3 != null) {
                                    strP3 = dVar3.o();
                                }
                                sb15.append(strP3);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb15.toString(), 0));
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences5;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences5;
                            }
                            string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string4 == null) {
                                string4 = "";
                            }
                            jSONObject2.put("identifier", string4);
                            jSONObject2.put("purposes", nVar.a());
                            jSONObject2.put("requestInformation", str8);
                            str5 = "consentApi";
                            jSONObject4 = jSONObject3;
                            jSONObject4.put(str5, str12);
                            str4 = "consentPayload";
                            jSONObject4.put(str4, jSONObject2);
                        } else {
                            str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        }
                        str8 = str7;
                        if (h.a) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (b.b(eVar6.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            hVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                            i2 = 0;
                            z8 = true;
                        } else {
                            aVar4 = null;
                            i2 = 0;
                            z8 = false;
                        }
                        sharedPreferences4 = context.getSharedPreferences(str3, i2);
                        z9 = h.a;
                        if (z9) {
                            if (z9) {
                                eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                            } else {
                                eVar8 = new e(context, "OTT_DEFAULT_USER", i2);
                            }
                            if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                String string122 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                                sharedPreferences5 = sharedPreferences3;
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string122);
                                StringBuilder sb16 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strP4 = dVar4.p(string122);
                                if (strP4 != null) {
                                    strP4 = dVar4.o();
                                }
                                sb16.append(strP4);
                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb16.toString(), 0));
                            }
                            if (!h.a) {
                                if (z8) {
                                    sharedPreferences6 = hVar3;
                                } else {
                                    sharedPreferences6 = sharedPreferences5;
                                }
                            } else if (z8) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences5;
                            }
                            string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string4 == null) {
                                string4 = "";
                            }
                            jSONObject2.put("identifier", string4);
                            jSONObject2.put("purposes", nVar.a());
                            jSONObject2.put("requestInformation", str8);
                            str5 = "consentApi";
                            jSONObject4 = jSONObject3;
                            jSONObject4.put(str5, str12);
                            str4 = "consentPayload";
                            jSONObject4.put(str4, jSONObject2);
                        } else {
                            aVar4 = aVar4;
                        }
                        sharedPreferences5 = sharedPreferences3;
                        if (h.a) {
                            eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar7 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string123 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb17 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strP3 = dVar3.p(string123);
                            if (strP3 != null) {
                                strP3 = dVar3.o();
                            }
                            sb17.append(strP3);
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, context.getSharedPreferences(sb17.toString(), 0));
                        }
                        if (!h.a) {
                            if (z8) {
                                sharedPreferences6 = hVar3;
                            } else {
                                sharedPreferences6 = sharedPreferences5;
                            }
                        } else if (z8) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences5;
                        }
                        string4 = sharedPreferences6.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                        if (string4 == null) {
                            string4 = "";
                        }
                        jSONObject2.put("identifier", string4);
                        jSONObject2.put("purposes", nVar.a());
                        jSONObject2.put("requestInformation", str8);
                        str5 = "consentApi";
                        jSONObject4 = jSONObject3;
                        jSONObject4.put(str5, str12);
                        str4 = "consentPayload";
                        jSONObject4.put(str4, jSONObject2);
                    } else {
                        str4 = "consentPayload";
                        str10 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        jSONObject4 = jSONObject3;
                        str5 = "consentApi";
                    }
                    nVar2 = nVar;
                    context2 = nVar2.a;
                    i = 0;
                    sharedPreferences2 = context2.getSharedPreferences(str10, 0);
                    z6 = h.a;
                    if (h.a) {
                        eVar4 = new e(context2, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar4 = new e(context2, "OTT_DEFAULT_USER", i);
                    }
                    if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string1110 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb18 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context2);
                        strP = dVar.p(string1110);
                        if (strP == null) {
                            strP = dVar.o();
                        }
                        y.a(sb18, strP, context2, 0, sharedPreferences2);
                    }
                    String string1111 = pVar.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                    q qVar6 = new q(pVar.c);
                    nVar2.b(qVar6.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string1111);
                    pVar.s(pVar.d);
                    pVar.s(pVar.f);
                    pVar.s(pVar.e);
                    qVar6.a();
                    reInitiateLocalVariable();
                    oTPublishersHeadlessSDK = this;
                    str2 = str;
                    z3 = false;
                }
                break;
            default:
                str2 = str;
                z3 = false;
                break;
        }
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        h.c = str2;
        if (!h.a) {
            new l0(oTPublishersHeadlessSDK.a).b(str2);
        }
        if (h.a || z3) {
            return;
        }
        new v(oTPublishersHeadlessSDK.a).m(str2, h.b, false, true);
    }

    public void saveRejectAll(boolean z) {
        if (h.a && !z) {
            this.b.h.b(0, false);
            saveCMPConsentValueForVendors(false, false);
        }
        if (!h.a) {
            this.b.m(false, false);
        }
        reInitiateLocalVariable();
    }

    @Keep
    public void setEnvironment(String str) {
        this.e = str;
        if (h.a) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            h.b = str;
        }
    }

    @Keep
    public void setFetchDataURL(String str) {
        this.f = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, OTCallback oTCallback, com.onetrust.otpublishers.headless.Internal.profile.d dVar) {
        String strA = dVar.a(oTSdkParams);
        if (!dVar.r(strA)) {
            dVar.s(dVar.a(oTSdkParams));
            OTLogger.a("MultiprofileConsent", 3, "Downloading the data for dsid = " + dVar.m());
            return true;
        }
        com.onetrust.otpublishers.headless.Internal.profile.e eVar = new com.onetrust.otpublishers.headless.Internal.profile.e(this.a);
        if (!eVar.a.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            String strM = dVar.m();
            OTLogger.a("MultiprofileConsent", 4, "Multi Profile Consent is disabled.");
            if (dVar.s(dVar.a(oTSdkParams)) <= 0 || strM == null || d.v(strM)) {
                return true;
            }
            com.onetrust.otpublishers.headless.Internal.Helper.v.a(eVar.a, "OT_MULTI_PROFILE_DELETE_ID", strM);
            return true;
        }
        int iQ = dVar.q();
        int i = eVar.a.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
        if (iQ < i) {
            w.a("setMultiProfileConfig: profile created and set to ", 3, strA, "MultiprofileConsent");
            dVar.s(dVar.a(oTSdkParams));
            return true;
        }
        OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
        OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iQ + ", multiProfileLimit = " + i);
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.a.getResources().getString(f.c), ""));
        return false;
    }

    @Keep
    public boolean setOTCache(OTCache oTCache) {
        Context context = this.a;
        if (!a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            return d.t(context, oTCache.getDataSubjectIdentifier());
        }
        String dataSubjectIdentifier = oTCache.getDataSubjectIdentifier();
        if (dataSubjectIdentifier == null) {
            OTLogger.a("OTCacheHandler", 4, "setDataSubjectIdentifier: Pass a valid identifier.");
            return false;
        }
        OTLogger.a("OTCacheHandler", 5, "This method is now deprecated and replaced with renameProfile().");
        if (d.v(dataSubjectIdentifier)) {
            return switchUserProfile(dataSubjectIdentifier);
        }
        return new com.onetrust.otpublishers.headless.Internal.profile.d(context).e(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(dataSubjectIdentifier).build());
    }

    @Keep
    public void setOTOfflineData(JSONObject jSONObject) {
        try {
            n.a(this.a, this, jSONObject);
            Context context = this.a;
            if (h.a) {
                h.k(context, true);
            } else {
                new g(context).k(true);
            }
        } catch (JSONException unused) {
            OTLogger.a("OTPublishersHeadlessSDK", 6, "Error on setting offline data.");
            OTLogger.a("OTPublishersHeadlessSDK", 3, "Setting OfflineDataSetFlag to false.");
            Context context2 = this.a;
            if (h.a) {
                h.k(context2, false);
            } else {
                new g(context2).k(false);
            }
        }
    }

    @Keep
    public boolean setOTUXParams(OTUXParams oTUXParams) {
        boolean z;
        Context context = this.a;
        if (oTUXParams.getUxParam() != null) {
            d.i(context, oTUXParams.getUxParam());
            z = true;
        } else {
            z = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            d.q(context, oTUXParams.getOTSDKTheme());
        }
        return z;
    }

    @Keep
    public void setupUI(androidx.appcompat.app.d dVar, int i) {
        callSetupUI(dVar, i, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    /* JADX WARN: Code duplicated, block: B:14:0x006c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:19:0x008e  */
    @Keep
    public boolean shouldShowBanner() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z = true;
        if (!h.a) {
            return showBannerReason() > -1;
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = h.a;
        if (z2) {
            if (a0.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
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
        return sharedPreferences.getBoolean("OT_CMP_SHOW_BANNER", false);
    }

    public int showBannerReason() {
        try {
            if (d.v(new g(this.a).x())) {
                return -1;
            }
            return new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).b(getLegacyBannerData());
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while computing show banner status,returning default value as false: "), 6, "OTPublishersHeadlessSDK");
            return -1;
        }
    }

    @Keep
    public void showBannerUI(androidx.appcompat.app.d dVar) {
        a(dVar, null);
    }

    @Keep
    public void showConsentPurposesUI(r rVar) {
        callShowConsentPreferencesUI(rVar, null);
    }

    @Keep
    public void showConsentUI(r rVar, int i, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        if (i != 0) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        if (h.a) {
            OTLogger.a("OneTrust", 2, "Rendering age gat UI.");
            com.onetrust.otpublishers.headless.UI.Helper.f.a(rVar, oTConfiguration, oTConsentUICallback);
        } else if (d.v(new g(this.a).x())) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.f.a(rVar, oTConfiguration, oTConsentUICallback);
        }
    }

    @Keep
    public void showPreferenceCenterUI(androidx.appcompat.app.d dVar) {
        callShowPreferenceCenterUI(dVar, null);
    }

    public void startOtSdkNetworkCall(String str, String str2, String str3, OTCallback oTCallback) {
        if (!d.D(str3)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, this.a.getResources().getString(f.x));
        }
        if (!h.a) {
            new com.onetrust.otpublishers.headless.Internal.Network.h(this.a).i(str, str2, str3, oTCallback, this.e, this.f, this);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.api.b bVar = new com.onetrust.otpublishers.headless.cmp.api.b(this.a);
        String str4 = h.b;
        Intrinsics.checkNotNullParameter(str4, "environment");
        bVar.e(bVar.a, null, new com.onetrust.otpublishers.headless.cmp.api.h(bVar, str4, oTCallback));
    }

    @Keep
    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    @Deprecated
    public boolean switchUserProfile(String str) {
        boolean zL = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).l(str, this, null, false, this.e, this.f);
        if (zL) {
            reInitiateLocalVariable();
        }
        return zL;
    }

    public void updateAllSDKConsentStatus(JSONArray jSONArray, boolean z) {
        r0 r0Var = this.b;
        if (h.a) {
            r0Var.h.e(jSONArray, z);
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Helper.l lVar = r0Var.g;
        String string = lVar.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (d.v(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string2 = jSONArray.get(i).toString();
                if (jSONObject.has(string2) && 2 != jSONObject.getInt(string2)) {
                    lVar.c.put(string2, z ? 1 : 0);
                }
            }
            OTLogger.a("SdkListHelper", 4, "Updated All SDK status for  - " + lVar.c);
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while updating all sdk status "), 6, "SdkListHelper");
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(String str, boolean z) {
        updateAllVendorsConsentLocal(str, z, false);
    }

    @Keep
    public void updatePurposeConsent(String str, boolean z) {
        OTLogger.a("OTPublishersHeadlessSDK", 2, "updatePurposeConsent");
        if (this.b.r(str, z)) {
            OTLogger.a("OTPublishersHeadlessSDK", 2, "updated purpose consent - " + str + " status - " + z + "\n");
            try {
                OTLogger.a("OTPublishersHeadlessSDK", 2, "updating general vendor status");
                this.b.f(str, z, this.c, this);
            } catch (Exception unused) {
                OTLogger.a("OTPublishersHeadlessSDK", 6, "Error on updating general vendor status.");
            }
        }
    }

    @Keep
    public void updatePurposeLegitInterest(String str, boolean z) {
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid ID " + str + " passed to update Purpose LegitInterest");
            return;
        }
        r0 r0Var = this.b;
        if (h.a) {
            r0Var.h.g(str, z);
            return;
        }
        try {
            if (!new JSONObject(r0Var.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(com.onetrust.otpublishers.headless.Internal.Helper.f.r(str))) {
                OTLogger.a("CustomGroupDetails", 5, "Legitimate Interest value not updated for Purpose ".concat(str));
                return;
            }
            r0Var.c.put(str, z ? 1 : 0);
            OTLogger.a("CustomGroupDetails", 4, "Legitimate Interest value updated for Purpose " + str + " with value : " + z);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("error in updating purpose legitimate interest status. err = "), 6, "CustomGroupDetails");
        }
    }

    public void updateSDKConsentStatus(String str, boolean z) {
        r0 r0Var = this.b;
        if (h.a) {
            r0Var.h.h(str, z);
        } else {
            r0Var.g.i(str, z);
        }
    }

    @Keep
    public void updateUCPurposeConsent(String str, boolean z) {
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Purposes");
        } else {
            this.d.j(str, z);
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
            if (d.v(str2)) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            } else {
                this.c.updateVendorConsentStatus(str, str2, z);
                return;
            }
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            String str3 = "GeneralVendors";
            if (d.v(str2)) {
                OTLogger.a("GeneralVendors", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = h.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.h hVar = null;
            if (z4) {
                if (a0.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    } else {
                        if (h.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (!h.a && z2) {
                    sharedPreferences2 = aVar;
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                    if (!h.a && z2) {
                        sharedPreferences3 = aVar;
                    } else if (z2) {
                        sharedPreferences3 = hVar;
                    }
                    if (sharedPreferences3.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                        this.c.updateVendorConsentStatus(str, str2, z);
                        return;
                    }
                }
                OTLogger.a(str3, 5, "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
            }
            str3 = "GeneralVendors";
            if (a0.a(Boolean.FALSE, (h.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                z2 = true;
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            } else {
                if (z3) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            }
            if (!h.a) {
                if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
            } else if (z2) {
                sharedPreferences2 = hVar;
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                if (!h.a) {
                    if (z2) {
                        sharedPreferences3 = hVar;
                    }
                } else if (z2) {
                    sharedPreferences3 = hVar;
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

    @Keep
    public void setupUI(r rVar, int i) {
        callSetupUI(rVar, i, null);
    }

    @Keep
    public void showBannerUI(r rVar) {
        a(rVar, null);
    }

    @Keep
    public void showPreferenceCenterUI(r rVar) {
        callShowPreferenceCenterUI(rVar, null);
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
    public void refreshUI(r rVar) {
        if (h.a) {
            return;
        }
        m.A(rVar);
    }

    @Keep
    public void setupUI(r rVar, int i, OTConfiguration oTConfiguration) {
        callSetupUI(rVar, i, oTConfiguration);
    }

    public void showBannerUI(r rVar, OTConfiguration oTConfiguration) {
        a(rVar, oTConfiguration);
    }

    @Keep
    public void showPreferenceCenterUI(r rVar, OTConfiguration oTConfiguration) {
        callShowPreferenceCenterUI(rVar, oTConfiguration);
    }

    @Keep
    public void switchUserProfile(String str, OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        Context context = this.a;
        if (h.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (dVar.l(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f)) {
            reInitiateLocalVariable();
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z) {
        this.c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z, false);
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2) {
        if (!d.v(str2) && !d.v(str)) {
            return this.d.a(str, str2);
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
            b0.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, boolean z) {
        if (!d.v(str2) && !d.v(str)) {
            if (getUCPurposeConsent(str2) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
                return;
            }
            this.d.w(str.trim() + str2.trim(), str, z);
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Topics");
    }

    @Keep
    @Deprecated
    public void updateVendorLegitInterest(String str, boolean z) {
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (!h.a) {
                if (getDomainGroupData().isNull("LegIntSettings")) {
                    return;
                }
                if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                    this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
                    return;
                }
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
                return;
            }
            this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("Error while checking LI feature toggle"), 6, "OTPublishersHeadlessSDK");
        }
    }

    @Keep
    public void deleteProfile(String str, OTCallback oTCallback) {
        e eVar;
        if (str != null && !d.v(str)) {
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
            Context context = this.a;
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            dVar.i(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f);
            reInitiateLocalVariable();
            return;
        }
        OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.a.getResources().getString(f.q), ""));
    }

    @Keep
    public void renameProfile(OTRenameProfileParams oTRenameProfileParams, OTCallback oTCallback) {
        if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).e(oTRenameProfileParams)) {
            this.b = new r0(this.a);
            reInitVendorArray();
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.a.getResources().getString(f.t), ""));
            return;
        }
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.a.getResources().getString(f.s), ""));
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2, String str3) {
        if (!d.v(str3) && !d.v(str2) && !d.v(str)) {
            return this.d.b(str, str3, str2);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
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
    public void addEventListener(r rVar, OTEventListener oTEventListener) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(rVar, "OTPublishersHeadlessSDK")) {
            OTLogger.a("OneTrust", 5, "addEventListener: activity passed - null");
            return;
        }
        addEventListener(oTEventListener);
        a aVar = this.g;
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
            Fragment fragmentO0 = d.l(rVar, str) ? rVar.getSupportFragmentManager().o0(str) : null;
            if (fragmentO0 instanceof i0) {
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                ((i0) fragmentO0).d = aVar;
            }
            if (fragmentO0 instanceof e1) {
                ((e1) fragmentO0).C = aVar;
            }
            if (fragmentO0 instanceof b1) {
                ((b1) fragmentO0).Y = aVar;
            }
            if (fragmentO0 instanceof v2) {
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                ((v2) fragmentO0).c = aVar;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Keep
    public void updatePurposeConsent(String str, boolean z, boolean z2) {
        if (z2) {
            r0 r0Var = this.b;
            OTVendorUtils oTVendorUtils = this.c;
            if (r0Var.r(str, z)) {
                if (d.v(r0Var.f)) {
                    try {
                        r0Var.f = r0Var.l();
                    } catch (JSONException unused) {
                        OTLogger.a("CustomGroupDetails", 6, "Error on creating valid consent able parent child map.");
                    }
                }
                String str2 = r0Var.f;
                if (!d.v(str2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        boolean z3 = false;
                        if (jSONObject.has(str)) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.get(i).toString();
                                r0Var.r(string, z);
                                r0Var.e(string, z);
                            }
                        } else {
                            String strA = r0Var.a(str);
                            if (strA != null && !d.v(strA)) {
                                JSONArray jSONArray2 = jSONObject.getJSONArray(strA);
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= jSONArray2.length()) {
                                        z3 = true;
                                        break;
                                    } else if (r0Var.k(jSONArray2.get(i2).toString()) != 1) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                                r0Var.r(strA, z3);
                            }
                        }
                    } catch (JSONException e) {
                        b0.a(e, new StringBuilder("Error on getting parent child JSON. Error message = "), 6, "CustomGroupDetails");
                    }
                }
                try {
                    r0Var.f(str, z, oTVendorUtils, this);
                    return;
                } catch (Exception unused2) {
                    OTLogger.a("CustomGroupDetails", 6, "Error on updating general vendor status.");
                    return;
                }
            }
            return;
        }
        updatePurposeConsent(str, z);
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, String str3, boolean z) {
        if (!d.v(str3) && !d.v(str2) && !d.v(str)) {
            if (getUCPurposeConsent(str3) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
                return;
            }
            if (h.a) {
                this.d.g(str3, str, z);
                return;
            }
            this.d.f(str2, str.trim() + str3.trim() + str2.trim(), str, z);
            return;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Custom Preference Options");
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
            if (h.a) {
                return this.c.getCMPVendorDetails(this.a, OTVendorListMode.IAB, String.valueOf(i), OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
            }
            return com.onetrust.otpublishers.headless.Internal.Helper.r.a(i, this.a, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
        } catch (JSONException e) {
            b0.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    @Keep
    public JSONObject getVendorListData(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        JSONObject jSONObject;
        e eVar3;
        e eVar4;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = h.a;
        if (z2) {
            if (z2) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (h.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = h.a;
        if (z3) {
            if (z3) {
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (h.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (h.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            boolean z4 = h.a;
            if (z4) {
                jSONObject = new com.onetrust.otpublishers.headless.cmp.a(this.a).k();
            } else {
                if (z4 && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string3 = sharedPreferences.getString("OT_GENERAL_VENDORS", "");
                if (!d.v(string3)) {
                    try {
                        jSONObject = new JSONObject(string3);
                    } catch (JSONException e) {
                        g0.a("Something went wrong while parsing savedGeneral Vendors: ", e, 3, "GeneralVendors");
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
            }
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Saved General Vendors : " + jSONObject);
            return jSONObject;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            boolean z5 = h.a;
            if (z5) {
                return new com.onetrust.otpublishers.headless.cmp.a(this.a).p();
            }
            if (z5 && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            try {
                String string4 = sharedPreferences.getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                if (d.v(string4)) {
                    return null;
                }
                return new JSONObject(string4);
            } catch (JSONException e2) {
                b0.a(e2, new StringBuilder("error while getting culture data json on getActiveGoogleVendors, err: "), 6, "OneTrust");
                return null;
            }
        }
        return getVendorListData();
    }

    @Keep
    @Deprecated
    public void updateVendorConsent(String str, boolean z) {
        if (d.v(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    /* JADX WARN: Code duplicated, block: B:43:0x0130  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134  */
    /* JADX WARN: Code duplicated, block: B:46:0x013b  */
    /* JADX WARN: Code duplicated, block: B:49:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0115, please report this as an issue */
    @Keep
    public int getConsentStatusForGroupId(String str, String str2) {
        int i;
        e eVar;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        boolean z2;
        e eVar2;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        e eVar3;
        e eVar4;
        if (d.v(str)) {
            w.a("Invalid custom group Id passed - ", 4, str, "OTPublishersHeadlessSDK");
            return -1;
        }
        if (h.a) {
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
                if (a0.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = u.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strP = dVar.p(string6);
                    if (strP == null) {
                        strP = dVar.o();
                    }
                    i2 = 0;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sbA, strP, context, 0));
                } else {
                    i = 0;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
                z = h.a;
                hVar = null;
                if (!z) {
                    if (z) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                    }
                    if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                    } else {
                        if (h.a) {
                            z2 = false;
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar = null;
                            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                if (!h.a && z3) {
                    sharedPreferences = aVar;
                } else if (z3) {
                    sharedPreferences = hVar;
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
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strP2 = dVar2.p(string8);
                if (strP2 == null) {
                    strP2 = dVar2.o();
                }
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, n0.a(sb, strP2, context, 0));
            } else {
                i2 = 0;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = h.a;
            hVar = null;
            if (!z) {
                if (z) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (a0.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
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
                    if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!h.a) {
                if (z3) {
                    sharedPreferences = hVar;
                }
            } else if (z3) {
                sharedPreferences = hVar;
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
            Intrinsics.checkNotNullParameter(str, "groupId");
            if (jSONObject2.has(str)) {
                return jSONObject2.optBoolean(str) ? 1 : 0;
            }
            if (jSONObject.has(str)) {
                return jSONObject.getInt(str);
            }
            return -1;
        }
        int iB = new g(this.a).b(str);
        return iB == -1 ? "active".equalsIgnoreCase(str2) ? 1 : 0 : iB;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    public final void a(r rVar, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        JSONObject jSONObject;
        e eVar2;
        if (!d.v(new g(this.a).x()) && !h.a) {
            com.onetrust.otpublishers.headless.UI.Helper.g.a(rVar, this.g, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED)), this);
            return;
        }
        if (h.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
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
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (h.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (h.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (h.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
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
            if (!com.onetrust.otpublishers.headless.Internal.a.d(jSONObject)) {
                com.onetrust.otpublishers.headless.UI.Helper.g.a(rVar, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, true), this);
                return;
            }
        }
        OTLogger.a("OneTrust", 6, this.a.getString(f.w));
    }
}
