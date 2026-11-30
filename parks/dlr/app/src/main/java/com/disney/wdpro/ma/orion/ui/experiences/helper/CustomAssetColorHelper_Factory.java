package com.disney.wdpro.ma.orion.ui.experiences.helper;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CustomAssetColorHelper_Factory implements e<CustomAssetColorHelper> {

    private static final class InstanceHolder {
        static final CustomAssetColorHelper_Factory INSTANCE = new CustomAssetColorHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static CustomAssetColorHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CustomAssetColorHelper newInstance() {
        return new CustomAssetColorHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CustomAssetColorHelper m293get() {
        return newInstance();
    }
}
