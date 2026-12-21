package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.C0100h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPAPIRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler$fetchVendorDisclosureData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1027:1\n1#2:1028\n*E\n"})
public final class o implements Callback<String> {
    public final /* synthetic */ JSONObject[] a;
    public final /* synthetic */ C0100h b;

    public o(JSONObject[] jSONObjectArr, C0100h c0100h) {
        this.a = jSONObjectArr;
        this.b = c0100h;
    }

    public final void onFailure(Call<String> call, Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, "t");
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
