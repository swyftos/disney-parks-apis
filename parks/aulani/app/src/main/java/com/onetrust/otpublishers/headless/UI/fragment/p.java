package com.onetrust.otpublishers.headless.UI.fragment;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class p extends Lambda implements Function1<List<? extends com.onetrust.otpublishers.headless.UI.DataModels.f>, Unit> {
    public final /* synthetic */ C0215k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(C0215k c0215k) {
        super(1);
        this.a = c0215k;
    }

    public final Object invoke(Object obj) {
        List list = (List) obj;
        com.onetrust.otpublishers.headless.UI.adapter.f fVar = this.a.g;
        if (fVar != null) {
            fVar.submitList(list);
        }
        return Unit.INSTANCE;
    }
}
