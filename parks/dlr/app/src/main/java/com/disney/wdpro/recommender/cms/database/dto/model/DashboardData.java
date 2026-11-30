package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0081\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010\u0015R\u001a\u0010I\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER\u001a\u0010L\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0013\"\u0004\bN\u0010\u0015R \u0010O\u001a\b\u0012\u0004\u0012\u00020Q0PX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010V\u001a\u0004\u0018\u00010WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0013\"\u0004\b^\u0010\u0015R\u001a\u0010_\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010C\"\u0004\ba\u0010ER\u001a\u0010b\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010C\"\u0004\bd\u0010ER\u001a\u0010e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0007\"\u0004\bg\u0010\tR\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001a\u0010k\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001a\u0010n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\tR\u001a\u0010q\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0007\"\u0004\bs\u0010\tR\u001a\u0010t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010\u0007\"\u0004\bv\u0010\tR\u001a\u0010w\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010\u0007\"\u0004\by\u0010\tR\u001a\u0010z\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\u0007\"\u0004\b|\u0010\tR!\u0010}\u001a\b\u0012\u0004\u0012\u00020~0PX\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010S\"\u0005\b\u0080\u0001\u0010U¨\u0006\u0082\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "", "<init>", "()V", "accessibilityPlanCount", "", "getAccessibilityPlanCount", "()Ljava/lang/String;", "setAccessibilityPlanCount", "(Ljava/lang/String;)V", "accessibilityTotalPlanCount", "getAccessibilityTotalPlanCount", "setAccessibilityTotalPlanCount", "accessibilityTotalRecommendationCount", "getAccessibilityTotalRecommendationCount", "setAccessibilityTotalRecommendationCount", "cacheTimeSeconds", "", "getCacheTimeSeconds", "()I", "setCacheTimeSeconds", "(I)V", "minAppVersion", "getMinAppVersion", "setMinAppVersion", "minAppVersionV2", "getMinAppVersionV2", "setMinAppVersionV2", "progress0Url", "getProgress0Url", "setProgress0Url", "progress0Accessibility", "getProgress0Accessibility", "setProgress0Accessibility", "progress1Url", "getProgress1Url", "setProgress1Url", "progress1Accessibility", "getProgress1Accessibility", "setProgress1Accessibility", "progress2Url", "getProgress2Url", "setProgress2Url", "progress2Accessibility", "getProgress2Accessibility", "setProgress2Accessibility", "progress3Url", "getProgress3Url", "setProgress3Url", "progress3Accessibility", "getProgress3Accessibility", "setProgress3Accessibility", "progress4Url", "getProgress4Url", "setProgress4Url", "progress4Accessibility", "getProgress4Accessibility", "setProgress4Accessibility", "progress5Url", "getProgress5Url", "setProgress5Url", "progress5Accessibility", "getProgress5Accessibility", "setProgress5Accessibility", "allowTimedUpdates", "", "getAllowTimedUpdates", "()Z", "setAllowTimedUpdates", "(Z)V", "timeDriftMinutes", "getTimeDriftMinutes", "setTimeDriftMinutes", "allowStatusUpdates", "getAllowStatusUpdates", "setAllowStatusUpdates", "statusUpdateMinutes", "getStatusUpdateMinutes", "setStatusUpdateMinutes", "dashboardTypes", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "getDashboardTypes", "()Ljava/util/List;", "setDashboardTypes", "(Ljava/util/List;)V", "maxRACardDisplayImpressionsTypes", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "getMaxRACardDisplayImpressionsTypes", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "setMaxRACardDisplayImpressionsTypes", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;)V", "maxPlanCount", "getMaxPlanCount", "setMaxPlanCount", "enableDisplayingUpsellForStandby", "getEnableDisplayingUpsellForStandby", "setEnableDisplayingUpsellForStandby", "enableDisplayingUpsellForVirtualQueue", "getEnableDisplayingUpsellForVirtualQueue", "setEnableDisplayingUpsellForVirtualQueue", "nextPlansSubCardAnalyticsClickAction", "getNextPlansSubCardAnalyticsClickAction", "setNextPlansSubCardAnalyticsClickAction", "nextPlansSListFormat", "getNextPlansSListFormat", "setNextPlansSListFormat", "nextPlansGEXPStatusFormat", "getNextPlansGEXPStatusFormat", "setNextPlansGEXPStatusFormat", "nextPlansVQStatusFormat", "getNextPlansVQStatusFormat", "setNextPlansVQStatusFormat", "nextPlansLinkTypeContent", "getNextPlansLinkTypeContent", "setNextPlansLinkTypeContent", "nextPlansLinkTypePrimaryButton", "getNextPlansLinkTypePrimaryButton", "setNextPlansLinkTypePrimaryButton", "nextPlansLinkTypeSecondaryButton", "getNextPlansLinkTypeSecondaryButton", "setNextPlansLinkTypeSecondaryButton", "nextPlansLinkTypeFooterButton", "getNextPlansLinkTypeFooterButton", "setNextPlansLinkTypeFooterButton", "modules", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "getModules", "setModules", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DashboardData {

    @NotNull
    public static final String KEY = "dashboard";
    private boolean allowStatusUpdates;
    private boolean allowTimedUpdates;
    private int cacheTimeSeconds;
    private boolean enableDisplayingUpsellForStandby;
    private boolean enableDisplayingUpsellForVirtualQueue;

    @Nullable
    private RecommenderMaxRACardDisplayImpressionsConfig maxRACardDisplayImpressionsTypes;
    private int statusUpdateMinutes;
    private int timeDriftMinutes;

    @NotNull
    private String accessibilityPlanCount = "";

    @NotNull
    private String accessibilityTotalPlanCount = "";

    @NotNull
    private String accessibilityTotalRecommendationCount = "";

    @NotNull
    private String minAppVersion = "";

    @NotNull
    private String minAppVersionV2 = "";

    @NotNull
    private String progress0Url = "";

    @NotNull
    private String progress0Accessibility = "";

    @NotNull
    private String progress1Url = "";

    @NotNull
    private String progress1Accessibility = "";

    @NotNull
    private String progress2Url = "";

    @NotNull
    private String progress2Accessibility = "";

    @NotNull
    private String progress3Url = "";

    @NotNull
    private String progress3Accessibility = "";

    @NotNull
    private String progress4Url = "";

    @NotNull
    private String progress4Accessibility = "";

    @NotNull
    private String progress5Url = "";

    @NotNull
    private String progress5Accessibility = "";

    @NotNull
    private List<DashboardTypeData> dashboardTypes = CollectionsKt.emptyList();
    private int maxPlanCount = 1;

    @NotNull
    private String nextPlansSubCardAnalyticsClickAction = "";

    @NotNull
    private String nextPlansSListFormat = "";

    @NotNull
    private String nextPlansGEXPStatusFormat = "";

    @NotNull
    private String nextPlansVQStatusFormat = "";

    @NotNull
    private String nextPlansLinkTypeContent = "";

    @NotNull
    private String nextPlansLinkTypePrimaryButton = "";

    @NotNull
    private String nextPlansLinkTypeSecondaryButton = "";

    @NotNull
    private String nextPlansLinkTypeFooterButton = "";

    @NotNull
    private List<DashboardModuleData> modules = CollectionsKt.emptyList();

    @NotNull
    public final String getAccessibilityPlanCount() {
        return this.accessibilityPlanCount;
    }

    @NotNull
    public final String getAccessibilityTotalPlanCount() {
        return this.accessibilityTotalPlanCount;
    }

    @NotNull
    public final String getAccessibilityTotalRecommendationCount() {
        return this.accessibilityTotalRecommendationCount;
    }

    public final boolean getAllowStatusUpdates() {
        return this.allowStatusUpdates;
    }

    public final boolean getAllowTimedUpdates() {
        return this.allowTimedUpdates;
    }

    public final int getCacheTimeSeconds() {
        return this.cacheTimeSeconds;
    }

    @NotNull
    public final List<DashboardTypeData> getDashboardTypes() {
        return this.dashboardTypes;
    }

    public final boolean getEnableDisplayingUpsellForStandby() {
        return this.enableDisplayingUpsellForStandby;
    }

    public final boolean getEnableDisplayingUpsellForVirtualQueue() {
        return this.enableDisplayingUpsellForVirtualQueue;
    }

    public final int getMaxPlanCount() {
        return this.maxPlanCount;
    }

    @Nullable
    public final RecommenderMaxRACardDisplayImpressionsConfig getMaxRACardDisplayImpressionsTypes() {
        return this.maxRACardDisplayImpressionsTypes;
    }

    @NotNull
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final String getMinAppVersionV2() {
        return this.minAppVersionV2;
    }

    @NotNull
    public final List<DashboardModuleData> getModules() {
        return this.modules;
    }

    @NotNull
    public final String getNextPlansGEXPStatusFormat() {
        return this.nextPlansGEXPStatusFormat;
    }

    @NotNull
    public final String getNextPlansLinkTypeContent() {
        return this.nextPlansLinkTypeContent;
    }

    @NotNull
    public final String getNextPlansLinkTypeFooterButton() {
        return this.nextPlansLinkTypeFooterButton;
    }

    @NotNull
    public final String getNextPlansLinkTypePrimaryButton() {
        return this.nextPlansLinkTypePrimaryButton;
    }

    @NotNull
    public final String getNextPlansLinkTypeSecondaryButton() {
        return this.nextPlansLinkTypeSecondaryButton;
    }

    @NotNull
    public final String getNextPlansSListFormat() {
        return this.nextPlansSListFormat;
    }

    @NotNull
    public final String getNextPlansSubCardAnalyticsClickAction() {
        return this.nextPlansSubCardAnalyticsClickAction;
    }

    @NotNull
    public final String getNextPlansVQStatusFormat() {
        return this.nextPlansVQStatusFormat;
    }

    @NotNull
    public final String getProgress0Accessibility() {
        return this.progress0Accessibility;
    }

    @NotNull
    public final String getProgress0Url() {
        return this.progress0Url;
    }

    @NotNull
    public final String getProgress1Accessibility() {
        return this.progress1Accessibility;
    }

    @NotNull
    public final String getProgress1Url() {
        return this.progress1Url;
    }

    @NotNull
    public final String getProgress2Accessibility() {
        return this.progress2Accessibility;
    }

    @NotNull
    public final String getProgress2Url() {
        return this.progress2Url;
    }

    @NotNull
    public final String getProgress3Accessibility() {
        return this.progress3Accessibility;
    }

    @NotNull
    public final String getProgress3Url() {
        return this.progress3Url;
    }

    @NotNull
    public final String getProgress4Accessibility() {
        return this.progress4Accessibility;
    }

    @NotNull
    public final String getProgress4Url() {
        return this.progress4Url;
    }

    @NotNull
    public final String getProgress5Accessibility() {
        return this.progress5Accessibility;
    }

    @NotNull
    public final String getProgress5Url() {
        return this.progress5Url;
    }

    public final int getStatusUpdateMinutes() {
        return this.statusUpdateMinutes;
    }

    public final int getTimeDriftMinutes() {
        return this.timeDriftMinutes;
    }

    public final void setAccessibilityPlanCount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityPlanCount = str;
    }

    public final void setAccessibilityTotalPlanCount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTotalPlanCount = str;
    }

    public final void setAccessibilityTotalRecommendationCount(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTotalRecommendationCount = str;
    }

    public final void setAllowStatusUpdates(boolean z) {
        this.allowStatusUpdates = z;
    }

    public final void setAllowTimedUpdates(boolean z) {
        this.allowTimedUpdates = z;
    }

    public final void setCacheTimeSeconds(int i) {
        this.cacheTimeSeconds = i;
    }

    public final void setDashboardTypes(@NotNull List<DashboardTypeData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dashboardTypes = list;
    }

    public final void setEnableDisplayingUpsellForStandby(boolean z) {
        this.enableDisplayingUpsellForStandby = z;
    }

    public final void setEnableDisplayingUpsellForVirtualQueue(boolean z) {
        this.enableDisplayingUpsellForVirtualQueue = z;
    }

    public final void setMaxPlanCount(int i) {
        this.maxPlanCount = i;
    }

    public final void setMaxRACardDisplayImpressionsTypes(@Nullable RecommenderMaxRACardDisplayImpressionsConfig recommenderMaxRACardDisplayImpressionsConfig) {
        this.maxRACardDisplayImpressionsTypes = recommenderMaxRACardDisplayImpressionsConfig;
    }

    public final void setMinAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minAppVersion = str;
    }

    public final void setMinAppVersionV2(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minAppVersionV2 = str;
    }

    public final void setModules(@NotNull List<DashboardModuleData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.modules = list;
    }

    public final void setNextPlansGEXPStatusFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansGEXPStatusFormat = str;
    }

    public final void setNextPlansLinkTypeContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansLinkTypeContent = str;
    }

    public final void setNextPlansLinkTypeFooterButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansLinkTypeFooterButton = str;
    }

    public final void setNextPlansLinkTypePrimaryButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansLinkTypePrimaryButton = str;
    }

    public final void setNextPlansLinkTypeSecondaryButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansLinkTypeSecondaryButton = str;
    }

    public final void setNextPlansSListFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansSListFormat = str;
    }

    public final void setNextPlansSubCardAnalyticsClickAction(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansSubCardAnalyticsClickAction = str;
    }

    public final void setNextPlansVQStatusFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextPlansVQStatusFormat = str;
    }

    public final void setProgress0Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress0Accessibility = str;
    }

    public final void setProgress0Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress0Url = str;
    }

    public final void setProgress1Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress1Accessibility = str;
    }

    public final void setProgress1Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress1Url = str;
    }

    public final void setProgress2Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress2Accessibility = str;
    }

    public final void setProgress2Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress2Url = str;
    }

    public final void setProgress3Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress3Accessibility = str;
    }

    public final void setProgress3Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress3Url = str;
    }

    public final void setProgress4Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress4Accessibility = str;
    }

    public final void setProgress4Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress4Url = str;
    }

    public final void setProgress5Accessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress5Accessibility = str;
    }

    public final void setProgress5Url(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.progress5Url = str;
    }

    public final void setStatusUpdateMinutes(int i) {
        this.statusUpdateMinutes = i;
    }

    public final void setTimeDriftMinutes(int i) {
        this.timeDriftMinutes = i;
    }
}
