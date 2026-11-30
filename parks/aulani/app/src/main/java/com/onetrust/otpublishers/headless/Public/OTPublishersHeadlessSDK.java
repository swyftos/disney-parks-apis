package com.onetrust.otpublishers.headless.Public;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.ble.util.GattErrors;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Event.a;
import com.onetrust.otpublishers.headless.Internal.Helper.A;
import com.onetrust.otpublishers.headless.Internal.Helper.C0152b;
import com.onetrust.otpublishers.headless.Internal.Helper.C0153c;
import com.onetrust.otpublishers.headless.Internal.Helper.C0154d;
import com.onetrust.otpublishers.headless.Internal.Helper.C0155e;
import com.onetrust.otpublishers.headless.Internal.Helper.C0156f;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Helper.C0164n;
import com.onetrust.otpublishers.headless.Internal.Helper.C0168s;
import com.onetrust.otpublishers.headless.Internal.Helper.E;
import com.onetrust.otpublishers.headless.Internal.Helper.G;
import com.onetrust.otpublishers.headless.Internal.Helper.K;
import com.onetrust.otpublishers.headless.Internal.Helper.M;
import com.onetrust.otpublishers.headless.Internal.Helper.N;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Internal.Helper.P;
import com.onetrust.otpublishers.headless.Internal.Helper.Q;
import com.onetrust.otpublishers.headless.Internal.Helper.S;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Models.c;
import com.onetrust.otpublishers.headless.Internal.Preferences.e;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import com.onetrust.otpublishers.headless.Internal.b;
import com.onetrust.otpublishers.headless.Internal.d;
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
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.f;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.I;
import com.onetrust.otpublishers.headless.UI.UIProperty.y;
import com.onetrust.otpublishers.headless.UI.fragment.C0206b;
import com.onetrust.otpublishers.headless.UI.fragment.C0215k;
import com.onetrust.otpublishers.headless.UI.fragment.L;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0212h;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0213i;
import com.onetrust.otpublishers.headless.UI.fragment.ViewOnClickListenerC0214j;
import com.onetrust.otpublishers.headless.UI.fragment.r;
import com.onetrust.otpublishers.headless.UI.fragment.s;
import com.onetrust.otpublishers.headless.UI.fragment.u;
import com.onetrust.otpublishers.headless.cmp.api.k;
import com.onetrust.otpublishers.headless.cmp.api.o;
import com.onetrust.otpublishers.headless.cmp.g;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentModeData;
import com.onetrust.otpublishers.headless.gcm.consent.OTGoogleConsentType;
import com.onetrust.otpublishers.headless.gcm.consent.OTSDKStatus;
import java.util.ArrayList;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";
    public final Context a;
    public x b;
    public OTVendorUtils c;
    public O d;
    public String e;
    public String f;
    public final a g;

    public OTPublishersHeadlessSDK(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new x(applicationContext);
        this.c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        this.g = new a();
        this.d = new O(applicationContext);
    }

    public static void enableCMPFlow(boolean z) {
        g.a = z;
    }

    public static void enableOTSDKLog(int i) {
        OTLogger.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0202  */
    /* JADX WARN: Code duplicated, block: B:83:0x0209  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b  */
    /* JADX WARN: Code duplicated, block: B:87:0x022a  */
    public final void a(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        boolean multiProfileConfig;
        boolean z2;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z3;
        h hVar;
        OTProfileSyncParams otProfileSyncParams;
        long jA;
        if (d.d(str) || d.d(str2)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.a.getResources().getString(R.string.err_ott_empty_parameters), ""));
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.a).b();
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context);
        String str4 = EndpointInfo.UNPERSONALIZED_ENDPOINT_ID;
        if (oTSdkParams != null && b.b(oTSdkParams.getCreateProfile()) && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null && b.b(otProfileSyncParams.getSyncProfile()) && !d.d(otProfileSyncParams.getSyncProfileAuth())) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!d.d(identifier)) {
                e eVar2 = g.a ? new e(context, ".OT_CMP_DEFAULT_USER") : new e(context, "OTT_DEFAULT_USER");
                e eVar3 = eVar2;
                String string = eVar2.b().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                String string2 = eVar3.b().getString("OT_ACTIVE_PROFILE_ID", "");
                if (g.a) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    jA = com.onetrust.otpublishers.headless.cmp.preference.a.C0031a.a(new e(context, ".OT_CMP_DEFAULT_USER"));
                } else {
                    String string3 = gVar.a.b().getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    jA = d.d(string3) ? 0L : Long.parseLong(string3);
                }
                if (jA > 0 && !d.d(string2) && string2 != null && !d.d(string) && string2.equalsIgnoreCase(string) && !identifier.equalsIgnoreCase(string)) {
                    str4 = AdobeNotificationTrackingHelper.ACTION_OPENED;
                } else if (jA > 0 && !d.d(string2) && identifier.equalsIgnoreCase(string2)) {
                    String string4 = eVar3.b().getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
                    String string5 = eVar3.b().getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    String string6 = eVar3.b().getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                    if (!b.b(string4) || !b.b(string5) || d.d(string6)) {
                        str4 = AdobeNotificationTrackingHelper.ACTION_CLICKED;
                    }
                }
            }
        }
        gVar.c(str4);
        d.a(this.a, str, str2, str3, this);
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        if (d.d(dVar.c()) || dVar.e() == 0) {
            OTLogger.a("MultiprofileConsent", 3, "Setting first profile configuration.");
            if (dVar.f(dVar.a(oTSdkParams)) >= 0 && !dVar.f()) {
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,calling enableMultiProfile.");
                new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b();
                OTLogger.a("multiProfileEnabled", 3, "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            multiProfileConfig = setMultiProfileConfig(oTSdkParams, oTCallback, dVar);
        }
        if (multiProfileConfig) {
            d.a(this.a, oTSdkParams, z);
            d.k(this.a);
            if (!g.a || oTSdkParams == null) {
                z2 = false;
            } else {
                String uCPurposeFlowEnabled = oTSdkParams.getUCPurposeFlowEnabled();
                Context context2 = this.a;
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                boolean z4 = g.a;
                if (z4) {
                    if (C0158h.a(Boolean.FALSE, (z4 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string7);
                        z3 = true;
                    } else {
                        if (g.a) {
                            eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar = new h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z3 = true;
                            aVar = null;
                        } else {
                            aVar = null;
                            z3 = false;
                        }
                    }
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        z3 = false;
                        hVar = null;
                    }
                }
                if (g.a && z3) {
                    sharedPreferences = aVar;
                } else if (z3) {
                    sharedPreferences = hVar;
                }
                g.a(uCPurposeFlowEnabled, sharedPreferences);
                z2 = false;
                if (sharedPreferences.getBoolean("OT_CMP_UC_PURPOSE_FLOW_ENABLED", false)) {
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
                    boolean z5 = activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
                    C0155e.a("isConnected = ", z5, 4, "NWUtils");
                    if (z5) {
                        new o(this.a).a(oTCallback);
                        return;
                    }
                }
            }
            if (z) {
                OTLogger.a("OTPublishersHeadlessSDK", 4, "Loading offline data.");
                if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(this, oTCallback)) {
                    reInitiateLocalVariable();
                    return;
                }
                return;
            }
            NetworkInfo activeNetworkInfo2 = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean z6 = (activeNetworkInfo2 == null || !activeNetworkInfo2.isConnectedOrConnecting()) ? z2 : true;
            C0155e.a("isConnected = ", z6, 4, "NWUtils");
            loadData(str, str2, str3, oTCallback, z6);
        }
    }

    public void addEventListener(OTEventListener oTEventListener) {
        a aVar = this.g;
        aVar.getClass();
        OTLogger.a("EventListenerSetter", 3, "clear OTEventListener.");
        aVar.a.clear();
        a aVar2 = this.g;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a("EventListenerSetter", 3, "OtEventListener set with null called.");
        } else {
            OTLogger.a("EventListenerSetter", 3, "Add OtEventListener, value = " + oTEventListener);
            aVar2.a.add(oTEventListener);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0062  */
    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    public void appendCustomDataElements(JSONObject jSONObject) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        c cVar = new c(this.a);
        if (!g.a) {
            C0157g.a(jSONObject, cVar.b.b().edit(), "OT_DS_DATA_ELEMENT_OBJECT");
            return;
        }
        Context context = cVar.c;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        C0157g.a(jSONObject, sharedPreferences.edit(), "OT_DS_DATA_ELEMENT_OBJECT");
    }

    public void callSetupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        int iShowBannerReason = showBannerReason();
        OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(iShowBannerReason, OTUIDisplayReason.getResponseMessage(iShowBannerReason));
        int i2 = iShowBannerReason + 100;
        OTUIDisplayReason oTUIDisplayReason2 = new OTUIDisplayReason(i2, OTUIDisplayReason.getResponseMessage(i2));
        if (g.a) {
            if (i == 0 && shouldShowBanner()) {
                f.a(fragmentActivity, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, true), this);
            }
            if (i == 1 && shouldShowBanner()) {
                com.onetrust.otpublishers.headless.UI.Helper.h.a(fragmentActivity, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, false), this);
                return;
            }
            return;
        }
        if (iShowBannerReason > -1 && i == 0) {
            f.a(fragmentActivity, this.g, oTConfiguration, oTUIDisplayReason, this);
        } else if (iShowBannerReason > -1 && i == 1) {
            com.onetrust.otpublishers.headless.UI.Helper.h.a(fragmentActivity, this.g, oTConfiguration, oTUIDisplayReason2, this);
        } else {
            OTLogger.a("OneTrust", 5, "Not Showing UI, this could be because the consent has been taken already or its configured not to show UI.");
            new com.onetrust.otpublishers.headless.Internal.syncnotif.c().a(fragmentActivity, oTConfiguration, this);
        }
    }

    public void callShowConsentPreferencesUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        com.onetrust.otpublishers.headless.UI.UIProperty.x xVarA;
        if (d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h()) && !g.a) {
            OTLogger.a("OneTrust", 6, this.a.getString(R.string.str_ot_renderui_error_msg));
            return;
        }
        try {
            y yVar = new y(fragmentActivity);
            if (g.a) {
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                xVarA = com.onetrust.otpublishers.headless.cmp.e.a((Context) fragmentActivity);
            } else {
                xVarA = yVar.a(getUcpHandler(), 22);
            }
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error in getting consent preferences data :"), 6, "OneTrust");
            xVarA = null;
        }
        if (d.a(fragmentActivity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
            return;
        }
        if (xVarA != null && b.b(xVarA.a)) {
            if (xVarA.h.size() > 0) {
                if (!g.a) {
                    s sVar = new s();
                    Bundle bundle = new Bundle();
                    bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                    sVar.setArguments(bundle);
                    sVar.m = this;
                    try {
                        sVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                    } catch (IllegalStateException e2) {
                        OTLogger.a("OneTrust", 3, "Activity in illegal state to add a UCP fragment " + e2);
                        com.onetrust.otpublishers.headless.UI.Helper.g.a(fragmentActivity, sVar);
                    }
                    OTLogger.a("OneTrust", 4, "Showing Consent Preferences");
                    return;
                }
                int i = com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a.o;
                Intrinsics.checkNotNullParameter(OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG, "fragmentTag");
                Intrinsics.checkNotNullParameter(this, "otPublishersHeadlessSDK1");
                com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar = new com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a();
                Bundle bundle2 = new Bundle();
                bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                aVar.setArguments(bundle2);
                Intrinsics.checkNotNullParameter(this, "otPublishersHeadlessSDK");
                aVar.k = this;
                try {
                    aVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                } catch (IllegalStateException e3) {
                    OTLogger.a("OneTrust", 3, "Activity in illegal state to add a UCP fragment " + e3);
                    com.onetrust.otpublishers.headless.UI.Helper.g.a(fragmentActivity, aVar);
                }
                OTLogger.a("OTCMP", 4, "Showing Consent Preferences");
                return;
            }
            OTLogger.a("OneTrust", 6, "Please enable to Universal Consent Purposes from Template Configuration and add purposes to display the UC Purposes Preference Center.");
        }
        OTLogger.a("OneTrust", 6, "Consent Preferences UI is not configured to show for this app id.\n Please enable it from admin UI and try again");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008b  */
    /* JADX WARN: Code duplicated, block: B:18:0x008f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
    public void callShowPreferenceCenterUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        if (!d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h())) {
            com.onetrust.otpublishers.headless.UI.Helper.h.a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED)), this);
            return;
        }
        if (g.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z = g.a;
            boolean z2 = true;
            if (z) {
                if (C0158h.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z2 = false;
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z2 = false;
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z2) {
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
            if (!com.onetrust.otpublishers.headless.Internal.a.a((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3))) {
                com.onetrust.otpublishers.headless.UI.Helper.h.a(fragmentActivity, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, false), this);
                return;
            }
        }
        OTLogger.a("OneTrust", 6, this.a.getString(R.string.str_ot_renderui_error_msg));
    }

    public void clearOTSDKConfigurationData() {
        new e(this.a, "OT_SDK_APP_CONFIGURATION", 0).a();
    }

    public void clearOTSDKData() {
        d.j(this.a);
        reInitiateLocalVariable();
    }

    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || d.d(str)) {
            OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zA = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(str, this, null, false, this.e, this.f);
        reInitiateLocalVariable();
        return zA;
    }

    public void dismissUI(FragmentActivity fragmentActivity) {
        if (!isOTUIPresent(fragmentActivity)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "No OneTrust UI is present.");
            return;
        }
        try {
            if (d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                C0206b c0206bFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (c0206bFindFragmentByTag instanceof C0206b) {
                    c0206bFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0213i) {
                    ((ViewOnClickListenerC0213i) fragmentFindFragmentByTag).dismiss();
                }
                if (fragmentFindFragmentByTag instanceof com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f) {
                    ((com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.f) fragmentFindFragmentByTag).dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag2 instanceof ViewOnClickListenerC0212h) {
                    ((ViewOnClickListenerC0212h) fragmentFindFragmentByTag2).dismiss();
                }
                if (fragmentFindFragmentByTag2 instanceof com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e) {
                    ((com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e) fragmentFindFragmentByTag2).dismiss();
                }
                if (fragmentFindFragmentByTag2 instanceof I) {
                    ((I) fragmentFindFragmentByTag2).dismiss();
                }
                if (fragmentFindFragmentByTag2 instanceof H) {
                    ((H) fragmentFindFragmentByTag2).dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                u uVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (uVarFindFragmentByTag instanceof u) {
                    uVarFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                L lFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (lFindFragmentByTag instanceof L) {
                    lFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                C0215k c0215kFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (c0215kFindFragmentByTag instanceof C0215k) {
                    c0215kFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                ViewOnClickListenerC0214j viewOnClickListenerC0214jFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (viewOnClickListenerC0214jFindFragmentByTag instanceof ViewOnClickListenerC0214j) {
                    viewOnClickListenerC0214jFindFragmentByTag.dismiss();
                }
            }
            if (d.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                r rVarFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (rVarFindFragmentByTag instanceof r) {
                    rVarFindFragmentByTag.dismiss();
                }
            }
            n.a(fragmentActivity);
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Something went wrong while closing UI: "), 6, "UIUtils");
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:15:0x0074  */
    /* JADX WARN: Code duplicated, block: B:16:0x007a  */
    /* JADX WARN: Code duplicated, block: B:19:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    public void fetchBannerCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        if (!isSDKInitialized()) {
            Context context = this.a;
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(context);
            Intrinsics.checkNotNullParameter("", AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            aVar2.a(context, (LifecycleOwner) null, new com.onetrust.otpublishers.headless.cmp.api.g(aVar2, "", oTCallback));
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
            boolean z2 = g.a;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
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
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Banner data retrieved", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)));
        }
    }

    public int getAgeGatePromptValue() {
        Context context = this.a;
        int i = (g.a ? new e(context, ".OT_CMP_DEFAULT_USER") : new e(context, "OTT_DEFAULT_USER")).b().getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a("AgeGateConsentHandler", 3, "Age Gate Consent status :" + i);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public JSONObject getBannerData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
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
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Banner Data: " + (!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)));
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    @Deprecated
    public JSONObject getCommonData() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    /* JADX WARN: Code duplicated, block: B:38:0x011e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0122  */
    /* JADX WARN: Code duplicated, block: B:41:0x0129  */
    /* JADX WARN: Code duplicated, block: B:44:0x013b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01da A[RETURN] */
    public int getConsentStatusForGroupId(String str) {
        int i;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        h hVar;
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
        if (!g.a) {
            return new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).a(str);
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
        boolean z4 = g.a;
        if (z4) {
            if (C0158h.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD = dVar.d(string6);
                if (strD == null) {
                    strD = dVar.d();
                }
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD, context, 0));
            } else {
                i = 0;
            }
            boolean z5 = g.a;
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = g.a;
            hVar = null;
            if (z) {
                if (z) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                } else {
                    if (g.a) {
                        z2 = false;
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                z3 = true;
            } else {
                if (g.a) {
                    z2 = false;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!g.a && z3) {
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
        if (C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strD2 = dVar2.d(string8);
            if (strD2 == null) {
                strD2 = dVar2.d();
            }
            i2 = 0;
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD2, context, 0));
        } else {
            i2 = 0;
        }
        boolean z6 = g.a;
        sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
        z = g.a;
        hVar = null;
        if (z) {
            if (g.a) {
                z2 = false;
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                z2 = false;
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string9);
            } else {
                if (g.a) {
                    z2 = false;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            z3 = true;
        }
        if (!g.a) {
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

    public int getConsentStatusForSDKId(String str) {
        x xVar = this.b;
        return g.a ? xVar.h.a(str) : xVar.g.a(str, false);
    }

    public String getCurrentActiveProfile() {
        Context context = this.a;
        return (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @Deprecated
    public JSONObject getDomainGroupData() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning culture domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    @Deprecated
    public JSONObject getDomainInfo() {
        Context context = this.a;
        e eVar = new e(context, "OTT_DEFAULT_USER");
        new e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OTT_DOMAIN_DATA", "");
        if (!d.d(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
            }
        }
        return new JSONObject();
    }

    public OTGeolocationModel getLastDataDownloadedLocation() {
        return new A(this.a).a(2);
    }

    public OTGeolocationModel getLastUserConsentedLocation() {
        return new A(this.a).a(3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:102:0x022f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0235  */
    /* JADX WARN: Code duplicated, block: B:106:0x0246  */
    /* JADX WARN: Code duplicated, block: B:107:0x0251  */
    /* JADX WARN: Code duplicated, block: B:116:0x029b  */
    /* JADX WARN: Code duplicated, block: B:118:0x029f  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:15:0x0067  */
    /* JADX WARN: Code duplicated, block: B:18:0x0078  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c5 A[PHI: r10
  0x01c5: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:82:0x01b5, B:84:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    @Deprecated
    public JSONObject getLegacyBannerData() throws JSONException {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        e eVar2;
        e eVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zOptBoolean;
        String strOptString = "";
        boolean z4 = true;
        boolean z5 = false;
        if (!g.a) {
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z6 = g.a;
            if (z6) {
                if (C0158h.a(Boolean.FALSE, (z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                        z4 = false;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
            boolean z7 = g.a;
            if (z7) {
                if (C0158h.a(Boolean.FALSE, (z7 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                } else {
                    if (g.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (g.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            boolean z8 = g.a;
            if (g.a && z4) {
                sharedPreferences = aVar;
            } else if (z4) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OTT_BANNER_DATA", null);
            if (d.d(string3)) {
                return null;
            }
            return new JSONObject(string3);
        }
        Context context2 = this.a;
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z9 = g.a;
        if (z9) {
            if (C0158h.a(Boolean.FALSE, (z9 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences3, string4);
                hVar2 = null;
            } else {
                if (g.a) {
                    eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    aVar2 = null;
                    hVar2 = null;
                    z = false;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar3 = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new h(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z = true;
            } else {
                aVar2 = null;
                hVar2 = null;
                z = false;
            }
        }
        if (g.a && z) {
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
                    if (!d.d(strOptString3)) {
                        jSONObject2.put("BannerAdditionalDescPlacement", strOptString3);
                    }
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("logo");
                if (jSONObjectOptJSONObject4 != null && jSONObjectOptJSONObject4.has("logoVoiceOverText")) {
                    jSONObject2.put("BannerLogoAriaLabel", jSONObjectOptJSONObject4.optString("logoVoiceOverText", ""));
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObjectOptJSONObject5 != null) {
                    JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("title");
                    if (jSONObjectOptJSONObject6 != null) {
                        jSONObject2.put("BannerTitle", jSONObjectOptJSONObject6.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("description");
                    if (jSONObjectOptJSONObject7 != null) {
                        jSONObject2.put("AlertNoticeText", jSONObjectOptJSONObject7.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject5.optJSONObject("dpdTitle");
                    if (jSONObjectOptJSONObject8 != null) {
                        jSONObject2.put("BannerDPDTitle", jSONObjectOptJSONObject8.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                    }
                    JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject5.optJSONObject("dpdDescription");
                    if (jSONObjectOptJSONObject9 != null) {
                        jSONObject2.put("BannerDPDDescription", jSONObjectOptJSONObject9.optString(MessagingConstants.ContentCard.UIKeys.TEXT));
                    }
                }
                JSONObject jSONObjectOptJSONObject10 = jSONObjectOptJSONObject2.optJSONObject("buttons");
                if (jSONObjectOptJSONObject10 != null) {
                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES);
                    if (jSONObjectOptJSONObject11 != null) {
                        String strOptString4 = jSONObjectOptJSONObject11.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                        if (d.d(strOptString4)) {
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
                        String strOptString5 = jSONObjectOptJSONObject12.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        z3 = !d.d(strOptString5);
                        jSONObject2.put("AlertAllowCookiesText", strOptString5);
                    } else {
                        z3 = false;
                    }
                    JSONObject jSONObjectOptJSONObject13 = jSONObjectOptJSONObject10.optJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL);
                    if (jSONObjectOptJSONObject13 != null) {
                        strOptString = jSONObjectOptJSONObject13.optString(MessagingConstants.ContentCard.UIKeys.TEXT, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        z4 = d.d(strOptString) ? false : true;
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
        if (d.d(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0057  */
    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0119  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    public OTCache getOTCache() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        Context context = this.a;
        OTCache.OTCacheBuilder oTCacheBuilderNewInstance = OTCache.OTCacheBuilder.newInstance();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        boolean z = g.a;
        boolean z2 = true;
        h hVar = null;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z2 = false;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sbA = C0152b.a("activeprofileId = ", string2, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD = dVar.d(string2);
                if (strD == null) {
                    strD = dVar.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD, context, 0));
            } else {
                i = 0;
            }
            if (!g.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            }
            String string3 = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
            oTCacheBuilderNewInstance.setDataSubjectIdentifier(string3 != null ? string3 : "");
            return oTCacheBuilderNewInstance.build();
        }
        i = 0;
        if (C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            String string4 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
            com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
            String strD2 = dVar2.d(string4);
            if (strD2 == null) {
                strD2 = dVar2.d();
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD2, context, 0));
        }
        if (!g.a) {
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

    /* JADX WARN: Code duplicated, block: B:100:0x0265  */
    /* JADX WARN: Code duplicated, block: B:101:0x026c  */
    /* JADX WARN: Code duplicated, block: B:104:0x027e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0289  */
    /* JADX WARN: Code duplicated, block: B:136:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0326  */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:141:0x0338  */
    /* JADX WARN: Code duplicated, block: B:143:0x033e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee A[Catch: JSONException -> 0x01e4, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff A[Catch: JSONException -> 0x01e4, TRY_ENTER, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010d A[Catch: JSONException -> 0x01e4, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0119 A[Catch: JSONException -> 0x01e4, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0140  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147 A[Catch: JSONException -> 0x01e4, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016c A[Catch: JSONException -> 0x01e4, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0171 A[Catch: JSONException -> 0x01e4, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0181  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8 A[Catch: JSONException -> 0x01e4, TRY_LEAVE, TryCatch #0 {JSONException -> 0x01e4, blocks: (B:16:0x0055, B:19:0x005f, B:21:0x006e, B:23:0x0082, B:34:0x00d7, B:40:0x00e2, B:42:0x00ee, B:45:0x00ff, B:72:0x0182, B:76:0x01ad, B:77:0x01d8, B:46:0x010d, B:47:0x0113, B:49:0x0119, B:51:0x0127, B:53:0x012d, B:54:0x0134, B:57:0x0141, B:59:0x0147, B:61:0x0155, B:63:0x015b, B:64:0x0162, B:65:0x0165, B:66:0x0168, B:68:0x016c, B:70:0x0178, B:69:0x0171, B:25:0x00a1, B:27:0x00a5, B:29:0x00b2, B:31:0x00c6, B:28:0x00ac, B:20:0x0067), top: B:145:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0261  */
    public String getOTConsentJSForWebView() {
        int i;
        e eVar;
        int i2;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i3;
        SharedPreferences sharedPreferences;
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        boolean z;
        String string;
        String strReplace;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i4;
        String string2;
        JSONObject jSONObject3;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        int i5;
        JSONObject jSONObject4;
        Context context = this.a;
        S s = new S(context);
        String str2 = "WebviewConsentHelper";
        if (!g.a) {
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z2 = g.a;
            if (!z2) {
                if (g.a) {
                    i = 0;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i2 = 1;
                } else {
                    i2 = i;
                    hVar = null;
                }
                aVar = null;
            } else if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string3 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string3);
                i2 = 1;
                i = 0;
                hVar = null;
            } else {
                if (g.a) {
                    i = 0;
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i2 = 1;
                } else {
                    i2 = i;
                    hVar = null;
                }
                aVar = null;
            }
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i);
            boolean z3 = g.a;
            if (z3) {
                if (C0158h.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", i) : new e(context, "OTT_DEFAULT_USER", i)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string4 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string4, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD = dVar.d(string4);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences3, t.a(sbA, strD, context, 0));
                } else {
                    i3 = 0;
                }
                if (!g.a && i2 != 0) {
                    sharedPreferences = aVar;
                } else if (i2 != 0) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences2;
                }
                if (!EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID))) {
                    return s.a(true);
                }
                OTLogger.a("WebviewConsentHelper", 3, "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
                return s.a(false);
            }
            sharedPreferences2 = sharedPreferences2;
            i3 = i;
            if (C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", i3) : new e(context, "OTT_DEFAULT_USER", i3)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string5 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD2 = dVar2.d(string5);
                if (strD2 == null) {
                    strD2 = dVar2.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences3, t.a(sb, strD2, context, 0));
            }
            if (!g.a) {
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
            if (!EndpointInfo.UNPERSONALIZED_ENDPOINT_ID.equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID))) {
                return s.a(true);
            }
            OTLogger.a("WebviewConsentHelper", 3, "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
            return s.a(false);
        }
        boolean z4 = g.b(context) != 0;
        JSONObject jSONObject5 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        boolean z5 = z4;
        try {
            JSONArray jSONArray = new JSONArray();
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArray) || g.a) {
                str = "WebviewConsentHelper";
                try {
                    SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z6 = g.a;
                    if (z6) {
                        if (b.b((z6 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                            String string6 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences4, string6);
                            hVar2 = null;
                        }
                        z = true;
                        if (!g.a && z) {
                            sharedPreferences4 = aVar2;
                        } else if (z) {
                            sharedPreferences4 = hVar2;
                        }
                        string = sharedPreferences4.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                        if (d.d(string)) {
                            strReplace = "";
                        } else {
                            jSONObject = new JSONObject(string);
                            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                                strReplace = S.b(jSONObject).replace("{", "").replace("}", "");
                            } else {
                                jSONObject2 = new JSONObject();
                                for (i4 = 0; i4 < jSONArray.length(); i4++) {
                                    jSONObject3 = jSONArray.getJSONObject(i4);
                                    strOptString = jSONObject3.optString("groupId");
                                    if (!jSONObject3.optBoolean("isIabPurpose") && jSONObject.has(strOptString)) {
                                        jSONObject2.put(strOptString, jSONObject.getInt(strOptString));
                                    }
                                    jSONArrayOptJSONArray = jSONObject3.optJSONArray("children");
                                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                        for (i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                                            jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i5);
                                            String strOptString2 = jSONObject4.optString("groupId");
                                            if (jSONObject4.optBoolean("isIabPurpose") && jSONObject.has(strOptString2)) {
                                                jSONObject2.put(strOptString2, jSONObject.getInt(strOptString2));
                                            }
                                        }
                                    }
                                }
                                if (jSONObject2 instanceof JSONObject) {
                                    string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                } else {
                                    string2 = jSONObject2.toString();
                                }
                                strReplace = string2.replace("{", "").replace("}", "");
                            }
                        }
                        jSONObject5.put("groups", strReplace.replace("\"", ""));
                        jSONObject5.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                        jSONObject5.put("gppString", defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, ""));
                        if (z5) {
                            S s2 = s;
                            jSONObject5.put("consentedDate", d.a(g.b(s2.a), false, TimeZone.getTimeZone("GMT")));
                            jSONObject5.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                            jSONObject5.put("tcString", d.c(s2.a));
                        } else {
                            jSONObject5.put("consentedDate", "");
                            jSONObject5.put("addtlString", "");
                            jSONObject5.put("tcString", "");
                        }
                        str2 = str;
                    } else {
                        s = s;
                    }
                    if (b.b((g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                        hVar2 = new h(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                        z = true;
                    } else {
                        aVar2 = null;
                        hVar2 = null;
                        z = false;
                    }
                    if (!g.a) {
                        if (z) {
                            sharedPreferences4 = hVar2;
                        }
                    } else if (z) {
                        sharedPreferences4 = hVar2;
                    }
                    string = sharedPreferences4.getString("OT_CMP_CONSENT_STATUS_MAP", "");
                    if (d.d(string)) {
                        jSONObject = new JSONObject(string);
                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                            strReplace = S.b(jSONObject).replace("{", "").replace("}", "");
                        } else {
                            jSONObject2 = new JSONObject();
                            while (i4 < jSONArray.length()) {
                                jSONObject3 = jSONArray.getJSONObject(i4);
                                strOptString = jSONObject3.optString("groupId");
                                if (!jSONObject3.optBoolean("isIabPurpose")) {
                                    jSONObject2.put(strOptString, jSONObject.getInt(strOptString));
                                }
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("children");
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayOptJSONArray)) {
                                    while (i5 < jSONArrayOptJSONArray.length()) {
                                        jSONObject4 = jSONArrayOptJSONArray.getJSONObject(i5);
                                        String strOptString3 = jSONObject4.optString("groupId");
                                        if (jSONObject4.optBoolean("isIabPurpose")) {
                                        }
                                    }
                                }
                            }
                            if (jSONObject2 instanceof JSONObject) {
                                string2 = jSONObject2.toString();
                            } else {
                                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                            }
                            strReplace = string2.replace("{", "").replace("}", "");
                        }
                    } else {
                        strReplace = "";
                    }
                    jSONObject5.put("groups", strReplace.replace("\"", ""));
                    jSONObject5.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, ""));
                    jSONObject5.put("gppString", defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, ""));
                    if (z5) {
                        S s3 = s;
                        jSONObject5.put("consentedDate", d.a(g.b(s3.a), false, TimeZone.getTimeZone("GMT")));
                        jSONObject5.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, ""));
                        jSONObject5.put("tcString", d.c(s3.a));
                    } else {
                        jSONObject5.put("consentedDate", "");
                        jSONObject5.put("addtlString", "");
                        jSONObject5.put("tcString", "");
                    }
                    str2 = str;
                } catch (JSONException e) {
                    e = e;
                    str2 = str;
                    C0159i.a(e, new StringBuilder("Error on constructing webviewConsentObject. Error msg = "), 6, str2);
                }
            } else {
                OTLogger.a("WebviewConsentHelper", 5, "Consent for WebView: No app data found, returning empty JSON.");
            }
        } catch (JSONException e2) {
            e = e2;
            str = "WebviewConsentHelper";
        }
        String str3 = "var OTExternalConsent = " + (!(jSONObject5 instanceof JSONObject) ? jSONObject5.toString() : JSONObjectInstrumentation.toString(jSONObject5));
        C0154d.a("ConsentForWebView :", 3, str3, str2);
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0238  */
    /* JADX WARN: Code duplicated, block: B:101:0x025e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0264  */
    /* JADX WARN: Code duplicated, block: B:104:0x026b  */
    /* JADX WARN: Code duplicated, block: B:107:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x028b  */
    /* JADX WARN: Code duplicated, block: B:112:0x029a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x029c  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02db  */
    /* JADX WARN: Code duplicated, block: B:123:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:133:0x030f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0321 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x0326 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x006d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0328  */
    /* JADX WARN: Code duplicated, block: B:141:0x032a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0338 A[Catch: JSONException -> 0x0343, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0343, blocks: (B:135:0x031d, B:142:0x032c, B:144:0x0338), top: B:190:0x031d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0340  */
    /* JADX WARN: Code duplicated, block: B:152:0x0361  */
    /* JADX WARN: Code duplicated, block: B:157:0x037a  */
    /* JADX WARN: Code duplicated, block: B:159:0x037d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0071  */
    /* JADX WARN: Code duplicated, block: B:163:0x038c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x038e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0394  */
    /* JADX WARN: Code duplicated, block: B:168:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:16:0x0077  */
    /* JADX WARN: Code duplicated, block: B:171:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:172:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:175:0x03df  */
    /* JADX WARN: Code duplicated, block: B:177:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x03f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:186:0x0402  */
    /* JADX WARN: Code duplicated, block: B:192:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x0167  */
    /* JADX WARN: Code duplicated, block: B:62:0x0172  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0184  */
    /* JADX WARN: Code duplicated, block: B:67:0x018a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x0202  */
    /* JADX WARN: Code duplicated, block: B:89:0x0205  */
    /* JADX WARN: Code duplicated, block: B:92:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0221  */
    /* JADX WARN: Code duplicated, block: B:97:0x0227  */
    public OTGoogleConsentModeData getOTGoogleConsentModeData() throws JSONException {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        String str;
        SharedPreferences sharedPreferences;
        String string;
        JSONObject jSONObject;
        String str2;
        SharedPreferences sharedPreferences2;
        boolean z2;
        String str3;
        e eVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        h hVar2;
        boolean z3;
        String string2;
        long j;
        OTGoogleConsentType consentType;
        SharedPreferences sharedPreferences3;
        boolean z4;
        int i;
        e eVar3;
        int i2;
        h hVar3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        SharedPreferences sharedPreferences4;
        boolean z5;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        String str4;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        OTGoogleConsentModeData oTGoogleConsentModeDataA;
        SharedPreferences sharedPreferences5;
        boolean z6;
        boolean z7;
        e eVar5;
        boolean z8;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        h hVar4;
        String string3;
        e eVar6;
        SharedPreferences sharedPreferences6;
        String string4;
        e eVar7;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        e eVar8;
        e eVar9;
        if (g.a) {
            oTGoogleConsentModeDataA = com.onetrust.otpublishers.headless.gcm.a.a(this.a);
            str4 = "OneTrust";
        } else {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            OTGoogleConsentModeData oTGoogleConsentModeData = new OTGoogleConsentModeData(null, null, 3, null);
            SharedPreferences sharedPreferences7 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            boolean z9 = g.a;
            if (z9) {
                if (C0158h.a(Boolean.FALSE, (z9 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string5 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences7, string5);
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                    } else {
                        z = false;
                        aVar = null;
                        hVar = null;
                    }
                }
                z = true;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            String str5 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
            SharedPreferences sharedPreferences8 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z10 = g.a;
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = aVar;
            try {
                if (z10) {
                    if (C0158h.a(Boolean.FALSE, (z10 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                        str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        String strD3 = dVar3.d(string6);
                        if (strD3 == null) {
                            strD3 = dVar3.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences8, t.a(sbA, strD3, context, 0));
                    }
                    if (!g.a && z) {
                        sharedPreferences = aVar5;
                    } else if (z) {
                        sharedPreferences = hVar;
                    } else {
                        sharedPreferences = sharedPreferences7;
                    }
                    string = sharedPreferences.getString("OTT_DOMAIN_DATA", "");
                    if (d.d(string)) {
                        jSONObject = new JSONObject();
                    } else {
                        try {
                            jSONObject = new JSONObject(string);
                        } catch (JSONException e) {
                            C0159i.a(e, new StringBuilder("error while returning domain data, err: "), 6, "OneTrust");
                            jSONObject = new JSONObject();
                        }
                    }
                    if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                        oTGoogleConsentModeData.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
                    }
                    str2 = str;
                    sharedPreferences2 = context.getSharedPreferences(str2, 0);
                    z2 = g.a;
                    if (z2) {
                        if (z2) {
                            eVar9 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar9 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string7 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                            str3 = "OneTrust";
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                            aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string7);
                            hVar2 = null;
                        } else {
                            str3 = "OneTrust";
                            if (g.a) {
                                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar2 = null;
                            } else {
                                aVar2 = null;
                                hVar2 = null;
                                z3 = false;
                            }
                        }
                        z3 = true;
                    } else {
                        str3 = "OneTrust";
                        if (g.a) {
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar2 = null;
                            z3 = true;
                        } else {
                            aVar2 = null;
                            hVar2 = null;
                            z3 = false;
                        }
                    }
                    if (!g.a && z3) {
                        sharedPreferences2 = aVar2;
                    } else if (z3) {
                        sharedPreferences2 = hVar2;
                    }
                    string2 = sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
                    if (d.d(string2)) {
                        j = 0;
                    } else {
                        j = Long.parseLong(string2);
                    }
                    if (j != 0) {
                        oTGoogleConsentModeData.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
                    }
                    consentType = oTGoogleConsentModeData.getConsentType();
                    sharedPreferences3 = context.getSharedPreferences(str2, 0);
                    z4 = g.a;
                    if (z4) {
                        if (z4) {
                            eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar8 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string8 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                            OTLogger.a("OTCMP", 3, "activeprofileId = " + string8);
                            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar6 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string8);
                            String str6 = str5;
                            aVar3 = aVar6;
                            str5 = str6;
                            hVar3 = null;
                            i = 0;
                            i2 = 1;
                        } else {
                            if (g.a) {
                                i = 0;
                                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                i = 0;
                                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                                i2 = 1;
                            } else {
                                i2 = i;
                                hVar3 = null;
                            }
                            aVar3 = null;
                        }
                    } else {
                        if (g.a) {
                            i = 0;
                            eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            i = 0;
                            eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                            i2 = 1;
                        } else {
                            i2 = i;
                            hVar3 = null;
                        }
                        aVar3 = null;
                    }
                    sharedPreferences4 = context.getSharedPreferences(str5, i);
                    z5 = g.a;
                    if (z5) {
                        if (z5) {
                            eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar7 = new e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string9 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA2 = C0152b.a("activeprofileId = ", string9, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD2 = dVar2.d(string9);
                            if (strD2 == null) {
                                strD2 = dVar2.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sbA2, strD2, context, 0));
                        } else {
                            i = 0;
                        }
                        if (!g.a && i2 != 0) {
                            sharedPreferences6 = aVar3;
                        } else if (i2 != 0) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences3;
                        }
                        string4 = sharedPreferences6.getString("OT_MOBILE_DATA", "");
                        if (d.d(string4)) {
                            str4 = str3;
                            jSONObject2 = new JSONObject();
                        } else {
                            jSONObject2 = new JSONObject(string4);
                            str4 = str3;
                        }
                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2) && jSONObject2.has("gcmData")) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject("gcmData");
                            if (jSONObject4.has("categoryIds")) {
                                jSONObject3 = jSONObject4.getJSONObject("categoryIds");
                            } else {
                                jSONObject3 = null;
                            }
                        } else {
                            jSONObject3 = null;
                        }
                        if (jSONObject3 != null && com.onetrust.otpublishers.headless.gcm.a.b(context)) {
                            sharedPreferences5 = context.getSharedPreferences(str2, 0);
                            z6 = g.a;
                            if (z6) {
                                if (z6) {
                                    eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    String string10 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string10);
                                    aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string10);
                                    hVar4 = null;
                                } else {
                                    if (g.a) {
                                        z7 = false;
                                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                    } else {
                                        z7 = false;
                                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                    }
                                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                        hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        aVar4 = null;
                                    } else {
                                        z8 = z7;
                                        aVar4 = null;
                                        hVar4 = null;
                                    }
                                }
                                z8 = true;
                            } else {
                                if (g.a) {
                                    z7 = false;
                                    eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                    z8 = true;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            if (!g.a && z8) {
                                sharedPreferences5 = aVar4;
                            } else if (z8) {
                                sharedPreferences5 = hVar4;
                            }
                            string3 = sharedPreferences5.getString("OT_UI_VALID_GROUP_IDS", null);
                            if (string3 != null) {
                                consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "analyticsStorage", string3, jSONObject3));
                                consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context, "adUserData", string3, jSONObject3));
                                consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "adStorage", string3, jSONObject3));
                                consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context, "adPersonalization", string3, jSONObject3));
                                consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "functionalityStorage", string3, jSONObject3));
                                consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "personalizationStorage", string3, jSONObject3));
                                consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "securityStorage", string3, jSONObject3));
                            }
                        }
                        oTGoogleConsentModeDataA = oTGoogleConsentModeData;
                    } else {
                        sharedPreferences3 = sharedPreferences3;
                    }
                    if (g.a) {
                        eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar4 = new e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string11 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                        dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD = dVar.d(string11);
                        if (strD == null) {
                            strD = dVar.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sb, strD, context, 0));
                    }
                    if (!g.a) {
                        if (i2 != 0) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences3;
                        }
                    } else if (i2 != 0) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences3;
                    }
                    string4 = sharedPreferences6.getString("OT_MOBILE_DATA", "");
                    if (d.d(string4)) {
                        jSONObject2 = new JSONObject(string4);
                        str4 = str3;
                    } else {
                        str4 = str3;
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences5 = context.getSharedPreferences(str2, 0);
                        z6 = g.a;
                        if (z6) {
                            if (g.a) {
                                z7 = false;
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string12 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string12);
                                hVar4 = null;
                            } else {
                                if (g.a) {
                                    z7 = false;
                                    eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!g.a) {
                            if (z8) {
                                sharedPreferences5 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences5 = hVar4;
                        }
                        string3 = sharedPreferences5.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context, "adUserData", string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "adStorage", string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context, "adPersonalization", string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeDataA = oTGoogleConsentModeData;
                } else {
                    str5 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                    hVar = hVar;
                }
                if (z5) {
                    if (z5) {
                        eVar7 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                    } else {
                        eVar7 = new e(context, "OTT_DEFAULT_USER", i);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar7.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string13 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                        StringBuilder sbA3 = C0152b.a("activeprofileId = ", string13, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                        strD2 = dVar2.d(string13);
                        if (strD2 == null) {
                            strD2 = dVar2.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sbA3, strD2, context, 0));
                    } else {
                        i = 0;
                    }
                    if (!g.a) {
                        if (i2 != 0) {
                            sharedPreferences6 = hVar3;
                        } else {
                            sharedPreferences6 = sharedPreferences3;
                        }
                    } else if (i2 != 0) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences3;
                    }
                    string4 = sharedPreferences6.getString("OT_MOBILE_DATA", "");
                    if (d.d(string4)) {
                        jSONObject2 = new JSONObject(string4);
                        str4 = str3;
                    } else {
                        str4 = str3;
                        jSONObject2 = new JSONObject();
                    }
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                        jSONObject3 = null;
                    } else {
                        jSONObject3 = null;
                    }
                    if (jSONObject3 != null) {
                        sharedPreferences5 = context.getSharedPreferences(str2, 0);
                        z6 = g.a;
                        if (z6) {
                            if (g.a) {
                                z7 = false;
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                z7 = false;
                                eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                aVar4 = null;
                                z8 = true;
                            } else {
                                z8 = z7;
                                aVar4 = null;
                                hVar4 = null;
                            }
                        } else {
                            if (z6) {
                                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                            } else {
                                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string14 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string14);
                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string14);
                                hVar4 = null;
                            } else {
                                if (g.a) {
                                    z7 = false;
                                    eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    z7 = false;
                                    eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                                }
                                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                    hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    aVar4 = null;
                                } else {
                                    z8 = z7;
                                    aVar4 = null;
                                    hVar4 = null;
                                }
                            }
                            z8 = true;
                        }
                        if (!g.a) {
                            if (z8) {
                                sharedPreferences5 = hVar4;
                            }
                        } else if (z8) {
                            sharedPreferences5 = hVar4;
                        }
                        string3 = sharedPreferences5.getString("OT_UI_VALID_GROUP_IDS", null);
                        if (string3 != null) {
                            consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "analyticsStorage", string3, jSONObject3));
                            consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context, "adUserData", string3, jSONObject3));
                            consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "adStorage", string3, jSONObject3));
                            consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context, "adPersonalization", string3, jSONObject3));
                            consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "functionalityStorage", string3, jSONObject3));
                            consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "personalizationStorage", string3, jSONObject3));
                            consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "securityStorage", string3, jSONObject3));
                        }
                    }
                    oTGoogleConsentModeDataA = oTGoogleConsentModeData;
                } else {
                    sharedPreferences3 = sharedPreferences3;
                }
                if (!g.a) {
                    if (i2 != 0) {
                        sharedPreferences6 = hVar3;
                    } else {
                        sharedPreferences6 = sharedPreferences3;
                    }
                } else if (i2 != 0) {
                    sharedPreferences6 = hVar3;
                } else {
                    sharedPreferences6 = sharedPreferences3;
                }
                string4 = sharedPreferences6.getString("OT_MOBILE_DATA", "");
                if (d.d(string4)) {
                    jSONObject2 = new JSONObject(string4);
                    str4 = str3;
                } else {
                    str4 = str3;
                    jSONObject2 = new JSONObject();
                }
            } catch (JSONException e2) {
                str4 = str3;
                C0159i.a(e2, new StringBuilder("error while getting mobile data json, err: "), 6, str4);
            }
            str = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
            if (C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string15 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD4 = dVar4.d(string15);
                if (strD4 == null) {
                    strD4 = dVar4.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences8, t.a(sb2, strD4, context, 0));
            }
            if (!g.a) {
                if (z) {
                    sharedPreferences = hVar;
                } else {
                    sharedPreferences = sharedPreferences7;
                }
            } else if (z) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences7;
            }
            string = sharedPreferences.getString("OTT_DOMAIN_DATA", "");
            if (d.d(string)) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                oTGoogleConsentModeData.setSdkStatus(OTSDKStatus.NOT_CONSENTED);
            }
            str2 = str;
            sharedPreferences2 = context.getSharedPreferences(str2, 0);
            z2 = g.a;
            if (z2) {
                str3 = "OneTrust";
                if (g.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                    z3 = true;
                } else {
                    aVar2 = null;
                    hVar2 = null;
                    z3 = false;
                }
            } else {
                if (z2) {
                    eVar9 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar9 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar9.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string16 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    str3 = "OneTrust";
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string16);
                    aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string16);
                    hVar2 = null;
                } else {
                    str3 = "OneTrust";
                    if (g.a) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar2 = new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar2 = null;
                    } else {
                        aVar2 = null;
                        hVar2 = null;
                        z3 = false;
                    }
                }
                z3 = true;
            }
            if (!g.a) {
                if (z3) {
                    sharedPreferences2 = hVar2;
                }
            } else if (z3) {
                sharedPreferences2 = hVar2;
            }
            string2 = sharedPreferences2.getString("OTT_LAST_GIVEN_CONSENT", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            if (d.d(string2)) {
                j = 0;
            } else {
                j = Long.parseLong(string2);
            }
            if (j != 0) {
                oTGoogleConsentModeData.setSdkStatus(OTSDKStatus.CONSENT_GIVEN);
            }
            consentType = oTGoogleConsentModeData.getConsentType();
            sharedPreferences3 = context.getSharedPreferences(str2, 0);
            z4 = g.a;
            if (z4) {
                if (g.a) {
                    i = 0;
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    i2 = 1;
                } else {
                    i2 = i;
                    hVar3 = null;
                }
                aVar3 = null;
            } else {
                if (z4) {
                    eVar8 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar8 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar8.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string17 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string17);
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar7 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string17);
                    String str7 = str5;
                    aVar3 = aVar7;
                    str5 = str7;
                    hVar3 = null;
                    i = 0;
                    i2 = 1;
                } else {
                    if (g.a) {
                        i = 0;
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        i = 0;
                        eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar3 = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                        i2 = 1;
                    } else {
                        i2 = i;
                        hVar3 = null;
                    }
                    aVar3 = null;
                }
            }
            sharedPreferences4 = context.getSharedPreferences(str5, i);
            z5 = g.a;
            if (g.a) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", i);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string18 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                strD = dVar.d(string18);
                if (strD == null) {
                    strD = dVar.d();
                }
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences4, t.a(sb3, strD, context, 0));
            }
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getMobileData(...)");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                jSONObject3 = null;
            } else {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                sharedPreferences5 = context.getSharedPreferences(str2, 0);
                z6 = g.a;
                if (z6) {
                    if (g.a) {
                        z7 = false;
                        eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z7 = false;
                        eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar4 = null;
                        z8 = true;
                    } else {
                        z8 = z7;
                        aVar4 = null;
                        hVar4 = null;
                    }
                } else {
                    if (z6) {
                        eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string19 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                        aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string19);
                        hVar4 = null;
                    } else {
                        if (g.a) {
                            z7 = false;
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z7 = false;
                            eVar5 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar4 = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            aVar4 = null;
                        } else {
                            z8 = z7;
                            aVar4 = null;
                            hVar4 = null;
                        }
                    }
                    z8 = true;
                }
                if (!g.a) {
                    if (z8) {
                        sharedPreferences5 = hVar4;
                    }
                } else if (z8) {
                    sharedPreferences5 = hVar4;
                }
                string3 = sharedPreferences5.getString("OT_UI_VALID_GROUP_IDS", null);
                if (string3 != null) {
                    consentType.setAnalyticsStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "analyticsStorage", string3, jSONObject3));
                    consentType.setAdUserData(com.onetrust.otpublishers.headless.gcm.a.a(context, "adUserData", string3, jSONObject3));
                    consentType.setAdStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "adStorage", string3, jSONObject3));
                    consentType.setAdPersonalization(com.onetrust.otpublishers.headless.gcm.a.a(context, "adPersonalization", string3, jSONObject3));
                    consentType.setFunctionalityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "functionalityStorage", string3, jSONObject3));
                    consentType.setPersonalizationStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "personalizationStorage", string3, jSONObject3));
                    consentType.setSecurityStorage(com.onetrust.otpublishers.headless.gcm.a.a(context, "securityStorage", string3, jSONObject3));
                }
            }
            oTGoogleConsentModeDataA = oTGoogleConsentModeData;
        }
        OTLogger.a(str4, 3, "getOTGoogleConsentModeData: " + oTGoogleConsentModeDataA);
        return oTGoogleConsentModeDataA;
    }

    public OTVendorUtils getOtVendorUtils() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public JSONObject getPreferenceCenterData() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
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
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Preference Center Data: " + (!(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)));
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            return null;
        }
        return jSONObject;
    }

    public int getPurposeConsentLocal(String str) {
        if (g.a) {
            return this.b.b(str);
        }
        if (d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h())) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Consent Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose Consent Update");
            return -1;
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Consent Update for id " + str + " : " + this.b.b(str));
        return this.b.b(str);
    }

    public int getPurposeLegitInterestLocal(String str) {
        if (g.a) {
            return this.b.c(str);
        }
        if (d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h())) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Legitimate Interest Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to get Purpose LegitInterest update.");
            return -1;
        }
        if (str.startsWith("IABV2") || str.startsWith("IAB2V2")) {
            OTLogger.a("OTPublishersHeadlessSDK", 3, "Purpose Legit Interest Update for id " + str + " : " + this.b.c(str));
            return this.b.c(str);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose Legitimate Interest Update for id " + str + " : -1, Invalid purposeId");
        return -1;
    }

    public int getUCPurposeConsent(String str) {
        if (!d.d(str)) {
            return this.d.d(str);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    public JSONObject getUCPurposeData() {
        if (!g.a) {
            return null;
        }
        JSONObject jSONObjectF = new com.onetrust.otpublishers.headless.cmp.a(this.a).f();
        OTLogger.a("OTPublishersHeadlessSDK", 4, "UCP Data : " + jSONObjectF);
        return jSONObjectF;
    }

    public O getUcpHandler() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    /* JADX WARN: Code duplicated, block: B:12:0x005e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e6  */
    public int getVendorCount(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        int i;
        e eVar2;
        JSONObject jSONObject;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = g.a;
        h hVar = null;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z = false;
                    aVar = null;
                }
            }
            z = true;
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                aVar = null;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                i = 0;
            } else {
                if (g.a) {
                    i = 0;
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    i = 0;
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (g.a) {
                i = 0;
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                i = 0;
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        String string3 = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a("IAB2V2Flow", 3, "Getting vendorCountForCategoryString = " + string3);
        if (d.d(string3)) {
            jSONObject = new JSONObject();
        } else {
            try {
                jSONObject = new JSONObject(string3);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on getting vendor count for categories : "), 6, "OTSPUtils");
                jSONObject = new JSONObject();
            }
        }
        if (g.a) {
            jSONObject = g.g(this.a);
        }
        if (jSONObject.length() == 0) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Vendor count data not found");
            return -1;
        }
        if (d.d(str) || !jSONObject.has(str)) {
            OTLogger.a("OneTrust", 6, "getVendorCount: Invalid group id passed ");
            return -1;
        }
        String strA = n.a(str, jSONObject);
        if (!d.d(strA) && jSONObject.has(str)) {
            i = Integer.parseInt(strA);
        }
        OTLogger.a("OneTrust", 4, "getVendorCount: Vendor count for group " + str + " - " + i);
        return i;
    }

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

    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x006e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0085  */
    /* JADX WARN: Code duplicated, block: B:19:0x0091  */
    @Deprecated
    public final JSONObject getVendorListData() {
        String strA;
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        if (g.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = g.a;
            if (z2) {
                if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        aVar = null;
                        z = true;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                    z = true;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
                sharedPreferences = aVar;
            } else if (z) {
                sharedPreferences = hVar;
            }
            String strA2 = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
            String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
            if (strA2 != null && strA2.length() != 0) {
                new JSONObject(strA2);
            }
            if (string2 != null && string2.length() != 0) {
                new JSONObject(string2);
            }
            Intrinsics.checkNotNull(sharedPreferences);
            strA = sharedPreferences.getString("OT_CMP_ACTIVE_VL", "");
        } else {
            strA = new E(this.a).a();
        }
        if (!d.d(strA)) {
            try {
                return new JSONObject(strA);
            } catch (JSONException e) {
                C0159i.a(e, new StringBuilder("Error on Json object creation, error msg = "), 6, "OTPublishersHeadlessSDK");
            }
        }
        return null;
    }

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

    public int isBannerShown(Context context) {
        int iA = d.a(context);
        OTLogger.a("OneTrust", 4, "Banner shown status : " + iA);
        return iA;
    }

    public boolean isOTUIPresent(FragmentActivity fragmentActivity) {
        return d.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || d.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || d.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0066  */
    /* JADX WARN: Code duplicated, block: B:12:0x006a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0070  */
    /* JADX WARN: Code duplicated, block: B:16:0x0081  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public boolean isSDKInitialized() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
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
        boolean z3 = !com.onetrust.otpublishers.headless.Internal.a.a((string3 == null || string3.length() == 0) ? new JSONObject() : new JSONObject(string3));
        C0155e.a("SDK initialized with Banner data : ", z3, 4, "OTPublishersHeadlessSDK");
        return z3;
    }

    public void loadData(String str, String str2, String str3, OTCallback oTCallback, boolean z) {
        if (z) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Starting OT SDK network call.");
            startOtSdkNetworkCall(str, str2, str3, oTCallback);
        } else if (!com.onetrust.otpublishers.headless.Internal.Network.g.b(this.a)) {
            OTLogger.a("OTPublishersHeadlessSDK", 6, "Server not reachable");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.a.getResources().getString(R.string.err_ott_callback_failure) + " as server was not reachable", ""));
        } else {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(this, oTCallback)) {
                reInitiateLocalVariable();
            }
        }
    }

    @Deprecated
    public void optIntoSaleOfData() {
        new G(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        if (new C0168s(this.a).a(true, true)) {
            new com.onetrust.otpublishers.headless.Internal.Helper.r(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        }
    }

    @Deprecated
    public void optOutOfSaleOfData() {
        new G(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        if (new C0168s(this.a).a(false, true)) {
            new com.onetrust.otpublishers.headless.Internal.Helper.r(this.a).a(OTConsentInteractionType.PC_CONFIRM);
        }
    }

    public void reInitVendorArray() {
        this.c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.b = new x(this.a);
        this.d = new O(this.a);
        reInitVendorArray();
    }

    public void refreshUI(AppCompatActivity appCompatActivity) {
        if (g.a) {
            return;
        }
        n.b((FragmentActivity) appCompatActivity);
    }

    @Deprecated
    public void renameProfile(String str, String str2, OTCallback oTCallback) {
        renameProfile(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(str).setNewProfileID(str2).build(), oTCallback);
    }

    public void resetUpdatedConsent() {
        OTLogger.a("OTPublishersHeadlessSDK", 4, "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    public void saveAllowAll() {
        if (g.a) {
            this.b.h.a(1, false, false);
            saveCMPConsentValueForVendors(false, true, false);
        }
        if (!g.a) {
            this.b.b(true, false);
        }
        reInitiateLocalVariable();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0069  */
    /* JADX WARN: Code duplicated, block: B:15:0x006d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0073  */
    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x0092  */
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
        boolean z5 = g.a;
        h hVar = null;
        if (z5) {
            if (C0158h.a(Boolean.FALSE, (z5 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    aVar = null;
                }
            }
            z4 = true;
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z4 = true;
            } else {
                aVar = null;
            }
        }
        if (g.a && z4) {
            sharedPreferences = aVar;
        } else if (z4) {
            sharedPreferences = hVar;
        }
        oTVendorUtils.saveCMPVendorConsentStatus(sharedPreferences, getVendorListUI(OTVendorListMode.IAB), getVendorListUI(OTVendorListMode.GOOGLE));
        this.c.clearValues(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0069  */
    /* JADX WARN: Code duplicated, block: B:125:0x022b  */
    /* JADX WARN: Code duplicated, block: B:127:0x022f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Code duplicated, block: B:12:0x006d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0248  */
    /* JADX WARN: Code duplicated, block: B:132:0x0253  */
    /* JADX WARN: Code duplicated, block: B:13:0x0073  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:152:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:16:0x0084  */
    /* JADX WARN: Code duplicated, block: B:17:0x0090  */
    /* JADX WARN: Code duplicated, block: B:205:0x0407 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x0409 A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0411 A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:210:0x042c A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0453  */
    /* JADX WARN: Code duplicated, block: B:213:0x0454 A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:215:0x046b  */
    /* JADX WARN: Code duplicated, block: B:223:0x047e A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0498 A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:228:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:229:0x04ad A[Catch: JSONException -> 0x0502, TryCatch #0 {JSONException -> 0x0502, blocks: (B:184:0x0374, B:186:0x0381, B:188:0x0395, B:203:0x03ff, B:206:0x0409, B:208:0x0418, B:210:0x042c, B:214:0x0458, B:231:0x04c3, B:238:0x04d3, B:241:0x04dc, B:213:0x0454, B:216:0x046d, B:220:0x0476, B:224:0x0484, B:226:0x0498, B:230:0x04b1, B:229:0x04ad, B:223:0x047e, B:207:0x0411, B:190:0x03ba, B:194:0x03c3, B:198:0x03d1, B:200:0x03e5, B:197:0x03cb, B:185:0x037a), top: B:346:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:233:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:235:0x04cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:237:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:240:0x04db  */
    /* JADX WARN: Code duplicated, block: B:263:0x0535 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:264:0x0537  */
    /* JADX WARN: Code duplicated, block: B:265:0x053d  */
    /* JADX WARN: Code duplicated, block: B:268:0x054e  */
    /* JADX WARN: Code duplicated, block: B:271:0x0563  */
    /* JADX WARN: Code duplicated, block: B:273:0x056c  */
    /* JADX WARN: Code duplicated, block: B:274:0x056d A[PHI: r9
  0x056d: PHI (r9v24 int) = (r9v23 int), (r9v28 int) binds: [B:262:0x0533, B:273:0x056c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:276:0x0571  */
    /* JADX WARN: Code duplicated, block: B:277:0x0577  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:280:0x0588  */
    /* JADX WARN: Code duplicated, block: B:283:0x059d  */
    /* JADX WARN: Code duplicated, block: B:288:0x05bd A[Catch: JSONException -> 0x05f5, TryCatch #3 {JSONException -> 0x05f5, blocks: (B:286:0x05aa, B:288:0x05bd, B:290:0x05c9, B:292:0x05dc, B:294:0x05e8, B:293:0x05e1, B:289:0x05c2), top: B:352:0x05aa }] */
    /* JADX WARN: Code duplicated, block: B:289:0x05c2 A[Catch: JSONException -> 0x05f5, TryCatch #3 {JSONException -> 0x05f5, blocks: (B:286:0x05aa, B:288:0x05bd, B:290:0x05c9, B:292:0x05dc, B:294:0x05e8, B:293:0x05e1, B:289:0x05c2), top: B:352:0x05aa }] */
    /* JADX WARN: Code duplicated, block: B:292:0x05dc A[Catch: JSONException -> 0x05f5, TryCatch #3 {JSONException -> 0x05f5, blocks: (B:286:0x05aa, B:288:0x05bd, B:290:0x05c9, B:292:0x05dc, B:294:0x05e8, B:293:0x05e1, B:289:0x05c2), top: B:352:0x05aa }] */
    /* JADX WARN: Code duplicated, block: B:293:0x05e1 A[Catch: JSONException -> 0x05f5, TryCatch #3 {JSONException -> 0x05f5, blocks: (B:286:0x05aa, B:288:0x05bd, B:290:0x05c9, B:292:0x05dc, B:294:0x05e8, B:293:0x05e1, B:289:0x05c2), top: B:352:0x05aa }] */
    /* JADX WARN: Code duplicated, block: B:315:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:317:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:318:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:321:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:322:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:340:0x0749  */
    /* JADX WARN: Code duplicated, block: B:343:0x0757 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:356:0x0473 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public void saveConsent(String str) {
        e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        byte b;
        String str2;
        boolean z2;
        boolean z3;
        e eVar2;
        boolean z4;
        h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        e eVar3;
        h hVar3;
        boolean z5;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        String str3;
        e eVar4;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar;
        String strD;
        JSONObject jSONObject;
        M m;
        String str4;
        JSONObject jSONObject2;
        Context context;
        int i;
        SharedPreferences sharedPreferences;
        boolean z6;
        e eVar5;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar2;
        String strD2;
        JSONObject jSONObject3;
        String string;
        JSONObject jSONObject4;
        String string2;
        e eVar6;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar3;
        String strD3;
        String strOptString;
        String str5;
        String str6;
        e eVar7;
        int i2;
        h hVar4;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar4;
        boolean z7;
        SharedPreferences sharedPreferences2;
        boolean z8;
        h hVar5;
        e eVar8;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar4;
        String strD4;
        SharedPreferences sharedPreferences3;
        String string3;
        e eVar9;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar5;
        String strD5;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this;
        new G(oTPublishersHeadlessSDK.a).a(str);
        Context context2 = oTPublishersHeadlessSDK.a;
        Intrinsics.checkNotNullParameter(context2, "context");
        SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z9 = g.a;
        if (z9) {
            if (C0158h.a(Boolean.FALSE, (z9 ? new e(context2, ".OT_CMP_DEFAULT_USER", 0) : new e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                com.onetrust.otpublishers.headless.Internal.Preferences.a aVar5 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences4, string4);
                z = true;
                aVar = aVar5;
            } else {
                if (g.a) {
                    eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                }
            }
            hVar = null;
        } else {
            if (g.a) {
                eVar = new e(context2, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context2, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
            sharedPreferences4 = aVar;
        } else if (z) {
            sharedPreferences4 = hVar;
        }
        boolean zEquals = StringsKt.equals(sharedPreferences4.getString("OT_CMP_REJECT_BUTTON_LI_BEHAVIOUR", ""), "LIActiveIfLegalBasis", true);
        str.getClass();
        str.hashCode();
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
        String str7 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
        switch (b) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 8:
            case 10:
            case 11:
            case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                str2 = str;
                if (!g.a) {
                    oTPublishersHeadlessSDK.b.b(false, true);
                }
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                z3 = false;
                break;
            case 2:
            case 5:
            case OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA /* 9 */:
            case OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY /* 14 */:
                str2 = str;
                oTPublishersHeadlessSDK.saveRejectAll(zEquals);
                z3 = false;
                break;
            case 6:
            case 15:
            case OTResponseCode.UCP_NETWORK_CALL_FAILURE /* 18 */:
                if (g.a) {
                    oTPublishersHeadlessSDK = this;
                    oTPublishersHeadlessSDK.b.h.a(0, true, zEquals);
                    oTPublishersHeadlessSDK.saveCMPConsentValueForVendors(true, false, false);
                    str2 = str;
                    new o(oTPublishersHeadlessSDK.a).a(str2, g.b, true, true);
                    z2 = true;
                } else {
                    oTPublishersHeadlessSDK = this;
                    str2 = str;
                    z2 = false;
                }
                if (!g.a) {
                    OTVendorUtils oTVendorUtils = oTPublishersHeadlessSDK.c;
                    Context context3 = oTPublishersHeadlessSDK.a;
                    SharedPreferences sharedPreferences5 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z10 = g.a;
                    if (!z10) {
                        if (g.a) {
                            eVar2 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new h(context3, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = false;
                            hVar2 = null;
                        }
                        aVar2 = null;
                    } else if (C0158h.a(Boolean.FALSE, (z10 ? new e(context3, ".OT_CMP_DEFAULT_USER", 0) : new e(context3, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string5 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string5);
                        aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context3, sharedPreferences5, string5);
                        z4 = true;
                        hVar2 = null;
                    } else {
                        if (g.a) {
                            eVar2 = new e(context3, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar2 = new e(context3, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar2 = new h(context3, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z4 = true;
                        } else {
                            z4 = false;
                            hVar2 = null;
                        }
                        aVar2 = null;
                    }
                    if (g.a && z4) {
                        sharedPreferences5 = aVar2;
                    } else if (z4) {
                        sharedPreferences5 = hVar2;
                    }
                    oTVendorUtils.saveVendorConsentStatus(sharedPreferences5, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GOOGLE));
                    oTPublishersHeadlessSDK.c.clearValues(oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GOOGLE), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GENERAL));
                    oTPublishersHeadlessSDK.b.a(false, false);
                    new P(oTPublishersHeadlessSDK.a).b();
                    oTPublishersHeadlessSDK.reInitiateLocalVariable();
                }
                z3 = z2;
                break;
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
            case 13:
            case OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY /* 16 */:
            case OTResponseCode.FETCH_API_FAILED /* 17 */:
                saveAllowAll();
                oTPublishersHeadlessSDK = this;
                str2 = str;
                z3 = false;
                break;
            case GattErrors.GATT_CONN_TERMINATE_PEER_USER /* 19 */:
                if (g.a) {
                    try {
                        oTPublishersHeadlessSDK.d.b();
                        oTPublishersHeadlessSDK.d = new O(oTPublishersHeadlessSDK.a);
                    } catch (JSONException unused) {
                        OTLogger.a("OTCMP", 3, "Saving UCP Consents for CMP Flow failed.");
                    }
                    str2 = str;
                    z3 = true;
                } else {
                    O o = oTPublishersHeadlessSDK.d;
                    N.a(o.a, o.d, o.f, o.e);
                    Context context4 = o.c;
                    SharedPreferences sharedPreferences6 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    boolean z11 = g.a;
                    if (!z11) {
                        if (g.a) {
                            eVar3 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new h(context4, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z5 = true;
                        } else {
                            hVar3 = null;
                            z5 = false;
                        }
                        aVar3 = null;
                    } else if (C0158h.a(Boolean.FALSE, (z11 ? new e(context4, ".OT_CMP_DEFAULT_USER", 0) : new e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string6 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                        aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context4, sharedPreferences6, string6);
                        hVar3 = null;
                        z5 = true;
                    } else {
                        if (g.a) {
                            eVar3 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar3 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            hVar3 = new h(context4, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z5 = true;
                        } else {
                            hVar3 = null;
                            z5 = false;
                        }
                        aVar3 = null;
                    }
                    h hVar6 = hVar3;
                    SharedPreferences sharedPreferences7 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
                    boolean z12 = g.a;
                    boolean z13 = z5;
                    if (!z12) {
                        str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                        if (g.a) {
                            eVar4 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string7 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                            strD = dVar.d(string7);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences7, t.a(sb, strD, context4, 0));
                        }
                    } else if (C0158h.a(Boolean.FALSE, (z12 ? new e(context4, ".OT_CMP_DEFAULT_USER", 0) : new e(context4, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string8 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                        str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                        StringBuilder sbA = C0152b.a("activeprofileId = ", string8, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                        com.onetrust.otpublishers.headless.Internal.profile.d dVar6 = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                        String strD6 = dVar6.d(string8);
                        if (strD6 == null) {
                            strD6 = dVar6.d();
                        }
                        new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences7, t.a(sbA, strD6, context4, 0));
                    } else {
                        str3 = "com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER";
                        if (g.a) {
                            eVar4 = new e(context4, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar4 = new e(context4, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string9 = sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb2 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context4);
                            strD = dVar.d(string9);
                            if (strD == null) {
                                strD = dVar.d();
                            }
                            new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences7, t.a(sb2, strD, context4, 0));
                        }
                    }
                    String string10 = ((g.a && z13) ? aVar3 : z13 ? hVar6 : sharedPreferences6).getString("OTT_CULTURE_COMMON_DATA", "");
                    if (d.d(string10)) {
                        jSONObject = new JSONObject();
                    } else {
                        try {
                            jSONObject = new JSONObject(string10);
                        } catch (JSONException e) {
                            C0159i.a(e, new StringBuilder("error while returning common data, err: "), 6, "OneTrust");
                            jSONObject = new JSONObject();
                        }
                    }
                    Context context5 = o.c;
                    M m2 = new M(context5);
                    JSONObject jSONObject5 = new JSONObject();
                    JSONObject jSONObject6 = new JSONObject();
                    if (jSONObject.has("ConsentIntegration")) {
                        m = m2;
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ConsentIntegration");
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString2 = jSONObjectOptJSONObject.optString("RequestInformation");
                            strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                            str5 = strOptString2;
                        } else {
                            strOptString = null;
                            str5 = null;
                        }
                        String str8 = strOptString;
                        try {
                            SharedPreferences sharedPreferences8 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            boolean z14 = g.a;
                            try {
                                try {
                                    try {
                                        if (z14) {
                                            if (b.b((z14 ? new e(context5, ".OT_CMP_DEFAULT_USER", 0) : new e(context5, "OTT_DEFAULT_USER", 0)).b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string11 = sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", "");
                                                str6 = str5;
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string11);
                                                aVar4 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context5, sharedPreferences8, string11);
                                                i2 = 0;
                                                hVar4 = null;
                                            }
                                            z7 = true;
                                            sharedPreferences2 = context5.getSharedPreferences(str3, i2);
                                            z8 = g.a;
                                            if (z8) {
                                                if (z8) {
                                                    eVar9 = new e(context5, ".OT_CMP_DEFAULT_USER", i2);
                                                } else {
                                                    eVar9 = new e(context5, "OTT_DEFAULT_USER", i2);
                                                }
                                                if (b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                    String string12 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    hVar5 = hVar4;
                                                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string12);
                                                    StringBuilder sb3 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                    dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                                    strD5 = dVar5.d(string12);
                                                    if (strD5 != null) {
                                                        strD5 = dVar5.d();
                                                    }
                                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context5.getSharedPreferences(sb3.append(strD5).toString(), 0));
                                                }
                                                if (!g.a && z7) {
                                                    sharedPreferences3 = aVar4;
                                                } else if (z7) {
                                                    sharedPreferences3 = hVar5;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences8;
                                                }
                                                string3 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                                if (string3 == null) {
                                                    string3 = "";
                                                }
                                                jSONObject5.put("identifier", string3);
                                                jSONObject5.put("purposes", m.a());
                                                jSONObject5.put("requestInformation", str6);
                                                jSONObject2 = jSONObject6;
                                                jSONObject2.put("consentApi", str8);
                                                str4 = "consentPayload";
                                                jSONObject2.put(str4, jSONObject5);
                                            } else {
                                                sharedPreferences8 = sharedPreferences8;
                                            }
                                            hVar5 = hVar4;
                                            if (g.a) {
                                                try {
                                                    eVar8 = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                                                } catch (JSONException e2) {
                                                    e = e2;
                                                    str4 = "consentPayload";
                                                    jSONObject2 = jSONObject6;
                                                    C0159i.a(e, new StringBuilder("Error in creating UCP CL payload :"), 6, "UCPConsentLoggingData");
                                                    M m3 = m;
                                                    context = m3.a;
                                                    i = 0;
                                                    sharedPreferences = context.getSharedPreferences(str7, 0);
                                                    z6 = g.a;
                                                    if (z6) {
                                                        if (z6) {
                                                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                                        } else {
                                                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                                                        }
                                                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string13 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sbA2 = C0152b.a("activeprofileId = ", string13, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strD3 = dVar3.d(string13);
                                                            if (strD3 == null) {
                                                                strD3 = dVar3.d();
                                                            }
                                                            C0156f.a(sbA2, strD3, context, 0, sharedPreferences);
                                                        } else {
                                                            i = 0;
                                                            if (g.a) {
                                                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                                                            } else {
                                                                eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                                                            }
                                                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                                String string14 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                                StringBuilder sb4 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                                strD2 = dVar2.d(string14);
                                                                if (strD2 == null) {
                                                                    strD2 = dVar2.d();
                                                                }
                                                                C0156f.a(sb4, strD2, context, 0, sharedPreferences);
                                                            }
                                                        }
                                                    } else {
                                                        if (g.a) {
                                                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                                                        } else {
                                                            eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                                                        }
                                                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                            String string15 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                            StringBuilder sb5 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                            strD2 = dVar2.d(string15);
                                                            if (strD2 == null) {
                                                                strD2 = dVar2.d();
                                                            }
                                                            C0156f.a(sb5, strD2, context, 0, sharedPreferences);
                                                        }
                                                    }
                                                    boolean z15 = g.a;
                                                    com.onetrust.otpublishers.headless.Internal.Network.c cVar = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                                                    String string16 = jSONObject2.getString("consentApi");
                                                    jSONObject3 = jSONObject2.getJSONObject(str4);
                                                    if (jSONObject3 instanceof JSONObject) {
                                                        string = JSONObjectInstrumentation.toString(jSONObject3);
                                                    } else {
                                                        string = jSONObject3.toString();
                                                    }
                                                    cVar.a(string16, 2, string);
                                                    StringBuilder sb6 = new StringBuilder("ucp consent obj");
                                                    jSONObject4 = jSONObject2.getJSONObject(str4);
                                                    if (jSONObject4 instanceof JSONObject) {
                                                        string2 = JSONObjectInstrumentation.toString(jSONObject4);
                                                    } else {
                                                        string2 = jSONObject4.toString();
                                                    }
                                                    OTLogger.a("ConsentLogging", 4, sb6.append(string2).toString());
                                                    String string17 = o.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                                    P p = new P(o.c);
                                                    m3.a(p.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string17);
                                                    o.b(o.d);
                                                    o.b(o.f);
                                                    o.b(o.e);
                                                    p.a();
                                                    reInitiateLocalVariable();
                                                    oTPublishersHeadlessSDK = this;
                                                    str2 = str;
                                                    z3 = false;
                                                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                                    g.c = str2;
                                                    if (!g.a) {
                                                        new com.onetrust.otpublishers.headless.Internal.Helper.r(oTPublishersHeadlessSDK.a).a(str2);
                                                    }
                                                    if (g.a) {
                                                        return;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            } else {
                                                eVar8 = new e(context5, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string18 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb7 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                                strD4 = dVar4.d(string18);
                                                if (strD4 != null) {
                                                    strD4 = dVar4.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context5.getSharedPreferences(sb7.append(strD4).toString(), 0));
                                            }
                                            if (!g.a) {
                                                if (z7) {
                                                    sharedPreferences3 = hVar5;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences8;
                                                }
                                            } else if (z7) {
                                                sharedPreferences3 = hVar5;
                                            } else {
                                                sharedPreferences3 = sharedPreferences8;
                                            }
                                            string3 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                            if (string3 == null) {
                                                string3 = "";
                                            }
                                            jSONObject5.put("identifier", string3);
                                            jSONObject5.put("purposes", m.a());
                                            jSONObject5.put("requestInformation", str6);
                                            jSONObject2 = jSONObject6;
                                            jSONObject2.put("consentApi", str8);
                                            str4 = "consentPayload";
                                            jSONObject2.put(str4, jSONObject5);
                                        } else {
                                            str7 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                                        }
                                        if (z8) {
                                            if (z8) {
                                                eVar9 = new e(context5, ".OT_CMP_DEFAULT_USER", i2);
                                            } else {
                                                eVar9 = new e(context5, "OTT_DEFAULT_USER", i2);
                                            }
                                            if (b.b(eVar9.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                                String string19 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                                hVar5 = hVar4;
                                                OTLogger.a("OTCMP", 3, "activeprofileId = " + string19);
                                                StringBuilder sb8 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar5 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                                strD5 = dVar5.d(string19);
                                                if (strD5 != null) {
                                                    strD5 = dVar5.d();
                                                }
                                                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context5.getSharedPreferences(sb8.append(strD5).toString(), 0));
                                            }
                                            if (!g.a) {
                                                if (z7) {
                                                    sharedPreferences3 = hVar5;
                                                } else {
                                                    sharedPreferences3 = sharedPreferences8;
                                                }
                                            } else if (z7) {
                                                sharedPreferences3 = hVar5;
                                            } else {
                                                sharedPreferences3 = sharedPreferences8;
                                            }
                                            string3 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                            if (string3 == null) {
                                                string3 = "";
                                            }
                                            jSONObject5.put("identifier", string3);
                                            jSONObject5.put("purposes", m.a());
                                            jSONObject5.put("requestInformation", str6);
                                            jSONObject2 = jSONObject6;
                                            jSONObject2.put("consentApi", str8);
                                            str4 = "consentPayload";
                                            jSONObject2.put(str4, jSONObject5);
                                        } else {
                                            sharedPreferences8 = sharedPreferences8;
                                        }
                                        jSONObject2.put(str4, jSONObject5);
                                    } catch (JSONException e3) {
                                        e = e3;
                                        C0159i.a(e, new StringBuilder("Error in creating UCP CL payload :"), 6, "UCPConsentLoggingData");
                                    }
                                    jSONObject2.put("consentApi", str8);
                                    str4 = "consentPayload";
                                } catch (JSONException e4) {
                                    e = e4;
                                    str4 = "consentPayload";
                                }
                                str6 = str5;
                                if (g.a) {
                                    try {
                                        eVar7 = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                                    } catch (JSONException e5) {
                                        e = e5;
                                        str4 = "consentPayload";
                                        jSONObject2 = jSONObject6;
                                        C0159i.a(e, new StringBuilder("Error in creating UCP CL payload :"), 6, "UCPConsentLoggingData");
                                        M m4 = m;
                                        context = m4.a;
                                        i = 0;
                                        sharedPreferences = context.getSharedPreferences(str7, 0);
                                        z6 = g.a;
                                        if (z6) {
                                            if (g.a) {
                                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                                            } else {
                                                eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string110 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sb9 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD2 = dVar2.d(string110);
                                                if (strD2 == null) {
                                                    strD2 = dVar2.d();
                                                }
                                                C0156f.a(sb9, strD2, context, 0, sharedPreferences);
                                            }
                                        } else {
                                            if (z6) {
                                                eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                                            } else {
                                                eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                                            }
                                            if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                String string111 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                StringBuilder sbA3 = C0152b.a("activeprofileId = ", string111, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                                                dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                strD3 = dVar3.d(string111);
                                                if (strD3 == null) {
                                                    strD3 = dVar3.d();
                                                }
                                                C0156f.a(sbA3, strD3, context, 0, sharedPreferences);
                                            } else {
                                                i = 0;
                                                if (g.a) {
                                                    eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                                                } else {
                                                    eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                                                }
                                                if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                                    String string112 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                                    StringBuilder sb10 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                                    dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                                    strD2 = dVar2.d(string112);
                                                    if (strD2 == null) {
                                                        strD2 = dVar2.d();
                                                    }
                                                    C0156f.a(sb10, strD2, context, 0, sharedPreferences);
                                                }
                                            }
                                        }
                                        boolean z16 = g.a;
                                        com.onetrust.otpublishers.headless.Internal.Network.c cVar2 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                                        String string113 = jSONObject2.getString("consentApi");
                                        jSONObject3 = jSONObject2.getJSONObject(str4);
                                        if (jSONObject3 instanceof JSONObject) {
                                            string = jSONObject3.toString();
                                        } else {
                                            string = JSONObjectInstrumentation.toString(jSONObject3);
                                        }
                                        cVar2.a(string113, 2, string);
                                        StringBuilder sb11 = new StringBuilder("ucp consent obj");
                                        jSONObject4 = jSONObject2.getJSONObject(str4);
                                        if (jSONObject4 instanceof JSONObject) {
                                            string2 = jSONObject4.toString();
                                        } else {
                                            string2 = JSONObjectInstrumentation.toString(jSONObject4);
                                        }
                                        OTLogger.a("ConsentLogging", 4, sb11.append(string2).toString());
                                        String string114 = o.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                        P p2 = new P(o.c);
                                        m4.a(p2.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string114);
                                        o.b(o.d);
                                        o.b(o.f);
                                        o.b(o.e);
                                        p2.a();
                                        reInitiateLocalVariable();
                                        oTPublishersHeadlessSDK = this;
                                        str2 = str;
                                        z3 = false;
                                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                        g.c = str2;
                                        if (!g.a) {
                                            new com.onetrust.otpublishers.headless.Internal.Helper.r(oTPublishersHeadlessSDK.a).a(str2);
                                        }
                                        if (g.a) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                } else {
                                    eVar7 = new e(context5, "OTT_DEFAULT_USER", 0);
                                }
                                if (b.b(eVar7.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    hVar4 = new h(context5, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    i2 = 0;
                                    aVar4 = null;
                                    z7 = true;
                                } else {
                                    str3 = str3;
                                    i2 = 0;
                                    hVar4 = null;
                                    aVar4 = null;
                                    z7 = false;
                                }
                                sharedPreferences2 = context5.getSharedPreferences(str3, i2);
                                z8 = g.a;
                                hVar5 = hVar4;
                                if (g.a) {
                                    eVar8 = new e(context5, ".OT_CMP_DEFAULT_USER", 0);
                                } else {
                                    eVar8 = new e(context5, "OTT_DEFAULT_USER", 0);
                                }
                                if (b.b(eVar8.b().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()))) {
                                    String string115 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                                    StringBuilder sb12 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                    dVar4 = new com.onetrust.otpublishers.headless.Internal.profile.d(context5);
                                    strD4 = dVar4.d(string115);
                                    if (strD4 != null) {
                                        strD4 = dVar4.d();
                                    }
                                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, context5.getSharedPreferences(sb12.append(strD4).toString(), 0));
                                }
                                if (!g.a) {
                                    if (z7) {
                                        sharedPreferences3 = hVar5;
                                    } else {
                                        sharedPreferences3 = sharedPreferences8;
                                    }
                                } else if (z7) {
                                    sharedPreferences3 = hVar5;
                                } else {
                                    sharedPreferences3 = sharedPreferences8;
                                }
                                string3 = sharedPreferences3.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                if (string3 == null) {
                                    string3 = "";
                                }
                                jSONObject5.put("identifier", string3);
                                jSONObject5.put("purposes", m.a());
                                jSONObject5.put("requestInformation", str6);
                                jSONObject2 = jSONObject6;
                            } catch (JSONException e6) {
                                e = e6;
                            }
                        } catch (JSONException e7) {
                            e = e7;
                            str7 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                        }
                    } else {
                        m = m2;
                        str4 = "consentPayload";
                        jSONObject2 = jSONObject6;
                        str7 = "com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER";
                    }
                    M m5 = m;
                    context = m5.a;
                    i = 0;
                    sharedPreferences = context.getSharedPreferences(str7, 0);
                    z6 = g.a;
                    if (z6) {
                        if (g.a) {
                            eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                        } else {
                            eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string116 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sb13 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                            dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD2 = dVar2.d(string116);
                            if (strD2 == null) {
                                strD2 = dVar2.d();
                            }
                            C0156f.a(sb13, strD2, context, 0, sharedPreferences);
                        }
                    } else {
                        if (z6) {
                            eVar6 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar6 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar6.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            String string117 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                            StringBuilder sbA4 = C0152b.a("activeprofileId = ", string117, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                            dVar3 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                            strD3 = dVar3.d(string117);
                            if (strD3 == null) {
                                strD3 = dVar3.d();
                            }
                            C0156f.a(sbA4, strD3, context, 0, sharedPreferences);
                        } else {
                            i = 0;
                            if (g.a) {
                                eVar5 = new e(context, ".OT_CMP_DEFAULT_USER", i);
                            } else {
                                eVar5 = new e(context, "OTT_DEFAULT_USER", i);
                            }
                            if (C0158h.a(Boolean.FALSE, eVar5.b(), "OT_ENABLE_MULTI_PROFILE")) {
                                String string118 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                                StringBuilder sb14 = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                                dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                                strD2 = dVar2.d(string118);
                                if (strD2 == null) {
                                    strD2 = dVar2.d();
                                }
                                C0156f.a(sb14, strD2, context, 0, sharedPreferences);
                            }
                        }
                    }
                    boolean z17 = g.a;
                    try {
                        com.onetrust.otpublishers.headless.Internal.Network.c cVar3 = new com.onetrust.otpublishers.headless.Internal.Network.c(context);
                        String string119 = jSONObject2.getString("consentApi");
                        jSONObject3 = jSONObject2.getJSONObject(str4);
                        if (jSONObject3 instanceof JSONObject) {
                            string = jSONObject3.toString();
                        } else {
                            string = JSONObjectInstrumentation.toString(jSONObject3);
                        }
                        cVar3.a(string119, 2, string);
                        StringBuilder sb15 = new StringBuilder("ucp consent obj");
                        jSONObject4 = jSONObject2.getJSONObject(str4);
                        if (jSONObject4 instanceof JSONObject) {
                            string2 = jSONObject4.toString();
                        } else {
                            string2 = JSONObjectInstrumentation.toString(jSONObject4);
                        }
                        OTLogger.a("ConsentLogging", 4, sb15.append(string2).toString());
                    } catch (JSONException e8) {
                        C0159i.a(e8, new StringBuilder("Error while logging consent for UCP."), 5, "ConsentLogging");
                    }
                    String string1110 = o.a.b().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                    P p3 = new P(o.c);
                    m5.a(p3.a.getInt("OT_UCP_USER_CONSENT_STATUS", -1), string1110);
                    o.b(o.d);
                    o.b(o.f);
                    o.b(o.e);
                    p3.a();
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
        g.c = str2;
        if (!g.a) {
            new com.onetrust.otpublishers.headless.Internal.Helper.r(oTPublishersHeadlessSDK.a).a(str2);
        }
        if (g.a || z3) {
            return;
        }
        new o(oTPublishersHeadlessSDK.a).a(str2, g.b, false, true);
    }

    public void saveRejectAll(boolean z) {
        if (g.a) {
            this.b.h.a(0, false, z);
            saveCMPConsentValueForVendors(false, false, z);
        }
        if (!g.a) {
            this.b.b(false, false);
        }
        reInitiateLocalVariable();
    }

    public void setEnvironment(String str) {
        this.e = str;
        if (g.a) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            g.b = str;
        }
    }

    public void setFetchDataURL(String str) {
        this.f = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, OTCallback oTCallback, com.onetrust.otpublishers.headless.Internal.profile.d dVar) {
        String strA = dVar.a(oTSdkParams);
        if (!dVar.e(strA)) {
            dVar.f(dVar.a(oTSdkParams));
            OTLogger.a("MultiprofileConsent", 3, "Downloading the data for dsid = " + dVar.c());
            return true;
        }
        com.onetrust.otpublishers.headless.Internal.profile.e eVar = new com.onetrust.otpublishers.headless.Internal.profile.e(this.a);
        if (!eVar.a.b().getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            String strC = dVar.c();
            OTLogger.a("MultiprofileConsent", 4, "Multi Profile Consent is disabled.");
            if (dVar.f(dVar.a(oTSdkParams)) <= 0 || strC == null || d.d(strC)) {
                return true;
            }
            C0153c.a(eVar.a, "OT_MULTI_PROFILE_DELETE_ID", strC);
            return true;
        }
        int iE = dVar.e();
        int i = eVar.a.b().getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
        if (iE < i) {
            C0154d.a("setMultiProfileConfig: profile created and set to ", 3, strA, "MultiprofileConsent");
            dVar.f(dVar.a(oTSdkParams));
            return true;
        }
        OTLogger.a("MultiprofileConsent", 5, "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
        OTLogger.a("MultiprofileConsent", 3, "multiProfileCount = " + iE + ", multiProfileLimit = " + i);
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.a.getResources().getString(R.string.err_ott_multi_profile_max_limit), ""));
        return false;
    }

    public boolean setOTCache(OTCache oTCache) {
        Context context = this.a;
        if (!C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            return d.c(context, oTCache.getDataSubjectIdentifier());
        }
        String dataSubjectIdentifier = oTCache.getDataSubjectIdentifier();
        if (dataSubjectIdentifier == null) {
            OTLogger.a("OTCacheHandler", 4, "setDataSubjectIdentifier: Pass a valid identifier.");
            return false;
        }
        OTLogger.a("OTCacheHandler", 5, "This method is now deprecated and replaced with renameProfile().");
        if (d.d(dataSubjectIdentifier)) {
            return switchUserProfile(dataSubjectIdentifier);
        }
        return new com.onetrust.otpublishers.headless.Internal.profile.d(context).a(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(dataSubjectIdentifier).build());
    }

    public void setOTOfflineData(JSONObject jSONObject) {
        try {
            com.onetrust.otpublishers.headless.Internal.Network.g.a(this.a, this, jSONObject);
            Context context = this.a;
            if (g.a) {
                g.a(context, true);
            } else {
                new com.onetrust.otpublishers.headless.Internal.Preferences.g(context).b(true);
            }
        } catch (JSONException unused) {
            OTLogger.a("OTPublishersHeadlessSDK", 6, "Error on setting offline data.");
            OTLogger.a("OTPublishersHeadlessSDK", 3, "Setting OfflineDataSetFlag to false.");
            Context context2 = this.a;
            if (g.a) {
                g.a(context2, false);
            } else {
                new com.onetrust.otpublishers.headless.Internal.Preferences.g(context2).b(false);
            }
        }
    }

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
        return z;
    }

    public void setupUI(AppCompatActivity appCompatActivity, int i) {
        callSetupUI(appCompatActivity, i, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0084  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    public boolean shouldShowBanner() {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        boolean z = true;
        if (!g.a) {
            return showBannerReason() > -1;
        }
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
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
            if (d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h())) {
                return -1;
            }
            return new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).b(getLegacyBannerData());
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while computing show banner status,returning default value as false: "), 6, "OTPublishersHeadlessSDK");
            return -1;
        }
    }

    public void showBannerUI(AppCompatActivity appCompatActivity) {
        a(appCompatActivity, null);
    }

    public void showConsentPurposesUI(FragmentActivity fragmentActivity) {
        callShowConsentPreferencesUI(fragmentActivity, null);
    }

    public void showPreferenceCenterUI(AppCompatActivity appCompatActivity) {
        callShowPreferenceCenterUI(appCompatActivity, null);
    }

    public void startOtSdkNetworkCall(String str, String str2, String str3, OTCallback oTCallback) {
        if (!d.h(str3)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, this.a.getResources().getString(R.string.warn_invalid_lang));
        }
        if (!g.a) {
            new com.onetrust.otpublishers.headless.Internal.Network.c(this.a).a(str, str2, str3, oTCallback, this.e, this.f, this);
            return;
        }
        com.onetrust.otpublishers.headless.cmp.api.a aVar = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
        String str4 = g.b;
        Intrinsics.checkNotNullParameter(str4, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        aVar.a(aVar.a, (LifecycleOwner) null, new com.onetrust.otpublishers.headless.cmp.api.g(aVar, str4, oTCallback));
    }

    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Deprecated
    public boolean switchUserProfile(String str) {
        boolean zB = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b(str, this, null, false, this.e, this.f);
        if (zB) {
            reInitiateLocalVariable();
        }
        return zB;
    }

    public void updateAllSDKConsentStatus(JSONArray jSONArray, boolean z) {
        x xVar = this.b;
        if (g.a) {
            xVar.h.a(jSONArray, z);
            return;
        }
        K k = xVar.g;
        String string = k.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (d.d(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string2 = jSONArray.get(i).toString();
                if (jSONObject.has(string2) && 2 != jSONObject.getInt(string2)) {
                    k.c.put(string2, z ? 1 : 0);
                }
            }
            OTLogger.a("SdkListHelper", 4, "Updated All SDK status for  - " + k.c);
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder("Error while updating all sdk status "), 6, "SdkListHelper");
        }
    }

    public void updateAllVendorsConsentLocal(String str, boolean z) {
        updateAllVendorsConsentLocal(str, z, false);
    }

    public void updatePurposeLegitInterest(String str, boolean z) {
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid ID " + str + " passed to update Purpose LegitInterest");
            return;
        }
        x xVar = this.b;
        if (g.a) {
            xVar.h.b(str, z);
            return;
        }
        try {
            if (!new JSONObject(xVar.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(E.b(str))) {
                OTLogger.a("CustomGroupDetails", 5, "Legitimate Interest value not updated for Purpose ".concat(str));
            } else {
                xVar.c.put(str, z ? 1 : 0);
                OTLogger.a("CustomGroupDetails", 4, "Legitimate Interest value updated for Purpose " + str + " with value : " + z);
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("error in updating purpose legitimate interest status. err = "), 6, "CustomGroupDetails");
        }
    }

    public void updateSDKConsentStatus(String str, boolean z) {
        x xVar = this.b;
        if (g.a) {
            xVar.h.c(str, z);
        } else {
            xVar.g.b(str, z);
        }
    }

    public void updateUCPurposeConsent(String str, boolean z) {
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Purposes");
        } else {
            this.d.a(str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:54:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    public void updateVendorConsent(String str, String str2, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        boolean z2;
        SharedPreferences sharedPreferences;
        boolean z3;
        e eVar;
        SharedPreferences sharedPreferences2;
        e eVar2;
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (d.d(str2)) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            } else {
                this.c.updateVendorConsentStatus(str, str2, z);
                return;
            }
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            String str3 = "GeneralVendors";
            if (d.d(str2)) {
                OTLogger.a("GeneralVendors", 5, "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            Context context = this.a;
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z4 = g.a;
            h hVar = null;
            if (z4) {
                if (C0158h.a(Boolean.FALSE, (z4 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string);
                    z2 = true;
                }
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
                z3 = g.a;
                if (z3) {
                    if (z3) {
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string2 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                        new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string2);
                    } else {
                        if (g.a) {
                            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            eVar = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        }
                    }
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
                if (!g.a && z2) {
                    sharedPreferences2 = aVar;
                } else if (z2) {
                    sharedPreferences2 = hVar;
                } else {
                    sharedPreferences2 = sharedPreferences3;
                }
                if (sharedPreferences2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
                    if (!g.a && z2) {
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
            if (C0158h.a(Boolean.FALSE, (g.a ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                aVar = null;
                z2 = true;
                hVar = new h(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                aVar = null;
                z2 = false;
            }
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
            z3 = g.a;
            if (z3) {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            } else {
                if (z3) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string3);
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            }
            if (!g.a) {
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
                if (!g.a) {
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

    public void updateVendorLegitInterest(String str, String str2, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z);
        }
    }

    public void writeLogsToFile(boolean z, boolean z2) {
        if (z) {
            OTLogger.open(this.a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, 1000000);
        } else if (z2 && !z) {
            OTLogger.a("OTPublishersHeadlessSDK", 4, "Write To File Should be Enabled!");
        }
        OTLogger.g = z;
        OTLogger.h = z2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0070  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:16:0x0087  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    public void fetchPreferencesCmpApiData(OTCallback oTCallback) {
        e eVar;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        OTLogger.a("OneTrust", 3, "fetchPreferencesCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    hVar = null;
                    aVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                hVar = null;
                aVar = null;
            }
        }
        if (g.a && z) {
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
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) >= 2 && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "PC data retrieved", !(jSONObject instanceof JSONObject) ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
            Intrinsics.checkNotNullParameter("", AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("PC", "type");
            aVar2.a(aVar2.a, (LifecycleOwner) null, new k(aVar2, "PC", this, oTCallback));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x006d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x0088  */
    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    public void fetchVendorsCmpApiData(OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        OTLogger.a("OneTrust", 3, "fetchVendorsCmpApiData called");
        Context context = this.a;
        Intrinsics.checkNotNullParameter(context, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(context);
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = g.a;
        if (z2) {
            if (C0158h.a(Boolean.FALSE, (z2 ? new e(context, ".OT_CMP_DEFAULT_USER", 0) : new e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (g.a && z) {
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
        if (new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(this.a) == 3 && !d.d(string3)) {
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Vendor data retrieved", string3));
            }
        } else {
            com.onetrust.otpublishers.headless.cmp.api.a aVar2 = new com.onetrust.otpublishers.headless.cmp.api.a(this.a);
            Intrinsics.checkNotNullParameter("", AssuranceConstants.DataStoreKeys.ENVIRONMENT);
            Intrinsics.checkNotNullParameter(this, "sdk");
            Intrinsics.checkNotNullParameter("VL", "type");
            aVar2.a(aVar2.a, (LifecycleOwner) null, new k(aVar2, "VL", this, oTCallback));
        }
    }

    public void setupUI(FragmentActivity fragmentActivity, int i) {
        callSetupUI(fragmentActivity, i, null);
    }

    public void showBannerUI(FragmentActivity fragmentActivity) {
        a(fragmentActivity, null);
    }

    public void showConsentUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        if (i != 0) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        if (g.a) {
            OTLogger.a("OneTrust", 2, "Rendering age gat UI.");
            com.onetrust.otpublishers.headless.UI.Helper.e.a(fragmentActivity, oTConfiguration, oTConsentUICallback);
        } else if (d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h())) {
            OTLogger.a("OneTrust", 6, "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
        } else {
            com.onetrust.otpublishers.headless.UI.Helper.e.a(fragmentActivity, oTConfiguration, oTConsentUICallback);
        }
    }

    public void showPreferenceCenterUI(FragmentActivity fragmentActivity) {
        callShowPreferenceCenterUI(fragmentActivity, null);
    }

    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, z, oTCallback);
    }

    public void updateAllVendorsConsentLocal(String str, boolean z, boolean z2) {
        this.c.updateAllVendorsConsentLocal(str, z, z2);
        this.c.updateVendorObjectLocalState(str);
    }

    public void updatePurposeConsent(String str, boolean z) {
        OTLogger.a("OTPublishersHeadlessSDK", 2, "updatePurposeConsent");
        if (this.b.c(str, z)) {
            OTLogger.a("OTPublishersHeadlessSDK", 2, "updated purpose consent - " + str + " status - " + z + "\n");
            try {
                OTLogger.a("OTPublishersHeadlessSDK", 2, "updating general vendor status");
                this.b.a(str, z, this.c, this);
            } catch (Exception unused) {
                OTLogger.a("OTPublishersHeadlessSDK", 6, "Error on updating general vendor status.");
            }
        }
    }

    public void refreshUI(FragmentActivity fragmentActivity) {
        if (g.a) {
            return;
        }
        n.b(fragmentActivity);
    }

    public void setupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        callSetupUI(fragmentActivity, i, oTConfiguration);
    }

    public void showBannerUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        a(fragmentActivity, oTConfiguration);
    }

    public void showPreferenceCenterUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        callShowPreferenceCenterUI(fragmentActivity, oTConfiguration);
    }

    public void updateAllVendorsConsentLocal(boolean z) {
        this.c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z, false);
    }

    public int getUCPurposeConsent(String str, String str2) {
        if (!d.d(str2) && !d.d(str)) {
            return this.d.a(str, str2);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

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
            C0159i.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }

    public void switchUserProfile(String str, OTCallback oTCallback) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        Context context = this.a;
        if (g.a) {
            eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
        } else {
            eVar = new e(context, "OTT_DEFAULT_USER", 0);
        }
        if (dVar.b(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f)) {
            reInitiateLocalVariable();
        }
    }

    public void updateUCPurposeConsent(String str, String str2, boolean z) {
        if (!d.d(str2) && !d.d(str)) {
            if (getUCPurposeConsent(str2) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
                return;
            } else {
                this.d.d(str.trim() + str2.trim(), str, z);
                return;
            }
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Topics");
    }

    @Deprecated
    public void updateVendorLegitInterest(String str, boolean z) {
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (g.a) {
                this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
            } else {
                if (getDomainGroupData().isNull("LegIntSettings")) {
                    return;
                }
                if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                    this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
                } else {
                    OTLogger.a("OTPublishersHeadlessSDK", 5, "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
                }
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error while checking LI feature toggle"), 6, "OTPublishersHeadlessSDK");
        }
    }

    public void renameProfile(OTRenameProfileParams oTRenameProfileParams, OTCallback oTCallback) {
        if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(oTRenameProfileParams)) {
            this.b = new x(this.a);
            reInitVendorArray();
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.a.getResources().getString(R.string.ott_profile_rename_profile_success), ""));
            return;
        }
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.a.getResources().getString(R.string.ott_profile_rename_profile_error), ""));
    }

    public void addEventListener(FragmentActivity fragmentActivity, OTEventListener oTEventListener) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) fragmentActivity, "OTPublishersHeadlessSDK")) {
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
            Fragment fragmentFindFragmentByTag = d.a(fragmentActivity, str) ? fragmentActivity.getSupportFragmentManager().findFragmentByTag(str) : null;
            if (fragmentFindFragmentByTag instanceof C0206b) {
                C0206b c0206b = (C0206b) fragmentFindFragmentByTag;
                c0206b.getClass();
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                c0206b.d = aVar;
            }
            if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0213i) {
                ((ViewOnClickListenerC0213i) fragmentFindFragmentByTag).C = aVar;
            }
            if (fragmentFindFragmentByTag instanceof ViewOnClickListenerC0212h) {
                ((ViewOnClickListenerC0212h) fragmentFindFragmentByTag).Y = aVar;
            }
            if (fragmentFindFragmentByTag instanceof u) {
                u uVar = (u) fragmentFindFragmentByTag;
                uVar.getClass();
                Intrinsics.checkNotNullParameter(aVar, "eventListenerSetter");
                uVar.c = aVar;
            }
        }
    }

    public void deleteProfile(String str, OTCallback oTCallback) {
        e eVar;
        if (str != null && !d.d(str)) {
            com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
            Context context = this.a;
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            dVar.a(str, this, oTCallback, eVar.b().getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f);
            reInitiateLocalVariable();
            return;
        }
        OTLogger.a("OneTrust", 5, "Empty profileId passed to delete the profile.");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.a.getResources().getString(R.string.ott_profile_delete_profile_error), ""));
    }

    public int getUCPurposeConsent(String str, String str2, String str3) {
        if (!d.d(str3) && !d.d(str2) && !d.d(str)) {
            return this.d.a(str, str3, str2);
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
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
    public void updatePurposeConsent(String str, boolean z, boolean z2) {
        if (z2) {
            x xVar = this.b;
            OTVendorUtils oTVendorUtils = this.c;
            if (xVar.c(str, z)) {
                if (d.d(xVar.f)) {
                    try {
                        xVar.f = xVar.b();
                    } catch (JSONException unused) {
                        OTLogger.a("CustomGroupDetails", 6, "Error on creating valid consent able parent child map.");
                    }
                }
                String str2 = xVar.f;
                if (!d.d(str2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        boolean z3 = false;
                        if (jSONObject.has(str)) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            for (int i = 0; i < jSONArray.length(); i++) {
                                String string = jSONArray.get(i).toString();
                                xVar.c(string, z);
                                xVar.a(string, z);
                            }
                        } else {
                            String strA = xVar.a(str);
                            if (strA != null && !d.d(strA)) {
                                JSONArray jSONArray2 = jSONObject.getJSONArray(strA);
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= jSONArray2.length()) {
                                        z3 = true;
                                        break;
                                    } else if (xVar.b(jSONArray2.get(i2).toString()) != 1) {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                                xVar.c(strA, z3);
                            }
                        }
                    } catch (JSONException e) {
                        C0159i.a(e, new StringBuilder("Error on getting parent child JSON. Error message = "), 6, "CustomGroupDetails");
                    }
                }
                try {
                    xVar.a(str, z, oTVendorUtils, this);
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

    @Deprecated
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        OTLogger.a("OTPublishersHeadlessSDK", 3, "getVendorListUI: " + vendorListWithUserSelection.length() + "," + vendorListWithUserSelection);
        return vendorListWithUserSelection;
    }

    public void updateUCPurposeConsent(String str, String str2, String str3, boolean z) {
        if (!d.d(str3) && !d.d(str2) && !d.d(str)) {
            if (getUCPurposeConsent(str3) < 1) {
                OTLogger.a("OTPublishersHeadlessSDK", 5, "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
                return;
            } else if (g.a) {
                this.d.a(str3, str, z);
                return;
            } else {
                this.d.a(str2, str.trim() + str3.trim() + str2.trim(), str, z);
                return;
            }
        }
        OTLogger.a("OTPublishersHeadlessSDK", 5, "Invalid id passed to update Custom Preference Options");
    }

    @Deprecated
    public void updateVendorConsent(String str, boolean z) {
        if (d.d(str)) {
            OTLogger.a("OTPublishersHeadlessSDK", 5, "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005b  */
    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    public JSONObject getVendorListData(String str) {
        e eVar;
        boolean z;
        h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        e eVar2;
        JSONObject jSONObject;
        e eVar3;
        e eVar4;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z2 = g.a;
        if (z2) {
            if (z2) {
                eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
                z = true;
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                } else {
                    z = false;
                    hVar = null;
                }
                aVar = null;
            }
        } else {
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                z = false;
                hVar = null;
            }
            aVar = null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat(".OT_CMP_DEFAULT_USER"), 0);
        boolean z3 = g.a;
        if (z3) {
            if (z3) {
                eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar3 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
            } else {
                if (g.a) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
        } else {
            if (g.a) {
                eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                new h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
        }
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            if (g.a) {
                jSONObject = new com.onetrust.otpublishers.headless.cmp.a(this.a).b();
            } else {
                if (g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string3 = sharedPreferences.getString("OT_GENERAL_VENDORS", "");
                if (!d.d(string3)) {
                    try {
                        jSONObject = new JSONObject(string3);
                    } catch (JSONException e) {
                        C0164n.a("Something went wrong while parsing savedGeneral Vendors: ", e, 3, "GeneralVendors");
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
            if (g.a) {
                return new com.onetrust.otpublishers.headless.cmp.a(this.a).c();
            }
            try {
                if (g.a && z) {
                    sharedPreferences = aVar;
                } else if (z) {
                    sharedPreferences = hVar;
                }
                String string4 = sharedPreferences.getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                if (d.d(string4)) {
                    return null;
                }
                return new JSONObject(string4);
            } catch (JSONException e2) {
                C0159i.a(e2, new StringBuilder("error while getting culture data json on getActiveGoogleVendors, err: "), 6, "OneTrust");
                return null;
            }
        }
        return getVendorListData();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0134  */
    /* JADX WARN: Code duplicated, block: B:45:0x013b  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:50:0x015b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0167  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec A[RETURN] */
    public int getConsentStatusForGroupId(String str, String str2) {
        int i;
        e eVar;
        int i2;
        SharedPreferences sharedPreferences;
        boolean z;
        h hVar;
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
        if (d.d(str)) {
            C0154d.a("Invalid custom group Id passed - ", 4, str, "OTPublishersHeadlessSDK");
            return -1;
        }
        if (g.a) {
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
            boolean z4 = g.a;
            if (z4) {
                if (z4) {
                    eVar4 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar4 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar4.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                    StringBuilder sbA = C0152b.a("activeprofileId = ", string6, 3, "OTCMP", "com.onetrust.otpublishers.headless.preference.OT_CMP_USER.");
                    com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                    String strD = dVar.d(string6);
                    if (strD == null) {
                        strD = dVar.d();
                    }
                    i2 = 0;
                    new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sbA, strD, context, 0));
                } else {
                    i = 0;
                }
                boolean z5 = g.a;
                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
                z = g.a;
                hVar = null;
                if (!z) {
                    if (z) {
                        eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                    } else {
                        eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        String string7 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                        OTLogger.a("OTCMP", 3, "activeprofileId = " + string7);
                        aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string7);
                    } else {
                        if (g.a) {
                            z2 = false;
                            eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                        } else {
                            z2 = false;
                            eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                        }
                        if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                            aVar = null;
                            hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        } else {
                            z3 = z2;
                            aVar = null;
                        }
                    }
                    z3 = true;
                } else {
                    if (g.a) {
                        z2 = false;
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z3 = true;
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                if (!g.a && z3) {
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
            if (g.a) {
                eVar = new e(context, ".OT_CMP_DEFAULT_USER", i);
            } else {
                eVar = new e(context, "OTT_DEFAULT_USER", i);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string8 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                StringBuilder sb = new StringBuilder("com.onetrust.otpublishers.headless.preference.OTT_USER_");
                com.onetrust.otpublishers.headless.Internal.profile.d dVar2 = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
                String strD2 = dVar2.d(string8);
                if (strD2 == null) {
                    strD2 = dVar2.d();
                }
                i2 = 0;
                new com.onetrust.otpublishers.headless.Internal.Preferences.d(sharedPreferences2, t.a(sb, strD2, context, 0));
            } else {
                i2 = 0;
            }
            boolean z6 = g.a;
            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", i2);
            z = g.a;
            hVar = null;
            if (!z) {
                if (z) {
                    eVar3 = new e(context, ".OT_CMP_DEFAULT_USER", i2);
                } else {
                    eVar3 = new e(context, "OTT_DEFAULT_USER", i2);
                }
                if (C0158h.a(Boolean.FALSE, eVar3.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string9 = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string9);
                } else {
                    if (g.a) {
                        z2 = false;
                        eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        z2 = false;
                        eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        aVar = null;
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    } else {
                        z3 = z2;
                        aVar = null;
                    }
                }
                z3 = true;
            } else {
                if (g.a) {
                    z2 = false;
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    z2 = false;
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    aVar = null;
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = z2;
                    aVar = null;
                }
            }
            if (!g.a) {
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
        int iA = new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).a(str);
        return iA == -1 ? "active".equalsIgnoreCase(str2) ? 1 : 0 : iA;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0090  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094  */
    /* JADX WARN: Code duplicated, block: B:21:0x009a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b7  */
    public final void a(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        JSONObject jSONObject;
        e eVar2;
        if (!d.d(new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).h()) && !g.a) {
            f.a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SHOW_BANNER_CALLED)), this);
            return;
        }
        if (g.a) {
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "ctx");
            new JSONObject();
            new JSONObject();
            Intrinsics.checkNotNull(context);
            boolean z = false;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
            boolean z2 = g.a;
            if (z2) {
                if (z2) {
                    eVar2 = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                    aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                    z = true;
                    hVar = null;
                } else {
                    if (g.a) {
                        eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new e(context, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z = true;
                        aVar = null;
                    } else {
                        aVar = null;
                        hVar = null;
                    }
                }
            } else {
                if (g.a) {
                    eVar = new e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
            if (g.a && z) {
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
            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
                f.a(fragmentActivity, this.g, oTConfiguration, new com.onetrust.otpublishers.headless.cmp.a(this.a).a(this.a, true), this);
                return;
            }
        }
        OTLogger.a("OneTrust", 6, this.a.getString(R.string.str_ot_renderui_error_msg));
    }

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
            if (g.a) {
                return this.c.getCMPVendorDetails(this.a, OTVendorListMode.IAB, String.valueOf(i), OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
            }
            return Q.a(i, this.a, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
        } catch (JSONException e) {
            C0159i.a(e, new StringBuilder(VENDOR_DETAILS_ERROR_MSG), 6, "OTPublishersHeadlessSDK");
            return null;
        }
    }
}
