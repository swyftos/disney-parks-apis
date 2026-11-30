package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.legal.OrionPamOneClickLegalViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.OrionPamOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragment_MembersInjector implements sk0.b<OrionPamOneClickPaymentFragment> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<OrionPamOneClickCheckoutViewWrapper> checkoutViewProvider;
    private final tk0.j<OrionPamOneClickInlineLoaderViewWrapper> inlineLoaderViewProvider;
    private final tk0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> legalTermsViewModelFactoryProvider;
    private final tk0.j<OrionPamOneClickLegalTermsViewWrapper> legalTermsViewProvider;
    private final tk0.j<OrionPamNewRelicReporter> orionPamNewRelicReporterProvider;
    private final tk0.j<OrionPamPaymentBtnFragment> paymentBtnFragmentProvider;
    private final tk0.j<OrionPamOneClickTransitionStateMachine> transitionStateMachineProvider;
    private final tk0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final tk0.j<MAViewModelFactory<OrionPamOneClickViewModel>> viewModelFactoryProvider;

    private OrionPamOneClickPaymentFragment_MembersInjector(tk0.j<MAViewModelFactory<OrionPamOneClickViewModel>> jVar, tk0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> jVar2, tk0.j<OrionPamPaymentBtnFragment> jVar3, tk0.j<OrionPamOneClickCheckoutViewWrapper> jVar4, tk0.j<OrionPamOneClickInlineLoaderViewWrapper> jVar5, tk0.j<OrionPamOneClickLegalTermsViewWrapper> jVar6, tk0.j<OrionPamOneClickTransitionStateMachine> jVar7, tk0.j<StickyEventBus> jVar8, tk0.j<UniversalCheckoutDataManager> jVar9, tk0.j<OrionPamNewRelicReporter> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11) {
        this.viewModelFactoryProvider = jVar;
        this.legalTermsViewModelFactoryProvider = jVar2;
        this.paymentBtnFragmentProvider = jVar3;
        this.checkoutViewProvider = jVar4;
        this.inlineLoaderViewProvider = jVar5;
        this.legalTermsViewProvider = jVar6;
        this.transitionStateMachineProvider = jVar7;
        this.busProvider = jVar8;
        this.universalCheckoutDataManagerProvider = jVar9;
        this.orionPamNewRelicReporterProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
    }

    public static sk0.b<OrionPamOneClickPaymentFragment> create(tk0.j<MAViewModelFactory<OrionPamOneClickViewModel>> jVar, tk0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> jVar2, tk0.j<OrionPamPaymentBtnFragment> jVar3, tk0.j<OrionPamOneClickCheckoutViewWrapper> jVar4, tk0.j<OrionPamOneClickInlineLoaderViewWrapper> jVar5, tk0.j<OrionPamOneClickLegalTermsViewWrapper> jVar6, tk0.j<OrionPamOneClickTransitionStateMachine> jVar7, tk0.j<StickyEventBus> jVar8, tk0.j<UniversalCheckoutDataManager> jVar9, tk0.j<OrionPamNewRelicReporter> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11) {
        return new OrionPamOneClickPaymentFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAuthenticationManager(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, com.disney.wdpro.httpclient.authentication.f fVar) {
        orionPamOneClickPaymentFragment.authenticationManager = fVar;
    }

    public static void injectBus(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, StickyEventBus stickyEventBus) {
        orionPamOneClickPaymentFragment.bus = stickyEventBus;
    }

    public static void injectCheckoutView(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamOneClickCheckoutViewWrapper orionPamOneClickCheckoutViewWrapper) {
        orionPamOneClickPaymentFragment.checkoutView = orionPamOneClickCheckoutViewWrapper;
    }

    public static void injectInlineLoaderView(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamOneClickInlineLoaderViewWrapper orionPamOneClickInlineLoaderViewWrapper) {
        orionPamOneClickPaymentFragment.inlineLoaderView = orionPamOneClickInlineLoaderViewWrapper;
    }

    public static void injectLegalTermsView(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamOneClickLegalTermsViewWrapper orionPamOneClickLegalTermsViewWrapper) {
        orionPamOneClickPaymentFragment.legalTermsView = orionPamOneClickLegalTermsViewWrapper;
    }

    public static void injectLegalTermsViewModelFactory(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, MAViewModelFactory<OrionPamOneClickLegalViewModel> mAViewModelFactory) {
        orionPamOneClickPaymentFragment.legalTermsViewModelFactory = mAViewModelFactory;
    }

    public static void injectOrionPamNewRelicReporter(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamNewRelicReporter orionPamNewRelicReporter) {
        orionPamOneClickPaymentFragment.orionPamNewRelicReporter = orionPamNewRelicReporter;
    }

    public static void injectPaymentBtnFragment(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamPaymentBtnFragment orionPamPaymentBtnFragment) {
        orionPamOneClickPaymentFragment.paymentBtnFragment = orionPamPaymentBtnFragment;
    }

    public static void injectTransitionStateMachine(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, OrionPamOneClickTransitionStateMachine orionPamOneClickTransitionStateMachine) {
        orionPamOneClickPaymentFragment.transitionStateMachine = orionPamOneClickTransitionStateMachine;
    }

    public static void injectUniversalCheckoutDataManager(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionPamOneClickPaymentFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, MAViewModelFactory<OrionPamOneClickViewModel> mAViewModelFactory) {
        orionPamOneClickPaymentFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment) {
        injectViewModelFactory(orionPamOneClickPaymentFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectLegalTermsViewModelFactory(orionPamOneClickPaymentFragment, (MAViewModelFactory) this.legalTermsViewModelFactoryProvider.get());
        injectPaymentBtnFragment(orionPamOneClickPaymentFragment, (OrionPamPaymentBtnFragment) this.paymentBtnFragmentProvider.get());
        injectCheckoutView(orionPamOneClickPaymentFragment, (OrionPamOneClickCheckoutViewWrapper) this.checkoutViewProvider.get());
        injectInlineLoaderView(orionPamOneClickPaymentFragment, (OrionPamOneClickInlineLoaderViewWrapper) this.inlineLoaderViewProvider.get());
        injectLegalTermsView(orionPamOneClickPaymentFragment, (OrionPamOneClickLegalTermsViewWrapper) this.legalTermsViewProvider.get());
        injectTransitionStateMachine(orionPamOneClickPaymentFragment, (OrionPamOneClickTransitionStateMachine) this.transitionStateMachineProvider.get());
        injectBus(orionPamOneClickPaymentFragment, (StickyEventBus) this.busProvider.get());
        injectUniversalCheckoutDataManager(orionPamOneClickPaymentFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
        injectOrionPamNewRelicReporter(orionPamOneClickPaymentFragment, (OrionPamNewRelicReporter) this.orionPamNewRelicReporterProvider.get());
        injectAuthenticationManager(orionPamOneClickPaymentFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
