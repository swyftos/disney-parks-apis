package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b6\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010!J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÎ\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0003J\t\u0010G\u001a\u00020\u000fHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0019R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0019¨\u0006I"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FeatureValue;", "Ljava/io/Serializable;", "name", "", "title", "hintLabelText", "manualInputTitle", "manualInputSubtitle", "manualInputErrorHint", "manualInputSendButtonTitle", "usingCustomFormatPattern", "", "formattingPattern", "Lcom/disney/wdpro/support/acp/model/FormattingPattern;", "maxScanNumber", "", "manualInputPlaceholder", "vidExtractorReg", "multipleScannedCount", "multipleScannedHint", "multipleScannedMaxHint", "finishButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/FormattingPattern;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getTitle", "getHintLabelText", "getManualInputTitle", "getManualInputSubtitle", "getManualInputErrorHint", "getManualInputSendButtonTitle", "getUsingCustomFormatPattern", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFormattingPattern", "()Lcom/disney/wdpro/support/acp/model/FormattingPattern;", "setFormattingPattern", "(Lcom/disney/wdpro/support/acp/model/FormattingPattern;)V", "getMaxScanNumber", "()Ljava/lang/Integer;", "setMaxScanNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getManualInputPlaceholder", "getVidExtractorReg", "getMultipleScannedCount", "getMultipleScannedHint", "getMultipleScannedMaxHint", "getFinishButtonTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/disney/wdpro/support/acp/model/FormattingPattern;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/acp/model/FeatureValue;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureValue implements Serializable {
    private final String finishButtonTitle;
    private FormattingPattern formattingPattern;
    private final String hintLabelText;
    private final String manualInputErrorHint;
    private final String manualInputPlaceholder;
    private final String manualInputSendButtonTitle;
    private final String manualInputSubtitle;
    private final String manualInputTitle;
    private Integer maxScanNumber;
    private final String multipleScannedCount;
    private final String multipleScannedHint;
    private final String multipleScannedMaxHint;
    private final String name;
    private final String title;
    private final Boolean usingCustomFormatPattern;
    private final String vidExtractorReg;

    public FeatureValue() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    public FeatureValue(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, FormattingPattern formattingPattern, Integer num, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.name = str;
        this.title = str2;
        this.hintLabelText = str3;
        this.manualInputTitle = str4;
        this.manualInputSubtitle = str5;
        this.manualInputErrorHint = str6;
        this.manualInputSendButtonTitle = str7;
        this.usingCustomFormatPattern = bool;
        this.formattingPattern = formattingPattern;
        this.maxScanNumber = num;
        this.manualInputPlaceholder = str8;
        this.vidExtractorReg = str9;
        this.multipleScannedCount = str10;
        this.multipleScannedHint = str11;
        this.multipleScannedMaxHint = str12;
        this.finishButtonTitle = str13;
    }

    public /* synthetic */ FeatureValue(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, FormattingPattern formattingPattern, Integer num, String str8, String str9, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : formattingPattern, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : str10, (i & 8192) != 0 ? null : str11, (i & 16384) != 0 ? null : str12, (i & 32768) != 0 ? null : str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMaxScanNumber() {
        return this.maxScanNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getManualInputPlaceholder() {
        return this.manualInputPlaceholder;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getVidExtractorReg() {
        return this.vidExtractorReg;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMultipleScannedCount() {
        return this.multipleScannedCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMultipleScannedHint() {
        return this.multipleScannedHint;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMultipleScannedMaxHint() {
        return this.multipleScannedMaxHint;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getFinishButtonTitle() {
        return this.finishButtonTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHintLabelText() {
        return this.hintLabelText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getManualInputTitle() {
        return this.manualInputTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getManualInputSubtitle() {
        return this.manualInputSubtitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getManualInputErrorHint() {
        return this.manualInputErrorHint;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getManualInputSendButtonTitle() {
        return this.manualInputSendButtonTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getUsingCustomFormatPattern() {
        return this.usingCustomFormatPattern;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FormattingPattern getFormattingPattern() {
        return this.formattingPattern;
    }

    public final FeatureValue copy(String name, String title, String hintLabelText, String manualInputTitle, String manualInputSubtitle, String manualInputErrorHint, String manualInputSendButtonTitle, Boolean usingCustomFormatPattern, FormattingPattern formattingPattern, Integer maxScanNumber, String manualInputPlaceholder, String vidExtractorReg, String multipleScannedCount, String multipleScannedHint, String multipleScannedMaxHint, String finishButtonTitle) {
        return new FeatureValue(name, title, hintLabelText, manualInputTitle, manualInputSubtitle, manualInputErrorHint, manualInputSendButtonTitle, usingCustomFormatPattern, formattingPattern, maxScanNumber, manualInputPlaceholder, vidExtractorReg, multipleScannedCount, multipleScannedHint, multipleScannedMaxHint, finishButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureValue)) {
            return false;
        }
        FeatureValue featureValue = (FeatureValue) other;
        return Intrinsics.areEqual(this.name, featureValue.name) && Intrinsics.areEqual(this.title, featureValue.title) && Intrinsics.areEqual(this.hintLabelText, featureValue.hintLabelText) && Intrinsics.areEqual(this.manualInputTitle, featureValue.manualInputTitle) && Intrinsics.areEqual(this.manualInputSubtitle, featureValue.manualInputSubtitle) && Intrinsics.areEqual(this.manualInputErrorHint, featureValue.manualInputErrorHint) && Intrinsics.areEqual(this.manualInputSendButtonTitle, featureValue.manualInputSendButtonTitle) && Intrinsics.areEqual(this.usingCustomFormatPattern, featureValue.usingCustomFormatPattern) && Intrinsics.areEqual(this.formattingPattern, featureValue.formattingPattern) && Intrinsics.areEqual(this.maxScanNumber, featureValue.maxScanNumber) && Intrinsics.areEqual(this.manualInputPlaceholder, featureValue.manualInputPlaceholder) && Intrinsics.areEqual(this.vidExtractorReg, featureValue.vidExtractorReg) && Intrinsics.areEqual(this.multipleScannedCount, featureValue.multipleScannedCount) && Intrinsics.areEqual(this.multipleScannedHint, featureValue.multipleScannedHint) && Intrinsics.areEqual(this.multipleScannedMaxHint, featureValue.multipleScannedMaxHint) && Intrinsics.areEqual(this.finishButtonTitle, featureValue.finishButtonTitle);
    }

    public final String getFinishButtonTitle() {
        return this.finishButtonTitle;
    }

    public final FormattingPattern getFormattingPattern() {
        return this.formattingPattern;
    }

    public final String getHintLabelText() {
        return this.hintLabelText;
    }

    public final String getManualInputErrorHint() {
        return this.manualInputErrorHint;
    }

    public final String getManualInputPlaceholder() {
        return this.manualInputPlaceholder;
    }

    public final String getManualInputSendButtonTitle() {
        return this.manualInputSendButtonTitle;
    }

    public final String getManualInputSubtitle() {
        return this.manualInputSubtitle;
    }

    public final String getManualInputTitle() {
        return this.manualInputTitle;
    }

    public final Integer getMaxScanNumber() {
        return this.maxScanNumber;
    }

    public final String getMultipleScannedCount() {
        return this.multipleScannedCount;
    }

    public final String getMultipleScannedHint() {
        return this.multipleScannedHint;
    }

    public final String getMultipleScannedMaxHint() {
        return this.multipleScannedMaxHint;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getUsingCustomFormatPattern() {
        return this.usingCustomFormatPattern;
    }

    public final String getVidExtractorReg() {
        return this.vidExtractorReg;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hintLabelText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.manualInputTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.manualInputSubtitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.manualInputErrorHint;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.manualInputSendButtonTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.usingCustomFormatPattern;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        FormattingPattern formattingPattern = this.formattingPattern;
        int iHashCode9 = (iHashCode8 + (formattingPattern == null ? 0 : formattingPattern.hashCode())) * 31;
        Integer num = this.maxScanNumber;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.manualInputPlaceholder;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vidExtractorReg;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.multipleScannedCount;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.multipleScannedHint;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.multipleScannedMaxHint;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.finishButtonTitle;
        return iHashCode15 + (str13 != null ? str13.hashCode() : 0);
    }

    public final void setFormattingPattern(FormattingPattern formattingPattern) {
        this.formattingPattern = formattingPattern;
    }

    public final void setMaxScanNumber(Integer num) {
        this.maxScanNumber = num;
    }

    public String toString() {
        return "FeatureValue(name=" + this.name + ", title=" + this.title + ", hintLabelText=" + this.hintLabelText + ", manualInputTitle=" + this.manualInputTitle + ", manualInputSubtitle=" + this.manualInputSubtitle + ", manualInputErrorHint=" + this.manualInputErrorHint + ", manualInputSendButtonTitle=" + this.manualInputSendButtonTitle + ", usingCustomFormatPattern=" + this.usingCustomFormatPattern + ", formattingPattern=" + this.formattingPattern + ", maxScanNumber=" + this.maxScanNumber + ", manualInputPlaceholder=" + this.manualInputPlaceholder + ", vidExtractorReg=" + this.vidExtractorReg + ", multipleScannedCount=" + this.multipleScannedCount + ", multipleScannedHint=" + this.multipleScannedHint + ", multipleScannedMaxHint=" + this.multipleScannedMaxHint + ", finishButtonTitle=" + this.finishButtonTitle + ")";
    }
}
