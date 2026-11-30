package com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ProfileLocalDataSourceImpl_Factory implements e<ProfileLocalDataSourceImpl> {

    private static final class InstanceHolder {
        static final ProfileLocalDataSourceImpl_Factory INSTANCE = new ProfileLocalDataSourceImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ProfileLocalDataSourceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProfileLocalDataSourceImpl newInstance() {
        return new ProfileLocalDataSourceImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileLocalDataSourceImpl m150get() {
        return newInstance();
    }
}
