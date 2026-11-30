package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\b\u0007\u0018\u0000 q2\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001a\u0010.\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001a\u00101\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001a\u00104\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001a\u00107\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001a\u0010:\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001a\u0010=\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR \u0010@\u001a\b\u0012\u0004\u0012\u00020B0AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR\u001a\u0010J\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\tR\u001a\u0010M\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0007\"\u0004\bO\u0010\tR\u001a\u0010P\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0007\"\u0004\bR\u0010\tR\u001a\u0010S\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0007\"\u0004\bU\u0010\tR\u001a\u0010V\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0007\"\u0004\bX\u0010\tR\u001a\u0010Y\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0007\"\u0004\b[\u0010\tR\u001a\u0010\\\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0007\"\u0004\b^\u0010\tR\u001a\u0010_\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0007\"\u0004\ba\u0010\tR\u001a\u0010b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0007\"\u0004\bd\u0010\tR\u001a\u0010e\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010(\"\u0004\bg\u0010*R\u001a\u0010h\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0007\"\u0004\bj\u0010\tR\u001a\u0010k\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0007\"\u0004\bm\u0010\tR\u001a\u0010n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0007\"\u0004\bp\u0010\t¨\u0006r"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "", "<init>", "()V", "accessibilityOneFinger", "", "getAccessibilityOneFinger", "()Ljava/lang/String;", "setAccessibilityOneFinger", "(Ljava/lang/String;)V", "accessibilityParkHours", "getAccessibilityParkHours", "setAccessibilityParkHours", "accessibilitySliderEnd", "getAccessibilitySliderEnd", "setAccessibilitySliderEnd", "accessibilitySliderStart", "getAccessibilitySliderStart", "setAccessibilitySliderStart", "accessibilitySliderUpdateDescription", "getAccessibilitySliderUpdateDescription", "setAccessibilitySliderUpdateDescription", "accessibilityTwoFingers", "getAccessibilityTwoFingers", "setAccessibilityTwoFingers", "continueCta", "getContinueCta", "setContinueCta", "changeParkCta", "getChangeParkCta", "setChangeParkCta", "extraMagicHoursDescription", "getExtraMagicHoursDescription", "setExtraMagicHoursDescription", RecommenderThemerConstants.FORMATTED_HOURS_DESCRIPTION, "getFormattedHoursDescription", "setFormattedHoursDescription", "minimumHourThreshold", "", "getMinimumHourThreshold", "()I", "setMinimumHourThreshold", "(I)V", "parkHeaderFirstPassDescription", "getParkHeaderFirstPassDescription", "setParkHeaderFirstPassDescription", "parkHeaderAdditionalPassDescription", "getParkHeaderAdditionalPassDescription", "setParkHeaderAdditionalPassDescription", "parkFirstPassHeaderTitle", "getParkFirstPassHeaderTitle", "setParkFirstPassHeaderTitle", "parkAdditionalPassHeaderTitle", "getParkAdditionalPassHeaderTitle", "setParkAdditionalPassHeaderTitle", "parkHopDescription", "getParkHopDescription", "setParkHopDescription", "parkHopTitle", "getParkHopTitle", "setParkHopTitle", "parkHopperHoursDescription", "getParkHopperHoursDescription", "setParkHopperHoursDescription", "parkHeaders", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "getParkHeaders", "()Ljava/util/List;", "setParkHeaders", "(Ljava/util/List;)V", "peekViewSelectParkTitle", "getPeekViewSelectParkTitle", "setPeekViewSelectParkTitle", "screenTitle", "getScreenTitle", "setScreenTitle", "selectParkDescription", "getSelectParkDescription", "setSelectParkDescription", "selectParkTitle", "getSelectParkTitle", "setSelectParkTitle", "selectTimeDescription", "getSelectTimeDescription", "setSelectTimeDescription", "selectTimeTitle", "getSelectTimeTitle", "setSelectTimeTitle", "selectNextParkCta", "getSelectNextParkCta", "setSelectNextParkCta", "selectNextParkIcon", "getSelectNextParkIcon", "setSelectNextParkIcon", "selectNextParkIconColor", "getSelectNextParkIconColor", "setSelectNextParkIconColor", "timeDisplayFormat", "getTimeDisplayFormat", "setTimeDisplayFormat", "timeIncrementMinutes", "getTimeIncrementMinutes", "setTimeIncrementMinutes", "transitionDescription", "getTransitionDescription", "setTransitionDescription", "validateParkHopPartyErrorTitle", "getValidateParkHopPartyErrorTitle", "setValidateParkHopPartyErrorTitle", "validateParkHopPartyErrorMessage", "getValidateParkHopPartyErrorMessage", "setValidateParkHopPartyErrorMessage", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ParkTimeData {

    @NotNull
    public static final String KEY = "parkTimeScreen";

    @NotNull
    public static final String TIME_DISPLAY_FORMAT = "h:mm aa";

    @NotNull
    private String accessibilityOneFinger = "";

    @NotNull
    private String accessibilityParkHours = "Park Hours [text]";

    @NotNull
    private String accessibilitySliderEnd = "End Time";

    @NotNull
    private String accessibilitySliderStart = "Start Time";

    @NotNull
    private String accessibilitySliderUpdateDescription = "";

    @NotNull
    private String accessibilityTwoFingers = "";

    @NotNull
    private String continueCta = "";

    @NotNull
    private String changeParkCta = "";

    @NotNull
    private String extraMagicHoursDescription = "";

    @NotNull
    private String formattedHoursDescription = "";
    private int minimumHourThreshold = 1;

    @NotNull
    private String parkHeaderFirstPassDescription = "";

    @NotNull
    private String parkHeaderAdditionalPassDescription = "";

    @NotNull
    private String parkFirstPassHeaderTitle = "";

    @NotNull
    private String parkAdditionalPassHeaderTitle = "";

    @NotNull
    private String parkHopDescription = "";

    @NotNull
    private String parkHopTitle = "";

    @NotNull
    private String parkHopperHoursDescription = "";

    @NotNull
    private List<ParkHeaderData> parkHeaders = CollectionsKt.emptyList();

    @NotNull
    private String peekViewSelectParkTitle = "";

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String selectParkDescription = "";

    @NotNull
    private String selectParkTitle = "";

    @NotNull
    private String selectTimeDescription = "";

    @NotNull
    private String selectTimeTitle = "";

    @NotNull
    private String selectNextParkCta = "";

    @NotNull
    private String selectNextParkIcon = "";

    @NotNull
    private String selectNextParkIconColor = "";

    @NotNull
    private String timeDisplayFormat = TIME_DISPLAY_FORMAT;
    private int timeIncrementMinutes = 60;

    @NotNull
    private String transitionDescription = "";

    @NotNull
    private String validateParkHopPartyErrorTitle = "";

    @NotNull
    private String validateParkHopPartyErrorMessage = "";

    @NotNull
    public final String getAccessibilityOneFinger() {
        return this.accessibilityOneFinger;
    }

    @NotNull
    public final String getAccessibilityParkHours() {
        return this.accessibilityParkHours;
    }

    @NotNull
    public final String getAccessibilitySliderEnd() {
        return this.accessibilitySliderEnd;
    }

    @NotNull
    public final String getAccessibilitySliderStart() {
        return this.accessibilitySliderStart;
    }

    @NotNull
    public final String getAccessibilitySliderUpdateDescription() {
        return this.accessibilitySliderUpdateDescription;
    }

    @NotNull
    public final String getAccessibilityTwoFingers() {
        return this.accessibilityTwoFingers;
    }

    @NotNull
    public final String getChangeParkCta() {
        return this.changeParkCta;
    }

    @NotNull
    public final String getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getExtraMagicHoursDescription() {
        return this.extraMagicHoursDescription;
    }

    @NotNull
    public final String getFormattedHoursDescription() {
        return this.formattedHoursDescription;
    }

    public final int getMinimumHourThreshold() {
        return this.minimumHourThreshold;
    }

    @NotNull
    public final String getParkAdditionalPassHeaderTitle() {
        return this.parkAdditionalPassHeaderTitle;
    }

    @NotNull
    public final String getParkFirstPassHeaderTitle() {
        return this.parkFirstPassHeaderTitle;
    }

    @NotNull
    public final String getParkHeaderAdditionalPassDescription() {
        return this.parkHeaderAdditionalPassDescription;
    }

    @NotNull
    public final String getParkHeaderFirstPassDescription() {
        return this.parkHeaderFirstPassDescription;
    }

    @NotNull
    public final List<ParkHeaderData> getParkHeaders() {
        return this.parkHeaders;
    }

    @NotNull
    public final String getParkHopDescription() {
        return this.parkHopDescription;
    }

    @NotNull
    public final String getParkHopTitle() {
        return this.parkHopTitle;
    }

    @NotNull
    public final String getParkHopperHoursDescription() {
        return this.parkHopperHoursDescription;
    }

    @NotNull
    public final String getPeekViewSelectParkTitle() {
        return this.peekViewSelectParkTitle;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getSelectNextParkCta() {
        return this.selectNextParkCta;
    }

    @NotNull
    public final String getSelectNextParkIcon() {
        return this.selectNextParkIcon;
    }

    @NotNull
    public final String getSelectNextParkIconColor() {
        return this.selectNextParkIconColor;
    }

    @NotNull
    public final String getSelectParkDescription() {
        return this.selectParkDescription;
    }

    @NotNull
    public final String getSelectParkTitle() {
        return this.selectParkTitle;
    }

    @NotNull
    public final String getSelectTimeDescription() {
        return this.selectTimeDescription;
    }

    @NotNull
    public final String getSelectTimeTitle() {
        return this.selectTimeTitle;
    }

    @NotNull
    public final String getTimeDisplayFormat() {
        return this.timeDisplayFormat;
    }

    public final int getTimeIncrementMinutes() {
        return this.timeIncrementMinutes;
    }

    @NotNull
    public final String getTransitionDescription() {
        return this.transitionDescription;
    }

    @NotNull
    public final String getValidateParkHopPartyErrorMessage() {
        return this.validateParkHopPartyErrorMessage;
    }

    @NotNull
    public final String getValidateParkHopPartyErrorTitle() {
        return this.validateParkHopPartyErrorTitle;
    }

    public final void setAccessibilityOneFinger(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityOneFinger = str;
    }

    public final void setAccessibilityParkHours(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityParkHours = str;
    }

    public final void setAccessibilitySliderEnd(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilitySliderEnd = str;
    }

    public final void setAccessibilitySliderStart(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilitySliderStart = str;
    }

    public final void setAccessibilitySliderUpdateDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilitySliderUpdateDescription = str;
    }

    public final void setAccessibilityTwoFingers(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accessibilityTwoFingers = str;
    }

    public final void setChangeParkCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.changeParkCta = str;
    }

    public final void setContinueCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.continueCta = str;
    }

    public final void setExtraMagicHoursDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraMagicHoursDescription = str;
    }

    public final void setFormattedHoursDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.formattedHoursDescription = str;
    }

    public final void setMinimumHourThreshold(int i) {
        this.minimumHourThreshold = i;
    }

    public final void setParkAdditionalPassHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkAdditionalPassHeaderTitle = str;
    }

    public final void setParkFirstPassHeaderTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkFirstPassHeaderTitle = str;
    }

    public final void setParkHeaderAdditionalPassDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHeaderAdditionalPassDescription = str;
    }

    public final void setParkHeaderFirstPassDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHeaderFirstPassDescription = str;
    }

    public final void setParkHeaders(@NotNull List<ParkHeaderData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.parkHeaders = list;
    }

    public final void setParkHopDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHopDescription = str;
    }

    public final void setParkHopTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHopTitle = str;
    }

    public final void setParkHopperHoursDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parkHopperHoursDescription = str;
    }

    public final void setPeekViewSelectParkTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.peekViewSelectParkTitle = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setSelectNextParkCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectNextParkCta = str;
    }

    public final void setSelectNextParkIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectNextParkIcon = str;
    }

    public final void setSelectNextParkIconColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectNextParkIconColor = str;
    }

    public final void setSelectParkDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkDescription = str;
    }

    public final void setSelectParkTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectParkTitle = str;
    }

    public final void setSelectTimeDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTimeDescription = str;
    }

    public final void setSelectTimeTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTimeTitle = str;
    }

    public final void setTimeDisplayFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeDisplayFormat = str;
    }

    public final void setTimeIncrementMinutes(int i) {
        this.timeIncrementMinutes = i;
    }

    public final void setTransitionDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transitionDescription = str;
    }

    public final void setValidateParkHopPartyErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validateParkHopPartyErrorMessage = str;
    }

    public final void setValidateParkHopPartyErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validateParkHopPartyErrorTitle = str;
    }
}
