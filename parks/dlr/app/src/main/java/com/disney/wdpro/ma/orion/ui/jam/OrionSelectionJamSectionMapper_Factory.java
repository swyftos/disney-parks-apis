package com.disney.wdpro.ma.orion.ui.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.jam.commons.providers.OrionGuestDefaultSortingProvider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionJamSectionMapper_Factory implements tk0.e<OrionSelectionJamSectionMapper> {
    private final j<o> crashHelperProvider;
    private final j<OrionGuestDefaultSortingProvider> sortingProvider;

    private OrionSelectionJamSectionMapper_Factory(j<OrionGuestDefaultSortingProvider> jVar, j<o> jVar2) {
        this.sortingProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionSelectionJamSectionMapper_Factory create(j<OrionGuestDefaultSortingProvider> jVar, j<o> jVar2) {
        return new OrionSelectionJamSectionMapper_Factory(jVar, jVar2);
    }

    public static OrionSelectionJamSectionMapper newInstance(OrionGuestDefaultSortingProvider orionGuestDefaultSortingProvider, o oVar) {
        return new OrionSelectionJamSectionMapper(orionGuestDefaultSortingProvider, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectionJamSectionMapper m451get() {
        return newInstance((OrionGuestDefaultSortingProvider) this.sortingProvider.get(), (o) this.crashHelperProvider.get());
    }
}
