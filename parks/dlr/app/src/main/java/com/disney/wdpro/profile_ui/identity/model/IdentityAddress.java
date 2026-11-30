package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Address;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010#\u001a\u00020$J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00068"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "", "city", "", AnalyticsConstants.ACTION_COUNTRY, "dateCreated", "Ljava/util/Date;", "dateLastModified", "line1", "line2", "line3", "postalCode", "preferred", "", "stateProvince", "type", "addressGuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getDateCreated", "()Ljava/util/Date;", "getDateLastModified", "getLine1", "getLine2", "getLine3", "getPostalCode", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStateProvince", "getType", "getAddressGuid", "toAddress", "Lcom/disney/wdpro/service/model/Address;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityAddress {

    @Nullable
    private final String addressGuid;

    @Nullable
    private final String city;

    @Nullable
    private final String country;

    @Nullable
    private final Date dateCreated;

    @Nullable
    private final Date dateLastModified;

    @Nullable
    private final String line1;

    @Nullable
    private final String line2;

    @Nullable
    private final String line3;

    @Nullable
    private final String postalCode;

    @Nullable
    private final Boolean preferred;

    @Nullable
    private final String stateProvince;

    @Nullable
    private final String type;

    public IdentityAddress(@Nullable String str, @Nullable String str2, @Nullable Date date, @Nullable Date date2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.city = str;
        this.country = str2;
        this.dateCreated = date;
        this.dateLastModified = date2;
        this.line1 = str3;
        this.line2 = str4;
        this.line3 = str5;
        this.postalCode = str6;
        this.preferred = bool;
        this.stateProvince = str7;
        this.type = str8;
        this.addressGuid = str9;
    }

    public static /* synthetic */ IdentityAddress copy$default(IdentityAddress identityAddress, String str, String str2, Date date, Date date2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityAddress.city;
        }
        if ((i & 2) != 0) {
            str2 = identityAddress.country;
        }
        if ((i & 4) != 0) {
            date = identityAddress.dateCreated;
        }
        if ((i & 8) != 0) {
            date2 = identityAddress.dateLastModified;
        }
        if ((i & 16) != 0) {
            str3 = identityAddress.line1;
        }
        if ((i & 32) != 0) {
            str4 = identityAddress.line2;
        }
        if ((i & 64) != 0) {
            str5 = identityAddress.line3;
        }
        if ((i & 128) != 0) {
            str6 = identityAddress.postalCode;
        }
        if ((i & 256) != 0) {
            bool = identityAddress.preferred;
        }
        if ((i & 512) != 0) {
            str7 = identityAddress.stateProvince;
        }
        if ((i & 1024) != 0) {
            str8 = identityAddress.type;
        }
        if ((i & 2048) != 0) {
            str9 = identityAddress.addressGuid;
        }
        String str10 = str8;
        String str11 = str9;
        Boolean bool2 = bool;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        String str15 = str3;
        String str16 = str4;
        return identityAddress.copy(str, str2, date, date2, str15, str16, str13, str14, bool2, str12, str10, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStateProvince() {
        return this.stateProvince;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAddressGuid() {
        return this.addressGuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLine3() {
        return this.line3;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPreferred() {
        return this.preferred;
    }

    @NotNull
    public final IdentityAddress copy(@Nullable String city, @Nullable String country, @Nullable Date dateCreated, @Nullable Date dateLastModified, @Nullable String line1, @Nullable String line2, @Nullable String line3, @Nullable String postalCode, @Nullable Boolean preferred, @Nullable String stateProvince, @Nullable String type, @Nullable String addressGuid) {
        return new IdentityAddress(city, country, dateCreated, dateLastModified, line1, line2, line3, postalCode, preferred, stateProvince, type, addressGuid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddress)) {
            return false;
        }
        IdentityAddress identityAddress = (IdentityAddress) other;
        return Intrinsics.areEqual(this.city, identityAddress.city) && Intrinsics.areEqual(this.country, identityAddress.country) && Intrinsics.areEqual(this.dateCreated, identityAddress.dateCreated) && Intrinsics.areEqual(this.dateLastModified, identityAddress.dateLastModified) && Intrinsics.areEqual(this.line1, identityAddress.line1) && Intrinsics.areEqual(this.line2, identityAddress.line2) && Intrinsics.areEqual(this.line3, identityAddress.line3) && Intrinsics.areEqual(this.postalCode, identityAddress.postalCode) && Intrinsics.areEqual(this.preferred, identityAddress.preferred) && Intrinsics.areEqual(this.stateProvince, identityAddress.stateProvince) && Intrinsics.areEqual(this.type, identityAddress.type) && Intrinsics.areEqual(this.addressGuid, identityAddress.addressGuid);
    }

    @Nullable
    public final String getAddressGuid() {
        return this.addressGuid;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    @Nullable
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    @Nullable
    public final String getLine1() {
        return this.line1;
    }

    @Nullable
    public final String getLine2() {
        return this.line2;
    }

    @Nullable
    public final String getLine3() {
        return this.line3;
    }

    @Nullable
    public final String getPostalCode() {
        return this.postalCode;
    }

    @Nullable
    public final Boolean getPreferred() {
        return this.preferred;
    }

    @Nullable
    public final String getStateProvince() {
        return this.stateProvince;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.country;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Date date = this.dateCreated;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.dateLastModified;
        int iHashCode4 = (iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31;
        String str3 = this.line1;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.line2;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.line3;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.postalCode;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.preferred;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str7 = this.stateProvince;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.type;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.addressGuid;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public final Address toAddress() {
        return new Address.AddressBuilder().setAddressId(this.addressGuid).setType(this.type).setCountry(this.country).setCity(this.city).setStateOrProvince(this.stateProvince).setPostalCode(this.postalCode).setLine1(this.line1).setLine2(this.line2).setLine3(this.line3).setDateLastModified(this.dateLastModified).build();
    }

    @NotNull
    public String toString() {
        return "IdentityAddress(city=" + this.city + ", country=" + this.country + ", dateCreated=" + this.dateCreated + ", dateLastModified=" + this.dateLastModified + ", line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ", postalCode=" + this.postalCode + ", preferred=" + this.preferred + ", stateProvince=" + this.stateProvince + ", type=" + this.type + ", addressGuid=" + this.addressGuid + ")";
    }
}
