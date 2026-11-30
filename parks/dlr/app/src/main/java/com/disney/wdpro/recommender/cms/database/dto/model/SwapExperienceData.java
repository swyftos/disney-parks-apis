package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b6\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\t¨\u0006;"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "", "<init>", "()V", "accessibilityHeader", "", "getAccessibilityHeader", "()Ljava/lang/String;", "setAccessibilityHeader", "(Ljava/lang/String;)V", "accessibilityOption", "getAccessibilityOption", "setAccessibilityOption", "accessibilityPlanUpdated", "getAccessibilityPlanUpdated", "setAccessibilityPlanUpdated", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "keepExperienceCta", "getKeepExperienceCta", "setKeepExperienceCta", "loadingDescription", "getLoadingDescription", "setLoadingDescription", "screenTitle", "getScreenTitle", "setScreenTitle", "selectExperienceCta", "getSelectExperienceCta", "setSelectExperienceCta", "swapDescription", "getSwapDescription", "setSwapDescription", "swapIndexDescription", "getSwapIndexDescription", "setSwapIndexDescription", "transitionDescription", "getTransitionDescription", "setTransitionDescription", "swappingTransitionDescription", "getSwappingTransitionDescription", "setSwappingTransitionDescription", "getSwapsErrorHeader", "getGetSwapsErrorHeader", "setGetSwapsErrorHeader", "getSwapsNoneHeader", "getGetSwapsNoneHeader", "setGetSwapsNoneHeader", "getSwapsNoneDescription", "getGetSwapsNoneDescription", "setGetSwapsNoneDescription", "swapErrorHeader", "getSwapErrorHeader", "setSwapErrorHeader", "swapRetryDescription", "getSwapRetryDescription", "setSwapRetryDescription", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class SwapExperienceData {

    @NotNull
    public static final String KEY = "swapExperienceScreen";

    @NotNull
    private String accessibilityHeader = "";

    @NotNull
    private String accessibilityOption = "";

    @NotNull
    private String accessibilityPlanUpdated = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String keepExperienceCta = "";

    @NotNull
    private String loadingDescription = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String selectExperienceCta = "";

    @NotNull
    private String swapDescription = "";

    @NotNull
    private String swapIndexDescription = "";

    @NotNull
    private String transitionDescription = "";

    @NotNull
    private String swappingTransitionDescription = "";

    @NotNull
    private String getSwapsErrorHeader = "";

    @NotNull
    private String getSwapsNoneHeader = "";

    @NotNull
    private String getSwapsNoneDescription = "";

    @NotNull
    private String swapErrorHeader = "";

    @NotNull
    private String swapRetryDescription = "";

    @NotNull
    public final String getAccessibilityHeader() {
        return this.accessibilityHeader;
    }

    @NotNull
    public final String getAccessibilityOption() {
        return this.accessibilityOption;
    }

    @NotNull
    public final String getAccessibilityPlanUpdated() {
        return this.accessibilityPlanUpdated;
    }

    @NotNull
    public final String getGetSwapsErrorHeader() {
        return this.getSwapsErrorHeader;
    }

    @NotNull
    public final String getGetSwapsNoneDescription() {
        return this.getSwapsNoneDescription;
    }

    @NotNull
    public final String getGetSwapsNoneHeader() {
        return this.getSwapsNoneHeader;
    }

    @NotNull
    public final String getKeepExperienceCta() {
        return this.keepExperienceCta;
    }

    @NotNull
    public final String getLoadingDescription() {
        return this.loadingDescription;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectExperienceCta() {
        return this.selectExperienceCta;
    }

    @NotNull
    public final String getSwapDescription() {
        return this.swapDescription;
    }

    @NotNull
    public final String getSwapErrorHeader() {
        return this.swapErrorHeader;
    }

    @NotNull
    public final String getSwapIndexDescription() {
        return this.swapIndexDescription;
    }

    @NotNull
    public final String getSwapRetryDescription() {
        return this.swapRetryDescription;
    }

    @NotNull
    public final String getSwappingTransitionDescription() {
        return this.swappingTransitionDescription;
    }

    @NotNull
    public final String getTransitionDescription() {
        return this.transitionDescription;
    }

    @NotNull
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    public final void setAccessibilityHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityHeader = str;
    }

    public final void setAccessibilityOption(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityOption = str;
    }

    public final void setAccessibilityPlanUpdated(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityPlanUpdated = str;
    }

    public final void setGetSwapsErrorHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getSwapsErrorHeader = str;
    }

    public final void setGetSwapsNoneDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getSwapsNoneDescription = str;
    }

    public final void setGetSwapsNoneHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getSwapsNoneHeader = str;
    }

    public final void setKeepExperienceCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.keepExperienceCta = str;
    }

    public final void setLoadingDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingDescription = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectExperienceCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectExperienceCta = str;
    }

    public final void setSwapDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapDescription = str;
    }

    public final void setSwapErrorHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapErrorHeader = str;
    }

    public final void setSwapIndexDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapIndexDescription = str;
    }

    public final void setSwapRetryDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swapRetryDescription = str;
    }

    public final void setSwappingTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.swappingTransitionDescription = str;
    }

    public final void setTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transitionDescription = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }
}
