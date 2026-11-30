package com.onetrust.otpublishers.headless.Internal.Helper;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import java.util.concurrent.TimeUnit;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class d implements Callback<String> {
    public final /* synthetic */ OTNetworkRequestCallback a;
    public final /* synthetic */ e b;

    public d(e eVar, OTNetworkRequestCallback oTNetworkRequestCallback) {
        this.b = eVar;
        this.a = oTNetworkRequestCallback;
    }

    public final void onFailure(Call<String> call, Throwable th) {
        OTLogger.a("GoogleVendorHelper", 6, "Google Vendor list Api Failed :  " + th.getMessage());
        OTNetworkRequestCallback oTNetworkRequestCallback = this.a;
        if (oTNetworkRequestCallback != null) {
            oTNetworkRequestCallback.onCompletion(false);
        }
    }

    public final void onResponse(Call<String> call, Response<String> response) {
        e eVar = this.b;
        OTNetworkRequestCallback oTNetworkRequestCallback = this.a;
        eVar.getClass();
        OTLogger.a("GoogleVendorHelper", 4, "Google Vendor list Api Success : " + ((String) response.body()));
        long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis();
        long jSentRequestAtMillis = response.raw().sentRequestAtMillis();
        OTLogger.a("GoogleVendorHelper", 2, "Google vendor api response time : " + jReceivedResponseAtMillis + MyPlansAnalytics.COMMA_SEPARATOR + jSentRequestAtMillis);
        long j = jReceivedResponseAtMillis - jSentRequestAtMillis;
        OTLogger.a("OneTrust", 3, String.format("%s %d.%d s", "Time taken for Google Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j)), Long.valueOf(j % 1000)));
        e.d(eVar.a, (String) response.body());
        if (oTNetworkRequestCallback != null) {
            oTNetworkRequestCallback.onCompletion(true);
        }
    }
}
