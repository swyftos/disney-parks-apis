package com.disney.hkdluilib.view.optionpickerrevamp;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionPickerItemAccessibility;", "", "containerContentDescription", "", "imageContentDescription", "titleContentDescription", "subtitleContentDescription", "buttonLabelContentDescription", "featureTagContentDescription", "tickContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContainerContentDescription", "()Ljava/lang/String;", "getImageContentDescription", "getTitleContentDescription", "getSubtitleContentDescription", "getButtonLabelContentDescription", "getFeatureTagContentDescription", "getTickContentDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionPickerItemAccessibility {
    public static final int $stable = 0;
    private final String buttonLabelContentDescription;
    private final String containerContentDescription;
    private final String featureTagContentDescription;
    private final String imageContentDescription;
    private final String subtitleContentDescription;
    private final String tickContentDescription;
    private final String titleContentDescription;

    public OptionPickerItemAccessibility() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ OptionPickerItemAccessibility copy$default(OptionPickerItemAccessibility optionPickerItemAccessibility, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionPickerItemAccessibility.containerContentDescription;
        }
        if ((i & 2) != 0) {
            str2 = optionPickerItemAccessibility.imageContentDescription;
        }
        if ((i & 4) != 0) {
            str3 = optionPickerItemAccessibility.titleContentDescription;
        }
        if ((i & 8) != 0) {
            str4 = optionPickerItemAccessibility.subtitleContentDescription;
        }
        if ((i & 16) != 0) {
            str5 = optionPickerItemAccessibility.buttonLabelContentDescription;
        }
        if ((i & 32) != 0) {
            str6 = optionPickerItemAccessibility.featureTagContentDescription;
        }
        if ((i & 64) != 0) {
            str7 = optionPickerItemAccessibility.tickContentDescription;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return optionPickerItemAccessibility.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getButtonLabelContentDescription() {
        return this.buttonLabelContentDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFeatureTagContentDescription() {
        return this.featureTagContentDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTickContentDescription() {
        return this.tickContentDescription;
    }

    public final OptionPickerItemAccessibility copy(String containerContentDescription, String imageContentDescription, String titleContentDescription, String subtitleContentDescription, String buttonLabelContentDescription, String featureTagContentDescription, String tickContentDescription) {
        return new OptionPickerItemAccessibility(containerContentDescription, imageContentDescription, titleContentDescription, subtitleContentDescription, buttonLabelContentDescription, featureTagContentDescription, tickContentDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionPickerItemAccessibility)) {
            return false;
        }
        OptionPickerItemAccessibility optionPickerItemAccessibility = (OptionPickerItemAccessibility) other;
        return Intrinsics.areEqual(this.containerContentDescription, optionPickerItemAccessibility.containerContentDescription) && Intrinsics.areEqual(this.imageContentDescription, optionPickerItemAccessibility.imageContentDescription) && Intrinsics.areEqual(this.titleContentDescription, optionPickerItemAccessibility.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, optionPickerItemAccessibility.subtitleContentDescription) && Intrinsics.areEqual(this.buttonLabelContentDescription, optionPickerItemAccessibility.buttonLabelContentDescription) && Intrinsics.areEqual(this.featureTagContentDescription, optionPickerItemAccessibility.featureTagContentDescription) && Intrinsics.areEqual(this.tickContentDescription, optionPickerItemAccessibility.tickContentDescription);
    }

    public final String getButtonLabelContentDescription() {
        return this.buttonLabelContentDescription;
    }

    public final String getContainerContentDescription() {
        return this.containerContentDescription;
    }

    public final String getFeatureTagContentDescription() {
        return this.featureTagContentDescription;
    }

    public final String getImageContentDescription() {
        return this.imageContentDescription;
    }

    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    public final String getTickContentDescription() {
        return this.tickContentDescription;
    }

    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        String str = this.containerContentDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageContentDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titleContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleContentDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.buttonLabelContentDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.featureTagContentDescription;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tickContentDescription;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "OptionPickerItemAccessibility(containerContentDescription=" + this.containerContentDescription + ", imageContentDescription=" + this.imageContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ", buttonLabelContentDescription=" + this.buttonLabelContentDescription + ", featureTagContentDescription=" + this.featureTagContentDescription + ", tickContentDescription=" + this.tickContentDescription + ")";
    }

    public OptionPickerItemAccessibility(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.containerContentDescription = str;
        this.imageContentDescription = str2;
        this.titleContentDescription = str3;
        this.subtitleContentDescription = str4;
        this.buttonLabelContentDescription = str5;
        this.featureTagContentDescription = str6;
        this.tickContentDescription = str7;
    }

    public /* synthetic */ OptionPickerItemAccessibility(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
