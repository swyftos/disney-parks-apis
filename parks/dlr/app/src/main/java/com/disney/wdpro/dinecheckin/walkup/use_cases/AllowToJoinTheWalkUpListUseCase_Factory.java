package com.disney.wdpro.dinecheckin.walkup.use_cases;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class AllowToJoinTheWalkUpListUseCase_Factory implements e<AllowToJoinTheWalkUpListUseCase> {

    private static final class InstanceHolder {
        static final AllowToJoinTheWalkUpListUseCase_Factory INSTANCE = new AllowToJoinTheWalkUpListUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static AllowToJoinTheWalkUpListUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AllowToJoinTheWalkUpListUseCase newInstance() {
        return new AllowToJoinTheWalkUpListUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AllowToJoinTheWalkUpListUseCase m220get() {
        return newInstance();
    }
}
