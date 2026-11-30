package com.disney.id.android.core.guest;

import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010#\u001a\u00020\u0000H\u0000¢\u0006\u0002\b$J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u009e\u0001\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00067"}, d2 = {"Lcom/disney/id/android/core/guest/Address;", "", "addressGuid", "", UXProxyConstants.FlowControl.TYPE_KEY, "line1", "line2", "line3", "city", "stateProvince", "postalCode", "country", "preferred", "", "dateCreated", "Ljava/util/Date;", "dateLastModified", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getAddressGuid", "()Ljava/lang/String;", "getType", "getLine1", "getLine2", "getLine3", "getCity", "getStateProvince", "getPostalCode", "getCountry", "getPreferred", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDateCreated", "()Ljava/util/Date;", "getDateLastModified", "copy", "copy$IdentitySDK_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/id/android/core/guest/Address;", "equals", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Address {
    public static final int $stable = 8;

    @SerializedName("addressGuid")
    private final String addressGuid;

    @SerializedName("city")
    private final String city;

    @SerializedName("country")
    private final String country;

    @SerializedName("dateCreated")
    private final Date dateCreated;

    @SerializedName("dateLastModified")
    private final Date dateLastModified;

    @SerializedName("line1")
    private final String line1;

    @SerializedName("line2")
    private final String line2;

    @SerializedName("line3")
    private final String line3;

    @SerializedName("postalCode")
    private final String postalCode;

    @SerializedName("preferred")
    private final Boolean preferred;

    @SerializedName("stateProvince")
    private final String stateProvince;

    @SerializedName(UXProxyConstants.FlowControl.TYPE_KEY)
    private final String type;

    public Address(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Date date, Date date2) {
        this.addressGuid = str;
        this.type = str2;
        this.line1 = str3;
        this.line2 = str4;
        this.line3 = str5;
        this.city = str6;
        this.stateProvince = str7;
        this.postalCode = str8;
        this.country = str9;
        this.preferred = bool;
        this.dateCreated = date;
        this.dateLastModified = date2;
    }

    public static /* synthetic */ Address copy$default(Address address, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = address.addressGuid;
        }
        if ((i & 2) != 0) {
            str2 = address.type;
        }
        if ((i & 4) != 0) {
            str3 = address.line1;
        }
        if ((i & 8) != 0) {
            str4 = address.line2;
        }
        if ((i & 16) != 0) {
            str5 = address.line3;
        }
        if ((i & 32) != 0) {
            str6 = address.city;
        }
        if ((i & 64) != 0) {
            str7 = address.stateProvince;
        }
        if ((i & Barcode.ITF) != 0) {
            str8 = address.postalCode;
        }
        if ((i & 256) != 0) {
            str9 = address.country;
        }
        if ((i & Barcode.UPC_A) != 0) {
            bool = address.preferred;
        }
        if ((i & Barcode.UPC_E) != 0) {
            date = address.dateCreated;
        }
        if ((i & Barcode.PDF417) != 0) {
            date2 = address.dateLastModified;
        }
        Date date3 = date;
        Date date4 = date2;
        String str10 = str9;
        Boolean bool2 = bool;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        return address.copy(str, str2, str3, str4, str13, str14, str11, str12, str10, bool2, date3, date4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressGuid() {
        return this.addressGuid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getPreferred() {
        return this.preferred;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Date getDateCreated() {
        return this.dateCreated;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Date getDateLastModified() {
        return this.dateLastModified;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLine3() {
        return this.line3;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStateProvince() {
        return this.stateProvince;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    public final Address copy(String addressGuid, String type, String line1, String line2, String line3, String city, String stateProvince, String postalCode, String country, Boolean preferred, Date dateCreated, Date dateLastModified) {
        return new Address(addressGuid, type, line1, line2, line3, city, stateProvince, postalCode, country, preferred, dateCreated, dateLastModified);
    }

    public final Address copy$IdentitySDK_release() {
        String str = this.addressGuid;
        String str2 = this.type;
        String str3 = this.line1;
        String str4 = this.line2;
        String str5 = this.line3;
        String str6 = this.city;
        String str7 = this.stateProvince;
        String str8 = this.postalCode;
        String str9 = this.country;
        Boolean bool = this.preferred;
        Date date = this.dateCreated;
        Date date2 = (Date) (date != null ? date.clone() : null);
        Date date3 = this.dateLastModified;
        return new Address(str, str2, str3, str4, str5, str6, str7, str8, str9, bool, date2, (Date) (date3 != null ? date3.clone() : null));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return Intrinsics.areEqual(this.addressGuid, address.addressGuid) && Intrinsics.areEqual(this.type, address.type) && Intrinsics.areEqual(this.line1, address.line1) && Intrinsics.areEqual(this.line2, address.line2) && Intrinsics.areEqual(this.line3, address.line3) && Intrinsics.areEqual(this.city, address.city) && Intrinsics.areEqual(this.stateProvince, address.stateProvince) && Intrinsics.areEqual(this.postalCode, address.postalCode) && Intrinsics.areEqual(this.country, address.country) && Intrinsics.areEqual(this.preferred, address.preferred) && Intrinsics.areEqual(this.dateCreated, address.dateCreated) && Intrinsics.areEqual(this.dateLastModified, address.dateLastModified);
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
        String str = this.addressGuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.line1;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.line2;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.line3;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.city;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.stateProvince;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.postalCode;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.country;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.preferred;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Date date = this.dateCreated;
        int iHashCode11 = (iHashCode10 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.dateLastModified;
        return iHashCode11 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "Address(addressGuid=" + this.addressGuid + ", type=" + this.type + ", line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ", city=" + this.city + ", stateProvince=" + this.stateProvince + ", postalCode=" + this.postalCode + ", country=" + this.country + ", preferred=" + this.preferred + ", dateCreated=" + this.dateCreated + ", dateLastModified=" + this.dateLastModified + ")";
    }
}
