package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.data.CleanManager;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ResortCheckInRepository;
import com.disney.wdpro.eservices_ui.olci.utils.RealTimeHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInViewmodel_Factory implements e<ResortCheckInViewmodel> {
    private final j<CleanManager> cleanManagerProvider;
    private final j<PaymentManager> paymentManagerProvider;
    private final j<RealTimeHelper> realTimeHelperProvider;
    private final j<ResortCheckInRepository> resortCheckInRepositoryProvider;

    private ResortCheckInViewmodel_Factory(j<RealTimeHelper> jVar, j<ResortCheckInRepository> jVar2, j<CleanManager> jVar3, j<PaymentManager> jVar4) {
        this.realTimeHelperProvider = jVar;
        this.resortCheckInRepositoryProvider = jVar2;
        this.cleanManagerProvider = jVar3;
        this.paymentManagerProvider = jVar4;
    }

    public static ResortCheckInViewmodel_Factory create(j<RealTimeHelper> jVar, j<ResortCheckInRepository> jVar2, j<CleanManager> jVar3, j<PaymentManager> jVar4) {
        return new ResortCheckInViewmodel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResortCheckInViewmodel newInstance(RealTimeHelper realTimeHelper, ResortCheckInRepository resortCheckInRepository, CleanManager cleanManager, PaymentManager paymentManager) {
        return new ResortCheckInViewmodel(realTimeHelper, resortCheckInRepository, cleanManager, paymentManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCheckInViewmodel m373get() {
        return newInstance((RealTimeHelper) this.realTimeHelperProvider.get(), (ResortCheckInRepository) this.resortCheckInRepositoryProvider.get(), (CleanManager) this.cleanManagerProvider.get(), (PaymentManager) this.paymentManagerProvider.get());
    }
}
