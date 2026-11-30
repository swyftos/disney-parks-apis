package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.legal.OrionPamOneClickLegalViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.legal.OrionPamOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamOneClickPaymentFragment_MembersInjector implements im0.b<OrionPamOneClickPaymentFragment> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<OrionPamOneClickCheckoutViewWrapper> checkoutViewProvider;
    private final jm0.j<OrionPamOneClickInlineLoaderViewWrapper> inlineLoaderViewProvider;
    private final jm0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> legalTermsViewModelFactoryProvider;
    private final jm0.j<OrionPamOneClickLegalTermsViewWrapper> legalTermsViewProvider;
    private final jm0.j<OrionPamNewRelicReporter> orionPamNewRelicReporterProvider;
    private final jm0.j<OrionPamPaymentBtnFragment> paymentBtnFragmentProvider;
    private final jm0.j<OrionPamOneClickTransitionStateMachine> transitionStateMachineProvider;
    private final jm0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final jm0.j<MAViewModelFactory<OrionPamOneClickViewModel>> viewModelFactoryProvider;

    private OrionPamOneClickPaymentFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionPamOneClickViewModel>> jVar, jm0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> jVar2, jm0.j<OrionPamPaymentBtnFragment> jVar3, jm0.j<OrionPamOneClickCheckoutViewWrapper> jVar4, jm0.j<OrionPamOneClickInlineLoaderViewWrapper> jVar5, jm0.j<OrionPamOneClickLegalTermsViewWrapper> jVar6, jm0.j<OrionPamOneClickTransitionStateMachine> jVar7, jm0.j<StickyEventBus> jVar8, jm0.j<UniversalCheckoutDataManager> jVar9, jm0.j<OrionPamNewRelicReporter> jVar10, jm0.j<AuthenticationManager> jVar11) {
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

    public static im0.b<OrionPamOneClickPaymentFragment> create(jm0.j<MAViewModelFactory<OrionPamOneClickViewModel>> jVar, jm0.j<MAViewModelFactory<OrionPamOneClickLegalViewModel>> jVar2, jm0.j<OrionPamPaymentBtnFragment> jVar3, jm0.j<OrionPamOneClickCheckoutViewWrapper> jVar4, jm0.j<OrionPamOneClickInlineLoaderViewWrapper> jVar5, jm0.j<OrionPamOneClickLegalTermsViewWrapper> jVar6, jm0.j<OrionPamOneClickTransitionStateMachine> jVar7, jm0.j<StickyEventBus> jVar8, jm0.j<UniversalCheckoutDataManager> jVar9, jm0.j<OrionPamNewRelicReporter> jVar10, jm0.j<AuthenticationManager> jVar11) {
        return new OrionPamOneClickPaymentFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAuthenticationManager(OrionPamOneClickPaymentFragment orionPamOneClickPaymentFragment, AuthenticationManager authenticationManager) {
        orionPamOneClickPaymentFragment.authenticationManager = authenticationManager;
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
        injectAuthenticationManager(orionPamOneClickPaymentFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
