package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDrillTitleStatusDescriptionRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001f\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b \u0010\u0012R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b!\u0010\u0012¨\u0006\""}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/MusterDrillTitleStatusDescriptionRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "", "title", "statusText", "statusIcon", "statusIconColor", "description", "accessibilityTitle", "accessibilityStatus", "accessibilityDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getStatusText", "getStatusIcon", "getStatusIconColor", "getDescription", "getAccessibilityTitle", "getAccessibilityStatus", "getAccessibilityDescription", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MusterDrillTitleStatusDescriptionRM implements RecyclerViewType, Serializable {
    private final String accessibilityDescription;
    private final String accessibilityStatus;
    private final String accessibilityTitle;
    private final String description;
    private final String statusIcon;
    private final String statusIconColor;
    private final String statusText;
    private final String title;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusterDrillTitleStatusDescriptionRM)) {
            return false;
        }
        MusterDrillTitleStatusDescriptionRM musterDrillTitleStatusDescriptionRM = (MusterDrillTitleStatusDescriptionRM) other;
        return Intrinsics.areEqual(this.title, musterDrillTitleStatusDescriptionRM.title) && Intrinsics.areEqual(this.statusText, musterDrillTitleStatusDescriptionRM.statusText) && Intrinsics.areEqual(this.statusIcon, musterDrillTitleStatusDescriptionRM.statusIcon) && Intrinsics.areEqual(this.statusIconColor, musterDrillTitleStatusDescriptionRM.statusIconColor) && Intrinsics.areEqual(this.description, musterDrillTitleStatusDescriptionRM.description) && Intrinsics.areEqual(this.accessibilityTitle, musterDrillTitleStatusDescriptionRM.accessibilityTitle) && Intrinsics.areEqual(this.accessibilityStatus, musterDrillTitleStatusDescriptionRM.accessibilityStatus) && Intrinsics.areEqual(this.accessibilityDescription, musterDrillTitleStatusDescriptionRM.accessibilityDescription);
    }

    public int getViewType() {
        return 136;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.statusText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.statusIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.statusIconColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.accessibilityTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.accessibilityStatus;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.accessibilityDescription;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "MusterDrillTitleStatusDescriptionRM(title=" + this.title + ", statusText=" + this.statusText + ", statusIcon=" + this.statusIcon + ", statusIconColor=" + this.statusIconColor + ", description=" + this.description + ", accessibilityTitle=" + this.accessibilityTitle + ", accessibilityStatus=" + this.accessibilityStatus + ", accessibilityDescription=" + this.accessibilityDescription + ')';
    }

    public MusterDrillTitleStatusDescriptionRM(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.title = str;
        this.statusText = str2;
        this.statusIcon = str3;
        this.statusIconColor = str4;
        this.description = str5;
        this.accessibilityTitle = str6;
        this.accessibilityStatus = str7;
        this.accessibilityDescription = str8;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getStatusText() {
        return this.statusText;
    }

    public final String getStatusIcon() {
        return this.statusIcon;
    }

    public final String getStatusIconColor() {
        return this.statusIconColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getAccessibilityTitle() {
        return this.accessibilityTitle;
    }

    public final String getAccessibilityStatus() {
        return this.accessibilityStatus;
    }

    public final String getAccessibilityDescription() {
        return this.accessibilityDescription;
    }
}
