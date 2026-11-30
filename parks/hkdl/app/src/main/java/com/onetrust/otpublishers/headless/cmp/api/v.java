package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.s0;
import androidx.work.b0;
import androidx.work.d0;
import androidx.work.t0;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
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
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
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

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPAPIRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,886:1\n1#2:887\n100#3:888\n*S KotlinDebug\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler\n*L\n332#1:888\n*E\n"})
public final class v {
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

    public static final class a implements s0, FunctionAdapter {
        public final /* synthetic */ m a;

        public a(m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "function");
            this.a = mVar;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    /* JADX WARN: Code duplicated, block: B:117:0x0247  */
    /* JADX WARN: Code duplicated, block: B:119:0x024b  */
    /* JADX WARN: Code duplicated, block: B:11:0x0072  */
    /* JADX WARN: Code duplicated, block: B:120:0x0251  */
    /* JADX WARN: Code duplicated, block: B:123:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0270  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:14:0x007c  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0098  */
    public v(Context context) {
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
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar = null;
                z = true;
            } else {
                z = false;
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = hVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.s = sharedPreferences;
        OTSdkParams oTSdkParamsU = com.onetrust.otpublishers.headless.Internal.d.u(context);
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsU, "getSDKParams(...)");
        String string2 = sharedPreferences.getString("OTT_BLOBLOCATION", "");
        Intrinsics.checkNotNull(string2);
        this.b = string2;
        String string3 = sharedPreferences.getString("OTT_DOMAIN", "");
        Intrinsics.checkNotNull(string3);
        this.c = string3;
        String string4 = sharedPreferences.getString("OTT_LANG_CODE", "");
        Intrinsics.checkNotNull(string4);
        this.d = string4;
        this.g = com.onetrust.otpublishers.headless.cmp.h.w(context) ? "ctv" : Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE;
        String strB = com.onetrust.otpublishers.headless.Internal.Network.h.b(context.getString(nh0.f.f), oTSdkParamsU);
        Intrinsics.checkNotNullExpressionValue(strB, "getSDKVersion(...)");
        this.h = strB;
        String oTCountryCode = oTSdkParamsU.getOTCountryCode();
        if (oTCountryCode != null) {
            oTCountryCode = oTCountryCode.length() <= 0 ? null : oTCountryCode;
            if (oTCountryCode != null) {
                this.e = oTCountryCode;
            }
        }
        String oTRegionCode = oTSdkParamsU.getOTRegionCode();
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
        OTProfileSyncParams otProfileSyncParams = oTSdkParamsU.getOtProfileSyncParams();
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
        String uCPurposeFlowEnabled = oTSdkParamsU.getUCPurposeFlowEnabled();
        this.q = (uCPurposeFlowEnabled == null || uCPurposeFlowEnabled.length() <= 0) ? false : Boolean.parseBoolean(oTSdkParamsU.getUCPurposeFlowEnabled());
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (a0.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string9 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string9);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string9);
                z2 = true;
                hVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                } else {
                    z2 = false;
                    hVar2 = null;
                }
                aVar2 = null;
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (a0.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
            } else {
                z2 = false;
                hVar2 = null;
            }
            aVar2 = null;
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = hVar2;
        }
        this.r = sharedPreferences2.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
    }

    public static final Response g(v vVar, Interceptor.Chain chain) {
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderF = vVar.f(request);
        builderF.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderF);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        Response responseProceed = chain.proceed(requestBuild);
        Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
        return responseProceed;
    }

    public static final void j(v vVar, String str, String str2, String str3, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(str2, "$uniqueKey");
        if (z) {
            return;
        }
        vVar.e(str, str2, str3, false);
    }

    public static final /* synthetic */ boolean n(v vVar, retrofit2.Response response) {
        vVar.getClass();
        return o(response);
    }

    public static boolean o(retrofit2.Response response) {
        return (response == null || 200 != response.code() || response.body() == null) ? false : true;
    }

    public static final Response q(v vVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderF = vVar.f(request);
        builderF.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderF);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public static final Response t(v vVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderF = vVar.f(request);
        builderF.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderF);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public static final Response u(v vVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderF = vVar.f(request);
        builderF.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderF);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public static final Response v(v vVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(vVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderF = vVar.f(request);
        builderF.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderF);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String b(String str) throws JSONException, NoWhenBranchMatchedException {
        String strC;
        retrofit2.Response responseExecute;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.s
            public final Response intercept(Interceptor.Chain chain) {
                return v.g(this.a, chain);
            }
        });
        w wVar = (w) builderAddConverterFactory.client(builder.build()).build().create(w.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerData(new URL(str)));
        new JSONObject();
        if (proxyDomainURLString == null || proxyDomainURLString.length() == 0) {
            strC = c(wVar.a(str), str);
        } else {
            Call<String> callA = wVar.a(proxyDomainURLString);
            strC = "";
            if (callA != null) {
                try {
                    responseExecute = callA.execute();
                } catch (IOException e) {
                    OTLogger.g("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                }
            } else {
                responseExecute = null;
            }
            Intrinsics.checkNotNull(responseExecute);
            OTLogger.h("NetworkRequestHandler", "Requesting OTT data from : " + proxyDomainURLString);
            OTLogger.h("NetworkRequestHandler", "Banner response code = " + responseExecute.code());
            if (o(responseExecute)) {
                strC = String.valueOf(responseExecute.body());
                com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarG = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).g();
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(1, this.a);
                new com.onetrust.otpublishers.headless.cmp.a(this.a).c(strC);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).d(false);
                OTLogger.h("OTCMP", "Banner data fetch api success :  " + responseExecute);
                new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).c(aVarG);
            } else {
                strC = c(wVar.a(str), str);
                com.onetrust.otpublishers.headless.cmp.h.i(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
            }
        }
        return strC.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String c(Call<String> call, String str) throws JSONException, NoWhenBranchMatchedException {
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
                OTLogger.g("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                return strValueOf;
            }
        } else {
            responseExecute = null;
        }
        Intrinsics.checkNotNull(responseExecute);
        OTLogger.h("NetworkRequestHandler", "Requesting OTT data from : " + str);
        OTLogger.h("NetworkRequestHandler", "Banner response code = " + responseExecute.code());
        if (o(responseExecute)) {
            strValueOf2 = String.valueOf(responseExecute.body());
            com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarG = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).g();
            new com.onetrust.otpublishers.headless.cmp.a(this.a).c(strValueOf2);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).d(false);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(1, this.a);
            OTLogger.h("OTCMP", "Banner data fetch api success :  " + responseExecute);
            new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).c(aVarG);
        } else {
            ResponseBody responseBodyErrorBody = responseExecute.errorBody();
            strValueOf = String.valueOf(responseBodyErrorBody != null ? responseBodyErrorBody.string() : null);
            OTLogger.g("OTCMP", "Banner API error: " + strValueOf);
            if (strValueOf.length() != 0) {
                try {
                    OTLogger.g("OTCMP", "API failed: " + strValueOf);
                    strValueOf2 = strValueOf;
                } catch (IOException e3) {
                    e = e3;
                    OTLogger.g("OTCMP", "Banner data fetch api failed : " + e.getMessage());
                    return strValueOf;
                }
            }
            int iP = com.onetrust.otpublishers.headless.cmp.h.p(this.a);
            if (5 <= iP && iP < 8 && !com.onetrust.otpublishers.headless.cmp.h.u(this.a)) {
                com.onetrust.otpublishers.headless.cmp.h.h(6, this.a);
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.g(this.a).n("0");
            new com.onetrust.otpublishers.headless.Internal.profile.d(this.a).b();
        }
        com.onetrust.otpublishers.headless.cmp.h.i(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
        return strValueOf2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String d(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws NoWhenBranchMatchedException {
        retrofit2.Response responseExecute;
        String strValueOf;
        ResponseBody responseBodyErrorBody;
        Response responseRaw;
        String strString = null;
        if (call != null) {
            try {
                responseExecute = call.execute();
            } catch (Exception e) {
                OTLogger.g("OTCMP", "PC data fetch api failed : " + e);
                return "error";
            }
        } else {
            responseExecute = null;
        }
        OTLogger.h("NetworkRequestHandler", "PC fetch for url " + str);
        OTLogger.h("NetworkRequestHandler", "PC response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
        if (o(responseExecute)) {
            strValueOf = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
            OTLogger.c("OTCMP", "PC data fetch api success :  " + strValueOf);
            new com.onetrust.otpublishers.headless.cmp.a(this.a).e(strValueOf, oTPublishersHeadlessSDK);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(2, this.a);
        } else {
            if (responseExecute != null && (responseBodyErrorBody = responseExecute.errorBody()) != null) {
                strString = responseBodyErrorBody.string();
            }
            if (strString == null) {
                strString = "Unknown error";
            }
            OTLogger.g("OTCMP", "API failed: " + strString);
            strValueOf = "error";
        }
        if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
            com.onetrust.otpublishers.headless.cmp.h.i(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
        }
        return strValueOf;
    }

    public final Pair e(String str, String str2, String str3, boolean z) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        androidx.work.f fVarA = new androidx.work.f.a().i("ot_cmp_consent_log_base_url", "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent").i("ot_cmp_consent_log_end_point", str).i("ot_cmp_payload_id", str2).e("ot_cmp_consent_isProxy", z).h("ot_cmp_timestamp", jCurrentTimeMillis).i("ot_cmp_template_type", str3).a();
        Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
        d0 d0VarB = new d0.a(OTCMPConsentLoggingWorker.class).m(fVarA).j(new androidx.work.e.a().b(b0.CONNECTED).a()).i(androidx.work.a.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).b();
        this.s.edit().putLong("OT_CMP_SDK_LAST_SYNCED_TIME", jCurrentTimeMillis).apply();
        this.s.edit().putString("OT_CMP_SDK_LAST_WORKER_ID", d0VarB.a().toString()).apply();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("OT_CMP_SDK_LAST_WORKER_ID", d0VarB.a().toString());
        jSONObject.put("ot_cmp_consent_log_end_point", str);
        jSONObject.put("ot_cmp_payload_id", str2);
        z.a(jSONObject, this.s.edit(), "OT_CMP_SDK_LAST_WORKER_PAYLOAD");
        t0 t0VarH = t0.h(this.a);
        Intrinsics.checkNotNullExpressionValue(t0VarH, "getInstance(...)");
        t0VarH.c(d0VarB);
        return new Pair(d0VarB, t0VarH);
    }

    public final Request.Builder f(Request request) {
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
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsAttribute.APP_ID_ATTRIBUTE);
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
        if (Intrinsics.areEqual(com.onetrust.otpublishers.headless.cmp.h.a.a(), "dev") || Intrinsics.areEqual(com.onetrust.otpublishers.headless.cmp.h.a.a(), "qa")) {
            builderHeader5.header("OT-Cache-Limit", "0");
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
        builderHeader5.header("OT-Platform", "Android");
        String strQ = com.onetrust.otpublishers.headless.cmp.h.q(this.a);
        String str7 = this.h;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
            str7 = null;
        }
        builderHeader5.header("OT-SDK-Identification", strQ + "/" + str7);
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
            Intrinsics.throwUninitializedPropertyAccessException(AnalyticsAttribute.APP_ID_ATTRIBUTE);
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
        OTLogger.c("OTCMP", "API with headers : " + str8 + ", " + str9 + ", " + str10 + ", " + str11 + ", " + str2 + ", " + this.e + ", " + this.f + ", " + this.i + ", " + this.j + ", " + this.l + ", " + this.k + ", " + this.o);
        String str13 = this.m;
        String str14 = this.p;
        String str15 = this.n;
        StringBuilder sb = new StringBuilder();
        sb.append("profile headers: ");
        sb.append(str13);
        sb.append(", ");
        sb.append(str14);
        sb.append(", ");
        sb.append(str15);
        OTLogger.c("OTCMP", sb.toString());
        boolean z = this.r;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("profile headers rename flow set: ");
        sb2.append(z);
        OTLogger.c("OTCMP", sb2.toString());
        Intrinsics.checkNotNull(builderHeader5);
        return builderHeader5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject h(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException, NoWhenBranchMatchedException {
        String strD;
        retrofit2.Response responseExecute;
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.u
            public final Response intercept(Interceptor.Chain chain) {
                return v.q(this.a, chain);
            }
        });
        OTLogger.h("NetworkRequestHandler", str);
        w wVar = (w) builderAddConverterFactory.client(builder.build()).build().create(w.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PreferenceCenterData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        if (proxyDomainURLString == null || proxyDomainURLString.length() == 0) {
            strD = d(wVar.a(str), str, oTPublishersHeadlessSDK);
        } else {
            Call<String> callA = wVar.a(proxyDomainURLString);
            strD = "";
            if (callA != null) {
                try {
                    responseExecute = callA.execute();
                } catch (IOException e) {
                    OTLogger.g("OTCMP", "PC data fetch api failed : " + e);
                }
            } else {
                responseExecute = null;
            }
            OTLogger.h("NetworkRequestHandler", "PC response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
            if (o(responseExecute)) {
                strD = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                OTLogger.c("OTCMP", "PC data fetch api success :  " + strD);
                new com.onetrust.otpublishers.headless.cmp.a(this.a).e(strD, oTPublishersHeadlessSDK);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).d(false);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(2, this.a);
            } else {
                strD = d(wVar.a(str), str, oTPublishersHeadlessSDK);
            }
            if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                com.onetrust.otpublishers.headless.cmp.h.i(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
            }
        }
        JSONObject jSONObjectPut = jSONObject.put("PC", strD);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final void i(OTCallback oTCallback) {
        String strReplace = "https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes";
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", "fetchUrl");
        Intrinsics.checkNotNullParameter(oTCallback, "ucpCallback");
        String str = com.onetrust.otpublishers.headless.cmp.h.b;
        Intrinsics.checkNotNullParameter(str, "environment");
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", "url");
        if (str.length() != 0 && (StringsKt.equals(str, "dev", true) || StringsKt.equals(str, "qa", true))) {
            strReplace = StringsKt.replace("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", ".io", ".dev", true);
        }
        OTLogger.a("OTCMP", 3, "UCP API called ");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.p
            public final Response intercept(Interceptor.Chain chain) {
                return v.v(this.a, chain);
            }
        });
        Call<String> callA = ((w) builderAddConverterFactory.client(builder.build()).build().create(w.class)).a(strReplace);
        if (callA != null) {
            callA.enqueue(new n(this, oTCallback));
        }
    }

    public final void k(String str, com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVar) throws JSONException {
        Intrinsics.checkNotNullParameter(OTConsentInteractionType.SYNC_PROFILE, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str, "environment");
        Intrinsics.checkNotNullParameter(aVar, "consentData");
        String strD = com.onetrust.otpublishers.headless.cmp.h.d(str, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.h("NetworkRequestHandler", "Starting work manager call, callSaveConsentSynchronous");
        String strE = com.onetrust.otpublishers.headless.cmp.h.e(OTConsentInteractionType.SYNC_PROFILE, false, this.a);
        v vVar = new v(this.a);
        try {
            vVar.i = aVar.a;
            vVar.j = aVar.b;
            vVar.k = aVar.c;
            vVar.l = aVar.d;
            retrofit2.Response<String> responseS = vVar.s(strD, strE);
            if (responseS != null && com.onetrust.otpublishers.headless.Internal.Network.b.a(responseS.code())) {
                CharSequence charSequence = (CharSequence) responseS.body();
                if (charSequence == null || charSequence.length() == 0) {
                    OTLogger.g("callSaveConsentSynchronous", "Empty response body received");
                } else {
                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseS.body(), "response.body()");
                    String str2 = (String) responseS.body();
                    if (str2 != null) {
                        new com.onetrust.otpublishers.headless.cmp.a(this.a).l(str2);
                        OTLogger.h("callSaveConsentSynchronous", "Consent logging succeeded, updated storage");
                    }
                }
                OTLogger.h("callSaveConsentSynchronous", "Consent logging succeeded");
            }
            OTLogger.c("OTCMP", "callSaveConsentApi: " + strE);
        } catch (MalformedURLException e) {
            OTLogger.g("callSaveConsentSynchronous", "Error while logging consent, callSaveConsentSynchronous: " + e.getMessage());
        }
    }

    public final void l(String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "inputString");
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strD = com.onetrust.otpublishers.headless.cmp.h.d(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.h("NetworkRequestHandler", "Starting work manager call");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        h0.a(this.s, string, str);
        OTLogger.c("OTCMP", "callSaveConsentApi for UCP: " + str);
        try {
            e(strD, string, "UCP", false);
        } catch (MalformedURLException e) {
            OTLogger.g("NetworkRequestHandler", "Error while logging consent: " + e.getMessage());
        }
    }

    public final void m(String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "environment");
        final String strD = com.onetrust.otpublishers.headless.cmp.h.d(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.h("NetworkRequestHandler", "Starting work manager call");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String string2 = this.s.getString("OT_CMP_TEMPLATE_TYPE", "");
        if (z2) {
            this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        }
        String strE = com.onetrust.otpublishers.headless.cmp.h.e(str, z, this.a);
        h0.a(this.s, string, strE);
        OTLogger.c("OTCMP", "callSaveConsentApi: " + strE);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.LogConsent(new URL(strD)));
            if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
                Pair pairE = e(proxyDomainURLString, string, string2, true);
                objectRef.element = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.cmp.api.q
                    @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                    public final void onCompletion(boolean z3) throws JSONException {
                        v.j(this.a, strD, string, string2, z3);
                    }
                };
                ((t0) pairE.getSecond()).j(((d0) pairE.getFirst()).a()).observeForever(new a(new m(objectRef)));
                return;
            }
            e(strD, string, string2, false);
        } catch (MalformedURLException e) {
            OTLogger.g("NetworkRequestHandler", "Error while logging consent: " + e.getMessage());
        }
    }

    public final String p(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        retrofit2.Response responseExecute;
        String strValueOf;
        ResponseBody responseBodyErrorBody;
        Response responseRaw;
        OTLogger.h("NetworkRequestHandler", str);
        String strString = null;
        strString = null;
        if (call != null) {
            try {
                responseExecute = call.execute();
            } catch (Exception e) {
                OTLogger.g("OTCMP", "Vendor data fetch api failed : " + e);
                return "error";
            }
        } else {
            responseExecute = null;
        }
        if (o(responseExecute)) {
            strValueOf = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
            OTLogger.c("OTCMP", "Vendor data fetch api success :  " + responseExecute);
            OTLogger.h("NetworkRequestHandler", "VL response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
            new com.onetrust.otpublishers.headless.cmp.a(this.a).m(strValueOf, oTPublishersHeadlessSDK);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(3, this.a);
        } else {
            if (responseExecute != null && (responseBodyErrorBody = responseExecute.errorBody()) != null) {
                strString = responseBodyErrorBody.string();
            }
            if (strString == null) {
                strString = "null response or error body";
            }
            OTLogger.g("OTCMP", "API failed: " + strString);
            strValueOf = "error";
        }
        if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
            com.onetrust.otpublishers.headless.cmp.h.i(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
        }
        return strValueOf;
    }

    public final JSONObject r(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, "url");
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.r
            public final Response intercept(Interceptor.Chain chain) {
                return v.t(this.a, chain);
            }
        });
        w wVar = (w) builderAddConverterFactory.client(builder.build()).build().create(w.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.VendorData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        String strP = "";
        if (proxyDomainURLString == null || proxyDomainURLString.length() == 0) {
            strP = p(wVar.a(str), str, oTPublishersHeadlessSDK);
        } else {
            Call<String> callA = wVar.a(proxyDomainURLString);
            try {
                OTLogger.h("NetworkRequestHandler", str);
                retrofit2.Response responseExecute = callA != null ? callA.execute() : null;
                if (o(responseExecute)) {
                    strP = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                    OTLogger.c("OTCMP", "Vendor data fetch api success :  " + responseExecute);
                    OTLogger.h("NetworkRequestHandler", "VL response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
                    new com.onetrust.otpublishers.headless.cmp.a(this.a).m(strP, oTPublishersHeadlessSDK);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).d(false);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).c(3, this.a);
                } else {
                    strP = p(wVar.a(str), str, oTPublishersHeadlessSDK);
                }
                if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                    com.onetrust.otpublishers.headless.cmp.h.i(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
                }
            } catch (Exception e) {
                OTLogger.g("OTCMP", "Vendor data fetch api failed : " + e);
            }
        }
        JSONObject jSONObjectPut = jSONObject.put("VL", strP);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final retrofit2.Response<String> s(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "endPoint");
        Intrinsics.checkNotNullParameter(str2, "consentInputStr");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.t
            public final Response intercept(Interceptor.Chain chain) {
                return v.u(this.a, chain);
            }
        });
        Call<String> callA = ((w) builderAddConverterFactory.client(builder.build()).build().create(w.class)).a(str, str2);
        if (callA != null) {
            return callA.execute();
        }
        return null;
    }
}
