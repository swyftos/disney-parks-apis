package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.Observer;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.disney.id.android.core.deviceregistration.Defaults;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.C0157g;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class o {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final boolean r;
    public final SharedPreferences s;

    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ l a;

        public a(l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "function");
            this.a = lVar;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(this.a, ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0071  */
    /* JADX WARN: Code duplicated, block: B:117:0x0249  */
    /* JADX WARN: Code duplicated, block: B:119:0x024d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0253  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264  */
    /* JADX WARN: Code duplicated, block: B:124:0x0270  */
    /* JADX WARN: Code duplicated, block: B:12:0x0075  */
    /* JADX WARN: Code duplicated, block: B:13:0x007b  */
    /* JADX WARN: Code duplicated, block: B:16:0x008c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0099  */
    public o(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        String syncProfile;
        Intrinsics.checkNotNullParameter(context, "requestContext");
        this.a = context;
        this.e = "";
        this.f = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    hVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.s = sharedPreferences;
        OTSdkParams oTSdkParamsD = com.onetrust.otpublishers.headless.Internal.d.d(context);
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsD, "getSDKParams(...)");
        String string2 = sharedPreferences.getString("OTT_BLOBLOCATION", "");
        Intrinsics.checkNotNull(string2);
        this.b = string2;
        String string3 = sharedPreferences.getString("OTT_DOMAIN", "");
        Intrinsics.checkNotNull(string3);
        this.c = string3;
        String string4 = sharedPreferences.getString("OTT_LANG_CODE", "");
        Intrinsics.checkNotNull(string4);
        this.d = string4;
        this.g = com.onetrust.otpublishers.headless.cmp.g.j(context) ? "ctv" : "mobile";
        String strA = com.onetrust.otpublishers.headless.Internal.Network.c.a(context.getString(R.string.ot_sdk_version_name), oTSdkParamsD);
        Intrinsics.checkNotNullExpressionValue(strA, "getSDKVersion(...)");
        this.h = strA;
        String oTCountryCode = oTSdkParamsD.getOTCountryCode();
        if (oTCountryCode != null) {
            oTCountryCode = oTCountryCode.length() <= 0 ? null : oTCountryCode;
            if (oTCountryCode != null) {
                this.e = oTCountryCode;
            }
        }
        String oTRegionCode = oTSdkParamsD.getOTRegionCode();
        if (oTRegionCode != null) {
            oTRegionCode = oTRegionCode.length() <= 0 ? null : oTRegionCode;
            if (oTRegionCode != null) {
                this.f = oTRegionCode;
            }
        }
        String string5 = sharedPreferences.getString("OT_CMP_OT_CONSENT_STR", "");
        if (string5 != null && string5.length() != 0) {
            this.i = string5;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string6 = sharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        string6 = (string6 == null || string6.length() == 0) ? sharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "") : string6;
        if (string6 != null && string6.length() != 0) {
            this.j = string6;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string7 = sharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        if (string7 != null && string7.length() != 0) {
            this.k = string7;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string8 = sharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        if (string8 != null && string8.length() != 0) {
            this.l = string8;
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParamsD.getOtProfileSyncParams();
        this.o = "APP_DATA_ONLY";
        if (otProfileSyncParams != null) {
            String syncProfileAuth = otProfileSyncParams.getSyncProfileAuth();
            if (syncProfileAuth != null && syncProfileAuth.length() != 0) {
                this.n = String.valueOf(otProfileSyncParams.getSyncProfileAuth());
            }
            String identifier = otProfileSyncParams.getIdentifier();
            if (identifier != null && identifier.length() != 0) {
                this.m = String.valueOf(otProfileSyncParams.getIdentifier());
            }
            String identifierType = otProfileSyncParams.getIdentifierType();
            if (identifierType != null && identifierType.length() != 0) {
                this.p = String.valueOf(otProfileSyncParams.getIdentifierType());
            }
        }
        if (otProfileSyncParams == null || (syncProfile = otProfileSyncParams.getSyncProfile()) == null || syncProfile.length() == 0 || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            OTLogger.a("NetworkRequestHandler", 4, "OT Profile Sync params not set, sending syncProfile false.");
        } else {
            this.o = "APP_DATA_AND_SYNC_PROFILE";
        }
        String uCPurposeFlowEnabled = oTSdkParamsD.getUCPurposeFlowEnabled();
        this.q = (uCPurposeFlowEnabled == null || uCPurposeFlowEnabled.length() <= 0) ? false : Boolean.parseBoolean(oTSdkParamsD.getUCPurposeFlowEnabled());
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z4) {
            if (C0158h.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string9);
                z2 = true;
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                } else {
                    z2 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                z2 = false;
                hVar2 = null;
            }
            aVar2 = null;
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = hVar2;
        }
        this.r = sharedPreferences2.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
    }

    public static final Response c(o oVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = oVar.a(request);
        builderA.method(request.method(), request.body());
        Request requestBuild = !(builderA instanceof Request.Builder) ? builderA.build() : OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public static final Response d(o oVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = oVar.a(request);
        builderA.method(request.method(), request.body());
        Request requestBuild = !(builderA instanceof Request.Builder) ? builderA.build() : OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public static final Response e(o oVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = oVar.a(request);
        builderA.method(request.method(), request.body());
        Request requestBuild = !(builderA instanceof Request.Builder) ? builderA.build() : OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public final void a(OTCallback oTCallback) {
        String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", "fetchUrl");
        Intrinsics.checkNotNullParameter(oTCallback, "ucpCallback");
        String str = com.onetrust.otpublishers.headless.cmp.g.b;
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", "url");
        if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
            strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", ".io", ".dev", true);
        }
        OTLogger.a("OTCMP", 3, "UCP API called ");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda2
            public final Response intercept(Interceptor.Chain chain) {
                return o.e(this.f$0, chain);
            }
        });
        Call<String> callA = ((p) builderAddConverterFactory.client(builder.build()).build().create(p.class)).a(strReplace);
        if (callA != null) {
            callA.enqueue(new m(this, oTCallback));
        }
    }

    public final retrofit2.Response<String> b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "endPoint");
        Intrinsics.checkNotNullParameter(str2, "consentInputStr");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda4
            public final Response intercept(Interceptor.Chain chain) {
                return o.d(this.f$0, chain);
            }
        });
        Call<String> callA = ((p) builderAddConverterFactory.client(builder.build()).build().create(p.class)).a(str, str2);
        if (callA != null) {
            return callA.execute();
        }
        return null;
    }

    public static final Response b(o oVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = oVar.a(request);
        builderA.method(request.method(), request.body());
        Request requestBuild = !(builderA instanceof Request.Builder) ? builderA.build() : OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public final JSONObject b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda0
            public final Response intercept(Interceptor.Chain chain) {
                return o.c(this.f$0, chain);
            }
        });
        p pVar = (p) builderAddConverterFactory.client(builder.build()).build().create(p.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.VendorData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        String strB = "";
        if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
            Call<String> callA = pVar.a(proxyDomainURLString);
            try {
                OTLogger.d("NetworkRequestHandler", str);
                retrofit2.Response responseExecute = callA != null ? callA.execute() : null;
                if (a(responseExecute)) {
                    strB = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                    OTLogger.a("OTCMP", "Vendor data fetch api success :  " + responseExecute);
                    OTLogger.d("NetworkRequestHandler", "VL response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
                    new com.onetrust.otpublishers.headless.cmp.a(this.a).b(strB, oTPublishersHeadlessSDK);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(3, this.a);
                } else {
                    strB = b(pVar.a(str), str, oTPublishersHeadlessSDK);
                }
                if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                    com.onetrust.otpublishers.headless.cmp.g.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
                }
            } catch (Exception e) {
                OTLogger.c("OTCMP", "Vendor data fetch api failed : " + e);
            }
        } else {
            strB = b(pVar.a(str), str, oTPublishersHeadlessSDK);
        }
        JSONObject jSONObjectPut = jSONObject.put("VL", strB);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static final /* synthetic */ boolean a(o oVar, retrofit2.Response response) {
        oVar.getClass();
        return a(response);
    }

    public final void a(String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        final String strA = com.onetrust.otpublishers.headless.cmp.g.a(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String string2 = this.s.getString("OT_CMP_TEMPLATE_TYPE", "");
        if (z2) {
            this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        }
        String strA2 = com.onetrust.otpublishers.headless.cmp.g.a(str, z, this.a);
        C0165o.a(this.s, string, strA2);
        OTLogger.a("OTCMP", "callSaveConsentApi: " + strA2);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.LogConsent(new URL(strA)));
            if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
                Pair pairA = a(proxyDomainURLString, string, string2, true);
                objectRef.element = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda3
                    @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                    public final void onCompletion(boolean z3) throws JSONException {
                        o.a(this.f$0, strA, string, string2, z3);
                    }
                };
                ((WorkManager) pairA.getSecond()).getWorkInfoByIdLiveData(((OneTimeWorkRequest) pairA.getFirst()).getId()).observeForever(new a(new l(objectRef)));
                return;
            }
            a(strA, string, string2, false);
        } catch (MalformedURLException e) {
            OTLogger.c("NetworkRequestHandler", "Error while logging consent: " + e.getMessage());
        }
    }

    public final String b(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        retrofit2.Response responseExecute;
        String strValueOf;
        ResponseBody responseBodyErrorBody;
        Response responseRaw;
        OTLogger.d("NetworkRequestHandler", str);
        String strString = null;
        strString = null;
        if (call != null) {
            try {
                responseExecute = call.execute();
            } catch (Exception e) {
                OTLogger.c("OTCMP", "Vendor data fetch api failed : " + e);
                return "error";
            }
        } else {
            responseExecute = null;
        }
        if (a(responseExecute)) {
            strValueOf = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
            OTLogger.a("OTCMP", "Vendor data fetch api success :  " + responseExecute);
            OTLogger.d("NetworkRequestHandler", "VL response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
            new com.onetrust.otpublishers.headless.cmp.a(this.a).b(strValueOf, oTPublishersHeadlessSDK);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(3, this.a);
        } else {
            if (responseExecute != null && (responseBodyErrorBody = responseExecute.errorBody()) != null) {
                strString = responseBodyErrorBody.string();
            }
            if (strString == null) {
                strString = "null response or error body";
            }
            OTLogger.c("OTCMP", "API failed: " + strString);
            strValueOf = "error";
        }
        if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
            com.onetrust.otpublishers.headless.cmp.g.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
        }
        return strValueOf;
    }

    public static final void a(o oVar, String str, String str2, String str3, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(str2, "$uniqueKey");
        if (z) {
            return;
        }
        oVar.a(str, str2, str3, false);
    }

    public final void a(String str, com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVar) throws JSONException {
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.SYNC_PROFILE, "type");
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Intrinsics.checkNotNullParameter(aVar, "consentData");
        String strA = com.onetrust.otpublishers.headless.cmp.g.a(str, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call, callSaveConsentSynchronous");
        String strA2 = com.onetrust.otpublishers.headless.cmp.g.a(OTConsentInteractionType.SYNC_PROFILE, false, this.a);
        o oVar = new o(this.a);
        try {
            oVar.i = aVar.a;
            oVar.j = aVar.b;
            oVar.k = aVar.c;
            oVar.l = aVar.d;
            retrofit2.Response<String> responseB = oVar.b(strA, strA2);
            if (responseB != null && com.onetrust.otpublishers.headless.Internal.Network.b.a(responseB.code())) {
                CharSequence charSequence = (CharSequence) responseB.body();
                if (charSequence != null && charSequence.length() != 0) {
                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), "response.body()");
                    String str2 = (String) responseB.body();
                    if (str2 != null) {
                        new com.onetrust.otpublishers.headless.cmp.a(this.a).b(str2);
                        OTLogger.d("callSaveConsentSynchronous", "Consent logging succeeded, updated storage");
                    }
                } else {
                    OTLogger.c("callSaveConsentSynchronous", "Empty response body received");
                }
                OTLogger.d("callSaveConsentSynchronous", "Consent logging succeeded");
            }
            OTLogger.a("OTCMP", "callSaveConsentApi: " + strA2);
        } catch (MalformedURLException e) {
            OTLogger.c("callSaveConsentSynchronous", "Error while logging consent, callSaveConsentSynchronous: " + e.getMessage());
        }
    }

    public final void a(String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "inputString");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        String strA = com.onetrust.otpublishers.headless.cmp.g.a(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        C0165o.a(this.s, string, str);
        OTLogger.a("OTCMP", "callSaveConsentApi for UCP: " + str);
        try {
            a(strA, string, "UCP", false);
        } catch (MalformedURLException e) {
            OTLogger.c("NetworkRequestHandler", "Error while logging consent: " + e.getMessage());
        }
    }

    public final Pair a(String str, String str2, String str3, boolean z) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Data dataBuild = new Data.Builder().putString("ot_cmp_consent_log_base_url", "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent").putString("ot_cmp_consent_log_end_point", str).putString("ot_cmp_payload_id", str2).putBoolean("ot_cmp_consent_isProxy", z).putLong("ot_cmp_timestamp", jCurrentTimeMillis).putString("ot_cmp_template_type", str3).build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
        OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(OTCMPConsentLoggingWorker.class).setInputData(dataBuild).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).build();
        this.s.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", jCurrentTimeMillis).apply();
        this.s.edit().putString("OT_CMP_SDK_LAST_WORKER_ID", oneTimeWorkRequestBuild.getId().toString()).apply();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("OT_CMP_SDK_LAST_WORKER_ID", oneTimeWorkRequestBuild.getId().toString());
        jSONObject.put("ot_cmp_consent_log_end_point", str);
        jSONObject.put("ot_cmp_payload_id", str2);
        C0157g.a(jSONObject, this.s.edit(), "OT_CMP_SDK_LAST_WORKER_PAYLOAD");
        WorkManager workManager = WorkManager.getInstance(this.a);
        Intrinsics.checkNotNullExpressionValue(workManager, "getInstance(...)");
        workManager.enqueue(oneTimeWorkRequestBuild);
        return new Pair(oneTimeWorkRequestBuild, workManager);
    }

    public final Request.Builder a(Request request) {
        Request.Builder builderNewBuilder = request.newBuilder();
        String str = this.b;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cdnLoc");
            str = null;
        }
        Request.Builder builderHeader = builderNewBuilder.header("OT-CDN-Location", str);
        String str3 = this.c;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
            str3 = null;
        }
        Request.Builder builderHeader2 = builderHeader.header("OT-App-Id", str3);
        String str4 = this.d;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lang");
            str4 = null;
        }
        Request.Builder builderHeader3 = builderHeader2.header("OT-Language", str4);
        String str5 = this.h;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
            str5 = null;
        }
        Request.Builder builderHeader4 = builderHeader3.header("OT-SDK-Version", str5);
        String str6 = this.g;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceType");
            str6 = null;
        }
        Request.Builder builderHeader5 = builderHeader4.header("OT-Device-Type", str6);
        if (this.e.length() > 0) {
            builderHeader5.header("OT-Country-Code", this.e);
        }
        if (this.f.length() > 0) {
            builderHeader5.header("OT-Region-Code", this.f);
        }
        if (this.i.length() > 0) {
            builderHeader5.header("OT-Consent-String", StringsKt.trim(this.i).toString());
        }
        if (!this.q) {
            if (this.j.length() > 0) {
                builderHeader5.header("OT-Tcf-Eu2v2-Consent-String", this.j);
            }
            if (this.k.length() > 0) {
                builderHeader5.header("OT-GPP-String", this.k);
            }
            if (this.l.length() > 0) {
                builderHeader5.header("OT-Addtl-Consent-String", this.l);
            }
        }
        if (Intrinsics.areEqual(com.onetrust.otpublishers.headless.cmp.g.a.a(), "dev") || Intrinsics.areEqual(com.onetrust.otpublishers.headless.cmp.g.a.a(), "qa")) {
            builderHeader5.header("OT-Cache-Limit", EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
        }
        builderHeader5.header("OT-Force-Fetch", "true");
        if (this.m.length() > 0) {
            builderHeader5.header("OT-Identifier", this.m);
        }
        if (this.n.length() > 0) {
            builderHeader5.header("OT-Sync-Profile-Auth", this.n);
        }
        if (this.p.length() > 0) {
            builderHeader5.header("OT-Identifier-Type", this.p);
        }
        builderHeader5.header("OT-Platform", Defaults.PLATFORM);
        String strD = com.onetrust.otpublishers.headless.cmp.g.d(this.a);
        String str7 = this.h;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
            str7 = null;
        }
        builderHeader5.header("OT-SDK-Identification", strD + "/" + str7);
        builderHeader5.header("OT-Fetch-Type", this.o);
        if (this.r) {
            builderHeader5.header("OT-Identifier-UpdateType", "Rename-Identifier");
        }
        String str8 = this.b;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cdnLoc");
            str8 = null;
        }
        String str9 = this.c;
        if (str9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appId");
            str9 = null;
        }
        String str10 = this.d;
        if (str10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lang");
            str10 = null;
        }
        String str11 = this.h;
        if (str11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
            str11 = null;
        }
        String str12 = this.g;
        if (str12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceType");
        } else {
            str2 = str12;
        }
        OTLogger.a("OTCMP", "API with headers : " + str8 + ", " + str9 + ", " + str10 + ", " + str11 + ", " + str2 + ", " + this.e + ", " + this.f + ", " + this.i + ", " + this.j + ", " + this.l + ", " + this.k + ", " + this.o);
        OTLogger.a("OTCMP", "profile headers: " + this.m + ", " + this.p + ", " + this.n);
        OTLogger.a("OTCMP", "profile headers rename flow set: " + this.r);
        Intrinsics.checkNotNull(builderHeader5);
        return builderHeader5;
    }

    public static boolean a(retrofit2.Response response) {
        String str;
        if (response == null || response.code() != 200 || (str = (String) response.body()) == null || str.length() == 0) {
            return false;
        }
        int i = 0;
        while (i < str.length() && CharsKt.isWhitespace(str.charAt(i))) {
            i++;
        }
        if (i < str.length() && str.charAt(i) == '{') {
            int length = str.length() - 1;
            while (length >= 0 && CharsKt.isWhitespace(str.charAt(length))) {
                length--;
            }
            if (length >= 0 && str.charAt(length) == '}') {
                return true;
            }
        }
        return false;
    }

    public final String a(String str) {
        String strA;
        retrofit2.Response responseExecute;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda1
            public final Response intercept(Interceptor.Chain chain) {
                return o.a(this.f$0, chain);
            }
        });
        p pVar = (p) builderAddConverterFactory.client(builder.build()).build().create(p.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerData(new URL(str)));
        new JSONObject();
        if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
            Call<String> callA = pVar.a(proxyDomainURLString);
            strA = "";
            if (callA != null) {
                try {
                    responseExecute = callA.execute();
                } catch (IOException e) {
                    OTLogger.c("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                }
            } else {
                responseExecute = null;
            }
            Intrinsics.checkNotNull(responseExecute);
            OTLogger.d("NetworkRequestHandler", "Requesting OTT data from : " + proxyDomainURLString);
            OTLogger.d("NetworkRequestHandler", "Banner response code = " + responseExecute.code());
            if (a(responseExecute)) {
                strA = String.valueOf(responseExecute.body());
                com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarB = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).b();
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(1, this.a);
                new com.onetrust.otpublishers.headless.cmp.a(this.a).a(strA);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                OTLogger.d("OTCMP", "Banner data fetch api success :  " + responseExecute);
                new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a(aVarB);
            } else {
                strA = a(pVar.a(str), str);
                com.onetrust.otpublishers.headless.cmp.g.a(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
            }
        } else {
            strA = a(pVar.a(str), str);
        }
        return strA.toString();
    }

    public static final Response a(o oVar, Interceptor.Chain chain) {
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = oVar.a(request);
        builderA.method(request.method(), request.body());
        Request requestBuild = !(builderA instanceof Request.Builder) ? builderA.build() : OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        Response responseProceed = chain.proceed(requestBuild);
        Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
        return responseProceed;
    }

    public final String a(Call<String> call, String str) {
        retrofit2.Response responseExecute;
        String strValueOf;
        IOException e;
        String strValueOf2 = "";
        if (call != null) {
            try {
                responseExecute = call.execute();
            } catch (IOException e2) {
                e = e2;
                strValueOf = strValueOf2;
                OTLogger.c("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                return strValueOf;
            }
        } else {
            responseExecute = null;
        }
        Intrinsics.checkNotNull(responseExecute);
        OTLogger.d("NetworkRequestHandler", "Requesting OTT data from : " + str);
        OTLogger.d("NetworkRequestHandler", "Banner response code = " + responseExecute.code());
        if (a(responseExecute)) {
            strValueOf2 = String.valueOf(responseExecute.body());
            com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarB = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).b();
            new com.onetrust.otpublishers.headless.cmp.a(this.a).a(strValueOf2);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(1, this.a);
            OTLogger.d("OTCMP", "Banner data fetch api success :  " + responseExecute);
            new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a(aVarB);
        } else {
            ResponseBody responseBodyErrorBody = responseExecute.errorBody();
            strValueOf = String.valueOf(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null);
            OTLogger.c("OTCMP", "Banner API error: " + strValueOf);
            if (strValueOf.length() != 0) {
                try {
                    OTLogger.c("OTCMP", "API failed: " + strValueOf);
                    strValueOf2 = strValueOf;
                } catch (IOException e3) {
                    e = e3;
                    OTLogger.c("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                    return strValueOf;
                }
            }
            int iC = com.onetrust.otpublishers.headless.cmp.g.c(this.a);
            if (5 <= iC && iC < 8 && !com.onetrust.otpublishers.headless.cmp.g.h(this.a)) {
                com.onetrust.otpublishers.headless.cmp.g.a(6, this.a);
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).c(EndpointInfo.UNPERSONALIZED_ENDPOINT_ID);
            new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).a();
        }
        com.onetrust.otpublishers.headless.cmp.g.a(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
        return strValueOf2;
    }

    public final JSONObject a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        String strA;
        retrofit2.Response responseExecute;
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.o$$ExternalSyntheticLambda5
            public final Response intercept(Interceptor.Chain chain) {
                return o.b(this.f$0, chain);
            }
        });
        OTLogger.d("NetworkRequestHandler", str);
        p pVar = (p) builderAddConverterFactory.client(builder.build()).build().create(p.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PreferenceCenterData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
            Call<String> callA = pVar.a(proxyDomainURLString);
            strA = "";
            if (callA != null) {
                try {
                    responseExecute = callA.execute();
                } catch (IOException e) {
                    OTLogger.c("OTCMP", "PC data fetch api failed : " + e);
                }
            } else {
                responseExecute = null;
            }
            OTLogger.d("NetworkRequestHandler", "PC response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
            if (a(responseExecute)) {
                strA = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                OTLogger.a("OTCMP", "PC data fetch api success :  " + strA);
                new com.onetrust.otpublishers.headless.cmp.a(this.a).a(strA, oTPublishersHeadlessSDK);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(2, this.a);
            } else {
                strA = a(pVar.a(str), str, oTPublishersHeadlessSDK);
            }
            if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                com.onetrust.otpublishers.headless.cmp.g.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
            }
        } else {
            strA = a(pVar.a(str), str, oTPublishersHeadlessSDK);
        }
        JSONObject jSONObjectPut = jSONObject.put("PC", strA);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final String a(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        retrofit2.Response responseExecute;
        String strValueOf;
        ResponseBody responseBodyErrorBody;
        Response responseRaw;
        String strString = null;
        if (call != null) {
            try {
                responseExecute = call.execute();
            } catch (Exception e) {
                OTLogger.c("OTCMP", "PC data fetch api failed : " + e);
                return "error";
            }
        } else {
            responseExecute = null;
        }
        OTLogger.d("NetworkRequestHandler", "PC fetch for url " + str);
        OTLogger.d("NetworkRequestHandler", "PC response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
        if (a(responseExecute)) {
            strValueOf = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
            OTLogger.a("OTCMP", "PC data fetch api success :  " + strValueOf);
            new com.onetrust.otpublishers.headless.cmp.a(this.a).a(strValueOf, oTPublishersHeadlessSDK);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(2, this.a);
        } else {
            if (responseExecute != null && (responseBodyErrorBody = responseExecute.errorBody()) != null) {
                strString = responseBodyErrorBody.string();
            }
            if (strString == null) {
                strString = "Unknown error";
            }
            OTLogger.c("OTCMP", "API failed: " + strString);
            strValueOf = "error";
        }
        if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
            com.onetrust.otpublishers.headless.cmp.g.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
        }
        return strValueOf;
    }
}
