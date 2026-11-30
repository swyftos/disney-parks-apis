package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigator;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation.MARedeemScreenNavigatorImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideRedeemScreenNavigatorFactory implements e<MARedeemScreenNavigator> {
    private final j<MARedeemScreenNavigatorImpl> implProvider;
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideRedeemScreenNavigatorFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MARedeemScreenNavigatorImpl> jVar) {
        this.module = mANonStandardDetailsFragmentModule;
        this.implProvider = jVar;
    }

    public static MANonStandardDetailsFragmentModule_ProvideRedeemScreenNavigatorFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, j<MARedeemScreenNavigatorImpl> jVar) {
        return new MANonStandardDetailsFragmentModule_ProvideRedeemScreenNavigatorFactory(mANonStandardDetailsFragmentModule, jVar);
    }

    public static MARedeemScreenNavigator provideRedeemScreenNavigator(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule, MARedeemScreenNavigatorImpl mARedeemScreenNavigatorImpl) {
        return (MARedeemScreenNavigator) i.e(mANonStandardDetailsFragmentModule.provideRedeemScreenNavigator(mARedeemScreenNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedeemScreenNavigator m94get() {
        return provideRedeemScreenNavigator(this.module, (MARedeemScreenNavigatorImpl) this.implProvider.get());
    }
}
