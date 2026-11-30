package com.onetrust.otpublishers.headless.Internal.Network;

import com.onetrust.otpublishers.headless.Internal.Helper.b0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.fragment.s;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class l implements Callback<String> {
    public final /* synthetic */ JSONObject[] a;
    public final /* synthetic */ s.a b;

    public l(JSONObject[] jSONObjectArr, s.a aVar) {
        this.a = jSONObjectArr;
        this.b = aVar;
    }

    public final void onFailure(Call<String> call, Throwable th) {
        OTLogger.a("NetworkRequestHandler", 6, "IAB Vendor Disclosure API Failed :  " + th.getMessage());
        this.b.a(new JSONObject());
    }

    public final void onResponse(Call<String> call, Response<String> response) {
        this.a[0] = new JSONObject();
        OTLogger.a("NetworkRequestHandler", 4, "IAB Vendor Disclosure API Success : " + ((String) response.body()));
        try {
            if (response.body() != null) {
                this.a[0] = new JSONObject((String) response.body());
                this.b.a(this.a[0]);
            }
        } catch (JSONException e) {
            b0.a(e, new StringBuilder("Error while fetching IAB Vendor Disclosure details:  "), 6, "NetworkRequestHandler");
            this.b.a(new JSONObject());
        }
    }
}
