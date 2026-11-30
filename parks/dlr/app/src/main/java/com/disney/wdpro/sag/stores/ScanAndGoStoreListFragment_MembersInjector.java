package com.disney.wdpro.sag.stores;

import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreListAdapter;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScanAndGoStoreListFragment_MembersInjector implements sk0.b<ScanAndGoStoreListFragment> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final tk0.j<IdentityManager> identityManagerProvider;
    private final tk0.j<l> locationMonitorProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<StickyEventBus> stickyEventBusProvider;
    private final tk0.j<ScanAndGoStoreListAdapter> storeListAdapterProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel>> viewModelFactoryProvider;

    private ScanAndGoStoreListFragment_MembersInjector(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<ScanAndGoStoreListAdapter> jVar5, tk0.j<com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel>> jVar6, tk0.j<l> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<StickyEventBus> jVar9) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.storeListAdapterProvider = jVar5;
        this.viewModelFactoryProvider = jVar6;
        this.locationMonitorProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.stickyEventBusProvider = jVar9;
    }

    public static sk0.b<ScanAndGoStoreListFragment> create(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<ScanAndGoStoreListAdapter> jVar5, tk0.j<com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel>> jVar6, tk0.j<l> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<StickyEventBus> jVar9) {
        return new ScanAndGoStoreListFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectCrashHelper(ScanAndGoStoreListFragment scanAndGoStoreListFragment, ScanAndGoCrashHelper scanAndGoCrashHelper) {
        scanAndGoStoreListFragment.crashHelper = scanAndGoCrashHelper;
    }

    public static void injectLocationMonitor(ScanAndGoStoreListFragment scanAndGoStoreListFragment, l lVar) {
        scanAndGoStoreListFragment.locationMonitor = lVar;
    }

    public static void injectStickyEventBus(ScanAndGoStoreListFragment scanAndGoStoreListFragment, StickyEventBus stickyEventBus) {
        scanAndGoStoreListFragment.stickyEventBus = stickyEventBus;
    }

    public static void injectStoreListAdapter(ScanAndGoStoreListFragment scanAndGoStoreListFragment, ScanAndGoStoreListAdapter scanAndGoStoreListAdapter) {
        scanAndGoStoreListFragment.storeListAdapter = scanAndGoStoreListAdapter;
    }

    public static void injectViewModelFactory(ScanAndGoStoreListFragment scanAndGoStoreListFragment, com.disney.wdpro.fnb.commons.k<ScanAndGoStoreListViewModel> kVar) {
        scanAndGoStoreListFragment.viewModelFactory = kVar;
    }

    public void injectMembers(ScanAndGoStoreListFragment scanAndGoStoreListFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(scanAndGoStoreListFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(scanAndGoStoreListFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(scanAndGoStoreListFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(scanAndGoStoreListFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectStoreListAdapter(scanAndGoStoreListFragment, (ScanAndGoStoreListAdapter) this.storeListAdapterProvider.get());
        injectViewModelFactory(scanAndGoStoreListFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectLocationMonitor(scanAndGoStoreListFragment, (l) this.locationMonitorProvider.get());
        injectCrashHelper(scanAndGoStoreListFragment, (ScanAndGoCrashHelper) this.crashHelperProvider.get());
        injectStickyEventBus(scanAndGoStoreListFragment, (StickyEventBus) this.stickyEventBusProvider.get());
    }
}
