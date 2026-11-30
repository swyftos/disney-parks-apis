package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b'\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001pB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001a\u0010I\u001a\u00020JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001a\u0010R\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001a\u0010U\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u001a\u0010X\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0007\"\u0004\bZ\u0010\tR\u001a\u0010[\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\tR\u001a\u0010^\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\tR\u001a\u0010a\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\tR\u001a\u0010d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\tR\u001a\u0010g\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\tR\u001a\u0010j\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\tR\u001a\u0010m\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\t¨\u0006q"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "", "<init>", "()V", "continueCta", "", "getContinueCta", "()Ljava/lang/String;", "setContinueCta", "(Ljava/lang/String;)V", "getArrivalWindow", "getGetArrivalWindow", "setGetArrivalWindow", "getEACta", "getGetEACta", "setGetEACta", "getEACtaAccessibility", "getGetEACtaAccessibility", "setGetEACtaAccessibility", "getEACompletionDeepLink", "getGetEACompletionDeepLink", "setGetEACompletionDeepLink", "getEACompletionDeepLinkParam", "getGetEACompletionDeepLinkParam", "setGetEACompletionDeepLinkParam", "getEADeepLink", "getGetEADeepLink", "setGetEADeepLink", "getEADeepLinkAvailTimeFormat", "getGetEADeepLinkAvailTimeFormat", "setGetEADeepLinkAvailTimeFormat", "getEADeepLinkAvailTimeParam", "getGetEADeepLinkAvailTimeParam", "setGetEADeepLinkAvailTimeParam", "getEADeepLinkFacilityIdParam", "getGetEADeepLinkFacilityIdParam", "setGetEADeepLinkFacilityIdParam", "getEADeepLinkProductIdParam", "getGetEADeepLinkProductIdParam", "setGetEADeepLinkProductIdParam", "getEADetail", "getGetEADetail", "setGetEADetail", "headerTitle", "getHeaderTitle", "setHeaderTitle", "headerDescription", "getHeaderDescription", "setHeaderDescription", LottieLoaderFragment.ARG_LOADING_MESSAGE, "getLoadingMessage", "setLoadingMessage", "mustDoIcon", "getMustDoIcon", "setMustDoIcon", "mustDoMessage", "getMustDoMessage", "setMustDoMessage", "nextAvailableReturnTime", "getNextAvailableReturnTime", "setNextAvailableReturnTime", "noEAsMessage", "getNoEAsMessage", "setNoEAsMessage", "noEAsDelayMilliseconds", "", "getNoEAsDelayMilliseconds", "()I", "setNoEAsDelayMilliseconds", "(I)V", "noWaitTimeDescription", "getNoWaitTimeDescription", "setNoWaitTimeDescription", "passCompletionDeepLinkOnUpsell", "", "getPassCompletionDeepLinkOnUpsell", "()Z", "setPassCompletionDeepLinkOnUpsell", "(Z)V", "purchasePriceDetail", "getPurchasePriceDetail", "setPurchasePriceDetail", "redeemPassBetween", "getRedeemPassBetween", "setRedeemPassBetween", "screenTitle", "getScreenTitle", "setScreenTitle", "standbyHeaderDescription", "getStandbyHeaderDescription", "setStandbyHeaderDescription", "standbyHeaderTitle", "getStandbyHeaderTitle", "setStandbyHeaderTitle", "standbyWaitDescription", "getStandbyWaitDescription", "setStandbyWaitDescription", "standbyWaitDetail", "getStandbyWaitDetail", "setStandbyWaitDetail", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "unavailableSkip", "getUnavailableSkip", "setUnavailableSkip", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class GetFlexExpeditedAccessData {

    @NotNull
    public static final String KEY = "getFlexExpeditedAccessScreen";
    private int noEAsDelayMilliseconds;
    private boolean passCompletionDeepLinkOnUpsell;

    @NotNull
    private String continueCta = "";

    @NotNull
    private String getArrivalWindow = "";

    @NotNull
    private String getEACta = "";

    @NotNull
    private String getEACtaAccessibility = "";

    @NotNull
    private String getEACompletionDeepLink = "";

    @NotNull
    private String getEACompletionDeepLinkParam = "";

    @NotNull
    private String getEADeepLink = "";

    @NotNull
    private String getEADeepLinkAvailTimeFormat = "";

    @NotNull
    private String getEADeepLinkAvailTimeParam = "";

    @NotNull
    private String getEADeepLinkFacilityIdParam = "";

    @NotNull
    private String getEADeepLinkProductIdParam = "";

    @NotNull
    private String getEADetail = "";

    @NotNull
    private String headerTitle = "";

    @NotNull
    private String headerDescription = "";

    @NotNull
    private String loadingMessage = "";

    @NotNull
    private String mustDoIcon = "";

    @NotNull
    private String mustDoMessage = "";

    @NotNull
    private String nextAvailableReturnTime = "";

    @NotNull
    private String noEAsMessage = "";

    @NotNull
    private String noWaitTimeDescription = "";

    @NotNull
    private String purchasePriceDetail = "";

    @NotNull
    private String redeemPassBetween = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String standbyHeaderDescription = "";

    @NotNull
    private String standbyHeaderTitle = "";

    @NotNull
    private String standbyWaitDescription = "";

    @NotNull
    private String standbyWaitDetail = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String unavailableSkip = "";

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getGetArrivalWindow() {
        return this.getArrivalWindow;
    }

    @NotNull
    public final String getGetEACompletionDeepLink() {
        return this.getEACompletionDeepLink;
    }

    @NotNull
    public final String getGetEACompletionDeepLinkParam() {
        return this.getEACompletionDeepLinkParam;
    }

    @NotNull
    public final String getGetEACta() {
        return this.getEACta;
    }

    @NotNull
    public final String getGetEACtaAccessibility() {
        return this.getEACtaAccessibility;
    }

    @NotNull
    public final String getGetEADeepLink() {
        return this.getEADeepLink;
    }

    @NotNull
    public final String getGetEADeepLinkAvailTimeFormat() {
        return this.getEADeepLinkAvailTimeFormat;
    }

    @NotNull
    public final String getGetEADeepLinkAvailTimeParam() {
        return this.getEADeepLinkAvailTimeParam;
    }

    @NotNull
    public final String getGetEADeepLinkFacilityIdParam() {
        return this.getEADeepLinkFacilityIdParam;
    }

    @NotNull
    public final String getGetEADeepLinkProductIdParam() {
        return this.getEADeepLinkProductIdParam;
    }

    @NotNull
    public final String getGetEADetail() {
        return this.getEADetail;
    }

    @NotNull
    public final String getHeaderDescription() {
        return this.headerDescription;
    }

    @NotNull
    public final String getHeaderTitle() {
        return this.headerTitle;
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

    @NotNull
    public final String getNextAvailableReturnTime() {
        return this.nextAvailableReturnTime;
    }

    public final int getNoEAsDelayMilliseconds() {
        return this.noEAsDelayMilliseconds;
    }

    @NotNull
    public final String getNoEAsMessage() {
        return this.noEAsMessage;
    }

    @NotNull
    public final String getNoWaitTimeDescription() {
        return this.noWaitTimeDescription;
    }

    public final boolean getPassCompletionDeepLinkOnUpsell() {
        return this.passCompletionDeepLinkOnUpsell;
    }

    @NotNull
    public final String getPurchasePriceDetail() {
        return this.purchasePriceDetail;
    }

    @NotNull
    public final String getRedeemPassBetween() {
        return this.redeemPassBetween;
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
    public final String getStandbyWaitDescription() {
        return this.standbyWaitDescription;
    }

    @NotNull
    public final String getStandbyWaitDetail() {
        return this.standbyWaitDetail;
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
    public final String getUnavailableSkip() {
        return this.unavailableSkip;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setGetArrivalWindow(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getArrivalWindow = str;
    }

    public final void setGetEACompletionDeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEACompletionDeepLink = str;
    }

    public final void setGetEACompletionDeepLinkParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEACompletionDeepLinkParam = str;
    }

    public final void setGetEACta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEACta = str;
    }

    public final void setGetEACtaAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEACtaAccessibility = str;
    }

    public final void setGetEADeepLink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADeepLink = str;
    }

    public final void setGetEADeepLinkAvailTimeFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADeepLinkAvailTimeFormat = str;
    }

    public final void setGetEADeepLinkAvailTimeParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADeepLinkAvailTimeParam = str;
    }

    public final void setGetEADeepLinkFacilityIdParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADeepLinkFacilityIdParam = str;
    }

    public final void setGetEADeepLinkProductIdParam(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADeepLinkProductIdParam = str;
    }

    public final void setGetEADetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getEADetail = str;
    }

    public final void setHeaderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerDescription = str;
    }

    public final void setHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.headerTitle = str;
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

    public final void setNextAvailableReturnTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nextAvailableReturnTime = str;
    }

    public final void setNoEAsDelayMilliseconds(int i) {
        this.noEAsDelayMilliseconds = i;
    }

    public final void setNoEAsMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noEAsMessage = str;
    }

    public final void setNoWaitTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noWaitTimeDescription = str;
    }

    public final void setPassCompletionDeepLinkOnUpsell(boolean z) {
        this.passCompletionDeepLinkOnUpsell = z;
    }

    public final void setPurchasePriceDetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.purchasePriceDetail = str;
    }

    public final void setRedeemPassBetween(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redeemPassBetween = str;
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

    public final void setStandbyWaitDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.standbyWaitDescription = str;
    }

    public final void setStandbyWaitDetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.standbyWaitDetail = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableSkip(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableSkip = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }
}
