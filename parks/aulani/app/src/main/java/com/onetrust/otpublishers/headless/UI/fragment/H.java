package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class H extends Lambda implements Function1<List<? extends com.onetrust.otpublishers.headless.UI.DataModels.j>, Unit> {
    public final /* synthetic */ u a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(u uVar) {
        super(1);
        this.a = uVar;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        com.onetrust.otpublishers.headless.UI.adapter.s sVar = this.a.o;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generalVendorAdapter");
            sVar = null;
        }
        sVar.submitList(list);
        return Unit.INSTANCE;
    }
}
