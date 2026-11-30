package com.disney.wdpro.park.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\bP\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b \u0010!J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u00104J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010U\u001a\u00020\tHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010)JÐ\u0002\u0010]\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010^J\u0013\u0010_\u001a\u00020\t2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020\u0013HÖ\u0001J\t\u0010b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010#R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010#R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010#R\u0016\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010#R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010#R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010#R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b?\u0010)R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b@\u0010)R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010#R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010*\u001a\u0004\b\u001f\u0010)¨\u0006c"}, d2 = {"Lcom/disney/wdpro/park/model/Profile;", "", "ageBand", "", "characterVal", "communicationPreference", "email", "firstName", "hasFirstName", "", "hasLastName", "lastLoginTimestamp", "lastName", "loginTimestamp", "mobile", "mobileAreaNum", "mobileCountryISO2", "province", "psnPass", "", "registrationDate", "residenceCountryISO2", "userWaltDisneyOptIn", "userDisneyOptIn", "userDisneyRecommendOptIn", "status", "swid", "swidType", "touStatus", "verifyStatus", "dateOfBirth", "isMember", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAgeBand", "()Ljava/lang/String;", "getCharacterVal", "getCommunicationPreference", "getEmail", "getFirstName", "getHasFirstName", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasLastName", "getLastLoginTimestamp", "getLastName", "getLoginTimestamp", "getMobile", "getMobileAreaNum", "getMobileCountryISO2", "getProvince", "getPsnPass", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRegistrationDate", "getResidenceCountryISO2", "getUserWaltDisneyOptIn", "getUserDisneyOptIn", "getUserDisneyRecommendOptIn", "()Z", "getStatus", "getSwid", "getSwidType", "getTouStatus", "getVerifyStatus", "getDateOfBirth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/disney/wdpro/park/model/Profile;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Profile {
    private final String ageBand;
    private final String characterVal;
    private final String communicationPreference;
    private final String dateOfBirth;
    private final String email;
    private final String firstName;
    private final Boolean hasFirstName;
    private final Boolean hasLastName;
    private final Boolean isMember;
    private final String lastLoginTimestamp;
    private final String lastName;
    private final String loginTimestamp;
    private final String mobile;
    private final String mobileAreaNum;
    private final String mobileCountryISO2;
    private final String province;
    private final Integer psnPass;
    private final String registrationDate;
    private final String residenceCountryISO2;
    private final String status;
    private final String swid;
    private final String swidType;
    private final Boolean touStatus;

    @SerializedName("shdrMktOptIn")
    private final String userDisneyOptIn;

    @SerializedName("personalizedRecoOptIn")
    private final boolean userDisneyRecommendOptIn;

    @SerializedName("shdrMktFamilyOptIn")
    private final String userWaltDisneyOptIn;
    private final Boolean verifyStatus;

    public Profile(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num, String str13, String str14, String str15, String str16, boolean z, String str17, String str18, String str19, Boolean bool3, Boolean bool4, String str20, Boolean bool5) {
        this.ageBand = str;
        this.characterVal = str2;
        this.communicationPreference = str3;
        this.email = str4;
        this.firstName = str5;
        this.hasFirstName = bool;
        this.hasLastName = bool2;
        this.lastLoginTimestamp = str6;
        this.lastName = str7;
        this.loginTimestamp = str8;
        this.mobile = str9;
        this.mobileAreaNum = str10;
        this.mobileCountryISO2 = str11;
        this.province = str12;
        this.psnPass = num;
        this.registrationDate = str13;
        this.residenceCountryISO2 = str14;
        this.userWaltDisneyOptIn = str15;
        this.userDisneyOptIn = str16;
        this.userDisneyRecommendOptIn = z;
        this.status = str17;
        this.swid = str18;
        this.swidType = str19;
        this.touStatus = bool3;
        this.verifyStatus = bool4;
        this.dateOfBirth = str20;
        this.isMember = bool5;
    }

    public static /* synthetic */ Profile copy$default(Profile profile, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num, String str13, String str14, String str15, String str16, boolean z, String str17, String str18, String str19, Boolean bool3, Boolean bool4, String str20, Boolean bool5, int i, Object obj) {
        Boolean bool6;
        String str21;
        String str22 = (i & 1) != 0 ? profile.ageBand : str;
        String str23 = (i & 2) != 0 ? profile.characterVal : str2;
        String str24 = (i & 4) != 0 ? profile.communicationPreference : str3;
        String str25 = (i & 8) != 0 ? profile.email : str4;
        String str26 = (i & 16) != 0 ? profile.firstName : str5;
        Boolean bool7 = (i & 32) != 0 ? profile.hasFirstName : bool;
        Boolean bool8 = (i & 64) != 0 ? profile.hasLastName : bool2;
        String str27 = (i & 128) != 0 ? profile.lastLoginTimestamp : str6;
        String str28 = (i & 256) != 0 ? profile.lastName : str7;
        String str29 = (i & 512) != 0 ? profile.loginTimestamp : str8;
        String str30 = (i & 1024) != 0 ? profile.mobile : str9;
        String str31 = (i & 2048) != 0 ? profile.mobileAreaNum : str10;
        String str32 = (i & 4096) != 0 ? profile.mobileCountryISO2 : str11;
        String str33 = (i & 8192) != 0 ? profile.province : str12;
        String str34 = str22;
        Integer num2 = (i & 16384) != 0 ? profile.psnPass : num;
        String str35 = (i & 32768) != 0 ? profile.registrationDate : str13;
        String str36 = (i & 65536) != 0 ? profile.residenceCountryISO2 : str14;
        String str37 = (i & 131072) != 0 ? profile.userWaltDisneyOptIn : str15;
        String str38 = (i & 262144) != 0 ? profile.userDisneyOptIn : str16;
        boolean z2 = (i & PKIFailureInfo.signerNotTrusted) != 0 ? profile.userDisneyRecommendOptIn : z;
        String str39 = (i & 1048576) != 0 ? profile.status : str17;
        String str40 = (i & 2097152) != 0 ? profile.swid : str18;
        String str41 = (i & 4194304) != 0 ? profile.swidType : str19;
        Boolean bool9 = (i & 8388608) != 0 ? profile.touStatus : bool3;
        Boolean bool10 = (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? profile.verifyStatus : bool4;
        String str42 = (i & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0 ? profile.dateOfBirth : str20;
        if ((i & 67108864) != 0) {
            str21 = str42;
            bool6 = profile.isMember;
        } else {
            bool6 = bool5;
            str21 = str42;
        }
        return profile.copy(str34, str23, str24, str25, str26, bool7, bool8, str27, str28, str29, str30, str31, str32, str33, num2, str35, str36, str37, str38, z2, str39, str40, str41, bool9, bool10, str21, bool6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAgeBand() {
        return this.ageBand;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLoginTimestamp() {
        return this.loginTimestamp;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMobileAreaNum() {
        return this.mobileAreaNum;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMobileCountryISO2() {
        return this.mobileCountryISO2;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getPsnPass() {
        return this.psnPass;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getResidenceCountryISO2() {
        return this.residenceCountryISO2;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getUserWaltDisneyOptIn() {
        return this.userWaltDisneyOptIn;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getUserDisneyOptIn() {
        return this.userDisneyOptIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCharacterVal() {
        return this.characterVal;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getUserDisneyRecommendOptIn() {
        return this.userDisneyRecommendOptIn;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getSwidType() {
        return this.swidType;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getTouStatus() {
        return this.touStatus;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getVerifyStatus() {
        return this.verifyStatus;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getIsMember() {
        return this.isMember;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCommunicationPreference() {
        return this.communicationPreference;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getHasFirstName() {
        return this.hasFirstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getHasLastName() {
        return this.hasLastName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLastLoginTimestamp() {
        return this.lastLoginTimestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final Profile copy(String ageBand, String characterVal, String communicationPreference, String email, String firstName, Boolean hasFirstName, Boolean hasLastName, String lastLoginTimestamp, String lastName, String loginTimestamp, String mobile, String mobileAreaNum, String mobileCountryISO2, String province, Integer psnPass, String registrationDate, String residenceCountryISO2, String userWaltDisneyOptIn, String userDisneyOptIn, boolean userDisneyRecommendOptIn, String status, String swid, String swidType, Boolean touStatus, Boolean verifyStatus, String dateOfBirth, Boolean isMember) {
        return new Profile(ageBand, characterVal, communicationPreference, email, firstName, hasFirstName, hasLastName, lastLoginTimestamp, lastName, loginTimestamp, mobile, mobileAreaNum, mobileCountryISO2, province, psnPass, registrationDate, residenceCountryISO2, userWaltDisneyOptIn, userDisneyOptIn, userDisneyRecommendOptIn, status, swid, swidType, touStatus, verifyStatus, dateOfBirth, isMember);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) other;
        return Intrinsics.areEqual(this.ageBand, profile.ageBand) && Intrinsics.areEqual(this.characterVal, profile.characterVal) && Intrinsics.areEqual(this.communicationPreference, profile.communicationPreference) && Intrinsics.areEqual(this.email, profile.email) && Intrinsics.areEqual(this.firstName, profile.firstName) && Intrinsics.areEqual(this.hasFirstName, profile.hasFirstName) && Intrinsics.areEqual(this.hasLastName, profile.hasLastName) && Intrinsics.areEqual(this.lastLoginTimestamp, profile.lastLoginTimestamp) && Intrinsics.areEqual(this.lastName, profile.lastName) && Intrinsics.areEqual(this.loginTimestamp, profile.loginTimestamp) && Intrinsics.areEqual(this.mobile, profile.mobile) && Intrinsics.areEqual(this.mobileAreaNum, profile.mobileAreaNum) && Intrinsics.areEqual(this.mobileCountryISO2, profile.mobileCountryISO2) && Intrinsics.areEqual(this.province, profile.province) && Intrinsics.areEqual(this.psnPass, profile.psnPass) && Intrinsics.areEqual(this.registrationDate, profile.registrationDate) && Intrinsics.areEqual(this.residenceCountryISO2, profile.residenceCountryISO2) && Intrinsics.areEqual(this.userWaltDisneyOptIn, profile.userWaltDisneyOptIn) && Intrinsics.areEqual(this.userDisneyOptIn, profile.userDisneyOptIn) && this.userDisneyRecommendOptIn == profile.userDisneyRecommendOptIn && Intrinsics.areEqual(this.status, profile.status) && Intrinsics.areEqual(this.swid, profile.swid) && Intrinsics.areEqual(this.swidType, profile.swidType) && Intrinsics.areEqual(this.touStatus, profile.touStatus) && Intrinsics.areEqual(this.verifyStatus, profile.verifyStatus) && Intrinsics.areEqual(this.dateOfBirth, profile.dateOfBirth) && Intrinsics.areEqual(this.isMember, profile.isMember);
    }

    public final String getAgeBand() {
        return this.ageBand;
    }

    public final String getCharacterVal() {
        return this.characterVal;
    }

    public final String getCommunicationPreference() {
        return this.communicationPreference;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final Boolean getHasFirstName() {
        return this.hasFirstName;
    }

    public final Boolean getHasLastName() {
        return this.hasLastName;
    }

    public final String getLastLoginTimestamp() {
        return this.lastLoginTimestamp;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getLoginTimestamp() {
        return this.loginTimestamp;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getMobileAreaNum() {
        return this.mobileAreaNum;
    }

    public final String getMobileCountryISO2() {
        return this.mobileCountryISO2;
    }

    public final String getProvince() {
        return this.province;
    }

    public final Integer getPsnPass() {
        return this.psnPass;
    }

    public final String getRegistrationDate() {
        return this.registrationDate;
    }

    public final String getResidenceCountryISO2() {
        return this.residenceCountryISO2;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getSwidType() {
        return this.swidType;
    }

    public final Boolean getTouStatus() {
        return this.touStatus;
    }

    public final String getUserDisneyOptIn() {
        return this.userDisneyOptIn;
    }

    public final boolean getUserDisneyRecommendOptIn() {
        return this.userDisneyRecommendOptIn;
    }

    public final String getUserWaltDisneyOptIn() {
        return this.userWaltDisneyOptIn;
    }

    public final Boolean getVerifyStatus() {
        return this.verifyStatus;
    }

    public int hashCode() {
        String str = this.ageBand;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.characterVal;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.communicationPreference;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.firstName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.hasFirstName;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasLastName;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.lastLoginTimestamp;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lastName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.loginTimestamp;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mobile;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mobileAreaNum;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.mobileCountryISO2;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.province;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Integer num = this.psnPass;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        String str13 = this.registrationDate;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.residenceCountryISO2;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.userWaltDisneyOptIn;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.userDisneyOptIn;
        int iHashCode19 = (((iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.userDisneyRecommendOptIn)) * 31;
        String str17 = this.status;
        int iHashCode20 = (iHashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.swid;
        int iHashCode21 = (iHashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.swidType;
        int iHashCode22 = (iHashCode21 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool3 = this.touStatus;
        int iHashCode23 = (iHashCode22 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.verifyStatus;
        int iHashCode24 = (iHashCode23 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str20 = this.dateOfBirth;
        int iHashCode25 = (iHashCode24 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Boolean bool5 = this.isMember;
        return iHashCode25 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public final Boolean isMember() {
        return this.isMember;
    }

    public String toString() {
        return "Profile(ageBand=" + this.ageBand + ", characterVal=" + this.characterVal + ", communicationPreference=" + this.communicationPreference + ", email=" + this.email + ", firstName=" + this.firstName + ", hasFirstName=" + this.hasFirstName + ", hasLastName=" + this.hasLastName + ", lastLoginTimestamp=" + this.lastLoginTimestamp + ", lastName=" + this.lastName + ", loginTimestamp=" + this.loginTimestamp + ", mobile=" + this.mobile + ", mobileAreaNum=" + this.mobileAreaNum + ", mobileCountryISO2=" + this.mobileCountryISO2 + ", province=" + this.province + ", psnPass=" + this.psnPass + ", registrationDate=" + this.registrationDate + ", residenceCountryISO2=" + this.residenceCountryISO2 + ", userWaltDisneyOptIn=" + this.userWaltDisneyOptIn + ", userDisneyOptIn=" + this.userDisneyOptIn + ", userDisneyRecommendOptIn=" + this.userDisneyRecommendOptIn + ", status=" + this.status + ", swid=" + this.swid + ", swidType=" + this.swidType + ", touStatus=" + this.touStatus + ", verifyStatus=" + this.verifyStatus + ", dateOfBirth=" + this.dateOfBirth + ", isMember=" + this.isMember + ")";
    }
}
