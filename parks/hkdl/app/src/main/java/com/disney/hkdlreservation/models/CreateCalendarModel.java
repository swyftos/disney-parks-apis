package com.disney.hkdlreservation.models;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.squareup.moshi.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003JD\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/hkdlreservation/models/CreateCalendarModel;", "", "startDateInMills", "", "endDateInMills", "title", "", "location", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartDateInMills", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndDateInMills", "getTitle", "()Ljava/lang/String;", "getLocation", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdlreservation/models/CreateCalendarModel;", "equals", "", "other", "hashCode", "", "toString", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CreateCalendarModel {
    public static final int $stable = 0;
    private final String description;
    private final Long endDateInMills;
    private final String location;
    private final Long startDateInMills;
    private final String title;

    public CreateCalendarModel() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CreateCalendarModel copy$default(CreateCalendarModel createCalendarModel, Long l, Long l2, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = createCalendarModel.startDateInMills;
        }
        if ((i & 2) != 0) {
            l2 = createCalendarModel.endDateInMills;
        }
        if ((i & 4) != 0) {
            str = createCalendarModel.title;
        }
        if ((i & 8) != 0) {
            str2 = createCalendarModel.location;
        }
        if ((i & 16) != 0) {
            str3 = createCalendarModel.description;
        }
        String str4 = str3;
        String str5 = str;
        return createCalendarModel.copy(l, l2, str5, str2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getStartDateInMills() {
        return this.startDateInMills;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEndDateInMills() {
        return this.endDateInMills;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final CreateCalendarModel copy(Long startDateInMills, Long endDateInMills, String title, String location, String description) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        return new CreateCalendarModel(startDateInMills, endDateInMills, title, location, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateCalendarModel)) {
            return false;
        }
        CreateCalendarModel createCalendarModel = (CreateCalendarModel) other;
        return Intrinsics.areEqual(this.startDateInMills, createCalendarModel.startDateInMills) && Intrinsics.areEqual(this.endDateInMills, createCalendarModel.endDateInMills) && Intrinsics.areEqual(this.title, createCalendarModel.title) && Intrinsics.areEqual(this.location, createCalendarModel.location) && Intrinsics.areEqual(this.description, createCalendarModel.description);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Long getEndDateInMills() {
        return this.endDateInMills;
    }

    public final String getLocation() {
        return this.location;
    }

    public final Long getStartDateInMills() {
        return this.startDateInMills;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        Long l = this.startDateInMills;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.endDateInMills;
        return ((((((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + this.location.hashCode()) * 31) + this.description.hashCode();
    }

    public String toString() {
        return "CreateCalendarModel(startDateInMills=" + this.startDateInMills + ", endDateInMills=" + this.endDateInMills + ", title=" + this.title + ", location=" + this.location + ", description=" + this.description + ")";
    }

    public CreateCalendarModel(Long l, Long l2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "location");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        this.startDateInMills = l;
        this.endDateInMills = l2;
        this.title = str;
        this.location = str2;
        this.description = str3;
    }

    public /* synthetic */ CreateCalendarModel(Long l, Long l2, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3);
    }
}
