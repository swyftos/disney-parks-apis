package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÛ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jß\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006C"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/UserProfileWithoutRealNameInfo;", "", Constant.LOGIN_ACTIVITY_NUMBER, "", "address", "gender", "name", "nation", "ageGroup", "birthday", "firstName", "lastName", "authority", FacialPassConstants.KEY_REQUEST_COUNTRY_CODE, "dateOfExpiry", "dateOfIssue", "machineData1", "machineData2", "nationality", "placeOfBirth", "placeOfIssue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNumber", "()Ljava/lang/String;", "getAddress", "getGender", "getName", "getNation", "getAgeGroup", "getBirthday", "getFirstName", "getLastName", "getAuthority", "getCountryCode", "getDateOfExpiry", "getDateOfIssue", "getMachineData1", "getMachineData2", "getNationality", "getPlaceOfBirth", "getPlaceOfIssue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserProfileWithoutRealNameInfo {
    private final String address;
    private final String ageGroup;
    private final String authority;
    private final String birthday;
    private final String countryCode;
    private final String dateOfExpiry;
    private final String dateOfIssue;
    private final String firstName;
    private final String gender;
    private final String lastName;
    private final String machineData1;
    private final String machineData2;
    private final String name;
    private final String nation;
    private final String nationality;
    private final String number;
    private final String placeOfBirth;
    private final String placeOfIssue;

    public UserProfileWithoutRealNameInfo(String number, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.number = number;
        this.address = str;
        this.gender = str2;
        this.name = str3;
        this.nation = str4;
        this.ageGroup = str5;
        this.birthday = str6;
        this.firstName = str7;
        this.lastName = str8;
        this.authority = str9;
        this.countryCode = str10;
        this.dateOfExpiry = str11;
        this.dateOfIssue = str12;
        this.machineData1 = str13;
        this.machineData2 = str14;
        this.nationality = str15;
        this.placeOfBirth = str16;
        this.placeOfIssue = str17;
    }

    public /* synthetic */ UserProfileWithoutRealNameInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? null : str12, (i & 4096) != 0 ? null : str13, (i & 8192) != 0 ? null : str14, (i & 16384) != 0 ? null : str15, (i & 32768) != 0 ? null : str16, (i & 65536) != 0 ? null : str17, (i & 131072) != 0 ? null : str18);
    }

    public static /* synthetic */ UserProfileWithoutRealNameInfo copy$default(UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i, Object obj) {
        String str19;
        String str20;
        String str21 = (i & 1) != 0 ? userProfileWithoutRealNameInfo.number : str;
        String str22 = (i & 2) != 0 ? userProfileWithoutRealNameInfo.address : str2;
        String str23 = (i & 4) != 0 ? userProfileWithoutRealNameInfo.gender : str3;
        String str24 = (i & 8) != 0 ? userProfileWithoutRealNameInfo.name : str4;
        String str25 = (i & 16) != 0 ? userProfileWithoutRealNameInfo.nation : str5;
        String str26 = (i & 32) != 0 ? userProfileWithoutRealNameInfo.ageGroup : str6;
        String str27 = (i & 64) != 0 ? userProfileWithoutRealNameInfo.birthday : str7;
        String str28 = (i & 128) != 0 ? userProfileWithoutRealNameInfo.firstName : str8;
        String str29 = (i & 256) != 0 ? userProfileWithoutRealNameInfo.lastName : str9;
        String str30 = (i & 512) != 0 ? userProfileWithoutRealNameInfo.authority : str10;
        String str31 = (i & 1024) != 0 ? userProfileWithoutRealNameInfo.countryCode : str11;
        String str32 = (i & 2048) != 0 ? userProfileWithoutRealNameInfo.dateOfExpiry : str12;
        String str33 = (i & 4096) != 0 ? userProfileWithoutRealNameInfo.dateOfIssue : str13;
        String str34 = (i & 8192) != 0 ? userProfileWithoutRealNameInfo.machineData1 : str14;
        String str35 = str21;
        String str36 = (i & 16384) != 0 ? userProfileWithoutRealNameInfo.machineData2 : str15;
        String str37 = (i & 32768) != 0 ? userProfileWithoutRealNameInfo.nationality : str16;
        String str38 = (i & 65536) != 0 ? userProfileWithoutRealNameInfo.placeOfBirth : str17;
        if ((i & 131072) != 0) {
            str20 = str38;
            str19 = userProfileWithoutRealNameInfo.placeOfIssue;
        } else {
            str19 = str18;
            str20 = str38;
        }
        return userProfileWithoutRealNameInfo.copy(str35, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str36, str37, str20, str19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAuthority() {
        return this.authority;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDateOfExpiry() {
        return this.dateOfExpiry;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDateOfIssue() {
        return this.dateOfIssue;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getMachineData1() {
        return this.machineData1;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMachineData2() {
        return this.machineData2;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNationality() {
        return this.nationality;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPlaceOfBirth() {
        return this.placeOfBirth;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPlaceOfIssue() {
        return this.placeOfIssue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNation() {
        return this.nation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final UserProfileWithoutRealNameInfo copy(String number, String address, String gender, String name, String nation, String ageGroup, String birthday, String firstName, String lastName, String authority, String countryCode, String dateOfExpiry, String dateOfIssue, String machineData1, String machineData2, String nationality, String placeOfBirth, String placeOfIssue) {
        Intrinsics.checkNotNullParameter(number, "number");
        return new UserProfileWithoutRealNameInfo(number, address, gender, name, nation, ageGroup, birthday, firstName, lastName, authority, countryCode, dateOfExpiry, dateOfIssue, machineData1, machineData2, nationality, placeOfBirth, placeOfIssue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserProfileWithoutRealNameInfo)) {
            return false;
        }
        UserProfileWithoutRealNameInfo userProfileWithoutRealNameInfo = (UserProfileWithoutRealNameInfo) other;
        return Intrinsics.areEqual(this.number, userProfileWithoutRealNameInfo.number) && Intrinsics.areEqual(this.address, userProfileWithoutRealNameInfo.address) && Intrinsics.areEqual(this.gender, userProfileWithoutRealNameInfo.gender) && Intrinsics.areEqual(this.name, userProfileWithoutRealNameInfo.name) && Intrinsics.areEqual(this.nation, userProfileWithoutRealNameInfo.nation) && Intrinsics.areEqual(this.ageGroup, userProfileWithoutRealNameInfo.ageGroup) && Intrinsics.areEqual(this.birthday, userProfileWithoutRealNameInfo.birthday) && Intrinsics.areEqual(this.firstName, userProfileWithoutRealNameInfo.firstName) && Intrinsics.areEqual(this.lastName, userProfileWithoutRealNameInfo.lastName) && Intrinsics.areEqual(this.authority, userProfileWithoutRealNameInfo.authority) && Intrinsics.areEqual(this.countryCode, userProfileWithoutRealNameInfo.countryCode) && Intrinsics.areEqual(this.dateOfExpiry, userProfileWithoutRealNameInfo.dateOfExpiry) && Intrinsics.areEqual(this.dateOfIssue, userProfileWithoutRealNameInfo.dateOfIssue) && Intrinsics.areEqual(this.machineData1, userProfileWithoutRealNameInfo.machineData1) && Intrinsics.areEqual(this.machineData2, userProfileWithoutRealNameInfo.machineData2) && Intrinsics.areEqual(this.nationality, userProfileWithoutRealNameInfo.nationality) && Intrinsics.areEqual(this.placeOfBirth, userProfileWithoutRealNameInfo.placeOfBirth) && Intrinsics.areEqual(this.placeOfIssue, userProfileWithoutRealNameInfo.placeOfIssue);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final String getAuthority() {
        return this.authority;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getDateOfExpiry() {
        return this.dateOfExpiry;
    }

    public final String getDateOfIssue() {
        return this.dateOfIssue;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getMachineData1() {
        return this.machineData1;
    }

    public final String getMachineData2() {
        return this.machineData2;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNation() {
        return this.nation;
    }

    public final String getNationality() {
        return this.nationality;
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getPlaceOfBirth() {
        return this.placeOfBirth;
    }

    public final String getPlaceOfIssue() {
        return this.placeOfIssue;
    }

    public int hashCode() {
        int iHashCode = this.number.hashCode() * 31;
        String str = this.address;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.gender;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nation;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ageGroup;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.birthday;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.firstName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lastName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.authority;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.countryCode;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.dateOfExpiry;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.dateOfIssue;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.machineData1;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.machineData2;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.nationality;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.placeOfBirth;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.placeOfIssue;
        return iHashCode17 + (str17 != null ? str17.hashCode() : 0);
    }

    public String toString() {
        return "UserProfileWithoutRealNameInfo(number=" + this.number + ", address=" + this.address + ", gender=" + this.gender + ", name=" + this.name + ", nation=" + this.nation + ", ageGroup=" + this.ageGroup + ", birthday=" + this.birthday + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", authority=" + this.authority + ", countryCode=" + this.countryCode + ", dateOfExpiry=" + this.dateOfExpiry + ", dateOfIssue=" + this.dateOfIssue + ", machineData1=" + this.machineData1 + ", machineData2=" + this.machineData2 + ", nationality=" + this.nationality + ", placeOfBirth=" + this.placeOfBirth + ", placeOfIssue=" + this.placeOfIssue + ")";
    }
}
