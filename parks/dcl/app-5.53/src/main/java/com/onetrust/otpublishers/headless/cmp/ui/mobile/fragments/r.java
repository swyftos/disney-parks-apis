package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class r extends Lambda implements Function1<com.onetrust.otpublishers.headless.cmp.ui.datamodels.j, Unit> {
    public final /* synthetic */ n a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(n nVar) {
        super(1);
        this.a = nVar;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.j jVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.j) obj;
        n nVar = this.a;
        Intrinsics.checkNotNull(jVar);
        int i = n.$r8$clinit;
        nVar.getClass();
        nVar.f = new com.onetrust.otpublishers.headless.cmp.ui.mobile.adapters.i(jVar, nVar.d, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).d, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).e, ((com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) nVar.b.getValue()).f, new o(nVar), new p(nVar));
        com.onetrust.otpublishers.headless.databinding.b bVar = nVar.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.setAdapter(nVar.f);
        com.onetrust.otpublishers.headless.databinding.b bVar2 = nVar.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.b.d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.a.a(jVar);
        n.a(this.a, jVar);
        return Unit.INSTANCE;
    }
}
