package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/DatePickerAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "", "analyticsContext", "fragmentName", "", "trackItineraryDatePickerPeekViewOpen", "(Ljava/util/Map;Ljava/lang/String;)V", "trackItineraryDatePickerPeekViewDateChosen", "(Ljava/util/Map;)V", "trackLinkEntitlementsFromDatePicker", "()V", "Lcom/disney/wdpro/analytics/k;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DatePickerAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @Inject
    public DatePickerAnalytics(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    public final void trackItineraryDatePickerPeekViewDateChosen(@NotNull Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "MyDay");
        linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
        linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
        linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("DateChange_Select", linkedHashMap);
    }

    public final void trackItineraryDatePickerPeekViewOpen(@NotNull Map<String, String> analyticsContext, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("store", "Experience");
        linkedHashMap.put("entitlements", analyticsContext.getOrDefault("entitlements", ""));
        linkedHashMap.put("search.results", analyticsContext.getOrDefault("search.results", ""));
        linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
        linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
        linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.d("tools/experience/myday/selectdate", fragmentName, linkedHashMap);
    }

    public final void trackLinkEntitlementsFromDatePicker() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "MyDay");
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("LinkEntitlements", linkedHashMap);
    }
}
