package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtilsKt;
import com.disney.wdpro.recommender.core.analytics.itinerary.SwapExperienceAnalytics;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u0010J\u0015\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/SwapExperienceAnalytics;", "", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "item", "", "trackItineraryLoadingSwapExperiencesScreen", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "trackItinerarySwapExperiencesSwappingAttemptScreen", "existingItem", "linkDetail", "trackItinerarySwapExperiencesChangeExperience", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;)V", "", "currentIndex", "totalExperiences", "trackItinerarySwapExperienceChangeExperienceSwipe", "(IILcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "alertTitle", "alertMessage", "trackItinerarySwapExperienceChangeExperienceError", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;Ljava/lang/String;)V", "trackItinerarySwapExperiencesChangeExperienceFail", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "action", "trackItinerarySwapExperiencesChangeExperienceFailResponse", "newItem", "trackItinerarySwapExperiencesChangeExperienceSuccess", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SwapExperienceAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @Inject
    public SwapExperienceAnalytics(@NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItineraryLoadingSwapExperiencesScreen$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperienceChangeExperienceError$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperienceChangeExperienceSwipe$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperiencesChangeExperience$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperiencesChangeExperienceFail$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperiencesChangeExperienceFailResponse$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperiencesChangeExperienceSuccess$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItinerarySwapExperiencesSwappingAttemptScreen$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    public final void trackItineraryLoadingSwapExperiencesScreen(@NotNull String fragmentName, @NotNull UIRecommenderItem item) {
        String str;
        String str2;
        Map mapCopyOrDefault;
        String str3;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null && (str3 = analyticsContext.get("&&products")) != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str3, true, false));
        }
        Map<String, String> analyticsContext2 = item.getAnalyticsContext();
        Map mutableMap = (analyticsContext2 == null || (mapCopyOrDefault = AnalyticsUtilsKt.copyOrDefault(analyticsContext2, new String[]{"party.size", "status", "search.window", "search.date", "search.windowdays", "search.window", "entitysubtype", "fastpass.park", "location", "onesourceid", "page.detailname", "&&products", "&&events"}, new Function1() { // from class: l50.n
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItineraryLoadingSwapExperiencesScreen$lambda$1((String) obj);
            }
        })) == null) ? null : MapsKt.toMutableMap(mapCopyOrDefault);
        if (mutableMap != null) {
            mutableMap.put("store", "Experience");
            mutableMap.put("s.list1", this.analyticsUtils.makeSListString$recommender_lib_release(item));
            Map<String, String> analyticsContext3 = item.getAnalyticsContext();
            String str4 = "";
            if (analyticsContext3 == null || (str = analyticsContext3.get("search.window")) == null) {
                str = "";
            }
            mutableMap.put("search.time", str);
            mutableMap.put("flow.name", "Genie_Itinerary");
            if (this.destinationCode == DestinationCode.WDW) {
                Map<String, String> analyticsContext4 = item.getAnalyticsContext();
                if (analyticsContext4 != null && (str2 = analyticsContext4.get("party.makeup")) != null) {
                    str4 = str2;
                }
                mutableMap.put("party.makeup", str4);
            }
        }
        this.analyticsHelper.d("tools/experience/myday/changeexperience", fragmentName, mutableMap);
    }

    public final void trackItinerarySwapExperienceChangeExperienceError(@Nullable UIRecommenderItem item, @NotNull String alertTitle, @NotNull String alertMessage) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        if (item == null || (linkedHashMap = item.getAnalyticsContext()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(linkedHashMap, new String[]{"location", "search.window", "search.date", "search.windowdays", "search.time"}, new Function1() { // from class: l50.k
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperienceChangeExperienceError$lambda$0((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("alert.title", alertTitle);
        mutableMap.put("alert.message", alertMessage);
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("ChangeExpError_UserAlert", mutableMap);
    }

    public final void trackItinerarySwapExperienceChangeExperienceSwipe(int currentIndex, int totalExperiences, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"&&events", "&&products", "page.detailname", "location"}, new Function1() { // from class: l50.i
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperienceChangeExperienceSwipe$lambda$1((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("imageorder", currentIndex + RecommenderConstants.COLON + totalExperiences);
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("ChangeExp_Swipe", mutableMap);
    }

    public final void trackItinerarySwapExperiencesChangeExperience(@NotNull UIRecommenderItem existingItem, @NotNull String linkDetail) {
        Intrinsics.checkNotNullParameter(existingItem, "existingItem");
        Intrinsics.checkNotNullParameter(linkDetail, "linkDetail");
        Map<String, String> analyticsContext = existingItem.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(existingItem, str, false, true));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"location", "fastpass.park", "page.detailname", "status", "&&products", "search.window", "search.date", "search.windowdays", "search.time", "&&events", "s.list1"}, new Function1() { // from class: l50.g
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperience$lambda$1((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("mod.start", StringUtils.STRING_ONE);
        mutableMap.put("mod.type", "gexp,Chg:Exp");
        mutableMap.put("link.detail", linkDetail);
        mutableMap.put("flow.name", analyticsContext.getOrDefault("Genie_Itinerary", ""));
        this.analyticsHelper.b("ChangeExp_SelectExperience", mutableMap);
    }

    public final void trackItinerarySwapExperiencesChangeExperienceFail(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"location", "page.detailname", "&&products", "&&events", "search.window", "search.date", "search.windowdays", "search.time"}, new Function1() { // from class: l50.h
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceFail$lambda$1((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("store", "Experience");
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("ChangeExp_Fail", mutableMap);
    }

    public final void trackItinerarySwapExperiencesChangeExperienceFailResponse(@NotNull String action, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"location", "page.detailname", "&&products", "&&events", "search.window", "search.date", "search.windowdays", "search.time"}, new Function1() { // from class: l50.m
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceFailResponse$lambda$1((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("store", "Experience");
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b(action, mutableMap);
    }

    public final void trackItinerarySwapExperiencesChangeExperienceSuccess(@NotNull UIRecommenderItem newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        Map<String, String> analyticsContext = newItem.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(newItem, str, false, true));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"&&events", "location", "page.detailname", "search.window", "search.date", "search.windowdays", "search.time", "&&products"}, new Function1() { // from class: l50.l
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperiencesChangeExperienceSuccess$lambda$1((String) obj);
            }
        }));
        mutableMap.put("link.category", "MyDay");
        mutableMap.put("store", "Experience");
        mutableMap.put("mod.success", StringUtils.STRING_ONE);
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("ChangeExp_Success", mutableMap);
    }

    public final void trackItinerarySwapExperiencesSwappingAttemptScreen(@NotNull String fragmentName, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            analyticsContext = new LinkedHashMap<>();
        }
        String str = analyticsContext.get("&&products");
        if (str != null) {
            analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, true, false));
        }
        Map mutableMap = MapsKt.toMutableMap(AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"location", "page.detailname", "&&products", "&&events"}, new Function1() { // from class: l50.j
            public final Object invoke(Object obj) {
                return SwapExperienceAnalytics.trackItinerarySwapExperiencesSwappingAttemptScreen$lambda$1((String) obj);
            }
        }));
        mutableMap.put("store", "Experience");
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.d("tools/experience/myday/modification/loading", fragmentName, mutableMap);
    }
}
