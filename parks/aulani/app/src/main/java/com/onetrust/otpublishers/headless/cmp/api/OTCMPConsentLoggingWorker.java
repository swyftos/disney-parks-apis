package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/api/OTCMPConsentLoggingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OTCMPConsentLoggingWorker extends Worker {
    public final Context a;

    public static final class a {
        public static void b(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) {
            eVar.b().edit().remove(str).apply();
            OTLogger.a("CPWorker", "payloadKeyId: " + str + ",data present in pref:" + eVar.b().contains(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTCMPConsentLoggingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
        this.a = context;
        OTLogger.a("CPWorker", 4, "Consent logging");
    }

    public static void a(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str, String str2) {
        if (StringsKt.equals(str, str2, true)) {
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_ID").apply();
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_PAYLOAD").apply();
        }
    }

    public final ListenableWorker.Result doWork() {
        String str;
        String str2;
        String inputData;
        String str3 = "OT_CMP_SDK_LAST_WORKER_ID";
        try {
            try {
                OTLogger.d("CPWorker", "do work");
                String string = getId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                str = "toString(...)";
                try {
                    inputData = getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    String string2 = inputData.getString("ot_cmp_consent_log_base_url");
                    String string3 = inputData.getString("ot_cmp_consent_log_end_point");
                    try {
                        String string4 = getInputData().getString("ot_cmp_payload_id");
                        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER");
                        String string5 = eVar.b().getString(string4, "");
                        str2 = ".OT_CMP_DEFAULT_USER";
                        try {
                            String string6 = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_ID", "");
                            str3 = "OT_CMP_SDK_LAST_WORKER_ID";
                            try {
                                OTLogger.a("CPWorker", "data present in pref with payloadKeyId :" + string4 + " data: " + string5);
                                try {
                                    if (!com.onetrust.otpublishers.headless.Internal.d.d(string2) && !com.onetrust.otpublishers.headless.Internal.d.d(string3)) {
                                        if (string3 == null || string5 == null) {
                                            OTLogger.c("CPWorker", "Required data is null: loggingEndPoint=" + string3 + ", consentPayload=" + string5);
                                            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
                                            Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
                                            return resultFailure;
                                        }
                                        Response<String> responseB = new o(this.a).b(string3, string5);
                                        OTLogger.d("CPWorker", "consentLoggingStatus = " + responseB);
                                        if (responseB == null) {
                                            OTLogger.d("CPWorker", " empty response");
                                            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
                                            Intrinsics.checkNotNullExpressionValue(resultRetry, "retry(...)");
                                            return resultRetry;
                                        }
                                        int iCode = responseB.code();
                                        boolean z = false;
                                        if (com.onetrust.otpublishers.headless.Internal.Network.b.a(iCode)) {
                                            com.onetrust.otpublishers.headless.cmp.constants.a.a(string4, "keyName of payload data is null");
                                            if (string4 != null) {
                                                a.b(eVar, string4);
                                            }
                                            if (com.onetrust.otpublishers.headless.Internal.d.d((String) responseB.body())) {
                                                OTLogger.c("OTCMP", "Save Consent Api failed : " + responseB.errorBody());
                                            } else {
                                                OTLogger.a("OTCMP", "Save Consent Api success : " + responseB.body());
                                                if (StringsKt.equals$default(inputData.getString("ot_cmp_template_type"), "UCP", false, 2, (Object) null)) {
                                                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), " consentLoggingResponse.body()");
                                                    String str4 = (String) responseB.body();
                                                    if (str4 != null) {
                                                        new com.onetrust.otpublishers.headless.cmp.a(this.a).c(str4);
                                                    }
                                                } else {
                                                    long j = eVar.b().getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
                                                    long j2 = inputData.getLong("ot_cmp_timestamp", 0L);
                                                    if (j <= j2) {
                                                        com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), "  consentLoggingResponse.body()");
                                                        String str5 = (String) responseB.body();
                                                        if (str5 != null) {
                                                            new com.onetrust.otpublishers.headless.cmp.a(this.a).b(str5);
                                                        }
                                                        z = true;
                                                    }
                                                    OTLogger.d("OTCMP", "isConsentDataSaved = " + z + " syncedTime = " + z + " workerTime = " + j2);
                                                }
                                            }
                                            a(eVar, string, string6);
                                            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                                            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
                                            return resultSuccess;
                                        }
                                        if (inputData.getBoolean("ot_cmp_consent_isProxy", false)) {
                                            OTLogger.d("CPWorker", "Proxy consent log? = " + responseB.body());
                                            a(eVar, string, string6);
                                            ListenableWorker.Result resultFailure2 = ListenableWorker.Result.failure();
                                            Intrinsics.checkNotNullExpressionValue(resultFailure2, "failure(...)");
                                            return resultFailure2;
                                        }
                                        if (com.onetrust.otpublishers.headless.Internal.Network.b.c(iCode)) {
                                            OTLogger.d("CPWorker", " consent log? = " + responseB.body());
                                            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
                                            Intrinsics.checkNotNullExpressionValue(resultRetry2, "retry(...)");
                                            return resultRetry2;
                                        }
                                        if (!com.onetrust.otpublishers.headless.Internal.Network.b.b(iCode)) {
                                            OTLogger.d("CPWorker", " consent log call returned unknown error " + responseB.body());
                                            ListenableWorker.Result resultRetry3 = ListenableWorker.Result.retry();
                                            Intrinsics.checkNotNullExpressionValue(resultRetry3, "retry(...)");
                                            return resultRetry3;
                                        }
                                        OTLogger.d("CPWorker", " consent log? = " + responseB.body());
                                        com.onetrust.otpublishers.headless.cmp.constants.a.a(string4, "keyName null on removePayloadData");
                                        if (string4 != null) {
                                            a.b(eVar, string4);
                                        }
                                        a(eVar, string, string6);
                                        ListenableWorker.Result resultFailure3 = ListenableWorker.Result.failure();
                                        Intrinsics.checkNotNullExpressionValue(resultFailure3, "failure(...)");
                                        return resultFailure3;
                                    }
                                    a(eVar, string, string6);
                                    ListenableWorker.Result resultFailure4 = ListenableWorker.Result.failure();
                                    Intrinsics.checkNotNullExpressionValue(resultFailure4, "failure(...)");
                                    return resultFailure4;
                                } catch (Exception unused) {
                                    String string7 = getId().toString();
                                    Intrinsics.checkNotNullExpressionValue(string7, str);
                                    String str6 = str2;
                                    a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str6), string7, new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str6).b().getString(str3, ""));
                                    ListenableWorker.Result resultFailure5 = ListenableWorker.Result.failure();
                                    Intrinsics.checkNotNullExpressionValue(resultFailure5, inputData);
                                    return resultFailure5;
                                }
                            } catch (Exception unused2) {
                                inputData = "failure(...)";
                                String string8 = getId().toString();
                                Intrinsics.checkNotNullExpressionValue(string8, str);
                                String str7 = str2;
                                a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str7), string8, new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str7).b().getString(str3, ""));
                                ListenableWorker.Result resultFailure6 = ListenableWorker.Result.failure();
                                Intrinsics.checkNotNullExpressionValue(resultFailure6, inputData);
                                return resultFailure6;
                            }
                        } catch (Exception unused3) {
                            str3 = "OT_CMP_SDK_LAST_WORKER_ID";
                        }
                    } catch (Exception unused4) {
                        str3 = "OT_CMP_SDK_LAST_WORKER_ID";
                        str2 = ".OT_CMP_DEFAULT_USER";
                    }
                } catch (Exception unused5) {
                    str2 = ".OT_CMP_DEFAULT_USER";
                    inputData = "failure(...)";
                    String string9 = getId().toString();
                    Intrinsics.checkNotNullExpressionValue(string9, str);
                    String str8 = str2;
                    a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str8), string9, new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, str8).b().getString(str3, ""));
                    ListenableWorker.Result resultFailure7 = ListenableWorker.Result.failure();
                    Intrinsics.checkNotNullExpressionValue(resultFailure7, inputData);
                    return resultFailure7;
                }
            } catch (IOException unused6) {
                ListenableWorker.Result resultRetry4 = ListenableWorker.Result.retry();
                Intrinsics.checkNotNullExpressionValue(resultRetry4, "retry(...)");
                return resultRetry4;
            }
        } catch (Exception unused7) {
            str = "toString(...)";
        }
    }
}
