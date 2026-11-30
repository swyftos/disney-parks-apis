package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ShowInformationSummaryEntity;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "imageUrl", "name", "land", "duration", "timeslot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getImageUrl", "getName", "getLand", "getDuration", "getTimeslot", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ShowInformationSummaryEntity {
    public static final int $stable = 0;
    private final String duration;
    private final String id;
    private final String imageUrl;
    private final String land;
    private final String name;
    private final String timeslot;

    public ShowInformationSummaryEntity(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "imageUrl");
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(str4, "land");
        Intrinsics.checkNotNullParameter(str5, "duration");
        Intrinsics.checkNotNullParameter(str6, "timeslot");
        this.id = str;
        this.imageUrl = str2;
        this.name = str3;
        this.land = str4;
        this.duration = str5;
        this.timeslot = str6;
    }

    public static /* synthetic */ ShowInformationSummaryEntity copy$default(ShowInformationSummaryEntity showInformationSummaryEntity, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showInformationSummaryEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = showInformationSummaryEntity.imageUrl;
        }
        if ((i & 4) != 0) {
            str3 = showInformationSummaryEntity.name;
        }
        if ((i & 8) != 0) {
            str4 = showInformationSummaryEntity.land;
        }
        if ((i & 16) != 0) {
            str5 = showInformationSummaryEntity.duration;
        }
        if ((i & 32) != 0) {
            str6 = showInformationSummaryEntity.timeslot;
        }
        String str7 = str5;
        String str8 = str6;
        return showInformationSummaryEntity.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLand() {
        return this.land;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimeslot() {
        return this.timeslot;
    }

    public final ShowInformationSummaryEntity copy(String id, String imageUrl, String name, String land, String duration, String timeslot) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(land, "land");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(timeslot, "timeslot");
        return new ShowInformationSummaryEntity(id, imageUrl, name, land, duration, timeslot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowInformationSummaryEntity)) {
            return false;
        }
        ShowInformationSummaryEntity showInformationSummaryEntity = (ShowInformationSummaryEntity) other;
        return Intrinsics.areEqual(this.id, showInformationSummaryEntity.id) && Intrinsics.areEqual(this.imageUrl, showInformationSummaryEntity.imageUrl) && Intrinsics.areEqual(this.name, showInformationSummaryEntity.name) && Intrinsics.areEqual(this.land, showInformationSummaryEntity.land) && Intrinsics.areEqual(this.duration, showInformationSummaryEntity.duration) && Intrinsics.areEqual(this.timeslot, showInformationSummaryEntity.timeslot);
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLand() {
        return this.land;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTimeslot() {
        return this.timeslot;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.imageUrl.hashCode()) * 31) + this.name.hashCode()) * 31) + this.land.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.timeslot.hashCode();
    }

    public String toString() {
        return "ShowInformationSummaryEntity(id=" + this.id + ", imageUrl=" + this.imageUrl + ", name=" + this.name + ", land=" + this.land + ", duration=" + this.duration + ", timeslot=" + this.timeslot + ")";
    }
}
