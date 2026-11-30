package x50;

import c50.RecommenderGenieDay;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dashboard.Action;
import d40.RecommenderLLBundleBannerSectionContent;
import e40.RecommenderPremierBannerSectionContent;
import f40.RecommenderPlanDataContent;
import g40.RecommenderRAActivityContent;
import h40.RecommenderReminderCardContent;
import java.util.List;
import k40.RecommenderAnalyticsCardClickTypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import w50.d;

/* JADX INFO: renamed from: x50.a, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0006\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u0014\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u0014\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u000b\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0018\u0012\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u0014\u0012\u0014\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u0014\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0018\u0012\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u0014\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u00107RG\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010=R+\u0010\u0013\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\b>\u0010:R#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010?\u001a\u0004\b@\u0010AR%\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010?\u001a\u0004\bB\u0010AR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u001b\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010F\u001a\u0004\bG\u0010*R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010C\u001a\u0004\bH\u0010ER#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\bI\u0010AR%\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\u001f\u0010?\u001a\u0004\bJ\u0010AR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b!\u0010C\u001a\u0004\bK\u0010ER#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00148\u0006¢\u0006\f\n\u0004\b\"\u0010?\u001a\u0004\bL\u0010AR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010P\u001a\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lx50/a;", "", "Lc50/a;", "recommenderGenieDay", "Lh40/a;", "recommenderCardContent", "Lkotlin/Function2;", "Lc40/d$a;", "Lkotlin/ParameterName;", APIConstants.JsonKeys.NAME, "reminderType", "", "deeplink", "", "onGpReminderCardTapped", "Lkotlin/Function0;", "onRemoveActionTapped", "Lw50/d;", "Lk40/c;", "analyticsTrackAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "onRACardTapped", "onRACardRemoveTapped", "", "Lg40/a;", "recommendedActivities", "selectedFormattedDate", "Ld40/a;", "bundleBannersContent", "bundleBannerTap", "onBundleRemoved", "Le40/a;", "premierPassBannersContent", "onPremierBannerTap", "Lf40/a;", "planData", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "premierTodayLabel", "<init>", "(Lc50/a;Lh40/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lf40/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lc50/a;", "getRecommenderGenieDay", "()Lc50/a;", "Lh40/a;", "getRecommenderCardContent", "()Lh40/a;", "Lkotlin/jvm/functions/Function2;", "getOnGpReminderCardTapped", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function0;", "getOnRemoveActionTapped", "()Lkotlin/jvm/functions/Function0;", "getAnalyticsTrackAction", "Lkotlin/jvm/functions/Function1;", "getOnRACardTapped", "()Lkotlin/jvm/functions/Function1;", "getOnRACardRemoveTapped", "Ljava/util/List;", "getRecommendedActivities", "()Ljava/util/List;", "Ljava/lang/String;", "getSelectedFormattedDate", "getBundleBannersContent", "getBundleBannerTap", "getOnBundleRemoved", "getPremierPassBannersContent", "getOnPremierBannerTap", "Lf40/a;", "getPlanData", "()Lf40/a;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPremierTodayLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DataLoaded {
    private final Function2<d, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;
    private final Function1<Action.DeepLink, Unit> bundleBannerTap;
    private final List<RecommenderLLBundleBannerSectionContent> bundleBannersContent;
    private final Function1<String, Unit> onBundleRemoved;
    private final Function2<c40.d.a, String, Unit> onGpReminderCardTapped;
    private final Function1<Action.DeepLink, Unit> onPremierBannerTap;
    private final Function1<String, Unit> onRACardRemoveTapped;
    private final Function1<Action.DeepLink, Unit> onRACardTapped;
    private final Function0<Unit> onRemoveActionTapped;
    private final RecommenderPlanDataContent planData;
    private final List<RecommenderPremierBannerSectionContent> premierPassBannersContent;
    private final TextWithAccessibility premierTodayLabel;
    private final List<RecommenderRAActivityContent> recommendedActivities;
    private final RecommenderReminderCardContent recommenderCardContent;
    private final RecommenderGenieDay recommenderGenieDay;
    private final String selectedFormattedDate;

    /* JADX WARN: Multi-variable type inference failed */
    public DataLoaded(RecommenderGenieDay recommenderGenieDay, RecommenderReminderCardContent recommenderReminderCardContent, Function2<? super c40.d.a, ? super String, Unit> function2, Function0<Unit> function0, Function2<? super d, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function3, Function1<? super Action.DeepLink, Unit> function1, Function1<? super String, Unit> function4, List<RecommenderRAActivityContent> list, String str, List<RecommenderLLBundleBannerSectionContent> list2, Function1<? super Action.DeepLink, Unit> function5, Function1<? super String, Unit> function6, List<RecommenderPremierBannerSectionContent> list3, Function1<? super Action.DeepLink, Unit> function7, RecommenderPlanDataContent recommenderPlanDataContent, TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
        Intrinsics.checkNotNullParameter(function2, "onGpReminderCardTapped");
        Intrinsics.checkNotNullParameter(function0, "onRemoveActionTapped");
        Intrinsics.checkNotNullParameter(function3, "analyticsTrackAction");
        Intrinsics.checkNotNullParameter(function1, "onRACardTapped");
        Intrinsics.checkNotNullParameter(function4, "onRACardRemoveTapped");
        Intrinsics.checkNotNullParameter(list, "recommendedActivities");
        Intrinsics.checkNotNullParameter(str, "selectedFormattedDate");
        Intrinsics.checkNotNullParameter(function5, "bundleBannerTap");
        Intrinsics.checkNotNullParameter(function6, "onBundleRemoved");
        Intrinsics.checkNotNullParameter(function7, "onPremierBannerTap");
        this.recommenderGenieDay = recommenderGenieDay;
        this.recommenderCardContent = recommenderReminderCardContent;
        this.onGpReminderCardTapped = function2;
        this.onRemoveActionTapped = function0;
        this.analyticsTrackAction = function3;
        this.onRACardTapped = function1;
        this.onRACardRemoveTapped = function4;
        this.recommendedActivities = list;
        this.selectedFormattedDate = str;
        this.bundleBannersContent = list2;
        this.bundleBannerTap = function5;
        this.onBundleRemoved = function6;
        this.premierPassBannersContent = list3;
        this.onPremierBannerTap = function7;
        this.planData = recommenderPlanDataContent;
        this.premierTodayLabel = textWithAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataLoaded)) {
            return false;
        }
        DataLoaded dataLoaded = (DataLoaded) other;
        return Intrinsics.areEqual(this.recommenderGenieDay, dataLoaded.recommenderGenieDay) && Intrinsics.areEqual(this.recommenderCardContent, dataLoaded.recommenderCardContent) && Intrinsics.areEqual(this.onGpReminderCardTapped, dataLoaded.onGpReminderCardTapped) && Intrinsics.areEqual(this.onRemoveActionTapped, dataLoaded.onRemoveActionTapped) && Intrinsics.areEqual(this.analyticsTrackAction, dataLoaded.analyticsTrackAction) && Intrinsics.areEqual(this.onRACardTapped, dataLoaded.onRACardTapped) && Intrinsics.areEqual(this.onRACardRemoveTapped, dataLoaded.onRACardRemoveTapped) && Intrinsics.areEqual(this.recommendedActivities, dataLoaded.recommendedActivities) && Intrinsics.areEqual(this.selectedFormattedDate, dataLoaded.selectedFormattedDate) && Intrinsics.areEqual(this.bundleBannersContent, dataLoaded.bundleBannersContent) && Intrinsics.areEqual(this.bundleBannerTap, dataLoaded.bundleBannerTap) && Intrinsics.areEqual(this.onBundleRemoved, dataLoaded.onBundleRemoved) && Intrinsics.areEqual(this.premierPassBannersContent, dataLoaded.premierPassBannersContent) && Intrinsics.areEqual(this.onPremierBannerTap, dataLoaded.onPremierBannerTap) && Intrinsics.areEqual(this.planData, dataLoaded.planData) && Intrinsics.areEqual(this.premierTodayLabel, dataLoaded.premierTodayLabel);
    }

    public int hashCode() {
        int iHashCode = this.recommenderGenieDay.hashCode() * 31;
        RecommenderReminderCardContent recommenderReminderCardContent = this.recommenderCardContent;
        int iHashCode2 = (((((((((((((((iHashCode + (recommenderReminderCardContent == null ? 0 : recommenderReminderCardContent.hashCode())) * 31) + this.onGpReminderCardTapped.hashCode()) * 31) + this.onRemoveActionTapped.hashCode()) * 31) + this.analyticsTrackAction.hashCode()) * 31) + this.onRACardTapped.hashCode()) * 31) + this.onRACardRemoveTapped.hashCode()) * 31) + this.recommendedActivities.hashCode()) * 31) + this.selectedFormattedDate.hashCode()) * 31;
        List<RecommenderLLBundleBannerSectionContent> list = this.bundleBannersContent;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.bundleBannerTap.hashCode()) * 31) + this.onBundleRemoved.hashCode()) * 31;
        List<RecommenderPremierBannerSectionContent> list2 = this.premierPassBannersContent;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.onPremierBannerTap.hashCode()) * 31;
        RecommenderPlanDataContent recommenderPlanDataContent = this.planData;
        int iHashCode5 = (iHashCode4 + (recommenderPlanDataContent == null ? 0 : recommenderPlanDataContent.hashCode())) * 31;
        TextWithAccessibility textWithAccessibility = this.premierTodayLabel;
        return iHashCode5 + (textWithAccessibility != null ? textWithAccessibility.hashCode() : 0);
    }

    public String toString() {
        return "DataLoaded(recommenderGenieDay=" + this.recommenderGenieDay + ", recommenderCardContent=" + this.recommenderCardContent + ", onGpReminderCardTapped=" + this.onGpReminderCardTapped + ", onRemoveActionTapped=" + this.onRemoveActionTapped + ", analyticsTrackAction=" + this.analyticsTrackAction + ", onRACardTapped=" + this.onRACardTapped + ", onRACardRemoveTapped=" + this.onRACardRemoveTapped + ", recommendedActivities=" + this.recommendedActivities + ", selectedFormattedDate=" + this.selectedFormattedDate + ", bundleBannersContent=" + this.bundleBannersContent + ", bundleBannerTap=" + this.bundleBannerTap + ", onBundleRemoved=" + this.onBundleRemoved + ", premierPassBannersContent=" + this.premierPassBannersContent + ", onPremierBannerTap=" + this.onPremierBannerTap + ", planData=" + this.planData + ", premierTodayLabel=" + this.premierTodayLabel + ")";
    }
}
