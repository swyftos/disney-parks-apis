package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class z2 extends Lambda implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ v2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(v2 v2Var) {
        super(2);
        this.l = v2Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(str, "id");
        v2.b0(this.l, str, zBooleanValue, OTVendorListMode.GOOGLE);
        return Unit.INSTANCE;
    }
}
