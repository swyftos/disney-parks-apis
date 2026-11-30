package com.disney.wdpro.opp.dine.mvvm.home.presentation;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import tk0.e;
import tk0.j;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderHomeViewModel_Factory implements e<MobileOrderHomeViewModel> {
    private final j<f> authenticationManagerProvider;
    private final j<OppCrashHelper> crashHelperProvider;
    private final j<HomeScreenDao> daoProvider;
    private final j<b> dispatcherProvider;
    private final j<MobileOrderFiltersRepository> filtersRepositoryProvider;

    private MobileOrderHomeViewModel_Factory(j<MobileOrderFiltersRepository> jVar, j<f> jVar2, j<OppCrashHelper> jVar3, j<HomeScreenDao> jVar4, j<b> jVar5) {
        this.filtersRepositoryProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.daoProvider = jVar4;
        this.dispatcherProvider = jVar5;
    }

    public static MobileOrderHomeViewModel_Factory create(j<MobileOrderFiltersRepository> jVar, j<f> jVar2, j<OppCrashHelper> jVar3, j<HomeScreenDao> jVar4, j<b> jVar5) {
        return new MobileOrderHomeViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderHomeViewModel newInstance(MobileOrderFiltersRepository mobileOrderFiltersRepository, f fVar, OppCrashHelper oppCrashHelper, HomeScreenDao homeScreenDao, b bVar) {
        return new MobileOrderHomeViewModel(mobileOrderFiltersRepository, fVar, oppCrashHelper, homeScreenDao, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeViewModel m162get() {
        return newInstance((MobileOrderFiltersRepository) this.filtersRepositoryProvider.get(), (f) this.authenticationManagerProvider.get(), (OppCrashHelper) this.crashHelperProvider.get(), (HomeScreenDao) this.daoProvider.get(), (b) this.dispatcherProvider.get());
    }
}
