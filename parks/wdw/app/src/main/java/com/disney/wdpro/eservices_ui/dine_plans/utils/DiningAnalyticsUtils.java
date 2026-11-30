package com.disney.wdpro.eservices_ui.dine_plans.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.DiningPlan;
import com.disney.wdpro.service.model.resort.PackageEntitlement;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0017\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u0012¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "", "Lcom/disney/wdpro/service/model/resort/Accommodation;", "accommodations", "", "getDiningPlanInfoFromReservation", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "analyticsPageName", "", "trackDiningPlanDetailFragment", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)V", "trackDineDetailBackButton", "()V", "trackDineDetailDismissButton", "trackDiningPlansViewHistoryCTA", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDiningAnalyticsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiningAnalyticsUtils.kt\ncom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n295#2,2:93\n295#2,2:95\n*S KotlinDebug\n*F\n+ 1 DiningAnalyticsUtils.kt\ncom/disney/wdpro/eservices_ui/dine_plans/utils/DiningAnalyticsUtils\n*L\n42#1:93,2\n44#1:95,2\n*E\n"})
public class DiningAnalyticsUtils {

    @NotNull
    private static final String BACK_ACTION = "Back";

    @NotNull
    private static final String DAYS_LEFT_OF_RESERVATION = "daysleft";

    @NotNull
    private static final String DAYS_TO_RESERVATION = "Booking.window";

    @NotNull
    private static final String DISMISS_ACTION = "Dismiss";

    @NotNull
    private static final String LINK_CATEGORY_DINING_PLAN_DETAIL = "ResortDetailDinePlan";

    @NotNull
    private static final String LINK_CATEGORY_DINING_PLAN_VIEW_HISTORY_CTA = "ResortDetail";

    @NotNull
    private static final String LINK_CATEGORY_KEY = "Link.category";

    @NotNull
    private static final String PLAN_TYPE = "plantype";

    @NotNull
    private static final String RESERVATION_ANALYTICS_STATE = "content/myplans/detail/resort/dineplan";

    @NotNull
    private static final String VIEW_HISTORY = "ViewHistory";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public DiningAnalyticsUtils(@NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
    }

    private String getDiningPlanInfoFromReservation(List<? extends Accommodation> accommodations) {
        Object next;
        PackageEntitlement packageEntitlement;
        List diningPlans;
        Object next2;
        if (accommodations == null || accommodations.isEmpty()) {
            return null;
        }
        Iterator<T> it = accommodations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Accommodation accommodation = (Accommodation) next;
            if ((accommodation != null ? accommodation.getPackageEntitlement() : null) != null && accommodation.getPackageEntitlement().getDiningPlans() != null) {
                break;
            }
        }
        Accommodation accommodation2 = (Accommodation) next;
        if (accommodation2 == null || (packageEntitlement = accommodation2.getPackageEntitlement()) == null || (diningPlans = packageEntitlement.getDiningPlans()) == null) {
            return null;
        }
        Iterator it2 = diningPlans.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((DiningPlan) next2) == null);
        DiningPlan diningPlan = (DiningPlan) next2;
        if (diningPlan != null) {
            return diningPlan.getName();
        }
        return null;
    }

    public void trackDineDetailBackButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_DINING_PLAN_DETAIL);
        this.analyticsHelper.b(BACK_ACTION, mapR);
    }

    public void trackDineDetailDismissButton() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_DINING_PLAN_DETAIL);
        this.analyticsHelper.b(DISMISS_ACTION, mapR);
    }

    public void trackDiningPlanDetailFragment(@Nullable ResortItem resortItem, @Nullable String analyticsPageName) throws IOException {
        if (resortItem != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(PLAN_TYPE, getDiningPlanInfoFromReservation(resortItem.getAccommodations()));
            mapR.put(DAYS_TO_RESERVATION, this.dateTimeUtils.calculateDaysToReservationStart(resortItem.getStartDateTime()));
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            Date startDateTime = resortItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            mapR.put(DAYS_LEFT_OF_RESERVATION, dateTimeUtils.calculateDaysLeftForReservation(startDateTime, resortItem.getEndDateTime()));
            this.analyticsHelper.d(RESERVATION_ANALYTICS_STATE, analyticsPageName, mapR);
        }
    }

    public void trackDiningPlansViewHistoryCTA() {
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_DINING_PLAN_VIEW_HISTORY_CTA);
        this.analyticsHelper.b(VIEW_HISTORY, mapR);
    }
}
