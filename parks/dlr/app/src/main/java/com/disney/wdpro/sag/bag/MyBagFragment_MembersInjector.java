package com.disney.wdpro.sag.bag;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagRecyclerAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagFragment_MembersInjector implements sk0.b<MyBagFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final tk0.j<IdentityManager> identityManagerProvider;
    private final tk0.j<LinearLayoutManager> linearLayoutManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<MyBagRecyclerAdapter> recyclerAdapterProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<MyBagViewModel>> viewModelFactoryProvider;

    private MyBagFragment_MembersInjector(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<MyBagRecyclerAdapter> jVar5, tk0.j<LinearLayoutManager> jVar6, tk0.j<com.disney.wdpro.fnb.commons.k<MyBagViewModel>> jVar7, tk0.j<com.disney.wdpro.commons.monitor.l> jVar8, tk0.j<ScanAndGoCrashHelper> jVar9, tk0.j<com.disney.wdpro.analytics.k> jVar10) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.recyclerAdapterProvider = jVar5;
        this.linearLayoutManagerProvider = jVar6;
        this.viewModelFactoryProvider = jVar7;
        this.locationMonitorProvider = jVar8;
        this.crashHelperProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
    }

    public static sk0.b<MyBagFragment> create(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<MyBagRecyclerAdapter> jVar5, tk0.j<LinearLayoutManager> jVar6, tk0.j<com.disney.wdpro.fnb.commons.k<MyBagViewModel>> jVar7, tk0.j<com.disney.wdpro.commons.monitor.l> jVar8, tk0.j<ScanAndGoCrashHelper> jVar9, tk0.j<com.disney.wdpro.analytics.k> jVar10) {
        return new MyBagFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectAnalyticsHelper(MyBagFragment myBagFragment, com.disney.wdpro.analytics.k kVar) {
        myBagFragment.analyticsHelper = kVar;
    }

    public static void injectCrashHelper(MyBagFragment myBagFragment, ScanAndGoCrashHelper scanAndGoCrashHelper) {
        myBagFragment.crashHelper = scanAndGoCrashHelper;
    }

    public static void injectLinearLayoutManager(MyBagFragment myBagFragment, LinearLayoutManager linearLayoutManager) {
        myBagFragment.linearLayoutManager = linearLayoutManager;
    }

    public static void injectLocationMonitor(MyBagFragment myBagFragment, com.disney.wdpro.commons.monitor.l lVar) {
        myBagFragment.locationMonitor = lVar;
    }

    public static void injectRecyclerAdapter(MyBagFragment myBagFragment, MyBagRecyclerAdapter myBagRecyclerAdapter) {
        myBagFragment.recyclerAdapter = myBagRecyclerAdapter;
    }

    public static void injectViewModelFactory(MyBagFragment myBagFragment, com.disney.wdpro.fnb.commons.k<MyBagViewModel> kVar) {
        myBagFragment.viewModelFactory = kVar;
    }

    public void injectMembers(MyBagFragment myBagFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(myBagFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(myBagFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(myBagFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(myBagFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectRecyclerAdapter(myBagFragment, (MyBagRecyclerAdapter) this.recyclerAdapterProvider.get());
        injectLinearLayoutManager(myBagFragment, (LinearLayoutManager) this.linearLayoutManagerProvider.get());
        injectViewModelFactory(myBagFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectLocationMonitor(myBagFragment, (com.disney.wdpro.commons.monitor.l) this.locationMonitorProvider.get());
        injectCrashHelper(myBagFragment, (ScanAndGoCrashHelper) this.crashHelperProvider.get());
        injectAnalyticsHelper(myBagFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
