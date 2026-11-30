package com.disney.wdpro.paymentsui.activities;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class WalletMergeActivity_MembersInjector implements im0.b<WalletMergeActivity> {
    private final j<en.a> decryptionHandlerProvider;
    private final j<PaymentsEnvironment> envProvider;
    private final j<PaymentViewModelFactory> viewModelFactoryProvider;

    private WalletMergeActivity_MembersInjector(j<PaymentsEnvironment> jVar, j<PaymentViewModelFactory> jVar2, j<en.a> jVar3) {
        this.envProvider = jVar;
        this.viewModelFactoryProvider = jVar2;
        this.decryptionHandlerProvider = jVar3;
    }

    public static im0.b<WalletMergeActivity> create(j<PaymentsEnvironment> jVar, j<PaymentViewModelFactory> jVar2, j<en.a> jVar3) {
        return new WalletMergeActivity_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectDecryptionHandler(WalletMergeActivity walletMergeActivity, en.a aVar) {
        walletMergeActivity.decryptionHandler = aVar;
    }

    public static void injectEnv(WalletMergeActivity walletMergeActivity, PaymentsEnvironment paymentsEnvironment) {
        walletMergeActivity.env = paymentsEnvironment;
    }

    public static void injectViewModelFactory(WalletMergeActivity walletMergeActivity, PaymentViewModelFactory paymentViewModelFactory) {
        walletMergeActivity.viewModelFactory = paymentViewModelFactory;
    }

    public void injectMembers(WalletMergeActivity walletMergeActivity) {
        injectEnv(walletMergeActivity, (PaymentsEnvironment) this.envProvider.get());
        injectViewModelFactory(walletMergeActivity, (PaymentViewModelFactory) this.viewModelFactoryProvider.get());
        injectDecryptionHandler(walletMergeActivity, (en.a) this.decryptionHandlerProvider.get());
    }
}
