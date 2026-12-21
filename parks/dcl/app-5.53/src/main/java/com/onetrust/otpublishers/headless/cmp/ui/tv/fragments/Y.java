package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVVendorDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorDetailFragment$fetchVendorDisclosureData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1124:1\n1#2:1125\n*E\n"})
public final class Y implements Callback<String> {
    public final /* synthetic */ T a;

    public Y(T t) {
        this.a = t;
    }

    public static final void a(Response response, T t) {
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.j jVar;
        Intrinsics.checkNotNullParameter(response, "$response");
        Intrinsics.checkNotNullParameter(t, "this$0");
        try {
            if (response.body() != null) {
                String str = (String) response.body();
                JSONObject jSONObject = str != null ? new JSONObject(str) : null;
                JSONObject jSONObjectA = jSONObject != null ? t.a(t.I, jSONObject) : null;
                if (jSONObjectA != null && (jVar = t.A) != null) {
                    jVar.a(jSONObjectA);
                }
                t.F = 1;
            }
        } catch (Exception e) {
            OTLogger.c("TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e.getMessage());
        }
    }

    public final void onFailure(Call<String> call, Throwable th) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(th, "t");
        OTLogger.c("TV Vendor", "IAB Vendor Disclosure API Failed :  " + th.getMessage());
    }

    public final void onResponse(Call<String> call, final Response<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        OTLogger.a("TV Vendor", 4, "IAB Vendor Disclosure API Success");
        final T t = this.a;
        new Thread(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Y$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Y.a(response, t);
            }
        }).start();
    }
}
