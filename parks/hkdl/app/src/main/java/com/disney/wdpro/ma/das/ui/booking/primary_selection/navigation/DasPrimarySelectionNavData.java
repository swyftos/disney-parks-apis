package com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "Landroid/os/Parcelable;", "selectedGuestId", "", "bookingGuestId", "primaryParties", "", "Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "facilityInfo", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "validOnDate", "Ljava/time/LocalDate;", "returnTime", "Ljava/time/LocalTime;", "completionDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;)V", "getSelectedGuestId", "()Ljava/lang/String;", "getBookingGuestId", "getPrimaryParties", "()Ljava/util/List;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getValidOnDate", "()Ljava/time/LocalDate;", "getReturnTime", "()Ljava/time/LocalTime;", "getCompletionDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPrimarySelectionNavData implements Parcelable {
    private final String bookingGuestId;
    private final String completionDeeplink;
    private final MAFacility facilityInfo;
    private final List<DasPrimaryParty> primaryParties;
    private final LocalTime returnTime;
    private final String selectedGuestId;
    private final LocalDate validOnDate;
    public static final Parcelable.Creator<DasPrimarySelectionNavData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasPrimarySelectionNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasPrimarySelectionNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(DasPrimarySelectionNavData.class.getClassLoader()));
            }
            return new DasPrimarySelectionNavData(string, string2, arrayList, parcel.readParcelable(DasPrimarySelectionNavData.class.getClassLoader()), (LocalDate) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasPrimarySelectionNavData[] newArray(int i) {
            return new DasPrimarySelectionNavData[i];
        }
    }

    public DasPrimarySelectionNavData(String str, String str2, List<DasPrimaryParty> list, MAFacility mAFacility, LocalDate localDate, LocalTime localTime, String str3) {
        Intrinsics.checkNotNullParameter(str2, "bookingGuestId");
        Intrinsics.checkNotNullParameter(list, "primaryParties");
        Intrinsics.checkNotNullParameter(mAFacility, "facilityInfo");
        Intrinsics.checkNotNullParameter(localDate, "validOnDate");
        Intrinsics.checkNotNullParameter(localTime, "returnTime");
        this.selectedGuestId = str;
        this.bookingGuestId = str2;
        this.primaryParties = list;
        this.facilityInfo = mAFacility;
        this.validOnDate = localDate;
        this.returnTime = localTime;
        this.completionDeeplink = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasPrimarySelectionNavData copy$default(DasPrimarySelectionNavData dasPrimarySelectionNavData, String str, String str2, List list, MAFacility mAFacility, LocalDate localDate, LocalTime localTime, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasPrimarySelectionNavData.selectedGuestId;
        }
        if ((i & 2) != 0) {
            str2 = dasPrimarySelectionNavData.bookingGuestId;
        }
        if ((i & 4) != 0) {
            list = dasPrimarySelectionNavData.primaryParties;
        }
        if ((i & 8) != 0) {
            mAFacility = dasPrimarySelectionNavData.facilityInfo;
        }
        if ((i & 16) != 0) {
            localDate = dasPrimarySelectionNavData.validOnDate;
        }
        if ((i & 32) != 0) {
            localTime = dasPrimarySelectionNavData.returnTime;
        }
        if ((i & 64) != 0) {
            str3 = dasPrimarySelectionNavData.completionDeeplink;
        }
        LocalTime localTime2 = localTime;
        String str4 = str3;
        LocalDate localDate2 = localDate;
        List list2 = list;
        return dasPrimarySelectionNavData.copy(str, str2, list2, mAFacility, localDate2, localTime2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSelectedGuestId() {
        return this.selectedGuestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    public final List<DasPrimaryParty> component3() {
        return this.primaryParties;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getValidOnDate() {
        return this.validOnDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getReturnTime() {
        return this.returnTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    public final DasPrimarySelectionNavData copy(String selectedGuestId, String bookingGuestId, List<DasPrimaryParty> primaryParties, MAFacility facilityInfo, LocalDate validOnDate, LocalTime returnTime, String completionDeeplink) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(primaryParties, "primaryParties");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
        Intrinsics.checkNotNullParameter(returnTime, "returnTime");
        return new DasPrimarySelectionNavData(selectedGuestId, bookingGuestId, primaryParties, facilityInfo, validOnDate, returnTime, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPrimarySelectionNavData)) {
            return false;
        }
        DasPrimarySelectionNavData dasPrimarySelectionNavData = (DasPrimarySelectionNavData) other;
        return Intrinsics.areEqual(this.selectedGuestId, dasPrimarySelectionNavData.selectedGuestId) && Intrinsics.areEqual(this.bookingGuestId, dasPrimarySelectionNavData.bookingGuestId) && Intrinsics.areEqual(this.primaryParties, dasPrimarySelectionNavData.primaryParties) && Intrinsics.areEqual(this.facilityInfo, dasPrimarySelectionNavData.facilityInfo) && Intrinsics.areEqual(this.validOnDate, dasPrimarySelectionNavData.validOnDate) && Intrinsics.areEqual(this.returnTime, dasPrimarySelectionNavData.returnTime) && Intrinsics.areEqual(this.completionDeeplink, dasPrimarySelectionNavData.completionDeeplink);
    }

    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    public final List<DasPrimaryParty> getPrimaryParties() {
        return this.primaryParties;
    }

    public final LocalTime getReturnTime() {
        return this.returnTime;
    }

    public final String getSelectedGuestId() {
        return this.selectedGuestId;
    }

    public final LocalDate getValidOnDate() {
        return this.validOnDate;
    }

    public int hashCode() {
        String str = this.selectedGuestId;
        int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.bookingGuestId.hashCode()) * 31) + this.primaryParties.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.validOnDate.hashCode()) * 31) + this.returnTime.hashCode()) * 31;
        String str2 = this.completionDeeplink;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DasPrimarySelectionNavData(selectedGuestId=" + this.selectedGuestId + ", bookingGuestId=" + this.bookingGuestId + ", primaryParties=" + this.primaryParties + ", facilityInfo=" + this.facilityInfo + ", validOnDate=" + this.validOnDate + ", returnTime=" + this.returnTime + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.selectedGuestId);
        dest.writeString(this.bookingGuestId);
        List<DasPrimaryParty> list = this.primaryParties;
        dest.writeInt(list.size());
        Iterator<DasPrimaryParty> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        dest.writeParcelable(this.facilityInfo, flags);
        dest.writeSerializable(this.validOnDate);
        dest.writeSerializable(this.returnTime);
        dest.writeString(this.completionDeeplink);
    }
}
