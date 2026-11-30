package com.disney.wdpro.ma.das.ui.errors;

import com.disney.wdpro.ma.das.ui.errors.party_selection.DasPartySelectionContentRepository;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasErrorBannerMsgsDataSource_Factory implements e<DasErrorBannerMsgsDataSource> {
    private final j<n> crashHelperProvider;
    private final j<DasErrorMessageContentRepository> errorMessagesContentRepositoryProvider;
    private final j<DasErrorMessage> fallbackErrorMessageProvider;
    private final j<DasPartySelectionContentRepository> partySelectionMessagesContentRepositoryProvider;

    private DasErrorBannerMsgsDataSource_Factory(j<n> jVar, j<DasErrorMessageContentRepository> jVar2, j<DasPartySelectionContentRepository> jVar3, j<DasErrorMessage> jVar4) {
        this.crashHelperProvider = jVar;
        this.errorMessagesContentRepositoryProvider = jVar2;
        this.partySelectionMessagesContentRepositoryProvider = jVar3;
        this.fallbackErrorMessageProvider = jVar4;
    }

    public static DasErrorBannerMsgsDataSource_Factory create(j<n> jVar, j<DasErrorMessageContentRepository> jVar2, j<DasPartySelectionContentRepository> jVar3, j<DasErrorMessage> jVar4) {
        return new DasErrorBannerMsgsDataSource_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static DasErrorBannerMsgsDataSource newInstance(n nVar, DasErrorMessageContentRepository dasErrorMessageContentRepository, DasPartySelectionContentRepository dasPartySelectionContentRepository, DasErrorMessage dasErrorMessage) {
        return new DasErrorBannerMsgsDataSource(nVar, dasErrorMessageContentRepository, dasPartySelectionContentRepository, dasErrorMessage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasErrorBannerMsgsDataSource m221get() {
        return newInstance((n) this.crashHelperProvider.get(), (DasErrorMessageContentRepository) this.errorMessagesContentRepositoryProvider.get(), (DasPartySelectionContentRepository) this.partySelectionMessagesContentRepositoryProvider.get(), (DasErrorMessage) this.fallbackErrorMessageProvider.get());
    }
}
