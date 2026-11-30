package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class u1 extends Lambda implements Function1<List<? extends String>, Unit> {
    public final /* synthetic */ r1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(r1 r1Var) {
        super(1);
        this.l = r1Var;
    }

    public final Object invoke(Object obj) {
        List<String> list = (List) obj;
        r1 r1Var = this.l;
        Intrinsics.checkNotNull(list);
        int i = r1.k;
        r1Var.b0(list);
        return Unit.INSTANCE;
    }
}
