package com.disney.wdpro.digital_key_core.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SystemTimeImpl_Factory implements Factory<SystemTimeImpl> {
    private static final SystemTimeImpl_Factory INSTANCE = new SystemTimeImpl_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SystemTimeImpl m498get() {
        return provideInstance();
    }

    public static SystemTimeImpl provideInstance() {
        return new SystemTimeImpl();
    }

    public static SystemTimeImpl_Factory create() {
        return INSTANCE;
    }

    public static SystemTimeImpl newSystemTimeImpl() {
        return new SystemTimeImpl();
    }
}
