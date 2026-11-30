package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\bH\b\u0007\u0018\u0000 [2\u00020\u0001:\u0002Z[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001c\u0010C\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0007\"\u0004\bE\u0010\tR\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR\u001c\u0010I\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0007\"\u0004\bK\u0010\tR\u001c\u0010L\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0007\"\u0004\bN\u0010\tR\u001c\u0010O\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0007\"\u0004\bQ\u0010\tR\u001c\u0010R\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0007\"\u0004\bT\u0010\tR\u001c\u0010U\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0007\"\u0004\bW\u0010\tR\u0013\u0010X\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0007¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData;", "", "<init>", "()V", "alternateCta", "", "getAlternateCta", "()Ljava/lang/String;", "setAlternateCta", "(Ljava/lang/String;)V", "changePartyCta", "getChangePartyCta", "setChangePartyCta", "header", "getHeader", "setHeader", "howToEnterTitle", "getHowToEnterTitle", "setHowToEnterTitle", "icons", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData$ReviewDetailsIcons;", "getIcons", "()Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData$ReviewDetailsIcons;", "setIcons", "(Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData$ReviewDetailsIcons;)V", "importantAccessibility", "getImportantAccessibility", "setImportantAccessibility", "ineligibleGuestsHeader", "getIneligibleGuestsHeader", "setIneligibleGuestsHeader", "ineligibleGuestsWarningText", "getIneligibleGuestsWarningText", "setIneligibleGuestsWarningText", "joinLoading", "getJoinLoading", "setJoinLoading", "launching", "getLaunching", "setLaunching", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "maxPartySizeExceededMessage", "getMaxPartySizeExceededMessage", "setMaxPartySizeExceededMessage", "noEligibleGuestsWarningText", "getNoEligibleGuestsWarningText", "setNoEligibleGuestsWarningText", "noLinkedTicketsOrPasses", "getNoLinkedTicketsOrPasses", "setNoLinkedTicketsOrPasses", "refreshDetailsMessage", "getRefreshDetailsMessage", "setRefreshDetailsMessage", "selectGuestsWarningText", "getSelectGuestsWarningText", "setSelectGuestsWarningText", "updated", "getUpdated", "setUpdated", "updateScreenWarningMessage", "getUpdateScreenWarningMessage", "setUpdateScreenWarningMessage", "updateScreenWarningMessageDefault", "getUpdateScreenWarningMessageDefault", "setUpdateScreenWarningMessageDefault", "updateScreenWarningTitle", "getUpdateScreenWarningTitle", "setUpdateScreenWarningTitle", "validOn", "getValidOn", "setValidOn", "vqHeaderTitle", "getVqHeaderTitle", "setVqHeaderTitle", "yourPartyHeader", "getYourPartyHeader", "setYourPartyHeader", "yourPartyHeaderAccessibility", "getYourPartyHeaderAccessibility", "setYourPartyHeaderAccessibility", "yourPartySizeHeader", "getYourPartySizeHeader", "setYourPartySizeHeader", "queueUnavailableMessage", "getQueueUnavailableMessage", "ReviewDetailsIcons", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ReviewDetailsData {

    @NotNull
    public static final String KEY = "reviewDetails";

    @Nullable
    private String alternateCta;

    @Nullable
    private String changePartyCta;

    @Nullable
    private String header;

    @Nullable
    private String howToEnterTitle;

    @NotNull
    private ReviewDetailsIcons icons = new ReviewDetailsIcons();

    @Nullable
    private String importantAccessibility;

    @Nullable
    private String ineligibleGuestsHeader;

    @Nullable
    private String ineligibleGuestsWarningText;

    @Nullable
    private String joinLoading;

    @Nullable
    private String launching;

    @Nullable
    private String loading;

    @Nullable
    private String mainCta;

    @Nullable
    private String maxPartySizeExceededMessage;

    @Nullable
    private String noEligibleGuestsWarningText;

    @Nullable
    private String noLinkedTicketsOrPasses;

    @Nullable
    private final String queueUnavailableMessage;

    @Nullable
    private String refreshDetailsMessage;

    @Nullable
    private String selectGuestsWarningText;

    @Nullable
    private String updateScreenWarningMessage;

    @Nullable
    private String updateScreenWarningMessageDefault;

    @Nullable
    private String updateScreenWarningTitle;

    @Nullable
    private String updated;

    @Nullable
    private String validOn;

    @Nullable
    private String vqHeaderTitle;

    @Nullable
    private String yourPartyHeader;

    @Nullable
    private String yourPartyHeaderAccessibility;

    @Nullable
    private String yourPartySizeHeader;
    public static final int $stable = 8;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/ReviewDetailsData$ReviewDetailsIcons;", "", "<init>", "()V", "ineligibleGuestsIcon", "", "getIneligibleGuestsIcon", "()Ljava/lang/String;", "setIneligibleGuestsIcon", "(Ljava/lang/String;)V", "selectGuestsIcon", "getSelectGuestsIcon", "setSelectGuestsIcon", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    public static final class ReviewDetailsIcons {
        public static final int $stable = 8;

        @Nullable
        private String ineligibleGuestsIcon;

        @Nullable
        private String selectGuestsIcon;

        @Nullable
        public final String getIneligibleGuestsIcon() {
            return this.ineligibleGuestsIcon;
        }

        @Nullable
        public final String getSelectGuestsIcon() {
            return this.selectGuestsIcon;
        }

        public final void setIneligibleGuestsIcon(@Nullable String str) {
            this.ineligibleGuestsIcon = str;
        }

        public final void setSelectGuestsIcon(@Nullable String str) {
            this.selectGuestsIcon = str;
        }
    }

    @Nullable
    public final String getAlternateCta() {
        return this.alternateCta;
    }

    @Nullable
    public final String getChangePartyCta() {
        return this.changePartyCta;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getHowToEnterTitle() {
        return this.howToEnterTitle;
    }

    @NotNull
    public final ReviewDetailsIcons getIcons() {
        return this.icons;
    }

    @Nullable
    public final String getImportantAccessibility() {
        return this.importantAccessibility;
    }

    @Nullable
    public final String getIneligibleGuestsHeader() {
        return this.ineligibleGuestsHeader;
    }

    @Nullable
    public final String getIneligibleGuestsWarningText() {
        return this.ineligibleGuestsWarningText;
    }

    @Nullable
    public final String getJoinLoading() {
        return this.joinLoading;
    }

    @Nullable
    public final String getLaunching() {
        return this.launching;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    public final String getMaxPartySizeExceededMessage() {
        return this.maxPartySizeExceededMessage;
    }

    @Nullable
    public final String getNoEligibleGuestsWarningText() {
        return this.noEligibleGuestsWarningText;
    }

    @Nullable
    public final String getNoLinkedTicketsOrPasses() {
        return this.noLinkedTicketsOrPasses;
    }

    @Nullable
    public final String getQueueUnavailableMessage() {
        return this.queueUnavailableMessage;
    }

    @Nullable
    public final String getRefreshDetailsMessage() {
        return this.refreshDetailsMessage;
    }

    @Nullable
    public final String getSelectGuestsWarningText() {
        return this.selectGuestsWarningText;
    }

    @Nullable
    public final String getUpdateScreenWarningMessage() {
        return this.updateScreenWarningMessage;
    }

    @Nullable
    public final String getUpdateScreenWarningMessageDefault() {
        return this.updateScreenWarningMessageDefault;
    }

    @Nullable
    public final String getUpdateScreenWarningTitle() {
        return this.updateScreenWarningTitle;
    }

    @Nullable
    public final String getUpdated() {
        return this.updated;
    }

    @Nullable
    public final String getValidOn() {
        return this.validOn;
    }

    @Nullable
    public final String getVqHeaderTitle() {
        return this.vqHeaderTitle;
    }

    @Nullable
    public final String getYourPartyHeader() {
        return this.yourPartyHeader;
    }

    @Nullable
    public final String getYourPartyHeaderAccessibility() {
        return this.yourPartyHeaderAccessibility;
    }

    @Nullable
    public final String getYourPartySizeHeader() {
        return this.yourPartySizeHeader;
    }

    public final void setAlternateCta(@Nullable String str) {
        this.alternateCta = str;
    }

    public final void setChangePartyCta(@Nullable String str) {
        this.changePartyCta = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setHowToEnterTitle(@Nullable String str) {
        this.howToEnterTitle = str;
    }

    public final void setIcons(@NotNull ReviewDetailsIcons reviewDetailsIcons) {
        Intrinsics.checkNotNullParameter(reviewDetailsIcons, "<set-?>");
        this.icons = reviewDetailsIcons;
    }

    public final void setImportantAccessibility(@Nullable String str) {
        this.importantAccessibility = str;
    }

    public final void setIneligibleGuestsHeader(@Nullable String str) {
        this.ineligibleGuestsHeader = str;
    }

    public final void setIneligibleGuestsWarningText(@Nullable String str) {
        this.ineligibleGuestsWarningText = str;
    }

    public final void setJoinLoading(@Nullable String str) {
        this.joinLoading = str;
    }

    public final void setLaunching(@Nullable String str) {
        this.launching = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setMaxPartySizeExceededMessage(@Nullable String str) {
        this.maxPartySizeExceededMessage = str;
    }

    public final void setNoEligibleGuestsWarningText(@Nullable String str) {
        this.noEligibleGuestsWarningText = str;
    }

    public final void setNoLinkedTicketsOrPasses(@Nullable String str) {
        this.noLinkedTicketsOrPasses = str;
    }

    public final void setRefreshDetailsMessage(@Nullable String str) {
        this.refreshDetailsMessage = str;
    }

    public final void setSelectGuestsWarningText(@Nullable String str) {
        this.selectGuestsWarningText = str;
    }

    public final void setUpdateScreenWarningMessage(@Nullable String str) {
        this.updateScreenWarningMessage = str;
    }

    public final void setUpdateScreenWarningMessageDefault(@Nullable String str) {
        this.updateScreenWarningMessageDefault = str;
    }

    public final void setUpdateScreenWarningTitle(@Nullable String str) {
        this.updateScreenWarningTitle = str;
    }

    public final void setUpdated(@Nullable String str) {
        this.updated = str;
    }

    public final void setValidOn(@Nullable String str) {
        this.validOn = str;
    }

    public final void setVqHeaderTitle(@Nullable String str) {
        this.vqHeaderTitle = str;
    }

    public final void setYourPartyHeader(@Nullable String str) {
        this.yourPartyHeader = str;
    }

    public final void setYourPartyHeaderAccessibility(@Nullable String str) {
        this.yourPartyHeaderAccessibility = str;
    }

    public final void setYourPartySizeHeader(@Nullable String str) {
        this.yourPartySizeHeader = str;
    }
}
