package com.disney.wdpro.profile_ui.model;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class SimplifiedChineseAvatarSorter_Factory implements tk0.e<SimplifiedChineseAvatarSorter> {

    private static final class InstanceHolder {
        static final SimplifiedChineseAvatarSorter_Factory INSTANCE = new SimplifiedChineseAvatarSorter_Factory();

        private InstanceHolder() {
        }
    }

    public static SimplifiedChineseAvatarSorter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SimplifiedChineseAvatarSorter newInstance() {
        return new SimplifiedChineseAvatarSorter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SimplifiedChineseAvatarSorter m543get() {
        return newInstance();
    }
}
