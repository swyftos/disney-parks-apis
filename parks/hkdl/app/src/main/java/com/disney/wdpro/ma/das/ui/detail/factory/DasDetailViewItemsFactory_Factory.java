package com.disney.wdpro.ma.das.ui.detail.factory;

import com.disney.wdpro.ma.das.domain.common.DasGuestNameFormatter;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDetailViewItemsFactory_Factory implements e<DasDetailViewItemsFactory> {
    private final j<DasAccessibilityFacetProvider> accessibilityFacetProvider;
    private final j<DasDisplayDateTimeFormatter> dateTimeFormatterProvider;
    private final j<DasFacetRowsFactory> facetRowsFactoryProvider;
    private final j<DasGuestImageAssetHelper> guestImageAssetHelperProvider;
    private final j<DasGuestNameFormatter> guestNameFormatterProvider;
    private final j<DasMapDeeplinkBuilder> mapDeeplinkBuilderProvider;

    private DasDetailViewItemsFactory_Factory(j<DasMapDeeplinkBuilder> jVar, j<DasFacetRowsFactory> jVar2, j<DasAccessibilityFacetProvider> jVar3, j<DasGuestImageAssetHelper> jVar4, j<DasGuestNameFormatter> jVar5, j<DasDisplayDateTimeFormatter> jVar6) {
        this.mapDeeplinkBuilderProvider = jVar;
        this.facetRowsFactoryProvider = jVar2;
        this.accessibilityFacetProvider = jVar3;
        this.guestImageAssetHelperProvider = jVar4;
        this.guestNameFormatterProvider = jVar5;
        this.dateTimeFormatterProvider = jVar6;
    }

    public static DasDetailViewItemsFactory_Factory create(j<DasMapDeeplinkBuilder> jVar, j<DasFacetRowsFactory> jVar2, j<DasAccessibilityFacetProvider> jVar3, j<DasGuestImageAssetHelper> jVar4, j<DasGuestNameFormatter> jVar5, j<DasDisplayDateTimeFormatter> jVar6) {
        return new DasDetailViewItemsFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static DasDetailViewItemsFactory newInstance(DasMapDeeplinkBuilder dasMapDeeplinkBuilder, DasFacetRowsFactory dasFacetRowsFactory, DasAccessibilityFacetProvider dasAccessibilityFacetProvider, DasGuestImageAssetHelper dasGuestImageAssetHelper, DasGuestNameFormatter dasGuestNameFormatter, DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        return new DasDetailViewItemsFactory(dasMapDeeplinkBuilder, dasFacetRowsFactory, dasAccessibilityFacetProvider, dasGuestImageAssetHelper, dasGuestNameFormatter, dasDisplayDateTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDetailViewItemsFactory m191get() {
        return newInstance((DasMapDeeplinkBuilder) this.mapDeeplinkBuilderProvider.get(), (DasFacetRowsFactory) this.facetRowsFactoryProvider.get(), (DasAccessibilityFacetProvider) this.accessibilityFacetProvider.get(), (DasGuestImageAssetHelper) this.guestImageAssetHelperProvider.get(), (DasGuestNameFormatter) this.guestNameFormatterProvider.get(), (DasDisplayDateTimeFormatter) this.dateTimeFormatterProvider.get());
    }
}
