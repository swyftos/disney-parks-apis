package com.disney.wdpro.profile_ui.model;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
