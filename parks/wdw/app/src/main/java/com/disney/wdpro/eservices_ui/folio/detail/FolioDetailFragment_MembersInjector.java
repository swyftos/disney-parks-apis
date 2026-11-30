package com.disney.wdpro.eservices_ui.folio.detail;

import androidx.lifecycle.u1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.ScrollableLayoutManager;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.FolioAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAccessibilityUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioDetailFragment_MembersInjector implements im0.b<FolioDetailFragment> {
    private final j<FolioAdapter> adapterProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<DisclaimerListener> disclaimerListenerProvider;
    private final j<FolioAccessibilityUtils> folioAccessibilityUtilsProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<ScrollableLayoutManager> scrollableLayoutManagerProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private FolioDetailFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<FolioAdapter> jVar10, j<FolioAccessibilityUtils> jVar11, j<ScrollableLayoutManager> jVar12, j<DisclaimerListener> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.viewModelFactoryProvider = jVar9;
        this.adapterProvider = jVar10;
        this.folioAccessibilityUtilsProvider = jVar11;
        this.scrollableLayoutManagerProvider = jVar12;
        this.disclaimerListenerProvider = jVar13;
    }

    public static im0.b<FolioDetailFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<u1.c> jVar9, j<FolioAdapter> jVar10, j<FolioAccessibilityUtils> jVar11, j<ScrollableLayoutManager> jVar12, j<DisclaimerListener> jVar13) {
        return new FolioDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectAdapter(FolioDetailFragment folioDetailFragment, FolioAdapter folioAdapter) {
        folioDetailFragment.adapter = folioAdapter;
    }

    public static void injectDisclaimerListener(FolioDetailFragment folioDetailFragment, DisclaimerListener disclaimerListener) {
        folioDetailFragment.disclaimerListener = disclaimerListener;
    }

    public static void injectFolioAccessibilityUtils(FolioDetailFragment folioDetailFragment, FolioAccessibilityUtils folioAccessibilityUtils) {
        folioDetailFragment.folioAccessibilityUtils = folioAccessibilityUtils;
    }

    public static void injectScrollableLayoutManager(FolioDetailFragment folioDetailFragment, ScrollableLayoutManager scrollableLayoutManager) {
        folioDetailFragment.scrollableLayoutManager = scrollableLayoutManager;
    }

    public void injectMembers(FolioDetailFragment folioDetailFragment) {
        g.d(folioDetailFragment, (StickyEventBus) this.busProvider.get());
        g.a(folioDetailFragment, (k) this.analyticsHelperProvider.get());
        g.c(folioDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(folioDetailFragment, (o) this.crashHelperProvider.get());
        g.f(folioDetailFragment, (c.b) this.navigationListenerProvider.get());
        g.g(folioDetailFragment, (Optional) this.screenReporterProvider.get());
        g.h(folioDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(folioDetailFragment, (f) this.androidInjectorProvider.get());
        com.disney.wdpro.commons.viewmodels.c.a(folioDetailFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectAdapter(folioDetailFragment, (FolioAdapter) this.adapterProvider.get());
        injectFolioAccessibilityUtils(folioDetailFragment, (FolioAccessibilityUtils) this.folioAccessibilityUtilsProvider.get());
        injectScrollableLayoutManager(folioDetailFragment, (ScrollableLayoutManager) this.scrollableLayoutManagerProvider.get());
        injectDisclaimerListener(folioDetailFragment, (DisclaimerListener) this.disclaimerListenerProvider.get());
    }
}
