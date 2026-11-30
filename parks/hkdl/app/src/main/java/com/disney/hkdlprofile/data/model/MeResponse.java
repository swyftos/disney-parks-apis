package com.disney.hkdlprofile.data.model;

import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/disney/hkdlprofile/data/model/MeResponse;", "", "myDisneyFansId", "", "firstName", "lastName", "avatar", "countryOfResidence", "communicationLanguage", "marketingOptIn", "Lcom/disney/hkdlprofile/data/model/MarketingOptIn;", SensitiveDataObfuscator.SharedKeys.EMAIL, "countryCode", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/hkdlprofile/data/model/MarketingOptIn;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMyDisneyFansId", "()Ljava/lang/String;", "getFirstName", "getLastName", "getAvatar", "getCountryOfResidence", "getCommunicationLanguage", "getMarketingOptIn", "()Lcom/disney/hkdlprofile/data/model/MarketingOptIn;", "getEmail", "getCountryCode", "getPhoneNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MeResponse {
    private final String avatar;
    private final String communicationLanguage;
    private final String countryCode;
    private final String countryOfResidence;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final MarketingOptIn marketingOptIn;
    private final String myDisneyFansId;
    private final String phoneNumber;

    public MeResponse(String str, String str2, String str3, String str4, String str5, String str6, MarketingOptIn marketingOptIn, String str7, String str8, String str9) {
        this.myDisneyFansId = str;
        this.firstName = str2;
        this.lastName = str3;
        this.avatar = str4;
        this.countryOfResidence = str5;
        this.communicationLanguage = str6;
        this.marketingOptIn = marketingOptIn;
        this.email = str7;
        this.countryCode = str8;
        this.phoneNumber = str9;
    }

    public static /* synthetic */ MeResponse copy$default(MeResponse meResponse, String str, String str2, String str3, String str4, String str5, String str6, MarketingOptIn marketingOptIn, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = meResponse.myDisneyFansId;
        }
        if ((i & 2) != 0) {
            str2 = meResponse.firstName;
        }
        if ((i & 4) != 0) {
            str3 = meResponse.lastName;
        }
        if ((i & 8) != 0) {
            str4 = meResponse.avatar;
        }
        if ((i & 16) != 0) {
            str5 = meResponse.countryOfResidence;
        }
        if ((i & 32) != 0) {
            str6 = meResponse.communicationLanguage;
        }
        if ((i & 64) != 0) {
            marketingOptIn = meResponse.marketingOptIn;
        }
        if ((i & Barcode.ITF) != 0) {
            str7 = meResponse.email;
        }
        if ((i & 256) != 0) {
            str8 = meResponse.countryCode;
        }
        if ((i & Barcode.UPC_A) != 0) {
            str9 = meResponse.phoneNumber;
        }
        String str10 = str8;
        String str11 = str9;
        MarketingOptIn marketingOptIn2 = marketingOptIn;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        return meResponse.copy(str, str2, str3, str4, str13, str14, marketingOptIn2, str12, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryOfResidence() {
        return this.countryOfResidence;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCommunicationLanguage() {
        return this.communicationLanguage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MarketingOptIn getMarketingOptIn() {
        return this.marketingOptIn;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final MeResponse copy(String myDisneyFansId, String firstName, String lastName, String avatar, String countryOfResidence, String communicationLanguage, MarketingOptIn marketingOptIn, String email, String countryCode, String phoneNumber) {
        return new MeResponse(myDisneyFansId, firstName, lastName, avatar, countryOfResidence, communicationLanguage, marketingOptIn, email, countryCode, phoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeResponse)) {
            return false;
        }
        MeResponse meResponse = (MeResponse) other;
        return Intrinsics.areEqual(this.myDisneyFansId, meResponse.myDisneyFansId) && Intrinsics.areEqual(this.firstName, meResponse.firstName) && Intrinsics.areEqual(this.lastName, meResponse.lastName) && Intrinsics.areEqual(this.avatar, meResponse.avatar) && Intrinsics.areEqual(this.countryOfResidence, meResponse.countryOfResidence) && Intrinsics.areEqual(this.communicationLanguage, meResponse.communicationLanguage) && Intrinsics.areEqual(this.marketingOptIn, meResponse.marketingOptIn) && Intrinsics.areEqual(this.email, meResponse.email) && Intrinsics.areEqual(this.countryCode, meResponse.countryCode) && Intrinsics.areEqual(this.phoneNumber, meResponse.phoneNumber);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getCommunicationLanguage() {
        return this.communicationLanguage;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryOfResidence() {
        return this.countryOfResidence;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final MarketingOptIn getMarketingOptIn() {
        return this.marketingOptIn;
    }

    public final String getMyDisneyFansId() {
        return this.myDisneyFansId;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        String str = this.myDisneyFansId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.avatar;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.countryOfResidence;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.communicationLanguage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        MarketingOptIn marketingOptIn = this.marketingOptIn;
        int iHashCode7 = (iHashCode6 + (marketingOptIn == null ? 0 : marketingOptIn.hashCode())) * 31;
        String str7 = this.email;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.countryCode;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.phoneNumber;
        return iHashCode9 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "MeResponse(myDisneyFansId=" + this.myDisneyFansId + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", avatar=" + this.avatar + ", countryOfResidence=" + this.countryOfResidence + ", communicationLanguage=" + this.communicationLanguage + ", marketingOptIn=" + this.marketingOptIn + ", email=" + this.email + ", countryCode=" + this.countryCode + ", phoneNumber=" + this.phoneNumber + ")";
    }
}
