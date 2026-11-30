package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class IsAddressCompleteUseCase_Factory implements e<IsAddressCompleteUseCase> {

    private static final class InstanceHolder {
        static final IsAddressCompleteUseCase_Factory INSTANCE = new IsAddressCompleteUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static IsAddressCompleteUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static IsAddressCompleteUseCase newInstance() {
        return new IsAddressCompleteUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IsAddressCompleteUseCase m243get() {
        return newInstance();
    }
}
