package com.disney.wdpro.profile_ui.identity.model;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.Address;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010#\u001a\u00020$J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\r2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00068"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "", APIConstants.UrlParams.CITY, "", AnalyticsConstants.ACTION_COUNTRY, "dateCreated", "Ljava/util/Date;", "dateLastModified", APIConstants.UrlParams.LINE1, APIConstants.UrlParams.LINE2, "line3", "postalCode", "preferred", "", "stateProvince", "type", "addressGuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getDateCreated", "()Ljava/util/Date;", "getDateLastModified", "getLine1", "getLine2", "getLine3", "getPostalCode", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStateProvince", "getType", "getAddressGuid", "toAddress", "Lcom/disney/wdpro/service/model/Address;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityAddress {
    private final String addressGuid;
    private final String city;
    private final String country;
    private final Date dateCreated;
    private final Date dateLastModified;
    private final String line1;
    private final String line2;
    private final String line3;
    private final String postalCode;
    private final Boolean preferred;
    private final String stateProvince;
    private final String type;

    public IdentityAddress(String str, String str2, Date date, Date date2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, String str9) {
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

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStateProvince() {
        return this.stateProvince;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAddressGuid() {
        return this.addressGuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLine3() {
        return this.line3;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPreferred() {
        return this.preferred;
    }

    public final IdentityAddress copy(String city, String country, Date dateCreated, Date dateLastModified, String line1, String line2, String line3, String postalCode, Boolean preferred, String stateProvince, String type, String addressGuid) {
        return new IdentityAddress(city, country, dateCreated, dateLastModified, line1, line2, line3, postalCode, preferred, stateProvince, type, addressGuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddress)) {
            return false;
        }
        IdentityAddress identityAddress = (IdentityAddress) other;
        return Intrinsics.areEqual(this.city, identityAddress.city) && Intrinsics.areEqual(this.country, identityAddress.country) && Intrinsics.areEqual(this.dateCreated, identityAddress.dateCreated) && Intrinsics.areEqual(this.dateLastModified, identityAddress.dateLastModified) && Intrinsics.areEqual(this.line1, identityAddress.line1) && Intrinsics.areEqual(this.line2, identityAddress.line2) && Intrinsics.areEqual(this.line3, identityAddress.line3) && Intrinsics.areEqual(this.postalCode, identityAddress.postalCode) && Intrinsics.areEqual(this.preferred, identityAddress.preferred) && Intrinsics.areEqual(this.stateProvince, identityAddress.stateProvince) && Intrinsics.areEqual(this.type, identityAddress.type) && Intrinsics.areEqual(this.addressGuid, identityAddress.addressGuid);
    }

    public final String getAddressGuid() {
        return this.addressGuid;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountry() {
        return this.country;
    }

    public final Date getDateCreated() {
        return this.dateCreated;
    }

    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    public final String getLine1() {
        return this.line1;
    }

    public final String getLine2() {
        return this.line2;
    }

    public final String getLine3() {
        return this.line3;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final Boolean getPreferred() {
        return this.preferred;
    }

    public final String getStateProvince() {
        return this.stateProvince;
    }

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

    public final Address toAddress() {
        return new Address.AddressBuilder().setAddressId(this.addressGuid).setType(this.type).setCountry(this.country).setCity(this.city).setStateOrProvince(this.stateProvince).setPostalCode(this.postalCode).setLine1(this.line1).setLine2(this.line2).setLine3(this.line3).setDateLastModified(this.dateLastModified).build();
    }

    public String toString() {
        return "IdentityAddress(city=" + this.city + ", country=" + this.country + ", dateCreated=" + this.dateCreated + ", dateLastModified=" + this.dateLastModified + ", line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ", postalCode=" + this.postalCode + ", preferred=" + this.preferred + ", stateProvince=" + this.stateProvince + ", type=" + this.type + ", addressGuid=" + this.addressGuid + ")";
    }
}
