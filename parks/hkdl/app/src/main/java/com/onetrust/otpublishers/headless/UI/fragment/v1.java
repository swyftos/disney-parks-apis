package com.onetrust.otpublishers.headless.UI.fragment;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class v1 extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.h, Unit> {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(r1 r1Var) {
        super(1);
        this.a = r1Var;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.UI.DataModels.h hVar = (com.onetrust.otpublishers.headless.UI.DataModels.h) obj;
        r1 r1Var = this.a;
        Intrinsics.checkNotNull(hVar);
        int i = r1.k;
        r1Var.getClass();
        r1Var.g = new com.onetrust.otpublishers.headless.UI.adapter.r(hVar, r1Var.d, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).d, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).e, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) r1Var.b.getValue()).f, new s1(r1Var), new t1(r1Var));
        com.onetrust.otpublishers.headless.databinding.b bVar = r1Var.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.setAdapter(r1Var.g);
        com.onetrust.otpublishers.headless.databinding.b bVar2 = r1Var.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.b.d.setItemAnimator((RecyclerView.n) null);
        this.a.p2(hVar);
        r1.s2(this.a, hVar);
        return Unit.INSTANCE;
    }
}
