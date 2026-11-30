package com.disney.wdpro.ma.detail.ui.errors;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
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
