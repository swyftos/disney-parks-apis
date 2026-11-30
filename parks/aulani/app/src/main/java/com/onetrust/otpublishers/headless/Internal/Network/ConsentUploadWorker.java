package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Helper.C0165o;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.h;
import java.io.IOException;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ConsentUploadWorker extends Worker {
    public final Context a;

    public ConsentUploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
        OTLogger.a("CPWorker", 4, "Consent logging");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145  */
    /* JADX WARN: Code duplicated, block: B:41:0x0149  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:45:0x0162  */
    public final ListenableWorker.Result doWork() {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        h hVar;
        SharedPreferences sharedPreferences;
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        String str2;
        Response responseExecute;
        int i;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        SharedPreferences sharedPreferences4;
        String str3;
        String str4 = "NetworkRequestHandler";
        OTLogger.a("CPWorker", 4, "do work");
        Data inputData = getInputData();
        String string = inputData.getString("ott_consent_log_base_url");
        String string2 = inputData.getString("ott_consent_log_end_point");
        String string3 = getInputData().getString("ott_payload_id");
        Context context = this.a;
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.g.a;
        boolean z2 = true;
        if (z) {
            if (C0158h.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string4 = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                str = string;
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string4);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string4);
                hVar = null;
            }
            if (!com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences5;
            }
            String string5 = sharedPreferences.getString(string3, "");
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = aVar;
            OTLogger.a("CPWorker", 3, ",data present in pref with payloadKeyId :" + string3 + " data: " + string5);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str) || com.onetrust.otpublishers.headless.Internal.d.d(string2)) {
                return ListenableWorker.Result.failure();
            }
            Context context2 = this.a;
            SharedPreferences sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
            if (z3) {
                if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string6 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string6);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string6);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.g.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            try {
                responseExecute = ((a) new Retrofit.Builder().baseUrl(str).addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(a.class)).a(string2, string5).execute();
                try {
                    str2 = str4;
                    try {
                        OTLogger.a(str2, 4, "response = " + ((String) responseExecute.body()));
                        OTLogger.a(str2, 4, "response code = " + responseExecute.code());
                        i = 4;
                    } catch (IOException e) {
                        e = e;
                        i = 4;
                        OTLogger.a(str2, 4, " network call response error out = " + e.getMessage());
                    }
                } catch (IOException e2) {
                    e = e2;
                    str2 = str4;
                }
            } catch (IOException e3) {
                e = e3;
                str2 = str4;
                responseExecute = null;
            }
            OTLogger.a("CPWorker", i, "consentLoggingStatus = " + responseExecute);
            if (responseExecute == null) {
                OTLogger.a("CPWorker", i, " empty response");
                return ListenableWorker.Result.retry();
            }
            int iCode = responseExecute.code();
            if (!b.a(iCode)) {
                if (inputData.getBoolean("ott_consent_isProxy", false)) {
                    OTLogger.a("CPWorker", 4, "Proxy consent log? = " + ((String) responseExecute.body()));
                    return ListenableWorker.Result.failure();
                }
                if (b.c(iCode)) {
                    OTLogger.a("CPWorker", 4, " consent log? = " + ((String) responseExecute.body()));
                    return ListenableWorker.Result.retry();
                }
                if (!b.b(iCode)) {
                    OTLogger.a("CPWorker", 4, " consent log call returned unknown error " + ((String) responseExecute.body()));
                    return ListenableWorker.Result.retry();
                }
                OTLogger.a("CPWorker", 4, " consent log? = " + ((String) responseExecute.body()));
                if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences2 = aVar2;
                } else {
                    sharedPreferences2 = z2 ? hVar : sharedPreferences5;
                }
                sharedPreferences2.edit().remove(string3).apply();
                StringBuilder sbAppend = new StringBuilder("payloadKeyId: ").append(string3).append(",data present in pref:");
                if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences5 = aVar2;
                } else if (z2) {
                    sharedPreferences5 = hVar;
                }
                OTLogger.a("CPWorker", 3, sbAppend.append(sharedPreferences5.contains(string3)).toString());
                return ListenableWorker.Result.failure();
            }
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences3 = aVar2;
            } else {
                sharedPreferences3 = z2 ? hVar : sharedPreferences5;
            }
            sharedPreferences3.edit().remove(string3).apply();
            StringBuilder sbAppend2 = new StringBuilder("payloadKeyId: ").append(string3).append(",data present in pref:");
            if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                sharedPreferences4 = aVar2;
            } else {
                sharedPreferences4 = z2 ? hVar : sharedPreferences5;
            }
            OTLogger.a("CPWorker", 3, sbAppend2.append(sharedPreferences4.contains(string3)).toString());
            String str5 = (String) responseExecute.body();
            if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                str3 = null;
            } else {
                try {
                    str3 = (String) new JSONObject(str5).get("receipt");
                } catch (JSONException e4) {
                    C0159i.a(e4, new StringBuilder("consent receipt json error. error msg = "), 6, "CPWorker");
                    str3 = null;
                }
            }
            OTLogger.a("CPWorker", 4, "consentReceiptValue = " + str3);
            if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
                if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
                    sharedPreferences5 = aVar2;
                } else if (z2) {
                    sharedPreferences5 = hVar;
                }
                C0165o.a(sharedPreferences5, "OTT_PROFILE_CONSENT_RECEIPT", str3);
            }
            return ListenableWorker.Result.success();
        }
        str4 = "NetworkRequestHandler";
        string2 = string2;
        str = string;
        if (C0158h.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.g.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            hVar = new h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar = null;
        } else {
            aVar = null;
            hVar = null;
            z2 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.g.a) {
            if (z2) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences5;
            }
        } else if (z2) {
            sharedPreferences = hVar;
        } else {
            sharedPreferences = sharedPreferences5;
        }
        String string7 = sharedPreferences.getString(string3, "");
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
        OTLogger.a("CPWorker", 3, ",data present in pref with payloadKeyId :" + string3 + " data: " + string7);
        if (com.onetrust.otpublishers.headless.Internal.d.d(str)) {
        }
        return ListenableWorker.Result.failure();
    }
}
