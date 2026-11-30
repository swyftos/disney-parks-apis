package com.disney.wdpro.ma.support.facility.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facility.model.Facility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u000e\u000f\u0010\u0011B)\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Landroid/os/Parcelable;", "dbId", "", "name", "oneSourceId", AnalyticsAttribute.TYPE_ATTRIBUTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDbId", "()Ljava/lang/String;", "getName", "getOneSourceId", "getType", "MAThemePark", "MAPointOfInterest", "MAAttraction", "MAEntertainment", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAAttraction;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAEntertainment;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAPointOfInterest;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAFacility implements Parcelable {
    private final String dbId;
    private final String name;
    private final String oneSourceId;
    private final String type;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0004HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAAttraction;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/facility/model/MAParkExperience;", "dbId", "", "name", "oneSourceId", "parkId", "parkName", "imageUrl", "height", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDbId", "()Ljava/lang/String;", "getName", "getOneSourceId", "getParkId", "getParkName", "getImageUrl", "getHeight", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAAttraction extends MAFacility implements MAParkExperience {
        public static final Parcelable.Creator<MAAttraction> CREATOR = new Creator();
        private final String dbId;
        private final String height;
        private final String imageUrl;
        private final String name;
        private final String oneSourceId;
        private final String parkId;
        private final String parkName;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAAttraction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAAttraction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAAttraction(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAAttraction[] newArray(int i) {
                return new MAAttraction[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MAAttraction(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            Intrinsics.checkNotNullParameter(str, "dbId");
            Intrinsics.checkNotNullParameter(str2, "name");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(str5, "parkName");
            Intrinsics.checkNotNullParameter(str7, "height");
            String type = Facility.FacilityDataType.ATTRACTIONS.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            super(str, str2, str3, type, null);
            this.dbId = str;
            this.name = str2;
            this.oneSourceId = str3;
            this.parkId = str4;
            this.parkName = str5;
            this.imageUrl = str6;
            this.height = str7;
        }

        public static /* synthetic */ MAAttraction copy$default(MAAttraction mAAttraction, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAAttraction.dbId;
            }
            if ((i & 2) != 0) {
                str2 = mAAttraction.name;
            }
            if ((i & 4) != 0) {
                str3 = mAAttraction.oneSourceId;
            }
            if ((i & 8) != 0) {
                str4 = mAAttraction.parkId;
            }
            if ((i & 16) != 0) {
                str5 = mAAttraction.parkName;
            }
            if ((i & 32) != 0) {
                str6 = mAAttraction.imageUrl;
            }
            if ((i & 64) != 0) {
                str7 = mAAttraction.height;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return mAAttraction.copy(str, str2, str11, str4, str10, str8, str9);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDbId() {
            return this.dbId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        public final MAAttraction copy(String dbId, String name, String oneSourceId, String parkId, String parkName, String imageUrl, String height) {
            Intrinsics.checkNotNullParameter(dbId, "dbId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            Intrinsics.checkNotNullParameter(height, "height");
            return new MAAttraction(dbId, name, oneSourceId, parkId, parkName, imageUrl, height);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAAttraction)) {
                return false;
            }
            MAAttraction mAAttraction = (MAAttraction) other;
            return Intrinsics.areEqual(this.dbId, mAAttraction.dbId) && Intrinsics.areEqual(this.name, mAAttraction.name) && Intrinsics.areEqual(this.oneSourceId, mAAttraction.oneSourceId) && Intrinsics.areEqual(this.parkId, mAAttraction.parkId) && Intrinsics.areEqual(this.parkName, mAAttraction.parkName) && Intrinsics.areEqual(this.imageUrl, mAAttraction.imageUrl) && Intrinsics.areEqual(this.height, mAAttraction.height);
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getDbId() {
            return this.dbId;
        }

        public final String getHeight() {
            return this.height;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getOneSourceId() {
            return this.oneSourceId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAParkExperience
        public String getParkId() {
            return this.parkId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAParkExperience
        public String getParkName() {
            return this.parkName;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.dbId.hashCode() * 31) + this.name.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.parkName.hashCode()) * 31;
            String str = this.imageUrl;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.height.hashCode();
        }

        public String toString() {
            return "MAAttraction(dbId=" + this.dbId + ", name=" + this.name + ", oneSourceId=" + this.oneSourceId + ", parkId=" + this.parkId + ", parkName=" + this.parkName + ", imageUrl=" + this.imageUrl + ", height=" + this.height + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.dbId);
            dest.writeString(this.name);
            dest.writeString(this.oneSourceId);
            dest.writeString(this.parkId);
            dest.writeString(this.parkName);
            dest.writeString(this.imageUrl);
            dest.writeString(this.height);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAEntertainment;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/facility/model/MAParkExperience;", "dbId", "", "name", "oneSourceId", "parkId", "parkName", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDbId", "()Ljava/lang/String;", "getName", "getOneSourceId", "getParkId", "getParkName", "getImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAEntertainment extends MAFacility implements MAParkExperience {
        public static final Parcelable.Creator<MAEntertainment> CREATOR = new Creator();
        private final String dbId;
        private final String imageUrl;
        private final String name;
        private final String oneSourceId;
        private final String parkId;
        private final String parkName;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAEntertainment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAEntertainment createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAEntertainment(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAEntertainment[] newArray(int i) {
                return new MAEntertainment[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MAEntertainment(String str, String str2, String str3, String str4, String str5, String str6) {
            Intrinsics.checkNotNullParameter(str, "dbId");
            Intrinsics.checkNotNullParameter(str2, "name");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            Intrinsics.checkNotNullParameter(str4, "parkId");
            Intrinsics.checkNotNullParameter(str5, "parkName");
            String type = Facility.FacilityDataType.ENTERTAINMENT.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            super(str, str2, str3, type, null);
            this.dbId = str;
            this.name = str2;
            this.oneSourceId = str3;
            this.parkId = str4;
            this.parkName = str5;
            this.imageUrl = str6;
        }

        public static /* synthetic */ MAEntertainment copy$default(MAEntertainment mAEntertainment, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAEntertainment.dbId;
            }
            if ((i & 2) != 0) {
                str2 = mAEntertainment.name;
            }
            if ((i & 4) != 0) {
                str3 = mAEntertainment.oneSourceId;
            }
            if ((i & 8) != 0) {
                str4 = mAEntertainment.parkId;
            }
            if ((i & 16) != 0) {
                str5 = mAEntertainment.parkName;
            }
            if ((i & 32) != 0) {
                str6 = mAEntertainment.imageUrl;
            }
            String str7 = str5;
            String str8 = str6;
            return mAEntertainment.copy(str, str2, str3, str4, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDbId() {
            return this.dbId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getParkName() {
            return this.parkName;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final MAEntertainment copy(String dbId, String name, String oneSourceId, String parkId, String parkName, String imageUrl) {
            Intrinsics.checkNotNullParameter(dbId, "dbId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            Intrinsics.checkNotNullParameter(parkName, "parkName");
            return new MAEntertainment(dbId, name, oneSourceId, parkId, parkName, imageUrl);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAEntertainment)) {
                return false;
            }
            MAEntertainment mAEntertainment = (MAEntertainment) other;
            return Intrinsics.areEqual(this.dbId, mAEntertainment.dbId) && Intrinsics.areEqual(this.name, mAEntertainment.name) && Intrinsics.areEqual(this.oneSourceId, mAEntertainment.oneSourceId) && Intrinsics.areEqual(this.parkId, mAEntertainment.parkId) && Intrinsics.areEqual(this.parkName, mAEntertainment.parkName) && Intrinsics.areEqual(this.imageUrl, mAEntertainment.imageUrl);
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getDbId() {
            return this.dbId;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getOneSourceId() {
            return this.oneSourceId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAParkExperience
        public String getParkId() {
            return this.parkId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAParkExperience
        public String getParkName() {
            return this.parkName;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.dbId.hashCode() * 31) + this.name.hashCode()) * 31) + this.oneSourceId.hashCode()) * 31) + this.parkId.hashCode()) * 31) + this.parkName.hashCode()) * 31;
            String str = this.imageUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "MAEntertainment(dbId=" + this.dbId + ", name=" + this.name + ", oneSourceId=" + this.oneSourceId + ", parkId=" + this.parkId + ", parkName=" + this.parkName + ", imageUrl=" + this.imageUrl + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.dbId);
            dest.writeString(this.name);
            dest.writeString(this.oneSourceId);
            dest.writeString(this.parkId);
            dest.writeString(this.parkName);
            dest.writeString(this.imageUrl);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAPointOfInterest;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "dbId", "", "name", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDbId", "()Ljava/lang/String;", "getName", "getOneSourceId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAPointOfInterest extends MAFacility {
        public static final Parcelable.Creator<MAPointOfInterest> CREATOR = new Creator();
        private final String dbId;
        private final String name;
        private final String oneSourceId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAPointOfInterest> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPointOfInterest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAPointOfInterest(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAPointOfInterest[] newArray(int i) {
                return new MAPointOfInterest[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MAPointOfInterest(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "dbId");
            Intrinsics.checkNotNullParameter(str2, "name");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            String type = Facility.FacilityDataType.POINT_OF_INTEREST.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            super(str, str2, str3, type, null);
            this.dbId = str;
            this.name = str2;
            this.oneSourceId = str3;
        }

        public static /* synthetic */ MAPointOfInterest copy$default(MAPointOfInterest mAPointOfInterest, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAPointOfInterest.dbId;
            }
            if ((i & 2) != 0) {
                str2 = mAPointOfInterest.name;
            }
            if ((i & 4) != 0) {
                str3 = mAPointOfInterest.oneSourceId;
            }
            return mAPointOfInterest.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDbId() {
            return this.dbId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        public final MAPointOfInterest copy(String dbId, String name, String oneSourceId) {
            Intrinsics.checkNotNullParameter(dbId, "dbId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            return new MAPointOfInterest(dbId, name, oneSourceId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAPointOfInterest)) {
                return false;
            }
            MAPointOfInterest mAPointOfInterest = (MAPointOfInterest) other;
            return Intrinsics.areEqual(this.dbId, mAPointOfInterest.dbId) && Intrinsics.areEqual(this.name, mAPointOfInterest.name) && Intrinsics.areEqual(this.oneSourceId, mAPointOfInterest.oneSourceId);
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getDbId() {
            return this.dbId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getOneSourceId() {
            return this.oneSourceId;
        }

        public int hashCode() {
            return (((this.dbId.hashCode() * 31) + this.name.hashCode()) * 31) + this.oneSourceId.hashCode();
        }

        public String toString() {
            return "MAPointOfInterest(dbId=" + this.dbId + ", name=" + this.name + ", oneSourceId=" + this.oneSourceId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.dbId);
            dest.writeString(this.name);
            dest.writeString(this.oneSourceId);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "dbId", "", "name", "oneSourceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDbId", "()Ljava/lang/String;", "getName", "getOneSourceId", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAThemePark extends MAFacility {
        public static final Parcelable.Creator<MAThemePark> CREATOR = new Creator();
        private final String dbId;
        private final String name;
        private final String oneSourceId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MAThemePark> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAThemePark createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MAThemePark(parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MAThemePark[] newArray(int i) {
                return new MAThemePark[i];
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public MAThemePark(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "dbId");
            Intrinsics.checkNotNullParameter(str2, "name");
            Intrinsics.checkNotNullParameter(str3, "oneSourceId");
            String type = Facility.FacilityDataType.THEME_PARK.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            super(str, str2, str3, type, null);
            this.dbId = str;
            this.name = str2;
            this.oneSourceId = str3;
        }

        public static /* synthetic */ MAThemePark copy$default(MAThemePark mAThemePark, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAThemePark.dbId;
            }
            if ((i & 2) != 0) {
                str2 = mAThemePark.name;
            }
            if ((i & 4) != 0) {
                str3 = mAThemePark.oneSourceId;
            }
            return mAThemePark.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDbId() {
            return this.dbId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOneSourceId() {
            return this.oneSourceId;
        }

        public final MAThemePark copy(String dbId, String name, String oneSourceId) {
            Intrinsics.checkNotNullParameter(dbId, "dbId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
            return new MAThemePark(dbId, name, oneSourceId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAThemePark)) {
                return false;
            }
            MAThemePark mAThemePark = (MAThemePark) other;
            return Intrinsics.areEqual(this.dbId, mAThemePark.dbId) && Intrinsics.areEqual(this.name, mAThemePark.name) && Intrinsics.areEqual(this.oneSourceId, mAThemePark.oneSourceId);
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getDbId() {
            return this.dbId;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getName() {
            return this.name;
        }

        @Override // com.disney.wdpro.ma.support.facility.model.MAFacility
        public String getOneSourceId() {
            return this.oneSourceId;
        }

        public int hashCode() {
            return (((this.dbId.hashCode() * 31) + this.name.hashCode()) * 31) + this.oneSourceId.hashCode();
        }

        public String toString() {
            return "MAThemePark(dbId=" + this.dbId + ", name=" + this.name + ", oneSourceId=" + this.oneSourceId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.dbId);
            dest.writeString(this.name);
            dest.writeString(this.oneSourceId);
        }
    }

    public /* synthetic */ MAFacility(String str, String str2, String str3, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4);
    }

    public String getDbId() {
        return this.dbId;
    }

    public String getName() {
        return this.name;
    }

    public String getOneSourceId() {
        return this.oneSourceId;
    }

    public final String getType() {
        return this.type;
    }

    private MAFacility(String str, String str2, String str3, String str4) {
        this.dbId = str;
        this.name = str2;
        this.oneSourceId = str3;
        this.type = str4;
    }
}
