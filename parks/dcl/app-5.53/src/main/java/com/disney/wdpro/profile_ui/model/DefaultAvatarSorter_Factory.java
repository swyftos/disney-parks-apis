package com.disney.wdpro.profile_ui.model;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DefaultAvatarSorter_Factory implements Factory<DefaultAvatarSorter> {
    @Override // javax.inject.Provider
    public DefaultAvatarSorter get() {
        return newInstance();
    }

    public static DefaultAvatarSorter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultAvatarSorter newInstance() {
        return new DefaultAvatarSorter();
    }

    private static final class InstanceHolder {
        private static final DefaultAvatarSorter_Factory INSTANCE = new DefaultAvatarSorter_Factory();

        private InstanceHolder() {
        }
    }
}
