package com.disney.wdpro.profile_ui.model;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class DefaultAvatarSorter_Factory implements dl0.e<DefaultAvatarSorter> {

    private static final class InstanceHolder {
        static final DefaultAvatarSorter_Factory INSTANCE = new DefaultAvatarSorter_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultAvatarSorter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultAvatarSorter newInstance() {
        return new DefaultAvatarSorter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DefaultAvatarSorter m56get() {
        return newInstance();
    }
}
