package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.FolioChargesCTA;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/FolioChargesCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FolioChargesCTAProvider implements ResortCTAProvider {

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @Inject
    public FolioChargesCTAProvider(@NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.resortAnalyticsUtils = resortAnalyticsUtils;
        this.accessManager = accessManager;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        List<j> listEmptyList = CollectionsKt.emptyList();
        if (resortReservationModel != null && this.accessManager.currentUserHasFolioAccess(resortReservationModel.getReservation(), resortReservationModel.isResortIsDisneyOwned())) {
            ResortItem reservation = resortReservationModel.getReservation();
            String reservationNumber = reservation != null ? reservation.getReservationNumber() : null;
            if (reservationNumber != null && reservationNumber.length() != 0) {
                return CollectionsKt.plus(listEmptyList, CollectionsKt.listOf(new FolioChargesCTA(reservationNumber, this.resortAnalyticsUtils)));
            }
        }
        return listEmptyList;
    }
}
