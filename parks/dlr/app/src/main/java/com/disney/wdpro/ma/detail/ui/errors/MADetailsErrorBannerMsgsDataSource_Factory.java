package com.disney.wdpro.ma.detail.ui.errors;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MADetailsErrorBannerMsgsDataSource_Factory implements e<MADetailsErrorBannerMsgsDataSource> {
    private final j<MADetailsErrorMessageContentRepository> errorMessagesContentRepositoryProvider;

    private MADetailsErrorBannerMsgsDataSource_Factory(j<MADetailsErrorMessageContentRepository> jVar) {
        this.errorMessagesContentRepositoryProvider = jVar;
    }

    public static MADetailsErrorBannerMsgsDataSource_Factory create(j<MADetailsErrorMessageContentRepository> jVar) {
        return new MADetailsErrorBannerMsgsDataSource_Factory(jVar);
    }

    public static MADetailsErrorBannerMsgsDataSource newInstance(MADetailsErrorMessageContentRepository mADetailsErrorMessageContentRepository) {
        return new MADetailsErrorBannerMsgsDataSource(mADetailsErrorMessageContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MADetailsErrorBannerMsgsDataSource m144get() {
        return newInstance((MADetailsErrorMessageContentRepository) this.errorMessagesContentRepositoryProvider.get());
    }
}
