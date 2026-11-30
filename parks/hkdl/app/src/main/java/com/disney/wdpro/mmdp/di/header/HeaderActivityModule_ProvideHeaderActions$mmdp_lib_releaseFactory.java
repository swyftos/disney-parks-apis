package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderViewModel;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class HeaderActivityModule_ProvideHeaderActions$mmdp_lib_releaseFactory implements e<HeaderActions> {
    private final j<ViewModelFactory<HeaderViewModel>> factoryProvider;
    private final HeaderActivityModule module;

    private HeaderActivityModule_ProvideHeaderActions$mmdp_lib_releaseFactory(HeaderActivityModule headerActivityModule, j<ViewModelFactory<HeaderViewModel>> jVar) {
        this.module = headerActivityModule;
        this.factoryProvider = jVar;
    }

    public static HeaderActivityModule_ProvideHeaderActions$mmdp_lib_releaseFactory create(HeaderActivityModule headerActivityModule, j<ViewModelFactory<HeaderViewModel>> jVar) {
        return new HeaderActivityModule_ProvideHeaderActions$mmdp_lib_releaseFactory(headerActivityModule, jVar);
    }

    public static HeaderActions provideHeaderActions$mmdp_lib_release(HeaderActivityModule headerActivityModule, ViewModelFactory<HeaderViewModel> viewModelFactory) {
        return (HeaderActions) i.e(headerActivityModule.provideHeaderActions$mmdp_lib_release(viewModelFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HeaderActions m171get() {
        return provideHeaderActions$mmdp_lib_release(this.module, (ViewModelFactory) this.factoryProvider.get());
    }
}
