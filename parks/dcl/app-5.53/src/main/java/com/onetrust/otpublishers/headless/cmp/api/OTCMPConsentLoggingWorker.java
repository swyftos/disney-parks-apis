package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/api/OTCMPConsentLoggingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OTCMPConsentLoggingWorker extends Worker {
    public final Context a;

    public static final class a {
        public static void b(String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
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

    public static void a(String str, String str2, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        if (StringsKt.equals(str, str2, true)) {
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_ID").apply();
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_PAYLOAD").apply();
        }
    }

    public final ListenableWorker.Result doWork() {
        try {
            try {
                OTLogger.d("CPWorker", "do work");
                String string = getId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Data inputData = getInputData();
                Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                String string2 = inputData.getString("ot_cmp_consent_log_base_url");
                String string3 = inputData.getString("ot_cmp_consent_log_end_point");
                String string4 = getInputData().getString("ot_cmp_payload_id");
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER");
                String string5 = eVar.b().getString(string4, "");
                String string6 = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_ID", "");
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append("data present in pref with payloadKeyId :");
                    sb.append(string4);
                    sb.append(" data: ");
                    sb.append(string5);
                    OTLogger.a("CPWorker", sb.toString());
                    if (!com.onetrust.otpublishers.headless.Internal.d.a(string2) && !com.onetrust.otpublishers.headless.Internal.d.a(string3)) {
                        if (string3 == null || string5 == null) {
                            OTLogger.c("CPWorker", "Required data is null: loggingEndPoint=" + string3 + ", consentPayload=" + string5);
                            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
                            Intrinsics.checkNotNullExpressionValue(resultFailure, "failure(...)");
                            return resultFailure;
                        }
                        Response<String> responseB = new p(this.a).b(string3, string5);
                        OTLogger.d("CPWorker", "consentLoggingStatus = " + responseB);
                        if (responseB == null) {
                            OTLogger.d("CPWorker", " empty response");
                            ListenableWorker.Result resultRetry = ListenableWorker.Result.retry();
                            Intrinsics.checkNotNullExpressionValue(resultRetry, "retry(...)");
                            return resultRetry;
                        }
                        int iCode = responseB.code();
                        boolean z = false;
                        if (l.a(iCode)) {
                            com.onetrust.otpublishers.headless.cmp.constants.a.a(string4, "keyName of payload data is null");
                            if (string4 != null) {
                                a.b(string4, eVar);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.a((String) responseB.body())) {
                                OTLogger.c("OTCMP", "Save Consent Api failed : " + responseB.errorBody());
                            } else {
                                OTLogger.a("OTCMP", "Save Consent Api success : " + responseB.body());
                                if (StringsKt.equals$default(inputData.getString("ot_cmp_template_type"), "UCP", false, 2, (Object) null)) {
                                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), " consentLoggingResponse.body()");
                                    String str = (String) responseB.body();
                                    if (str != null) {
                                        new com.onetrust.otpublishers.headless.cmp.b(this.a).a(str);
                                    }
                                } else {
                                    long j = eVar.b().getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
                                    long j2 = inputData.getLong("ot_cmp_timestamp", 0L);
                                    if (j <= j2) {
                                        com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), "  consentLoggingResponse.body()");
                                        String str2 = (String) responseB.body();
                                        if (str2 != null) {
                                            new com.onetrust.otpublishers.headless.cmp.b(this.a).a(str2, true);
                                        }
                                        z = true;
                                    }
                                    OTLogger.d("OTCMP", "isConsentDataSaved = " + z + " syncedTime = " + z + " workerTime = " + j2);
                                }
                            }
                            a(string, string6, eVar);
                            ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                            Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
                            return resultSuccess;
                        }
                        if (inputData.getBoolean("ot_cmp_consent_isProxy", false)) {
                            OTLogger.d("CPWorker", "Proxy consent log? = " + responseB.body());
                            a(string, string6, eVar);
                            ListenableWorker.Result resultFailure2 = ListenableWorker.Result.failure();
                            Intrinsics.checkNotNullExpressionValue(resultFailure2, "failure(...)");
                            return resultFailure2;
                        }
                        if (l.c(iCode)) {
                            OTLogger.d("CPWorker", " consent log? = " + responseB.body());
                            ListenableWorker.Result resultRetry2 = ListenableWorker.Result.retry();
                            Intrinsics.checkNotNullExpressionValue(resultRetry2, "retry(...)");
                            return resultRetry2;
                        }
                        if (!l.b(iCode)) {
                            OTLogger.d("CPWorker", " consent log call returned unknown error " + responseB.body());
                            ListenableWorker.Result resultRetry3 = ListenableWorker.Result.retry();
                            Intrinsics.checkNotNullExpressionValue(resultRetry3, "retry(...)");
                            return resultRetry3;
                        }
                        OTLogger.d("CPWorker", " consent log? = " + responseB.body());
                        com.onetrust.otpublishers.headless.cmp.constants.a.a(string4, "keyName null on removePayloadData");
                        if (string4 != null) {
                            a.b(string4, eVar);
                        }
                        a(string, string6, eVar);
                        ListenableWorker.Result resultFailure3 = ListenableWorker.Result.failure();
                        Intrinsics.checkNotNullExpressionValue(resultFailure3, "failure(...)");
                        return resultFailure3;
                    }
                    a(string, string6, eVar);
                    ListenableWorker.Result resultFailure4 = ListenableWorker.Result.failure();
                    Intrinsics.checkNotNullExpressionValue(resultFailure4, "failure(...)");
                    return resultFailure4;
                } catch (Exception unused) {
                    String string7 = getId().toString();
                    Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                    a(string7, new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_SDK_LAST_WORKER_ID", ""), new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER"));
                    ListenableWorker.Result resultFailure5 = ListenableWorker.Result.failure();
                    Intrinsics.checkNotNullExpressionValue(resultFailure5, "failure(...)");
                    return resultFailure5;
                }
            } catch (IOException unused2) {
                ListenableWorker.Result resultRetry4 = ListenableWorker.Result.retry();
                Intrinsics.checkNotNullExpressionValue(resultRetry4, "retry(...)");
                return resultRetry4;
            }
        } catch (Exception unused3) {
        }
    }
}
