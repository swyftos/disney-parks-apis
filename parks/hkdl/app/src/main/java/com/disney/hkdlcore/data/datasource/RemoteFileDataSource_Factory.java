package com.disney.hkdlcore.data.datasource;

import com.disney.hkdlcore.services.CommonResourceService;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class RemoteFileDataSource_Factory implements e<RemoteFileDataSource> {
    private final j<CommonResourceService> commonResourceServiceProvider;

    private RemoteFileDataSource_Factory(j<CommonResourceService> jVar) {
        this.commonResourceServiceProvider = jVar;
    }

    public static RemoteFileDataSource_Factory create(j<CommonResourceService> jVar) {
        return new RemoteFileDataSource_Factory(jVar);
    }

    public static RemoteFileDataSource newInstance(CommonResourceService commonResourceService) {
        return new RemoteFileDataSource(commonResourceService);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RemoteFileDataSource m273get() {
        return newInstance((CommonResourceService) this.commonResourceServiceProvider.get());
    }
}
