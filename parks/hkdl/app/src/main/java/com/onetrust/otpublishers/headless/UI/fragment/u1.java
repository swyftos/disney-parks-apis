package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class u1 extends Lambda implements Function1<List<? extends String>, Unit> {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(r1 r1Var) {
        super(1);
        this.a = r1Var;
    }

    public final Object invoke(Object obj) {
        List<String> list = (List) obj;
        r1 r1Var = this.a;
        Intrinsics.checkNotNull(list);
        int i = r1.k;
        r1Var.x2(list);
        return Unit.INSTANCE;
    }
}
