package com.disney.hkdlcore.data.datasource.interceptor;

import com.disney.hkdlcore.data.datasource.LocalPackageDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class UserAgentHeaderInterceptor_Factory implements e<UserAgentHeaderInterceptor> {
    private final j<LocalPackageDataSource> localPackageDataSourceProvider;

    private UserAgentHeaderInterceptor_Factory(j<LocalPackageDataSource> jVar) {
        this.localPackageDataSourceProvider = jVar;
    }

    public static UserAgentHeaderInterceptor_Factory create(j<LocalPackageDataSource> jVar) {
        return new UserAgentHeaderInterceptor_Factory(jVar);
    }

    public static UserAgentHeaderInterceptor newInstance(LocalPackageDataSource localPackageDataSource) {
        return new UserAgentHeaderInterceptor(localPackageDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserAgentHeaderInterceptor m278get() {
        return newInstance((LocalPackageDataSource) this.localPackageDataSourceProvider.get());
    }
}
