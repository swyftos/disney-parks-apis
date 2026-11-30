package com.onetrust.otpublishers.headless.UI.fragment;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class o extends Lambda implements Function1<com.onetrust.otpublishers.headless.UI.DataModels.h, Unit> {
    public final /* synthetic */ C0215k a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(C0215k c0215k) {
        super(1);
        this.a = c0215k;
    }

    public final Object invoke(Object obj) {
        com.onetrust.otpublishers.headless.UI.DataModels.h hVar = (com.onetrust.otpublishers.headless.UI.DataModels.h) obj;
        C0215k c0215k = this.a;
        Intrinsics.checkNotNull(hVar);
        int i = C0215k.k;
        c0215k.getClass();
        c0215k.g = new com.onetrust.otpublishers.headless.UI.adapter.f(hVar, c0215k.d, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).d, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).e, ((com.onetrust.otpublishers.headless.UI.viewmodel.b) c0215k.b.getValue()).f, new C0216l(c0215k), new m(c0215k));
        com.onetrust.otpublishers.headless.databinding.b bVar = c0215k.a;
        Intrinsics.checkNotNull(bVar);
        bVar.b.d.setAdapter(c0215k.g);
        com.onetrust.otpublishers.headless.databinding.b bVar2 = c0215k.a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.b.d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.a.a(hVar);
        C0215k.a(this.a, hVar);
        return Unit.INSTANCE;
    }
}
