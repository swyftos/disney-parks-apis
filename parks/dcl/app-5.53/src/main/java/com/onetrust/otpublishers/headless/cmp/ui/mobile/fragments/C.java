package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class C extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ v a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(v vVar) {
        super(1);
        this.a = vVar;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "vendorId");
        v.a(this.a, str, OTVendorListMode.GENERAL);
        return Unit.INSTANCE;
    }
}
