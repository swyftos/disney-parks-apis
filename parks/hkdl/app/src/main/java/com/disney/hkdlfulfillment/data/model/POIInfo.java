package com.disney.hkdlfulfillment.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import jl.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/POIInfo;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "name", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, MethodChannelParams.FACILITY_ID, "Ljl/k;", "type", "Ljava/util/Date;", "timeslot", C4Constants.LogDomain.DEFAULT, "displayOrder", C4Constants.LogDomain.DEFAULT, "hasSelectableTimeslot", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljl/k;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "c", "getFacilityId", "d", "Ljl/k;", "getType", "()Ljl/k;", "e", "Ljava/util/Date;", "getTimeslot", "()Ljava/util/Date;", "f", "Ljava/lang/Integer;", "getDisplayOrder", "()Ljava/lang/Integer;", "g", "Ljava/lang/Boolean;", "getHasSelectableTimeslot", "()Ljava/lang/Boolean;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class POIInfo implements Parcelable {
    public static final Parcelable.Creator<POIInfo> CREATOR = new a();
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String poiCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String facilityId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final k type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Date timeslot;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Integer displayOrder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Boolean hasSelectableTimeslot;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<POIInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final POIInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Boolean boolValueOf = null;
            k kVarValueOf = parcel.readInt() == 0 ? null : k.valueOf(parcel.readString());
            Date date = (Date) parcel.readSerializable();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new POIInfo(string, string2, string3, kVarValueOf, date, numValueOf, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final POIInfo[] newArray(int i) {
            return new POIInfo[i];
        }
    }

    public POIInfo(String str, String str2, String str3, k kVar, Date date, Integer num, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(str3, MethodChannelParams.FACILITY_ID);
        this.name = str;
        this.poiCode = str2;
        this.facilityId = str3;
        this.type = kVar;
        this.timeslot = date;
        this.displayOrder = num;
        this.hasSelectableTimeslot = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPoiCode() {
        return this.poiCode;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.poiCode);
        dest.writeString(this.facilityId);
        k kVar = this.type;
        if (kVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(kVar.name());
        }
        dest.writeSerializable(this.timeslot);
        Integer num = this.displayOrder;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Boolean bool = this.hasSelectableTimeslot;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }
}
