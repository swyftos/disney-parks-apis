package com.disney.wdpro.ma.das.ui.booking.review_confirm.config;

import android.os.Parcel;
import android.os.Parcelable;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010%\u001a\u00020&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020&HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "Landroid/os/Parcelable;", "bookingGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "facilityInfo", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "validOnDate", "Ljava/time/LocalDate;", "returnTime", "Ljava/time/LocalTime;", "primaryGuestId", "guests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmGuest;", "completionDeeplink", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getBookingGuestId", "()Ljava/lang/String;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getValidOnDate", "()Ljava/time/LocalDate;", "getReturnTime", "()Ljava/time/LocalTime;", "getPrimaryGuestId", "getGuests", "()Ljava/util/List;", "getCompletionDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasReviewAndConfirmNavData implements Parcelable {

    @NotNull
    private final String bookingGuestId;

    @Nullable
    private final String completionDeeplink;

    @NotNull
    private final MAFacility facilityInfo;

    @NotNull
    private final List<DasReviewAndConfirmGuest> guests;

    @NotNull
    private final String primaryGuestId;

    @NotNull
    private final LocalTime returnTime;

    @NotNull
    private final LocalDate validOnDate;

    @NotNull
    public static final Parcelable.Creator<DasReviewAndConfirmNavData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasReviewAndConfirmNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasReviewAndConfirmNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            MAFacility parcelable = parcel.readParcelable(DasReviewAndConfirmNavData.class.getClassLoader());
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(DasReviewAndConfirmGuest.CREATOR.createFromParcel(parcel));
            }
            return new DasReviewAndConfirmNavData(string, parcelable, localDate, localTime, string2, arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasReviewAndConfirmNavData[] newArray(int i) {
            return new DasReviewAndConfirmNavData[i];
        }
    }

    public DasReviewAndConfirmNavData(@NotNull String str, @NotNull MAFacility mAFacility, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull String str2, @NotNull List<DasReviewAndConfirmGuest> list, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "bookingGuestId");
        Intrinsics.checkNotNullParameter(mAFacility, "facilityInfo");
        Intrinsics.checkNotNullParameter(localDate, "validOnDate");
        Intrinsics.checkNotNullParameter(localTime, "returnTime");
        Intrinsics.checkNotNullParameter(str2, "primaryGuestId");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.bookingGuestId = str;
        this.facilityInfo = mAFacility;
        this.validOnDate = localDate;
        this.returnTime = localTime;
        this.primaryGuestId = str2;
        this.guests = list;
        this.completionDeeplink = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasReviewAndConfirmNavData copy$default(DasReviewAndConfirmNavData dasReviewAndConfirmNavData, String str, MAFacility mAFacility, LocalDate localDate, LocalTime localTime, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasReviewAndConfirmNavData.bookingGuestId;
        }
        if ((i & 2) != 0) {
            mAFacility = dasReviewAndConfirmNavData.facilityInfo;
        }
        if ((i & 4) != 0) {
            localDate = dasReviewAndConfirmNavData.validOnDate;
        }
        if ((i & 8) != 0) {
            localTime = dasReviewAndConfirmNavData.returnTime;
        }
        if ((i & 16) != 0) {
            str2 = dasReviewAndConfirmNavData.primaryGuestId;
        }
        if ((i & 32) != 0) {
            list = dasReviewAndConfirmNavData.guests;
        }
        if ((i & 64) != 0) {
            str3 = dasReviewAndConfirmNavData.completionDeeplink;
        }
        List list2 = list;
        String str4 = str3;
        String str5 = str2;
        LocalDate localDate2 = localDate;
        return dasReviewAndConfirmNavData.copy(str, mAFacility, localDate2, localTime, str5, list2, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getValidOnDate() {
        return this.validOnDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalTime getReturnTime() {
        return this.returnTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final List<DasReviewAndConfirmGuest> component6() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCompletionDeeplink() {
        return this.completionDeeplink;
    }

    @NotNull
    public final DasReviewAndConfirmNavData copy(@NotNull String bookingGuestId, @NotNull MAFacility facilityInfo, @NotNull LocalDate validOnDate, @NotNull LocalTime returnTime, @NotNull String primaryGuestId, @NotNull List<DasReviewAndConfirmGuest> guests, @Nullable String completionDeeplink) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
        Intrinsics.checkNotNullParameter(returnTime, "returnTime");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new DasReviewAndConfirmNavData(bookingGuestId, facilityInfo, validOnDate, returnTime, primaryGuestId, guests, completionDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasReviewAndConfirmNavData)) {
            return false;
        }
        DasReviewAndConfirmNavData dasReviewAndConfirmNavData = (DasReviewAndConfirmNavData) other;
        return Intrinsics.areEqual(this.bookingGuestId, dasReviewAndConfirmNavData.bookingGuestId) && Intrinsics.areEqual(this.facilityInfo, dasReviewAndConfirmNavData.facilityInfo) && Intrinsics.areEqual(this.validOnDate, dasReviewAndConfirmNavData.validOnDate) && Intrinsics.areEqual(this.returnTime, dasReviewAndConfirmNavData.returnTime) && Intrinsics.areEqual(this.primaryGuestId, dasReviewAndConfirmNavData.primaryGuestId) && Intrinsics.areEqual(this.guests, dasReviewAndConfirmNavData.guests) && Intrinsics.areEqual(this.completionDeeplink, dasReviewAndConfirmNavData.completionDeeplink);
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
    public final List<DasReviewAndConfirmGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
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
        int iHashCode = ((((((((((this.bookingGuestId.hashCode() * 31) + this.facilityInfo.hashCode()) * 31) + this.validOnDate.hashCode()) * 31) + this.returnTime.hashCode()) * 31) + this.primaryGuestId.hashCode()) * 31) + this.guests.hashCode()) * 31;
        String str = this.completionDeeplink;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "DasReviewAndConfirmNavData(bookingGuestId=" + this.bookingGuestId + ", facilityInfo=" + this.facilityInfo + ", validOnDate=" + this.validOnDate + ", returnTime=" + this.returnTime + ", primaryGuestId=" + this.primaryGuestId + ", guests=" + this.guests + ", completionDeeplink=" + this.completionDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bookingGuestId);
        dest.writeParcelable(this.facilityInfo, flags);
        dest.writeSerializable(this.validOnDate);
        dest.writeSerializable(this.returnTime);
        dest.writeString(this.primaryGuestId);
        List<DasReviewAndConfirmGuest> list = this.guests;
        dest.writeInt(list.size());
        Iterator<DasReviewAndConfirmGuest> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.completionDeeplink);
    }
}
