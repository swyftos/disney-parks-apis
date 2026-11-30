package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.dine.mvvm.modify.party.host.DineFriendManager;
import com.disney.wdpro.midichlorian.ProxyFactory;

/* JADX INFO: loaded from: classes32.dex */
public final class a3 implements jm0.e<DineFriendManager> {
    private final jm0.j<tl.a> implProvider;
    private final w2 module;
    private final jm0.j<ProxyFactory> proxyFactoryProvider;

    private a3(w2 w2Var, jm0.j<ProxyFactory> jVar, jm0.j<tl.a> jVar2) {
        this.module = w2Var;
        this.proxyFactoryProvider = jVar;
        this.implProvider = jVar2;
    }

    public static a3 a(w2 w2Var, jm0.j<ProxyFactory> jVar, jm0.j<tl.a> jVar2) {
        return new a3(w2Var, jVar, jVar2);
    }

    public static DineFriendManager c(w2 w2Var, ProxyFactory proxyFactory, tl.a aVar) {
        return (DineFriendManager) jm0.i.e(w2Var.d(proxyFactory, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineFriendManager get() {
        return c(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (tl.a) this.implProvider.get());
    }
}
