package com.onetrust.otpublishers.headless.Internal.Network;

import com.onetrust.otpublishers.headless.Internal.Helper.C0159i;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.fragment.L;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class e implements Callback<String> {
    public final /* synthetic */ JSONObject[] a;
    public final /* synthetic */ L.a b;

    public e(JSONObject[] jSONObjectArr, L.a aVar) {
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
            C0159i.a(e, new StringBuilder("Error while fetching IAB Vendor Disclosure details:  "), 6, "NetworkRequestHandler");
            this.b.a(new JSONObject());
        }
    }
}
