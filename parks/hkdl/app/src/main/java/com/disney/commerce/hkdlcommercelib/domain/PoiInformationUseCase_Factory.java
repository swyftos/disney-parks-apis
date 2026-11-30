package com.disney.commerce.hkdlcommercelib.domain;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class PoiInformationUseCase_Factory implements dl0.e<PoiInformationUseCase> {

    private static final class InstanceHolder {
        static final PoiInformationUseCase_Factory INSTANCE = new PoiInformationUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static PoiInformationUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PoiInformationUseCase newInstance() {
        return new PoiInformationUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PoiInformationUseCase m111get() {
        return newInstance();
    }
}
