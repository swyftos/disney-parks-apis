package com.disney.wdpro.ma.orion.ui.confirm.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0012HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0081\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u00102\u001a\u000203J\u0013\u00104\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000203HÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000203R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/config/OrionSelectionConfirmedNavData;", "Landroid/os/Parcelable;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "attractionName", "", "parkName", "validOn", "Ljava/time/LocalDate;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_END_TIME, "party", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "confirmationNumber", "parkId", "isOnboarded", "", "viewMyDayDeeplink", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "getAttractionName", "()Ljava/lang/String;", "getParkName", "getValidOn", "()Ljava/time/LocalDate;", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getParty", "()Ljava/util/Set;", "getConfirmationNumber", "getParkId", "()Z", "getViewMyDayDeeplink", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectionConfirmedNavData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionSelectionConfirmedNavData> CREATOR = new Creator();

    @NotNull
    private final String attractionName;

    @NotNull
    private final String confirmationNumber;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final OrionFacilityInfo facilityInfo;
    private final boolean isOnboarded;

    @Nullable
    private final String parkId;

    @NotNull
    private final String parkName;

    @NotNull
    private final Set<OrionGuestModel> party;

    @NotNull
    private final LocalTime startTime;

    @NotNull
    private final LocalDate validOn;

    @Nullable
    private final String viewMyDayDeeplink;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionSelectionConfirmedNavData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectionConfirmedNavData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            OrionFacilityInfo orionFacilityInfoCreateFromParcel = OrionFacilityInfo.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            LocalTime localTime2 = (LocalTime) parcel.readSerializable();
            int i = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashSet.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            return new OrionSelectionConfirmedNavData(orionFacilityInfoCreateFromParcel, string, string2, localDate, localTime, localTime2, linkedHashSet, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionSelectionConfirmedNavData[] newArray(int i) {
            return new OrionSelectionConfirmedNavData[i];
        }
    }

    public OrionSelectionConfirmedNavData(@NotNull OrionFacilityInfo orionFacilityInfo, @NotNull String str, @NotNull String str2, @NotNull LocalDate localDate, @NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull Set<OrionGuestModel> set, @NotNull String str3, @Nullable String str4, boolean z, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(str, "attractionName");
        Intrinsics.checkNotNullParameter(str2, "parkName");
        Intrinsics.checkNotNullParameter(localDate, "validOn");
        Intrinsics.checkNotNullParameter(localTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
        Intrinsics.checkNotNullParameter(localTime2, ServicesConstants.URL_PARAM_MENU_END_TIME);
        Intrinsics.checkNotNullParameter(set, "party");
        Intrinsics.checkNotNullParameter(str3, "confirmationNumber");
        this.facilityInfo = orionFacilityInfo;
        this.attractionName = str;
        this.parkName = str2;
        this.validOn = localDate;
        this.startTime = localTime;
        this.endTime = localTime2;
        this.party = set;
        this.confirmationNumber = str3;
        this.parkId = str4;
        this.isOnboarded = z;
        this.viewMyDayDeeplink = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionSelectionConfirmedNavData copy$default(OrionSelectionConfirmedNavData orionSelectionConfirmedNavData, OrionFacilityInfo orionFacilityInfo, String str, String str2, LocalDate localDate, LocalTime localTime, LocalTime localTime2, Set set, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            orionFacilityInfo = orionSelectionConfirmedNavData.facilityInfo;
        }
        if ((i & 2) != 0) {
            str = orionSelectionConfirmedNavData.attractionName;
        }
        if ((i & 4) != 0) {
            str2 = orionSelectionConfirmedNavData.parkName;
        }
        if ((i & 8) != 0) {
            localDate = orionSelectionConfirmedNavData.validOn;
        }
        if ((i & 16) != 0) {
            localTime = orionSelectionConfirmedNavData.startTime;
        }
        if ((i & 32) != 0) {
            localTime2 = orionSelectionConfirmedNavData.endTime;
        }
        if ((i & 64) != 0) {
            set = orionSelectionConfirmedNavData.party;
        }
        if ((i & 128) != 0) {
            str3 = orionSelectionConfirmedNavData.confirmationNumber;
        }
        if ((i & 256) != 0) {
            str4 = orionSelectionConfirmedNavData.parkId;
        }
        if ((i & 512) != 0) {
            z = orionSelectionConfirmedNavData.isOnboarded;
        }
        if ((i & 1024) != 0) {
            str5 = orionSelectionConfirmedNavData.viewMyDayDeeplink;
        }
        boolean z2 = z;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        LocalTime localTime3 = localTime2;
        Set set2 = set;
        LocalTime localTime4 = localTime;
        String str9 = str2;
        return orionSelectionConfirmedNavData.copy(orionFacilityInfo, str, str9, localDate, localTime4, localTime3, set2, str7, str8, z2, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsOnboarded() {
        return this.isOnboarded;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getViewMyDayDeeplink() {
        return this.viewMyDayDeeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getValidOn() {
        return this.validOn;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final Set<OrionGuestModel> component7() {
        return this.party;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final OrionSelectionConfirmedNavData copy(@NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @NotNull String parkName, @NotNull LocalDate validOn, @NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull Set<OrionGuestModel> party, @NotNull String confirmationNumber, @Nullable String parkId, boolean isOnboarded, @Nullable String viewMyDayDeeplink) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(validOn, "validOn");
        Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
        Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
        Intrinsics.checkNotNullParameter(party, "party");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return new OrionSelectionConfirmedNavData(facilityInfo, attractionName, parkName, validOn, startTime, endTime, party, confirmationNumber, parkId, isOnboarded, viewMyDayDeeplink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionConfirmedNavData)) {
            return false;
        }
        OrionSelectionConfirmedNavData orionSelectionConfirmedNavData = (OrionSelectionConfirmedNavData) other;
        return Intrinsics.areEqual(this.facilityInfo, orionSelectionConfirmedNavData.facilityInfo) && Intrinsics.areEqual(this.attractionName, orionSelectionConfirmedNavData.attractionName) && Intrinsics.areEqual(this.parkName, orionSelectionConfirmedNavData.parkName) && Intrinsics.areEqual(this.validOn, orionSelectionConfirmedNavData.validOn) && Intrinsics.areEqual(this.startTime, orionSelectionConfirmedNavData.startTime) && Intrinsics.areEqual(this.endTime, orionSelectionConfirmedNavData.endTime) && Intrinsics.areEqual(this.party, orionSelectionConfirmedNavData.party) && Intrinsics.areEqual(this.confirmationNumber, orionSelectionConfirmedNavData.confirmationNumber) && Intrinsics.areEqual(this.parkId, orionSelectionConfirmedNavData.parkId) && this.isOnboarded == orionSelectionConfirmedNavData.isOnboarded && Intrinsics.areEqual(this.viewMyDayDeeplink, orionSelectionConfirmedNavData.viewMyDayDeeplink);
    }

    @NotNull
    public final String getAttractionName() {
        return this.attractionName;
    }

    @NotNull
    public final String getConfirmationNumber() {
        return this.confirmationNumber;
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final OrionFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    public final String getParkId() {
        return this.parkId;
    }

    @NotNull
    public final String getParkName() {
        return this.parkName;
    }

    @NotNull
    public final Set<OrionGuestModel> getParty() {
        return this.party;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final LocalDate getValidOn() {
        return this.validOn;
    }

    @Nullable
    public final String getViewMyDayDeeplink() {
        return this.viewMyDayDeeplink;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.facilityInfo.hashCode() * 31) + this.attractionName.hashCode()) * 31) + this.parkName.hashCode()) * 31) + this.validOn.hashCode()) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.party.hashCode()) * 31) + this.confirmationNumber.hashCode()) * 31;
        String str = this.parkId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isOnboarded)) * 31;
        String str2 = this.viewMyDayDeeplink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isOnboarded() {
        return this.isOnboarded;
    }

    @NotNull
    public String toString() {
        return "OrionSelectionConfirmedNavData(facilityInfo=" + this.facilityInfo + ", attractionName=" + this.attractionName + ", parkName=" + this.parkName + ", validOn=" + this.validOn + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", party=" + this.party + ", confirmationNumber=" + this.confirmationNumber + ", parkId=" + this.parkId + ", isOnboarded=" + this.isOnboarded + ", viewMyDayDeeplink=" + this.viewMyDayDeeplink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.facilityInfo.writeToParcel(dest, flags);
        dest.writeString(this.attractionName);
        dest.writeString(this.parkName);
        dest.writeSerializable(this.validOn);
        dest.writeSerializable(this.startTime);
        dest.writeSerializable(this.endTime);
        Set<OrionGuestModel> set = this.party;
        dest.writeInt(set.size());
        Iterator<OrionGuestModel> it = set.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.confirmationNumber);
        dest.writeString(this.parkId);
        dest.writeInt(this.isOnboarded ? 1 : 0);
        dest.writeString(this.viewMyDayDeeplink);
    }
}
