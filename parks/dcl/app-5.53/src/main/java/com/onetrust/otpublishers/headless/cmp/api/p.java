package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCustomConfigurator;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProxyType;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.R$string;
import com.twilio.voice.EventKeys;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Pair;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
@SourceDebugExtension({"SMAP\nOTCMPAPIRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequestKt\n*L\n1#1,1027:1\n1#2:1028\n100#3:1029\n*S KotlinDebug\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler\n*L\n374#1:1029\n*E\n"})
public final class p {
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
        public final /* synthetic */ m a;

        public a(m mVar) {
            Intrinsics.checkNotNullParameter(mVar, "function");
            this.a = mVar;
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

    /* JADX WARN: Code duplicated, block: B:11:0x0072  */
    /* JADX WARN: Code duplicated, block: B:13:0x0076  */
    /* JADX WARN: Code duplicated, block: B:14:0x007c  */
    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:18:0x0098  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x0114  */
    public p(Context context) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        boolean z;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar2;
        boolean z2;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar2;
        String str;
        String str2;
        String str3;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3;
        boolean z3;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar3;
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
        boolean z4 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z4) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z4 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences, string);
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar = null;
                } else {
                    z = false;
                    aVar = null;
                    gVar = null;
                }
            }
            z = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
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
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
            sharedPreferences = gVar;
        }
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.s = sharedPreferences;
        List<Class<?>> list = com.onetrust.otpublishers.headless.Internal.d.a;
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z5 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z5) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z5 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string2 = sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string2);
                aVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences2, string2);
                gVar2 = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    aVar2 = null;
                } else {
                    z2 = false;
                    aVar2 = null;
                    gVar2 = null;
                }
            }
            z2 = true;
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar2.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar2 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                aVar2 = null;
                z2 = true;
            } else {
                z2 = false;
                aVar2 = null;
                gVar2 = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences2 = aVar2;
        } else if (z2) {
            sharedPreferences2 = gVar2;
        }
        String string3 = sharedPreferences2.getString("OTT_REGION_CODE", null);
        String string4 = sharedPreferences2.getString("OTT_COUNTRY_CODE", null);
        String string5 = sharedPreferences2.getString("OTT_CREATE_CONSENT_PROFILE_STRING", null);
        String string6 = sharedPreferences2.getString("OTT_PROFILE_SYNC_PROFILE_STRING", null);
        String string7 = sharedPreferences2.getString("OTT_DATA_SUBJECT_IDENTIFIER", null);
        String string8 = sharedPreferences2.getString("OTT_IDENTIFIER_TYPE", null);
        String string9 = sharedPreferences2.getString("OTT_PROFILE_SYNC_PROFILE_AUTH", null);
        String string10 = sharedPreferences2.getString("OTT_PROFILE_TENANT_ID", null);
        String string11 = sharedPreferences2.getString("OTT_PROFILE_SYNC_GROUP_ID", null);
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        oTProfileSyncParamsBuilderNewInstance = string6 != null ? oTProfileSyncParamsBuilderNewInstance.setSyncProfile(string6) : oTProfileSyncParamsBuilderNewInstance;
        oTProfileSyncParamsBuilderNewInstance = string7 != null ? oTProfileSyncParamsBuilderNewInstance.setIdentifier(string7) : oTProfileSyncParamsBuilderNewInstance;
        oTProfileSyncParamsBuilderNewInstance = string8 != null ? oTProfileSyncParamsBuilderNewInstance.setIdentifierType(string8) : oTProfileSyncParamsBuilderNewInstance;
        oTProfileSyncParamsBuilderNewInstance = string9 != null ? oTProfileSyncParamsBuilderNewInstance.setSyncProfileAuth(string9) : oTProfileSyncParamsBuilderNewInstance;
        oTProfileSyncParamsBuilderNewInstance = string10 != null ? oTProfileSyncParamsBuilderNewInstance.setTenantId(string10) : oTProfileSyncParamsBuilderNewInstance;
        OTSdkParams.SdkParamsBuilder profileSyncParams = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams((string11 != null ? oTProfileSyncParamsBuilderNewInstance.setSyncGroupId(string11) : oTProfileSyncParamsBuilderNewInstance).build());
        profileSyncParams = string5 != null ? profileSyncParams.shouldCreateProfile(string5) : profileSyncParams;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar3 = null;
        String string12 = sharedPreferences2.getString("OTT_SDK_API_VERSION", null);
        profileSyncParams = string12 != null ? profileSyncParams.setAPIVersion(string12) : profileSyncParams;
        profileSyncParams = string3 != null ? profileSyncParams.setOTRegionCode(string3) : profileSyncParams;
        OTSdkParams oTSdkParamsBuild = (string4 != null ? profileSyncParams.setOTCountryCode(string4) : profileSyncParams).build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "getSDKParams(...)");
        String string13 = sharedPreferences.getString("OTT_BLOBLOCATION", "");
        Intrinsics.checkNotNull(string13);
        this.b = string13;
        String string14 = sharedPreferences.getString("OTT_DOMAIN", "");
        Intrinsics.checkNotNull(string14);
        this.c = string14;
        String string15 = sharedPreferences.getString("OTT_LANG_CODE", "");
        Intrinsics.checkNotNull(string15);
        this.d = string15;
        this.g = com.onetrust.otpublishers.headless.cmp.h.j(context) ? "ctv" : Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE;
        String string16 = context.getString(R$string.ot_sdk_version_name);
        String oTSdkAPIVersion = oTSdkParamsBuild.getOTSdkAPIVersion();
        if (com.onetrust.otpublishers.headless.Internal.d.a(oTSdkAPIVersion) || string16.equals(oTSdkAPIVersion)) {
            com.onetrust.otpublishers.headless.Internal.Helper.b.a("SDK api version not overridden, using SDK version = ", 4, string16, "NetworkRequestHandler");
        } else {
            OTLogger.a("OneTrust", 5, "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            string16 = oTSdkAPIVersion;
        }
        Intrinsics.checkNotNullExpressionValue(string16, "getSDKVersion(...)");
        this.h = string16;
        String oTCountryCode = oTSdkParamsBuild.getOTCountryCode();
        if (oTCountryCode != null) {
            oTCountryCode = oTCountryCode.length() <= 0 ? null : oTCountryCode;
            if (oTCountryCode != null) {
                this.e = oTCountryCode;
            }
        }
        String oTRegionCode = oTSdkParamsBuild.getOTRegionCode();
        if (oTRegionCode != null) {
            oTRegionCode = oTRegionCode.length() <= 0 ? null : oTRegionCode;
            if (oTRegionCode != null) {
                this.f = oTRegionCode;
            }
        }
        String string17 = sharedPreferences.getString("OT_CMP_OT_CONSENT_STR", "");
        if (string17 != null && string17.length() != 0) {
            this.i = string17;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string18 = sharedPreferences.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, "");
        string18 = (string18 == null || string18.length() == 0) ? sharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "") : string18;
        if (string18 != null && string18.length() != 0) {
            this.j = string18;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string19 = sharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, "");
        if (string19 != null && string19.length() != 0) {
            this.k = string19;
        }
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string20 = sharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
        if (string20 != null && string20.length() != 0) {
            this.l = string20;
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParamsBuild.getOtProfileSyncParams();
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
        String uCPurposeFlowEnabled = oTSdkParamsBuild.getUCPurposeFlowEnabled();
        this.q = (uCPurposeFlowEnabled == null || uCPurposeFlowEnabled.length() <= 0) ? false : Boolean.parseBoolean(oTSdkParamsBuild.getUCPurposeFlowEnabled());
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z6 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z6) {
            if (z6) {
                str3 = ".OT_CMP_DEFAULT_USER";
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str3, 0);
                str2 = "OTT_DEFAULT_USER";
            } else {
                str3 = ".OT_CMP_DEFAULT_USER";
                str2 = "OTT_DEFAULT_USER";
                eVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str2, 0);
            }
            str = "OT_ENABLE_MULTI_PROFILE";
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar3.b(), str)) {
                String string21 = sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string21);
                aVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences3, string21);
            }
            z3 = true;
            if (!com.onetrust.otpublishers.headless.cmp.h.a && z3) {
                sharedPreferences3 = aVar3;
            } else if (z3) {
                sharedPreferences3 = gVar3;
            }
            this.r = sharedPreferences3.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
        }
        str = "OT_ENABLE_MULTI_PROFILE";
        str2 = "OTT_DEFAULT_USER";
        str3 = ".OT_CMP_DEFAULT_USER";
        if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str3, 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, str2, 0)).b(), str)) {
            gVar3 = new com.onetrust.otpublishers.headless.Internal.Preferences.g(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar3 = null;
            z3 = true;
        } else {
            aVar3 = null;
            z3 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
            if (z3) {
                sharedPreferences3 = gVar3;
            }
        } else if (z3) {
            sharedPreferences3 = gVar3;
        }
        this.r = sharedPreferences3.getBoolean("OT_CMP_ADD_RENAME_HEADER", false);
    }

    public static final Response d(p pVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = pVar.a(request, true);
        builderA.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        OTLogger.a("OTCMP_DEBUG", "CONSENT API " + requestBuild.method() + " " + requestBuild.url());
        for (String str : requestBuild.headers().names()) {
            OTLogger.a("OTCMP_DEBUG", "Header: " + str + " = " + requestBuild.header(str));
        }
        return chain.proceed(requestBuild);
    }

    public final retrofit2.Response<String> b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "endPoint");
        Intrinsics.checkNotNullParameter(str2, "consentInputStr");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.p$$ExternalSyntheticLambda2
            public final Response intercept(Interceptor.Chain chain) {
                return p.d(this.f$0, chain);
            }
        });
        Call<String> callA = ((q) builderAddConverterFactory.client(builder.build()).build().create(q.class)).a(str, str2);
        if (callA != null) {
            return callA.execute();
        }
        return null;
    }

    public final JSONObject c(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.p$$ExternalSyntheticLambda3
            public final Response intercept(Interceptor.Chain chain) {
                return p.c(this.f$0, chain);
            }
        });
        q qVar = (q) builderAddConverterFactory.client(builder.build()).build().create(q.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.VendorData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        String strC = "";
        if (proxyDomainURLString == null || proxyDomainURLString.length() == 0) {
            strC = c(qVar.a(str), str, oTPublishersHeadlessSDK);
        } else {
            Call<String> callA = qVar.a(proxyDomainURLString);
            try {
                OTLogger.d("NetworkRequestHandler", str);
                retrofit2.Response responseExecute = callA != null ? callA.execute() : null;
                if (a(responseExecute)) {
                    strC = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                    OTLogger.a("OTCMP", "Vendor data fetch api success :  " + responseExecute);
                    OTLogger.d("NetworkRequestHandler", "VL response code = " + (responseExecute != null ? Integer.valueOf(responseExecute.code()) : null));
                    new com.onetrust.otpublishers.headless.cmp.b(this.a).b(strC, oTPublishersHeadlessSDK);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                    new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(3, this.a);
                } else {
                    strC = c(qVar.a(str), str, oTPublishersHeadlessSDK);
                }
                if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                    com.onetrust.otpublishers.headless.cmp.h.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
                }
            } catch (Exception e) {
                OTLogger.c("OTCMP", "Vendor data fetch api failed : " + e);
            }
        }
        JSONObject jSONObjectPut = jSONObject.put("VL", strC);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static final /* synthetic */ boolean a(p pVar, retrofit2.Response response) {
        pVar.getClass();
        return a(response);
    }

    public final void a() {
        String string = this.s.getString("OT_CMP_OT_CONSENT_STR", "");
        if (string != null && string.length() != 0) {
            this.i = string;
            int length = string.length();
            String str = this.i;
            if (length > 50) {
                str = StringsKt.take(str, 50) + "...";
            }
            OTLogger.a("OTCMP", "UCP: Refreshed OT consent string: " + str);
            return;
        }
        OTLogger.a("OTCMP", "UCP: No OT consent string found to refresh");
    }

    public final void a(String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "environment");
        final String strA = com.onetrust.otpublishers.headless.cmp.h.a(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String string2 = this.s.getString("OT_CMP_TEMPLATE_TYPE", "");
        if (z2) {
            this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        }
        String strA2 = com.onetrust.otpublishers.headless.cmp.h.a(str, z, this.a);
        this.s.edit().putString(string, strA2).apply();
        OTLogger.a("OTCMP", "callSaveConsentApi: " + strA2);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.LogConsent(new URL(strA)));
            if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
                Pair pairA = a(proxyDomainURLString, string, string2, true);
                objectRef.element = new OTNetworkRequestCallback() { // from class: com.onetrust.otpublishers.headless.cmp.api.p$$ExternalSyntheticLambda0
                    @Override // com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback
                    public final void onCompletion(boolean z3) throws JSONException {
                        p.a(this.f$0, strA, string, string2, z3);
                    }
                };
                ((WorkManager) pairA.getSecond()).getWorkInfoByIdLiveData(((OneTimeWorkRequest) pairA.getFirst()).getId()).observeForever(new a(new m(objectRef)));
                return;
            }
            a(strA, string, string2, false);
        } catch (MalformedURLException e) {
            OTLogger.c("NetworkRequestHandler", "Error while logging consent: " + e.getMessage());
        }
    }

    public final JSONObject b(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) throws JSONException {
        String strB;
        retrofit2.Response responseExecute;
        Response responseRaw;
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.p$$ExternalSyntheticLambda4
            public final Response intercept(Interceptor.Chain chain) {
                return p.b(this.f$0, chain);
            }
        });
        OTLogger.d("NetworkRequestHandler", str);
        q qVar = (q) builderAddConverterFactory.client(builder.build()).build().create(q.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.PreferenceCenterData(new URL(str)));
        JSONObject jSONObject = new JSONObject();
        if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
            Call<String> callA = qVar.a(proxyDomainURLString);
            strB = "";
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
                strB = String.valueOf(responseExecute != null ? (String) responseExecute.body() : null);
                OTLogger.a("OTCMP", "PC data fetch api success :  " + strB);
                new com.onetrust.otpublishers.headless.cmp.b(this.a).a(strB, oTPublishersHeadlessSDK);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(2, this.a);
            } else {
                strB = b(qVar.a(str), str, oTPublishersHeadlessSDK);
            }
            if (responseExecute != null && (responseRaw = responseExecute.raw()) != null) {
                com.onetrust.otpublishers.headless.cmp.h.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
            }
        } else {
            strB = b(qVar.a(str), str, oTPublishersHeadlessSDK);
        }
        JSONObject jSONObjectPut = jSONObject.put("PC", strB);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static final Response c(p pVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = pVar.a(request, false);
        builderA.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        return chain.proceed(requestBuild);
    }

    public final String c(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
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
            new com.onetrust.otpublishers.headless.cmp.b(this.a).b(strValueOf, oTPublishersHeadlessSDK);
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
            com.onetrust.otpublishers.headless.cmp.h.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 12);
        }
        return strValueOf;
    }

    public static final void a(p pVar, String str, String str2, String str3, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$url");
        Intrinsics.checkNotNullParameter(str2, "$uniqueKey");
        if (z) {
            return;
        }
        pVar.a(str, str2, str3, false);
    }

    public final void a(String str, String str2, com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVar, boolean z, OTCallback oTCallback) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strA = com.onetrust.otpublishers.headless.cmp.h.a(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call, callSaveConsentSynchronous");
        String strA2 = com.onetrust.otpublishers.headless.cmp.h.a(str, false, this.a);
        p pVar = new p(this.a);
        if (aVar != null) {
            try {
                pVar.i = aVar.a;
                pVar.j = aVar.b;
                pVar.k = aVar.c;
                pVar.l = aVar.d;
            } catch (MalformedURLException e) {
                OTLogger.c("callSaveConsentSynchronous", "Error while logging consent, callSaveConsentSynchronous: " + e.getMessage());
                if (oTCallback != null) {
                    oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, "Error while logging consent: " + e.getMessage(), ""));
                    return;
                }
                return;
            }
        }
        retrofit2.Response<String> responseB = pVar.b(strA, strA2);
        if (responseB != null && l.a(responseB.code())) {
            CharSequence charSequence = (CharSequence) responseB.body();
            if (charSequence != null && charSequence.length() != 0) {
                com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), "response.body()");
                String str3 = (String) responseB.body();
                if (str3 != null) {
                    new com.onetrust.otpublishers.headless.cmp.b(this.a).a(str3, z);
                    OTLogger.d("callSaveConsentSynchronous", "Consent logging succeeded, updated storage");
                }
            } else {
                OTLogger.c("callSaveConsentSynchronous", "Empty response body received");
            }
            OTLogger.d("callSaveConsentSynchronous", "Consent logging succeeded");
            if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 1, "Consent logged successfully", ""));
            }
        } else {
            int iCode = responseB != null ? responseB.code() : -1;
            OTLogger.c("callSaveConsentSynchronous", "Consent logging failed: HTTP " + iCode);
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, "Consent logging failed: HTTP " + iCode, ""));
            }
        }
        OTLogger.a("OTCMP", "callSaveConsentApi: " + strA2);
    }

    public static final Response b(p pVar, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(pVar, "this$0");
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = pVar.a(request, false);
        builderA.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        OTLogger.a("OTCMP_DEBUG", "PC API " + requestBuild.method() + " " + requestBuild.url());
        for (String str : requestBuild.headers().names()) {
            OTLogger.a("OTCMP_DEBUG", "Header: " + str + " = " + requestBuild.header(str));
        }
        return chain.proceed(requestBuild);
    }

    public final String b(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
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
            new com.onetrust.otpublishers.headless.cmp.b(this.a).a(strValueOf, oTPublishersHeadlessSDK);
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
            com.onetrust.otpublishers.headless.cmp.h.a(responseRaw.receivedResponseAtMillis(), responseRaw.sentRequestAtMillis(), 11);
        }
        return strValueOf;
    }

    public final void a(String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(str, "inputString");
        Intrinsics.checkNotNullParameter(str2, "environment");
        String strA = com.onetrust.otpublishers.headless.cmp.h.a(str2, "https://mobile-data.onetrust.io/cfw/cmp/v1/save-log-consent");
        OTLogger.d("NetworkRequestHandler", "Starting work manager call");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.s.edit().putBoolean("OT_CMP_SHOW_BANNER", false).apply();
        this.s.edit().putString(string, str).apply();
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
        this.s.edit().putString("OT_CMP_SDK_LAST_WORKER_PAYLOAD", JSONObjectInstrumentation.toString(jSONObject)).apply();
        WorkManager workManager = WorkManager.getInstance(this.a);
        Intrinsics.checkNotNullExpressionValue(workManager, "getInstance(...)");
        workManager.enqueue(oneTimeWorkRequestBuild);
        return new Pair(oneTimeWorkRequestBuild, workManager);
    }

    public final Request.Builder a(Request request, boolean z) {
        boolean z2 = z && new com.onetrust.otpublishers.headless.cmp.b(this.a).k();
        if (z2) {
            OTLogger.d("OTCMP", "Consent API call with offline data source. Excluding OT consent string, IAB, GPP, and GAC headers.");
        }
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
        if (this.i.length() > 0 && !z2) {
            builderHeader5.header("OT-Consent-String", StringsKt.trim(this.i).toString());
        }
        if (!this.q) {
            if (this.j.length() > 0 && !z2) {
                builderHeader5.header("OT-Tcf-Eu2v2-Consent-String", this.j);
            }
            if (this.k.length() > 0 && !z2) {
                builderHeader5.header("OT-GPP-String", this.k);
            }
            if (this.l.length() > 0 && !z2) {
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
        String strD = com.onetrust.otpublishers.headless.cmp.h.d(this.a);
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
        String str13 = this.e;
        String str14 = this.f;
        String str15 = z2 ? "[EXCLUDED]" : this.i;
        String str16 = z2 ? "[EXCLUDED]" : this.j;
        String str17 = z2 ? "[EXCLUDED]" : this.l;
        String str18 = z2 ? "[EXCLUDED]" : this.k;
        String str19 = this.o;
        StringBuilder sb = new StringBuilder();
        boolean z3 = z2;
        sb.append("API with headers : ");
        sb.append(str8);
        sb.append(", ");
        sb.append(str9);
        sb.append(", ");
        sb.append(str10);
        sb.append(", ");
        sb.append(str11);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str13);
        sb.append(", ");
        sb.append(str14);
        sb.append(", ");
        sb.append(str15);
        sb.append(", ");
        sb.append(str16);
        sb.append(", ");
        sb.append(str17);
        sb.append(", ");
        sb.append(str18);
        sb.append(", ");
        sb.append(str19);
        OTLogger.a("OTCMP", sb.toString());
        String str20 = z3 ? "[EXCLUDED]" : this.m;
        String str21 = z3 ? "[EXCLUDED]" : this.p;
        OTLogger.a("OTCMP", "profile headers: " + str20 + ", " + str21 + ", " + this.n);
        boolean z4 = this.r;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("profile headers rename flow set: ");
        sb2.append(z4);
        OTLogger.a("OTCMP", sb2.toString());
        if (z) {
            OTLogger.a("OTCMP", "Consent API - offline data flag: " + z3);
        }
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

    public final String a(String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String strA;
        retrofit2.Response responseExecute;
        Intrinsics.checkNotNullParameter(str, EventKeys.URL);
        Retrofit.Builder builderAddConverterFactory = new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create());
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.cmp.api.p$$ExternalSyntheticLambda1
            public final Response intercept(Interceptor.Chain chain) {
                return p.a(this.f$0, chain);
            }
        });
        q qVar = (q) builderAddConverterFactory.client(builder.build()).build().create(q.class);
        String proxyDomainURLString = OTCustomConfigurator.INSTANCE.getProxyDomainURLString(new OTProxyType.BannerData(new URL(str)));
        new JSONObject();
        if (proxyDomainURLString != null && proxyDomainURLString.length() != 0) {
            Call<String> callA = qVar.a(proxyDomainURLString);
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
                com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarA = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a();
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(1, this.a);
                String strA2 = a(strA);
                new com.onetrust.otpublishers.headless.cmp.b(this.a).a(strA, oTPublishersHeadlessSDK, strA2);
                new com.onetrust.otpublishers.headless.cmp.b(this.a).b();
                com.onetrust.otpublishers.headless.cmp.h.m(this.a);
                new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
                OTLogger.d("OTCMP", "Banner data fetch api success :  " + responseExecute);
                new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a(aVarA, strA2);
            } else {
                strA = a(qVar.a(str), str, oTPublishersHeadlessSDK);
                com.onetrust.otpublishers.headless.cmp.h.a(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
            }
        } else {
            strA = a(qVar.a(str), str, oTPublishersHeadlessSDK);
        }
        return strA.toString();
    }

    public static final Response a(p pVar, Interceptor.Chain chain) {
        Request request = chain.request();
        Intrinsics.checkNotNull(request);
        Request.Builder builderA = pVar.a(request, false);
        builderA.method(request.method(), request.body());
        Request requestBuild = OkHttp3Instrumentation.build(builderA);
        Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
        OTLogger.a("OTCMP_DEBUG", "Banner API " + requestBuild.method() + " " + requestBuild.url());
        for (String str : requestBuild.headers().names()) {
            OTLogger.a("OTCMP_DEBUG", "Header: " + str + " = " + requestBuild.header(str));
        }
        Response responseProceed = chain.proceed(requestBuild);
        Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
        return responseProceed;
    }

    public static String a(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("storageKeys");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("OT_LastConsentedDate") : null;
            return (strOptString == null || strOptString.length() == 0) ? "" : strOptString;
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Banner data timestamp fetch failed : " + e.getMessage());
            return "";
        }
    }

    public final String a(Call<String> call, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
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
            com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a aVarA = new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a();
            String strA = a(strValueOf2);
            new com.onetrust.otpublishers.headless.cmp.b(this.a).a(strValueOf2, oTPublishersHeadlessSDK, strA);
            new com.onetrust.otpublishers.headless.cmp.b(this.a).b();
            com.onetrust.otpublishers.headless.cmp.h.m(this.a);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(false);
            new com.onetrust.otpublishers.headless.cmp.preference.a(this.a).a(1, this.a);
            OTLogger.d("OTCMP", "Banner data fetch api success :  " + responseExecute);
            new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.b(this.a).a(aVarA, strA);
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
            int iC = com.onetrust.otpublishers.headless.cmp.h.c(this.a);
            if (5 <= iC && iC < 8 && !com.onetrust.otpublishers.headless.cmp.h.h(this.a)) {
                com.onetrust.otpublishers.headless.cmp.h.a(6, this.a);
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.f(this.a).d();
            new com.onetrust.otpublishers.headless.Internal.profile.c(this.a).a();
        }
        com.onetrust.otpublishers.headless.cmp.h.a(responseExecute.raw().receivedResponseAtMillis(), responseExecute.raw().sentRequestAtMillis(), 10);
        return strValueOf2;
    }

    public final void a(OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        Intrinsics.checkNotNullParameter("https://mobile-data.onetrust.io/cfw/cmp/v1/uc-purposes", "fetchUrl");
        Intrinsics.checkNotNullParameter(oTCallback, "ucpCallback");
        String string = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_SDK_LAST_WORKER_ID", null);
        boolean z = true ^ (string == null || string.length() == 0);
        OTLogger.a("OTCMP", "UCP: fetchUCPData called, hadPendingRequest: " + z + ", workerId: " + string);
        new com.onetrust.otpublishers.headless.cmp.api.a(this.a).a(this.a, (LifecycleOwner) null, new n(this, oTPublishersHeadlessSDK, z, oTCallback));
    }
}
