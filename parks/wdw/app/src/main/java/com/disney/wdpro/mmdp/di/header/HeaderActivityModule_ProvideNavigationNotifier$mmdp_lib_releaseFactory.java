package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifier;
import com.disney.wdpro.mmdp.common.navigation.MmdpBackNavigationNotifierImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class HeaderActivityModule_ProvideNavigationNotifier$mmdp_lib_releaseFactory implements e<MmdpBackNavigationNotifier> {
    private final HeaderActivityModule module;
    private final j<MmdpBackNavigationNotifierImpl> navigationNotifierProvider;

    private HeaderActivityModule_ProvideNavigationNotifier$mmdp_lib_releaseFactory(HeaderActivityModule headerActivityModule, j<MmdpBackNavigationNotifierImpl> jVar) {
        this.module = headerActivityModule;
        this.navigationNotifierProvider = jVar;
    }

    public static HeaderActivityModule_ProvideNavigationNotifier$mmdp_lib_releaseFactory create(HeaderActivityModule headerActivityModule, j<MmdpBackNavigationNotifierImpl> jVar) {
        return new HeaderActivityModule_ProvideNavigationNotifier$mmdp_lib_releaseFactory(headerActivityModule, jVar);
    }

    public static MmdpBackNavigationNotifier provideNavigationNotifier$mmdp_lib_release(HeaderActivityModule headerActivityModule, MmdpBackNavigationNotifierImpl mmdpBackNavigationNotifierImpl) {
        return (MmdpBackNavigationNotifier) i.e(headerActivityModule.provideNavigationNotifier$mmdp_lib_release(mmdpBackNavigationNotifierImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpBackNavigationNotifier m172get() {
        return provideNavigationNotifier$mmdp_lib_release(this.module, (MmdpBackNavigationNotifierImpl) this.navigationNotifierProvider.get());
    }
}
