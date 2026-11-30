package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.FacilityDetailsAccessibilityDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideFacilityDetailsDAFactory implements e<c<?, ?>> {
    private final j<FacilityDetailsAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<FacilityDetailsDA> delegateAdapterProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideFacilityDetailsDAFactory(ModifyConfirmModule modifyConfirmModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        this.module = modifyConfirmModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvideFacilityDetailsDAFactory create(ModifyConfirmModule modifyConfirmModule, j<FacilityDetailsDA> jVar, j<FacilityDetailsAccessibilityDA> jVar2) {
        return new ModifyConfirmModule_ProvideFacilityDetailsDAFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideFacilityDetailsDA(ModifyConfirmModule modifyConfirmModule, FacilityDetailsDA facilityDetailsDA, FacilityDetailsAccessibilityDA facilityDetailsAccessibilityDA) {
        return (c) i.e(modifyConfirmModule.provideFacilityDetailsDA(facilityDetailsDA, facilityDetailsAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m313get() {
        return provideFacilityDetailsDA(this.module, (FacilityDetailsDA) this.delegateAdapterProvider.get(), (FacilityDetailsAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
