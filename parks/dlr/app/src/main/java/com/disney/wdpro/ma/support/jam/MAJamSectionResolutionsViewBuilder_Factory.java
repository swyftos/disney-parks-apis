package com.disney.wdpro.ma.support.jam;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
public final class MAJamSectionResolutionsViewBuilder_Factory implements e<MAJamSectionResolutionsViewBuilder> {

    private static final class InstanceHolder {
        static final MAJamSectionResolutionsViewBuilder_Factory INSTANCE = new MAJamSectionResolutionsViewBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static MAJamSectionResolutionsViewBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MAJamSectionResolutionsViewBuilder newInstance() {
        return new MAJamSectionResolutionsViewBuilder();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAJamSectionResolutionsViewBuilder m20get() {
        return newInstance();
    }
}
