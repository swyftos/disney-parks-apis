package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import com.onetrust.otpublishers.headless.Internal.Helper.C0160j;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class i0 implements Callback<String> {
    public final /* synthetic */ j0 a;

    public i0(j0 j0Var) {
        this.a = j0Var;
    }

    public final void a(Response response) {
        try {
            if (response.body() != null) {
                JSONObject jSONObjectA = this.a.a(com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(), new JSONObject((String) response.body()));
                j0 j0Var = this.a;
                j0Var.z.b = jSONObjectA;
                j0Var.G = 1;
            }
        } catch (Exception e) {
            C0160j.a(e, new StringBuilder("Error while fetching IAB Vendor Disclosure details:  "), 6, "TV Vendor");
        }
    }

    public final void onFailure(Call<String> call, Throwable th) {
        OTLogger.a("TV Vendor", 6, "IAB Vendor Disclosure API Failed :  " + th.getMessage());
    }

    public final void onResponse(Call<String> call, final Response<String> response) {
        OTLogger.a("TV Vendor", 4, "IAB Vendor Disclosure API Success");
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.i0$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(response);
            }
        }).start();
    }
}
