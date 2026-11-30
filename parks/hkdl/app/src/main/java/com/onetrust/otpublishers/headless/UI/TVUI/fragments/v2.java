package com.onetrust.otpublishers.headless.UI.TVUI.fragments;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class v2 implements Callback<String> {
    public final /* synthetic */ b3 a;

    public v2(b3 b3Var) {
        this.a = b3Var;
    }

    public final void a(Response response) {
        try {
            if (response.body() != null) {
                JSONObject jSONObjectP2 = this.a.p2(com.onetrust.otpublishers.headless.UI.TVUI.datautils.e.a(), new JSONObject((String) response.body()));
                b3 b3Var = this.a;
                b3Var.z.b = jSONObjectP2;
                b3Var.G = 1;
            }
        } catch (Exception e) {
            com.onetrust.otpublishers.headless.Internal.Helper.c0.a(e, new StringBuilder("Error while fetching IAB Vendor Disclosure details:  "), 6, "TV Vendor");
        }
    }

    public final void onFailure(Call<String> call, Throwable th) {
        OTLogger.a("TV Vendor", 6, "IAB Vendor Disclosure API Failed :  " + th.getMessage());
    }

    public final void onResponse(Call<String> call, final Response<String> response) {
        OTLogger.a("TV Vendor", 4, "IAB Vendor Disclosure API Success");
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.UI.TVUI.fragments.u2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(response);
            }
        }).start();
    }
}
