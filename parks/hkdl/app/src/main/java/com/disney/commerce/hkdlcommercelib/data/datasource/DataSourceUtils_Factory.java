package com.disney.commerce.hkdlcommercelib.data.datasource;

import dl0.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class DataSourceUtils_Factory implements e<DataSourceUtils> {

    private static final class InstanceHolder {
        static final DataSourceUtils_Factory INSTANCE = new DataSourceUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static DataSourceUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DataSourceUtils newInstance() {
        return new DataSourceUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DataSourceUtils m8get() {
        return newInstance();
    }
}
