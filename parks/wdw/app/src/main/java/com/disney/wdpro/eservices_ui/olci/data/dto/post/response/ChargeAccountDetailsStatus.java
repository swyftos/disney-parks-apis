package com.disney.wdpro.eservices_ui.olci.data.dto.post.response;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/ChargeAccountDetailsStatus;", "", ParkReservationModuleDTO.GUESTS_KEY, "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/response/Guest;", SelfEncodeViewModel.ENCODE_STATUS, "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getGuests", "()Ljava/util/List;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ChargeAccountDetailsStatus {
    public static final int $stable = 8;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public ChargeAccountDetailsStatus() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChargeAccountDetailsStatus copy$default(ChargeAccountDetailsStatus chargeAccountDetailsStatus, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chargeAccountDetailsStatus.guests;
        }
        if ((i & 2) != 0) {
            str = chargeAccountDetailsStatus.status;
        }
        return chargeAccountDetailsStatus.copy(list, str);
    }

    @Nullable
    public final List<Guest> component1() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final ChargeAccountDetailsStatus copy(@Nullable List<Guest> guests, @Nullable String status) {
        return new ChargeAccountDetailsStatus(guests, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargeAccountDetailsStatus)) {
            return false;
        }
        ChargeAccountDetailsStatus chargeAccountDetailsStatus = (ChargeAccountDetailsStatus) other;
        return Intrinsics.areEqual(this.guests, chargeAccountDetailsStatus.guests) && Intrinsics.areEqual(this.status, chargeAccountDetailsStatus.status);
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<Guest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.status;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChargeAccountDetailsStatus(guests=" + this.guests + ", status=" + this.status + ")";
    }

    public ChargeAccountDetailsStatus(@Nullable List<Guest> list, @Nullable String str) {
        this.guests = list;
        this.status = str;
    }

    public /* synthetic */ ChargeAccountDetailsStatus(List list, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str);
    }
}
