package com.disney.wdpro.eservices_ui.olci.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCreditCardViewModelFactory implements e<r1> {
    private final j<CreditCardRepository> creditCardRepositoryProvider;
    private final ResortCheckInModule module;
    private final j<PaymentManager> paymentManagerProvider;

    private ResortCheckInModule_ProvideCreditCardViewModelFactory(ResortCheckInModule resortCheckInModule, j<CreditCardRepository> jVar, j<PaymentManager> jVar2) {
        this.module = resortCheckInModule;
        this.creditCardRepositoryProvider = jVar;
        this.paymentManagerProvider = jVar2;
    }

    public static ResortCheckInModule_ProvideCreditCardViewModelFactory create(ResortCheckInModule resortCheckInModule, j<CreditCardRepository> jVar, j<PaymentManager> jVar2) {
        return new ResortCheckInModule_ProvideCreditCardViewModelFactory(resortCheckInModule, jVar, jVar2);
    }

    public static r1 provideCreditCardViewModel(ResortCheckInModule resortCheckInModule, CreditCardRepository creditCardRepository, PaymentManager paymentManager) {
        return (r1) i.e(resortCheckInModule.provideCreditCardViewModel(creditCardRepository, paymentManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m111get() {
        return provideCreditCardViewModel(this.module, (CreditCardRepository) this.creditCardRepositoryProvider.get(), (PaymentManager) this.paymentManagerProvider.get());
    }
}
