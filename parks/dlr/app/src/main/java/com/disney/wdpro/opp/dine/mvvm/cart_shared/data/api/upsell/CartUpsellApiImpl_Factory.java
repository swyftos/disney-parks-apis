package com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell;

import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class CartUpsellApiImpl_Factory implements e<CartUpsellApiImpl> {
    private final j<OppServicesCrashHelper> crashHelperProvider;
    private final j<Gson> gsonProvider;
    private final j<VnManager> vnManagerProvider;

    private CartUpsellApiImpl_Factory(j<OppServicesCrashHelper> jVar, j<Gson> jVar2, j<VnManager> jVar3) {
        this.crashHelperProvider = jVar;
        this.gsonProvider = jVar2;
        this.vnManagerProvider = jVar3;
    }

    public static CartUpsellApiImpl_Factory create(j<OppServicesCrashHelper> jVar, j<Gson> jVar2, j<VnManager> jVar3) {
        return new CartUpsellApiImpl_Factory(jVar, jVar2, jVar3);
    }

    public static CartUpsellApiImpl newInstance(OppServicesCrashHelper oppServicesCrashHelper, Gson gson, VnManager vnManager) {
        return new CartUpsellApiImpl(oppServicesCrashHelper, gson, vnManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CartUpsellApiImpl m69get() {
        return newInstance((OppServicesCrashHelper) this.crashHelperProvider.get(), (Gson) this.gsonProvider.get(), (VnManager) this.vnManagerProvider.get());
    }
}
