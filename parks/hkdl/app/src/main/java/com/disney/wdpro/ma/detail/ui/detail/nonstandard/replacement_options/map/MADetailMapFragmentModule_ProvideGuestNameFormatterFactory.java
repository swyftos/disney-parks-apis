package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MADetailMapFragmentModule_ProvideGuestNameFormatterFactory implements e<GuestNameFormatter> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final MADetailMapFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private MADetailMapFragmentModule_ProvideGuestNameFormatterFactory(MADetailMapFragmentModule mADetailMapFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        this.module = mADetailMapFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static MADetailMapFragmentModule_ProvideGuestNameFormatterFactory create(MADetailMapFragmentModule mADetailMapFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        return new MADetailMapFragmentModule_ProvideGuestNameFormatterFactory(mADetailMapFragmentModule, jVar, jVar2);
    }

    public static GuestNameFormatter provideGuestNameFormatter(MADetailMapFragmentModule mADetailMapFragmentModule, n nVar, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return (GuestNameFormatter) i.e(mADetailMapFragmentModule.provideGuestNameFormatter(nVar, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestNameFormatter m131get() {
        return provideGuestNameFormatter(this.module, (n) this.parkAppConfigurationProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
