package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.onetrust.otpublishers.headless.Internal.Helper.m;
import com.onetrust.otpublishers.headless.Internal.Helper.q;
import com.onetrust.otpublishers.headless.Internal.Helper.u;
import com.onetrust.otpublishers.headless.Internal.Helper.x;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.f;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import com.onetrust.otpublishers.headless.R$string;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public class b {
    public final Context a;
    public String b;
    public com.onetrust.otpublishers.headless.Internal.Preferences.d c;
    public com.onetrust.otpublishers.headless.Internal.b d = new com.onetrust.otpublishers.headless.Internal.b();

    public class a implements Callback<String> {
        public final /* synthetic */ String a;
        public final /* synthetic */ OTCallback b;
        public final /* synthetic */ OTPublishersHeadlessSDK c;

        public a(String str, OTCallback oTCallback, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            this.a = str;
            this.b = oTCallback;
            this.c = oTPublishersHeadlessSDK;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Response response, String str, OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            OTLogger.a(4, "NetworkRequestHandler", "parsing appdata in BG thread");
            b.this.a((Response<String>) response, str, oTCallback, handler, oTPublishersHeadlessSDK, true);
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            new com.onetrust.otpublishers.headless.Internal.profile.d(b.this.a).a();
            OTLogger.a(6, "NetworkRequestHandler", " network call response error out = " + th.getMessage());
            b bVar = b.this;
            OTCallback oTCallback = this.b;
            bVar.getClass();
            if (oTCallback != null) {
                oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 3, bVar.a.getResources().getString(R$string.err_ott_callback_failure), ""));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, final Response<String> response) {
            OTResponse oTResponse;
            final String strBody = response.body();
            OTLogger.a(4, "NetworkRequestHandler", " OTT response? = " + strBody);
            if (response.raw() != null) {
                long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis() - response.raw().sentRequestAtMillis();
                OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for OT SDK setup data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jReceivedResponseAtMillis)), Long.valueOf(jReceivedResponseAtMillis % 1000)));
            }
            String str = this.a;
            String string = b.this.a.getResources().getString(R$string.warn_ot_failure);
            if (com.onetrust.otpublishers.headless.Internal.b.c(strBody)) {
                oTResponse = new OTResponse(OTResponseType.OT_ERROR, 2, string.replace("SDK_VERSION", str), "");
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(strBody);
                    if (jSONObject.has("culture") && jSONObject.has("domain") && jSONObject.has("profile")) {
                        oTResponse = null;
                    } else {
                        OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted");
                        oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "OneTrust", "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted" + e.toString());
                    oTResponse = new OTResponse(OTResponseType.OT_ERROR, 7, "SDK Initialization failed, Cannot parse the data received from Server because it is corrupted", "");
                }
            }
            if (oTResponse == null) {
                final Handler handler = new Handler(Looper.getMainLooper());
                final OTCallback oTCallback = this.b;
                final OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.c;
                new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(response, strBody, oTCallback, handler, oTPublishersHeadlessSDK);
                    }
                }).start();
                return;
            }
            new com.onetrust.otpublishers.headless.Internal.profile.d(b.this.a).a();
            OTCallback oTCallback2 = this.b;
            if (oTCallback2 != null) {
                oTCallback2.onFailure(oTResponse);
            }
        }
    }

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.Internal.Network.b$b, reason: collision with other inner class name */
    public class C0260b implements Callback<String> {
        public final /* synthetic */ OTCallback a;
        public final /* synthetic */ OTResponse b;

        public C0260b(OTCallback oTCallback, OTResponse oTResponse) {
            this.a = oTCallback;
            this.b = oTResponse;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(Response response, final OTCallback oTCallback, Handler handler, final OTResponse oTResponse) {
            OTLogger.a(4, "NetworkRequestHandler", "Parsing IAB data in BG thread.");
            Context context = b.this.a;
            new q(context).a(context, (String) response.body());
            if (oTCallback != null) {
                OTLogger.a(3, "NetworkRequestHandler", "Parsing IAB data complete, sending app callback.");
                new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a(b.this.a).a();
                new com.onetrust.otpublishers.headless.Internal.profile.d(b.this.a).a();
                handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$b$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        oTCallback.onSuccess(oTResponse);
                    }
                });
            }
        }

        @Override // retrofit2.Callback
        public void onFailure(Call<String> call, Throwable th) {
            OTLogger.a(6, "NetworkRequestHandler", " IAB Vendorlist Api Failed  :  " + th.getMessage());
            if (this.a != null) {
                new com.onetrust.otpublishers.headless.Internal.profile.d(b.this.a).a();
                this.a.onFailure(new OTResponse(OTResponseType.OT_ERROR, 102, " IAB Vendorlist Api Failed ", ""));
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<String> call, final Response<String> response) {
            OTLogger.a(4, "NetworkRequestHandler", " IAB Vendorlist Api Success : " + response.body());
            if (response.raw() != null) {
                long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis() - response.raw().sentRequestAtMillis();
                OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for IAB Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jReceivedResponseAtMillis)), Long.valueOf(jReceivedResponseAtMillis % 1000)));
            }
            final Handler handler = new Handler(Looper.getMainLooper());
            final OTCallback oTCallback = this.a;
            final OTResponse oTResponse = this.b;
            new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(response, oTCallback, handler, oTResponse);
                }
            }).start();
        }
    }

    public b(Context context) {
        this.a = context;
        this.c = new com.onetrust.otpublishers.headless.Internal.Preferences.d(context, "OTT_DEFAULT_USER");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0324  */
    /* JADX WARN: Code duplicated, block: B:114:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:22:0x00db  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:34:0x0105  */
    /* JADX WARN: Code duplicated, block: B:36:0x010a A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x011c A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0138 A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x016d A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x017b A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0196 A[Catch: JSONException -> 0x00fc, TRY_LEAVE, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01dd A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x021b A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0228  */
    /* JADX WARN: Code duplicated, block: B:59:0x022b  */
    /* JADX WARN: Code duplicated, block: B:60:0x022e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0238  */
    /* JADX WARN: Code duplicated, block: B:64:0x023b  */
    /* JADX WARN: Code duplicated, block: B:72:0x026a A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0275 A[Catch: JSONException -> 0x00fc, TRY_LEAVE, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x027f  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:90:0x02db A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x0301 A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0309 A[Catch: JSONException -> 0x00fc, TryCatch #5 {JSONException -> 0x00fc, blocks: (B:25:0x00e1, B:28:0x00f1, B:36:0x010a, B:38:0x011c, B:40:0x013e, B:42:0x016d, B:44:0x017b, B:45:0x0196, B:47:0x019e, B:39:0x0138, B:48:0x01a5, B:50:0x01dd, B:54:0x01ee, B:56:0x021b, B:61:0x0230, B:65:0x023c, B:73:0x026f, B:75:0x0275, B:78:0x0281, B:84:0x02b0, B:91:0x02e0, B:90:0x02db, B:89:0x02c3, B:92:0x02e9, B:96:0x02fd, B:100:0x030d, B:103:0x0326, B:97:0x0301, B:99:0x0309, B:72:0x026a, B:71:0x0252, B:68:0x024b, B:86:0x02bc), top: B:124:0x00e1, inners: #0, #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x011c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x017b, please report this as an issue */
    public void a(String str, String str2, String str3, int i) {
        f fVar;
        boolean z;
        boolean z2;
        boolean z3;
        SharedPreferences sharedPreferences;
        String str4;
        JSONObject jSONObject;
        f fVar2;
        String string;
        String str5;
        Context context;
        SharedPreferences sharedPreferences2;
        f fVar3;
        boolean z4;
        Context context2;
        SharedPreferences sharedPreferences3;
        boolean z5;
        SharedPreferences sharedPreferences4;
        String string2;
        SharedPreferences sharedPreferences5;
        String string3;
        JSONObject jSONObject2;
        String strD;
        String string4;
        com.onetrust.otpublishers.headless.Internal.Models.c cVar;
        String string5;
        String str6;
        String string6;
        JSONObject jSONObject3;
        boolean zG;
        String strB;
        SharedPreferences defaultSharedPreferences;
        String string7;
        String string8;
        OTLogger.a(4, "NetworkRequestHandler", "Starting workmanager call");
        String string9 = UUID.randomUUID().toString();
        Context context3 = this.a;
        SharedPreferences sharedPreferences6 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences7 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        f fVar4 = null;
        if (u.a(sharedPreferences7.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new f(context3, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
            z = true;
        } else {
            fVar = null;
            z = false;
        }
        try {
            if (i != 3) {
                if (b()) {
                    z2 = z;
                    z3 = false;
                } else {
                    z2 = z;
                    if (new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).v()) {
                        z3 = !new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").b();
                    }
                }
                StringBuilder sb = new StringBuilder();
                sharedPreferences = sharedPreferences6;
                sb.append("Consent logging, isAnonymous flag = ");
                sb.append(z3);
                OTLogger.a(4, "NetworkRequestHandler", sb.toString());
                jSONObject = new JSONObject(str3);
                fVar2 = fVar;
                string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string == null) {
                    string = "";
                }
                if (string.length() > 0) {
                    try {
                        str5 = string9;
                        try {
                            string8 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                            if (string8 == null) {
                                string8 = "";
                            }
                            jSONObject.put("identifier", string8);
                            jSONObject.put("isAnonymous", z3);
                        } catch (JSONException e) {
                            e = e;
                            str4 = str5;
                            OTLogger.a(4, "NetworkRequestHandler", "Consent logging new payload creation exception: " + e.getMessage());
                            WorkManager.getInstance(this.a).enqueue(new OneTimeWorkRequest.Builder(ConsentUploadWorker.class).setInputData(new Data.Builder().putString("ott_consent_log_base_url", str).putString("ott_consent_log_end_point", str2).putString("ott_payload_id", str4).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).build());
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        str5 = string9;
                        str4 = str5;
                        OTLogger.a(4, "NetworkRequestHandler", "Consent logging new payload creation exception: " + e.getMessage());
                        WorkManager.getInstance(this.a).enqueue(new OneTimeWorkRequest.Builder(ConsentUploadWorker.class).setInputData(new Data.Builder().putString("ott_consent_log_base_url", str).putString("ott_consent_log_end_point", str2).putString("ott_payload_id", str4).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).build());
                    }
                } else {
                    str5 = string9;
                }
                if (i == 1) {
                    zG = this.d.g(this.a);
                    strB = this.d.b(this.a);
                    if (zG) {
                        jSONObject.put("tcStringV2", strB);
                        OTLogger.a(4, "NetworkRequestHandler", "Consent logging for IAB template, setting tcStringV2 = " + strB);
                    } else {
                        OTLogger.a(3, "NetworkRequestHandler", "Consent logging for non IAB template, not setting tcStringV2.");
                    }
                    String strE = this.d.e(this.a);
                    jSONObject.put("syncGroup", strE);
                    OTLogger.a(4, "NetworkRequestHandler", "Consent logging, setting syncGroupID = " + strE);
                    defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
                    if (defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
                        string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
                        if (this.d.g(this.a)) {
                            jSONObject.put("gacString", string7);
                            OTLogger.a(4, "NetworkRequestHandler", "Consent logging, setting google additional consent = " + string7);
                        } else {
                            OTLogger.a(3, "NetworkRequestHandler", "Consent logging for non IAB template, not setting google additional consent.");
                        }
                    }
                    jSONObject.put("identifierType", a());
                }
                context = this.a;
                sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar3 = new f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z4 = true;
                } else {
                    fVar3 = null;
                    z4 = false;
                }
                if (z4) {
                    sharedPreferences2 = fVar3;
                }
                context2 = this.a;
                sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar4 = new f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z2) {
                    sharedPreferences4 = fVar2;
                } else {
                    sharedPreferences4 = sharedPreferences;
                }
                string2 = sharedPreferences4.getString("OT_DS_DATA_ELEMENT_OBJECT", "");
                if (z5) {
                    sharedPreferences5 = fVar4;
                } else {
                    sharedPreferences5 = sharedPreferences3;
                }
                string3 = sharedPreferences5.getString("OTT_CULTURE_DOMAIN_DATA", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                    jSONObject2 = new JSONObject();
                    if (jSONObject2.has("AdvancedAnalyticsCategory")) {
                        string4 = jSONObject2.getString("AdvancedAnalyticsCategory");
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                            OTLogger.a(3, "InteractionHandler", "advanceAnalyticsCategory set by admin = " + string4);
                            cVar = new com.onetrust.otpublishers.headless.Internal.Models.c(this.a);
                            string5 = sharedPreferences2.getString("INTERACTION_TYPE", "");
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                                string5 = OTConsentInteractionType.BANNER_CLOSE;
                            }
                            str6 = string5;
                            if (z5) {
                                sharedPreferences3 = fVar4;
                            }
                            string6 = sharedPreferences3.getString("OTT_DOMAIN_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                jSONObject3 = new JSONObject();
                                cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                            } else {
                                jSONObject3 = new JSONObject(string6);
                                cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                            }
                        }
                    }
                    strD = this.d.d(this.a);
                    if ("TEST".equalsIgnoreCase(strD)) {
                        jSONObject.put("test", true);
                    } else if ("PRODUCTION".equalsIgnoreCase(strD)) {
                        jSONObject.put("test", false);
                    }
                    OTLogger.a(4, "NetworkRequestHandler", "new payload object: " + jSONObject);
                    if (z2) {
                        sharedPreferences = fVar2;
                    }
                    str4 = str5;
                    sharedPreferences.edit().putString(str4, String.valueOf(jSONObject)).apply();
                } else {
                    try {
                        jSONObject2 = new JSONObject(string3);
                    } catch (JSONException e3) {
                        OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e3.getMessage());
                        jSONObject2 = new JSONObject();
                    }
                    if (jSONObject2.has("AdvancedAnalyticsCategory")) {
                        string4 = jSONObject2.getString("AdvancedAnalyticsCategory");
                        if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                            OTLogger.a(3, "InteractionHandler", "advanceAnalyticsCategory set by admin = " + string4);
                            cVar = new com.onetrust.otpublishers.headless.Internal.Models.c(this.a);
                            string5 = sharedPreferences2.getString("INTERACTION_TYPE", "");
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                                string5 = OTConsentInteractionType.BANNER_CLOSE;
                            }
                            str6 = string5;
                            if (z5) {
                                sharedPreferences3 = fVar4;
                            }
                            string6 = sharedPreferences3.getString("OTT_DOMAIN_DATA", "");
                            if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                                try {
                                    jSONObject3 = new JSONObject(string6);
                                } catch (JSONException e4) {
                                    OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e4.getMessage());
                                    jSONObject3 = new JSONObject();
                                }
                                cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                            } else {
                                jSONObject3 = new JSONObject();
                                cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                            }
                        }
                    }
                    strD = this.d.d(this.a);
                    if ("TEST".equalsIgnoreCase(strD)) {
                        jSONObject.put("test", true);
                    } else if ("PRODUCTION".equalsIgnoreCase(strD)) {
                        jSONObject.put("test", false);
                    }
                    OTLogger.a(4, "NetworkRequestHandler", "new payload object: " + jSONObject);
                    if (z2) {
                        sharedPreferences = fVar2;
                    }
                    str4 = str5;
                    try {
                        sharedPreferences.edit().putString(str4, String.valueOf(jSONObject)).apply();
                    } catch (JSONException e5) {
                        e = e5;
                        OTLogger.a(4, "NetworkRequestHandler", "Consent logging new payload creation exception: " + e.getMessage());
                    }
                }
                WorkManager.getInstance(this.a).enqueue(new OneTimeWorkRequest.Builder(ConsentUploadWorker.class).setInputData(new Data.Builder().putString("ott_consent_log_base_url", str).putString("ott_consent_log_end_point", str2).putString("ott_payload_id", str4).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).build());
            }
            z2 = z;
            jSONObject = new JSONObject(str3);
            fVar2 = fVar;
            string = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
            if (string == null) {
                string = "";
            }
            if (string.length() > 0) {
                str5 = string9;
                string8 = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
                if (string8 == null) {
                    string8 = "";
                }
                jSONObject.put("identifier", string8);
                jSONObject.put("isAnonymous", z3);
            } else {
                str5 = string9;
            }
            if (i == 1) {
                zG = this.d.g(this.a);
                strB = this.d.b(this.a);
                if (zG) {
                    jSONObject.put("tcStringV2", strB);
                    OTLogger.a(4, "NetworkRequestHandler", "Consent logging for IAB template, setting tcStringV2 = " + strB);
                } else {
                    OTLogger.a(3, "NetworkRequestHandler", "Consent logging for non IAB template, not setting tcStringV2.");
                }
                String strE2 = this.d.e(this.a);
                jSONObject.put("syncGroup", strE2);
                OTLogger.a(4, "NetworkRequestHandler", "Consent logging, setting syncGroupID = " + strE2);
                defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
                if (defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT)) {
                    string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, "");
                    if (this.d.g(this.a)) {
                        jSONObject.put("gacString", string7);
                        OTLogger.a(4, "NetworkRequestHandler", "Consent logging, setting google additional consent = " + string7);
                    } else {
                        OTLogger.a(3, "NetworkRequestHandler", "Consent logging for non IAB template, not setting google additional consent.");
                    }
                }
                jSONObject.put("identifierType", a());
            }
            context = this.a;
            sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar3 = new f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z4 = true;
            } else {
                fVar3 = null;
                z4 = false;
            }
            if (z4) {
                sharedPreferences2 = fVar3;
            }
            context2 = this.a;
            sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar4 = new f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                sharedPreferences4 = fVar2;
            } else {
                sharedPreferences4 = sharedPreferences;
            }
            string2 = sharedPreferences4.getString("OT_DS_DATA_ELEMENT_OBJECT", "");
            if (z5) {
                sharedPreferences5 = fVar4;
            } else {
                sharedPreferences5 = sharedPreferences3;
            }
            string3 = sharedPreferences5.getString("OTT_CULTURE_DOMAIN_DATA", "");
            if (com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                jSONObject2 = new JSONObject(string3);
                if (jSONObject2.has("AdvancedAnalyticsCategory")) {
                    string4 = jSONObject2.getString("AdvancedAnalyticsCategory");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                        OTLogger.a(3, "InteractionHandler", "advanceAnalyticsCategory set by admin = " + string4);
                        cVar = new com.onetrust.otpublishers.headless.Internal.Models.c(this.a);
                        string5 = sharedPreferences2.getString("INTERACTION_TYPE", "");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                            string5 = OTConsentInteractionType.BANNER_CLOSE;
                        }
                        str6 = string5;
                        if (z5) {
                            sharedPreferences3 = fVar4;
                        }
                        string6 = sharedPreferences3.getString("OTT_DOMAIN_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                            jSONObject3 = new JSONObject(string6);
                            cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                        } else {
                            jSONObject3 = new JSONObject();
                            cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                        }
                    }
                }
                strD = this.d.d(this.a);
                if ("TEST".equalsIgnoreCase(strD)) {
                    jSONObject.put("test", true);
                } else if ("PRODUCTION".equalsIgnoreCase(strD)) {
                    jSONObject.put("test", false);
                }
                OTLogger.a(4, "NetworkRequestHandler", "new payload object: " + jSONObject);
                if (z2) {
                    sharedPreferences = fVar2;
                }
                str4 = str5;
                sharedPreferences.edit().putString(str4, String.valueOf(jSONObject)).apply();
            } else {
                jSONObject2 = new JSONObject();
                if (jSONObject2.has("AdvancedAnalyticsCategory")) {
                    string4 = jSONObject2.getString("AdvancedAnalyticsCategory");
                    if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                        OTLogger.a(3, "InteractionHandler", "advanceAnalyticsCategory set by admin = " + string4);
                        cVar = new com.onetrust.otpublishers.headless.Internal.Models.c(this.a);
                        string5 = sharedPreferences2.getString("INTERACTION_TYPE", "");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string5)) {
                            string5 = OTConsentInteractionType.BANNER_CLOSE;
                        }
                        str6 = string5;
                        if (z5) {
                            sharedPreferences3 = fVar4;
                        }
                        string6 = sharedPreferences3.getString("OTT_DOMAIN_DATA", "");
                        if (com.onetrust.otpublishers.headless.Internal.b.c(string6)) {
                            jSONObject3 = new JSONObject(string6);
                            cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                        } else {
                            jSONObject3 = new JSONObject();
                            cVar.a(jSONObject, str6, jSONObject3.optString("countryCode"), string2);
                        }
                    }
                }
                strD = this.d.d(this.a);
                if ("TEST".equalsIgnoreCase(strD)) {
                    jSONObject.put("test", true);
                } else if ("PRODUCTION".equalsIgnoreCase(strD)) {
                    jSONObject.put("test", false);
                }
                OTLogger.a(4, "NetworkRequestHandler", "new payload object: " + jSONObject);
                if (z2) {
                    sharedPreferences = fVar2;
                }
                str4 = str5;
                sharedPreferences.edit().putString(str4, String.valueOf(jSONObject)).apply();
            }
        } catch (JSONException e6) {
            e = e6;
            str4 = string9;
        }
        z3 = true;
        StringBuilder sb2 = new StringBuilder();
        sharedPreferences = sharedPreferences6;
        sb2.append("Consent logging, isAnonymous flag = ");
        sb2.append(z3);
        OTLogger.a(4, "NetworkRequestHandler", sb2.toString());
        WorkManager.getInstance(this.a).enqueue(new OneTimeWorkRequest.Builder(ConsentUploadWorker.class).setInputData(new Data.Builder().putString("ott_consent_log_base_url", str).putString("ott_consent_log_end_point", str2).putString("ott_payload_id", str4).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).build());
    }

    public final void a(final String str, final String str2, final String str3, final OTSdkParams oTSdkParams, OkHttpClient.Builder builder, final String str4) {
        builder.addInterceptor(new Interceptor() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$$ExternalSyntheticLambda1
            @Override // okhttp3.Interceptor
            public final okhttp3.Response intercept(Interceptor.Chain chain) {
                return this.f$0.a(str, str2, str3, str4, oTSdkParams, chain);
            }
        });
    }

    public final boolean b() {
        OTProfileSyncParams otProfileSyncParams = com.onetrust.otpublishers.headless.Internal.b.c(this.a).getOtProfileSyncParams();
        return (otProfileSyncParams == null || com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getSyncProfile()) || !Boolean.parseBoolean(otProfileSyncParams.getSyncProfile()) || com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getSyncProfileAuth()) || !new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER").b()) ? false : true;
    }

    public void a(String str, OTCallback oTCallback, OTResponse oTResponse) {
        OTLogger.a(3, "NetworkRequestHandler", "IAB Vendor list Api called ");
        ((com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://geolocation.1trust.app/").addConverterFactory(ScalarsConverterFactory.create()).client(new OkHttpClient.Builder().build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class)).a(str).enqueue(new C0260b(oTCallback, oTResponse));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    public String a() {
        String string;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        com.onetrust.otpublishers.headless.Internal.Preferences.d dVar = new com.onetrust.otpublishers.headless.Internal.Preferences.d(this.a, "OTT_DEFAULT_USER");
        try {
            try {
                String string2 = dVar.a().getString("OT_PROFILE_DATA", "");
                jSONObject2 = !com.onetrust.otpublishers.headless.Internal.b.c(string2) ? new JSONObject(string2) : new JSONObject();
            } catch (JSONException e) {
                OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e.getMessage());
            }
            if (jSONObject2.has("fetch")) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("fetch");
                if (jSONObject3.has("identifierType")) {
                    string = jSONObject3.getString("identifierType");
                } else {
                    string = "";
                }
            } else {
                string = "";
            }
        } catch (JSONException e2) {
            OTLogger.a(5, "OneTrust", "Could not load profile data while figuring the identifier type, err: " + e2.getMessage());
        }
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            String string3 = dVar.a().getString("OT_CONSENT_INTEGRATION_DATA", "");
            try {
                jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string3) ? new JSONObject(string3) : null;
            } catch (JSONException e3) {
                OTLogger.a(6, "OneTrust", "error while returning consent integration data, err: " + e3.getMessage());
            }
            String strOptString = com.onetrust.otpublishers.headless.Internal.a.a(jSONObject) ? "" : jSONObject.optString("DefaultIdentifier");
            if (b() || new com.onetrust.otpublishers.headless.Internal.Preferences.e(this.a).v()) {
                String identifierType = com.onetrust.otpublishers.headless.Internal.b.c(this.a).getOtProfileSyncParams().getIdentifierType();
                if (!com.onetrust.otpublishers.headless.Internal.b.c(identifierType)) {
                    return identifierType;
                }
            }
            string = strOptString;
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public okhttp3.Response a(String str, String str2, String str3, String str4, OTSdkParams oTSdkParams, Interceptor.Chain chain) {
        Request.Builder builderHeader;
        String str5;
        Request request = chain.request();
        Request.Builder builderHeader2 = request.newBuilder().header("location", str).header("application", str2).header("lang", str3).header("sdkVersion", str4);
        String string = this.c.a().contains("OT_SDK_API_FETCH_TIMESTAMP") ? this.c.a().getString("OT_SDK_API_FETCH_TIMESTAMP", null) : null;
        OTLogger.a(3, "NetworkRequestHandler", "Last launch timestamp : " + string);
        if (!com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            builderHeader2 = builderHeader2.header("x-onetrust-lastlaunch", string);
            OTLogger.a(3, "NetworkRequestHandler", "Added Last launch timestamp to header");
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(oTSdkParams.getOTRegionCode())) {
            builderHeader2 = builderHeader2.header("OT-Region-Code", oTSdkParams.getOTRegionCode());
        }
        if (!com.onetrust.otpublishers.headless.Internal.b.c(oTSdkParams.getOTCountryCode())) {
            builderHeader2 = builderHeader2.header("OT-Country-Code", oTSdkParams.getOTCountryCode());
        }
        OTProfileSyncParams otProfileSyncParams = oTSdkParams.getOtProfileSyncParams();
        if (otProfileSyncParams != null && !com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getSyncProfile()) && Boolean.parseBoolean(otProfileSyncParams.getSyncProfile())) {
            builderHeader = builderHeader2.header("fetchType", "APP_DATA_AND_SYNC_PROFILE");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getIdentifier())) {
                builderHeader = builderHeader.header("identifier", otProfileSyncParams.getIdentifier());
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getSyncProfileAuth())) {
                builderHeader = builderHeader.header("syncProfileAuth", otProfileSyncParams.getSyncProfileAuth());
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getTenantId())) {
                builderHeader = builderHeader.header("tenantId", otProfileSyncParams.getTenantId());
            }
            if (!com.onetrust.otpublishers.headless.Internal.b.c(otProfileSyncParams.getSyncGroupId())) {
                builderHeader = builderHeader.header("syncGroupId", otProfileSyncParams.getSyncGroupId());
            }
            String string2 = this.c.a().getString("OT_ProfileSyncETag", null);
            if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                str5 = "Empty ETag.";
            } else {
                builderHeader = builderHeader.header("profileSyncETag", string2);
                str5 = "ETag set to Header = " + string2;
            }
            OTLogger.a(3, "NetworkRequestHandler", str5);
        } else {
            OTLogger.a(4, "NetworkRequestHandler", "OT Profile Sync params not set, sending syncProfile false.");
            builderHeader = builderHeader2.header("fetchType", "APP_DATA_ONLY");
        }
        builderHeader.method(request.method(), request.body());
        return chain.proceed(OkHttp3Instrumentation.build(builderHeader));
    }

    public void a(String str, String str2, String str3, OTCallback oTCallback, String str4, String str5, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        String string;
        String str6;
        OTSdkParams oTSdkParamsC = com.onetrust.otpublishers.headless.Internal.b.c(this.a);
        if (com.onetrust.otpublishers.headless.Internal.b.c(str5)) {
            StringBuilder sb = new StringBuilder();
            sb.append("https://mobile-data.");
            if (str4 == null) {
                str4 = "";
            }
            String str7 = "onetrust.io";
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str4)) {
                String strTrim = str4.trim();
                if (!com.onetrust.otpublishers.headless.Internal.b.c(strTrim)) {
                    str7 = "qa".equals(strTrim) ? "1trust.app" : "onetrust.io";
                    if ("dev".equals(strTrim)) {
                        str7 = "onetrust.dev";
                    }
                }
            }
            sb.append(str7);
            sb.append("/bannersdk/v2/applicationdata");
            string = sb.toString();
        } else {
            string = str5;
        }
        this.b = string;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        String oTSdkAPIVersion = oTSdkParamsC.getOTSdkAPIVersion();
        if (!com.onetrust.otpublishers.headless.Internal.b.c(oTSdkAPIVersion) && !"202312.1.0".equals(oTSdkAPIVersion)) {
            OTLogger.a(5, "OneTrust", "API version has been overridden. This feature is for testing only. Do not go live with an overridden API version.");
            str6 = oTSdkAPIVersion;
        } else {
            OTLogger.a(4, "NetworkRequestHandler", "SDK api version not overridden, using SDK version = 202312.1.0");
            str6 = "202312.1.0";
        }
        a(str, str2, str3, oTSdkParamsC, builder, str6);
        String str8 = str6;
        com.onetrust.otpublishers.headless.Internal.Network.a aVar = (com.onetrust.otpublishers.headless.Internal.Network.a) new Retrofit.Builder().baseUrl("https://mobile-data.onetrust.io/").addConverterFactory(ScalarsConverterFactory.create()).client(builder.build()).build().create(com.onetrust.otpublishers.headless.Internal.Network.a.class);
        OTLogger.a(4, "NetworkRequestHandler", "Requesting OTT data from : " + this.b);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Requesting OTT data parameters : ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(AnalyticsConstants.ANALYTICS_DELIMITER);
        sb2.append(oTSdkParamsC.getOTCountryCode());
        sb2.append(AnalyticsConstants.ANALYTICS_DELIMITER);
        sb2.append(oTSdkParamsC.getOTRegionCode());
        sb2.append(", ");
        sb2.append(str8);
        sb2.append(", Profile : ");
        sb2.append(oTSdkParamsC.getOtProfileSyncParams() == null ? null : oTSdkParamsC.getOtProfileSyncParams().toString());
        OTLogger.a(3, "NetworkRequestHandler", sb2.toString());
        Call<String> callB = aVar.b(this.b);
        OTLogger.a(4, "NetworkRequestHandler", " OTT data Download : Download OTT data started");
        callB.enqueue(new a(str8, oTCallback, oTPublishersHeadlessSDK));
    }

    /* JADX WARN: Code duplicated, block: B:180:0x065b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0685  */
    /* JADX WARN: Code duplicated, block: B:207:0x0705  */
    /* JADX WARN: Code duplicated, block: B:209:0x0741  */
    /* JADX WARN: Code duplicated, block: B:212:0x0774  */
    /* JADX WARN: Code duplicated, block: B:213:0x0780  */
    /* JADX WARN: Code duplicated, block: B:215:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:216:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:223:0x0820  */
    /* JADX WARN: Code duplicated, block: B:225:0x0826  */
    /* JADX WARN: Code duplicated, block: B:228:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:230:0x0915  */
    /* JADX WARN: Code duplicated, block: B:239:0x095b  */
    /* JADX WARN: Code duplicated, block: B:240:0x095f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0965  */
    /* JADX WARN: Code duplicated, block: B:244:0x0979  */
    /* JADX WARN: Code duplicated, block: B:247:0x0989 A[Catch: JSONException -> 0x099e, TRY_LEAVE, TryCatch #9 {JSONException -> 0x099e, blocks: (B:245:0x097f, B:247:0x0989), top: B:297:0x097f }] */
    /* JADX WARN: Code duplicated, block: B:255:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:259:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:262:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:318:0x0935 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:207:0x0705, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:209:0x0741, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:228:0x08fe, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:230:0x0915, please report this as an issue */
    public void a(Response<String> response, String str, final OTCallback oTCallback, Handler handler, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z) {
        boolean z2;
        f fVar;
        JSONObject jSONObject;
        boolean z3;
        JSONObject jSONObject2;
        OTResponse oTResponse;
        b bVar;
        String string;
        JSONObject jSONObject3;
        boolean z4;
        String string2;
        boolean zA;
        boolean z5;
        boolean zC;
        boolean zA2;
        com.onetrust.otpublishers.headless.Internal.Helper.f fVar2;
        String string3;
        SharedPreferences defaultSharedPreferences;
        String str2;
        String str3;
        int i;
        String str4;
        JSONObject jSONObjectB;
        com.onetrust.otpublishers.headless.gpp.b bVar2;
        Context context;
        SharedPreferences sharedPreferences;
        SharedPreferences defaultSharedPreferences2;
        boolean z6;
        f fVar3;
        boolean z7;
        f fVar4;
        boolean z8;
        f fVar5;
        JSONObject jSONObject4;
        OTGeolocationModel oTGeolocationModelA;
        boolean z9;
        f fVar6;
        boolean z10;
        f fVar7;
        boolean z11;
        f fVar8;
        boolean z12;
        f fVar9;
        com.onetrust.otpublishers.headless.Internal.Helper.b bVar3 = new com.onetrust.otpublishers.headless.Internal.Helper.b(this.a);
        OTResponse oTResponse2 = new OTResponse(OTResponseType.OT_SUCCESS, 1, "OT data fetch successful.", str);
        if (z) {
            Context context2 = this.a;
            new JSONObject();
            new JSONObject();
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            if (u.a(sharedPreferences3.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar6 = new f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                z9 = true;
            } else {
                z9 = false;
                fVar6 = null;
            }
            if (z9) {
                sharedPreferences2 = fVar6;
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER");
            new JSONObject();
            SharedPreferences sharedPreferences4 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                new f(context2, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            }
            new com.onetrust.otpublishers.headless.Internal.Preferences.e(context2);
            if (sharedPreferences2.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
                sharedPreferences2.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
            }
            Context context3 = this.a;
            SharedPreferences sharedPreferences5 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar7 = new f(context3, sharedPreferences5, sharedPreferences5.getString("OT_ACTIVE_PROFILE_ID", ""));
                z10 = true;
            } else {
                z10 = false;
                fVar7 = null;
            }
            if (z10) {
                sharedPreferences5 = fVar7;
            }
            if (!sharedPreferences5.contains("OT_ALL_CONSENTED_GROUPS")) {
                JSONObject jSONObject5 = new JSONObject();
                if ((!sharedPreferences5.contains("OTT_CONSENT_STATUS") || !com.onetrust.otpublishers.headless.Internal.Helper.d.a(jSONObject5, sharedPreferences5.getString("OTT_CONSENT_STATUS", "{}"))) && (!sharedPreferences5.contains("OTT_ALWAYS_ACTIVE_GROUPS") || !com.onetrust.otpublishers.headless.Internal.Helper.d.a(jSONObject5, sharedPreferences5.getString("OTT_ALWAYS_ACTIVE_GROUPS", "{}")))) {
                    OTLogger.a(3, "AppDataUtils", "checkAndUpdateConsentMap : " + jSONObject5);
                    sharedPreferences5.edit().putString("OT_ALL_CONSENTED_GROUPS", JSONObjectInstrumentation.toString(jSONObject5)).apply();
                }
            }
            new JSONObject();
            new JSONObject();
            Context context4 = this.a;
            if (com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(context4, "AppDataParser")) {
                SharedPreferences sharedPreferences6 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                if (u.a(context4.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar9 = new f(context4, sharedPreferences6, sharedPreferences6.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z12 = true;
                } else {
                    z12 = false;
                    fVar9 = null;
                }
                if (z12) {
                    sharedPreferences6 = fVar9;
                }
                sharedPreferences6.edit().putInt("OT_SHOW_SYNC_NOTIFICATION", 10).apply();
            }
            Context context5 = this.a;
            if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
                try {
                    JSONObject jSONObject6 = new JSONObject(str);
                    if (jSONObject6.has("info")) {
                        JSONObject jSONObject7 = jSONObject6.getJSONObject("info");
                        if (jSONObject7.has("lastLaunch")) {
                            JSONObject jSONObject8 = jSONObject7.getJSONObject("lastLaunch");
                            SharedPreferences sharedPreferences7 = context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            if (u.a(context5.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                                fVar8 = new f(context5, sharedPreferences7, sharedPreferences7.getString("OT_ACTIVE_PROFILE_ID", ""));
                                z11 = true;
                            } else {
                                z11 = false;
                                fVar8 = null;
                            }
                            String strOptString = jSONObject8.optString("date");
                            if (z11) {
                                sharedPreferences7 = fVar8;
                            }
                            sharedPreferences7.edit().putString("OT_SDK_API_FETCH_TIMESTAMP", strOptString).apply();
                            OTLogger.a(3, "AppDataUtils", "saveAPIFetchTimeStamp: value = " + strOptString);
                        }
                    }
                } catch (JSONException e) {
                    OTLogger.a(6, "AppDataUtils", "saveAPIFetchTimeStamp :" + e);
                }
            }
            try {
                new com.onetrust.otpublishers.headless.Internal.profile.e(this.a).a(str);
            } catch (JSONException e2) {
                OTLogger.a(6, "MultiprofileConsent", "Error on saving multiprofile details. Error : " + e2.getMessage());
            }
        }
        boolean zA3 = bVar3.a(str, oTCallback, oTResponse2, oTPublishersHeadlessSDK, z);
        try {
            Context context6 = this.a;
            SharedPreferences sharedPreferences8 = context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (u.a(context6.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar5 = new f(context6, sharedPreferences8, sharedPreferences8.getString("OT_ACTIVE_PROFILE_ID", ""));
                z8 = true;
            } else {
                z8 = false;
                fVar5 = null;
            }
            if (z8) {
                sharedPreferences8 = fVar5;
            }
            String string4 = sharedPreferences8.getString("OTT_DOMAIN_DATA", "");
            if (!com.onetrust.otpublishers.headless.Internal.b.c(string4)) {
                try {
                    jSONObject4 = new JSONObject(string4);
                } catch (JSONException e3) {
                    OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e3.getMessage());
                    jSONObject4 = new JSONObject();
                }
                if (jSONObject4.has("countryCode") && jSONObject4.has("regionCode") && (oTGeolocationModelA = new m(this.a).a(2, jSONObject4.getString("countryCode"), jSONObject4.getString("regionCode"))) != null) {
                    OTLogger.a(4, "OneTrust", "Geolocation - country: " + oTGeolocationModelA.country + " , region: " + oTGeolocationModelA.state);
                }
            } else {
                jSONObject4 = new JSONObject();
                if (jSONObject4.has("countryCode")) {
                    OTLogger.a(4, "OneTrust", "Geolocation - country: " + oTGeolocationModelA.country + " , region: " + oTGeolocationModelA.state);
                }
            }
        } catch (Exception e4) {
            OTLogger.a(6, "NetworkRequestHandler", "Error while saving geolocation " + e4.getMessage());
        }
        Context context7 = this.a;
        SharedPreferences sharedPreferences9 = context7.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (u.a(new com.onetrust.otpublishers.headless.Internal.Preferences.d(context7, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context7, sharedPreferences9, sharedPreferences9.getString("OT_ACTIVE_PROFILE_ID", ""));
            z2 = true;
        } else {
            z2 = false;
            fVar = null;
        }
        if (z2) {
            sharedPreferences9 = fVar;
        }
        try {
            String string5 = sharedPreferences9.getString("OT_MOBILE_DATA", "");
            jSONObject = !com.onetrust.otpublishers.headless.Internal.b.c(string5) ? new JSONObject(string5) : new JSONObject();
        } catch (JSONException e5) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e5.getMessage());
        }
        com.onetrust.otpublishers.headless.gpp.c cVar = new com.onetrust.otpublishers.headless.gpp.c(this.a);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gppData");
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject)) {
            z3 = zA3;
            jSONObject2 = jSONObject;
            oTResponse = oTResponse2;
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(OTVendorListMode.GENERAL);
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONObjectOptJSONObject2)) {
                z3 = zA3;
                jSONObject2 = jSONObject;
                oTResponse = oTResponse2;
            } else {
                boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("isEnabled");
                boolean zC2 = cVar.c();
                z3 = zA3;
                JSONObject jSONObjectB2 = cVar.b();
                if (!zC2 || zOptBoolean) {
                    oTResponse = oTResponse2;
                    z4 = zC2;
                } else {
                    com.onetrust.otpublishers.headless.gpp.b bVar4 = cVar.c;
                    bVar4.getClass();
                    try {
                        bVar4.a(jSONObjectB2);
                        Context context8 = bVar4.a;
                        z4 = zC2;
                        try {
                            SharedPreferences sharedPreferences10 = context8.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            oTResponse = oTResponse2;
                            try {
                                if (u.a(context8.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                    fVar4 = new f(context8, sharedPreferences10, sharedPreferences10.getString("OT_ACTIVE_PROFILE_ID", ""));
                                    z7 = true;
                                } else {
                                    z7 = false;
                                    fVar4 = null;
                                }
                                if (z7) {
                                    sharedPreferences10 = fVar4;
                                }
                                sharedPreferences10.edit().putString("OT_GPP_DATA_BACKUP", jSONObjectB2 == null ? jSONObjectB2.toString() : JSONObjectInstrumentation.toString(jSONObjectB2)).apply();
                            } catch (JSONException e6) {
                                e = e6;
                                OTLogger.a(6, "OneTrust", "GppDataStoragebackupAndClearDataFromGppKeys failed:" + e);
                            }
                        } catch (JSONException e7) {
                            e = e7;
                            oTResponse = oTResponse2;
                        }
                    } catch (JSONException e8) {
                        e = e8;
                        oTResponse = oTResponse2;
                        z4 = zC2;
                    }
                }
                if (z4 || !zOptBoolean) {
                    jSONObject2 = jSONObject;
                } else {
                    com.onetrust.otpublishers.headless.gpp.b bVar5 = cVar.c;
                    x xVarA = x.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(bVar5.a).t());
                    Context context9 = bVar5.a;
                    com.onetrust.otpublishers.headless.Internal.Preferences.a aVar = bVar5.c;
                    xVarA.getClass();
                    try {
                        Iterator<String> it = x.b.iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            Iterator<String> it2 = it;
                            if (next.endsWith(".int")) {
                                String strReplace = next.replace(".int", "");
                                jSONObject2 = jSONObject;
                                try {
                                    jSONObjectB2.put(strReplace.replace("IABTCF_", "IABGPP_TCFEU2_"), aVar.a.getInt(strReplace, -1));
                                } catch (JSONException e9) {
                                    e = e9;
                                    OTLogger.a(6, "TCF2Encoder", "copyDataFromTCFKeys failed : " + e.getMessage());
                                    if (!zOptBoolean) {
                                        cVar.c.a();
                                    }
                                    OTLogger.a(3, "OneTrust", "GPPStringHandler: Gpp enabled - " + zOptBoolean);
                                    cVar.a.a().edit().putBoolean("OT_GPP_IS_ENABLED", zOptBoolean).apply();
                                    OTLogger.a(3, "OneTrust", "GPPStringHandler: Gpp data - " + jSONObjectOptJSONObject);
                                    cVar.a.a().edit().putString("OT_GPP_SERVER_DATA", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject)).apply();
                                    string2 = cVar.a.a().getString("OT_TEMPLATE_TYPE", "");
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                                        string2 = "";
                                    }
                                    zA = com.onetrust.otpublishers.headless.Internal.Helper.d.a(string2);
                                    z5 = cVar.a.a().getBoolean("OT_COMPUTE_CCPA_REGION", false);
                                    zC = cVar.c();
                                    zA2 = com.onetrust.otpublishers.headless.Internal.a.a(cVar.b());
                                    SharedPreferences defaultSharedPreferences3 = PreferenceManager.getDefaultSharedPreferences(cVar.b);
                                    if (!zA2) {
                                        if (!zA) {
                                        }
                                        if (zC) {
                                            jSONObjectB = cVar.b();
                                            bVar2 = cVar.c;
                                            bVar2.getClass();
                                            if (jSONObjectB.optString(OTGppKeys.IAB_GPP_USP1_STRING).equals("1---")) {
                                                context = bVar2.a;
                                                PreferenceManager.getDefaultSharedPreferences(context);
                                                sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                                                if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                                    SharedPreferences sharedPreferences11 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                                                    sharedPreferences.edit();
                                                    sharedPreferences11.edit();
                                                }
                                                defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                                                if (defaultSharedPreferences2.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
                                                    defaultSharedPreferences2.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
                                                }
                                            } else {
                                                bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USP1_STRING);
                                            }
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_US_NAT_STRING);
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_CALIFORNIA_STRING);
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USVA_STRING);
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USCO_STRING);
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USCT_STRING);
                                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USUT_STRING);
                                        }
                                    } else if (zC) {
                                        if (zA) {
                                            x xVarA2 = x.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(cVar.b).t());
                                            Context context10 = cVar.b;
                                            xVarA2.getClass();
                                            defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context10);
                                            defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1)).apply();
                                            defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKID, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1)).apply();
                                            defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1)).apply();
                                            defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_POLICYVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1)).apply();
                                            if (x.c) {
                                                str2 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                                                str3 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                                            } else {
                                                str2 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                                                str3 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                                            }
                                            defaultSharedPreferences.edit().putInt(str2, defaultSharedPreferences.getInt(str3, -1)).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_TCFEU2_STRING, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, "")).apply();
                                            defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1)).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCC, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "")).apply();
                                            defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "")).apply();
                                            for (i = 1; i <= 10; i++) {
                                                str4 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + i;
                                                if (defaultSharedPreferences.contains(str4)) {
                                                    defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS + i, defaultSharedPreferences.getString(str4, "")).apply();
                                                }
                                            }
                                        }
                                        if (z5) {
                                            fVar2 = new com.onetrust.otpublishers.headless.Internal.Helper.f(cVar.b);
                                            string3 = fVar2.c.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                                            if (string3.equals("1---")) {
                                                fVar2.b();
                                            } else if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                                                fVar2.c.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, string3).apply();
                                                fVar2.a(string3);
                                            }
                                        }
                                        cVar.a();
                                    }
                                    jSONObject3 = jSONObject2;
                                    if (jSONObject3.has("ccpaData")) {
                                        bVar = this;
                                        try {
                                            new com.onetrust.otpublishers.headless.Internal.Helper.f(bVar.a).a(jSONObject3.getJSONObject("ccpaData"));
                                        } catch (JSONException e10) {
                                            e = e10;
                                            OTLogger.a(5, "OneTrust", "Could not save or initialize CCPA params, err: " + e.getMessage());
                                        }
                                    } else {
                                        bVar = this;
                                    }
                                    if (bVar.d.a(bVar.a) < 1) {
                                        bVar.d.a(bVar.a, 0);
                                    }
                                    new com.onetrust.otpublishers.headless.gpp.g.d(bVar.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.a(bVar.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.f(bVar.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.b(bVar.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.c(bVar.a).a();
                                    new com.onetrust.otpublishers.headless.gpp.g.e(bVar.a).a();
                                    string = bVar.c.a().getString("OT_TEMPLATE_TYPE", "");
                                    if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
                                        string = "";
                                    }
                                    if (!"IAB2".equalsIgnoreCase(string)) {
                                        new com.onetrust.otpublishers.headless.gpp.c(bVar.a).a();
                                    }
                                    if (z) {
                                        new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a(bVar.a).a();
                                        new com.onetrust.otpublishers.headless.Internal.profile.d(bVar.a).a();
                                        final OTResponse oTResponse3 = oTResponse;
                                        handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$$ExternalSyntheticLambda0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                oTCallback.onSuccess(oTResponse3);
                                            }
                                        });
                                    }
                                    if (z) {
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                jSONObject2 = jSONObject;
                                if (next.endsWith(".string")) {
                                    String strReplace2 = next.replace(".string", "");
                                    jSONObjectB2.put(strReplace2.replace("IABTCF_", "IABGPP_TCFEU2_"), aVar.a.getString(strReplace2, ""));
                                }
                            }
                            it = it2;
                            jSONObject = jSONObject2;
                        }
                        jSONObject2 = jSONObject;
                        SharedPreferences sharedPreferences12 = context9.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                        if (u.a(context9.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                            fVar3 = new f(context9, sharedPreferences12, sharedPreferences12.getString("OT_ACTIVE_PROFILE_ID", ""));
                            z6 = true;
                        } else {
                            z6 = false;
                            fVar3 = null;
                        }
                        if (z6) {
                            sharedPreferences12 = fVar3;
                        }
                        sharedPreferences12.edit().putString("OT_GPP_DATA_BACKUP", jSONObjectB2 == null ? jSONObjectB2.toString() : JSONObjectInstrumentation.toString(jSONObjectB2)).apply();
                    } catch (JSONException e11) {
                        e = e11;
                        jSONObject2 = jSONObject;
                    }
                }
                if (!zOptBoolean && PreferenceManager.getDefaultSharedPreferences(cVar.b).contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
                    cVar.c.a();
                }
                OTLogger.a(3, "OneTrust", "GPPStringHandler: Gpp enabled - " + zOptBoolean);
                cVar.a.a().edit().putBoolean("OT_GPP_IS_ENABLED", zOptBoolean).apply();
                OTLogger.a(3, "OneTrust", "GPPStringHandler: Gpp data - " + jSONObjectOptJSONObject);
                cVar.a.a().edit().putString("OT_GPP_SERVER_DATA", JSONObjectInstrumentation.toString(jSONObjectOptJSONObject)).apply();
                string2 = cVar.a.a().getString("OT_TEMPLATE_TYPE", "");
                if (com.onetrust.otpublishers.headless.Internal.b.c(string2)) {
                    string2 = "";
                }
                zA = com.onetrust.otpublishers.headless.Internal.Helper.d.a(string2);
                z5 = cVar.a.a().getBoolean("OT_COMPUTE_CCPA_REGION", false);
                zC = cVar.c();
                zA2 = com.onetrust.otpublishers.headless.Internal.a.a(cVar.b());
                SharedPreferences defaultSharedPreferences4 = PreferenceManager.getDefaultSharedPreferences(cVar.b);
                if (!zA2) {
                    if (!zA && zC && !defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
                        JSONObject jSONObjectB3 = cVar.b();
                        com.onetrust.otpublishers.headless.gpp.b bVar6 = cVar.c;
                        for (String str5 : bVar6.b.keySet()) {
                            if (!com.onetrust.otpublishers.headless.Internal.b.c(str5)) {
                                Integer num = bVar6.b.get(str5);
                                if (jSONObjectB3.has(str5) && com.onetrust.otpublishers.headless.gpp.b.d.equals(num)) {
                                    bVar6.c.a(str5, jSONObjectB3.optInt(str5));
                                }
                                if (jSONObjectB3.has(str5) && com.onetrust.otpublishers.headless.gpp.b.e.equals(num)) {
                                    bVar6.c.a(str5, jSONObjectB3.optString(str5));
                                }
                            }
                        }
                        cVar.a();
                    } else if (zC && !defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_HDR_GPP_STRING)) {
                        jSONObjectB = cVar.b();
                        bVar2 = cVar.c;
                        bVar2.getClass();
                        if (jSONObjectB.optString(OTGppKeys.IAB_GPP_USP1_STRING).equals("1---")) {
                            context = bVar2.a;
                            PreferenceManager.getDefaultSharedPreferences(context);
                            sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                            if (u.a(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                                SharedPreferences sharedPreferences13 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + new com.onetrust.otpublishers.headless.Internal.profile.d(context).c(sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "")), 0);
                                sharedPreferences.edit();
                                sharedPreferences13.edit();
                            }
                            defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                            if (defaultSharedPreferences2.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
                                defaultSharedPreferences2.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
                            }
                        } else {
                            bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USP1_STRING);
                        }
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_US_NAT_STRING);
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_CALIFORNIA_STRING);
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USVA_STRING);
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USCO_STRING);
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USCT_STRING);
                        bVar2.a(jSONObjectB, OTGppKeys.IAB_GPP_USUT_STRING);
                    }
                } else if (zC) {
                    if (zA && defaultSharedPreferences4.contains(OTIABTCFKeys.IABTCF_TCSTRING) && !defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_TCFEU2_STRING)) {
                        x xVarA3 = x.a(new com.onetrust.otpublishers.headless.Internal.Preferences.e(cVar.b).t());
                        Context context11 = cVar.b;
                        xVarA3.getClass();
                        defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context11);
                        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_GDPRAPPLIES, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_GDPRAPPLIES, -1)).apply();
                        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKID, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKID, -1)).apply();
                        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_CMPSDKVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_CMPSDKVERSION, -1)).apply();
                        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_POLICYVERSION, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_POLICYVERSION, -1)).apply();
                        if (x.c) {
                            str2 = OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS;
                            str3 = OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS;
                        } else {
                            str2 = OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS;
                            str3 = OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS;
                        }
                        defaultSharedPreferences.edit().putInt(str2, defaultSharedPreferences.getInt(str3, -1)).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_SPECIALFEATURESOPTINS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_TCFEU2_STRING, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_TCSTRING, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSECONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCONSENT, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCONSENT, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PURPOSELEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERLEGITIMATEINTERESTS, "")).apply();
                        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_PURPOSEONETREATMENT, defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_PURPOSEONETREATMENT, -1)).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERCC, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PUBLISHERCC, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORCONSENTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "")).apply();
                        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_VENDORLEGITIMATEINTERESTS, defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "")).apply();
                        while (i <= 10) {
                            str4 = OTIABTCFKeys.IABTCF_PUBLISHERRESTRICTIONS + i;
                            if (defaultSharedPreferences.contains(str4)) {
                                defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_PUBLISHERRESTRICTIONS + i, defaultSharedPreferences.getString(str4, "")).apply();
                            }
                        }
                    }
                    if (z5 && defaultSharedPreferences4.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING) && !defaultSharedPreferences4.contains(OTGppKeys.IAB_GPP_USP1_STRING)) {
                        fVar2 = new com.onetrust.otpublishers.headless.Internal.Helper.f(cVar.b);
                        string3 = fVar2.c.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, "");
                        if (string3.equals("1---")) {
                            fVar2.b();
                        } else if (!com.onetrust.otpublishers.headless.Internal.b.c(string3)) {
                            fVar2.c.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, string3).apply();
                            fVar2.a(string3);
                        }
                    }
                    cVar.a();
                }
            }
        }
        try {
            jSONObject3 = jSONObject2;
            if (jSONObject3.has("ccpaData")) {
                bVar = this;
                new com.onetrust.otpublishers.headless.Internal.Helper.f(bVar.a).a(jSONObject3.getJSONObject("ccpaData"));
            } else {
                bVar = this;
            }
        } catch (JSONException e12) {
            e = e12;
            bVar = this;
        }
        if (bVar.d.a(bVar.a) < 1) {
            bVar.d.a(bVar.a, 0);
        }
        new com.onetrust.otpublishers.headless.gpp.g.d(bVar.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.a(bVar.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.f(bVar.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.b(bVar.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.c(bVar.a).a();
        new com.onetrust.otpublishers.headless.gpp.g.e(bVar.a).a();
        string = bVar.c.a().getString("OT_TEMPLATE_TYPE", "");
        if (com.onetrust.otpublishers.headless.Internal.b.c(string)) {
            string = "";
        }
        if (!"IAB2".equalsIgnoreCase(string) && !"IAB2V2".equalsIgnoreCase(string)) {
            new com.onetrust.otpublishers.headless.gpp.c(bVar.a).a();
        }
        if (z && !z3 && oTCallback != null) {
            new com.onetrust.otpublishers.headless.Internal.authenticatedconsent.a(bVar.a).a();
            new com.onetrust.otpublishers.headless.Internal.profile.d(bVar.a).a();
            final OTResponse oTResponse4 = oTResponse;
            handler.post(new Runnable() { // from class: com.onetrust.otpublishers.headless.Internal.Network.b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    oTCallback.onSuccess(oTResponse4);
                }
            });
        }
        if (z || response == null || response.raw() == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - response.raw().sentRequestAtMillis();
        OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for OT SDK setup: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis)), Long.valueOf(jCurrentTimeMillis % 1000)));
    }
}
