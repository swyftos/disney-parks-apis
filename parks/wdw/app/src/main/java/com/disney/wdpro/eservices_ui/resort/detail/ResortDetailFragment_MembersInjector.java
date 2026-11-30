package com.disney.wdpro.eservices_ui.resort.detail;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.olci.utils.QRValidationUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortDetailFragment_MembersInjector implements im0.b<ResortDetailFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.facilityui.manager.k> facetCategoryConfigProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<QRValidationUtils> qrValidationUtilsProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ResortDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<com.disney.wdpro.facilityui.manager.k> jVar10, j<QRValidationUtils> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.facetCategoryConfigProvider = jVar10;
        this.qrValidationUtilsProvider = jVar11;
    }

    public static im0.b<ResortDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<dagger.android.f<Object>> jVar8, j<u1.c> jVar9, j<com.disney.wdpro.facilityui.manager.k> jVar10, j<QRValidationUtils> jVar11) {
        return new ResortDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectFacetCategoryConfig(ResortDetailFragment resortDetailFragment, com.disney.wdpro.facilityui.manager.k kVar) {
        resortDetailFragment.facetCategoryConfig = kVar;
    }

    public static void injectQrValidationUtils(ResortDetailFragment resortDetailFragment, QRValidationUtils qRValidationUtils) {
        resortDetailFragment.qrValidationUtils = qRValidationUtils;
    }

    public void injectMembers(ResortDetailFragment resortDetailFragment) {
        com.disney.wdpro.commons.g.d(resortDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(resortDetailFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(resortDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(resortDetailFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(resortDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(resortDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(resortDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(resortDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.viewmodels.c.a(resortDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectFacetCategoryConfig(resortDetailFragment, (com.disney.wdpro.facilityui.manager.k) this.facetCategoryConfigProvider.get());
        injectQrValidationUtils(resortDetailFragment, (QRValidationUtils) this.qrValidationUtilsProvider.get());
    }
}
