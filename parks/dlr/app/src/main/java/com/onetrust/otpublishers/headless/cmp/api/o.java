package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTCMPAPIRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPAPIRequestHandler.kt\ncom/onetrust/otpublishers/headless/cmp/api/OTCMPAPIRequestHandler$fetchVendorDisclosureData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,886:1\n1#2:887\n*E\n"})
public final class o implements Callback<String> {
    public final /* synthetic */ JSONObject[] a;
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e b;

    public o(JSONObject[] jSONObjectArr, com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.e eVar) {
        this.a = jSONObjectArr;
        this.b = eVar;
    }

    public final void onFailure(@NotNull Call<String> call, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, "t");
        OTLogger.g("NetworkRequestHandler", "IAB Vendor Disclosure API Failed :  " + th.getMessage());
        this.b.a(new JSONObject());
    }

    public final void onResponse(@NotNull Call<String> call, @NotNull Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        this.a[0] = new JSONObject();
        OTLogger.h("NetworkRequestHandler", "IAB Vendor Disclosure API Success : " + response.body());
        try {
            if (response.body() != null) {
                JSONObject[] jSONObjectArr = this.a;
                String str = (String) response.body();
                jSONObjectArr[0] = str != null ? new JSONObject(str) : null;
                this.b.a(this.a[0]);
            }
        } catch (JSONException e) {
            OTLogger.g("NetworkRequestHandler", "Error while fetching IAB Vendor Disclosure details:  " + e.getMessage());
            this.b.a(new JSONObject());
        }
    }
}
