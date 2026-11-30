package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalDepartureInfo;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006 "}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "", "departureInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;", "mobilePhoneNumber", "", "emailAddress", "mobilePush", "isServiceYourWayOptIn", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDepartureInfo", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;", "getMobilePhoneNumber", "()Ljava/lang/String;", "getEmailAddress", "getMobilePush", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/PreArrivalInformation;", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PreArrivalInformation {
    public static final int $stable = 8;

    @SerializedName("arrivalDepartureInfo")
    @Nullable
    private final PreArrivalDepartureInfo departureInfo;

    @Nullable
    private final String emailAddress;

    @SerializedName("serviceYourWayOptIn")
    @Nullable
    private final Boolean isServiceYourWayOptIn;

    @Nullable
    private final String mobilePhoneNumber;

    @Nullable
    private final String mobilePush;

    public PreArrivalInformation() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PreArrivalInformation copy$default(PreArrivalInformation preArrivalInformation, PreArrivalDepartureInfo preArrivalDepartureInfo, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            preArrivalDepartureInfo = preArrivalInformation.departureInfo;
        }
        if ((i & 2) != 0) {
            str = preArrivalInformation.mobilePhoneNumber;
        }
        if ((i & 4) != 0) {
            str2 = preArrivalInformation.emailAddress;
        }
        if ((i & 8) != 0) {
            str3 = preArrivalInformation.mobilePush;
        }
        if ((i & 16) != 0) {
            bool = preArrivalInformation.isServiceYourWayOptIn;
        }
        Boolean bool2 = bool;
        String str4 = str2;
        return preArrivalInformation.copy(preArrivalDepartureInfo, str, str4, str3, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PreArrivalDepartureInfo getDepartureInfo() {
        return this.departureInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMobilePhoneNumber() {
        return this.mobilePhoneNumber;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMobilePush() {
        return this.mobilePush;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsServiceYourWayOptIn() {
        return this.isServiceYourWayOptIn;
    }

    @NotNull
    public final PreArrivalInformation copy(@Nullable PreArrivalDepartureInfo departureInfo, @Nullable String mobilePhoneNumber, @Nullable String emailAddress, @Nullable String mobilePush, @Nullable Boolean isServiceYourWayOptIn) {
        return new PreArrivalInformation(departureInfo, mobilePhoneNumber, emailAddress, mobilePush, isServiceYourWayOptIn);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreArrivalInformation)) {
            return false;
        }
        PreArrivalInformation preArrivalInformation = (PreArrivalInformation) other;
        return Intrinsics.areEqual(this.departureInfo, preArrivalInformation.departureInfo) && Intrinsics.areEqual(this.mobilePhoneNumber, preArrivalInformation.mobilePhoneNumber) && Intrinsics.areEqual(this.emailAddress, preArrivalInformation.emailAddress) && Intrinsics.areEqual(this.mobilePush, preArrivalInformation.mobilePush) && Intrinsics.areEqual(this.isServiceYourWayOptIn, preArrivalInformation.isServiceYourWayOptIn);
    }

    @Nullable
    public final PreArrivalDepartureInfo getDepartureInfo() {
        return this.departureInfo;
    }

    @Nullable
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    @Nullable
    public final String getMobilePhoneNumber() {
        return this.mobilePhoneNumber;
    }

    @Nullable
    public final String getMobilePush() {
        return this.mobilePush;
    }

    public int hashCode() {
        PreArrivalDepartureInfo preArrivalDepartureInfo = this.departureInfo;
        int iHashCode = (preArrivalDepartureInfo == null ? 0 : preArrivalDepartureInfo.hashCode()) * 31;
        String str = this.mobilePhoneNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emailAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobilePush;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isServiceYourWayOptIn;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @Nullable
    public final Boolean isServiceYourWayOptIn() {
        return this.isServiceYourWayOptIn;
    }

    @NotNull
    public String toString() {
        return "PreArrivalInformation(departureInfo=" + this.departureInfo + ", mobilePhoneNumber=" + this.mobilePhoneNumber + ", emailAddress=" + this.emailAddress + ", mobilePush=" + this.mobilePush + ", isServiceYourWayOptIn=" + this.isServiceYourWayOptIn + ")";
    }

    public PreArrivalInformation(@Nullable PreArrivalDepartureInfo preArrivalDepartureInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
        this.departureInfo = preArrivalDepartureInfo;
        this.mobilePhoneNumber = str;
        this.emailAddress = str2;
        this.mobilePush = str3;
        this.isServiceYourWayOptIn = bool;
    }

    public /* synthetic */ PreArrivalInformation(PreArrivalDepartureInfo preArrivalDepartureInfo, String str, String str2, String str3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : preArrivalDepartureInfo, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bool);
    }
}
