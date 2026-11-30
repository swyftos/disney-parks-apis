package com.disney.hkdlprofile.apiHelper;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileLoginStatusUpdater_Factory implements e<HKDLProfileLoginStatusUpdater> {

    private static final class InstanceHolder {
        static final HKDLProfileLoginStatusUpdater_Factory INSTANCE = new HKDLProfileLoginStatusUpdater_Factory();

        private InstanceHolder() {
        }
    }

    public static HKDLProfileLoginStatusUpdater_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HKDLProfileLoginStatusUpdater newInstance() {
        return new HKDLProfileLoginStatusUpdater();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileLoginStatusUpdater m2get() {
        return newInstance();
    }
}
