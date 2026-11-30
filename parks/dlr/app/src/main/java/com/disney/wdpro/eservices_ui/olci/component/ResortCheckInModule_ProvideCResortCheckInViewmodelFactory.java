package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.data.CleanManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import com.disney.wdpro.eservices_ui.olci.utils.RealTimeHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCResortCheckInViewmodelFactory implements e<r1> {
    private final j<CleanManager> cleanManagerProvider;
    private final ResortCheckInModule module;
    private final j<PaymentManager> paymentManagerProvider;
    private final j<RealTimeHelper> realTimeHelperProvider;
    private final j<ResortCheckInRepository> resortCheckInRepositoryProvider;

    private ResortCheckInModule_ProvideCResortCheckInViewmodelFactory(ResortCheckInModule resortCheckInModule, j<RealTimeHelper> jVar, j<ResortCheckInRepository> jVar2, j<CleanManager> jVar3, j<PaymentManager> jVar4) {
        this.module = resortCheckInModule;
        this.realTimeHelperProvider = jVar;
        this.resortCheckInRepositoryProvider = jVar2;
        this.cleanManagerProvider = jVar3;
        this.paymentManagerProvider = jVar4;
    }

    public static ResortCheckInModule_ProvideCResortCheckInViewmodelFactory create(ResortCheckInModule resortCheckInModule, j<RealTimeHelper> jVar, j<ResortCheckInRepository> jVar2, j<CleanManager> jVar3, j<PaymentManager> jVar4) {
        return new ResortCheckInModule_ProvideCResortCheckInViewmodelFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4);
    }

    public static r1 provideCResortCheckInViewmodel(ResortCheckInModule resortCheckInModule, RealTimeHelper realTimeHelper, ResortCheckInRepository resortCheckInRepository, CleanManager cleanManager, PaymentManager paymentManager) {
        return (r1) i.e(resortCheckInModule.provideCResortCheckInViewmodel(realTimeHelper, resortCheckInRepository, cleanManager, paymentManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m101get() {
        return provideCResortCheckInViewmodel(this.module, (RealTimeHelper) this.realTimeHelperProvider.get(), (ResortCheckInRepository) this.resortCheckInRepositoryProvider.get(), (CleanManager) this.cleanManagerProvider.get(), (PaymentManager) this.paymentManagerProvider.get());
    }
}
