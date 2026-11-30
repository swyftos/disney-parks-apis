package com.disney.wdpro.mmdp.errors.banner;

import com.disney.wdpro.mmdp.data.repositories.content.common.MmdpErrorMessagesContentRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpErrorBannerMessagesDataSource_Factory implements e<MmdpErrorBannerMessagesDataSource> {
    private final j<MmdpErrorMessagesContentRepository> errorMessagesContentRepositoryProvider;

    private MmdpErrorBannerMessagesDataSource_Factory(j<MmdpErrorMessagesContentRepository> jVar) {
        this.errorMessagesContentRepositoryProvider = jVar;
    }

    public static MmdpErrorBannerMessagesDataSource_Factory create(j<MmdpErrorMessagesContentRepository> jVar) {
        return new MmdpErrorBannerMessagesDataSource_Factory(jVar);
    }

    public static MmdpErrorBannerMessagesDataSource newInstance(MmdpErrorMessagesContentRepository mmdpErrorMessagesContentRepository) {
        return new MmdpErrorBannerMessagesDataSource(mmdpErrorMessagesContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpErrorBannerMessagesDataSource m184get() {
        return newInstance((MmdpErrorMessagesContentRepository) this.errorMessagesContentRepositoryProvider.get());
    }
}
