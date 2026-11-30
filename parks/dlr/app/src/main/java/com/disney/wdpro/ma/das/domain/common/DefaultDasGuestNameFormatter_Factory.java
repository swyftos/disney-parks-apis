package com.disney.wdpro.ma.das.domain.common;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DefaultDasGuestNameFormatter_Factory implements e<DefaultDasGuestNameFormatter> {

    private static final class InstanceHolder {
        static final DefaultDasGuestNameFormatter_Factory INSTANCE = new DefaultDasGuestNameFormatter_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultDasGuestNameFormatter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultDasGuestNameFormatter newInstance() {
        return new DefaultDasGuestNameFormatter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultDasGuestNameFormatter m249get() {
        return newInstance();
    }
}
