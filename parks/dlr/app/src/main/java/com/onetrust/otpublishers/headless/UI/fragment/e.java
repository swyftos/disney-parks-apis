package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class e extends Lambda implements Function1<Map<String, String>, Unit> {
    public final /* synthetic */ com.onetrust.otpublishers.headless.UI.viewmodel.d l;
    public final /* synthetic */ v2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(com.onetrust.otpublishers.headless.UI.viewmodel.d dVar, v2 v2Var) {
        super(1);
        this.l = dVar;
        this.p = v2Var;
    }

    public final Object invoke(Object obj) {
        Map<String, String> map = (Map) obj;
        if (!this.l.y()) {
            v2 v2Var = this.p;
            Intrinsics.checkNotNull(map);
            v2.a aVar = v2.p;
            v2Var.g0(map);
        }
        return Unit.INSTANCE;
    }
}
