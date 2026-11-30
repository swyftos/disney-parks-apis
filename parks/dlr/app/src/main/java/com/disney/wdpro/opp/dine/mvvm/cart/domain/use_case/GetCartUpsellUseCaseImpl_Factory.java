package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import android.content.Context;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetCartUpsellUseCaseImpl_Factory implements e<GetCartUpsellUseCaseImpl> {
    private final j<Context> contextProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MobileOrderCartRepository> repositoryProvider;

    private GetCartUpsellUseCaseImpl_Factory(j<MobileOrderCartRepository> jVar, j<Context> jVar2, j<MobileOrderCopyProvider> jVar3) {
        this.repositoryProvider = jVar;
        this.contextProvider = jVar2;
        this.copyProvider = jVar3;
    }

    public static GetCartUpsellUseCaseImpl_Factory create(j<MobileOrderCartRepository> jVar, j<Context> jVar2, j<MobileOrderCopyProvider> jVar3) {
        return new GetCartUpsellUseCaseImpl_Factory(jVar, jVar2, jVar3);
    }

    public static GetCartUpsellUseCaseImpl newInstance(MobileOrderCartRepository mobileOrderCartRepository, Context context, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new GetCartUpsellUseCaseImpl(mobileOrderCartRepository, context, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetCartUpsellUseCaseImpl m45get() {
        return newInstance((MobileOrderCartRepository) this.repositoryProvider.get(), (Context) this.contextProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
