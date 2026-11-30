package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J>\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalInfo;", "", "preArrivalDepartureInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;", "mobilePhoneNumber", "", "emailAddress", "showOlciEta", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getPreArrivalDepartureInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;", "getMobilePhoneNumber", "()Ljava/lang/String;", "getEmailAddress", "getShowOlciEta", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalInfo;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PreArrivalInfo {
    public static final int $stable = 8;

    @Nullable
    private final String emailAddress;

    @Nullable
    private final String mobilePhoneNumber;

    @SerializedName("arrivalDepartureInfo")
    @Nullable
    private final PreArrivalDepartureInfo preArrivalDepartureInfo;

    @Nullable
    private final Boolean showOlciEta;

    public PreArrivalInfo(@Nullable PreArrivalDepartureInfo preArrivalDepartureInfo, @Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.preArrivalDepartureInfo = preArrivalDepartureInfo;
        this.mobilePhoneNumber = str;
        this.emailAddress = str2;
        this.showOlciEta = bool;
    }

    public static /* synthetic */ PreArrivalInfo copy$default(PreArrivalInfo preArrivalInfo, PreArrivalDepartureInfo preArrivalDepartureInfo, String str, String str2, Boolean bool, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            preArrivalDepartureInfo = preArrivalInfo.getPreArrivalDepartureInfo();
        }
        if ((i & 2) != 0) {
            str = preArrivalInfo.getMobilePhoneNumber();
        }
        if ((i & 4) != 0) {
            str2 = preArrivalInfo.getEmailAddress();
        }
        if ((i & 8) != 0) {
            bool = preArrivalInfo.getShowOlciEta();
        }
        return preArrivalInfo.copy(preArrivalDepartureInfo, str, str2, bool);
    }

    @Nullable
    public final PreArrivalDepartureInfo component1() {
        return getPreArrivalDepartureInfo();
    }

    @Nullable
    public final String component2() {
        return getMobilePhoneNumber();
    }

    @Nullable
    public final String component3() {
        return getEmailAddress();
    }

    @Nullable
    public final Boolean component4() {
        return getShowOlciEta();
    }

    @NotNull
    public final PreArrivalInfo copy(@Nullable PreArrivalDepartureInfo preArrivalDepartureInfo, @Nullable String mobilePhoneNumber, @Nullable String emailAddress, @Nullable Boolean showOlciEta) {
        return new PreArrivalInfo(preArrivalDepartureInfo, mobilePhoneNumber, emailAddress, showOlciEta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreArrivalInfo)) {
            return false;
        }
        PreArrivalInfo preArrivalInfo = (PreArrivalInfo) other;
        return Intrinsics.areEqual(getPreArrivalDepartureInfo(), preArrivalInfo.getPreArrivalDepartureInfo()) && Intrinsics.areEqual(getMobilePhoneNumber(), preArrivalInfo.getMobilePhoneNumber()) && Intrinsics.areEqual(getEmailAddress(), preArrivalInfo.getEmailAddress()) && Intrinsics.areEqual(getShowOlciEta(), preArrivalInfo.getShowOlciEta());
    }

    @Nullable
    public String getEmailAddress() {
        return this.emailAddress;
    }

    @Nullable
    public String getMobilePhoneNumber() {
        return this.mobilePhoneNumber;
    }

    @Nullable
    public PreArrivalDepartureInfo getPreArrivalDepartureInfo() {
        return this.preArrivalDepartureInfo;
    }

    @Nullable
    public Boolean getShowOlciEta() {
        return this.showOlciEta;
    }

    public int hashCode() {
        return ((((((getPreArrivalDepartureInfo() == null ? 0 : getPreArrivalDepartureInfo().hashCode()) * 31) + (getMobilePhoneNumber() == null ? 0 : getMobilePhoneNumber().hashCode())) * 31) + (getEmailAddress() == null ? 0 : getEmailAddress().hashCode())) * 31) + (getShowOlciEta() != null ? getShowOlciEta().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PreArrivalInfo(preArrivalDepartureInfo=" + getPreArrivalDepartureInfo() + ", mobilePhoneNumber=" + getMobilePhoneNumber() + ", emailAddress=" + getEmailAddress() + ", showOlciEta=" + getShowOlciEta() + ")";
    }
}
