package com.disney.wdpro.ma.das.ui.booking.party_selection.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.model.DasPrimaryParty;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010/\u001a\u000200J\u0013\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u000200HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001J\u0016\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000200R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "Landroid/os/Parcelable;", "bookingGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "primaryGuest", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "facilityInfo", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "validOnDate", "Ljava/time/LocalDate;", "returnTime", "Ljava/time/LocalTime;", "hasMorePrimariesAvailable", _UrlKt.FRAGMENT_ENCODE_SET, "primaries", "Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "completionDeeplink", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;Ljava/util/List;Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/time/LocalDate;Ljava/time/LocalTime;ZLjava/util/List;Ljava/lang/String;)V", "getBookingGuestId", "()Ljava/lang/String;", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel;", "getGuests", "()Ljava/util/List;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getValidOnDate", "()Ljava/time/LocalDate;", "getReturnTime", "()Ljava/time/LocalTime;", "getHasMorePrimariesAvailable", "()Z", "getPrimaries", "getCompletionDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasBookingPartyNavData implements Parcelable {

    @NotNull
    private final String bookingGuestId;

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final MAFacility facilityInfo;

    @NotNull
    private final List<DasGuestModel> guests;
    private final boolean hasMorePrimariesAvailable;

    @NotNull
    private final List<DasPrimaryParty> primaries;

    @NotNull
    private final DasGuestModel primaryGuest;

    @NotNull
    private final LocalTime returnTime;

    @NotNull
    private final LocalDate validOnDate;

    @NotNull
    public static final Parcelable.Creator<DasBookingPartyNavData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasBookingPartyNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasBookingPartyNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            DasGuestModel parcelable = parcel.readParcelable(DasBookingPartyNavData.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(DasBookingPartyNavData.class.getClassLoader()));
            }
            MAFacility parcelable2 = parcel.readParcelable(DasBookingPartyNavData.class.getClassLoader());
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            boolean z = parcel.readInt() != 0;
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(DasBookingPartyNavData.class.getClassLoader()));
            }
            return new DasBookingPartyNavData(string, parcelable, arrayList, parcelable2, localDate, localTime, z, arrayList2, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasBookingPartyNavData[] newArray(int i) {
            return new DasBookingPartyNavData[i];
        }
    }

    public DasBookingPartyNavData(@NotNull String str, @NotNull DasGuestModel dasGuestModel, @NotNull List<DasGuestModel> list, @NotNull MAFacility mAFacility, @NotNull LocalDate localDate, @NotNull LocalTime localTime, boolean z, @NotNull List<DasPrimaryParty> list2, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "bookingGuestId");
        Intrinsics.checkNotNullParameter(dasGuestModel, "primaryGuest");
        Intrinsics.checkNotNullParameter(list, "guests");
        Intrinsics.checkNotNullParameter(mAFacility, "facilityInfo");
        Intrinsics.checkNotNullParameter(localDate, "validOnDate");
        Intrinsics.checkNotNullParameter(localTime, "returnTime");
        Intrinsics.checkNotNullParameter(list2, "primaries");
        this.bookingGuestId = str;
        this.primaryGuest = dasGuestModel;
        this.guests = list;
        this.facilityInfo = mAFacility;
        this.validOnDate = localDate;
        this.returnTime = localTime;
        this.hasMorePrimariesAvailable = z;
        this.primaries = list2;
        this.completionDeeplink = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasBookingPartyNavData copy$default(DasBookingPartyNavData dasBookingPartyNavData, String str, DasGuestModel dasGuestModel, List list, MAFacility mAFacility, LocalDate localDate, LocalTime localTime, boolean z, List list2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasBookingPartyNavData.bookingGuestId;
        }
        if ((i & 2) != 0) {
            dasGuestModel = dasBookingPartyNavData.primaryGuest;
        }
        if ((i & 4) != 0) {
            list = dasBookingPartyNavData.guests;
        }
        if ((i & 8) != 0) {
            mAFacility = dasBookingPartyNavData.facilityInfo;
        }
        if ((i & 16) != 0) {
            localDate = dasBookingPartyNavData.validOnDate;
        }
        if ((i & 32) != 0) {
            localTime = dasBookingPartyNavData.returnTime;
        }
        if ((i & 64) != 0) {
            z = dasBookingPartyNavData.hasMorePrimariesAvailable;
        }
        if ((i & 128) != 0) {
            list2 = dasBookingPartyNavData.primaries;
        }
        if ((i & 256) != 0) {
            str2 = dasBookingPartyNavData.completionDeeplink;
        }
        List list3 = list2;
        String str3 = str2;
        LocalTime localTime2 = localTime;
        boolean z2 = z;
        LocalDate localDate2 = localDate;
        List list4 = list;
        return dasBookingPartyNavData.copy(str, dasGuestModel, list4, mAFacility, localDate2, localTime2, z2, list3, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DasGuestModel getPrimaryGuest() {
        return this.primaryGuest;
    }

    @NotNull
    public final List<DasGuestModel> component3() {
        return this.guests;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDate getValidOnDate() {
        return this.validOnDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getReturnTime() {
        return this.returnTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasMorePrimariesAvailable() {
        return this.hasMorePrimariesAvailable;
    }

    @NotNull
    public final List<DasPrimaryParty> component8() {
        return this.primaries;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final DasBookingPartyNavData copy(@NotNull String bookingGuestId, @NotNull DasGuestModel primaryGuest, @NotNull List<DasGuestModel> guests, @NotNull MAFacility facilityInfo, @NotNull LocalDate validOnDate, @NotNull LocalTime returnTime, boolean hasMorePrimariesAvailable, @NotNull List<DasPrimaryParty> primaries, @Nullable String completionDeeplink) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
        Intrinsics.checkNotNullParameter(returnTime, "returnTime");
        Intrinsics.checkNotNullParameter(primaries, "primaries");
        return new DasBookingPartyNavData(bookingGuestId, primaryGuest, guests, facilityInfo, validOnDate, returnTime, hasMorePrimariesAvailable, primaries, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasBookingPartyNavData)) {
            return false;
        }
        DasBookingPartyNavData dasBookingPartyNavData = (DasBookingPartyNavData) other;
        return Intrinsics.areEqual(this.bookingGuestId, dasBookingPartyNavData.bookingGuestId) && Intrinsics.areEqual(this.primaryGuest, dasBookingPartyNavData.primaryGuest) && Intrinsics.areEqual(this.guests, dasBookingPartyNavData.guests) && Intrinsics.areEqual(this.facilityInfo, dasBookingPartyNavData.facilityInfo) && Intrinsics.areEqual(this.validOnDate, dasBookingPartyNavData.validOnDate) && Intrinsics.areEqual(this.returnTime, dasBookingPartyNavData.returnTime) && this.hasMorePrimariesAvailable == dasBookingPartyNavData.hasMorePrimariesAvailable && Intrinsics.areEqual(this.primaries, dasBookingPartyNavData.primaries) && Intrinsics.areEqual(this.completionDeeplink, dasBookingPartyNavData.completionDeeplink);
    }

    @NotNull
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @Nullable
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<DasGuestModel> getGuests() {
        return this.guests;
    }

    public final boolean getHasMorePrimariesAvailable() {
        return this.hasMorePrimariesAvailable;
    }

    @NotNull
    public final List<DasPrimaryParty> getPrimaries() {
        return this.primaries;
    }

    @NotNull
    public final DasGuestModel getPrimaryGuest() {
        return this.primaryGuest;
    }

    @NotNull
    public final LocalTime getReturnTime() {
        return this.returnTime;
    }

    @NotNull
    public final LocalDate getValidOnDate() {
        return this.validOnDate;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.bookingGuestId.hashCode() * 31) + this.primaryGuest.hashCode()) * 31) + this.guests.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.validOnDate.hashCode()) * 31) + this.returnTime.hashCode()) * 31) + Boolean.hashCode(this.hasMorePrimariesAvailable)) * 31) + this.primaries.hashCode()) * 31;
        String str = this.completionDeeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DasBookingPartyNavData(bookingGuestId=" + this.bookingGuestId + ", primaryGuest=" + this.primaryGuest + ", guests=" + this.guests + ", facilityInfo=" + this.facilityInfo + ", validOnDate=" + this.validOnDate + ", returnTime=" + this.returnTime + ", hasMorePrimariesAvailable=" + this.hasMorePrimariesAvailable + ", primaries=" + this.primaries + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bookingGuestId);
        dest.writeParcelable(this.primaryGuest, flags);
        List<DasGuestModel> list = this.guests;
        dest.writeInt(list.size());
        Iterator<DasGuestModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), flags);
        }
        dest.writeParcelable(this.facilityInfo, flags);
        dest.writeSerializable(this.validOnDate);
        dest.writeSerializable(this.returnTime);
        dest.writeInt(this.hasMorePrimariesAvailable ? 1 : 0);
        List<DasPrimaryParty> list2 = this.primaries;
        dest.writeInt(list2.size());
        Iterator<DasPrimaryParty> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable((Parcelable) it2.next(), flags);
        }
        dest.writeString(this.completionDeeplink);
    }
}
