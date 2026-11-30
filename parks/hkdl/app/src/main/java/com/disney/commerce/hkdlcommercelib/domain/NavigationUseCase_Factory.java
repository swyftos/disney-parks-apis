package com.disney.commerce.hkdlcommercelib.domain;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class NavigationUseCase_Factory implements dl0.e<NavigationUseCase> {

    private static final class InstanceHolder {
        static final NavigationUseCase_Factory INSTANCE = new NavigationUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static NavigationUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NavigationUseCase newInstance() {
        return new NavigationUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NavigationUseCase m109get() {
        return newInstance();
    }
}
