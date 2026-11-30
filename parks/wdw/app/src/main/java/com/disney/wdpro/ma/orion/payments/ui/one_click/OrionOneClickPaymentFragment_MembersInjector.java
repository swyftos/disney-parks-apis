package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.legal.OrionOneClickLegalViewModel;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.OrionOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes11.dex */
public final class OrionOneClickPaymentFragment_MembersInjector implements im0.b<OrionOneClickPaymentFragment> {
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<OrionOneClickCheckoutViewWrapper> checkoutViewProvider;
    private final jm0.j<OrionOneClickInlineLoaderViewWrapper> inlineLoaderViewProvider;
    private final jm0.j<MAViewModelFactory<OrionOneClickLegalViewModel>> legalTermsViewModelFactoryProvider;
    private final jm0.j<OrionOneClickLegalTermsViewWrapper> legalTermsViewProvider;
    private final jm0.j<OrionPaymentBtnFragment> paymentBtnFragmentProvider;
    private final jm0.j<OrionOneClickTransitionStateMachine> transitionStateMachineProvider;
    private final jm0.j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;
    private final jm0.j<MAViewModelFactory<OrionOneClickViewModel>> viewModelFactoryProvider;

    private OrionOneClickPaymentFragment_MembersInjector(jm0.j<MAViewModelFactory<OrionOneClickViewModel>> jVar, jm0.j<MAViewModelFactory<OrionOneClickLegalViewModel>> jVar2, jm0.j<OrionPaymentBtnFragment> jVar3, jm0.j<OrionOneClickCheckoutViewWrapper> jVar4, jm0.j<OrionOneClickInlineLoaderViewWrapper> jVar5, jm0.j<OrionOneClickLegalTermsViewWrapper> jVar6, jm0.j<OrionOneClickTransitionStateMachine> jVar7, jm0.j<StickyEventBus> jVar8, jm0.j<UniversalCheckoutDataManager> jVar9) {
        this.viewModelFactoryProvider = jVar;
        this.legalTermsViewModelFactoryProvider = jVar2;
        this.paymentBtnFragmentProvider = jVar3;
        this.checkoutViewProvider = jVar4;
        this.inlineLoaderViewProvider = jVar5;
        this.legalTermsViewProvider = jVar6;
        this.transitionStateMachineProvider = jVar7;
        this.busProvider = jVar8;
        this.universalCheckoutDataManagerProvider = jVar9;
    }

    public static im0.b<OrionOneClickPaymentFragment> create(jm0.j<MAViewModelFactory<OrionOneClickViewModel>> jVar, jm0.j<MAViewModelFactory<OrionOneClickLegalViewModel>> jVar2, jm0.j<OrionPaymentBtnFragment> jVar3, jm0.j<OrionOneClickCheckoutViewWrapper> jVar4, jm0.j<OrionOneClickInlineLoaderViewWrapper> jVar5, jm0.j<OrionOneClickLegalTermsViewWrapper> jVar6, jm0.j<OrionOneClickTransitionStateMachine> jVar7, jm0.j<StickyEventBus> jVar8, jm0.j<UniversalCheckoutDataManager> jVar9) {
        return new OrionOneClickPaymentFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectBus(OrionOneClickPaymentFragment orionOneClickPaymentFragment, StickyEventBus stickyEventBus) {
        orionOneClickPaymentFragment.bus = stickyEventBus;
    }

    public static void injectCheckoutView(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickCheckoutViewWrapper orionOneClickCheckoutViewWrapper) {
        orionOneClickPaymentFragment.checkoutView = orionOneClickCheckoutViewWrapper;
    }

    public static void injectInlineLoaderView(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickInlineLoaderViewWrapper orionOneClickInlineLoaderViewWrapper) {
        orionOneClickPaymentFragment.inlineLoaderView = orionOneClickInlineLoaderViewWrapper;
    }

    public static void injectLegalTermsView(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickLegalTermsViewWrapper orionOneClickLegalTermsViewWrapper) {
        orionOneClickPaymentFragment.legalTermsView = orionOneClickLegalTermsViewWrapper;
    }

    public static void injectLegalTermsViewModelFactory(OrionOneClickPaymentFragment orionOneClickPaymentFragment, MAViewModelFactory<OrionOneClickLegalViewModel> mAViewModelFactory) {
        orionOneClickPaymentFragment.legalTermsViewModelFactory = mAViewModelFactory;
    }

    public static void injectPaymentBtnFragment(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionPaymentBtnFragment orionPaymentBtnFragment) {
        orionOneClickPaymentFragment.paymentBtnFragment = orionPaymentBtnFragment;
    }

    public static void injectTransitionStateMachine(OrionOneClickPaymentFragment orionOneClickPaymentFragment, OrionOneClickTransitionStateMachine orionOneClickTransitionStateMachine) {
        orionOneClickPaymentFragment.transitionStateMachine = orionOneClickTransitionStateMachine;
    }

    public static void injectUniversalCheckoutDataManager(OrionOneClickPaymentFragment orionOneClickPaymentFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        orionOneClickPaymentFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public static void injectViewModelFactory(OrionOneClickPaymentFragment orionOneClickPaymentFragment, MAViewModelFactory<OrionOneClickViewModel> mAViewModelFactory) {
        orionOneClickPaymentFragment.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionOneClickPaymentFragment orionOneClickPaymentFragment) {
        injectViewModelFactory(orionOneClickPaymentFragment, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectLegalTermsViewModelFactory(orionOneClickPaymentFragment, (MAViewModelFactory) this.legalTermsViewModelFactoryProvider.get());
        injectPaymentBtnFragment(orionOneClickPaymentFragment, (OrionPaymentBtnFragment) this.paymentBtnFragmentProvider.get());
        injectCheckoutView(orionOneClickPaymentFragment, (OrionOneClickCheckoutViewWrapper) this.checkoutViewProvider.get());
        injectInlineLoaderView(orionOneClickPaymentFragment, (OrionOneClickInlineLoaderViewWrapper) this.inlineLoaderViewProvider.get());
        injectLegalTermsView(orionOneClickPaymentFragment, (OrionOneClickLegalTermsViewWrapper) this.legalTermsViewProvider.get());
        injectTransitionStateMachine(orionOneClickPaymentFragment, (OrionOneClickTransitionStateMachine) this.transitionStateMachineProvider.get());
        injectBus(orionOneClickPaymentFragment, (StickyEventBus) this.busProvider.get());
        injectUniversalCheckoutDataManager(orionOneClickPaymentFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
    }
}
