package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.guest.OrionGuestEligibilityChecker;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2PurchaseActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory implements e<OrionGuestEligibilityChecker> {
    private final j<OrionGetUserEligibilityUseCase> getUserEligibilityUseCaseProvider;
    private final OrionGeniePlusV2PurchaseActivityModule module;

    private OrionGeniePlusV2PurchaseActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        this.module = orionGeniePlusV2PurchaseActivityModule;
        this.getUserEligibilityUseCaseProvider = jVar;
    }

    public static OrionGeniePlusV2PurchaseActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory create(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, j<OrionGetUserEligibilityUseCase> jVar) {
        return new OrionGeniePlusV2PurchaseActivityModule_ProvideGuestEligibilityChecker$orion_ui_releaseFactory(orionGeniePlusV2PurchaseActivityModule, jVar);
    }

    public static OrionGuestEligibilityChecker provideGuestEligibilityChecker$orion_ui_release(OrionGeniePlusV2PurchaseActivityModule orionGeniePlusV2PurchaseActivityModule, OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase) {
        return (OrionGuestEligibilityChecker) i.e(orionGeniePlusV2PurchaseActivityModule.provideGuestEligibilityChecker$orion_ui_release(orionGetUserEligibilityUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGuestEligibilityChecker m737get() {
        return provideGuestEligibilityChecker$orion_ui_release(this.module, (OrionGetUserEligibilityUseCase) this.getUserEligibilityUseCaseProvider.get());
    }
}
