package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetSubMenuProductModelWrapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.GetZeroMenuProductsRecyclerModelUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderSubMenuUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderSubMenuModule_ProvideSubMenuUseCasesFactory implements e<MobileOrderSubMenuUseCases> {
    private final j<GetSubMenuProductModelWrapperUseCaseImpl> getSubMenuProductModelWrapperUseCaseProvider;
    private final j<GetZeroMenuProductsRecyclerModelUseCaseImpl> getZeroMenuProductsRecyclerModelUseCaseProvider;
    private final MobileOrderSubMenuModule module;

    private MobileOrderSubMenuModule_ProvideSubMenuUseCasesFactory(MobileOrderSubMenuModule mobileOrderSubMenuModule, j<GetSubMenuProductModelWrapperUseCaseImpl> jVar, j<GetZeroMenuProductsRecyclerModelUseCaseImpl> jVar2) {
        this.module = mobileOrderSubMenuModule;
        this.getSubMenuProductModelWrapperUseCaseProvider = jVar;
        this.getZeroMenuProductsRecyclerModelUseCaseProvider = jVar2;
    }

    public static MobileOrderSubMenuModule_ProvideSubMenuUseCasesFactory create(MobileOrderSubMenuModule mobileOrderSubMenuModule, j<GetSubMenuProductModelWrapperUseCaseImpl> jVar, j<GetZeroMenuProductsRecyclerModelUseCaseImpl> jVar2) {
        return new MobileOrderSubMenuModule_ProvideSubMenuUseCasesFactory(mobileOrderSubMenuModule, jVar, jVar2);
    }

    public static MobileOrderSubMenuUseCases provideSubMenuUseCases(MobileOrderSubMenuModule mobileOrderSubMenuModule, GetSubMenuProductModelWrapperUseCaseImpl getSubMenuProductModelWrapperUseCaseImpl, GetZeroMenuProductsRecyclerModelUseCaseImpl getZeroMenuProductsRecyclerModelUseCaseImpl) {
        return (MobileOrderSubMenuUseCases) i.e(mobileOrderSubMenuModule.provideSubMenuUseCases(getSubMenuProductModelWrapperUseCaseImpl, getZeroMenuProductsRecyclerModelUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderSubMenuUseCases m215get() {
        return provideSubMenuUseCases(this.module, (GetSubMenuProductModelWrapperUseCaseImpl) this.getSubMenuProductModelWrapperUseCaseProvider.get(), (GetZeroMenuProductsRecyclerModelUseCaseImpl) this.getZeroMenuProductsRecyclerModelUseCaseProvider.get());
    }
}
