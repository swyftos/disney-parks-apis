package com.disney.wdpro.park.model;

import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.analytics.a;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00011B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0091\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00062"}, d2 = {"Lcom/disney/wdpro/park/model/PersonalizationsRequest;", "", "destinationId", "", "geoLocation", "mobileOrderStatus", "", "Lcom/disney/wdpro/park/model/PersonalizationsRequest$MobileOrderStatus;", "playAppInstalled", "sdpAppInstalled", ExperienceConstants.SWID, "region", "id", "batteryPercentLeft", "batteryStatus", q.KEY_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getGeoLocation", "getMobileOrderStatus", "()Ljava/util/List;", "getPlayAppInstalled", "getSdpAppInstalled", "getSwid", "getRegion", "getId", "getBatteryPercentLeft", "getBatteryStatus", "getAppVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "MobileOrderStatus", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PersonalizationsRequest {
    public static final int $stable = 8;

    @Nullable
    private final String appVersion;

    @Nullable
    private final String batteryPercentLeft;

    @Nullable
    private final String batteryStatus;

    @NotNull
    private final String destinationId;

    @Nullable
    private final String geoLocation;

    @Nullable
    private final String id;

    @Nullable
    private final List<MobileOrderStatus> mobileOrderStatus;

    @Nullable
    private final String playAppInstalled;

    @Nullable
    private final String region;

    @Nullable
    private final String sdpAppInstalled;

    @Nullable
    private final String swid;

    public PersonalizationsRequest(@NotNull String str, @Nullable String str2, @Nullable List<MobileOrderStatus> list, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        Intrinsics.checkNotNullParameter(str, "destinationId");
        this.destinationId = str;
        this.geoLocation = str2;
        this.mobileOrderStatus = list;
        this.playAppInstalled = str3;
        this.sdpAppInstalled = str4;
        this.swid = str5;
        this.region = str6;
        this.id = str7;
        this.batteryPercentLeft = str8;
        this.batteryStatus = str9;
        this.appVersion = str10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PersonalizationsRequest copy$default(PersonalizationsRequest personalizationsRequest, String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalizationsRequest.destinationId;
        }
        if ((i & 2) != 0) {
            str2 = personalizationsRequest.geoLocation;
        }
        if ((i & 4) != 0) {
            list = personalizationsRequest.mobileOrderStatus;
        }
        if ((i & 8) != 0) {
            str3 = personalizationsRequest.playAppInstalled;
        }
        if ((i & 16) != 0) {
            str4 = personalizationsRequest.sdpAppInstalled;
        }
        if ((i & 32) != 0) {
            str5 = personalizationsRequest.swid;
        }
        if ((i & 64) != 0) {
            str6 = personalizationsRequest.region;
        }
        if ((i & 128) != 0) {
            str7 = personalizationsRequest.id;
        }
        if ((i & 256) != 0) {
            str8 = personalizationsRequest.batteryPercentLeft;
        }
        if ((i & 512) != 0) {
            str9 = personalizationsRequest.batteryStatus;
        }
        if ((i & 1024) != 0) {
            str10 = personalizationsRequest.appVersion;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        String str17 = str4;
        List list2 = list;
        return personalizationsRequest.copy(str, str2, list2, str3, str17, str15, str16, str13, str14, str11, str12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBatteryStatus() {
        return this.batteryStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGeoLocation() {
        return this.geoLocation;
    }

    @Nullable
    public final List<MobileOrderStatus> component3() {
        return this.mobileOrderStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlayAppInstalled() {
        return this.playAppInstalled;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSdpAppInstalled() {
        return this.sdpAppInstalled;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBatteryPercentLeft() {
        return this.batteryPercentLeft;
    }

    @NotNull
    public final PersonalizationsRequest copy(@NotNull String destinationId, @Nullable String geoLocation, @Nullable List<MobileOrderStatus> mobileOrderStatus, @Nullable String playAppInstalled, @Nullable String sdpAppInstalled, @Nullable String swid, @Nullable String region, @Nullable String id, @Nullable String batteryPercentLeft, @Nullable String batteryStatus, @Nullable String appVersion) {
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        return new PersonalizationsRequest(destinationId, geoLocation, mobileOrderStatus, playAppInstalled, sdpAppInstalled, swid, region, id, batteryPercentLeft, batteryStatus, appVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizationsRequest)) {
            return false;
        }
        PersonalizationsRequest personalizationsRequest = (PersonalizationsRequest) other;
        return Intrinsics.areEqual(this.destinationId, personalizationsRequest.destinationId) && Intrinsics.areEqual(this.geoLocation, personalizationsRequest.geoLocation) && Intrinsics.areEqual(this.mobileOrderStatus, personalizationsRequest.mobileOrderStatus) && Intrinsics.areEqual(this.playAppInstalled, personalizationsRequest.playAppInstalled) && Intrinsics.areEqual(this.sdpAppInstalled, personalizationsRequest.sdpAppInstalled) && Intrinsics.areEqual(this.swid, personalizationsRequest.swid) && Intrinsics.areEqual(this.region, personalizationsRequest.region) && Intrinsics.areEqual(this.id, personalizationsRequest.id) && Intrinsics.areEqual(this.batteryPercentLeft, personalizationsRequest.batteryPercentLeft) && Intrinsics.areEqual(this.batteryStatus, personalizationsRequest.batteryStatus) && Intrinsics.areEqual(this.appVersion, personalizationsRequest.appVersion);
    }

    @Nullable
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    public final String getBatteryPercentLeft() {
        return this.batteryPercentLeft;
    }

    @Nullable
    public final String getBatteryStatus() {
        return this.batteryStatus;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final String getGeoLocation() {
        return this.geoLocation;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<MobileOrderStatus> getMobileOrderStatus() {
        return this.mobileOrderStatus;
    }

    @Nullable
    public final String getPlayAppInstalled() {
        return this.playAppInstalled;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getSdpAppInstalled() {
        return this.sdpAppInstalled;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        int iHashCode = this.destinationId.hashCode() * 31;
        String str = this.geoLocation;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<MobileOrderStatus> list = this.mobileOrderStatus;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.playAppInstalled;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sdpAppInstalled;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.swid;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.region;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.id;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.batteryPercentLeft;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.batteryStatus;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.appVersion;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PersonalizationsRequest(destinationId=" + this.destinationId + ", geoLocation=" + this.geoLocation + ", mobileOrderStatus=" + this.mobileOrderStatus + ", playAppInstalled=" + this.playAppInstalled + ", sdpAppInstalled=" + this.sdpAppInstalled + ", swid=" + this.swid + ", region=" + this.region + ", id=" + this.id + ", batteryPercentLeft=" + this.batteryPercentLeft + ", batteryStatus=" + this.batteryStatus + ", appVersion=" + this.appVersion + ")";
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/model/PersonalizationsRequest$MobileOrderStatus;", "", "dateTime", "", "orderId", a.STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDateTime", "()Ljava/lang/String;", "getOrderId", "getStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MobileOrderStatus {
        public static final int $stable = 0;

        @Nullable
        private final String dateTime;

        @Nullable
        private final String orderId;

        @Nullable
        private final String status;

        public MobileOrderStatus(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.dateTime = str;
            this.orderId = str2;
            this.status = str3;
        }

        public static /* synthetic */ MobileOrderStatus copy$default(MobileOrderStatus mobileOrderStatus, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mobileOrderStatus.dateTime;
            }
            if ((i & 2) != 0) {
                str2 = mobileOrderStatus.orderId;
            }
            if ((i & 4) != 0) {
                str3 = mobileOrderStatus.status;
            }
            return mobileOrderStatus.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDateTime() {
            return this.dateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        @NotNull
        public final MobileOrderStatus copy(@Nullable String dateTime, @Nullable String orderId, @Nullable String status) {
            return new MobileOrderStatus(dateTime, orderId, status);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MobileOrderStatus)) {
                return false;
            }
            MobileOrderStatus mobileOrderStatus = (MobileOrderStatus) other;
            return Intrinsics.areEqual(this.dateTime, mobileOrderStatus.dateTime) && Intrinsics.areEqual(this.orderId, mobileOrderStatus.orderId) && Intrinsics.areEqual(this.status, mobileOrderStatus.status);
        }

        @Nullable
        public final String getDateTime() {
            return this.dateTime;
        }

        @Nullable
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            String str = this.dateTime;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.orderId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.status;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MobileOrderStatus(dateTime=" + this.dateTime + ", orderId=" + this.orderId + ", status=" + this.status + ")";
        }

        public /* synthetic */ MobileOrderStatus(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, str2, str3);
        }
    }

    public /* synthetic */ PersonalizationsRequest(String str, String str2, List list, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, str3, str4, str5, str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10);
    }
}
