package com.onetrust.otpublishers.headless.cmp.api;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class m implements Callback<String> {
    public final /* synthetic */ o a;
    public final /* synthetic */ OTCallback b;

    public m(o oVar, OTCallback oTCallback) {
        this.a = oVar;
        this.b = oTCallback;
    }

    public final void onFailure(Call<String> call, Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY);
        OTLogger.c("NetworkRequestHandler", "UCP API Failed :  " + th.getMessage());
        this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
    }

    public final void onResponse(Call<String> call, Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (o.a(this.a, response)) {
                OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "UCP Data fetch successful", (String) response.body());
                new com.onetrust.otpublishers.headless.cmp.a(this.a.a).g((String) response.body());
                this.b.onSuccess(oTResponse);
            } else {
                ResponseBody responseBodyErrorBody = response.errorBody();
                String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
                if (strString == null) {
                    strString = "Unknown error";
                }
                OTLogger.c("OTCMP", "UCP Data fetch failed:  " + strString);
                this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, strString, ""));
            }
        } catch (Exception e) {
            OTLogger.c("OTCMP", "Error while fetching UCP data:  " + e.getMessage());
            this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
        }
    }
}
