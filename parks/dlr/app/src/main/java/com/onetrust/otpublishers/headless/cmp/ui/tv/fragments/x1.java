package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorDetailFragment$fetchVendorDisclosureData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1034:1\n1#2:1035\n*E\n"})
public final class x1 implements Callback<String> {
    public final /* synthetic */ n1 a;

    public x1(n1 n1Var) {
        this.a = n1Var;
    }

    public static final void a(Response response, n1 n1Var) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d0 d0Var;
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(n1Var, "this$0");
        try {
            if (response.body() != null) {
                String str = (String) response.body();
                JSONObject jSONObject = str != null ? new JSONObject(str) : null;
                JSONObject jSONObjectS = jSONObject != null ? n1Var.S(n1Var.I, jSONObject) : null;
                if (jSONObjectS != null && (d0Var = n1Var.A) != null) {
                    d0Var.M(jSONObjectS);
                }
                n1Var.F = 1;
            }
        } catch (Exception e) {
            OTLogger.g("TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e.getMessage());
        }
    }

    public final void onFailure(@NotNull Call<String> call, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, "t");
        OTLogger.g("TV Vendor", "IAB Vendor Disclosure API Failed :  " + th.getMessage());
    }

    public final void onResponse(@NotNull Call<String> call, @NotNull final Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        OTLogger.a("TV Vendor", 4, "IAB Vendor Disclosure API Success");
        final n1 n1Var = this.a;
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.w1
            @Override // java.lang.Runnable
            public final void run() {
                x1.a(response, n1Var);
            }
        }).start();
    }
}
