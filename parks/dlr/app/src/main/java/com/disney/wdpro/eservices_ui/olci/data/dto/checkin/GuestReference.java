package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GuestReference;", "", "age", "", "ageType", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;)V", "getAge", "()Ljava/lang/String;", "setAge", "(Ljava/lang/String;)V", "getAgeType", "setAgeType", "getGuest", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;", "setGuest", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/Guest;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class GuestReference {
    public static final int $stable = 8;

    @Nullable
    private String age;

    @Nullable
    private String ageType;

    @Nullable
    private Guest guest;

    public GuestReference(@Nullable String str, @Nullable String str2, @Nullable Guest guest) {
        this.age = str;
        this.ageType = str2;
        this.guest = guest;
    }

    public static /* synthetic */ GuestReference copy$default(GuestReference guestReference, String str, String str2, Guest guest, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = guestReference.getAge();
        }
        if ((i & 2) != 0) {
            str2 = guestReference.getAgeType();
        }
        if ((i & 4) != 0) {
            guest = guestReference.getGuest();
        }
        return guestReference.copy(str, str2, guest);
    }

    @Nullable
    public final String component1() {
        return getAge();
    }

    @Nullable
    public final String component2() {
        return getAgeType();
    }

    @Nullable
    public final Guest component3() {
        return getGuest();
    }

    @NotNull
    public final GuestReference copy(@Nullable String age, @Nullable String ageType, @Nullable Guest guest) {
        return new GuestReference(age, ageType, guest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestReference)) {
            return false;
        }
        GuestReference guestReference = (GuestReference) other;
        return Intrinsics.areEqual(getAge(), guestReference.getAge()) && Intrinsics.areEqual(getAgeType(), guestReference.getAgeType()) && Intrinsics.areEqual(getGuest(), guestReference.getGuest());
    }

    @Nullable
    public String getAge() {
        return this.age;
    }

    @Nullable
    public String getAgeType() {
        return this.ageType;
    }

    @Nullable
    public Guest getGuest() {
        return this.guest;
    }

    public int hashCode() {
        return ((((getAge() == null ? 0 : getAge().hashCode()) * 31) + (getAgeType() == null ? 0 : getAgeType().hashCode())) * 31) + (getGuest() != null ? getGuest().hashCode() : 0);
    }

    public void setAge(@Nullable String str) {
        this.age = str;
    }

    public void setAgeType(@Nullable String str) {
        this.ageType = str;
    }

    public void setGuest(@Nullable Guest guest) {
        this.guest = guest;
    }

    @NotNull
    public String toString() {
        return "GuestReference(age=" + getAge() + ", ageType=" + getAgeType() + ", guest=" + getGuest() + ")";
    }
}
