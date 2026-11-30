package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class w1 extends Lambda implements Function1<List<? extends com.onetrust.otpublishers.headless.UI.DataModels.f>, Unit> {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(r1 r1Var) {
        super(1);
        this.a = r1Var;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        com.onetrust.otpublishers.headless.UI.adapter.r rVar = this.a.g;
        if (rVar != null) {
            rVar.submitList(list);
        }
        return Unit.INSTANCE;
    }
}
