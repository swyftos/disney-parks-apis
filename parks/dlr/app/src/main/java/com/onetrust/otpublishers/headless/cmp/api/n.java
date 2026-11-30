package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class n implements Callback<String> {
    public final /* synthetic */ v a;
    public final /* synthetic */ OTCallback b;

    public n(v vVar, OTCallback oTCallback) {
        this.a = vVar;
        this.b = oTCallback;
    }

    public final void onFailure(@NotNull Call<String> call, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, "t");
        OTLogger.g("NetworkRequestHandler", "UCP API Failed :  " + th.getMessage());
        this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
    }

    public final void onResponse(@NotNull Call<String> call, @NotNull Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            if (v.n(this.a, response)) {
                OTResponse oTResponse = new OTResponse(OTResponseType.OT_SUCCESS, 1, "UCP Data fetch successful", (String) response.body());
                new com.onetrust.otpublishers.headless.cmp.a(this.a.a).B((String) response.body());
                this.b.onSuccess(oTResponse);
                return;
            }
            ResponseBody responseBodyErrorBody = response.errorBody();
            String strString = responseBodyErrorBody != null ? responseBodyErrorBody.string() : null;
            if (strString == null) {
                strString = "Unknown error";
            }
            OTLogger.g("OTCMP", "UCP Data fetch failed:  " + strString);
            this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, strString, ""));
        } catch (Exception e) {
            OTLogger.g("OTCMP", "Error while fetching UCP data:  " + e.getMessage());
            this.b.onFailure(new OTResponse(OTResponseType.OT_ERROR, 18, "failed to fetch OT UCP data", ""));
        }
    }
}
