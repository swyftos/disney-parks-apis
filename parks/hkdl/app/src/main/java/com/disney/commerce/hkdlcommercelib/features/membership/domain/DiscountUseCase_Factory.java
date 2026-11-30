package com.disney.commerce.hkdlcommercelib.features.membership.domain;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DiscountUseCase_Factory implements e<DiscountUseCase> {

    private static final class InstanceHolder {
        static final DiscountUseCase_Factory INSTANCE = new DiscountUseCase_Factory();

        private InstanceHolder() {
        }
    }

    public static DiscountUseCase_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DiscountUseCase newInstance() {
        return new DiscountUseCase();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DiscountUseCase m173get() {
        return newInstance();
    }
}
