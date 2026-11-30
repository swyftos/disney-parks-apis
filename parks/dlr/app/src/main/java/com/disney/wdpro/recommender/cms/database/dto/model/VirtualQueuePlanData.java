package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\u0007\n\u0002\bV\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u000202X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001a\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\tR\u001a\u0010p\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u001a\u0010s\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u001a\u0010v\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\tR\u001a\u0010y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\tR\u001a\u0010|\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0007\"\u0004\b~\u0010\tR\u001c\u0010\u007f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\tR\u001d\u0010\u0082\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\tR\u001d\u0010\u0085\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0007\"\u0005\b\u0087\u0001\u0010\t¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/VirtualQueuePlanData;", "", "<init>", "()V", "groupNumberTitle", "", "getGroupNumberTitle", "()Ljava/lang/String;", "setGroupNumberTitle", "(Ljava/lang/String;)V", "backupGroupNumberTitle", "getBackupGroupNumberTitle", "setBackupGroupNumberTitle", "backupIcon", "getBackupIcon", "setBackupIcon", "backupWarning", "getBackupWarning", "setBackupWarning", "dashboardAnalyticsContentIdExpired", "getDashboardAnalyticsContentIdExpired", "setDashboardAnalyticsContentIdExpired", "dashboardAnalyticsContentIdOpen", "getDashboardAnalyticsContentIdOpen", "setDashboardAnalyticsContentIdOpen", "dashboardAnalyticsContentIdSummoned", "getDashboardAnalyticsContentIdSummoned", "setDashboardAnalyticsContentIdSummoned", "dashboardAnalyticsContentIdUpcoming", "getDashboardAnalyticsContentIdUpcoming", "setDashboardAnalyticsContentIdUpcoming", "defaultQueueContentId", "getDefaultQueueContentId", "setDefaultQueueContentId", "releasedWarning", "getReleasedWarning", "setReleasedWarning", "expiredWarning", "getExpiredWarning", "setExpiredWarning", "estimatedReturnTitle", "getEstimatedReturnTitle", "setEstimatedReturnTitle", "estimatedWaitTimeTitle", "getEstimatedWaitTimeTitle", "setEstimatedWaitTimeTitle", "estimatedWaitTimeDescription", "getEstimatedWaitTimeDescription", "setEstimatedWaitTimeDescription", "lottieAspectRatio", "", "getLottieAspectRatio", "()F", "setLottieAspectRatio", "(F)V", "moduleContextAnalyticsBackup", "getModuleContextAnalyticsBackup", "setModuleContextAnalyticsBackup", "moduleContextAnalyticsExpired", "getModuleContextAnalyticsExpired", "setModuleContextAnalyticsExpired", "moduleContextAnalyticsInProgress", "getModuleContextAnalyticsInProgress", "setModuleContextAnalyticsInProgress", "moduleContextAnalyticsOpenMultiple", "getModuleContextAnalyticsOpenMultiple", "setModuleContextAnalyticsOpenMultiple", "moduleContextAnalyticsOpenSingle", "getModuleContextAnalyticsOpenSingle", "setModuleContextAnalyticsOpenSingle", "moduleContextAnalyticsReleased", "getModuleContextAnalyticsReleased", "setModuleContextAnalyticsReleased", "moduleContextAnalyticsSummoned", "getModuleContextAnalyticsSummoned", "setModuleContextAnalyticsSummoned", "moduleContextAnalyticsUpcomingMultiple", "getModuleContextAnalyticsUpcomingMultiple", "setModuleContextAnalyticsUpcomingMultiple", "moduleContextAnalyticsUpcomingSingle", "getModuleContextAnalyticsUpcomingSingle", "setModuleContextAnalyticsUpcomingSingle", "multipleOpenReminderDescription", "getMultipleOpenReminderDescription", "setMultipleOpenReminderDescription", "multipleOpenPrimaryCta", "getMultipleOpenPrimaryCta", "setMultipleOpenPrimaryCta", "multipleOpenPrimaryCtaDeepLink", "getMultipleOpenPrimaryCtaDeepLink", "setMultipleOpenPrimaryCtaDeepLink", "multipleUpcomingReminderDescription", "getMultipleUpcomingReminderDescription", "setMultipleUpcomingReminderDescription", "multipleUpcomingPrimaryCta", "getMultipleUpcomingPrimaryCta", "setMultipleUpcomingPrimaryCta", "multipleUpcomingPrimaryCtaDeepLink", "getMultipleUpcomingPrimaryCtaDeepLink", "setMultipleUpcomingPrimaryCtaDeepLink", "recommendedHeader", "getRecommendedHeader", "setRecommendedHeader", "singleOpenReminderDescription", "getSingleOpenReminderDescription", "setSingleOpenReminderDescription", "singleOpenPrimaryCta", "getSingleOpenPrimaryCta", "setSingleOpenPrimaryCta", "singleOpenPrimaryCtaDeepLink", "getSingleOpenPrimaryCtaDeepLink", "setSingleOpenPrimaryCtaDeepLink", "singleUpcomingReminderDescription", "getSingleUpcomingReminderDescription", "setSingleUpcomingReminderDescription", "summonedAnytimeDescription", "getSummonedAnytimeDescription", "setSummonedAnytimeDescription", "summonedDescription", "getSummonedDescription", "setSummonedDescription", "timeAndWaitHeader", "getTimeAndWaitHeader", "setTimeAndWaitHeader", "timeAccessibility", "getTimeAccessibility", "setTimeAccessibility", "timeHeader", "getTimeHeader", "setTimeHeader", "waitAccessibility", "getWaitAccessibility", "setWaitAccessibility", "waitHeader", "getWaitHeader", "setWaitHeader", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class VirtualQueuePlanData {
    private float lottieAspectRatio;

    @NotNull
    private String groupNumberTitle = "";

    @NotNull
    private String backupGroupNumberTitle = "";

    @NotNull
    private String backupIcon = "";

    @NotNull
    private String backupWarning = "";

    @NotNull
    private String dashboardAnalyticsContentIdExpired = "";

    @NotNull
    private String dashboardAnalyticsContentIdOpen = "";

    @NotNull
    private String dashboardAnalyticsContentIdSummoned = "";

    @NotNull
    private String dashboardAnalyticsContentIdUpcoming = "";

    @NotNull
    private String defaultQueueContentId = "";

    @NotNull
    private String releasedWarning = "";

    @NotNull
    private String expiredWarning = "";

    @NotNull
    private String estimatedReturnTitle = "";

    @NotNull
    private String estimatedWaitTimeTitle = "";

    @NotNull
    private String estimatedWaitTimeDescription = "";

    @NotNull
    private String moduleContextAnalyticsBackup = "";

    @NotNull
    private String moduleContextAnalyticsExpired = "";

    @NotNull
    private String moduleContextAnalyticsInProgress = "";

    @NotNull
    private String moduleContextAnalyticsOpenMultiple = "";

    @NotNull
    private String moduleContextAnalyticsOpenSingle = "";

    @NotNull
    private String moduleContextAnalyticsReleased = "";

    @NotNull
    private String moduleContextAnalyticsSummoned = "";

    @NotNull
    private String moduleContextAnalyticsUpcomingMultiple = "";

    @NotNull
    private String moduleContextAnalyticsUpcomingSingle = "";

    @NotNull
    private String multipleOpenReminderDescription = "";

    @NotNull
    private String multipleOpenPrimaryCta = "";

    @NotNull
    private String multipleOpenPrimaryCtaDeepLink = "";

    @NotNull
    private String multipleUpcomingReminderDescription = "";

    @NotNull
    private String multipleUpcomingPrimaryCta = "";

    @NotNull
    private String multipleUpcomingPrimaryCtaDeepLink = "";

    @NotNull
    private String recommendedHeader = "";

    @NotNull
    private String singleOpenReminderDescription = "";

    @NotNull
    private String singleOpenPrimaryCta = "";

    @NotNull
    private String singleOpenPrimaryCtaDeepLink = "";

    @NotNull
    private String singleUpcomingReminderDescription = "";

    @NotNull
    private String summonedAnytimeDescription = "";

    @NotNull
    private String summonedDescription = "";

    @NotNull
    private String timeAndWaitHeader = "";

    @NotNull
    private String timeAccessibility = "";

    @NotNull
    private String timeHeader = "";

    @NotNull
    private String waitAccessibility = "";

    @NotNull
    private String waitHeader = "";

    @NotNull
    public final String getBackupGroupNumberTitle() {
        return this.backupGroupNumberTitle;
    }

    @NotNull
    public final String getBackupIcon() {
        return this.backupIcon;
    }

    @NotNull
    public final String getBackupWarning() {
        return this.backupWarning;
    }

    @NotNull
    public final String getDashboardAnalyticsContentIdExpired() {
        return this.dashboardAnalyticsContentIdExpired;
    }

    @NotNull
    public final String getDashboardAnalyticsContentIdOpen() {
        return this.dashboardAnalyticsContentIdOpen;
    }

    @NotNull
    public final String getDashboardAnalyticsContentIdSummoned() {
        return this.dashboardAnalyticsContentIdSummoned;
    }

    @NotNull
    public final String getDashboardAnalyticsContentIdUpcoming() {
        return this.dashboardAnalyticsContentIdUpcoming;
    }

    @NotNull
    public final String getDefaultQueueContentId() {
        return this.defaultQueueContentId;
    }

    @NotNull
    public final String getEstimatedReturnTitle() {
        return this.estimatedReturnTitle;
    }

    @NotNull
    public final String getEstimatedWaitTimeDescription() {
        return this.estimatedWaitTimeDescription;
    }

    @NotNull
    public final String getEstimatedWaitTimeTitle() {
        return this.estimatedWaitTimeTitle;
    }

    @NotNull
    public final String getExpiredWarning() {
        return this.expiredWarning;
    }

    @NotNull
    public final String getGroupNumberTitle() {
        return this.groupNumberTitle;
    }

    public final float getLottieAspectRatio() {
        return this.lottieAspectRatio;
    }

    @NotNull
    public final String getModuleContextAnalyticsBackup() {
        return this.moduleContextAnalyticsBackup;
    }

    @NotNull
    public final String getModuleContextAnalyticsExpired() {
        return this.moduleContextAnalyticsExpired;
    }

    @NotNull
    public final String getModuleContextAnalyticsInProgress() {
        return this.moduleContextAnalyticsInProgress;
    }

    @NotNull
    public final String getModuleContextAnalyticsOpenMultiple() {
        return this.moduleContextAnalyticsOpenMultiple;
    }

    @NotNull
    public final String getModuleContextAnalyticsOpenSingle() {
        return this.moduleContextAnalyticsOpenSingle;
    }

    @NotNull
    public final String getModuleContextAnalyticsReleased() {
        return this.moduleContextAnalyticsReleased;
    }

    @NotNull
    public final String getModuleContextAnalyticsSummoned() {
        return this.moduleContextAnalyticsSummoned;
    }

    @NotNull
    public final String getModuleContextAnalyticsUpcomingMultiple() {
        return this.moduleContextAnalyticsUpcomingMultiple;
    }

    @NotNull
    public final String getModuleContextAnalyticsUpcomingSingle() {
        return this.moduleContextAnalyticsUpcomingSingle;
    }

    @NotNull
    public final String getMultipleOpenPrimaryCta() {
        return this.multipleOpenPrimaryCta;
    }

    @NotNull
    public final String getMultipleOpenPrimaryCtaDeepLink() {
        return this.multipleOpenPrimaryCtaDeepLink;
    }

    @NotNull
    public final String getMultipleOpenReminderDescription() {
        return this.multipleOpenReminderDescription;
    }

    @NotNull
    public final String getMultipleUpcomingPrimaryCta() {
        return this.multipleUpcomingPrimaryCta;
    }

    @NotNull
    public final String getMultipleUpcomingPrimaryCtaDeepLink() {
        return this.multipleUpcomingPrimaryCtaDeepLink;
    }

    @NotNull
    public final String getMultipleUpcomingReminderDescription() {
        return this.multipleUpcomingReminderDescription;
    }

    @NotNull
    public final String getRecommendedHeader() {
        return this.recommendedHeader;
    }

    @NotNull
    public final String getReleasedWarning() {
        return this.releasedWarning;
    }

    @NotNull
    public final String getSingleOpenPrimaryCta() {
        return this.singleOpenPrimaryCta;
    }

    @NotNull
    public final String getSingleOpenPrimaryCtaDeepLink() {
        return this.singleOpenPrimaryCtaDeepLink;
    }

    @NotNull
    public final String getSingleOpenReminderDescription() {
        return this.singleOpenReminderDescription;
    }

    @NotNull
    public final String getSingleUpcomingReminderDescription() {
        return this.singleUpcomingReminderDescription;
    }

    @NotNull
    public final String getSummonedAnytimeDescription() {
        return this.summonedAnytimeDescription;
    }

    @NotNull
    public final String getSummonedDescription() {
        return this.summonedDescription;
    }

    @NotNull
    public final String getTimeAccessibility() {
        return this.timeAccessibility;
    }

    @NotNull
    public final String getTimeAndWaitHeader() {
        return this.timeAndWaitHeader;
    }

    @NotNull
    public final String getTimeHeader() {
        return this.timeHeader;
    }

    @NotNull
    public final String getWaitAccessibility() {
        return this.waitAccessibility;
    }

    @NotNull
    public final String getWaitHeader() {
        return this.waitHeader;
    }

    public final void setBackupGroupNumberTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backupGroupNumberTitle = str;
    }

    public final void setBackupIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backupIcon = str;
    }

    public final void setBackupWarning(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backupWarning = str;
    }

    public final void setDashboardAnalyticsContentIdExpired(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsContentIdExpired = str;
    }

    public final void setDashboardAnalyticsContentIdOpen(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsContentIdOpen = str;
    }

    public final void setDashboardAnalyticsContentIdSummoned(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsContentIdSummoned = str;
    }

    public final void setDashboardAnalyticsContentIdUpcoming(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardAnalyticsContentIdUpcoming = str;
    }

    public final void setDefaultQueueContentId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultQueueContentId = str;
    }

    public final void setEstimatedReturnTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimatedReturnTitle = str;
    }

    public final void setEstimatedWaitTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimatedWaitTimeDescription = str;
    }

    public final void setEstimatedWaitTimeTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimatedWaitTimeTitle = str;
    }

    public final void setExpiredWarning(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.expiredWarning = str;
    }

    public final void setGroupNumberTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupNumberTitle = str;
    }

    public final void setLottieAspectRatio(float f) {
        this.lottieAspectRatio = f;
    }

    public final void setModuleContextAnalyticsBackup(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsBackup = str;
    }

    public final void setModuleContextAnalyticsExpired(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsExpired = str;
    }

    public final void setModuleContextAnalyticsInProgress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsInProgress = str;
    }

    public final void setModuleContextAnalyticsOpenMultiple(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsOpenMultiple = str;
    }

    public final void setModuleContextAnalyticsOpenSingle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsOpenSingle = str;
    }

    public final void setModuleContextAnalyticsReleased(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsReleased = str;
    }

    public final void setModuleContextAnalyticsSummoned(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsSummoned = str;
    }

    public final void setModuleContextAnalyticsUpcomingMultiple(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsUpcomingMultiple = str;
    }

    public final void setModuleContextAnalyticsUpcomingSingle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleContextAnalyticsUpcomingSingle = str;
    }

    public final void setMultipleOpenPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleOpenPrimaryCta = str;
    }

    public final void setMultipleOpenPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleOpenPrimaryCtaDeepLink = str;
    }

    public final void setMultipleOpenReminderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleOpenReminderDescription = str;
    }

    public final void setMultipleUpcomingPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleUpcomingPrimaryCta = str;
    }

    public final void setMultipleUpcomingPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleUpcomingPrimaryCtaDeepLink = str;
    }

    public final void setMultipleUpcomingReminderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.multipleUpcomingReminderDescription = str;
    }

    public final void setRecommendedHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommendedHeader = str;
    }

    public final void setReleasedWarning(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.releasedWarning = str;
    }

    public final void setSingleOpenPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singleOpenPrimaryCta = str;
    }

    public final void setSingleOpenPrimaryCtaDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singleOpenPrimaryCtaDeepLink = str;
    }

    public final void setSingleOpenReminderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singleOpenReminderDescription = str;
    }

    public final void setSingleUpcomingReminderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.singleUpcomingReminderDescription = str;
    }

    public final void setSummonedAnytimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summonedAnytimeDescription = str;
    }

    public final void setSummonedDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summonedDescription = str;
    }

    public final void setTimeAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeAccessibility = str;
    }

    public final void setTimeAndWaitHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeAndWaitHeader = str;
    }

    public final void setTimeHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeHeader = str;
    }

    public final void setWaitAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.waitAccessibility = str;
    }

    public final void setWaitHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.waitHeader = str;
    }
}
