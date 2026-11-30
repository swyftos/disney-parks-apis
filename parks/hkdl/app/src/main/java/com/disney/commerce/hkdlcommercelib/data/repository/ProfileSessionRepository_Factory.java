package com.disney.commerce.hkdlcommercelib.data.repository;

import com.disney.commerce.hkdlcommercelib.data.datasource.LocalProfileSessionDataSource;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProfileSessionRepository_Factory implements e<ProfileSessionRepository> {
    private final j<LocalProfileSessionDataSource> localSessionDataSourceProvider;

    private ProfileSessionRepository_Factory(j<LocalProfileSessionDataSource> jVar) {
        this.localSessionDataSourceProvider = jVar;
    }

    public static ProfileSessionRepository_Factory create(j<LocalProfileSessionDataSource> jVar) {
        return new ProfileSessionRepository_Factory(jVar);
    }

    public static ProfileSessionRepository newInstance(LocalProfileSessionDataSource localProfileSessionDataSource) {
        return new ProfileSessionRepository(localProfileSessionDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileSessionRepository m30get() {
        return newInstance((LocalProfileSessionDataSource) this.localSessionDataSourceProvider.get());
    }
}
