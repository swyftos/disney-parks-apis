package com.disney.wdpro.dine.mvvm.specialrequests.di;

import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsResourceWrapper;
import com.disney.wdpro.dine.mvvm.specialrequests.SpecialRequestsResourceWrapperImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SpecialRequestsModule_ProvideSpecialRequestResourceWrapperFactory implements e<SpecialRequestsResourceWrapper> {
    private final SpecialRequestsModule module;
    private final j<SpecialRequestsResourceWrapperImpl> specialRequestsResourceWrapperImplProvider;

    private SpecialRequestsModule_ProvideSpecialRequestResourceWrapperFactory(SpecialRequestsModule specialRequestsModule, j<SpecialRequestsResourceWrapperImpl> jVar) {
        this.module = specialRequestsModule;
        this.specialRequestsResourceWrapperImplProvider = jVar;
    }

    public static SpecialRequestsModule_ProvideSpecialRequestResourceWrapperFactory create(SpecialRequestsModule specialRequestsModule, j<SpecialRequestsResourceWrapperImpl> jVar) {
        return new SpecialRequestsModule_ProvideSpecialRequestResourceWrapperFactory(specialRequestsModule, jVar);
    }

    public static SpecialRequestsResourceWrapper provideSpecialRequestResourceWrapper(SpecialRequestsModule specialRequestsModule, SpecialRequestsResourceWrapperImpl specialRequestsResourceWrapperImpl) {
        return (SpecialRequestsResourceWrapper) i.e(specialRequestsModule.provideSpecialRequestResourceWrapper(specialRequestsResourceWrapperImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SpecialRequestsResourceWrapper m542get() {
        return provideSpecialRequestResourceWrapper(this.module, (SpecialRequestsResourceWrapperImpl) this.specialRequestsResourceWrapperImplProvider.get());
    }
}
