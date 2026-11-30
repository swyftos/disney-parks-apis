package com.disney.wdpro.digital_key_core.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class SilentPushUtils_Factory implements Factory<SilentPushUtils> {
    private static final SilentPushUtils_Factory INSTANCE = new SilentPushUtils_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SilentPushUtils m497get() {
        return provideInstance();
    }

    public static SilentPushUtils provideInstance() {
        return new SilentPushUtils();
    }

    public static SilentPushUtils_Factory create() {
        return INSTANCE;
    }

    public static SilentPushUtils newSilentPushUtils() {
        return new SilentPushUtils();
    }
}
