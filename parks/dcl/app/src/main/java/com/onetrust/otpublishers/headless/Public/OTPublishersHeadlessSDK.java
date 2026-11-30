package com.onetrust.otpublishers.headless.Public;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.braze.models.inappmessage.InAppMessageBase;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.material.snackbar.Snackbar;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Internal.Event.a;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.i;
import com.onetrust.otpublishers.headless.Internal.Helper.j;
import com.onetrust.otpublishers.headless.Internal.Helper.q;
import com.onetrust.otpublishers.headless.Internal.Helper.t;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.v;
import com.onetrust.otpublishers.headless.Internal.Helper.y;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.d;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Internal.b;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.UI.Helper.c;
import com.onetrust.otpublishers.headless.UI.UIProperty.o;
import com.onetrust.otpublishers.headless.UI.UIProperty.w;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.UI.fragment.OTBannerFragment;
import com.onetrust.otpublishers.headless.UI.fragment.OTSDKListFragment;
import com.onetrust.otpublishers.headless.UI.fragment.OTVendorListFragment;
import com.onetrust.otpublishers.headless.UI.fragment.e;
import com.onetrust.otpublishers.headless.UI.fragment.g;
import com.onetrust.otpublishers.headless.UI.fragment.k;
import com.onetrust.otpublishers.headless.UI.fragment.l;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class OTPublishersHeadlessSDK {
    public static final String VENDOR_DETAILS_ERROR_MSG = "Error in getting vendorDetails , error = ";
    public Context a;
    public j b;
    public OTVendorUtils c;
    public z d;
    public String e;
    public String f;
    public a g;

    public OTPublishersHeadlessSDK(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new j(applicationContext);
        this.c = new OTVendorUtils(getVendorListData(), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
        this.g = new a();
        this.d = new z(this.a);
    }

    @Keep
    public static void enableOTSDKLog(int i) {
        OTLogger.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    public final void a(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        f fVar;
        JSONObject jSONObject;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        String string = "";
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            String string2 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(6, "OneTrust", this.a.getString(R$string.str_ot_renderui_error_msg));
        } else {
            new com.onetrust.otpublishers.headless.UI.Helper.b().a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(110, OTUIDisplayReason.getResponseMessage(110)));
        }
    }

    @Keep
    public void addEventListener(FragmentActivity fragmentActivity, OTEventListener oTEventListener) {
        if (!com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(fragmentActivity, "OTPublishersHeadlessSDK")) {
            OTLogger.a(5, "OneTrust", "addEventListener: activity passed - null");
            return;
        }
        addEventListener(oTEventListener);
        a eventListenerSetter = this.g;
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
            Fragment fragmentFindFragmentByTag = b.a(fragmentActivity, str) ? fragmentActivity.getSupportFragmentManager().findFragmentByTag(str) : null;
            if (fragmentFindFragmentByTag instanceof OTBannerFragment) {
                OTBannerFragment oTBannerFragment = (OTBannerFragment) fragmentFindFragmentByTag;
                oTBannerFragment.getClass();
                Intrinsics.checkNotNullParameter(eventListenerSetter, "eventListenerSetter");
                oTBannerFragment.c = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof com.onetrust.otpublishers.headless.UI.fragment.f) {
                ((com.onetrust.otpublishers.headless.UI.fragment.f) fragmentFindFragmentByTag).B = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof e) {
                ((e) fragmentFindFragmentByTag).Y = eventListenerSetter;
            }
            if (fragmentFindFragmentByTag instanceof OTVendorListFragment) {
                OTVendorListFragment oTVendorListFragment = (OTVendorListFragment) fragmentFindFragmentByTag;
                oTVendorListFragment.getClass();
                Intrinsics.checkNotNullParameter(eventListenerSetter, "eventListenerSetter");
                oTVendorListFragment.c = eventListenerSetter;
            }
        }
    }

    @Keep
    public void appendCustomDataElements(JSONObject jSONObject) {
        f fVar;
        Context context = this.a;
        new JSONObject();
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("OT_DS_DATA_ELEMENT_OBJECT", jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).apply();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0086 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:9:0x004e, B:11:0x005a, B:18:0x0080, B:20:0x0086, B:17:0x007b, B:16:0x0063), top: B:28:0x004e, inners: #1 }] */
    public final void b(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        f fVar;
        JSONObject jSONObject;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        String string = "";
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            String string2 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(6, "OneTrust", this.a.getString(R$string.str_ot_renderui_error_msg));
        } else {
            new c().a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, OTUIDisplayReason.getResponseMessage(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x01af  */
    public void callSetupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        f fVar;
        boolean z;
        JSONObject jSONObject;
        f fVar2;
        boolean z2;
        int i2;
        int i3;
        boolean z3;
        int iShowBannerReason = showBannerReason();
        if (iShowBannerReason > -1 && i == 0) {
            new com.onetrust.otpublishers.headless.UI.Helper.b().a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(iShowBannerReason, OTUIDisplayReason.getResponseMessage(iShowBannerReason)));
            return;
        }
        if (iShowBannerReason > -1 && i == 1) {
            int i4 = iShowBannerReason + 100;
            new c().a(fragmentActivity, this.g, oTConfiguration, new OTUIDisplayReason(i4, OTUIDisplayReason.getResponseMessage(i4)));
            return;
        }
        OTLogger.a(5, "OneTrust", "Not Showing UI, this could be because the consent has been taken already or its configured not to show UI.");
        com.onetrust.otpublishers.headless.Internal.syncnotif.c cVar = new com.onetrust.otpublishers.headless.Internal.syncnotif.c();
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        f fVar3 = null;
        if (u.a(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            String string = sharedPreferences.getString("OT_MOBILE_DATA", "");
            jSONObject = !b.c(string) ? new JSONObject(string) : new JSONObject();
        } catch (JSONException e) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e.getMessage());
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObject)) {
            i2 = 10;
            i3 = 10;
        } else {
            try {
                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) && jSONObject.has("ntfyConfigData")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("ntfyConfigData");
                    cVar.c = jSONObject2.optBoolean("show");
                    cVar.d = jSONObject2.optInt(InAppMessageBase.DURATION) * 1000;
                    if (cVar.c && jSONObject2.has("complete") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("complete"))) {
                        cVar.b = jSONObject2.getJSONObject("complete");
                    }
                    if (cVar.c && jSONObject2.has("sync") && !com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2.getJSONObject("sync"))) {
                        cVar.a = jSONObject2.getJSONObject("sync");
                    }
                }
            } catch (JSONException e2) {
                OTLogger.a(6, "SyncNotification", "parsing failed: " + e2);
            }
            if (cVar.c && com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(fragmentActivity, "AppDataParser")) {
                SharedPreferences sharedPreferences2 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar2 = new f(fragmentActivity, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                } else {
                    fVar2 = null;
                    z2 = false;
                }
                if (z2) {
                    sharedPreferences2 = fVar2;
                }
                i2 = 10;
                i3 = sharedPreferences2.getInt("OT_SHOW_SYNC_NOTIFICATION", 10);
            } else {
                i2 = 10;
                i3 = 10;
            }
        }
        cVar.e = i3;
        boolean z4 = i3 > i2;
        if (!z4 || cVar.d <= 0) {
            OTLogger.a(4, "SyncNotification", "Show Sync Notification:" + z4 + ",duration: " + cVar.d);
            return;
        }
        OTLogger.a(4, "SyncNotification", "Showing Sync Notification");
        SharedPreferences sharedPreferences3 = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar3 = new f(fragmentActivity, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ui type ");
        sb.append((z3 ? fVar3 : sharedPreferences3).getInt("OT_UI_MODE_TYPE", 102));
        OTLogger.a(4, "OneTrust", sb.toString());
        if (z3) {
            sharedPreferences3 = fVar3;
        }
        Snackbar snackbarA = sharedPreferences3.getInt("OT_UI_MODE_TYPE", 102) == 101 ? new com.onetrust.otpublishers.headless.Internal.syncnotif.b().a(fragmentActivity, oTConfiguration, this, cVar) : new com.onetrust.otpublishers.headless.Internal.syncnotif.a().a(fragmentActivity, oTConfiguration, this, cVar);
        if (snackbarA != null) {
            snackbarA.show();
            cVar.a(fragmentActivity);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #2 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:52:0x000f, inners: #0 }] */
    public void callShowConsentPreferencesUI(final FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        w wVarA;
        JSONObject jSONObject;
        String string = "";
        try {
            String string2 = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(6, "OneTrust", this.a.getString(R$string.str_ot_renderui_error_msg));
            return;
        }
        try {
            wVarA = new x(fragmentActivity).a(getUcpHandler(), 22);
        } catch (JSONException e3) {
            OTLogger.a(6, "OneTrust", "Error in getting consent preferences data :" + e3.getMessage());
            wVarA = null;
        }
        if (b.a(fragmentActivity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
            return;
        }
        if (wVarA != null && u.a(wVarA.a, false)) {
            if (wVarA.h.size() > 0) {
                final l lVar = new l();
                Bundle bundle = new Bundle();
                bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                lVar.setArguments(bundle);
                lVar.m = this;
                try {
                    lVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                } catch (IllegalStateException e4) {
                    OTLogger.a(3, "OneTrust", "Activity in illegal state to add a UCP fragment " + e4);
                    if (fragmentActivity == null) {
                        OTLogger.a(6, "OneTrust", "showUIOnForeground UCP: Activity is null");
                    } else if (fragmentActivity.isDestroyed()) {
                        OTLogger.a(6, "OneTrust", "showUIOnForeground UCP: Activity is destroyed");
                    } else {
                        fragmentActivity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.Helper.RenderConsentPreferenceFragment$1
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                                    lVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
                                    fragmentActivity.getLifecycle().removeObserver(this);
                                }
                            }
                        });
                    }
                }
                OTLogger.a(4, "OneTrust", "Showing Consent Preferences");
                return;
            }
            OTLogger.a(6, "OneTrust", "Please enable to Universal Consent Purposes from Template Configuration and add purposes to display the UC Purposes Preference Center.");
        }
        OTLogger.a(6, "OneTrust", "Consent Preferences UI is not configured to show for this app id.\n Please enable it from admin UI and try again");
    }

    @Keep
    public void clearOTSDKConfigurationData() {
        this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).edit().clear().apply();
    }

    @Keep
    public void clearOTSDKData() {
        new b().i(this.a);
        reInitiateLocalVariable();
    }

    @Keep
    public void deleteProfile(String str, OTCallback oTCallback) {
        if (str == null || b.c(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.a.getResources().getString(R$string.ott_profile_delete_profile_error), ""));
            return;
        }
        new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(str, this, oTCallback, this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f);
        reInitiateLocalVariable();
    }

    @Keep
    public void dismissUI(FragmentActivity fragmentActivity) {
        if (!isOTUIPresent(fragmentActivity)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "No OneTrust UI is present.");
            return;
        }
        try {
            if (b.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_BANNER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag instanceof OTBannerFragment) {
                    ((OTBannerFragment) fragmentFindFragmentByTag).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag2 instanceof com.onetrust.otpublishers.headless.UI.fragment.f) {
                    ((com.onetrust.otpublishers.headless.UI.fragment.f) fragmentFindFragmentByTag2).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag3 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag3 instanceof e) {
                    ((e) fragmentFindFragmentByTag3).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag4 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag4 instanceof OTVendorListFragment) {
                    ((OTVendorListFragment) fragmentFindFragmentByTag4).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag5 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag5 instanceof com.onetrust.otpublishers.headless.UI.fragment.u) {
                    ((com.onetrust.otpublishers.headless.UI.fragment.u) fragmentFindFragmentByTag5).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag6 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag6 instanceof OTSDKListFragment) {
                    ((OTSDKListFragment) fragmentFindFragmentByTag6).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag7 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag7 instanceof g) {
                    ((g) fragmentFindFragmentByTag7).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag8 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag8 instanceof k) {
                    ((k) fragmentFindFragmentByTag8).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG)) {
                Fragment fragmentFindFragmentByTag9 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
                if (fragmentFindFragmentByTag9 instanceof com.onetrust.otpublishers.headless.UI.b.c.e) {
                    ((com.onetrust.otpublishers.headless.UI.b.c.e) fragmentFindFragmentByTag9).dismiss();
                }
            }
            if (b.a(fragmentActivity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
                Fragment fragmentFindFragmentByTag10 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                if (fragmentFindFragmentByTag10 instanceof com.onetrust.otpublishers.headless.UI.fragment.d) {
                    ((com.onetrust.otpublishers.headless.UI.fragment.d) fragmentFindFragmentByTag10).dismiss();
                }
            }
        } catch (Exception e) {
            OTLogger.a(6, "UIUtils", "Something went wrong while closing UI: " + e.getMessage());
        }
    }

    @Keep
    public int getAgeGatePromptValue() {
        f fVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        int i = sharedPreferences.getInt("OT_AGE_GATE_USER_CONSENT_STATUS", -1);
        OTLogger.a(3, "AgeGateConsentHandler", "Default Age Gate Consent status :" + i);
        return i;
    }

    @Keep
    public JSONObject getBannerData() {
        Context context = this.a;
        d dVar = new d(context, "OTT_DEFAULT_USER");
        new com.onetrust.otpublishers.headless.Internal.Preferences.e(context);
        new com.onetrust.otpublishers.headless.Internal.Models.d(context);
        String string = dVar.a().getString("OTT_BANNER_DATA", null);
        if (b.c(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    @Keep
    public JSONObject getCommonData() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public int getConsentStatusForGroupId(String str) {
        return new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).a(str);
    }

    @Keep
    public int getConsentStatusForGroupId(String str, String str2) {
        if (!b.c(str)) {
            int iA = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).a(str);
            return iA == -1 ? "active".equalsIgnoreCase(str2) ? 1 : 0 : iA;
        }
        OTLogger.a(4, "OTPublishersHeadlessSDK", "Invalid custom group Id passed - " + str);
        return -1;
    }

    @Keep
    public int getConsentStatusForSDKId(String str) {
        return this.b.g.a(str, false);
    }

    @Keep
    public String getCurrentActiveProfile() {
        return new d(this.a, "OTT_DEFAULT_USER", false).a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    @Keep
    public JSONObject getDomainGroupData() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public JSONObject getDomainInfo() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_DOMAIN_DATA", "");
        if (!b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    @Keep
    public OTGeolocationModel getLastDataDownloadedLocation() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OT_DATA_DOWNLOADED_GEO_LOCATION", "");
        if (b.c(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e.getMessage());
        }
        return oTGeolocationModel;
    }

    @Keep
    public OTGeolocationModel getLastUserConsentedLocation() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OT_CONSENTED_LOCATION", "");
        if (b.c(string)) {
            return null;
        }
        OTGeolocationModel oTGeolocationModel = new OTGeolocationModel();
        try {
            JSONObject jSONObject = new JSONObject(string);
            oTGeolocationModel.country = jSONObject.optString("country");
            oTGeolocationModel.state = jSONObject.optString("state");
        } catch (JSONException e) {
            OTLogger.a(6, "GLDataHandler", "error in formatting ott data with err = " + e.getMessage());
        }
        return oTGeolocationModel;
    }

    @Keep
    public OTCache getOTCache() {
        f fVar;
        Context context = this.a;
        OTCache.OTCacheBuilder oTCacheBuilderNewInstance = OTCache.OTCacheBuilder.newInstance();
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        oTCacheBuilderNewInstance.setDataSubjectIdentifier(string != null ? string : "");
        return oTCacheBuilderNewInstance.build();
    }

    @Keep
    public String getOTConsentJSForWebView() {
        f fVar;
        boolean z;
        Context context = this.a;
        b0 b0Var = new b0(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        if (!"0".equals(sharedPreferences.getString("OTT_LAST_GIVEN_CONSENT", "0"))) {
            return b0Var.a(true);
        }
        OTLogger.a(3, "WebviewConsentHelper", "WebviewConsent : user is not interacted, returning default ccpa, groups values. ");
        return b0Var.a(false);
    }

    @Keep
    public OTVendorUtils getOtVendorUtils() {
        return this.c;
    }

    @Keep
    public JSONObject getPreferenceCenterData() {
        String string = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", null);
        if (b.c(string)) {
            return null;
        }
        return new JSONObject(string);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:29:0x000e, inners: #0 }] */
    @Keep
    public int getPurposeConsentLocal(String str) {
        JSONObject jSONObject;
        String string = "";
        try {
            String string2 = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose Consent Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to get Purpose Consent Update");
            return -1;
        }
        OTLogger.a(3, "OTPublishersHeadlessSDK", "Purpose Consent Update for id " + str + " : " + this.b.b(str));
        return this.b.b(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #1 {Exception -> 0x0024, blocks: (B:3:0x000e, B:5:0x001e, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0027), top: B:35:0x000e, inners: #0 }] */
    @Keep
    public int getPurposeLegitInterestLocal(String str) {
        JSONObject jSONObject;
        String string = "";
        try {
            String string2 = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose Legitimate Interest Update for id " + str + " : -1, SDK not finished processing");
            return -1;
        }
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to get Purpose LegitInterest update.");
            return -1;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose Legitimate Interest Update for id " + str + " : -1, Invalid purposeId");
            return -1;
        }
        OTLogger.a(3, "OTPublishersHeadlessSDK", "Purpose Legit Interest Update for id " + str + " : " + this.b.c(str));
        return this.b.c(str);
    }

    @Keep
    public int getUCPurposeConsent(String str) {
        if (!b.c(str)) {
            return this.d.d(str);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get Purposes Consent Status");
        return -1;
    }

    public z getUcpHandler() {
        return this.d;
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
            return new a0().a(this.a, i, OTVendorUtils.getVendorsListObject(vendorListWithUserSelectionWithoutFallback, String.valueOf(i)));
        } catch (JSONException e) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e.getMessage());
            return null;
        }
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
    @Deprecated
    public final JSONObject getVendorListData() {
        f fVar;
        String str;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (b.c(string)) {
            str = "Vendor List is empty";
        } else {
            str = "Saved IAB Active Vendor List : " + string;
        }
        OTLogger.a(3, "IABHelper", str);
        if (!b.c(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on Json object creation, error msg = " + e.getMessage());
            }
        }
        return null;
    }

    @Keep
    @Deprecated
    public JSONObject getVendorListUI() {
        JSONObject vendorListWithUserSelection = this.c.getVendorListWithUserSelection(OTVendorListMode.IAB);
        if ((vendorListWithUserSelection == null || vendorListWithUserSelection.length() <= 0) && (vendorListWithUserSelection = getVendorListData(OTVendorListMode.IAB)) == null) {
            vendorListWithUserSelection = new JSONObject();
        }
        LogInstrumentation.d("OTPublishersHeadlessSDK", "getVendorListUI: " + vendorListWithUserSelection.length() + AnalyticsConstants.ANALYTICS_DELIMITER + vendorListWithUserSelection);
        return vendorListWithUserSelection;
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
        f fVar;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        int i = sharedPreferences.getInt("OneTrustBannerShownToUser", -1);
        OTLogger.a(4, "OneTrust", "Banner shown status : " + i);
        return i;
    }

    @Keep
    public boolean isOTUIPresent(FragmentActivity fragmentActivity) {
        return b.a(fragmentActivity, OTFragmentTags.OT_BANNER_FRAGMENT_TAG) || b.a(fragmentActivity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) || b.a(fragmentActivity, OTFragmentTags.OT_TV_MAIN_FRAGMENT_TAG);
    }

    public void loadData(String str, String str2, String str3, OTCallback oTCallback, boolean z) {
        if (z) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Starting OT SDK network call.");
            if (!b.g(str3)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", this.a.getResources().getString(R$string.warn_invalid_lang));
            }
            new com.onetrust.otpublishers.headless.Internal.Network.b(this.a).a(str, str2, str3, oTCallback, this.e, this.f, this);
            return;
        }
        if (new d(this.a, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false)) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Load offline data flag set false. Network not reachable. Offline data set. Loading offline data.");
            a(oTCallback);
            return;
        }
        OTLogger.a(6, "OTPublishersHeadlessSDK", "Server not reachable");
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 6, this.a.getResources().getString(R$string.err_ott_callback_failure) + " as server was not reachable", ""));
    }

    @Keep
    public void optIntoSaleOfData() {
        f fVar;
        Context context = this.a;
        boolean z = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new com.onetrust.otpublishers.headless.Internal.Helper.f(this.a).a(true, true)) {
            Context context2 = this.a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    public void optOutOfSaleOfData() {
        f fVar;
        boolean z;
        Context context = this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        sharedPreferences.edit().putString("INTERACTION_TYPE", OTConsentInteractionType.PC_CONFIRM).apply();
        if (new com.onetrust.otpublishers.headless.Internal.Helper.f(this.a).a(false, true)) {
            Context context2 = this.a;
            OTLogger.a(4, "OTConsentChanges", "Sending OTConsentUpdated action broadcast. Interaction type = " + OTConsentInteractionType.PC_CONFIRM);
            Intent intent = new Intent();
            intent.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
            intent.setPackage(context2.getApplicationContext().getPackageName());
            context2.sendBroadcast(intent);
        }
    }

    @Keep
    @Deprecated
    public boolean overrideDataSubjectIdentifier(String str) {
        if (str == null) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "overrideDataSubjectIdentifier: Pass a valid identifier!!");
            return false;
        }
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        if (dVar.g()) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "This method is now deprecated and replaced with renameProfile().");
            return b.c(str) ? switchUserProfile(str) : dVar.a(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(str).build());
        }
        if (!str.isEmpty()) {
            try {
                i iVar = new i(this.a);
                iVar.a(this.a, str);
                iVar.a(2);
                return true;
            } catch (JSONException e) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "error in updating consent : " + e.getMessage());
                return false;
            }
        }
        Context context = this.a;
        i iVar2 = new i(context);
        if (str.isEmpty()) {
            d dVar2 = new d(context, "OTT_DEFAULT_USER", false);
            String string = dVar2.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (b.c(string)) {
                string = UUID.randomUUID().toString();
                dVar2.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            str = string;
            OTLogger.a(4, "OTUtils", "Generated identifier = " + str);
            iVar2.a(1);
        } else {
            iVar2.a(2);
        }
        iVar2.a(str);
        iVar2.b();
        return true;
    }

    public void reInitVendorArray() {
        this.c = new OTVendorUtils(getVendorListData(OTVendorListMode.IAB), getVendorListData(OTVendorListMode.GOOGLE), getVendorListData(OTVendorListMode.GENERAL));
    }

    public void reInitiateLocalVariable() {
        this.b = new j(this.a);
        this.d = new z(this.a);
        reInitVendorArray();
    }

    @Keep
    public void renameProfile(OTRenameProfileParams oTRenameProfileParams, OTCallback oTCallback) {
        if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(oTRenameProfileParams)) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 16, this.a.getResources().getString(R$string.ott_profile_rename_profile_success), ""));
        } else {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 15, this.a.getResources().getString(R$string.ott_profile_rename_profile_error), ""));
        }
    }

    @Keep
    @Deprecated
    public void renameProfile(String str, String str2, OTCallback oTCallback) {
        renameProfile(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID(str).setNewProfileID(str2).build(), oTCallback);
    }

    @Keep
    public void resetUpdatedConsent() {
        OTLogger.a(4, "OTPublishersHeadlessSDK", "Clearing user selections/local variables.");
        reInitiateLocalVariable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x0068  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02eb A[Catch: JSONException -> 0x02f1, TryCatch #10 {JSONException -> 0x02f1, blocks: (B:123:0x02da, B:125:0x02e1, B:127:0x02eb, B:132:0x02fa, B:134:0x030e, B:136:0x0317, B:135:0x0313, B:131:0x02f5), top: B:263:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f5 A[Catch: JSONException -> 0x02f1, TryCatch #10 {JSONException -> 0x02f1, blocks: (B:123:0x02da, B:125:0x02e1, B:127:0x02eb, B:132:0x02fa, B:134:0x030e, B:136:0x0317, B:135:0x0313, B:131:0x02f5), top: B:263:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:134:0x030e A[Catch: JSONException -> 0x02f1, TryCatch #10 {JSONException -> 0x02f1, blocks: (B:123:0x02da, B:125:0x02e1, B:127:0x02eb, B:132:0x02fa, B:134:0x030e, B:136:0x0317, B:135:0x0313, B:131:0x02f5), top: B:263:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0313 A[Catch: JSONException -> 0x02f1, TryCatch #10 {JSONException -> 0x02f1, blocks: (B:123:0x02da, B:125:0x02e1, B:127:0x02eb, B:132:0x02fa, B:134:0x030e, B:136:0x0317, B:135:0x0313, B:131:0x02f5), top: B:263:0x02da }] */
    /* JADX WARN: Code duplicated, block: B:144:0x038a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0397  */
    /* JADX WARN: Code duplicated, block: B:147:0x039c  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:152:0x03ba A[Catch: JSONException -> 0x03db, TryCatch #7 {JSONException -> 0x03db, blocks: (B:149:0x03a5, B:152:0x03ba, B:153:0x03c1, B:155:0x03c7, B:164:0x03ec, B:167:0x03fa), top: B:257:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x03c7 A[Catch: JSONException -> 0x03db, TRY_LEAVE, TryCatch #7 {JSONException -> 0x03db, blocks: (B:149:0x03a5, B:152:0x03ba, B:153:0x03c1, B:155:0x03c7, B:164:0x03ec, B:167:0x03fa), top: B:257:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03ec A[Catch: JSONException -> 0x03db, TRY_ENTER, TryCatch #7 {JSONException -> 0x03db, blocks: (B:149:0x03a5, B:152:0x03ba, B:153:0x03c1, B:155:0x03c7, B:164:0x03ec, B:167:0x03fa), top: B:257:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0408 A[Catch: JSONException -> 0x0463, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0463, blocks: (B:171:0x0402, B:173:0x0408), top: B:245:0x0402 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x0438 A[Catch: JSONException -> 0x043d, TryCatch #8 {JSONException -> 0x043d, blocks: (B:177:0x042e, B:179:0x0438, B:183:0x0443, B:182:0x043f), top: B:259:0x042e }] */
    /* JADX WARN: Code duplicated, block: B:182:0x043f A[Catch: JSONException -> 0x043d, TryCatch #8 {JSONException -> 0x043d, blocks: (B:177:0x042e, B:179:0x0438, B:183:0x0443, B:182:0x043f), top: B:259:0x042e }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0478  */
    /* JADX WARN: Code duplicated, block: B:194:0x047f A[Catch: JSONException -> 0x0475, TryCatch #11 {JSONException -> 0x0475, blocks: (B:213:0x04f9, B:189:0x0467, B:212:0x04ee, B:194:0x047f, B:197:0x0489, B:211:0x04e2, B:201:0x0491, B:203:0x0497, B:205:0x04c1, B:209:0x04cc, B:208:0x04c8), top: B:265:0x03ea, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x0497 A[Catch: JSONException -> 0x04c6, TryCatch #3 {JSONException -> 0x04c6, blocks: (B:201:0x0491, B:203:0x0497, B:205:0x04c1, B:209:0x04cc, B:208:0x04c8), top: B:249:0x0491, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x04c1 A[Catch: JSONException -> 0x04c6, TryCatch #3 {JSONException -> 0x04c6, blocks: (B:201:0x0491, B:203:0x0497, B:205:0x04c1, B:209:0x04cc, B:208:0x04c8), top: B:249:0x0491, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04c8 A[Catch: JSONException -> 0x04c6, TryCatch #3 {JSONException -> 0x04c6, blocks: (B:201:0x0491, B:203:0x0497, B:205:0x04c1, B:209:0x04cc, B:208:0x04c8), top: B:249:0x0491, outer: #11 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x064b  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x02b1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0497, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Keep
    public void saveConsent(String str) {
        boolean z;
        f fVar;
        byte b;
        ?? r9;
        boolean z2;
        f fVar2;
        boolean z3;
        f fVar3;
        boolean z4;
        f fVar4;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        String str5;
        z zVar;
        Context context;
        String str6;
        SharedPreferences sharedPreferences;
        String str7;
        Context context2;
        SharedPreferences sharedPreferences2;
        boolean z5;
        SharedPreferences fVar5;
        int i;
        ?? r10;
        ?? r11;
        JSONObject jSONObject2;
        JSONArray jSONArrayNames;
        JSONObject jSONObject3;
        int i2;
        ?? r12;
        Context context3;
        JSONArray jSONArrayNames2;
        int i3;
        StringBuilder sb;
        String string;
        JSONObject jSONObject4;
        String string2;
        Context context4;
        JSONArray jSONArrayNames3;
        int i4;
        String str8;
        JSONObject jSONObject5;
        String str9;
        String string3;
        boolean zA;
        JSONObject jSONObject6;
        String string4;
        JSONObject jSONObject7;
        String string5;
        String strOptString;
        String str10;
        boolean z6;
        f fVar6;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this;
        Context context5 = oTPublishersHeadlessSDK.a;
        SharedPreferences sharedPreferences3 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new d(context5, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(context5, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            z = false;
            fVar = null;
        }
        if (z) {
            sharedPreferences3 = fVar;
        }
        sharedPreferences3.edit().putString("INTERACTION_TYPE", str).apply();
        str.getClass();
        String str11 = OTConsentInteractionType.UC_PC_CONFIRM;
        switch (str) {
            case "SDKList - Reject All":
                b = 0;
                break;
            case "Banner - Continue Without Accepting":
                b = 1;
                break;
            case "Preference Center - Reject All":
                b = 2;
                break;
            case "VendorList - Confirm":
                b = 3;
                break;
            case "VendorList - Allow All":
                b = 4;
                break;
            case "Banner - Close":
                b = 5;
                break;
            case "VendorList - Reject All":
                b = 6;
                break;
            case "SDKList - Allow All":
                b = 7;
                break;
            case "Banner - Reject All":
                b = 8;
                break;
            case "Preference Center - Confirm":
                b = 9;
                break;
            case "Banner - Allow All":
                b = 10;
                break;
            case "Preference Center - Allow All":
                b = 11;
                break;
            case "SDKList - Confirm":
                b = 12;
                break;
            case "UC Preference Center - Confirm":
                b = 13;
                break;
            default:
                b = -1;
                break;
        }
        String str12 = "OTConsentChanges";
        switch (b) {
            case 0:
            case 2:
            case 6:
            case 8:
                oTPublishersHeadlessSDK.b.b(false, false);
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                r9 = str12;
                break;
            case 1:
            case 5:
                oTPublishersHeadlessSDK.b.b(false, true);
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                r9 = str12;
                break;
            case 3:
            case 9:
            case 12:
                str11 = OTConsentInteractionType.UC_PC_CONFIRM;
                r9 = "OTConsentChanges";
                OTVendorUtils oTVendorUtils = oTPublishersHeadlessSDK.c;
                Context context6 = oTPublishersHeadlessSDK.a;
                SharedPreferences sharedPreferences4 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar2 = new f(context6, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                } else {
                    z2 = false;
                    fVar2 = null;
                }
                if (z2) {
                    sharedPreferences4 = fVar2;
                }
                oTVendorUtils.saveVendorConsentStatus(sharedPreferences4, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.GOOGLE));
                oTPublishersHeadlessSDK.c.clearValues(oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.IAB), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GOOGLE), oTPublishersHeadlessSDK.getVendorListData(OTVendorListMode.GENERAL));
                oTPublishersHeadlessSDK.b.a(false, false);
                Context context7 = oTPublishersHeadlessSDK.a;
                SharedPreferences sharedPreferences5 = context7.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context7.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar3 = new f(context7, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z3 = true;
                } else {
                    z3 = false;
                    fVar3 = null;
                }
                if (z3) {
                    sharedPreferences5 = fVar3;
                }
                sharedPreferences5.edit().putInt("OTT_USER_CONSENT_STATUS", 1).apply();
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                break;
            case 4:
            case 7:
            case 10:
            case 11:
                str11 = OTConsentInteractionType.UC_PC_CONFIRM;
                r9 = "OTConsentChanges";
                oTPublishersHeadlessSDK.b.b(true, false);
                oTPublishersHeadlessSDK.reInitiateLocalVariable();
                break;
            case 13:
                z zVar2 = oTPublishersHeadlessSDK.d;
                u.a(zVar2.a, zVar2.d, zVar2.f, zVar2.e);
                Context context8 = zVar2.c;
                SharedPreferences sharedPreferences6 = context8.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new d(context8, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar4 = new f(context8, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    z4 = false;
                    fVar4 = null;
                }
                if (z4) {
                    sharedPreferences6 = fVar4;
                }
                String string6 = sharedPreferences6.getString("OTT_CULTURE_COMMON_DATA", "");
                if (b.c(string6)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(string6);
                    } catch (JSONException e) {
                        OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e.getMessage());
                        jSONObject = new JSONObject();
                    }
                }
                y yVar = new y(zVar2.c);
                JSONObject jSONObject8 = new JSONObject();
                JSONObject jSONObject9 = new JSONObject();
                str11 = OTConsentInteractionType.UC_PC_CONFIRM;
                if (jSONObject.has("ConsentIntegration")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ConsentIntegration");
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("RequestInformation");
                        strOptString = jSONObjectOptJSONObject.optString("ConsentApi");
                        str10 = strOptString2;
                    } else {
                        strOptString = null;
                        str10 = null;
                    }
                    str5 = "OneTrust";
                    String str13 = "OTConsentChanges";
                    try {
                        Context context9 = yVar.a;
                        zVar = zVar2;
                        try {
                            str2 = "ConsentLogging";
                            try {
                                SharedPreferences sharedPreferences7 = context9.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                str3 = "com.onetrust.otpublishers.headless.preference";
                                try {
                                    if (u.a(new d(context9, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                        fVar6 = new f(context9, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                        fVar6 = null;
                                    }
                                    if (z6) {
                                        sharedPreferences7 = fVar6;
                                    }
                                    String string7 = sharedPreferences7.getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                                    if (string7 == null) {
                                        string7 = "";
                                    }
                                    jSONObject8.put("identifier", string7);
                                    jSONObject8.put("purposes", yVar.a());
                                    jSONObject8.put("requestInformation", str10);
                                    jSONObject9.put("consentApi", strOptString);
                                    jSONObject9.put("consentPayload", jSONObject8);
                                    str4 = str13;
                                } catch (JSONException e2) {
                                    e = e2;
                                    OTLogger.a(6, "UCPConsentLoggingData", "Error in creating UCP CL payload :" + e.getMessage());
                                    str4 = str13;
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                str3 = "com.onetrust.otpublishers.headless.preference";
                                OTLogger.a(6, "UCPConsentLoggingData", "Error in creating UCP CL payload :" + e.getMessage());
                                str4 = str13;
                                context = yVar.a;
                                StringBuilder sb2 = new StringBuilder();
                                str6 = str3;
                                sb2.append(str6);
                                sb2.append("OTT_DEFAULT_USER");
                                sharedPreferences = context.getSharedPreferences(sb2.toString(), 0);
                                if (u.a(context.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                    SharedPreferences sharedPreferences8 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                                    sharedPreferences.edit();
                                    sharedPreferences8.edit();
                                }
                                com.onetrust.otpublishers.headless.Internal.Network.b bVar = new com.onetrust.otpublishers.headless.Internal.Network.b(context);
                                String string8 = jSONObject9.getString("consentApi");
                                jSONObject6 = jSONObject9.getJSONObject("consentPayload");
                                if (jSONObject6 == null) {
                                    string4 = jSONObject6.toString();
                                } else {
                                    string4 = JSONObjectInstrumentation.toString(jSONObject6);
                                }
                                bVar.a("https://cookies2-ds.dev.otdev.org/request/v1/", string8, string4, 2);
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("ucp consent obj");
                                jSONObject7 = jSONObject9.getJSONObject("consentPayload");
                                if (jSONObject7 == null) {
                                    string5 = jSONObject7.toString();
                                } else {
                                    string5 = JSONObjectInstrumentation.toString(jSONObject7);
                                }
                                sb3.append(string5);
                                str7 = str2;
                                try {
                                    OTLogger.a(4, str7, sb3.toString());
                                    break;
                                } catch (JSONException e4) {
                                    e = e4;
                                    OTLogger.a(5, str7, "Error while logging consent for UCP." + e.getMessage());
                                }
                                z zVar3 = zVar;
                                String string9 = zVar3.a.a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                                context2 = zVar3.c;
                                sharedPreferences2 = context2.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0);
                                if (u.a(context2.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                    fVar5 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z5 = true;
                                } else {
                                    z5 = false;
                                    fVar5 = null;
                                }
                                if (z5) {
                                    sharedPreferences2 = fVar5;
                                }
                                i = sharedPreferences2.getInt("OT_UCP_USER_CONSENT_STATUS", -1);
                                jSONObject2 = new JSONObject(string9);
                                jSONArrayNames = jSONObject2.names();
                                if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                                    jSONObject3 = new JSONObject();
                                    i2 = 0;
                                    r12 = 0;
                                    while (i2 < jSONArrayNames.length()) {
                                        String string10 = jSONArrayNames.getString(i2);
                                        zA = yVar.a(string10, jSONObject2.getJSONObject(string10), jSONObject3);
                                        if (!zA) {
                                        }
                                        i2++;
                                        r12 = r12;
                                    }
                                    try {
                                        if (r12 != 0) {
                                            fVar5 = sharedPreferences2;
                                            r12 = str4;
                                            if (i != 1) {
                                                context3 = yVar.a;
                                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2)) {
                                                    i3 = 0;
                                                    while (i3 < jSONArrayNames2.length()) {
                                                        try {
                                                            String string11 = jSONArrayNames2.getString(i3);
                                                            jSONObject4 = jSONObject2.getJSONObject(string11);
                                                            JSONArray jSONArray = jSONArrayNames2;
                                                            OTLogger.a(4, (String) r12, "UCP: Sending " + string11 + " broadcast, value = " + jSONObject4);
                                                            Intent intent = new Intent(string11);
                                                            if (jSONObject4 == null) {
                                                                string2 = jSONObject4.toString();
                                                            } else {
                                                                string2 = JSONObjectInstrumentation.toString(jSONObject4);
                                                            }
                                                            intent.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, string2);
                                                            intent.setPackage(context3.getApplicationContext().getPackageName());
                                                            context3.sendBroadcast(intent);
                                                            i3++;
                                                            jSONArrayNames2 = jSONArray;
                                                        } catch (JSONException e5) {
                                                            sb = new StringBuilder();
                                                            sb.append("UCP: Failed to broadcast UCP consent changes,");
                                                            string = e5.toString();
                                                            r12 = r12;
                                                            sb.append(string);
                                                            OTLogger.a(6, (String) r12, sb.toString());
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                            yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                                            r11 = r12;
                                        } else {
                                            context4 = yVar.a;
                                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3)) {
                                                i4 = 0;
                                                str4 = str4;
                                                while (i4 < jSONArrayNames3.length()) {
                                                    try {
                                                        String string12 = jSONArrayNames3.getString(i4);
                                                        jSONObject5 = jSONObject3.getJSONObject(string12);
                                                        fVar5 = sharedPreferences2;
                                                        try {
                                                            JSONObject jSONObject10 = jSONObject3;
                                                            JSONArray jSONArray2 = jSONArrayNames3;
                                                            str9 = str4;
                                                            try {
                                                                OTLogger.a(4, str9, "UCP: Sending " + string12 + " broadcast, value = " + jSONObject5);
                                                                Intent intent2 = new Intent(string12);
                                                                if (jSONObject5 == null) {
                                                                    string3 = jSONObject5.toString();
                                                                } else {
                                                                    string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                                                }
                                                                intent2.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, string3);
                                                                intent2.setPackage(context4.getApplicationContext().getPackageName());
                                                                context4.sendBroadcast(intent2);
                                                                i4++;
                                                                str4 = str9;
                                                                sharedPreferences2 = fVar5;
                                                                jSONObject3 = jSONObject10;
                                                                jSONArrayNames3 = jSONArray2;
                                                            } catch (JSONException e6) {
                                                                e = e6;
                                                                str8 = str9;
                                                                sb = new StringBuilder();
                                                                sb.append("UCP: Failed to broadcast UCP consent changes,");
                                                                string = e.toString();
                                                                r12 = str8;
                                                                sb.append(string);
                                                                OTLogger.a(6, (String) r12, sb.toString());
                                                                yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                                                                r11 = r12;
                                                                zVar3.b(zVar3.d);
                                                                zVar3.b(zVar3.f);
                                                                zVar3.b(zVar3.e);
                                                                fVar5.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
                                                                reInitiateLocalVariable();
                                                                oTPublishersHeadlessSDK = this;
                                                                r9 = r11;
                                                                Context context10 = oTPublishersHeadlessSDK.a;
                                                                if (OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str)) {
                                                                    break;
                                                                }
                                                                OTLogger.a(3, (String) r9, "Not sending OTConsentUpdated broadcast. Interaction type = " + str);
                                                                return;
                                                            }
                                                        } catch (JSONException e7) {
                                                            e = e7;
                                                            str8 = str4;
                                                            sb = new StringBuilder();
                                                            sb.append("UCP: Failed to broadcast UCP consent changes,");
                                                            string = e.toString();
                                                            r12 = str8;
                                                            sb.append(string);
                                                            OTLogger.a(6, (String) r12, sb.toString());
                                                            yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                                                            r11 = r12;
                                                            zVar3.b(zVar3.d);
                                                            zVar3.b(zVar3.f);
                                                            zVar3.b(zVar3.e);
                                                            fVar5.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
                                                            reInitiateLocalVariable();
                                                            oTPublishersHeadlessSDK = this;
                                                            r9 = r11;
                                                            Context context11 = oTPublishersHeadlessSDK.a;
                                                            if (OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str)) {
                                                                break;
                                                            }
                                                            OTLogger.a(3, (String) r9, "Not sending OTConsentUpdated broadcast. Interaction type = " + str);
                                                            return;
                                                        }
                                                    } catch (JSONException e8) {
                                                        e = e8;
                                                        fVar5 = sharedPreferences2;
                                                    }
                                                }
                                            }
                                            fVar5 = sharedPreferences2;
                                            r12 = str4;
                                            yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                                            r11 = r12;
                                        }
                                        break;
                                    } catch (JSONException e9) {
                                        e = e9;
                                        r10 = r12;
                                        OTLogger.a(6, str5, "failed to trigger broadcast for UC Purposes," + e.toString());
                                        r11 = r10;
                                    }
                                    Context context12 = oTPublishersHeadlessSDK.a;
                                    if (OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str)) {
                                        break;
                                    }
                                    OTLogger.a(3, (String) r9, "Not sending OTConsentUpdated broadcast. Interaction type = " + str);
                                    return;
                                }
                                fVar5 = sharedPreferences2;
                                r11 = str4;
                                zVar3.b(zVar3.d);
                                zVar3.b(zVar3.f);
                                zVar3.b(zVar3.e);
                                fVar5.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
                                reInitiateLocalVariable();
                                oTPublishersHeadlessSDK = this;
                                r9 = r11;
                                Context context13 = oTPublishersHeadlessSDK.a;
                                if (OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str)) {
                                    break;
                                }
                                OTLogger.a(3, (String) r9, "Not sending OTConsentUpdated broadcast. Interaction type = " + str);
                                return;
                            }
                        } catch (JSONException e10) {
                            e = e10;
                            str2 = "ConsentLogging";
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        str2 = "ConsentLogging";
                        str3 = "com.onetrust.otpublishers.headless.preference";
                        zVar = zVar2;
                    }
                } else {
                    str2 = "ConsentLogging";
                    str3 = "com.onetrust.otpublishers.headless.preference";
                    str4 = "OTConsentChanges";
                    str5 = "OneTrust";
                    zVar = zVar2;
                }
                context = yVar.a;
                StringBuilder sb4 = new StringBuilder();
                str6 = str3;
                sb4.append(str6);
                sb4.append("OTT_DEFAULT_USER");
                sharedPreferences = context.getSharedPreferences(sb4.toString(), 0);
                if (u.a(context.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    SharedPreferences sharedPreferences9 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                    sharedPreferences.edit();
                    sharedPreferences9.edit();
                }
                try {
                    com.onetrust.otpublishers.headless.Internal.Network.b bVar2 = new com.onetrust.otpublishers.headless.Internal.Network.b(context);
                    String string13 = jSONObject9.getString("consentApi");
                    jSONObject6 = jSONObject9.getJSONObject("consentPayload");
                    if (jSONObject6 == null) {
                        string4 = jSONObject6.toString();
                    } else {
                        string4 = JSONObjectInstrumentation.toString(jSONObject6);
                    }
                    bVar2.a("https://cookies2-ds.dev.otdev.org/request/v1/", string13, string4, 2);
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("ucp consent obj");
                    jSONObject7 = jSONObject9.getJSONObject("consentPayload");
                    if (jSONObject7 == null) {
                        string5 = jSONObject7.toString();
                    } else {
                        string5 = JSONObjectInstrumentation.toString(jSONObject7);
                    }
                    sb5.append(string5);
                    str7 = str2;
                    OTLogger.a(4, str7, sb5.toString());
                } catch (JSONException e12) {
                    e = e12;
                    str7 = str2;
                }
                z zVar4 = zVar;
                String string14 = zVar4.a.a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}");
                context2 = zVar4.c;
                sharedPreferences2 = context2.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0);
                if (u.a(context2.getSharedPreferences(str6 + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar5 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z5 = true;
                } else {
                    z5 = false;
                    fVar5 = null;
                }
                if (z5) {
                    sharedPreferences2 = fVar5;
                }
                i = sharedPreferences2.getInt("OT_UCP_USER_CONSENT_STATUS", -1);
                try {
                    jSONObject2 = new JSONObject(string14);
                    jSONArrayNames = jSONObject2.names();
                    if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArrayNames)) {
                        jSONObject3 = new JSONObject();
                        i2 = 0;
                        r12 = 0;
                        while (i2 < jSONArrayNames.length()) {
                            String string15 = jSONArrayNames.getString(i2);
                            zA = yVar.a(string15, jSONObject2.getJSONObject(string15), jSONObject3);
                            if (!zA && r12 == 0) {
                                r12 = zA;
                            }
                            i2++;
                            r12 = r12;
                        }
                        if (r12 != 0) {
                            fVar5 = sharedPreferences2;
                            r12 = str4;
                            if (i != 1) {
                                context3 = yVar.a;
                                if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject2) && (jSONArrayNames2 = jSONObject2.names()) != null) {
                                    i3 = 0;
                                    while (i3 < jSONArrayNames2.length()) {
                                        String string16 = jSONArrayNames2.getString(i3);
                                        jSONObject4 = jSONObject2.getJSONObject(string16);
                                        JSONArray jSONArray3 = jSONArrayNames2;
                                        OTLogger.a(4, (String) r12, "UCP: Sending " + string16 + " broadcast, value = " + jSONObject4);
                                        Intent intent3 = new Intent(string16);
                                        if (jSONObject4 == null) {
                                            string2 = jSONObject4.toString();
                                        } else {
                                            string2 = JSONObjectInstrumentation.toString(jSONObject4);
                                        }
                                        intent3.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, string2);
                                        intent3.setPackage(context3.getApplicationContext().getPackageName());
                                        context3.sendBroadcast(intent3);
                                        i3++;
                                        jSONArrayNames2 = jSONArray3;
                                    }
                                }
                            }
                            yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                            r11 = r12;
                        } else {
                            context4 = yVar.a;
                            if (!com.onetrust.otpublishers.headless.Internal.a.a(jSONObject3) && (jSONArrayNames3 = jSONObject3.names()) != null) {
                                i4 = 0;
                                str4 = str4;
                                while (i4 < jSONArrayNames3.length()) {
                                    String string17 = jSONArrayNames3.getString(i4);
                                    jSONObject5 = jSONObject3.getJSONObject(string17);
                                    fVar5 = sharedPreferences2;
                                    JSONObject jSONObject11 = jSONObject3;
                                    JSONArray jSONArray4 = jSONArrayNames3;
                                    str9 = str4;
                                    OTLogger.a(4, str9, "UCP: Sending " + string17 + " broadcast, value = " + jSONObject5);
                                    Intent intent4 = new Intent(string17);
                                    if (jSONObject5 == null) {
                                        string3 = jSONObject5.toString();
                                    } else {
                                        string3 = JSONObjectInstrumentation.toString(jSONObject5);
                                    }
                                    intent4.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, string3);
                                    intent4.setPackage(context4.getApplicationContext().getPackageName());
                                    context4.sendBroadcast(intent4);
                                    i4++;
                                    str4 = str9;
                                    sharedPreferences2 = fVar5;
                                    jSONObject3 = jSONObject11;
                                    jSONArrayNames3 = jSONArray4;
                                }
                            }
                            fVar5 = sharedPreferences2;
                            r12 = str4;
                            yVar.b.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", JSONObjectInstrumentation.toString(jSONObject2)).apply();
                            r11 = r12;
                        }
                    } else {
                        fVar5 = sharedPreferences2;
                        r11 = str4;
                    }
                } catch (JSONException e13) {
                    e = e13;
                    fVar5 = sharedPreferences2;
                    r10 = str4;
                }
                zVar4.b(zVar4.d);
                zVar4.b(zVar4.f);
                zVar4.b(zVar4.e);
                fVar5.edit().putInt("OT_UCP_USER_CONSENT_STATUS", 1).apply();
                reInitiateLocalVariable();
                oTPublishersHeadlessSDK = this;
                r9 = r11;
                break;
            default:
                str11 = OTConsentInteractionType.UC_PC_CONFIRM;
                r9 = "OTConsentChanges";
                break;
        }
        Context context14 = oTPublishersHeadlessSDK.a;
        if (!OTConsentInteractionType.BANNER_BACK.equalsIgnoreCase(str) || OTConsentInteractionType.PC_CLOSE.equalsIgnoreCase(str) || str11.equalsIgnoreCase(str)) {
            OTLogger.a(3, (String) r9, "Not sending OTConsentUpdated broadcast. Interaction type = " + str);
            return;
        }
        OTLogger.a(4, (String) r9, "Sending OTConsentUpdated action broadcast. Interaction type = " + str);
        Intent intent5 = new Intent();
        intent5.setAction(OTBroadcastServiceKeys.OT_CONSENT_UPDATED);
        intent5.setPackage(context14.getApplicationContext().getPackageName());
        context14.sendBroadcast(intent5);
    }

    @Keep
    public void setEnvironment(String str) {
        this.e = str;
    }

    @Keep
    public void setFetchDataURL(String str) {
        this.f = str;
    }

    public boolean setMultiProfileConfig(OTSdkParams oTSdkParams, OTCallback oTCallback, com.onetrust.otpublishers.headless.Internal.profile.d dVar) {
        String strA = dVar.a(oTSdkParams);
        if (!dVar.e(strA)) {
            dVar.f(dVar.a(oTSdkParams));
            OTLogger.a(3, "MultiprofileConsent", "Downloading the data for dsid = " + dVar.c());
            return true;
        }
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (!sharedPreferences.getBoolean("OT_MULTI_PROFILE_CONSENT_ENABLED", false)) {
            String strC = dVar.c();
            OTLogger.a(4, "MultiprofileConsent", "Multi Profile Consent is disabled.");
            if (dVar.f(dVar.a(oTSdkParams)) <= 0 || strC == null || b.c(strC)) {
                return true;
            }
            sharedPreferences.edit().putString("OT_MULTI_PROFILE_DELETE_ID", strC).apply();
            return true;
        }
        int iE = dVar.e();
        int i = sharedPreferences.getInt("OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT", 6);
        if (iE < i) {
            OTLogger.a(3, "MultiprofileConsent", "setMultiProfileConfig: profile created and set to " + strA);
            dVar.f(dVar.a(oTSdkParams));
            return true;
        }
        OTLogger.a(5, "MultiprofileConsent", "Max number of profiles already created. Please delete one of the profiles to be able to add a new one.");
        OTLogger.a(3, "MultiprofileConsent", "multiProfileCount = " + iE + ", multiProfileLimit = " + i);
        oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 8, this.a.getResources().getString(R$string.err_ott_empty_parameters), ""));
        return false;
    }

    @Keep
    public boolean setOTCache(OTCache oTCache) {
        return new t().a(this.a, this, oTCache);
    }

    @Keep
    public void setOTOfflineData(JSONObject jSONObject) {
        f fVar;
        boolean z;
        f fVar2 = null;
        boolean z2 = true;
        try {
            new com.onetrust.otpublishers.headless.Internal.Network.e().a(this.a, this, jSONObject);
            Context context = this.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
            } else {
                fVar = null;
                z = false;
            }
            if (z) {
                sharedPreferences = fVar;
            }
            sharedPreferences.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", true).apply();
        } catch (JSONException unused) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on setting offline data.");
            OTLogger.a(3, "OTPublishersHeadlessSDK", "Setting OfflineDataSetFlag to false.");
            Context context2 = this.a;
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar2 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z2 = false;
            }
            if (z2) {
                sharedPreferences2 = fVar2;
            }
            sharedPreferences2.edit().putBoolean("OTT_OFFLINE_DATA_SET_FLAG", false).apply();
        }
    }

    @Keep
    public boolean setOTUXParams(OTUXParams oTUXParams) {
        return new v().a(this.a, oTUXParams);
    }

    @Keep
    public void setupUI(AppCompatActivity appCompatActivity, int i) {
        callSetupUI(appCompatActivity, i, null);
    }

    @Keep
    public void setupUI(FragmentActivity fragmentActivity, int i) {
        callSetupUI(fragmentActivity, i, null);
    }

    @Keep
    public void setupUI(FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration) {
        callSetupUI(fragmentActivity, i, oTConfiguration);
    }

    @Keep
    public boolean shouldShowBanner() {
        return showBannerReason() > -1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #1 {Exception -> 0x0025, blocks: (B:4:0x000f, B:6:0x001f, B:13:0x0045, B:15:0x004b, B:12:0x0040, B:11:0x0028), top: B:28:0x000f, outer: #2, inners: #0 }] */
    public int showBannerReason() {
        JSONObject jSONObject;
        String string = "";
        try {
            try {
                String string2 = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (b.c(string2)) {
                    jSONObject = new JSONObject();
                    if (jSONObject.length() > 0) {
                        string = JSONObjectInstrumentation.toString(jSONObject);
                    }
                } else {
                    try {
                        jSONObject = new JSONObject(string2);
                    } catch (JSONException e) {
                        OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.length() > 0) {
                        string = JSONObjectInstrumentation.toString(jSONObject);
                    }
                }
            } catch (Exception e2) {
                OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
            }
            if (b.c(string)) {
                return -1;
            }
            return new com.onetrust.otpublishers.headless.Internal.Models.d(this.a).b(getBannerData());
        } catch (JSONException e3) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error while computing show banner status,returning default value as false: " + e3.getMessage());
            return -1;
        }
    }

    @Keep
    public void showBannerUI(AppCompatActivity appCompatActivity) {
        a(appCompatActivity, null);
    }

    @Keep
    public void showBannerUI(FragmentActivity fragmentActivity) {
        a(fragmentActivity, null);
    }

    public void showBannerUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        a(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void showConsentPurposesUI(FragmentActivity fragmentActivity) {
        callShowConsentPreferencesUI(fragmentActivity, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[Catch: Exception -> 0x0025, TRY_LEAVE, TryCatch #3 {Exception -> 0x0025, blocks: (B:3:0x000f, B:5:0x001f, B:12:0x0045, B:14:0x004b, B:11:0x0040, B:10:0x0028), top: B:47:0x000f, inners: #1 }] */
    @Keep
    public void showConsentUI(final FragmentActivity fragmentActivity, int i, OTConfiguration oTConfiguration, OTConsentUICallback oTConsentUICallback) {
        o oVarA;
        JSONObject jSONObject;
        String string = "";
        try {
            String string2 = new d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (b.c(string2)) {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            } else {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string) || i != 0) {
            OTLogger.a(6, "OneTrust", "To display an Age Gate Prompt, You need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        try {
            oVarA = new x(fragmentActivity).a();
        } catch (JSONException e3) {
            OTLogger.a(6, "OneTrust", "Error in getting age gate data :" + e3.getMessage());
            oVarA = null;
        }
        if (b.a(fragmentActivity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
            return;
        }
        if (oVarA == null || b.c(oVarA.a) || !"true".equals(oVarA.a)) {
            OTLogger.a(6, "OneTrust", "To display an Age Gate Prompt, you need to enable Age Gate Prompt from Admin UI and republish the SDK");
            return;
        }
        final com.onetrust.otpublishers.headless.UI.fragment.a aVar = new com.onetrust.otpublishers.headless.UI.fragment.a();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        aVar.k = oTConfiguration;
        aVar.n = oTConsentUICallback;
        aVar.setArguments(bundle);
        try {
            aVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
        } catch (IllegalStateException e4) {
            OTLogger.a(3, "OneTrust", "Activity in illegal state to add a AG fragment " + e4.toString());
            fragmentActivity.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.onetrust.otpublishers.headless.UI.Helper.RenderAgeGateFragment$1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event.compareTo(Lifecycle.Event.ON_RESUME) == 0) {
                        aVar.show(fragmentActivity.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
                        fragmentActivity.getLifecycle().removeObserver(this);
                    }
                }
            });
        }
        OTLogger.a(4, "OneTrust", "Showing Age-Gate Consent UI");
    }

    @Keep
    public void showPreferenceCenterUI(AppCompatActivity appCompatActivity) {
        b(appCompatActivity, null);
    }

    @Keep
    public void showPreferenceCenterUI(FragmentActivity fragmentActivity) {
        b(fragmentActivity, null);
    }

    @Keep
    public void showPreferenceCenterUI(FragmentActivity fragmentActivity, OTConfiguration oTConfiguration) {
        b(fragmentActivity, oTConfiguration);
    }

    @Keep
    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, false, oTCallback);
    }

    @Keep
    public void startSDK(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        a(str, str2, str3, oTSdkParams, z, oTCallback);
    }

    @Keep
    public void switchUserProfile(String str, OTCallback oTCallback) {
        if (new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b(str, this, oTCallback, this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getBoolean("OT_MULTI_PROFILE_DOWNLOAD_DATA_AFTER_SWITCH", false), this.e, this.f)) {
            reInitiateLocalVariable();
        }
    }

    @Keep
    @Deprecated
    public boolean switchUserProfile(String str) {
        boolean zB = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b(str, this, null, false, this.e, this.f);
        if (zB) {
            reInitiateLocalVariable();
        }
        return zB;
    }

    public void updateAllSDKConsentStatus(JSONArray jSONArray, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Helper.w wVar = this.b.g;
        String string = wVar.a.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (b.c(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string2 = jSONArray.get(i).toString();
                if (jSONObject.has(string2) && 2 != jSONObject.getInt(string2)) {
                    wVar.c.put(string2, z ? 1 : 0);
                }
            }
            OTLogger.a(4, "SdkListHelper", "Updated All SDK status for  - " + wVar.c);
        } catch (JSONException e) {
            OTLogger.a(6, "SdkListHelper", "Error while updating all sdk status " + e.getMessage());
        }
    }

    @Keep
    public void updateAllVendorsConsentLocal(String str, boolean z) {
        this.c.updateAllVendorsConsentLocal(str, z);
        this.c.updateVendorObjectLocalState(str);
    }

    @Keep
    public void updateAllVendorsConsentLocal(boolean z) {
        this.c.updateAllVendorsConsentLocal(OTVendorListMode.IAB, z);
    }

    @Keep
    public void updatePurposeConsent(String str, boolean z) {
        if (this.b.b(str, z)) {
            try {
                this.b.a(OTVendorListMode.GENERAL, str, z, this.c, this);
            } catch (JSONException unused) {
                OTLogger.a(6, "OTPublishersHeadlessSDK", "Error on updating general vendor status.");
            }
        }
    }

    @Keep
    public void updatePurposeLegitInterest(String str, boolean z) {
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty purpose id passed to update Purpose LegitInterest method.");
            return;
        }
        if (!str.startsWith("IABV2") && !str.startsWith("IAB2V2")) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid ID " + str + " passed to update Purpose LegitInterest");
            return;
        }
        j jVar = this.b;
        try {
            if (!new JSONObject(jVar.d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "")).getJSONObject("purposeLegitimateInterests").has(q.b(str))) {
                OTLogger.a(5, "CustomGroupDetails", "Legitimate Interest value not updated for Purpose " + str);
                return;
            }
            jVar.c.put(str, z ? 1 : 0);
            OTLogger.a(4, "CustomGroupDetails", "Legitimate Interest value updated for Purpose " + str + " with value : " + z);
        } catch (Exception e) {
            OTLogger.a(6, "CustomGroupDetails", "error in updating purpose legitimate interest status. err = " + e.getMessage());
        }
    }

    public void updateSDKConsentStatus(String str, boolean z) {
        this.b.g.c(str, z);
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, String str3, boolean z) {
        if (b.c(str3) || b.c(str2) || b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Custom Preference Options");
            return;
        }
        if (getUCPurposeConsent(str3) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str3 + " is disabled, thus Custom Preference cannot be enabled");
            return;
        }
        this.d.a(str2, str.trim() + str3.trim() + str2.trim(), z, str);
    }

    @Keep
    public void updateVendorConsent(String str, String str2, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str) || OTVendorListMode.IAB.equalsIgnoreCase(str)) {
            if (b.c(str2)) {
                OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
        } else {
            if (!OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
                return;
            }
            if (b.c(str2)) {
                OTLogger.a(5, "GeneralVendors", "Empty vendor id passed to updateVendorConsent method.");
                return;
            }
            com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(new d(this.a, "OTT_DEFAULT_USER"));
            if (!bVar.b() || !bVar.c()) {
                OTLogger.a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
                return;
            }
        }
        this.c.updateVendorConsentStatus(str, str2, z);
    }

    @Keep
    public void updateVendorLegitInterest(String str, String str2, boolean z) {
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Legitimate Interest not supported for Google vendors.");
        } else {
            updateVendorLegitInterest(str2, z);
        }
    }

    @Keep
    public void writeLogsToFile(boolean z, boolean z2) {
        if (z) {
            OTLogger.open(this.a.getFilesDir() + "/OTPublisherHeadlessSDKLogs.log", 2, DurationKt.NANOS_IN_MILLIS);
        } else if (z2 && !z) {
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Write To File Should be Enabled!");
        }
        OTLogger.g = z;
        OTLogger.h = z2;
    }

    @Keep
    public JSONObject getVendorDetails(String str, String str2) {
        try {
            if (OTVendorListMode.IAB.equalsIgnoreCase(str)) {
                JSONObject vendorDetails = getVendorDetails(Integer.parseInt(str2));
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorDetails);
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
                OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject);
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
            OTLogger.a(3, "OTPublishersHeadlessSDK", "Vendor mode = " + str + ", Vendor details for ID:" + str2 + " " + vendorsListObject2);
            return vendorsListObject2;
        } catch (JSONException e) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", VENDOR_DETAILS_ERROR_MSG + e.getMessage());
            return null;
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
        if (!z2) {
            updatePurposeConsent(str, z);
            return;
        }
        j jVar = this.b;
        OTVendorUtils oTVendorUtils = this.c;
        if (jVar.b(str, z)) {
            if (b.c(jVar.f)) {
                try {
                    jVar.f = jVar.a();
                } catch (JSONException unused) {
                    OTLogger.a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                }
            }
            String str2 = jVar.f;
            if (!b.c(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    boolean z3 = false;
                    if (jSONObject.has(str)) {
                        JSONArray jSONArray = jSONObject.getJSONArray(str);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            jVar.b(jSONArray.get(i).toString(), z);
                        }
                    } else {
                        String strA = jVar.a(str);
                        if (strA != null && !b.c(strA)) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray(strA);
                            int i2 = 0;
                            while (true) {
                                if (i2 >= jSONArray2.length()) {
                                    z3 = true;
                                    break;
                                } else if (jVar.b(jSONArray2.get(i2).toString()) != 1) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            jVar.b(strA, z3);
                        }
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "CustomGroupDetails", "Error on getting parent child JSON. Error message = " + e.getMessage());
                }
            }
            try {
                jVar.a(OTVendorListMode.GENERAL, str, z, oTVendorUtils, this);
            } catch (JSONException unused2) {
                OTLogger.a(6, "CustomGroupDetails", "Error on updating general vendor status.");
            }
        }
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2) {
        if (!b.c(str2) && !b.c(str)) {
            return this.d.a(str, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Topic Consent Status");
        return -1;
    }

    @Keep
    @Deprecated
    public void updateVendorLegitInterest(String str, boolean z) {
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorLegitInterest method.");
            return;
        }
        try {
            if (getDomainGroupData().isNull("LegIntSettings")) {
                return;
            }
            if (getDomainGroupData().getJSONObject("LegIntSettings").getBoolean("PAllowLI")) {
                this.c.updateVendorLegitInterest(OTVendorListMode.IAB, str, z);
                return;
            }
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Not updated LI value for vendor ID " + str + ", LI not configured for this vendor Id.");
        } catch (Exception e) {
            OTLogger.a(6, "OTPublishersHeadlessSDK", "Error while checking LI feature toggle" + e.getMessage());
        }
    }

    @Keep
    public int getUCPurposeConsent(String str, String str2, String str3) {
        if (!b.c(str3) && !b.c(str2) && !b.c(str)) {
            return this.d.a(str, str3, str2);
        }
        OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to get UCP Custom Preference Option Consent Status");
        return -1;
    }

    @Keep
    public void updateUCPurposeConsent(String str, String str2, boolean z) {
        if (b.c(str2) || b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Topics");
            return;
        }
        if (getUCPurposeConsent(str2) < 1) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Purpose consent for " + str2 + " is disabled, thus topic cannot be enabled");
            return;
        }
        this.d.c(str.trim() + str2.trim(), str, z);
    }

    @Keep
    @Deprecated
    public boolean deleteProfile(String str) {
        if (str == null || b.c(str)) {
            OTLogger.a(5, "OneTrust", "Empty profileId passed to delete the profile.");
            return false;
        }
        boolean zA = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a(str, this, null, false, this.e, this.f);
        reInitiateLocalVariable();
        return zA;
    }

    @Keep
    public void updateUCPurposeConsent(String str, boolean z) {
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Invalid id passed to update Purposes");
        } else {
            this.d.a(str, z);
        }
    }

    @Keep
    public JSONObject getVendorListData(String str) {
        d dVar = new d(this.a, "OTT_DEFAULT_USER");
        com.onetrust.otpublishers.headless.Internal.Preferences.b bVar = new com.onetrust.otpublishers.headless.Internal.Preferences.b(dVar);
        if (OTVendorListMode.GENERAL.equalsIgnoreCase(str)) {
            JSONObject jSONObjectA = bVar.a();
            OTLogger.a(4, "OTPublishersHeadlessSDK", "Saved General Vendors : " + jSONObjectA);
            return jSONObjectA;
        }
        if (OTVendorListMode.GOOGLE.equalsIgnoreCase(str)) {
            try {
                String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", null);
                if (!b.c(string)) {
                    return new JSONObject(string);
                }
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e.getMessage());
            }
            return null;
        }
        return getVendorListData();
    }

    @Keep
    @Deprecated
    public void updateVendorConsent(String str, boolean z) {
        if (b.c(str)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "Empty vendor id passed to updateVendorConsent method.");
        } else {
            this.c.updateVendorConsentStatus(OTVendorListMode.IAB, str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008b A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #1 {Exception -> 0x0064, blocks: (B:9:0x0052, B:11:0x005e, B:18:0x0085, B:20:0x008b, B:17:0x0080, B:16:0x0067), top: B:44:0x0052, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a8  */
    public final void a(OTCallback oTCallback) {
        f fVar;
        boolean z;
        String string;
        JSONObject jSONObject;
        Context context = this.a;
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        if (z) {
            sharedPreferences = fVar;
        }
        try {
            String string2 = sharedPreferences.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (!b.c(string2)) {
                try {
                    jSONObject = new JSONObject(string2);
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e.getMessage());
                    jSONObject = new JSONObject();
                }
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = "";
                }
            } else {
                jSONObject = new JSONObject();
                if (jSONObject.length() > 0) {
                    string = JSONObjectInstrumentation.toString(jSONObject);
                } else {
                    string = "";
                }
            }
        } catch (Exception e2) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e2.getMessage());
        }
        if (b.c(string)) {
            OTLogger.a(5, "MultiprofileConsent", "Domain data not exist.");
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 11, dVar.c.getResources().getString(R$string.ott_profile_sdk_not_initialized), ""));
                return;
            }
            return;
        }
        String strC = dVar.c();
        if (strC.isEmpty()) {
            strC = dVar.d();
        }
        if (dVar.f(strC) >= 0 && !dVar.g()) {
            OTLogger.a(3, "multiProfileEnabled", "setOfflineDataForProfile flow ,calling enableMultiProfile.");
            SharedPreferences sharedPreferences2 = dVar.c.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            OTLogger.a(3, "multiProfileEnabled", "enableMultiProfile called.");
            sharedPreferences2.edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
        }
        OTLogger.a(3, "MultiprofileConsent", "Setting offline data for the user : : " + strC);
        d dVar2 = new d(dVar.c, "OTT_DEFAULT_USER");
        dVar2.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", strC).apply();
        dVar2.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 2).apply();
        OTLogger.a(3, "MultiprofileConsent", "Switch profile without data download.");
        dVar.a(strC, this);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Offline OT data set  successful.", u.a(dVar.a)));
        }
        reInitiateLocalVariable();
    }

    @Keep
    public void addEventListener(OTEventListener oTEventListener) {
        a aVar = this.g;
        aVar.getClass();
        OTLogger.a(3, "EventListenerSetter", "clear OTEventListener.");
        aVar.a.clear();
        a aVar2 = this.g;
        aVar2.getClass();
        if (oTEventListener == null) {
            OTLogger.a(3, "EventListenerSetter", "OtEventListener set with null called.");
            return;
        }
        OTLogger.a(3, "EventListenerSetter", "Add OtEventListener, value = " + oTEventListener);
        aVar2.a.add(oTEventListener);
    }

    public final void a(String str, String str2, String str3, OTSdkParams oTSdkParams, boolean z, OTCallback oTCallback) {
        f fVar;
        boolean z2;
        f fVar2;
        boolean z3;
        SharedPreferences sharedPreferences;
        int i;
        String str4;
        OTSdkParams oTSdkParams2;
        boolean multiProfileConfig;
        String str5;
        String str6;
        f fVar3;
        boolean z4;
        boolean z5;
        f fVar4;
        boolean z6;
        int i2;
        boolean z7;
        f fVar5;
        OTProfileSyncParams otProfileSyncParams;
        boolean z8;
        f fVar6;
        if (b.c(str) || b.c(str2)) {
            OTLogger.a(5, "OTPublishersHeadlessSDK", "empty parameters passed");
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 4, this.a.getResources().getString(R$string.err_ott_empty_parameters), ""));
        }
        new com.onetrust.otpublishers.headless.Internal.upgrade.a(this.a).b();
        Context context = this.a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferencesA = new d(context, "OTT_DEFAULT_USER", false).a();
        Boolean bool = Boolean.FALSE;
        if (u.a(sharedPreferencesA.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
            z2 = true;
        } else {
            fVar = null;
            z2 = false;
        }
        String str7 = "0";
        SharedPreferences sharedPreferences3 = fVar;
        if (oTSdkParams != null && u.a(oTSdkParams.getCreateProfile(), false) && (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) != null && u.a(otProfileSyncParams.getSyncProfile(), false) && !b.c(otProfileSyncParams.getSyncProfileAuth())) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!b.c(identifier)) {
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar6 = new f(context, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z8 = true;
                } else {
                    z8 = false;
                    fVar6 = null;
                }
                String string = (z8 ? fVar6 : sharedPreferences4).getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                String string2 = (z8 ? fVar6 : sharedPreferences4).getString("OT_ACTIVE_PROFILE_ID", "");
                boolean z9 = z8;
                f fVar7 = fVar6;
                String string3 = (z2 ? sharedPreferences3 : sharedPreferences2).getString("OTT_LAST_GIVEN_CONSENT", "0");
                long j = b.c(string3) ? 0L : Long.parseLong(string3);
                if (j > 0 && !b.c(string2) && !b.c(string) && string2.equalsIgnoreCase(string) && !string.equalsIgnoreCase(identifier)) {
                    str7 = "1";
                } else if (j > 0 && !b.c(string2) && string2.equalsIgnoreCase(identifier)) {
                    String string4 = (z9 ? fVar7 : sharedPreferences4).getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
                    String string5 = (z9 ? fVar7 : sharedPreferences4).getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
                    if (z9) {
                        sharedPreferences4 = fVar7;
                    }
                    String string6 = sharedPreferences4.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
                    if (!u.a(string4, false) || !u.a(string5, false) || b.c(string6)) {
                        str7 = "2";
                    }
                }
            }
        }
        OTLogger.a(3, "authenticatedConsentFlow", "saveOTSDKAuthenticatedConsentConfiguration = " + str7);
        if (!z2) {
            sharedPreferences3 = sharedPreferences2;
        }
        sharedPreferences3.edit().putString("OT_SDK_AUTHENTICATED_CONSENT_CONFIGURATION", str7).apply();
        b bVar = new b();
        Context context2 = this.a;
        SharedPreferences sharedPreferences5 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar2 = new f(context2, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            z3 = true;
        } else {
            fVar2 = null;
            z3 = false;
        }
        String string7 = (z3 ? fVar2 : sharedPreferences5).getString("OTT_BLOBLOCATION", "");
        if (z3) {
            sharedPreferences5 = fVar2;
            sharedPreferences = sharedPreferences5;
        } else {
            sharedPreferences = fVar2;
        }
        String string8 = sharedPreferences5.getString("OTT_DOMAIN", "");
        boolean z10 = z3;
        String string9 = (z3 ? sharedPreferences : sharedPreferences5).getString("OTT_LANG_CODE", "");
        String str8 = string7.trim() + string8.trim();
        String str9 = str.trim() + str2.trim();
        OTLogger.a(4, "OTUtils", "OTT data parameters" + str8 + AnalyticsConstants.ANALYTICS_DELIMITER + str9);
        boolean zEquals = str8.equals(str9);
        if (b.c(string7) && b.c(string8) && b.c(string9)) {
            SharedPreferences.Editor editorEdit = (z10 ? sharedPreferences : sharedPreferences5).edit();
            editorEdit.putString("OTT_BLOBLOCATION", str);
            editorEdit.putString("OTT_DOMAIN", str2);
            editorEdit.putString("OTT_LANG_CODE", str3);
            editorEdit.apply();
            OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
        } else {
            if (zEquals) {
                i = 4;
                str4 = "OTT data parameters not changed";
            } else {
                bVar.i(context2);
                reInitiateLocalVariable();
                SharedPreferences.Editor editorEdit2 = (z10 ? sharedPreferences : sharedPreferences5).edit();
                editorEdit2.putString("OTT_BLOBLOCATION", str);
                editorEdit2.putString("OTT_DOMAIN", str2);
                editorEdit2.putString("OTT_LANG_CODE", str3);
                editorEdit2.apply();
                i = 4;
                OTLogger.a(4, "OTUtils", "saving init parameters to preferences");
                str4 = "OTT data parameters changed";
            }
            OTLogger.a(i, "OTUtils", str4);
        }
        com.onetrust.otpublishers.headless.Internal.profile.d dVar = new com.onetrust.otpublishers.headless.Internal.profile.d(this.a);
        if (b.c(dVar.c()) || dVar.e() == 0) {
            oTSdkParams2 = oTSdkParams;
            OTLogger.a(3, "MultiprofileConsent", "Setting first profile configuration.");
            if (dVar.f(dVar.a(oTSdkParams2)) >= 0 && !dVar.g()) {
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,calling enableMultiProfile.");
                SharedPreferences sharedPreferences6 = this.a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                OTLogger.a(3, "multiProfileEnabled", "enableMultiProfile called.");
                sharedPreferences6.edit().putString("OT_ENABLE_MULTI_PROFILE", Boolean.TRUE.toString()).apply();
                OTLogger.a(3, "multiProfileEnabled", "startOTSDKFlow flow ,reinitializing  the shared preference related variables.");
                reInitiateLocalVariable();
            }
            multiProfileConfig = true;
        } else {
            oTSdkParams2 = oTSdkParams;
            multiProfileConfig = setMultiProfileConfig(oTSdkParams2, oTCallback, dVar);
        }
        if (multiProfileConfig) {
            Context context3 = this.a;
            SharedPreferences sharedPreferences7 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                str5 = "";
                str6 = "OT_ACTIVE_PROFILE_ID";
                fVar3 = new f(context3, sharedPreferences7, sharedPreferences7.getString(str6, str5));
                z4 = true;
            } else {
                str5 = "";
                str6 = "OT_ACTIVE_PROFILE_ID";
                fVar3 = null;
                z4 = false;
            }
            if (z4) {
                sharedPreferences7 = fVar3;
            }
            SharedPreferences.Editor editorEdit3 = sharedPreferences7.edit();
            if (oTSdkParams2 != null) {
                if (oTSdkParams2.getCreateProfile() != null) {
                    editorEdit3.putString("OTT_CREATE_CONSENT_PROFILE_STRING", oTSdkParams2.getCreateProfile());
                }
                if (oTSdkParams2.getOTCountryCode() != null) {
                    editorEdit3.putString("OTT_COUNTRY_CODE", oTSdkParams2.getOTCountryCode());
                }
                if (oTSdkParams2.getOTRegionCode() != null) {
                    editorEdit3.putString("OTT_REGION_CODE", oTSdkParams2.getOTRegionCode());
                }
                if (oTSdkParams2.getOTSdkAPIVersion() != null) {
                    editorEdit3.putString("OTT_SDK_API_VERSION", oTSdkParams2.getOTSdkAPIVersion());
                }
                if (oTSdkParams2.getOtBannerHeight() != null) {
                    editorEdit3.putString("OTT_BANNER_POSITION", oTSdkParams2.getOtBannerHeight());
                } else {
                    editorEdit3.putString("OTT_BANNER_POSITION", str5);
                }
                boolean syncWebSDKConsent = oTSdkParams2.getSyncWebSDKConsent();
                SharedPreferences sharedPreferences8 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar5 = new f(context3, sharedPreferences8, sharedPreferences8.getString(str6, str5));
                    z7 = true;
                } else {
                    z7 = false;
                    fVar5 = null;
                }
                if (!syncWebSDKConsent) {
                    if (z7) {
                        sharedPreferences8 = fVar5;
                    }
                    sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 5).apply();
                    OTLogger.a(4, "OTUtils", "syncWebSDKConsent Disabled.");
                } else {
                    boolean z11 = z7;
                    String string10 = (z7 ? fVar5 : sharedPreferences8).getString("OTT_DOMAIN", str5);
                    SharedPreferences sharedPreferences9 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                    f fVar8 = fVar5;
                    if (u.a(new d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        new f(context3, sharedPreferences9, sharedPreferences9.getString(str6, str5));
                    }
                    if (!string10.trim().equals(context3.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0).getString("APPLICATION_ID_TO_LOAD", str5).trim())) {
                        if (z11) {
                            sharedPreferences8 = fVar8;
                        }
                        sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 4).apply();
                        OTLogger.a(5, "OneTrust", "No data found in Web SDK for the domain id passed. Hence cannot sync Web SDK consent data. \nTo sync Web SDK consent data, please pass same appID as Web SDK.");
                    } else {
                        if ((z11 ? fVar8 : sharedPreferences8).getInt("OT_MIGRATION_STATUS", 5) != 3) {
                            if (z11) {
                                sharedPreferences8 = fVar8;
                            }
                            sharedPreferences8.edit().putInt("OT_MIGRATION_STATUS", 0).apply();
                            OTLogger.a(4, "OneTrust", "Configured for Syncing data from Web SDK");
                        }
                    }
                }
                OTProfileSyncParams otProfileSyncParams2 = oTSdkParams.getOtProfileSyncParams();
                if (otProfileSyncParams2 != null) {
                    if (otProfileSyncParams2.getSyncProfile() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_STRING", otProfileSyncParams2.getSyncProfile());
                    }
                    String identifier2 = otProfileSyncParams2.getIdentifier();
                    if (identifier2 == null) {
                        OTLogger.a(4, "OTUtils", "setDataSubjectIdentifier: Pass a valid identifier.");
                        z5 = true;
                        fVar4 = null;
                    } else {
                        i iVar = new i(context3);
                        if (identifier2.isEmpty()) {
                            SharedPreferences sharedPreferences10 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            fVar4 = null;
                            String string11 = sharedPreferences10.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
                            if (b.c(string11)) {
                                string11 = UUID.randomUUID().toString();
                                sharedPreferences10.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string11).apply();
                            }
                            identifier2 = string11;
                            OTLogger.a(4, "OTUtils", "Generated identifier = " + identifier2);
                            z5 = true;
                            iVar.a(1);
                        } else {
                            z5 = true;
                            fVar4 = null;
                            iVar.a(2);
                        }
                        iVar.a(identifier2);
                        iVar.b();
                    }
                    String identifierType = otProfileSyncParams2.getIdentifierType();
                    if (identifierType != null) {
                        editorEdit3.putString("OTT_IDENTIFIER_TYPE", identifierType);
                    }
                    if (otProfileSyncParams2.getSyncProfileAuth() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_PROFILE_AUTH", otProfileSyncParams2.getSyncProfileAuth());
                    }
                    if (otProfileSyncParams2.getTenantId() != null) {
                        editorEdit3.putString("OTT_PROFILE_TENANT_ID", otProfileSyncParams2.getTenantId());
                    }
                    if (otProfileSyncParams2.getSyncGroupId() != null) {
                        editorEdit3.putString("OTT_PROFILE_SYNC_GROUP_ID", otProfileSyncParams2.getSyncGroupId());
                    }
                    OTLogger.a(3, "OTUtils", "OTSync Profile params : " + otProfileSyncParams2.toString());
                } else {
                    z5 = true;
                    fVar4 = null;
                }
                OTUXParams oTUXParams = oTSdkParams.getOTUXParams();
                if (oTUXParams != null) {
                    if (oTUXParams.getUxParam() != null) {
                        b.a(context3, oTUXParams.getUxParam());
                    }
                    if (oTUXParams.getOTSDKTheme() != null) {
                        b.c(context3, oTUXParams.getOTSDKTheme());
                    }
                }
            } else {
                z5 = true;
                fVar4 = null;
            }
            editorEdit3.putBoolean("OTT_LOAD_OFFLINE_DATA", z);
            editorEdit3.apply();
            OTLogger.a(4, "OTUtils", "saving OTSDK parameters to preferences");
            Context context4 = this.a;
            UiModeManager uiModeManager = (UiModeManager) context4.getSystemService("uimode");
            SharedPreferences sharedPreferences11 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new d(context4, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar4 = new f(context4, sharedPreferences11, sharedPreferences11.getString(str6, str5));
                z6 = z5;
            } else {
                z6 = false;
            }
            if (uiModeManager.getCurrentModeType() == 4) {
                OTLogger.a(4, "OneTrust", "SDK rendering on TV device");
                i2 = 101;
            } else {
                OTLogger.a(4, "OneTrust", "SDK rendering on mobile device");
                i2 = 102;
            }
            if (z6) {
                sharedPreferences11 = fVar4;
            }
            sharedPreferences11.edit().putInt("OT_UI_MODE_TYPE", i2).apply();
            if (!z) {
                loadData(str, str2, str3, oTCallback, new com.onetrust.otpublishers.headless.Internal.Network.d().a(this.a));
            } else {
                OTLogger.a(4, "OTPublishersHeadlessSDK", "Loading offline data.");
                a(oTCallback);
            }
        }
    }
}
