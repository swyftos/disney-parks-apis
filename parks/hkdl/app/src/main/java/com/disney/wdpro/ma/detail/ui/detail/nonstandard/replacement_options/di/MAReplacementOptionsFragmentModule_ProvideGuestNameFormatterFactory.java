package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsFragmentModule_ProvideGuestNameFormatterFactory implements e<GuestNameFormatter> {
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final MAReplacementOptionsFragmentModule module;
    private final j<n> parkAppConfigurationProvider;

    private MAReplacementOptionsFragmentModule_ProvideGuestNameFormatterFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        this.module = mAReplacementOptionsFragmentModule;
        this.parkAppConfigurationProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static MAReplacementOptionsFragmentModule_ProvideGuestNameFormatterFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, j<n> jVar, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar2) {
        return new MAReplacementOptionsFragmentModule_ProvideGuestNameFormatterFactory(mAReplacementOptionsFragmentModule, jVar, jVar2);
    }

    public static GuestNameFormatter provideGuestNameFormatter(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule, n nVar, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return (GuestNameFormatter) i.e(mAReplacementOptionsFragmentModule.provideGuestNameFormatter(nVar, magicAccessDynamicData));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuestNameFormatter m128get() {
        return provideGuestNameFormatter(this.module, (n) this.parkAppConfigurationProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
