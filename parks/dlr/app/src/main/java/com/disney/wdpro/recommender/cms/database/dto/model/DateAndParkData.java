package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b9\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001a\u0010(\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\t¨\u0006>"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "", "<init>", "()V", "loadingDescription", "", "getLoadingDescription", "()Ljava/lang/String;", "setLoadingDescription", "(Ljava/lang/String;)V", "screenTitle", "getScreenTitle", "setScreenTitle", "selectDateTitle", "getSelectDateTitle", "setSelectDateTitle", "selectDateDescription", "getSelectDateDescription", "setSelectDateDescription", "selectParkTitle", "getSelectParkTitle", "setSelectParkTitle", "selectParkDescription", "getSelectParkDescription", "setSelectParkDescription", "unavailableClose", "getUnavailableClose", "setUnavailableClose", "unavailableDescription", "getUnavailableDescription", "setUnavailableDescription", "unavailableHeader", "getUnavailableHeader", "setUnavailableHeader", "unavailableTryAgain", "getUnavailableTryAgain", "setUnavailableTryAgain", "missingParkSelectionErrorTitle", "getMissingParkSelectionErrorTitle", "setMissingParkSelectionErrorTitle", "missingParkSelectionErrorMessage", "getMissingParkSelectionErrorMessage", "setMissingParkSelectionErrorMessage", "selectParkTimeSliderTitle", "getSelectParkTimeSliderTitle", "setSelectParkTimeSliderTitle", "selectParkTimeSliderDescription", "getSelectParkTimeSliderDescription", "setSelectParkTimeSliderDescription", "selectParkTimeSliderDisclaimer", "getSelectParkTimeSliderDisclaimer", "setSelectParkTimeSliderDisclaimer", "selectParkTimeSliderDisclaimerIcon", "getSelectParkTimeSliderDisclaimerIcon", "setSelectParkTimeSliderDisclaimerIcon", "selectParkTimeSliderDisclaimerBackgroundColor", "getSelectParkTimeSliderDisclaimerBackgroundColor", "setSelectParkTimeSliderDisclaimerBackgroundColor", "selectParkTimeSliderDisclaimerColor", "getSelectParkTimeSliderDisclaimerColor", "setSelectParkTimeSliderDisclaimerColor", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DateAndParkData {

    @NotNull
    public static final String KEY = "dateAndParkScreen";

    @NotNull
    private String loadingDescription = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String selectDateTitle = "";

    @NotNull
    private String selectDateDescription = "";

    @NotNull
    private String selectParkTitle = "";

    @NotNull
    private String selectParkDescription = "";

    @NotNull
    private String unavailableClose = "";

    @NotNull
    private String unavailableDescription = "";

    @NotNull
    private String unavailableHeader = "";

    @NotNull
    private String unavailableTryAgain = "";

    @NotNull
    private String missingParkSelectionErrorTitle = "";

    @NotNull
    private String missingParkSelectionErrorMessage = "";

    @NotNull
    private String selectParkTimeSliderTitle = "";

    @NotNull
    private String selectParkTimeSliderDescription = "";

    @NotNull
    private String selectParkTimeSliderDisclaimer = "";

    @NotNull
    private String selectParkTimeSliderDisclaimerIcon = "";

    @NotNull
    private String selectParkTimeSliderDisclaimerBackgroundColor = "";

    @NotNull
    private String selectParkTimeSliderDisclaimerColor = "";

    @NotNull
    public final String getLoadingDescription() {
        return this.loadingDescription;
    }

    @NotNull
    public final String getMissingParkSelectionErrorMessage() {
        return this.missingParkSelectionErrorMessage;
    }

    @NotNull
    public final String getMissingParkSelectionErrorTitle() {
        return this.missingParkSelectionErrorTitle;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectDateDescription() {
        return this.selectDateDescription;
    }

    @NotNull
    public final String getSelectDateTitle() {
        return this.selectDateTitle;
    }

    @NotNull
    public final String getSelectParkDescription() {
        return this.selectParkDescription;
    }

    @NotNull
    public final String getSelectParkTimeSliderDescription() {
        return this.selectParkTimeSliderDescription;
    }

    @NotNull
    public final String getSelectParkTimeSliderDisclaimer() {
        return this.selectParkTimeSliderDisclaimer;
    }

    @NotNull
    public final String getSelectParkTimeSliderDisclaimerBackgroundColor() {
        return this.selectParkTimeSliderDisclaimerBackgroundColor;
    }

    @NotNull
    public final String getSelectParkTimeSliderDisclaimerColor() {
        return this.selectParkTimeSliderDisclaimerColor;
    }

    @NotNull
    public final String getSelectParkTimeSliderDisclaimerIcon() {
        return this.selectParkTimeSliderDisclaimerIcon;
    }

    @NotNull
    public final String getSelectParkTimeSliderTitle() {
        return this.selectParkTimeSliderTitle;
    }

    @NotNull
    public final String getSelectParkTitle() {
        return this.selectParkTitle;
    }

    @NotNull
    public final String getUnavailableClose() {
        return this.unavailableClose;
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
    public final String getUnavailableTryAgain() {
        return this.unavailableTryAgain;
    }

    public final void setLoadingDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.loadingDescription = str;
    }

    public final void setMissingParkSelectionErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.missingParkSelectionErrorMessage = str;
    }

    public final void setMissingParkSelectionErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.missingParkSelectionErrorTitle = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectDateDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDateDescription = str;
    }

    public final void setSelectDateTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectDateTitle = str;
    }

    public final void setSelectParkDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkDescription = str;
    }

    public final void setSelectParkTimeSliderDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderDescription = str;
    }

    public final void setSelectParkTimeSliderDisclaimer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderDisclaimer = str;
    }

    public final void setSelectParkTimeSliderDisclaimerBackgroundColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderDisclaimerBackgroundColor = str;
    }

    public final void setSelectParkTimeSliderDisclaimerColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderDisclaimerColor = str;
    }

    public final void setSelectParkTimeSliderDisclaimerIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderDisclaimerIcon = str;
    }

    public final void setSelectParkTimeSliderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTimeSliderTitle = str;
    }

    public final void setSelectParkTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTitle = str;
    }

    public final void setUnavailableClose(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableClose = str;
    }

    public final void setUnavailableDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableDescription = str;
    }

    public final void setUnavailableHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableHeader = str;
    }

    public final void setUnavailableTryAgain(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unavailableTryAgain = str;
    }
}
