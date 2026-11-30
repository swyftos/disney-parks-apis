package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.io.IOException;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
public class ConsentUploadWorker extends Worker {
    public Context a;

    public ConsentUploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
        OTLogger.c("CPWorker", "Consent logging");
    }

    public static void a(String str, com.onetrust.otpublishers.headless.Internal.Preferences.d dVar) {
        dVar.a().edit().remove(str).apply();
        OTLogger.a(3, "CPWorker", "payloadKeyId: " + str + ",data present in pref:" + dVar.a().contains(str));
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        Response<String> responseExecute;
        OTLogger.a(4, "CPWorker", "do work");
        String string = getInputData().getString("ott_consent_log_base_url");
        String string2 = getInputData().getString("ott_consent_log_end_point");
        String string3 = getInputData().getString("ott_payload_id");
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER");
        String string4 = dVar.a().getString(string3, "");
        OTLogger.a(3, "CPWorker", ",data present in pref with payloadKeyId :" + string3 + " data: " + string4);
        if (com.onetrust.otpublishers.headless.Internal.b.c(string) || com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
            return ListenableWorker.Result.failure();
        }
        new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER");
        Call<String> callA = ((a) new Retrofit.Builder().baseUrl(string).addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(a.class)).a(string2, string4);
        String str = null;
        try {
            responseExecute = callA.execute();
            try {
                OTLogger.a(4, "NetworkRequestHandler", "response = " + responseExecute.body());
                OTLogger.a(4, "NetworkRequestHandler", "response code = " + responseExecute.code());
            } catch (IOException e) {
                e = e;
                OTLogger.a(4, "NetworkRequestHandler", " network call response error out = " + e.getMessage());
            }
        } catch (IOException e2) {
            e = e2;
            responseExecute = null;
        }
        OTLogger.a(4, "CPWorker", "consentLoggingStatus = " + responseExecute);
        if (responseExecute == null) {
            OTLogger.a(4, "CPWorker", " empty response");
            return ListenableWorker.Result.retry();
        }
        int iCode = responseExecute.code();
        if (iCode >= 200 && iCode < 300) {
            a(string3, dVar);
            String strBody = responseExecute.body();
            if (!com.onetrust.otpublishers.headless.Internal.b.c(strBody)) {
                try {
                    str = (String) new JSONObject(strBody).get("receipt");
                } catch (JSONException e3) {
                    OTLogger.a(6, "CPWorker", "consent receipt json error. error msg = " + e3.getMessage());
                }
            }
            OTLogger.a(4, "CPWorker", "consentReceiptValue = " + str);
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                dVar.a().edit().putString("OTT_PROFILE_CONSENT_RECEIPT", str).apply();
            }
            return ListenableWorker.Result.success();
        }
        if (iCode >= 500 && iCode < 600) {
            OTLogger.a(4, "CPWorker", " consent log? = " + responseExecute.body());
            return ListenableWorker.Result.retry();
        }
        if (iCode < 400 || iCode >= 500) {
            OTLogger.a(4, "CPWorker", " consent log call returned unknown error " + responseExecute.body());
            return ListenableWorker.Result.retry();
        }
        OTLogger.a(4, "CPWorker", " consent log? = " + responseExecute.body());
        a(string3, dVar);
        return ListenableWorker.Result.failure();
    }
}
