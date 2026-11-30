package com.disney.wdpro.opp.dine.mvvm.menu.di;

import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuForSpecialHourRecyclerModelMapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuRecyclerModelMapperUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderMenuUseCases;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMenuModule_ProvideMenuUseCasesFactory implements e<MobileOrderMenuUseCases> {
    private final j<FetchMenuUseCase> fetchMenuUseCaseProvider;
    private final j<MenuForSpecialHourRecyclerModelMapperUseCaseImpl> getMenuForSpecialHourUseCaseProvider;
    private final j<MenuRecyclerModelMapperUseCaseImpl> getMenuUseCaseProvider;
    private final MobileOrderMenuModule module;

    private MobileOrderMenuModule_ProvideMenuUseCasesFactory(MobileOrderMenuModule mobileOrderMenuModule, j<MenuForSpecialHourRecyclerModelMapperUseCaseImpl> jVar, j<MenuRecyclerModelMapperUseCaseImpl> jVar2, j<FetchMenuUseCase> jVar3) {
        this.module = mobileOrderMenuModule;
        this.getMenuForSpecialHourUseCaseProvider = jVar;
        this.getMenuUseCaseProvider = jVar2;
        this.fetchMenuUseCaseProvider = jVar3;
    }

    public static MobileOrderMenuModule_ProvideMenuUseCasesFactory create(MobileOrderMenuModule mobileOrderMenuModule, j<MenuForSpecialHourRecyclerModelMapperUseCaseImpl> jVar, j<MenuRecyclerModelMapperUseCaseImpl> jVar2, j<FetchMenuUseCase> jVar3) {
        return new MobileOrderMenuModule_ProvideMenuUseCasesFactory(mobileOrderMenuModule, jVar, jVar2, jVar3);
    }

    public static MobileOrderMenuUseCases provideMenuUseCases(MobileOrderMenuModule mobileOrderMenuModule, MenuForSpecialHourRecyclerModelMapperUseCaseImpl menuForSpecialHourRecyclerModelMapperUseCaseImpl, MenuRecyclerModelMapperUseCaseImpl menuRecyclerModelMapperUseCaseImpl, FetchMenuUseCase fetchMenuUseCase) {
        return (MobileOrderMenuUseCases) i.e(mobileOrderMenuModule.provideMenuUseCases(menuForSpecialHourRecyclerModelMapperUseCaseImpl, menuRecyclerModelMapperUseCaseImpl, fetchMenuUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuUseCases m214get() {
        return provideMenuUseCases(this.module, (MenuForSpecialHourRecyclerModelMapperUseCaseImpl) this.getMenuForSpecialHourUseCaseProvider.get(), (MenuRecyclerModelMapperUseCaseImpl) this.getMenuUseCaseProvider.get(), (FetchMenuUseCase) this.fetchMenuUseCaseProvider.get());
    }
}
