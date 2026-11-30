package com.disney.wdpro.ma.das.domain.common;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DefaultDasGuestAccountTypeHelper_Factory implements e<DefaultDasGuestAccountTypeHelper> {

    private static final class InstanceHolder {
        static final DefaultDasGuestAccountTypeHelper_Factory INSTANCE = new DefaultDasGuestAccountTypeHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultDasGuestAccountTypeHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultDasGuestAccountTypeHelper newInstance() {
        return new DefaultDasGuestAccountTypeHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultDasGuestAccountTypeHelper m2get() {
        return newInstance();
    }
}
