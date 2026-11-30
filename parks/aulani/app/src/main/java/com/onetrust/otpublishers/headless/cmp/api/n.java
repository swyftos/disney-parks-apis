package com.onetrust.otpublishers.headless.cmp.api;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class n implements Callback<String> {
    public final /* synthetic */ JSONObject[] a;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b b;

    public n(JSONObject[] jSONObjectArr, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.b bVar) {
        this.a = jSONObjectArr;
        this.b = bVar;
    }

    public final void onFailure(Call<String> call, Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY);
        OTLogger.c("NetworkRequestHandler", "IAB Vendor Disclosure API Failed :  " + th.getMessage());
        this.b.a(new JSONObject());
    }

    public final void onResponse(Call<String> call, Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.a[0] = new JSONObject();
        OTLogger.d("NetworkRequestHandler", "IAB Vendor Disclosure API Success : " + response.body());
        try {
            if (response.body() != null) {
                JSONObject[] jSONObjectArr = this.a;
                String str = (String) response.body();
                jSONObjectArr[0] = str != null ? new JSONObject(str) : null;
                this.b.a(this.a[0]);
            }
        } catch (JSONException e) {
            OTLogger.c("NetworkRequestHandler", "Error while fetching IAB Vendor Disclosure details:  " + e.getMessage());
            this.b.a(new JSONObject());
        }
    }
}
