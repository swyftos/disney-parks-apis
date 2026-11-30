package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/api/OTCMPConsentLoggingWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
public final class OTCMPConsentLoggingWorker extends Worker {

    @NotNull
    public final Context a;

    public static final class a {
        public static void b(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str) {
            eVar.b().edit().remove(str).apply();
            OTLogger.c("CPWorker", "payloadKeyId: " + str + ",data present in pref:" + eVar.b().contains(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTCMPConsentLoggingWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
        this.a = context;
        OTLogger.a("CPWorker", 4, "Consent logging");
    }

    public static void b(com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, String str, String str2) {
        if (StringsKt.equals(str, str2, true)) {
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_ID").apply();
            eVar.b().edit().remove("OT_CMP_SDK_LAST_WORKER_PAYLOAD").apply();
        }
    }

    @NotNull
    public final z.a doWork() {
        try {
            try {
                OTLogger.h("CPWorker", "do work");
                String string = getId().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                androidx.work.f inputData = getInputData();
                Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                String strG = inputData.g("ot_cmp_consent_log_base_url");
                String strG2 = inputData.g("ot_cmp_consent_log_end_point");
                String strG3 = getInputData().g("ot_cmp_payload_id");
                com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER");
                String string2 = eVar.b().getString(strG3, "");
                String string3 = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_ID", "");
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append("data present in pref with payloadKeyId :");
                    sb.append(strG3);
                    sb.append(" data: ");
                    sb.append(string2);
                    OTLogger.c("CPWorker", sb.toString());
                    if (!com.onetrust.otpublishers.headless.Internal.d.v(strG) && !com.onetrust.otpublishers.headless.Internal.d.v(strG2)) {
                        if (strG2 == null || string2 == null) {
                            OTLogger.g("CPWorker", "Required data is null: loggingEndPoint=" + strG2 + ", consentPayload=" + string2);
                            z.a aVarA = z.a.a();
                            Intrinsics.checkNotNullExpressionValue(aVarA, "failure(...)");
                            return aVarA;
                        }
                        Response<String> responseS = new v(this.a).s(strG2, string2);
                        OTLogger.h("CPWorker", "consentLoggingStatus = " + responseS);
                        if (responseS == null) {
                            OTLogger.h("CPWorker", " empty response");
                            z.a aVarC = z.a.c();
                            Intrinsics.checkNotNullExpressionValue(aVarC, "retry(...)");
                            return aVarC;
                        }
                        int iCode = responseS.code();
                        boolean z = false;
                        if (com.onetrust.otpublishers.headless.Internal.Network.b.a(iCode)) {
                            com.onetrust.otpublishers.headless.cmp.constants.a.a(strG3, "keyName of payload data is null");
                            if (strG3 != null) {
                                a.b(eVar, strG3);
                            }
                            if (com.onetrust.otpublishers.headless.Internal.d.v((String) responseS.body())) {
                                OTLogger.g("OTCMP", "Save Consent Api failed : " + responseS.errorBody());
                            } else {
                                OTLogger.c("OTCMP", "Save Consent Api success : " + responseS.body());
                                if (StringsKt.equals$default(inputData.g("ot_cmp_template_type"), "UCP", false, 2, (Object) null)) {
                                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseS.body(), " consentLoggingResponse.body()");
                                    String str = (String) responseS.body();
                                    if (str != null) {
                                        new com.onetrust.otpublishers.headless.cmp.a(this.a).q(str);
                                    }
                                } else {
                                    long j = eVar.b().getLong("OT_CMP_SDK_LAST_SYNCED_TIME", 0L);
                                    long jF = inputData.f("ot_cmp_timestamp", 0L);
                                    if (j <= jF) {
                                        com.onetrust.otpublishers.headless.cmp.constants.a.a(responseS.body(), "  consentLoggingResponse.body()");
                                        String str2 = (String) responseS.body();
                                        if (str2 != null) {
                                            new com.onetrust.otpublishers.headless.cmp.a(this.a).l(str2);
                                        }
                                        z = true;
                                    }
                                    OTLogger.h("OTCMP", "isConsentDataSaved = " + z + " syncedTime = " + z + " workerTime = " + jF);
                                }
                            }
                            b(eVar, string, string3);
                            z.a aVarD = z.a.d();
                            Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
                            return aVarD;
                        }
                        if (inputData.c("ot_cmp_consent_isProxy", false)) {
                            OTLogger.h("CPWorker", "Proxy consent log? = " + responseS.body());
                            b(eVar, string, string3);
                            z.a aVarA2 = z.a.a();
                            Intrinsics.checkNotNullExpressionValue(aVarA2, "failure(...)");
                            return aVarA2;
                        }
                        if (com.onetrust.otpublishers.headless.Internal.Network.b.c(iCode)) {
                            OTLogger.h("CPWorker", " consent log? = " + responseS.body());
                            z.a aVarC2 = z.a.c();
                            Intrinsics.checkNotNullExpressionValue(aVarC2, "retry(...)");
                            return aVarC2;
                        }
                        if (!com.onetrust.otpublishers.headless.Internal.Network.b.b(iCode)) {
                            OTLogger.h("CPWorker", " consent log call returned unknown error " + responseS.body());
                            z.a aVarC3 = z.a.c();
                            Intrinsics.checkNotNullExpressionValue(aVarC3, "retry(...)");
                            return aVarC3;
                        }
                        OTLogger.h("CPWorker", " consent log? = " + responseS.body());
                        com.onetrust.otpublishers.headless.cmp.constants.a.a(strG3, "keyName null on removePayloadData");
                        if (strG3 != null) {
                            a.b(eVar, strG3);
                        }
                        b(eVar, string, string3);
                        z.a aVarA3 = z.a.a();
                        Intrinsics.checkNotNullExpressionValue(aVarA3, "failure(...)");
                        return aVarA3;
                    }
                    b(eVar, string, string3);
                    z.a aVarA4 = z.a.a();
                    Intrinsics.checkNotNullExpressionValue(aVarA4, "failure(...)");
                    return aVarA4;
                } catch (Exception unused) {
                    String string4 = getId().toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    b(new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER"), string4, new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a, ".OT_CMP_DEFAULT_USER").b().getString("OT_CMP_SDK_LAST_WORKER_ID", ""));
                    z.a aVarA5 = z.a.a();
                    Intrinsics.checkNotNullExpressionValue(aVarA5, "failure(...)");
                    return aVarA5;
                }
            } catch (Exception unused2) {
            }
        } catch (IOException unused3) {
            z.a aVarC4 = z.a.c();
            Intrinsics.checkNotNullExpressionValue(aVarC4, "retry(...)");
            return aVarC4;
        }
    }
}
