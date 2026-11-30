package com.disney.hkdlcore.di;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CoreEnvironmentInstanceCreator_Factory implements e<CoreEnvironmentInstanceCreator> {

    private static final class InstanceHolder {
        static final CoreEnvironmentInstanceCreator_Factory INSTANCE = new CoreEnvironmentInstanceCreator_Factory();

        private InstanceHolder() {
        }
    }

    public static CoreEnvironmentInstanceCreator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoreEnvironmentInstanceCreator newInstance() {
        return new CoreEnvironmentInstanceCreator();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CoreEnvironmentInstanceCreator m298get() {
        return newInstance();
    }
}
