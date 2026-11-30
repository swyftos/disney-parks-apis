package com.disney.wdpro.ma.das.domain.common;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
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
    public DefaultDasGuestNameFormatter m3get() {
        return newInstance();
    }
}
