package com.disney.wdpro.ma.orion.ui.errors;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionErrorBannerMsgsDataSource_Factory implements e<OrionErrorBannerMsgsDataSource> {
    private final j<o> crashHelperProvider;
    private final j<OrionErrorMessageContentRepository> errorMessagesContentRepositoryProvider;
    private final j<OrionErrorMessage> fallbackErrorMessageProvider;

    private OrionErrorBannerMsgsDataSource_Factory(j<o> jVar, j<OrionErrorMessageContentRepository> jVar2, j<OrionErrorMessage> jVar3) {
        this.crashHelperProvider = jVar;
        this.errorMessagesContentRepositoryProvider = jVar2;
        this.fallbackErrorMessageProvider = jVar3;
    }

    public static OrionErrorBannerMsgsDataSource_Factory create(j<o> jVar, j<OrionErrorMessageContentRepository> jVar2, j<OrionErrorMessage> jVar3) {
        return new OrionErrorBannerMsgsDataSource_Factory(jVar, jVar2, jVar3);
    }

    public static OrionErrorBannerMsgsDataSource newInstance(o oVar, OrionErrorMessageContentRepository orionErrorMessageContentRepository, OrionErrorMessage orionErrorMessage) {
        return new OrionErrorBannerMsgsDataSource(oVar, orionErrorMessageContentRepository, orionErrorMessage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionErrorBannerMsgsDataSource m221get() {
        return newInstance((o) this.crashHelperProvider.get(), (OrionErrorMessageContentRepository) this.errorMessagesContentRepositoryProvider.get(), (OrionErrorMessage) this.fallbackErrorMessageProvider.get());
    }
}
