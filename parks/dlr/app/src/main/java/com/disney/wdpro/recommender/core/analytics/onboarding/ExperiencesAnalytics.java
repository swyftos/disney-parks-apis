package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsCategory;
import com.disney.wdpro.recommender.core.model.ExperienceAnalyticsItem;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012JW\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010#\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\f¢\u0006\u0004\b#\u0010$JK\u0010%\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J]\u00100\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u00192\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0019¢\u0006\u0004\b0\u00101JA\u00103\u001a\u00020\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\b\b\u0002\u00102\u001a\u00020\f¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "", RecommenderThemerConstants.PARTY_SIZE, "", "trackLoadingFavoriteExperiences$recommender_lib_release", "(Ljava/lang/String;I)V", "trackLoadingFavoriteExperiences", "", RecommenderConstants.SELECTED_DATE, "", "Lcom/disney/wdpro/recommender/core/model/ExperienceAnalyticsCategory;", "analyticsCategories", "", "v1", RecommenderThemerConstants.PARTY_MAKEUP, "parkName", "entitlementsList", "trackFavoriteExperiencesLoad", "(JLjava/util/List;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "categoryName", "friendsAndFamilySize", "partyEligibility", "trackFavoriteExperiencesCategorySelect", "(Ljava/lang/String;JLjava/util/List;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "trackFavoriteExperiencesCategoryVisible", "(Ljava/lang/String;JLjava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "searchResults", "trackFavoriteExperiencesSkip", "(ILjava/lang/String;JI)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "selected", "Lcom/disney/wdpro/recommender/core/model/SList1;", "sList", "isCartOpen", "trackMustDoSelectExperience", "(Ljava/lang/String;JLcom/disney/wdpro/facility/model/Facility;ZILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/SList1;Z)V", "location", "trackFavoriteExperiencesContinue", "(ILjava/lang/String;JLjava/util/List;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExperiencesAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExperiencesAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,435:1\n1869#2:436\n1869#2,2:437\n1870#2:439\n1869#2:440\n1869#2,2:441\n1870#2:443\n295#2,2:444\n1869#2,2:446\n295#2,2:448\n1869#2,2:450\n1869#2:452\n1869#2,2:453\n1870#2:455\n*S KotlinDebug\n*F\n+ 1 ExperiencesAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics\n*L\n55#1:436\n56#1:437,2\n55#1:439\n98#1:440\n99#1:441,2\n98#1:443\n162#1:444,2\n163#1:446,2\n233#1:448,2\n234#1:450,2\n388#1:452\n389#1:453,2\n388#1:455\n*E\n"})
public final class ExperiencesAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final x time;

    @Inject
    public ExperiencesAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    public static /* synthetic */ void trackFavoriteExperiencesCategoryVisible$default(ExperiencesAnalytics experiencesAnalytics, String str, long j, List list, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        experiencesAnalytics.trackFavoriteExperiencesCategoryVisible(str, j, list, i, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3);
    }

    public static /* synthetic */ void trackFavoriteExperiencesContinue$default(ExperiencesAnalytics experiencesAnalytics, int i, String str, long j, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        experiencesAnalytics.trackFavoriteExperiencesContinue(i, str, j, list, (i2 & 16) != 0 ? "" : str2);
    }

    public static /* synthetic */ void trackFavoriteExperiencesSkip$default(ExperiencesAnalytics experiencesAnalytics, int i, String str, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            str = "";
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        experiencesAnalytics.trackFavoriteExperiencesSkip(i, str, j, i2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b9  */
    public final void trackFavoriteExperiencesCategorySelect(@NotNull String categoryName, long selectedDate, @Nullable List<ExperienceAnalyticsCategory> analyticsCategories, int partySize, @NotNull String partyMakeup, @NotNull String parkName, int friendsAndFamilySize, @NotNull String partyEligibility) {
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(partyEligibility, "partyEligibility");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        String str2 = "";
        if (analyticsCategories != null) {
            Iterator<T> it = analyticsCategories.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ExperienceAnalyticsCategory) next).getCategoryName(), categoryName));
            ExperienceAnalyticsCategory experienceAnalyticsCategory = (ExperienceAnalyticsCategory) next;
            if (experienceAnalyticsCategory != null) {
                str = "";
                for (ExperienceAnalyticsItem experienceAnalyticsItem : experienceAnalyticsCategory.getExperiences()) {
                    str2 = ((Object) str2) + this.analyticsUtils.getProductString$recommender_lib_release(experienceAnalyticsCategory.getCategoryName(), this.destinationCode == DestinationCode.DLR ? experienceAnalyticsItem.getIsAvailable() : experienceAnalyticsItem.getIsVQCapable(), false, experienceAnalyticsItem.getExperienceItem(), partySize) + RecommenderConstants.COMMA;
                    SList1 sList = experienceAnalyticsItem.getSList();
                    if (sList != null) {
                        str = ((Object) str) + sList + RecommenderConstants.COMMA;
                    }
                }
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        String strRemoveSuffix = StringsKt.removeSuffix(str2, RecommenderConstants.COMMA);
        String strRemoveSuffix2 = StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
        String str3 = StringsKt.contains$default(categoryName, "Unavailable", false, 2, (Object) null) ? "event209" : "event210";
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("location", parkName), TuplesKt.to("s.list1", strRemoveSuffix2), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("&&events", "event140," + str3), TuplesKt.to("friendsfamily.size", String.valueOf(friendsAndFamilySize)), TuplesKt.to("party.eligibility", partyEligibility)});
        if (strRemoveSuffix.length() > 0) {
            mapHashMapOf.put("&&products", strRemoveSuffix);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b(StringsKt.replace$default("SelectExperiences_CategorySelect[CAT]", "[CAT]", categoryName, false, 4, (Object) null), mapHashMapOf);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    public final void trackFavoriteExperiencesCategoryVisible(@NotNull String categoryName, long selectedDate, @Nullable List<ExperienceAnalyticsCategory> analyticsCategories, int partySize, @NotNull String partyMakeup, @NotNull String parkName) {
        String str;
        Object next;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        String str2 = "";
        if (analyticsCategories != null) {
            Iterator<T> it = analyticsCategories.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((ExperienceAnalyticsCategory) next).getCategoryName(), categoryName));
            ExperienceAnalyticsCategory experienceAnalyticsCategory = (ExperienceAnalyticsCategory) next;
            if (experienceAnalyticsCategory != null) {
                str = "";
                for (ExperienceAnalyticsItem experienceAnalyticsItem : experienceAnalyticsCategory.getExperiences()) {
                    str2 = ((Object) str2) + this.analyticsUtils.getProductString$recommender_lib_release(experienceAnalyticsCategory.getCategoryName(), this.destinationCode == DestinationCode.DLR ? experienceAnalyticsItem.getIsAvailable() : experienceAnalyticsItem.getIsVQCapable(), false, experienceAnalyticsItem.getExperienceItem(), partySize) + RecommenderConstants.COMMA;
                    SList1 sList = experienceAnalyticsItem.getSList();
                    if (sList != null) {
                        str = ((Object) str) + sList + RecommenderConstants.COMMA;
                    }
                }
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        String strRemoveSuffix = StringsKt.removeSuffix(str2, RecommenderConstants.COMMA);
        String strRemoveSuffix2 = StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
        String str3 = StringsKt.contains$default(categoryName, "Unavailable", false, 2, (Object) null) ? "event209" : "event210";
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("location", parkName), TuplesKt.to("s.list1", strRemoveSuffix2), TuplesKt.to("&&events", "event140," + str3), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (strRemoveSuffix.length() > 0) {
            mapHashMapOf.put("&&products", strRemoveSuffix);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b(StringsKt.replace$default("SelectExperiences_CategoryVisible[CAT]", "[CAT]", categoryName, false, 4, (Object) null), mapHashMapOf);
    }

    public final void trackFavoriteExperiencesContinue(int partySize, @NotNull String partyMakeup, long selectedDate, @NotNull List<ExperienceAnalyticsCategory> analyticsCategories, @NotNull String location) {
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(analyticsCategories, "analyticsCategories");
        Intrinsics.checkNotNullParameter(location, "location");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        String str = "";
        String str2 = "";
        for (ExperienceAnalyticsCategory experienceAnalyticsCategory : analyticsCategories) {
            for (ExperienceAnalyticsItem experienceAnalyticsItem : experienceAnalyticsCategory.getExperiences()) {
                if (experienceAnalyticsItem.getSelected()) {
                    str = ((Object) str) + this.analyticsUtils.getProductStringV2$recommender_lib_release(experienceAnalyticsCategory.getCategoryName(), experienceAnalyticsItem.getExperienceItem(), partySize) + RecommenderConstants.COMMA;
                    SList1 sList = experienceAnalyticsItem.getSList();
                    if (sList != null) {
                        str2 = ((Object) str2) + sList + RecommenderConstants.COMMA;
                    }
                }
            }
        }
        String strRemoveSuffix = StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("location", location), TuplesKt.to("s.list1", StringsKt.removeSuffix(str2, RecommenderConstants.COMMA)), TuplesKt.to("&&events", "event209,event140"), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (strRemoveSuffix.length() > 0) {
            mapHashMapOf.put("&&products", strRemoveSuffix);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b("SelectExperiences_Continue", mapHashMapOf);
    }

    public final void trackFavoriteExperiencesLoad(long selectedDate, @NotNull List<ExperienceAnalyticsCategory> analyticsCategories, @NotNull String fragmentName, boolean v1, int partySize, @NotNull String partyMakeup, @NotNull String parkName, @NotNull String entitlementsList) {
        Intrinsics.checkNotNullParameter(analyticsCategories, "analyticsCategories");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(entitlementsList, "entitlementsList");
        String str = "";
        if (v1) {
            Iterator it = analyticsCategories.iterator();
            String str2 = "";
            while (it.hasNext()) {
                ExperienceAnalyticsCategory experienceAnalyticsCategory = (ExperienceAnalyticsCategory) it.next();
                for (ExperienceAnalyticsItem experienceAnalyticsItem : experienceAnalyticsCategory.getExperiences()) {
                    Iterator it2 = it;
                    ExperienceAnalyticsCategory experienceAnalyticsCategory2 = experienceAnalyticsCategory;
                    str = ((Object) str) + this.analyticsUtils.getProductString$recommender_lib_release(experienceAnalyticsCategory.getCategoryName(), this.destinationCode == DestinationCode.DLR ? experienceAnalyticsItem.getIsAvailable() : experienceAnalyticsItem.getIsVQCapable(), true, experienceAnalyticsItem.getExperienceItem(), partySize) + RecommenderConstants.COMMA;
                    SList1 sList = experienceAnalyticsItem.getSList();
                    if (sList != null) {
                        str2 = ((Object) str2) + sList + RecommenderConstants.COMMA;
                    }
                    it = it2;
                    experienceAnalyticsCategory = experienceAnalyticsCategory2;
                }
            }
            String strRemoveSuffix = StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
            HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("&&events", "event209,event140"), TuplesKt.to("s.list1", StringsKt.removeSuffix(str2, RecommenderConstants.COMMA))});
            if (strRemoveSuffix.length() > 0) {
                mapHashMapOf.put("&&products", strRemoveSuffix);
            }
            this.analyticsHelper.d("tools/experience/buildmyday/selectexperiences", fragmentName, mapHashMapOf);
            return;
        }
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        Iterator it3 = analyticsCategories.iterator();
        int i = 0;
        String str3 = "";
        while (it3.hasNext()) {
            ExperienceAnalyticsCategory experienceAnalyticsCategory3 = (ExperienceAnalyticsCategory) it3.next();
            for (ExperienceAnalyticsItem experienceAnalyticsItem2 : experienceAnalyticsCategory3.getExperiences()) {
                Iterator it4 = it3;
                int i2 = iDaysBetweenTodayAnd;
                int i3 = i;
                str = ((Object) str) + this.analyticsUtils.getProductStringV2$recommender_lib_release(experienceAnalyticsCategory3.getCategoryName(), experienceAnalyticsItem2.getExperienceItem(), partySize) + RecommenderConstants.COMMA;
                SList1 sList2 = experienceAnalyticsItem2.getSList();
                if (sList2 != null) {
                    str3 = ((Object) str3) + sList2 + RecommenderConstants.COMMA;
                }
                i = i3 + 1;
                it3 = it4;
                iDaysBetweenTodayAnd = i2;
            }
        }
        String strRemoveSuffix2 = StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
        HashMap mapHashMapOf2 = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("&&events", "event140"), TuplesKt.to("location", parkName), TuplesKt.to("search.results", String.valueOf(i)), TuplesKt.to("s.list1", StringsKt.removeSuffix(str3, RecommenderConstants.COMMA)), TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("entitlements", entitlementsList)});
        if (strRemoveSuffix2.length() > 0) {
            mapHashMapOf2.put("&&products", strRemoveSuffix2);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf2.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectexperiences", fragmentName, mapHashMapOf2);
    }

    public final void trackFavoriteExperiencesSkip(int partySize, @NotNull String partyMakeup, long selectedDate, int searchResults) {
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("search.results", String.valueOf(searchResults)), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b("SelectExperiences_Skip", mapHashMapOf);
    }

    public final void trackLoadingFavoriteExperiences$recommender_lib_release(@NotNull String fragmentName, int partySize) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (partySize > 0) {
            mapHashMapOf.put("search.partysize", String.valueOf(partySize));
        }
        this.analyticsHelper.d("tools/experience/buildmyday/loadingexperiences", fragmentName, mapHashMapOf);
    }

    public final void trackMustDoSelectExperience(@NotNull String categoryName, long selectedDate, @NotNull Facility facility, boolean selected, int partySize, @NotNull String partyMakeup, @NotNull String parkName, @Nullable SList1 sList, boolean isCartOpen) {
        String string;
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        String productStringV2$recommender_lib_release = this.analyticsUtils.getProductStringV2$recommender_lib_release(categoryName, facility, partySize);
        if (sList == null || (string = sList.toString()) == null) {
            string = "";
        }
        String str = selected ? "cart.add" : "cart.remove";
        String str2 = selected ? "Add" : "Remove";
        Pair pair = TuplesKt.to("link.category", "BuildMyDay");
        Pair pair2 = TuplesKt.to("search.partysize", String.valueOf(partySize));
        Pair pair3 = TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate)));
        Pair pair4 = TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd));
        Pair pair5 = TuplesKt.to("location", parkName);
        Pair pair6 = TuplesKt.to("entitysubtype", facility.getAncestorLand());
        Pair pair7 = TuplesKt.to("page.detailname", facility.getName());
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("onesourceid", StringsKt.split$default(id, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0)), TuplesKt.to("&&events", "event140"), TuplesKt.to("s.list1", string), TuplesKt.to(str, StringUtils.STRING_ONE), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (productStringV2$recommender_lib_release.length() > 0) {
            mapHashMapOf.put("&&products", productStringV2$recommender_lib_release);
        }
        if (isCartOpen) {
            mapHashMapOf.put("cart.open", StringUtils.STRING_ONE);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b(StringsKt.replace$default(StringsKt.replace$default("SelectExperiences_[CAT][ACT]", "[CAT]", categoryName, false, 4, (Object) null), "[ACT]", str2, false, 4, (Object) null), mapHashMapOf);
    }
}
