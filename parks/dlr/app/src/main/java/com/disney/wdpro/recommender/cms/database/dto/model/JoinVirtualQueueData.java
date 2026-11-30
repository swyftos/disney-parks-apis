package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b2\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b0\b\u0007\u0018\u0000 \u008b\u00012\u00020\u0001:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010:\"\u0004\bE\u0010<R\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001a\u0010L\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\tR\u001a\u0010p\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\tR\u001a\u0010s\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\tR\u001a\u0010v\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\tR\u001a\u0010y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0007\"\u0004\b{\u0010\tR\u001a\u0010|\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u0007\"\u0004\b~\u0010\tR\u001c\u0010\u007f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\tR\u001d\u0010\u0082\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\tR\u001d\u0010\u0085\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0007\"\u0005\b\u0087\u0001\u0010\tR\u001d\u0010\u0088\u0001\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u0007\"\u0005\b\u008a\u0001\u0010\t¨\u0006\u008c\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "", "<init>", "()V", "confirmPartyCta", "", "getConfirmPartyCta", "()Ljava/lang/String;", "setConfirmPartyCta", "(Ljava/lang/String;)V", "continueCta", "getContinueCta", "setContinueCta", "headerTitle", "getHeaderTitle", "setHeaderTitle", "headerTitleWait", "getHeaderTitleWait", "setHeaderTitleWait", "headerDescriptionConfirmParty", "getHeaderDescriptionConfirmParty", "setHeaderDescriptionConfirmParty", "headerDescriptionNormal", "getHeaderDescriptionNormal", "setHeaderDescriptionNormal", "headerDescriptionPreConfirmParty", "getHeaderDescriptionPreConfirmParty", "setHeaderDescriptionPreConfirmParty", "headerDescriptionRopeDrop", "getHeaderDescriptionRopeDrop", "setHeaderDescriptionRopeDrop", "headerDescriptionWait", "getHeaderDescriptionWait", "setHeaderDescriptionWait", "joinQueueCta", "getJoinQueueCta", "setJoinQueueCta", "joinQueueCtaAccessibility", "getJoinQueueCtaAccessibility", "setJoinQueueCtaAccessibility", "joinQueueCompletionDeepLink", "getJoinQueueCompletionDeepLink", "setJoinQueueCompletionDeepLink", "joinQueueCompletionDeepLinkParam", "getJoinQueueCompletionDeepLinkParam", "setJoinQueueCompletionDeepLinkParam", "joinQueueDeepLink", "getJoinQueueDeepLink", "setJoinQueueDeepLink", "joinQueueDeepLinkQueueIdParam", "getJoinQueueDeepLinkQueueIdParam", "setJoinQueueDeepLinkQueueIdParam", LottieLoaderFragment.ARG_LOADING_MESSAGE, "getLoadingMessage", "setLoadingMessage", "loadVQMaxFailureCount", "", "getLoadVQMaxFailureCount", "()I", "setLoadVQMaxFailureCount", "(I)V", "mustDoIcon", "getMustDoIcon", "setMustDoIcon", "mustDoMessage", "getMustDoMessage", "setMustDoMessage", "noQueuesDelayMilliseconds", "getNoQueuesDelayMilliseconds", "setNoQueuesDelayMilliseconds", "noQueuesMessage", "getNoQueuesMessage", "setNoQueuesMessage", "pullToRefreshHeaderMessage", "getPullToRefreshHeaderMessage", "setPullToRefreshHeaderMessage", "quickFlowLoadingText", "getQuickFlowLoadingText", "setQuickFlowLoadingText", "quickFlowUnavailableText", "getQuickFlowUnavailableText", "setQuickFlowUnavailableText", "quickFlowLoadingErrorIcon", "getQuickFlowLoadingErrorIcon", "setQuickFlowLoadingErrorIcon", "quickFlowErrorBannerText", "getQuickFlowErrorBannerText", "setQuickFlowErrorBannerText", "quickFlowErrorBannerTitle", "getQuickFlowErrorBannerTitle", "setQuickFlowErrorBannerTitle", "useQuickFlow", "", "getUseQuickFlow", "()Z", "setUseQuickFlow", "(Z)V", "confirmationDeepLink", "getConfirmationDeepLink", "setConfirmationDeepLink", "confirmationJsonResponseParam", "getConfirmationJsonResponseParam", "setConfirmationJsonResponseParam", "screenTitle", "getScreenTitle", "setScreenTitle", "standbyHeaderTitle", "getStandbyHeaderTitle", "setStandbyHeaderTitle", "standbyHeaderDescription", "getStandbyHeaderDescription", "setStandbyHeaderDescription", "waitTimeDescription", "getWaitTimeDescription", "setWaitTimeDescription", "waitTimeDetail", "getWaitTimeDetail", "setWaitTimeDetail", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableRetryHeader", "getUnavailableRetryHeader", "setUnavailableRetryHeader", "unavailableRetryDescription", "getUnavailableRetryDescription", "setUnavailableRetryDescription", "unavailableSkip", "getUnavailableSkip", "setUnavailableSkip", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "unavailableViewMyDay", "getUnavailableViewMyDay", "setUnavailableViewMyDay", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class JoinVirtualQueueData {

    @NotNull
    public static final String KEY = "joinVirtualQueueScreen";
    private int noQueuesDelayMilliseconds;
    private boolean useQuickFlow;

    @NotNull
    private String confirmPartyCta = "";

    @NotNull
    private String continueCta = "";

    @NotNull
    private String headerTitle = "";

    @NotNull
    private String headerTitleWait = "";

    @NotNull
    private String headerDescriptionConfirmParty = "";

    @NotNull
    private String headerDescriptionNormal = "";

    @NotNull
    private String headerDescriptionPreConfirmParty = "";

    @NotNull
    private String headerDescriptionRopeDrop = "";

    @NotNull
    private String headerDescriptionWait = "";

    @NotNull
    private String joinQueueCta = "";

    @NotNull
    private String joinQueueCtaAccessibility = "";

    @NotNull
    private String joinQueueCompletionDeepLink = "";

    @NotNull
    private String joinQueueCompletionDeepLinkParam = "";

    @NotNull
    private String joinQueueDeepLink = "";

    @NotNull
    private String joinQueueDeepLinkQueueIdParam = "";

    @NotNull
    private String loadingMessage = "";
    private int loadVQMaxFailureCount = 3;

    @NotNull
    private String mustDoIcon = "";

    @NotNull
    private String mustDoMessage = "";

    @NotNull
    private String noQueuesMessage = "";

    @NotNull
    private String pullToRefreshHeaderMessage = "";

    @NotNull
    private String quickFlowLoadingText = "";

    @NotNull
    private String quickFlowUnavailableText = "";

    @NotNull
    private String quickFlowLoadingErrorIcon = "";

    @NotNull
    private String quickFlowErrorBannerText = "";

    @NotNull
    private String quickFlowErrorBannerTitle = "";

    @NotNull
    private String confirmationDeepLink = "";

    @NotNull
    private String confirmationJsonResponseParam = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String standbyHeaderTitle = "";

    @NotNull
    private String standbyHeaderDescription = "";

    @NotNull
    private String waitTimeDescription = "";

    @NotNull
    private String waitTimeDetail = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableRetryHeader = "";

    @NotNull
    private String unavailableRetryDescription = "";

    @NotNull
    private String unavailableSkip = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String unavailableViewMyDay = "";

    @NotNull
    public final String getConfirmPartyCta() {
        return this.confirmPartyCta;
    }

    @NotNull
    public final String getConfirmationDeepLink() {
        return this.confirmationDeepLink;
    }

    @NotNull
    public final String getConfirmationJsonResponseParam() {
        return this.confirmationJsonResponseParam;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getHeaderDescriptionConfirmParty() {
        return this.headerDescriptionConfirmParty;
    }

    @NotNull
    public final String getHeaderDescriptionNormal() {
        return this.headerDescriptionNormal;
    }

    @NotNull
    public final String getHeaderDescriptionPreConfirmParty() {
        return this.headerDescriptionPreConfirmParty;
    }

    @NotNull
    public final String getHeaderDescriptionRopeDrop() {
        return this.headerDescriptionRopeDrop;
    }

    @NotNull
    public final String getHeaderDescriptionWait() {
        return this.headerDescriptionWait;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    public final String getHeaderTitleWait() {
        return this.headerTitleWait;
    }

    @NotNull
    public final String getJoinQueueCompletionDeepLink() {
        return this.joinQueueCompletionDeepLink;
    }

    @NotNull
    public final String getJoinQueueCompletionDeepLinkParam() {
        return this.joinQueueCompletionDeepLinkParam;
    }

    @NotNull
    public final String getJoinQueueCta() {
        return this.joinQueueCta;
    }

    @NotNull
    public final String getJoinQueueCtaAccessibility() {
        return this.joinQueueCtaAccessibility;
    }

    @NotNull
    public final String getJoinQueueDeepLink() {
        return this.joinQueueDeepLink;
    }

    @NotNull
    public final String getJoinQueueDeepLinkQueueIdParam() {
        return this.joinQueueDeepLinkQueueIdParam;
    }

    public final int getLoadVQMaxFailureCount() {
        return this.loadVQMaxFailureCount;
    }

    @NotNull
    public final String getLoadingMessage() {
        return this.loadingMessage;
    }

    @NotNull
    public final String getMustDoIcon() {
        return this.mustDoIcon;
    }

    @NotNull
    public final String getMustDoMessage() {
        return this.mustDoMessage;
    }

    public final int getNoQueuesDelayMilliseconds() {
        return this.noQueuesDelayMilliseconds;
    }

    @NotNull
    public final String getNoQueuesMessage() {
        return this.noQueuesMessage;
    }

    @NotNull
    public final String getPullToRefreshHeaderMessage() {
        return this.pullToRefreshHeaderMessage;
    }

    @NotNull
    public final String getQuickFlowErrorBannerText() {
        return this.quickFlowErrorBannerText;
    }

    @NotNull
    public final String getQuickFlowErrorBannerTitle() {
        return this.quickFlowErrorBannerTitle;
    }

    @NotNull
    public final String getQuickFlowLoadingErrorIcon() {
        return this.quickFlowLoadingErrorIcon;
    }

    @NotNull
    public final String getQuickFlowLoadingText() {
        return this.quickFlowLoadingText;
    }

    @NotNull
    public final String getQuickFlowUnavailableText() {
        return this.quickFlowUnavailableText;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getStandbyHeaderDescription() {
        return this.standbyHeaderDescription;
    }

    @NotNull
    public final String getStandbyHeaderTitle() {
        return this.standbyHeaderTitle;
    }

    @NotNull
    public final String getUnavailableDescription() {
        return this.unavailableDescription;
    }

    @NotNull
    public final String getUnavailableHeader() {
        return this.unavailableHeader;
    }

    @NotNull
    public final String getUnavailableRetryDescription() {
        return this.unavailableRetryDescription;
    }

    @NotNull
    public final String getUnavailableRetryHeader() {
        return this.unavailableRetryHeader;
    }

    @NotNull
    public final String getUnavailableSkip() {
        return this.unavailableSkip;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    @NotNull
    public final String getUnavailableViewMyDay() {
        return this.unavailableViewMyDay;
    }

    public final boolean getUseQuickFlow() {
        return this.useQuickFlow;
    }

    @NotNull
    public final String getWaitTimeDescription() {
        return this.waitTimeDescription;
    }

    @NotNull
    public final String getWaitTimeDetail() {
        return this.waitTimeDetail;
    }

    public final void setConfirmPartyCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmPartyCta = str;
    }

    public final void setConfirmationDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmationDeepLink = str;
    }

    public final void setConfirmationJsonResponseParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmationJsonResponseParam = str;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setHeaderDescriptionConfirmParty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescriptionConfirmParty = str;
    }

    public final void setHeaderDescriptionNormal(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescriptionNormal = str;
    }

    public final void setHeaderDescriptionPreConfirmParty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescriptionPreConfirmParty = str;
    }

    public final void setHeaderDescriptionRopeDrop(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescriptionRopeDrop = str;
    }

    public final void setHeaderDescriptionWait(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescriptionWait = str;
    }

    public final void setHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerTitle = str;
    }

    public final void setHeaderTitleWait(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerTitleWait = str;
    }

    public final void setJoinQueueCompletionDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueCompletionDeepLink = str;
    }

    public final void setJoinQueueCompletionDeepLinkParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueCompletionDeepLinkParam = str;
    }

    public final void setJoinQueueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueCta = str;
    }

    public final void setJoinQueueCtaAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueCtaAccessibility = str;
    }

    public final void setJoinQueueDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueDeepLink = str;
    }

    public final void setJoinQueueDeepLinkQueueIdParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.joinQueueDeepLinkQueueIdParam = str;
    }

    public final void setLoadVQMaxFailureCount(int i) {
        this.loadVQMaxFailureCount = i;
    }

    public final void setLoadingMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingMessage = str;
    }

    public final void setMustDoIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mustDoIcon = str;
    }

    public final void setMustDoMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mustDoMessage = str;
    }

    public final void setNoQueuesDelayMilliseconds(int i) {
        this.noQueuesDelayMilliseconds = i;
    }

    public final void setNoQueuesMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noQueuesMessage = str;
    }

    public final void setPullToRefreshHeaderMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pullToRefreshHeaderMessage = str;
    }

    public final void setQuickFlowErrorBannerText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quickFlowErrorBannerText = str;
    }

    public final void setQuickFlowErrorBannerTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quickFlowErrorBannerTitle = str;
    }

    public final void setQuickFlowLoadingErrorIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quickFlowLoadingErrorIcon = str;
    }

    public final void setQuickFlowLoadingText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quickFlowLoadingText = str;
    }

    public final void setQuickFlowUnavailableText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.quickFlowUnavailableText = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setStandbyHeaderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.standbyHeaderDescription = str;
    }

    public final void setStandbyHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.standbyHeaderTitle = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableRetryDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableRetryDescription = str;
    }

    public final void setUnavailableRetryHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableRetryHeader = str;
    }

    public final void setUnavailableSkip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableSkip = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }

    public final void setUnavailableViewMyDay(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableViewMyDay = str;
    }

    public final void setUseQuickFlow(boolean z) {
        this.useQuickFlow = z;
    }

    public final void setWaitTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.waitTimeDescription = str;
    }

    public final void setWaitTimeDetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.waitTimeDetail = str;
    }
}
