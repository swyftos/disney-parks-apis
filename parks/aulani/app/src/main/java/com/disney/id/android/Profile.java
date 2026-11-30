package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 k2\u00020\u0001:\u0001kB³\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001e\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010%J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010S\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010U\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010W\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eHÆ\u0003J\u0011\u0010X\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001eHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010[\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\r\u0010c\u001a\u00020\u0000H\u0000¢\u0006\u0002\bdJö\u0002\u0010c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0002\u0010eJ\u0013\u0010f\u001a\u00020\u00142\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020iHÖ\u0001J\t\u0010j\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b-\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b1\u0010+R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010)R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0015\u0010$\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b$\u0010+R\u0015\u0010#\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b#\u0010+R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010)R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b6\u0010+R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010)R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010,\u001a\u0004\b9\u0010+R\u0019\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010'R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010)R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010)R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010)R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010)¨\u0006l"}, d2 = {"Lcom/disney/id/android/Profile;", "", "swid", "", "referenceId", "testProfileFlag", "username", "prefix", "firstName", "middleName", "lastName", "suffix", "languagePreference", "region", "email", "parentEmail", "dateOfBirth", "gender", "ageBand", "ageBandAssumed", "", "countryCodeDetected", "emailVerified", "parentEmailVerified", "registrationDate", "Ljava/util/Date;", "linkedAccountsAvailable", "complete", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, Profile.ADDRESSES, "", "Lcom/disney/id/android/Address;", Profile.PHONES, "Lcom/disney/id/android/Phone;", "pronunciationName", "isShareable", "isAdultVerified", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAddresses", "()Ljava/util/List;", "getAgeBand", "()Ljava/lang/String;", "getAgeBandAssumed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getComplete", "getCountryCodeDetected", "getDateOfBirth", "getEmail", "getEmailVerified", "getFirstName", "getGender", "getLanguagePreference", "getLastName", "getLinkedAccountsAvailable", "getMiddleName", "getParentEmail", "getParentEmailVerified", "getPhones", "getPrefix", "getPronunciationName", "getReferenceId", "getRegion", "getRegistrationDate", "()Ljava/util/Date;", "getStatus", "getSuffix", "getSwid", "getTestProfileFlag", "getUsername", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "copy$OneID_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/id/android/Profile;", "equals", "other", "hashCode", "", "toString", "Companion", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class Profile {
    public static final String ADDRESSES = "addresses";
    public static final String PHONES = "phones";
    public static final String SWID = "swid";
    private final List<Address> addresses;
    private final String ageBand;
    private final Boolean ageBandAssumed;
    private final Boolean complete;
    private final String countryCodeDetected;
    private final String dateOfBirth;
    private final String email;
    private final Boolean emailVerified;
    private final String firstName;
    private final String gender;
    private final Boolean isAdultVerified;
    private final Boolean isShareable;
    private final String languagePreference;
    private final String lastName;
    private final Boolean linkedAccountsAvailable;
    private final String middleName;
    private final String parentEmail;
    private final Boolean parentEmailVerified;
    private final List<Phone> phones;
    private final String prefix;
    private final String pronunciationName;
    private final String referenceId;
    private final String region;
    private final Date registrationDate;
    private final String status;
    private final String suffix;
    private final String swid;
    private final String testProfileFlag;
    private final String username;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Profile copy$default(Profile profile, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, String str17, Boolean bool2, Boolean bool3, Date date, Boolean bool4, Boolean bool5, String str18, List list, List list2, String str19, Boolean bool6, Boolean bool7, int i, Object obj) {
        Boolean bool8;
        Boolean bool9;
        String str20 = (i & 1) != 0 ? profile.swid : str;
        String str21 = (i & 2) != 0 ? profile.referenceId : str2;
        String str22 = (i & 4) != 0 ? profile.testProfileFlag : str3;
        String str23 = (i & 8) != 0 ? profile.username : str4;
        String str24 = (i & 16) != 0 ? profile.prefix : str5;
        String str25 = (i & 32) != 0 ? profile.firstName : str6;
        String str26 = (i & 64) != 0 ? profile.middleName : str7;
        String str27 = (i & 128) != 0 ? profile.lastName : str8;
        String str28 = (i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0 ? profile.suffix : str9;
        String str29 = (i & 512) != 0 ? profile.languagePreference : str10;
        String str30 = (i & 1024) != 0 ? profile.region : str11;
        String str31 = (i & 2048) != 0 ? profile.email : str12;
        String str32 = (i & 4096) != 0 ? profile.parentEmail : str13;
        String str33 = (i & 8192) != 0 ? profile.dateOfBirth : str14;
        String str34 = str20;
        String str35 = (i & 16384) != 0 ? profile.gender : str15;
        String str36 = (i & 32768) != 0 ? profile.ageBand : str16;
        Boolean bool10 = (i & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? profile.ageBandAssumed : bool;
        String str37 = (i & 131072) != 0 ? profile.countryCodeDetected : str17;
        Boolean bool11 = (i & 262144) != 0 ? profile.emailVerified : bool2;
        Boolean bool12 = (i & 524288) != 0 ? profile.parentEmailVerified : bool3;
        Date date2 = (i & 1048576) != 0 ? profile.registrationDate : date;
        Boolean bool13 = (i & 2097152) != 0 ? profile.linkedAccountsAvailable : bool4;
        Boolean bool14 = (i & 4194304) != 0 ? profile.complete : bool5;
        String str38 = (i & 8388608) != 0 ? profile.status : str18;
        List list3 = (i & 16777216) != 0 ? profile.addresses : list;
        List list4 = (i & 33554432) != 0 ? profile.phones : list2;
        String str39 = (i & 67108864) != 0 ? profile.pronunciationName : str19;
        Boolean bool15 = (i & 134217728) != 0 ? profile.isShareable : bool6;
        if ((i & 268435456) != 0) {
            bool9 = bool15;
            bool8 = profile.isAdultVerified;
        } else {
            bool8 = bool7;
            bool9 = bool15;
        }
        return profile.copy(str34, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str35, str36, bool10, str37, bool11, bool12, date2, bool13, bool14, str38, list3, list4, str39, bool9, bool8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getParentEmail() {
        return this.parentEmail;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAgeBand() {
        return this.ageBand;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getAgeBandAssumed() {
        return this.ageBandAssumed;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Boolean getParentEmailVerified() {
        return this.parentEmailVerified;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Date getRegistrationDate() {
        return this.registrationDate;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Boolean getLinkedAccountsAvailable() {
        return this.linkedAccountsAvailable;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getComplete() {
        return this.complete;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final List<Address> component25() {
        return this.addresses;
    }

    public final List<Phone> component26() {
        return this.phones;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getPronunciationName() {
        return this.pronunciationName;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getIsShareable() {
        return this.isShareable;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsAdultVerified() {
        return this.isAdultVerified;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTestProfileFlag() {
        return this.testProfileFlag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    public final Profile copy(String swid, String referenceId, String testProfileFlag, String username, String prefix, String firstName, String middleName, String lastName, String suffix, String languagePreference, String region, String email, String parentEmail, String dateOfBirth, String gender, String ageBand, Boolean ageBandAssumed, String countryCodeDetected, Boolean emailVerified, Boolean parentEmailVerified, Date registrationDate, Boolean linkedAccountsAvailable, Boolean complete, String status, List<Address> addresses, List<Phone> phones, String pronunciationName, Boolean isShareable, Boolean isAdultVerified) {
        return new Profile(swid, referenceId, testProfileFlag, username, prefix, firstName, middleName, lastName, suffix, languagePreference, region, email, parentEmail, dateOfBirth, gender, ageBand, ageBandAssumed, countryCodeDetected, emailVerified, parentEmailVerified, registrationDate, linkedAccountsAvailable, complete, status, addresses, phones, pronunciationName, isShareable, isAdultVerified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) other;
        return Intrinsics.areEqual(this.swid, profile.swid) && Intrinsics.areEqual(this.referenceId, profile.referenceId) && Intrinsics.areEqual(this.testProfileFlag, profile.testProfileFlag) && Intrinsics.areEqual(this.username, profile.username) && Intrinsics.areEqual(this.prefix, profile.prefix) && Intrinsics.areEqual(this.firstName, profile.firstName) && Intrinsics.areEqual(this.middleName, profile.middleName) && Intrinsics.areEqual(this.lastName, profile.lastName) && Intrinsics.areEqual(this.suffix, profile.suffix) && Intrinsics.areEqual(this.languagePreference, profile.languagePreference) && Intrinsics.areEqual(this.region, profile.region) && Intrinsics.areEqual(this.email, profile.email) && Intrinsics.areEqual(this.parentEmail, profile.parentEmail) && Intrinsics.areEqual(this.dateOfBirth, profile.dateOfBirth) && Intrinsics.areEqual(this.gender, profile.gender) && Intrinsics.areEqual(this.ageBand, profile.ageBand) && Intrinsics.areEqual(this.ageBandAssumed, profile.ageBandAssumed) && Intrinsics.areEqual(this.countryCodeDetected, profile.countryCodeDetected) && Intrinsics.areEqual(this.emailVerified, profile.emailVerified) && Intrinsics.areEqual(this.parentEmailVerified, profile.parentEmailVerified) && Intrinsics.areEqual(this.registrationDate, profile.registrationDate) && Intrinsics.areEqual(this.linkedAccountsAvailable, profile.linkedAccountsAvailable) && Intrinsics.areEqual(this.complete, profile.complete) && Intrinsics.areEqual(this.status, profile.status) && Intrinsics.areEqual(this.addresses, profile.addresses) && Intrinsics.areEqual(this.phones, profile.phones) && Intrinsics.areEqual(this.pronunciationName, profile.pronunciationName) && Intrinsics.areEqual(this.isShareable, profile.isShareable) && Intrinsics.areEqual(this.isAdultVerified, profile.isAdultVerified);
    }

    public int hashCode() {
        String str = this.swid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.referenceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.testProfileFlag;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.username;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.prefix;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.firstName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.middleName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lastName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.suffix;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.languagePreference;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.region;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.email;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.parentEmail;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.dateOfBirth;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.gender;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.ageBand;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool = this.ageBandAssumed;
        int iHashCode17 = (iHashCode16 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str17 = this.countryCodeDetected;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool2 = this.emailVerified;
        int iHashCode19 = (iHashCode18 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.parentEmailVerified;
        int iHashCode20 = (iHashCode19 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Date date = this.registrationDate;
        int iHashCode21 = (iHashCode20 + (date == null ? 0 : date.hashCode())) * 31;
        Boolean bool4 = this.linkedAccountsAvailable;
        int iHashCode22 = (iHashCode21 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.complete;
        int iHashCode23 = (iHashCode22 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str18 = this.status;
        int iHashCode24 = (iHashCode23 + (str18 == null ? 0 : str18.hashCode())) * 31;
        List<Address> list = this.addresses;
        int iHashCode25 = (iHashCode24 + (list == null ? 0 : list.hashCode())) * 31;
        List<Phone> list2 = this.phones;
        int iHashCode26 = (iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str19 = this.pronunciationName;
        int iHashCode27 = (iHashCode26 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool6 = this.isShareable;
        int iHashCode28 = (iHashCode27 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isAdultVerified;
        return iHashCode28 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public String toString() {
        return "Profile(swid=" + this.swid + ", referenceId=" + this.referenceId + ", testProfileFlag=" + this.testProfileFlag + ", username=" + this.username + ", prefix=" + this.prefix + ", firstName=" + this.firstName + ", middleName=" + this.middleName + ", lastName=" + this.lastName + ", suffix=" + this.suffix + ", languagePreference=" + this.languagePreference + ", region=" + this.region + ", email=" + this.email + ", parentEmail=" + this.parentEmail + ", dateOfBirth=" + this.dateOfBirth + ", gender=" + this.gender + ", ageBand=" + this.ageBand + ", ageBandAssumed=" + this.ageBandAssumed + ", countryCodeDetected=" + this.countryCodeDetected + ", emailVerified=" + this.emailVerified + ", parentEmailVerified=" + this.parentEmailVerified + ", registrationDate=" + this.registrationDate + ", linkedAccountsAvailable=" + this.linkedAccountsAvailable + ", complete=" + this.complete + ", status=" + this.status + ", addresses=" + this.addresses + ", phones=" + this.phones + ", pronunciationName=" + this.pronunciationName + ", isShareable=" + this.isShareable + ", isAdultVerified=" + this.isAdultVerified + ")";
    }

    public Profile(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, String str17, Boolean bool2, Boolean bool3, Date date, Boolean bool4, Boolean bool5, String str18, List<Address> list, List<Phone> list2, String str19, Boolean bool6, Boolean bool7) {
        this.swid = str;
        this.referenceId = str2;
        this.testProfileFlag = str3;
        this.username = str4;
        this.prefix = str5;
        this.firstName = str6;
        this.middleName = str7;
        this.lastName = str8;
        this.suffix = str9;
        this.languagePreference = str10;
        this.region = str11;
        this.email = str12;
        this.parentEmail = str13;
        this.dateOfBirth = str14;
        this.gender = str15;
        this.ageBand = str16;
        this.ageBandAssumed = bool;
        this.countryCodeDetected = str17;
        this.emailVerified = bool2;
        this.parentEmailVerified = bool3;
        this.registrationDate = date;
        this.linkedAccountsAvailable = bool4;
        this.complete = bool5;
        this.status = str18;
        this.addresses = list;
        this.phones = list2;
        this.pronunciationName = str19;
        this.isShareable = bool6;
        this.isAdultVerified = bool7;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final String getTestProfileFlag() {
        return this.testProfileFlag;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getParentEmail() {
        return this.parentEmail;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getAgeBand() {
        return this.ageBand;
    }

    public final Boolean getAgeBandAssumed() {
        return this.ageBandAssumed;
    }

    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    public final Boolean getParentEmailVerified() {
        return this.parentEmailVerified;
    }

    public final Date getRegistrationDate() {
        return this.registrationDate;
    }

    public final Boolean getLinkedAccountsAvailable() {
        return this.linkedAccountsAvailable;
    }

    public final Boolean getComplete() {
        return this.complete;
    }

    public final String getStatus() {
        return this.status;
    }

    public final List<Address> getAddresses() {
        return this.addresses;
    }

    public final List<Phone> getPhones() {
        return this.phones;
    }

    public final String getPronunciationName() {
        return this.pronunciationName;
    }

    public final Boolean isShareable() {
        return this.isShareable;
    }

    public final Boolean isAdultVerified() {
        return this.isAdultVerified;
    }

    public final Profile copy$OneID_release() {
        String str = this.swid;
        String str2 = this.referenceId;
        String str3 = this.testProfileFlag;
        String str4 = this.username;
        String str5 = this.prefix;
        String str6 = this.firstName;
        String str7 = this.middleName;
        String str8 = this.lastName;
        String str9 = this.suffix;
        String str10 = this.languagePreference;
        String str11 = this.region;
        String str12 = this.email;
        String str13 = this.parentEmail;
        String str14 = this.dateOfBirth;
        String str15 = this.gender;
        String str16 = this.ageBand;
        Boolean bool = this.ageBandAssumed;
        String str17 = this.countryCodeDetected;
        Boolean bool2 = this.emailVerified;
        Boolean bool3 = this.parentEmailVerified;
        Date date = this.registrationDate;
        Date date2 = (Date) (date != null ? date.clone() : null);
        Boolean bool4 = this.linkedAccountsAvailable;
        Boolean bool5 = this.complete;
        String str18 = this.status;
        List<Address> list = this.addresses;
        List list2 = list != null ? CollectionsKt.toList(list) : null;
        List<Phone> list3 = this.phones;
        return new Profile(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, bool, str17, bool2, bool3, date2, bool4, bool5, str18, list2, list3 != null ? CollectionsKt.toList(list3) : null, this.pronunciationName, this.isShareable, this.isAdultVerified);
    }
}
