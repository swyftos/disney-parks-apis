package com.disney.wdpro.dinecheckin.walkup.list.use_cases;

import com.disney.wdpro.dinecheckin.walkup.use_cases.AllowToJoinTheWalkUpListUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class SplitWalkUpLocationsByGeofenceUseCase_Factory implements e<SplitWalkUpLocationsByGeofenceUseCase> {
    private final j<AllowToJoinTheWalkUpListUseCase> allowToJoinTheWalkUpListUseCaseProvider;

    private SplitWalkUpLocationsByGeofenceUseCase_Factory(j<AllowToJoinTheWalkUpListUseCase> jVar) {
        this.allowToJoinTheWalkUpListUseCaseProvider = jVar;
    }

    public static SplitWalkUpLocationsByGeofenceUseCase_Factory create(j<AllowToJoinTheWalkUpListUseCase> jVar) {
        return new SplitWalkUpLocationsByGeofenceUseCase_Factory(jVar);
    }

    public static SplitWalkUpLocationsByGeofenceUseCase newInstance(AllowToJoinTheWalkUpListUseCase allowToJoinTheWalkUpListUseCase) {
        return new SplitWalkUpLocationsByGeofenceUseCase(allowToJoinTheWalkUpListUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SplitWalkUpLocationsByGeofenceUseCase m202get() {
        return newInstance((AllowToJoinTheWalkUpListUseCase) this.allowToJoinTheWalkUpListUseCaseProvider.get());
    }
}
