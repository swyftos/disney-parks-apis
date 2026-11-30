package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.NextBusCTA;
import com.disney.wdpro.eservices_ui.resort.utils.NextBusNewRelicUtils;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.facilityui.util.c0;
import com.disney.wdpro.service.model.resort.ResortItem;
import gp.j;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/NextBusCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/util/c0;", "nextBusAnalytics", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "resortConfigurationChecker", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "Lcom/disney/wdpro/eservices_ui/resort/utils/NextBusNewRelicUtils;", "nextBusNewRelicUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/util/c0;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/facilityui/manager/k;Lcom/disney/wdpro/eservices_ui/resort/utils/NextBusNewRelicUtils;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "rRModel", "Ljava/util/Date;", "startDateTime", "endDateTime", "", "shouldDisplayNextBus", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Ljava/util/Date;Ljava/util/Date;)Z", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/facilityui/util/c0;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "Lcom/disney/wdpro/facilityui/manager/k;", "Lcom/disney/wdpro/eservices_ui/resort/utils/NextBusNewRelicUtils;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NextBusCTAProvider implements ResortCTAProvider {

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateUtils;

    @NotNull
    private final k facetCategoryConfig;

    @NotNull
    private final c0 nextBusAnalytics;

    @NotNull
    private final NextBusNewRelicUtils nextBusNewRelicUtils;

    @NotNull
    private final ResortConfigurationChecker resortConfigurationChecker;

    @Inject
    public NextBusCTAProvider(@NotNull Context context, @NotNull c0 c0Var, @NotNull DateTimeUtils dateTimeUtils, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull k kVar, @NotNull NextBusNewRelicUtils nextBusNewRelicUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c0Var, "nextBusAnalytics");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(kVar, "facetCategoryConfig");
        Intrinsics.checkNotNullParameter(nextBusNewRelicUtils, "nextBusNewRelicUtils");
        this.context = context;
        this.nextBusAnalytics = c0Var;
        this.dateUtils = dateTimeUtils;
        this.resortConfigurationChecker = resortConfigurationChecker;
        this.facetCategoryConfig = kVar;
        this.nextBusNewRelicUtils = nextBusNewRelicUtils;
    }

    private final boolean shouldDisplayNextBus(ResortReservationModel rRModel, Date startDateTime, Date endDateTime) {
        if (!this.resortConfigurationChecker.isNextBusSchedulesCTAEnabled() || !this.dateUtils.isOnGoingReservation(startDateTime, endDateTime)) {
            return false;
        }
        Intrinsics.checkNotNull(rRModel);
        return !rRModel.isFacetPresent(j.a.HIDE_NEXT_BUS, this.facetCategoryConfig);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<com.disney.wdpro.support.views.j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        ResortItem reservation;
        ArrayList arrayList = new ArrayList();
        if (resortReservationModel != null && (reservation = resortReservationModel.getReservation()) != null) {
            NextBusNewRelicUtils nextBusNewRelicUtils = this.nextBusNewRelicUtils;
            boolean zIsOnGoingReservation = this.dateUtils.isOnGoingReservation(reservation.getStartDateTime(), reservation.getEndDateTime());
            String reservationNumber = reservation.getReservationNumber();
            String ownerId = reservation.getOwnerId();
            boolean zIsFacetPresent = resortReservationModel.isFacetPresent(j.a.HIDE_NEXT_BUS, this.facetCategoryConfig);
            Date startDateTime = reservation.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            Date endDateTime = reservation.getEndDateTime();
            Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
            nextBusNewRelicUtils.trackShowNextBusCTA(zIsOnGoingReservation, reservationNumber, ownerId, zIsFacetPresent, shouldDisplayNextBus(resortReservationModel, startDateTime, endDateTime));
            Date startDateTime2 = reservation.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
            Date endDateTime2 = reservation.getEndDateTime();
            Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
            if (shouldDisplayNextBus(resortReservationModel, startDateTime2, endDateTime2)) {
                Context context = this.context;
                c0 c0Var = this.nextBusAnalytics;
                String facilityId = reservation.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                String name = reservation.getName();
                if (name == null) {
                    name = "";
                }
                arrayList.add(new NextBusCTA(context, c0Var, facilityId, name, R.id.resort_fragment_container));
            }
        }
        return arrayList;
    }
}
