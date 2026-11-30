package com.disney.wdpro.profile_ui.model;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DefaultAvatarSorter_Factory implements tk0.e<DefaultAvatarSorter> {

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
    public DefaultAvatarSorter m542get() {
        return newInstance();
    }
}
