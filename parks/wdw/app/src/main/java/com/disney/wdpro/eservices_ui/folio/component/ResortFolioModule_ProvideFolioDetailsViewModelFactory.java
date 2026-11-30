package com.disney.wdpro.eservices_ui.folio.component;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepository;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAnalyticsUtils;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortFolioModule_ProvideFolioDetailsViewModelFactory implements e<r1> {
    private final j<AccessManager> accessManagerProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<FolioAnalyticsUtils> folioAnalyticsUtilsProvider;
    private final j<FolioRepository> folioRepositoryProvider;
    private final ResortFolioModule module;
    private final j<v> reachabilityMonitorProvider;

    private ResortFolioModule_ProvideFolioDetailsViewModelFactory(ResortFolioModule resortFolioModule, j<FolioRepository> jVar, j<DateTimeUtils> jVar2, j<v> jVar3, j<FolioAnalyticsUtils> jVar4, j<AccessManager> jVar5) {
        this.module = resortFolioModule;
        this.folioRepositoryProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.reachabilityMonitorProvider = jVar3;
        this.folioAnalyticsUtilsProvider = jVar4;
        this.accessManagerProvider = jVar5;
    }

    public static ResortFolioModule_ProvideFolioDetailsViewModelFactory create(ResortFolioModule resortFolioModule, j<FolioRepository> jVar, j<DateTimeUtils> jVar2, j<v> jVar3, j<FolioAnalyticsUtils> jVar4, j<AccessManager> jVar5) {
        return new ResortFolioModule_ProvideFolioDetailsViewModelFactory(resortFolioModule, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static r1 provideFolioDetailsViewModel(ResortFolioModule resortFolioModule, FolioRepository folioRepository, DateTimeUtils dateTimeUtils, v vVar, FolioAnalyticsUtils folioAnalyticsUtils, AccessManager accessManager) {
        return (r1) i.e(resortFolioModule.provideFolioDetailsViewModel(folioRepository, dateTimeUtils, vVar, folioAnalyticsUtils, accessManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m28get() {
        return provideFolioDetailsViewModel(this.module, (FolioRepository) this.folioRepositoryProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (v) this.reachabilityMonitorProvider.get(), (FolioAnalyticsUtils) this.folioAnalyticsUtilsProvider.get(), (AccessManager) this.accessManagerProvider.get());
    }
}
