package com.disney.wdpro.ma.support.authentication.di;

import com.disney.wdpro.ma.support.authentication.MALoginNavigator;
import com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MAAuthenticationModule_ProvideMALoginNavigatorFactory implements e<MALoginNavigator> {
    private final j<MALoginNavigatorImpl> implProvider;
    private final MAAuthenticationModule module;

    private MAAuthenticationModule_ProvideMALoginNavigatorFactory(MAAuthenticationModule mAAuthenticationModule, j<MALoginNavigatorImpl> jVar) {
        this.module = mAAuthenticationModule;
        this.implProvider = jVar;
    }

    public static MAAuthenticationModule_ProvideMALoginNavigatorFactory create(MAAuthenticationModule mAAuthenticationModule, j<MALoginNavigatorImpl> jVar) {
        return new MAAuthenticationModule_ProvideMALoginNavigatorFactory(mAAuthenticationModule, jVar);
    }

    public static MALoginNavigator provideMALoginNavigator(MAAuthenticationModule mAAuthenticationModule, MALoginNavigatorImpl mALoginNavigatorImpl) {
        return (MALoginNavigator) i.e(mAAuthenticationModule.provideMALoginNavigator(mALoginNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MALoginNavigator m2get() {
        return provideMALoginNavigator(this.module, (MALoginNavigatorImpl) this.implProvider.get());
    }
}
