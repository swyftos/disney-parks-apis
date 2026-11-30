package com.disney.wdpro.eservices_ui.olci.data.datasource.local.content;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class StaticContentLocalDataSourceImpl_Factory implements e<StaticContentLocalDataSourceImpl> {

    private static final class InstanceHolder {
        static final StaticContentLocalDataSourceImpl_Factory INSTANCE = new StaticContentLocalDataSourceImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static StaticContentLocalDataSourceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static StaticContentLocalDataSourceImpl newInstance() {
        return new StaticContentLocalDataSourceImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public StaticContentLocalDataSourceImpl m148get() {
        return newInstance();
    }
}
