package com.disney.wdpro.eservices_ui.olci.domain;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AccommodationProfile;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetInfo;
import com.disney.wdpro.service.model.Address;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0013\u00101\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jq\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0007HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR$\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "", "firstRequest", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "secondRequest", "roomReadyOverLocation", "emailNotification", "", "mobileNotification", "pins", "", "Lcom/disney/wdpro/eservices_ui/olci/domain/Pin;", "address", "Lcom/disney/wdpro/service/model/Address;", "petInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/service/model/Address;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "getFirstRequest", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;", "setFirstRequest", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfile;)V", "getSecondRequest", "setSecondRequest", "getRoomReadyOverLocation", "setRoomReadyOverLocation", "getEmailNotification", "()Ljava/lang/String;", "setEmailNotification", "(Ljava/lang/String;)V", "getMobileNotification", "setMobileNotification", "getPins", "()Ljava/util/List;", "setPins", "(Ljava/util/List;)V", "getAddress", "()Lcom/disney/wdpro/service/model/Address;", "setAddress", "(Lcom/disney/wdpro/service/model/Address;)V", "getPetInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;", "setPetInfo", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class CheckInData {
    public static final int $stable = 8;

    @Nullable
    private Address address;

    @Nullable
    private String emailNotification;

    @Nullable
    private AccommodationProfile firstRequest;

    @Nullable
    private String mobileNotification;

    @Nullable
    private PetInfo petInfo;

    @Nullable
    private List<? extends Pin> pins;

    @Nullable
    private AccommodationProfile roomReadyOverLocation;

    @Nullable
    private AccommodationProfile secondRequest;

    public CheckInData() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInData copy$default(CheckInData checkInData, AccommodationProfile accommodationProfile, AccommodationProfile accommodationProfile2, AccommodationProfile accommodationProfile3, String str, String str2, List list, Address address, PetInfo petInfo, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            accommodationProfile = checkInData.getFirstRequest();
        }
        if ((i & 2) != 0) {
            accommodationProfile2 = checkInData.getSecondRequest();
        }
        if ((i & 4) != 0) {
            accommodationProfile3 = checkInData.getRoomReadyOverLocation();
        }
        if ((i & 8) != 0) {
            str = checkInData.getEmailNotification();
        }
        if ((i & 16) != 0) {
            str2 = checkInData.getMobileNotification();
        }
        if ((i & 32) != 0) {
            list = checkInData.getPins();
        }
        if ((i & 64) != 0) {
            address = checkInData.getAddress();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            petInfo = checkInData.getPetInfo();
        }
        Address address2 = address;
        PetInfo petInfo2 = petInfo;
        String str3 = str2;
        List list2 = list;
        return checkInData.copy(accommodationProfile, accommodationProfile2, accommodationProfile3, str, str3, list2, address2, petInfo2);
    }

    @Nullable
    public final AccommodationProfile component1() {
        return getFirstRequest();
    }

    @Nullable
    public final AccommodationProfile component2() {
        return getSecondRequest();
    }

    @Nullable
    public final AccommodationProfile component3() {
        return getRoomReadyOverLocation();
    }

    @Nullable
    public final String component4() {
        return getEmailNotification();
    }

    @Nullable
    public final String component5() {
        return getMobileNotification();
    }

    @Nullable
    public final List<Pin> component6() {
        return getPins();
    }

    @Nullable
    public final Address component7() {
        return getAddress();
    }

    @Nullable
    public final PetInfo component8() {
        return getPetInfo();
    }

    @NotNull
    public final CheckInData copy(@Nullable AccommodationProfile firstRequest, @Nullable AccommodationProfile secondRequest, @Nullable AccommodationProfile roomReadyOverLocation, @Nullable String emailNotification, @Nullable String mobileNotification, @Nullable List<? extends Pin> pins, @Nullable Address address, @Nullable PetInfo petInfo) {
        return new CheckInData(firstRequest, secondRequest, roomReadyOverLocation, emailNotification, mobileNotification, pins, address, petInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInData)) {
            return false;
        }
        CheckInData checkInData = (CheckInData) other;
        return Intrinsics.areEqual(getFirstRequest(), checkInData.getFirstRequest()) && Intrinsics.areEqual(getSecondRequest(), checkInData.getSecondRequest()) && Intrinsics.areEqual(getRoomReadyOverLocation(), checkInData.getRoomReadyOverLocation()) && Intrinsics.areEqual(getEmailNotification(), checkInData.getEmailNotification()) && Intrinsics.areEqual(getMobileNotification(), checkInData.getMobileNotification()) && Intrinsics.areEqual(getPins(), checkInData.getPins()) && Intrinsics.areEqual(getAddress(), checkInData.getAddress()) && Intrinsics.areEqual(getPetInfo(), checkInData.getPetInfo());
    }

    @Nullable
    public Address getAddress() {
        return this.address;
    }

    @Nullable
    public String getEmailNotification() {
        return this.emailNotification;
    }

    @Nullable
    public AccommodationProfile getFirstRequest() {
        return this.firstRequest;
    }

    @Nullable
    public String getMobileNotification() {
        return this.mobileNotification;
    }

    @Nullable
    public PetInfo getPetInfo() {
        return this.petInfo;
    }

    @Nullable
    public List<Pin> getPins() {
        return this.pins;
    }

    @Nullable
    public AccommodationProfile getRoomReadyOverLocation() {
        return this.roomReadyOverLocation;
    }

    @Nullable
    public AccommodationProfile getSecondRequest() {
        return this.secondRequest;
    }

    public int hashCode() {
        return ((((((((((((((getFirstRequest() == null ? 0 : getFirstRequest().hashCode()) * 31) + (getSecondRequest() == null ? 0 : getSecondRequest().hashCode())) * 31) + (getRoomReadyOverLocation() == null ? 0 : getRoomReadyOverLocation().hashCode())) * 31) + (getEmailNotification() == null ? 0 : getEmailNotification().hashCode())) * 31) + (getMobileNotification() == null ? 0 : getMobileNotification().hashCode())) * 31) + (getPins() == null ? 0 : getPins().hashCode())) * 31) + (getAddress() == null ? 0 : getAddress().hashCode())) * 31) + (getPetInfo() != null ? getPetInfo().hashCode() : 0);
    }

    public void setAddress(@Nullable Address address) {
        this.address = address;
    }

    public void setEmailNotification(@Nullable String str) {
        this.emailNotification = str;
    }

    public void setFirstRequest(@Nullable AccommodationProfile accommodationProfile) {
        this.firstRequest = accommodationProfile;
    }

    public void setMobileNotification(@Nullable String str) {
        this.mobileNotification = str;
    }

    public void setPetInfo(@Nullable PetInfo petInfo) {
        this.petInfo = petInfo;
    }

    public void setPins(@Nullable List<? extends Pin> list) {
        this.pins = list;
    }

    public void setRoomReadyOverLocation(@Nullable AccommodationProfile accommodationProfile) {
        this.roomReadyOverLocation = accommodationProfile;
    }

    public void setSecondRequest(@Nullable AccommodationProfile accommodationProfile) {
        this.secondRequest = accommodationProfile;
    }

    @NotNull
    public String toString() {
        return "CheckInData(firstRequest=" + getFirstRequest() + ", secondRequest=" + getSecondRequest() + ", roomReadyOverLocation=" + getRoomReadyOverLocation() + ", emailNotification=" + getEmailNotification() + ", mobileNotification=" + getMobileNotification() + ", pins=" + getPins() + ", address=" + getAddress() + ", petInfo=" + getPetInfo() + ")";
    }

    public CheckInData(@Nullable AccommodationProfile accommodationProfile, @Nullable AccommodationProfile accommodationProfile2, @Nullable AccommodationProfile accommodationProfile3, @Nullable String str, @Nullable String str2, @Nullable List<? extends Pin> list, @Nullable Address address, @Nullable PetInfo petInfo) {
        this.firstRequest = accommodationProfile;
        this.secondRequest = accommodationProfile2;
        this.roomReadyOverLocation = accommodationProfile3;
        this.emailNotification = str;
        this.mobileNotification = str2;
        this.pins = list;
        this.address = address;
        this.petInfo = petInfo;
    }

    public /* synthetic */ CheckInData(AccommodationProfile accommodationProfile, AccommodationProfile accommodationProfile2, AccommodationProfile accommodationProfile3, String str, String str2, List list, Address address, PetInfo petInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : accommodationProfile, (i & 2) != 0 ? null : accommodationProfile2, (i & 4) != 0 ? null : accommodationProfile3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : address, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : petInfo);
    }
}
