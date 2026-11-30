package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideGuestNameFormatterFactory implements e<GuestNameFormatter> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final MANonStandardDetailsFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private MANonStandardDetailsFragmentModule_ProvideGuestNameFormatterFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        this.module = mANonStandardDetailsFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static MANonStandardDetailsFragmentModule_ProvideGuestNameFormatterFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        return new MANonStandardDetailsFragmentModule_ProvideGuestNameFormatterFactory(mANonStandardDetailsFragmentModule, jVar, jVar2);
    }

    public static GuestNameFormatter provideGuestNameFormatter(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, n nVar, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return (GuestNameFormatter) i.e(mANonStandardDetailsFragmentModule.provideGuestNameFormatter(nVar, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestNameFormatter m89get() {
        return provideGuestNameFormatter(this.module, (n) this.parkAppConfigurationProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
