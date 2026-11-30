package com.disney.commerce.hkdlcommercelib.models.ui;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010 \u001a\u00020!J\u0006\u0010%\u001a\u00020\u000bJ\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "Landroid/os/Parcelable;", "name", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, MethodChannelParams.FACILITY_ID, "type", "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;", "timeslot", "Ljava/util/Date;", "displayOrder", C4Constants.LogDomain.DEFAULT, "hasSelectableTimeslot", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getPoiCode", "getFacilityId", "getType", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/POIType;", "getTimeslot", "()Ljava/util/Date;", "getDisplayOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHasSelectableTimeslot", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "facilityInfo", "Lcom/disney/wdpro/facility/model/Facility;", "context", "Landroid/content/Context;", "facilitySchedules", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/facility/model/Schedule;", "describeContents", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLProductCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/POIInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,500:1\n1056#2:501\n*S KotlinDebug\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/POIInfo\n*L\n318#1:501\n*E\n"})
public final class POIInfo implements Parcelable {
    private final Integer displayOrder;
    private final String facilityId;
    private final Boolean hasSelectableTimeslot;
    private final String name;
    private final String poiCode;
    private final Date timeslot;
    private final POIType type;
    public static final Parcelable.Creator<POIInfo> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<POIInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POIInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Boolean boolValueOf = null;
            POIType pOITypeValueOf = parcel.readInt() == 0 ? null : POIType.valueOf(parcel.readString());
            Date date = (Date) parcel.readSerializable();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new POIInfo(string, string2, string3, pOITypeValueOf, date, numValueOf, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final POIInfo[] newArray(int i) {
            return new POIInfo[i];
        }
    }

    public POIInfo(String str, String str2, String str3, POIType pOIType, Date date, Integer num, Boolean bool) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
        Intrinsics.checkNotNullParameter(str3, MethodChannelParams.FACILITY_ID);
        this.name = str;
        this.poiCode = str2;
        this.facilityId = str3;
        this.type = pOIType;
        this.timeslot = date;
        this.displayOrder = num;
        this.hasSelectableTimeslot = bool;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Facility facilityInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return CommerceXKt.asCommerceComponent(context).getFacilityRepository().findWithId(this.facilityId);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final List<Schedule> facilitySchedules(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            List listH = CommerceXKt.asCommerceComponent(context).getFacilityScheduleRepository().h(this.facilityId);
            Intrinsics.checkNotNullExpressionValue(listH, "findTodayScheduleByFacilityId(...)");
            return CollectionsKt.sortedWith(listH, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.models.ui.POIInfo$facilitySchedules$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Schedule) t).getDate(), ((Schedule) t2).getDate());
                }
            });
        } catch (Throwable th) {
            th.toString();
            return CollectionsKt.emptyList();
        }
    }

    public final Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final Boolean getHasSelectableTimeslot() {
        return this.hasSelectableTimeslot;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoiCode() {
        return this.poiCode;
    }

    public final Date getTimeslot() {
        return this.timeslot;
    }

    public final POIType getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.name);
        dest.writeString(this.poiCode);
        dest.writeString(this.facilityId);
        POIType pOIType = this.type;
        if (pOIType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(pOIType.name());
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

    public /* synthetic */ POIInfo(String str, String str2, String str3, POIType pOIType, Date date, Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? C4Constants.LogDomain.DEFAULT : str3, (i & 8) != 0 ? null : pOIType, (i & 16) != 0 ? null : date, num, bool);
    }
}
