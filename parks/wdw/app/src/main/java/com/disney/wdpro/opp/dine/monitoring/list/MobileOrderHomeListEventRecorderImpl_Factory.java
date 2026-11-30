package com.disney.wdpro.opp.dine.monitoring.list;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.monitoring.MobileOrderEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderHomeListEventRecorderImpl_Factory implements e<MobileOrderHomeListEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;
    private final j<MobileOrderEventRecorder> recorderProvider;

    private MobileOrderHomeListEventRecorderImpl_Factory(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.filtersRepositoryProvider = jVar3;
    }

    public static MobileOrderHomeListEventRecorderImpl_Factory create(j<MobileOrderEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileOrderFiltersRepository> jVar3) {
        return new MobileOrderHomeListEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderHomeListEventRecorderImpl newInstance(MobileOrderEventRecorder mobileOrderEventRecorder, AuthenticationManager authenticationManager, MobileOrderFiltersRepository mobileOrderFiltersRepository) {
        return new MobileOrderHomeListEventRecorderImpl(mobileOrderEventRecorder, authenticationManager, mobileOrderFiltersRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeListEventRecorderImpl m1296get() {
        return newInstance((MobileOrderEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileOrderFiltersRepository) this.filtersRepositoryProvider.get());
    }
}
