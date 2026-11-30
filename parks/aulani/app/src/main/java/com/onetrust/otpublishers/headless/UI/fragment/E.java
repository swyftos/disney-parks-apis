package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class E extends Lambda implements Function1<Map<String, String>, Unit> {
    public final /* synthetic */ com.onetrust.otpublishers.headless.UI.viewmodel.c a;
    public final /* synthetic */ u b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(com.onetrust.otpublishers.headless.UI.viewmodel.c cVar, u uVar) {
        super(1);
        this.a = cVar;
        this.b = uVar;
    }

    public final Object invoke(Object obj) {
        Map<String, String> map = (Map) obj;
        if (!this.a.e()) {
            u uVar = this.b;
            Intrinsics.checkNotNull(map);
            u.a aVar = u.p;
            uVar.a(map);
        }
        return Unit.INSTANCE;
    }
}
