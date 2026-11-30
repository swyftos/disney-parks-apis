package com.disney.wdpro.virtualqueue.ui.create_party;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.SelectLinkedGuestAdapter;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class CreatePartyMainAdapter_Factory_Factory implements dl0.e<CreatePartyMainAdapter.Factory> {
    private final j<FacilityUtils> facilityUtilsProvider;
    private final j<IneligibleGuestAdapter.Factory> ineligibleGuestAdapterFactoryProvider;
    private final j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<SelectLinkedGuestAdapter.Factory> selectLinkedGuestAdapterFactoryProvider;

    private CreatePartyMainAdapter_Factory_Factory(j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        this.linkedGuestUtilsProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.facilityUtilsProvider = jVar3;
        this.selectLinkedGuestAdapterFactoryProvider = jVar4;
        this.ineligibleGuestAdapterFactoryProvider = jVar5;
    }

    public static CreatePartyMainAdapter_Factory_Factory create(j<LinkedGuestUtils> jVar, j<n> jVar2, j<FacilityUtils> jVar3, j<SelectLinkedGuestAdapter.Factory> jVar4, j<IneligibleGuestAdapter.Factory> jVar5) {
        return new CreatePartyMainAdapter_Factory_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static CreatePartyMainAdapter.Factory newInstance(LinkedGuestUtils linkedGuestUtils, n nVar, FacilityUtils facilityUtils, SelectLinkedGuestAdapter.Factory factory, IneligibleGuestAdapter.Factory factory2) {
        return new CreatePartyMainAdapter.Factory(linkedGuestUtils, nVar, facilityUtils, factory, factory2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreatePartyMainAdapter.Factory m261get() {
        return newInstance((LinkedGuestUtils) this.linkedGuestUtilsProvider.get(), (n) this.parkAppConfigurationProvider.get(), (FacilityUtils) this.facilityUtilsProvider.get(), (SelectLinkedGuestAdapter.Factory) this.selectLinkedGuestAdapterFactoryProvider.get(), (IneligibleGuestAdapter.Factory) this.ineligibleGuestAdapterFactoryProvider.get());
    }
}
