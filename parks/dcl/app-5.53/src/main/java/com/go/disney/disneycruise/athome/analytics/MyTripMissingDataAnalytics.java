package com.go.disney.disneycruise.athome.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.myplans.AtSea;
import com.go.disney.disneycruise.athome.model.myplans.Day;
import com.go.disney.disneycruise.athome.model.myplans.Event;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.model.myplans.Port;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MyTripMissingDataAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\rH\u0002J\u0012\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\rH\u0002J*\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/analytics/MyTripMissingDataAnalytics;", "", "analyticsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", "trackMyTrip", "", "myPlans", "Lcom/go/disney/disneycruise/athome/model/myplans/MyPlans;", "getPortInvalidFields", "", "", "Lcom/go/disney/disneycruise/athome/model/myplans/Event;", "getCommonInvalidFields", "", "sendTrackNewRelicMissingData", "invalidFields", "idPlan", AnalyticsConstants.PORT_NAME, "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMyTripMissingDataAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyTripMissingDataAnalytics.kt\ncom/go/disney/disneycruise/athome/analytics/MyTripMissingDataAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1863#2:62\n1863#2:63\n1863#2,2:64\n1864#2:66\n1863#2,2:67\n1864#2:69\n1#3:70\n*S KotlinDebug\n*F\n+ 1 MyTripMissingDataAnalytics.kt\ncom/go/disney/disneycruise/athome/analytics/MyTripMissingDataAnalytics\n*L\n20#1:62\n21#1:63\n22#1:64,2\n21#1:66\n26#1:67,2\n20#1:69\n*E\n"})
public final class MyTripMissingDataAnalytics {
    public static final int $stable = 8;
    private final AppMetricsHelper analyticsHelper;

    public MyTripMissingDataAnalytics(AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "analyticsHelper");
        this.analyticsHelper = appMetricsHelper;
    }

    public final void trackMyTrip(MyPlans myPlans) {
        List<Day> days;
        AtSea atSea;
        List<Event> events;
        List<Port> ports;
        if (myPlans == null || (days = myPlans.getDays()) == null) {
            return;
        }
        for (Day day : days) {
            if (day != null && (ports = day.getPorts()) != null) {
                for (Port port : ports) {
                    List<Event> events2 = port.getEvents();
                    if (events2 != null) {
                        for (Event event : events2) {
                            Intrinsics.checkNotNull(event);
                            sendTrackNewRelicMissingData(getPortInvalidFields(event), event.getId(), port.getName());
                        }
                    }
                }
            }
            if (day != null && (atSea = day.getAtSea()) != null && (events = atSea.getEvents()) != null) {
                for (Event event2 : events) {
                    Intrinsics.checkNotNull(event2);
                    sendTrackNewRelicMissingData(getCommonInvalidFields(event2), event2.getId(), AnalyticsConstants.AT_SEA);
                }
            }
        }
    }

    private final List<String> getPortInvalidFields(Event event) {
        List<String> commonInvalidFields = getCommonInvalidFields(event);
        String portCode = event.getPortCode();
        if (portCode != null && !StringsKt.isBlank(portCode)) {
            return commonInvalidFields;
        }
        commonInvalidFields.add(AnalyticsConstants.PORT_CODE);
        return commonInvalidFields;
    }

    private final List<String> getCommonInvalidFields(Event event) {
        ArrayList arrayList = new ArrayList();
        String id = event.getId();
        if (id == null || StringsKt.isBlank(id)) {
            arrayList.add(AnalyticsConstants.EVENT_ID);
        }
        String type = event.getType();
        if (type == null || StringsKt.isBlank(type)) {
            arrayList.add("type");
        }
        String startDateTime = event.getStartDateTime();
        if (startDateTime != null && !StringsKt.isBlank(startDateTime)) {
            return arrayList;
        }
        arrayList.add(AnalyticsConstants.EVENT_START_DATE_TIME);
        return arrayList;
    }

    private final void sendTrackNewRelicMissingData(List<String> invalidFields, String idPlan, String portName) {
        if (invalidFields.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("missingAttributes", CollectionsKt.joinToString$default(invalidFields, AnalyticsConstants.ANALYTICS_DELIMITER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        if (portName != null) {
            map.put(AnalyticsConstants.PORT_NAME, portName);
        }
        if (idPlan == null || StringsKt.isBlank(idPlan)) {
            idPlan = "N/A";
        }
        map.put("idPlan", idPlan);
        this.analyticsHelper.recordCustomEvent(AnalyticsConstants.MY_TRIP_ERROR_EVENT_TYPE, AnalyticsConstants.MISSING_TRIP_EVENT_NAME, map);
    }
}
