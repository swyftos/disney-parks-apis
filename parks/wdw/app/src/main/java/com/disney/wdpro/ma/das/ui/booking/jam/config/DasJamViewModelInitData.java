package com.disney.wdpro.ma.das.ui.booking.jam.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamViewModelInitData;", "Landroid/os/Parcelable;", "bookingGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "pageDetailName", "facilityInfo", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "originalPartyMembers", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "validOnDate", "Ljava/time/LocalDate;", "returnTime", "Ljava/time/LocalTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/facility/model/MAFacility;Ljava/util/List;Ljava/time/LocalDate;Ljava/time/LocalTime;)V", "getBookingGuestId", "()Ljava/lang/String;", "getPageDetailName", "getFacilityInfo", "()Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "getOriginalPartyMembers", "()Ljava/util/List;", "getValidOnDate", "()Ljava/time/LocalDate;", "getReturnTime", "()Ljava/time/LocalTime;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasJamViewModelInitData implements Parcelable {

    @NotNull
    private final String bookingGuestId;

    @NotNull
    private final MAFacility facilityInfo;

    @NotNull
    private final List<DasJamGuestModel> originalPartyMembers;

    @NotNull
    private final String pageDetailName;

    @NotNull
    private final LocalTime returnTime;

    @NotNull
    private final LocalDate validOnDate;

    @NotNull
    public static final Parcelable.Creator<DasJamViewModelInitData> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasJamViewModelInitData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamViewModelInitData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            MAFacility parcelable = parcel.readParcelable(DasJamViewModelInitData.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(DasJamGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new DasJamViewModelInitData(string, string2, parcelable, arrayList, (LocalDate) parcel.readSerializable(), (LocalTime) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasJamViewModelInitData[] newArray(int i) {
            return new DasJamViewModelInitData[i];
        }
    }

    public DasJamViewModelInitData(@NotNull String str, @NotNull String str2, @NotNull MAFacility mAFacility, @NotNull List<DasJamGuestModel> list, @NotNull LocalDate localDate, @NotNull LocalTime localTime) {
        Intrinsics.checkNotNullParameter(str, "bookingGuestId");
        Intrinsics.checkNotNullParameter(str2, "pageDetailName");
        Intrinsics.checkNotNullParameter(mAFacility, "facilityInfo");
        Intrinsics.checkNotNullParameter(list, "originalPartyMembers");
        Intrinsics.checkNotNullParameter(localDate, "validOnDate");
        Intrinsics.checkNotNullParameter(localTime, "returnTime");
        this.bookingGuestId = str;
        this.pageDetailName = str2;
        this.facilityInfo = mAFacility;
        this.originalPartyMembers = list;
        this.validOnDate = localDate;
        this.returnTime = localTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasJamViewModelInitData copy$default(DasJamViewModelInitData dasJamViewModelInitData, String str, String str2, MAFacility mAFacility, List list, LocalDate localDate, LocalTime localTime, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasJamViewModelInitData.bookingGuestId;
        }
        if ((i & 2) != 0) {
            str2 = dasJamViewModelInitData.pageDetailName;
        }
        if ((i & 4) != 0) {
            mAFacility = dasJamViewModelInitData.facilityInfo;
        }
        if ((i & 8) != 0) {
            list = dasJamViewModelInitData.originalPartyMembers;
        }
        if ((i & 16) != 0) {
            localDate = dasJamViewModelInitData.validOnDate;
        }
        if ((i & 32) != 0) {
            localTime = dasJamViewModelInitData.returnTime;
        }
        LocalDate localDate2 = localDate;
        LocalTime localTime2 = localTime;
        return dasJamViewModelInitData.copy(str, str2, mAFacility, list, localDate2, localTime2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageDetailName() {
        return this.pageDetailName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<DasJamGuestModel> component4() {
        return this.originalPartyMembers;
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

    @NotNull
    public final DasJamViewModelInitData copy(@NotNull String bookingGuestId, @NotNull String pageDetailName, @NotNull MAFacility facilityInfo, @NotNull List<DasJamGuestModel> originalPartyMembers, @NotNull LocalDate validOnDate, @NotNull LocalTime returnTime) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(originalPartyMembers, "originalPartyMembers");
        Intrinsics.checkNotNullParameter(validOnDate, "validOnDate");
        Intrinsics.checkNotNullParameter(returnTime, "returnTime");
        return new DasJamViewModelInitData(bookingGuestId, pageDetailName, facilityInfo, originalPartyMembers, validOnDate, returnTime);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasJamViewModelInitData)) {
            return false;
        }
        DasJamViewModelInitData dasJamViewModelInitData = (DasJamViewModelInitData) other;
        return Intrinsics.areEqual(this.bookingGuestId, dasJamViewModelInitData.bookingGuestId) && Intrinsics.areEqual(this.pageDetailName, dasJamViewModelInitData.pageDetailName) && Intrinsics.areEqual(this.facilityInfo, dasJamViewModelInitData.facilityInfo) && Intrinsics.areEqual(this.originalPartyMembers, dasJamViewModelInitData.originalPartyMembers) && Intrinsics.areEqual(this.validOnDate, dasJamViewModelInitData.validOnDate) && Intrinsics.areEqual(this.returnTime, dasJamViewModelInitData.returnTime);
    }

    @NotNull
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    public final MAFacility getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final List<DasJamGuestModel> getOriginalPartyMembers() {
        return this.originalPartyMembers;
    }

    @NotNull
    public final String getPageDetailName() {
        return this.pageDetailName;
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
        return (((((((((this.bookingGuestId.hashCode() * 31) + this.pageDetailName.hashCode()) * 31) + this.facilityInfo.hashCode()) * 31) + this.originalPartyMembers.hashCode()) * 31) + this.validOnDate.hashCode()) * 31) + this.returnTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasJamViewModelInitData(bookingGuestId=" + this.bookingGuestId + ", pageDetailName=" + this.pageDetailName + ", facilityInfo=" + this.facilityInfo + ", originalPartyMembers=" + this.originalPartyMembers + ", validOnDate=" + this.validOnDate + ", returnTime=" + this.returnTime + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.bookingGuestId);
        dest.writeString(this.pageDetailName);
        dest.writeParcelable(this.facilityInfo, flags);
        List<DasJamGuestModel> list = this.originalPartyMembers;
        dest.writeInt(list.size());
        Iterator<DasJamGuestModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.validOnDate);
        dest.writeSerializable(this.returnTime);
    }
}
