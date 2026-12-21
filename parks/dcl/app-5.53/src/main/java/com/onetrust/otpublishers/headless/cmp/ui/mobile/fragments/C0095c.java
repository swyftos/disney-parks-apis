package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import android.content.Context;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C0095c implements OTCallback {
    public final /* synthetic */ C0094b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ C0094b.EnumC0069b d;
    public final /* synthetic */ FunctionReferenceImpl e;

    public C0095c(C0094b c0094b, String str, Context context, C0094b.EnumC0069b enumC0069b, Function0<Unit> function0) {
        this.a = c0094b;
        this.b = str;
        this.c = context;
        this.d = enumC0069b;
        this.e = (FunctionReferenceImpl) function0;
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public final void onFailure(OTResponse oTResponse) {
        Intrinsics.checkNotNullParameter(oTResponse, "otErrorResponse");
        C0094b c0094b = this.a;
        Context context = this.c;
        C0094b.a aVar = C0094b.l;
        c0094b.a(context);
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public final void onSuccess(OTResponse oTResponse) {
        Intrinsics.checkNotNullParameter(oTResponse, "otSuccessResponse");
        if (!C0094b.b(this.a)) {
            OTLogger.a("OTCMP", "OTBannerFragment: Fragment not in valid state, skipping " + this.b);
            return;
        }
        C0094b.a(this.a, this.c);
        if (this.a.isResumed()) {
            this.a.a().c.setVisibility(8);
            this.e.invoke();
            return;
        }
        OTLogger.a("OTCMP", "OTBannerFragment: Fragment not resumed, deferring " + this.b);
        this.a.k = this.d;
    }
}
