package com.onetrust.otpublishers.headless.Internal.Helper;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.concurrent.TimeUnit;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public class o implements Callback<String> {
    public final /* synthetic */ p a;

    public o(p pVar) {
        this.a = pVar;
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<String> call, Throwable th) {
        OTLogger.a(6, "GoogleVendorHelper", "Google Vendor list Api Failed :  " + th.getMessage());
    }

    @Override // retrofit2.Callback
    public void onResponse(Call<String> call, Response<String> response) {
        OTLogger.a(4, "GoogleVendorHelper", "Google Vendor list Api Success : " + response.body());
        p pVar = this.a;
        long jReceivedResponseAtMillis = response.raw().receivedResponseAtMillis();
        long jSentRequestAtMillis = response.raw().sentRequestAtMillis();
        pVar.getClass();
        OTLogger.a(2, "GoogleVendorHelper", "Google vendor api response time : " + jReceivedResponseAtMillis + AnalyticsConstants.ANALYTICS_DELIMITER + jSentRequestAtMillis);
        long j = jReceivedResponseAtMillis - jSentRequestAtMillis;
        OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for Google Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j)), Long.valueOf(j % 1000)));
        p pVar2 = this.a;
        pVar2.a(pVar2.a, response.body());
    }
}
