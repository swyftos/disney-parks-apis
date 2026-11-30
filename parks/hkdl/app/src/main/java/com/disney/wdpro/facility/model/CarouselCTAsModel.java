package com.disney.wdpro.facility.model;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jm\u0010\u001e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006&"}, d2 = {"Lcom/disney/wdpro/facility/model/CarouselCTAsModel;", "Ljava/io/Serializable;", "channels", "", "", "rev", "name", "_id", NotificationCenterActivity.NOTIFICATION_ID, "ctas", "Lcom/disney/wdpro/facility/model/CtasItem;", "version", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getChannels", "()Ljava/util/List;", "getRev", "()Ljava/lang/String;", "getName", "get_id", "getId", "getCtas", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarouselCTAsModel implements Serializable {
    private final String _id;
    private final List<String> channels;
    private final List<CtasItem> ctas;
    private final String id;
    private final String name;
    private final String rev;
    private final String version;

    public CarouselCTAsModel() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CarouselCTAsModel copy$default(CarouselCTAsModel carouselCTAsModel, List list, String str, String str2, String str3, String str4, List list2, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = carouselCTAsModel.channels;
        }
        if ((i & 2) != 0) {
            str = carouselCTAsModel.rev;
        }
        if ((i & 4) != 0) {
            str2 = carouselCTAsModel.name;
        }
        if ((i & 8) != 0) {
            str3 = carouselCTAsModel._id;
        }
        if ((i & 16) != 0) {
            str4 = carouselCTAsModel.id;
        }
        if ((i & 32) != 0) {
            list2 = carouselCTAsModel.ctas;
        }
        if ((i & 64) != 0) {
            str5 = carouselCTAsModel.version;
        }
        List list3 = list2;
        String str6 = str5;
        String str7 = str4;
        String str8 = str2;
        return carouselCTAsModel.copy(list, str, str8, str3, str7, list3, str6);
    }

    public final List<String> component1() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRev() {
        return this.rev;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<CtasItem> component6() {
        return this.ctas;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CarouselCTAsModel copy(List<String> channels, String rev, String name, String _id, String id, List<CtasItem> ctas, String version) {
        return new CarouselCTAsModel(channels, rev, name, _id, id, ctas, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarouselCTAsModel)) {
            return false;
        }
        CarouselCTAsModel carouselCTAsModel = (CarouselCTAsModel) other;
        return Intrinsics.areEqual(this.channels, carouselCTAsModel.channels) && Intrinsics.areEqual(this.rev, carouselCTAsModel.rev) && Intrinsics.areEqual(this.name, carouselCTAsModel.name) && Intrinsics.areEqual(this._id, carouselCTAsModel._id) && Intrinsics.areEqual(this.id, carouselCTAsModel.id) && Intrinsics.areEqual(this.ctas, carouselCTAsModel.ctas) && Intrinsics.areEqual(this.version, carouselCTAsModel.version);
    }

    public final List<String> getChannels() {
        return this.channels;
    }

    public final List<CtasItem> getCtas() {
        return this.ctas;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRev() {
        return this.rev;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        List<String> list = this.channels;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.rev;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this._id;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.id;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<CtasItem> list2 = this.ctas;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.version;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "CarouselCTAsModel(channels=" + this.channels + ", rev=" + this.rev + ", name=" + this.name + ", _id=" + this._id + ", id=" + this.id + ", ctas=" + this.ctas + ", version=" + this.version + ")";
    }

    public CarouselCTAsModel(List<String> list, String str, String str2, String str3, String str4, List<CtasItem> list2, String str5) {
        this.channels = list;
        this.rev = str;
        this.name = str2;
        this._id = str3;
        this.id = str4;
        this.ctas = list2;
        this.version = str5;
    }

    public /* synthetic */ CarouselCTAsModel(List list, String str, String str2, String str3, String str4, List list2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : str5);
    }
}
