package com.disney.wdpro.myplanrevamp.model;

import androidx.core.app.NotificationCompat;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/SectionItems;", "Ljava/io/Serializable;", "facilityId", "", "facilityName", "facilityImage", "facilityTag", NotificationCompat.CATEGORY_REMINDER, "reminderBackgroundImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getFacilityName", "getFacilityImage", "getFacilityTag", "getReminder", "getReminderBackgroundImage", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SectionItems implements Serializable {
    private final String facilityId;
    private final String facilityImage;
    private final String facilityName;
    private final String facilityTag;
    private final String reminder;
    private final String reminderBackgroundImage;

    public SectionItems() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SectionItems(String str, String str2, String str3, String str4, String str5, String str6) {
        this.facilityId = str;
        this.facilityName = str2;
        this.facilityImage = str3;
        this.facilityTag = str4;
        this.reminder = str5;
        this.reminderBackgroundImage = str6;
    }

    public /* synthetic */ SectionItems(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ SectionItems copy$default(SectionItems sectionItems, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sectionItems.facilityId;
        }
        if ((i & 2) != 0) {
            str2 = sectionItems.facilityName;
        }
        if ((i & 4) != 0) {
            str3 = sectionItems.facilityImage;
        }
        if ((i & 8) != 0) {
            str4 = sectionItems.facilityTag;
        }
        if ((i & 16) != 0) {
            str5 = sectionItems.reminder;
        }
        if ((i & 32) != 0) {
            str6 = sectionItems.reminderBackgroundImage;
        }
        String str7 = str5;
        String str8 = str6;
        return sectionItems.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacilityImage() {
        return this.facilityImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacilityTag() {
        return this.facilityTag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReminder() {
        return this.reminder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReminderBackgroundImage() {
        return this.reminderBackgroundImage;
    }

    public final SectionItems copy(String facilityId, String facilityName, String facilityImage, String facilityTag, String reminder, String reminderBackgroundImage) {
        return new SectionItems(facilityId, facilityName, facilityImage, facilityTag, reminder, reminderBackgroundImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionItems)) {
            return false;
        }
        SectionItems sectionItems = (SectionItems) other;
        return Intrinsics.areEqual(this.facilityId, sectionItems.facilityId) && Intrinsics.areEqual(this.facilityName, sectionItems.facilityName) && Intrinsics.areEqual(this.facilityImage, sectionItems.facilityImage) && Intrinsics.areEqual(this.facilityTag, sectionItems.facilityTag) && Intrinsics.areEqual(this.reminder, sectionItems.reminder) && Intrinsics.areEqual(this.reminderBackgroundImage, sectionItems.reminderBackgroundImage);
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getFacilityImage() {
        return this.facilityImage;
    }

    public final String getFacilityName() {
        return this.facilityName;
    }

    public final String getFacilityTag() {
        return this.facilityTag;
    }

    public final String getReminder() {
        return this.reminder;
    }

    public final String getReminderBackgroundImage() {
        return this.reminderBackgroundImage;
    }

    public int hashCode() {
        String str = this.facilityId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.facilityName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facilityImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facilityTag;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.reminder;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.reminderBackgroundImage;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "SectionItems(facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", facilityImage=" + this.facilityImage + ", facilityTag=" + this.facilityTag + ", reminder=" + this.reminder + ", reminderBackgroundImage=" + this.reminderBackgroundImage + ")";
    }
}
