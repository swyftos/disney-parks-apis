package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class a3 extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ v2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(v2 v2Var) {
        super(1);
        this.a = v2Var;
    }

    public final Object invoke(Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "vendorId");
        v2 v2Var = this.a;
        v2.a aVar = v2.p;
        v2Var.A2(str, OTVendorListMode.GOOGLE);
        return Unit.INSTANCE;
    }
}
