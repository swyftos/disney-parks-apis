package com.disney.cruise.disneycruise.analytics;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.model.Activity;
import com.disney.cruise.disneycruise.model.Content;
import com.disney.cruise.disneycruise.model.Filter;
import com.disney.cruise.disneycruise.model.Menu;
import com.disney.cruise.disneycruise.model.MenuItem;
import com.disney.cruise.disneycruise.model.Product;
import com.disney.cruise.disneycruise.model.Venue;
import com.go.disney.disneycruise.data.content.model.Voyage;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.go.disney.disneycruise.util.StringUtils;
import com.newrelic.com.google.gson.internal.LinkedHashTreeMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentMissingDataAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0015\u001a\u00020\u00112\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002J\u0016\u0010\u0019\u001a\u00020\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/analytics/ContentMissingDataAnalytics;", "", "analyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;)V", "trackContent", "", "content", "Lcom/disney/cruise/disneycruise/model/Content;", "validateNodes", "", "", "sendTrackNewRelicMissingNodes", "invalidFields", "trackMissingDays", "countOfDaysBetweenDates", "", "startDate", "endDate", "validateDaysMessed", "voyageDays", "voyageDaySummary", "", "Lcom/go/disney/disneycruise/onboard/data/content/model/VoyageCalendarDay;", "sendTrackNewRelicCalendarDayMissing", "daysMissing", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nContentMissingDataAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentMissingDataAnalytics.kt\ncom/disney/cruise/disneycruise/analytics/ContentMissingDataAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1#2:136\n2632#3,3:137\n*S KotlinDebug\n*F\n+ 1 ContentMissingDataAnalytics.kt\ncom/disney/cruise/disneycruise/analytics/ContentMissingDataAnalytics\n*L\n114#1:137,3\n*E\n"})
public final class ContentMissingDataAnalytics {
    private final OnBoardMetricsAnalyticsHelper analyticsHelper;

    public ContentMissingDataAnalytics(OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(onBoardMetricsAnalyticsHelper, "analyticsHelper");
        this.analyticsHelper = onBoardMetricsAnalyticsHelper;
    }

    public final void trackContent(Content content) {
        if (content != null) {
            List<String> listValidateNodes = validateNodes(content);
            if (listValidateNodes.isEmpty()) {
                return;
            }
            sendTrackNewRelicMissingNodes(listValidateNodes);
        }
    }

    private final List<String> validateNodes(Content content) {
        ArrayList arrayList = new ArrayList();
        if (content.getShip() == null || content.getShip().isNullOrEmpty()) {
            arrayList.add("ship");
        }
        if (content.getVoyage() == null || content.getVoyage().isNullOrEmpty()) {
            arrayList.add("voyage");
        }
        List<Filter> filters = content.getFilters();
        if (filters == null || filters.isEmpty()) {
            arrayList.add("filters");
        }
        List voyageDays = content.getVoyageDays();
        if (voyageDays == null || voyageDays.isEmpty()) {
            arrayList.add("calendar");
        }
        LinkedHashTreeMap<String, Venue> venues = content.getVenues();
        if (venues == null || venues.isEmpty()) {
            arrayList.add("venues");
        }
        List ports = content.getPorts();
        if (ports == null || ports.isEmpty()) {
            arrayList.add("ports");
        }
        List articles = content.getArticles();
        if (articles == null || articles.isEmpty()) {
            arrayList.add("articles");
        }
        LinkedHashTreeMap<String, Menu> menus = content.getMenus();
        if (menus == null || menus.isEmpty()) {
            arrayList.add("menus");
        }
        LinkedHashTreeMap<String, MenuItem> menuItems = content.getMenuItems();
        if (menuItems == null || menuItems.isEmpty()) {
            arrayList.add("menuItems");
        }
        List helpCenterTopicList = content.getHelpCenterTopicList();
        if (helpCenterTopicList == null || helpCenterTopicList.isEmpty()) {
            arrayList.add("helpCenter");
        }
        List shipTipsTopicList = content.getShipTipsTopicList();
        if (shipTipsTopicList == null || shipTipsTopicList.isEmpty()) {
            arrayList.add("shipTips");
        }
        LinkedHashTreeMap<String, Activity> activities = content.getActivities();
        if (activities == null || activities.isEmpty()) {
            arrayList.add("activities");
        }
        LinkedHashTreeMap<String, Product> products = content.getProducts();
        if (products != null && !products.isEmpty()) {
            return arrayList;
        }
        arrayList.add("products");
        return arrayList;
    }

    private final void sendTrackNewRelicMissingNodes(List<String> invalidFields) {
        HashMap map = new HashMap();
        map.put("missingNodes", StringUtils.join(invalidFields, ","));
        this.analyticsHelper.recordCustomEvent("MissingContentData", "missing.nodes.content", map);
    }

    public final void trackMissingDays(Content content) {
        Long lValueOf;
        Voyage voyage;
        if (content == null || (voyage = content.getVoyage()) == null) {
            lValueOf = null;
        } else {
            String startDate = voyage.getStartDate();
            Intrinsics.checkNotNullExpressionValue(startDate, "getStartDate(...)");
            String endDate = content.getVoyage().getEndDate();
            Intrinsics.checkNotNullExpressionValue(endDate, "getEndDate(...)");
            lValueOf = Long.valueOf(countOfDaysBetweenDates(startDate, endDate));
        }
        if (content == null || lValueOf == null) {
            return;
        }
        long jLongValue = lValueOf.longValue();
        List<VoyageCalendarDay> voyageDays = content.getVoyageDays();
        Intrinsics.checkNotNullExpressionValue(voyageDays, "getVoyageDays(...)");
        List<String> listValidateDaysMessed = validateDaysMessed(jLongValue, voyageDays);
        List<String> list = listValidateDaysMessed;
        if (list == null || list.isEmpty()) {
            return;
        }
        sendTrackNewRelicCalendarDayMissing(listValidateDaysMessed);
    }

    private final long countOfDaysBetweenDates(String startDate, String endDate) {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return ChronoUnit.DAYS.between(LocalDate.parse(startDate, dateTimeFormatterOfPattern), LocalDate.parse(endDate, dateTimeFormatterOfPattern));
    }

    private final List<String> validateDaysMessed(long voyageDays, List<VoyageCalendarDay> voyageDaySummary) {
        VoyageCalendarDay voyageCalendarDay;
        ArrayList arrayList = new ArrayList();
        if (1 <= voyageDays) {
            long j = 1;
            while (true) {
                String str = "Day-" + j;
                List<VoyageCalendarDay> list = voyageDaySummary;
                if ((list instanceof Collection) && list.isEmpty()) {
                    arrayList.add(str);
                    break;
                }
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        arrayList.add(str);
                        break;
                    }
                    voyageCalendarDay = (VoyageCalendarDay) it.next();
                } while (!Intrinsics.areEqual(voyageCalendarDay != null ? voyageCalendarDay.getId() : null, str));
                if (j == voyageDays) {
                    break;
                }
                j++;
            }
        }
        return arrayList;
    }

    private final void sendTrackNewRelicCalendarDayMissing(List<String> daysMissing) {
        HashMap map = new HashMap();
        map.put("missingDay", StringUtils.join(daysMissing, ", "));
        this.analyticsHelper.recordCustomEvent("CalendarDayMissing", "", map);
    }
}
