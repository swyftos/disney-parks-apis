package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f0 implements Callback<String> {
    public final /* synthetic */ a0 a;

    public f0(a0 a0Var) {
        this.a = a0Var;
    }

    public static final void a(Response response, a0 a0Var) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar;
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(a0Var, "this$0");
        try {
            if (response.body() != null) {
                String str = (String) response.body();
                JSONObject jSONObject = str != null ? new JSONObject(str) : null;
                JSONObject jSONObjectA = jSONObject != null ? a0Var.a(a0Var.I, jSONObject) : null;
                if (jSONObjectA != null && (jVar = a0Var.A) != null) {
                    jVar.a(jSONObjectA);
                }
                a0Var.F = 1;
            }
        } catch (Exception e) {
            OTLogger.c("TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e.getMessage());
        }
    }

    public final void onFailure(Call<String> call, Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, AnalyticsConstants.ANALYTICS_REQUEST_FORMATTED_TIMESTAMP_KEY);
        OTLogger.c("TV Vendor", "IAB Vendor Disclosure API Failed :  " + th.getMessage());
    }

    public final void onResponse(Call<String> call, final Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        OTLogger.a("TV Vendor", 4, "IAB Vendor Disclosure API Success");
        final a0 a0Var = this.a;
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f0.a(response, a0Var);
            }
        }).start();
    }
}
