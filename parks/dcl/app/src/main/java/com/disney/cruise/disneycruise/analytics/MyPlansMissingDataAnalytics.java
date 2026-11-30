package com.disney.cruise.disneycruise.analytics;

import com.braze.models.inappmessage.InAppMessageBase;
import com.disney.cruise.disneycruise.model.ItineraryItem;
import com.disney.cruise.disneycruise.model.MyPlans;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyPlansMissingDataAnalytics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r*\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r*\u00020\u000eH\u0002J\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\r*\u00020\u000eH\u0002J\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012*\u00020\u000eH\u0002J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\u0014\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002J \u0010\u0016\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/MyPlansMissingDataAnalytics;", "", "analyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackMyPlans", "", "myPlans", "Lcom/disney/cruise/disneycruise/model/MyPlans;", AnalyticsConstants.END_DATE_REASON, "", "getActivityInvalidFields", "", "Lcom/disney/cruise/disneycruise/model/ItineraryItem;", "getDiningRotationInvalidFields", "getSignatureActivityInvalidFields", "getCommonInvalidFields", "", "validateNodes", "sendTrackNewRelicMissingNodes", "invalidFields", "sendTrackNewRelicMissingData", "idPlan", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyPlansMissingDataAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPlansMissingDataAnalytics.kt\ncom/disney/cruise/disneycruise/analytics/MyPlansMissingDataAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1863#2,2:103\n1863#2,2:105\n1863#2,2:107\n1#3:109\n*S KotlinDebug\n*F\n+ 1 MyPlansMissingDataAnalytics.kt\ncom/disney/cruise/disneycruise/analytics/MyPlansMissingDataAnalytics\n*L\n20#1:103,2\n21#1:105,2\n22#1:107,2\n*E\n"})
public final class MyPlansMissingDataAnalytics {
    private final OnBoardMetricsAnalyticsHelper analyticsHelper;

    public MyPlansMissingDataAnalytics(OnBoardMetricsAnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public final void trackMyPlans(MyPlans myPlans, String endDate) {
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (myPlans != null) {
            List<ItineraryItem> activities = myPlans.getActivities();
            if (activities != null) {
                for (ItineraryItem itineraryItem : activities) {
                    Intrinsics.checkNotNull(itineraryItem);
                    sendTrackNewRelicMissingData(getActivityInvalidFields(itineraryItem), itineraryItem.id);
                }
            }
            List<ItineraryItem> diningRotations = myPlans.getDiningRotations();
            if (diningRotations != null) {
                for (ItineraryItem itineraryItem2 : diningRotations) {
                    Intrinsics.checkNotNull(itineraryItem2);
                    sendTrackNewRelicMissingData(getDiningRotationInvalidFields(itineraryItem2), itineraryItem2.scheduleId);
                }
            }
            List<ItineraryItem> signatureActivities = myPlans.getSignatureActivities();
            if (signatureActivities != null) {
                for (ItineraryItem itineraryItem3 : signatureActivities) {
                    Intrinsics.checkNotNull(itineraryItem3);
                    sendTrackNewRelicMissingData(getSignatureActivityInvalidFields(itineraryItem3), itineraryItem3.id);
                }
            }
            List<String> listValidateNodes = validateNodes(myPlans, endDate);
            if (listValidateNodes.isEmpty()) {
                return;
            }
            sendTrackNewRelicMissingNodes(listValidateNodes);
        }
    }

    private final List<String> getActivityInvalidFields(ItineraryItem itineraryItem) {
        List<String> commonInvalidFields = getCommonInvalidFields(itineraryItem);
        String str = itineraryItem.id;
        if (str == null || StringsKt.isBlank(str)) {
            commonInvalidFields.add("id");
        }
        String str2 = itineraryItem.meetingLocation;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            return commonInvalidFields;
        }
        commonInvalidFields.add("meetingLocation");
        return commonInvalidFields;
    }

    private final List<String> getDiningRotationInvalidFields(ItineraryItem itineraryItem) {
        List<String> commonInvalidFields = getCommonInvalidFields(itineraryItem);
        String str = itineraryItem.scheduleId;
        if (str == null || StringsKt.isBlank(str)) {
            commonInvalidFields.add("id");
        }
        List<String> list = itineraryItem.categories;
        if (list == null || list.isEmpty()) {
            commonInvalidFields.add("categories");
        }
        String str2 = itineraryItem.mealPeriodType;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            return commonInvalidFields;
        }
        commonInvalidFields.add("mealPeriodType");
        return commonInvalidFields;
    }

    private final List<String> getSignatureActivityInvalidFields(ItineraryItem itineraryItem) {
        List<String> commonInvalidFields = getCommonInvalidFields(itineraryItem);
        String str = itineraryItem.id;
        if (str != null && !StringsKt.isBlank(str)) {
            return commonInvalidFields;
        }
        commonInvalidFields.add("id");
        return commonInvalidFields;
    }

    private final List<String> getCommonInvalidFields(ItineraryItem itineraryItem) {
        ArrayList arrayList = new ArrayList();
        String str = itineraryItem.name;
        if (str == null || StringsKt.isBlank(str)) {
            arrayList.add("name");
        }
        String date = itineraryItem.getDate();
        if (date == null || StringsKt.isBlank(date)) {
            arrayList.add("date");
        }
        String str2 = itineraryItem.startTime;
        if (str2 == null || StringsKt.isBlank(str2)) {
            arrayList.add("startTime");
        }
        String str3 = itineraryItem.endTime;
        if (str3 == null || StringsKt.isBlank(str3)) {
            arrayList.add("endTime");
        }
        String str4 = itineraryItem.duration;
        if (str4 == null || StringsKt.isBlank(str4)) {
            arrayList.add(InAppMessageBase.DURATION);
        }
        String str5 = itineraryItem.venueId;
        if (str5 == null || StringsKt.isBlank(str5)) {
            arrayList.add("venueId");
        }
        String str6 = itineraryItem.scheduleId;
        if (str6 != null && !StringsKt.isBlank(str6)) {
            return arrayList;
        }
        arrayList.add("scheduleId");
        return arrayList;
    }

    private final List<String> validateNodes(MyPlans myPlans, String endDate) {
        ArrayList arrayList = new ArrayList();
        List<ItineraryItem> activities = myPlans.getActivities();
        if (activities == null || activities.isEmpty()) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.ACTIVITIES);
        }
        List<ItineraryItem> signatureActivities = myPlans.getSignatureActivities();
        if (signatureActivities == null || signatureActivities.isEmpty()) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.SIGNATURE_ACTIVITIES);
        }
        List<ItineraryItem> diningRotations = myPlans.getDiningRotations();
        if ((diningRotations == null || diningRotations.isEmpty()) && !Intrinsics.areEqual(endDate, OnBoardDateUtils.formatCurrentLocalDate())) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DINING_ROTATIONS);
        }
        return arrayList;
    }

    private final void sendTrackNewRelicMissingNodes(List<String> invalidFields) {
        HashMap map = new HashMap();
        map.put(OnBoardMetricsAnalyticsConstants.MISSING_NODES, StringUtils.join(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        map.put("missingAttributes", "N/A");
        map.put("idPlan", "N/A");
        this.analyticsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MY_PLANS_ERROR_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.MISSING_PLAN_EVENT_NAME, map);
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields, String idPlan) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("missingAttributes", StringUtils.join(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        map.put(OnBoardMetricsAnalyticsConstants.MISSING_NODES, "N/A");
        if (idPlan != null) {
            map.put("idPlan", idPlan);
        }
        this.analyticsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.MY_PLANS_ERROR_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.MISSING_PLAN_EVENT_NAME, map);
    }
}
