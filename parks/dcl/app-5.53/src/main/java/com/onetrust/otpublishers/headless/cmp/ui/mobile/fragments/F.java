package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class F extends Lambda implements Function1<Map<String, String>, Unit> {
    public final /* synthetic */ com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c a;
    public final /* synthetic */ v b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.c cVar, v vVar) {
        super(1);
        this.a = cVar;
        this.b = vVar;
    }

    public final Object invoke(Object obj) {
        Map<String, String> map = (Map) obj;
        if (!this.a.e()) {
            v vVar = this.b;
            Intrinsics.checkNotNull(map);
            v.a aVar = v.n;
            vVar.a(map);
        }
        return Unit.INSTANCE;
    }
}
