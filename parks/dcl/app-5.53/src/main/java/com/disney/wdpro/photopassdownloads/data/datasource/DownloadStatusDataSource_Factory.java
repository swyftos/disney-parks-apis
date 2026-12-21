package com.disney.wdpro.photopassdownloads.data.datasource;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class DownloadStatusDataSource_Factory implements Factory<DownloadStatusDataSource> {
    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DownloadStatusDataSource m9933get() {
        return newInstance();
    }

    public static DownloadStatusDataSource_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DownloadStatusDataSource newInstance() {
        return new DownloadStatusDataSource();
    }

    private static final class InstanceHolder {
        private static final DownloadStatusDataSource_Factory INSTANCE = new DownloadStatusDataSource_Factory();

        private InstanceHolder() {
        }
    }
}
