package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.onetrust.otpublishers.headless.Internal.Helper.a0;
import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Helper.h0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.io.IOException;
import okhttp3.OkHttpClient;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public class ConsentUploadWorker extends Worker {
    public final Context a;

    public ConsentUploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = context;
        OTLogger.a("CPWorker", 4, "Consent logging");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x0142  */
    /* JADX WARN: Code duplicated, block: B:42:0x0146  */
    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:46:0x015f  */
    public final z.a doWork() {
        String str;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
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
        androidx.work.f inputData = getInputData();
        String strG = inputData.g("ott_consent_log_base_url");
        String strG2 = inputData.g("ott_consent_log_end_point");
        String strG3 = getInputData().g("ott_payload_id");
        Context context = this.a;
        SharedPreferences sharedPreferences5 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
        boolean z = com.onetrust.otpublishers.headless.cmp.h.a;
        boolean z2 = true;
        if (z) {
            if (a0.a(Boolean.FALSE, (z ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", "");
                str = strG;
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(context, sharedPreferences5, string);
                hVar = null;
            }
            if (!com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences = aVar;
            } else if (z2) {
                sharedPreferences = hVar;
            } else {
                sharedPreferences = sharedPreferences5;
            }
            String string2 = sharedPreferences.getString(strG3, "");
            com.onetrust.otpublishers.headless.Internal.Preferences.a aVar2 = aVar;
            OTLogger.a("CPWorker", 3, ",data present in pref with payloadKeyId :" + strG3 + " data: " + string2);
            if (!com.onetrust.otpublishers.headless.Internal.d.v(str) || com.onetrust.otpublishers.headless.Internal.d.v(strG2)) {
                return z.a.a();
            }
            Context context2 = this.a;
            SharedPreferences sharedPreferences6 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference".concat("OTT_DEFAULT_USER"), 0);
            boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
            if (z3) {
                if (a0.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                    String string3 = sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", "");
                    OTLogger.a("OTCMP", 3, "activeprofileId = " + string3);
                    new com.onetrust.otpublishers.headless.Internal.Preferences.a(context2, sharedPreferences6, string3);
                } else {
                    if (com.onetrust.otpublishers.headless.cmp.h.a) {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                    } else {
                        eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                    }
                    if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                        new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                }
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2, "OTT_DEFAULT_USER", 0);
                }
                if (a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    new com.onetrust.otpublishers.headless.Internal.Preferences.h(context2, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
            }
            try {
                responseExecute = ((a) new Retrofit.Builder().baseUrl(str).addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(a.class)).a(strG2, string2).execute();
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
                return z.a.c();
            }
            int iCode = responseExecute.code();
            if (b.a(iCode)) {
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences3 = aVar2;
                } else {
                    sharedPreferences3 = z2 ? hVar : sharedPreferences5;
                }
                sharedPreferences3.edit().remove(strG3).apply();
                StringBuilder sb = new StringBuilder("payloadKeyId: ");
                sb.append(strG3);
                sb.append(",data present in pref:");
                if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                    sharedPreferences4 = aVar2;
                } else {
                    sharedPreferences4 = z2 ? hVar : sharedPreferences5;
                }
                sb.append(sharedPreferences4.contains(strG3));
                OTLogger.a("CPWorker", 3, sb.toString());
                String str5 = (String) responseExecute.body();
                if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                    str3 = null;
                } else {
                    try {
                        str3 = (String) new JSONObject(str5).get("receipt");
                    } catch (JSONException e4) {
                        b0.a(e4, new StringBuilder("consent receipt json error. error msg = "), 6, "CPWorker");
                        str3 = null;
                    }
                }
                OTLogger.a("CPWorker", 4, "consentReceiptValue = " + str3);
                if (!com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
                    if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                        sharedPreferences5 = aVar2;
                    } else if (z2) {
                        sharedPreferences5 = hVar;
                    }
                    h0.a(sharedPreferences5, "OTT_PROFILE_CONSENT_RECEIPT", str3);
                }
                return z.a.d();
            }
            if (inputData.c("ott_consent_isProxy", false)) {
                OTLogger.a("CPWorker", 4, "Proxy consent log? = " + ((String) responseExecute.body()));
                return z.a.a();
            }
            if (b.c(iCode)) {
                OTLogger.a("CPWorker", 4, " consent log? = " + ((String) responseExecute.body()));
                return z.a.c();
            }
            if (!b.b(iCode)) {
                OTLogger.a("CPWorker", 4, " consent log call returned unknown error " + ((String) responseExecute.body()));
                return z.a.c();
            }
            OTLogger.a("CPWorker", 4, " consent log? = " + ((String) responseExecute.body()));
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences2 = aVar2;
            } else {
                sharedPreferences2 = z2 ? hVar : sharedPreferences5;
            }
            sharedPreferences2.edit().remove(strG3).apply();
            StringBuilder sb2 = new StringBuilder("payloadKeyId: ");
            sb2.append(strG3);
            sb2.append(",data present in pref:");
            if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
                sharedPreferences5 = aVar2;
            } else if (z2) {
                sharedPreferences5 = hVar;
            }
            sb2.append(sharedPreferences5.contains(strG3));
            OTLogger.a("CPWorker", 3, sb2.toString());
            return z.a.a();
        }
        str4 = "NetworkRequestHandler";
        strG2 = strG2;
        str = strG;
        if (a0.a(Boolean.FALSE, (com.onetrust.otpublishers.headless.cmp.h.a ? new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
            hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(context, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
            aVar = null;
        } else {
            aVar = null;
            hVar = null;
            z2 = false;
        }
        if (!com.onetrust.otpublishers.headless.cmp.h.a) {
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
        String string4 = sharedPreferences.getString(strG3, "");
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar3 = aVar;
        OTLogger.a("CPWorker", 3, ",data present in pref with payloadKeyId :" + strG3 + " data: " + string4);
        if (com.onetrust.otpublishers.headless.Internal.d.v(str)) {
        }
        return z.a.a();
    }
}
