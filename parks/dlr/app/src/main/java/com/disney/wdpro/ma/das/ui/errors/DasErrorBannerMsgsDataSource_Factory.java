package com.disney.wdpro.ma.das.ui.errors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasErrorBannerMsgsDataSource_Factory implements e<DasErrorBannerMsgsDataSource> {
    private final j<o> crashHelperProvider;
    private final j<DasErrorMessageContentRepository> errorMessagesContentRepositoryProvider;
    private final j<DasErrorMessage> fallbackErrorMessageProvider;
    private final j<DasPartySelectionContentRepository> partySelectionMessagesContentRepositoryProvider;

    private DasErrorBannerMsgsDataSource_Factory(j<o> jVar, j<DasErrorMessageContentRepository> jVar2, j<DasPartySelectionContentRepository> jVar3, j<DasErrorMessage> jVar4) {
        this.crashHelperProvider = jVar;
        this.errorMessagesContentRepositoryProvider = jVar2;
        this.partySelectionMessagesContentRepositoryProvider = jVar3;
        this.fallbackErrorMessageProvider = jVar4;
    }

    public static DasErrorBannerMsgsDataSource_Factory create(j<o> jVar, j<DasErrorMessageContentRepository> jVar2, j<DasPartySelectionContentRepository> jVar3, j<DasErrorMessage> jVar4) {
        return new DasErrorBannerMsgsDataSource_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasErrorBannerMsgsDataSource newInstance(o oVar, DasErrorMessageContentRepository dasErrorMessageContentRepository, DasPartySelectionContentRepository dasPartySelectionContentRepository, DasErrorMessage dasErrorMessage) {
        return new DasErrorBannerMsgsDataSource(oVar, dasErrorMessageContentRepository, dasPartySelectionContentRepository, dasErrorMessage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasErrorBannerMsgsDataSource m183get() {
        return newInstance((o) this.crashHelperProvider.get(), (DasErrorMessageContentRepository) this.errorMessagesContentRepositoryProvider.get(), (DasPartySelectionContentRepository) this.partySelectionMessagesContentRepositoryProvider.get(), (DasErrorMessage) this.fallbackErrorMessageProvider.get());
    }
}
