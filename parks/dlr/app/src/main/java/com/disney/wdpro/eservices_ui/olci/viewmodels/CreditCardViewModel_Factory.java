package com.disney.wdpro.eservices_ui.olci.viewmodels;

import com.disney.wdpro.eservices_ui.olci.data.PaymentManager;
import com.disney.wdpro.eservices_ui.olci.domain.repository.CreditCardRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CreditCardViewModel_Factory implements e<CreditCardViewModel> {
    private final j<CreditCardRepository> creditCardRepositoryProvider;
    private final j<PaymentManager> paymentManagerProvider;

    private CreditCardViewModel_Factory(j<CreditCardRepository> jVar, j<PaymentManager> jVar2) {
        this.creditCardRepositoryProvider = jVar;
        this.paymentManagerProvider = jVar2;
    }

    public static CreditCardViewModel_Factory create(j<CreditCardRepository> jVar, j<PaymentManager> jVar2) {
        return new CreditCardViewModel_Factory(jVar, jVar2);
    }

    public static CreditCardViewModel newInstance(CreditCardRepository creditCardRepository, PaymentManager paymentManager) {
        return new CreditCardViewModel(creditCardRepository, paymentManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CreditCardViewModel m369get() {
        return newInstance((CreditCardRepository) this.creditCardRepositoryProvider.get(), (PaymentManager) this.paymentManagerProvider.get());
    }
}
