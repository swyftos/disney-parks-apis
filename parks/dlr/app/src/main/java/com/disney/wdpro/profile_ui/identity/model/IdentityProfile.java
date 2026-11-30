package com.disney.wdpro.profile_ui.identity.model;

import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bI\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b%\u0010&J\u0011\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010J\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010K\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u0010\u0010R\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010S\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u0011\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0006HÆ\u0003Jö\u0002\u0010d\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010eJ\u0013\u0010f\u001a\u00020\b2\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010h\u001a\u00020iHÖ\u0001J\t\u0010j\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b.\u0010,R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0015\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b2\u0010,R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b\u0010\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b\u0011\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b7\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010-\u001a\u0004\b:\u0010,R\u0019\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010(R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010*R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b=\u0010*R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u0010*R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b?\u0010*R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010 \u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bB\u0010*R\u0013\u0010!\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010*R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bD\u0010*R\u0013\u0010#\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bE\u0010*R\u0013\u0010$\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bF\u0010*¨\u0006k"}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "", "addresses", "", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityAddress;", "ageBand", "", "ageBandAssumed", "", "complete", "countryCodeDetected", "dateOfBirth", "email", "emailVerified", "firstName", "gender", "isAdultVerified", "isShareable", "languagePreference", "lastName", "linkedAccountsAvailable", "middleName", "parentEmail", "parentEmailVerified", "phones", "Lcom/disney/wdpro/profile_ui/identity/model/IdentityPhone;", "prefix", "pronunciationName", "referenceId", "region", "registrationDate", "Ljava/util/Date;", "status", "suffix", "swid", "testProfileFlag", "username", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddresses", "()Ljava/util/List;", "getAgeBand", "()Ljava/lang/String;", "getAgeBandAssumed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getComplete", "getCountryCodeDetected", "getDateOfBirth", "getEmail", "getEmailVerified", "getFirstName", "getGender", "getLanguagePreference", "getLastName", "getLinkedAccountsAvailable", "getMiddleName", "getParentEmail", "getParentEmailVerified", "getPhones", "getPrefix", "getPronunciationName", "getReferenceId", "getRegion", "getRegistrationDate", "()Ljava/util/Date;", "getStatus", "getSuffix", "getSwid", "getTestProfileFlag", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityProfile;", "equals", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityProfile {

    @Nullable
    private final List<IdentityAddress> addresses;

    @Nullable
    private final String ageBand;

    @Nullable
    private final Boolean ageBandAssumed;

    @Nullable
    private final Boolean complete;

    @Nullable
    private final String countryCodeDetected;

    @Nullable
    private final String dateOfBirth;

    @Nullable
    private final String email;

    @Nullable
    private final Boolean emailVerified;

    @Nullable
    private final String firstName;

    @Nullable
    private final String gender;

    @Nullable
    private final Boolean isAdultVerified;

    @Nullable
    private final Boolean isShareable;

    @Nullable
    private final String languagePreference;

    @Nullable
    private final String lastName;

    @Nullable
    private final Boolean linkedAccountsAvailable;

    @Nullable
    private final String middleName;

    @Nullable
    private final String parentEmail;

    @Nullable
    private final Boolean parentEmailVerified;

    @Nullable
    private final List<IdentityPhone> phones;

    @Nullable
    private final String prefix;

    @Nullable
    private final String pronunciationName;

    @Nullable
    private final String referenceId;

    @Nullable
    private final String region;

    @Nullable
    private final Date registrationDate;

    @Nullable
    private final String status;

    @Nullable
    private final String suffix;

    @Nullable
    private final String swid;

    @Nullable
    private final String testProfileFlag;

    @Nullable
    private final String username;

    public IdentityProfile(@Nullable List<IdentityAddress> list, @Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool3, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool6, @Nullable String str9, @Nullable String str10, @Nullable Boolean bool7, @Nullable List<IdentityPhone> list2, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable Date date, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19) {
        this.addresses = list;
        this.ageBand = str;
        this.ageBandAssumed = bool;
        this.complete = bool2;
        this.countryCodeDetected = str2;
        this.dateOfBirth = str3;
        this.email = str4;
        this.emailVerified = bool3;
        this.firstName = str5;
        this.gender = str6;
        this.isAdultVerified = bool4;
        this.isShareable = bool5;
        this.languagePreference = str7;
        this.lastName = str8;
        this.linkedAccountsAvailable = bool6;
        this.middleName = str9;
        this.parentEmail = str10;
        this.parentEmailVerified = bool7;
        this.phones = list2;
        this.prefix = str11;
        this.pronunciationName = str12;
        this.referenceId = str13;
        this.region = str14;
        this.registrationDate = date;
        this.status = str15;
        this.suffix = str16;
        this.swid = str17;
        this.testProfileFlag = str18;
        this.username = str19;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IdentityProfile copy$default(IdentityProfile identityProfile, List list, String str, Boolean bool, Boolean bool2, String str2, String str3, String str4, Boolean bool3, String str5, String str6, Boolean bool4, Boolean bool5, String str7, String str8, Boolean bool6, String str9, String str10, Boolean bool7, List list2, String str11, String str12, String str13, String str14, Date date, String str15, String str16, String str17, String str18, String str19, int i, Object obj) {
        String str20;
        String str21;
        List list3 = (i & 1) != 0 ? identityProfile.addresses : list;
        String str22 = (i & 2) != 0 ? identityProfile.ageBand : str;
        Boolean bool8 = (i & 4) != 0 ? identityProfile.ageBandAssumed : bool;
        Boolean bool9 = (i & 8) != 0 ? identityProfile.complete : bool2;
        String str23 = (i & 16) != 0 ? identityProfile.countryCodeDetected : str2;
        String str24 = (i & 32) != 0 ? identityProfile.dateOfBirth : str3;
        String str25 = (i & 64) != 0 ? identityProfile.email : str4;
        Boolean bool10 = (i & 128) != 0 ? identityProfile.emailVerified : bool3;
        String str26 = (i & 256) != 0 ? identityProfile.firstName : str5;
        String str27 = (i & 512) != 0 ? identityProfile.gender : str6;
        Boolean bool11 = (i & 1024) != 0 ? identityProfile.isAdultVerified : bool4;
        Boolean bool12 = (i & 2048) != 0 ? identityProfile.isShareable : bool5;
        String str28 = (i & 4096) != 0 ? identityProfile.languagePreference : str7;
        String str29 = (i & 8192) != 0 ? identityProfile.lastName : str8;
        List list4 = list3;
        Boolean bool13 = (i & 16384) != 0 ? identityProfile.linkedAccountsAvailable : bool6;
        String str30 = (i & 32768) != 0 ? identityProfile.middleName : str9;
        String str31 = (i & 65536) != 0 ? identityProfile.parentEmail : str10;
        Boolean bool14 = (i & 131072) != 0 ? identityProfile.parentEmailVerified : bool7;
        List list5 = (i & 262144) != 0 ? identityProfile.phones : list2;
        String str32 = (i & 524288) != 0 ? identityProfile.prefix : str11;
        String str33 = (i & 1048576) != 0 ? identityProfile.pronunciationName : str12;
        String str34 = (i & 2097152) != 0 ? identityProfile.referenceId : str13;
        String str35 = (i & 4194304) != 0 ? identityProfile.region : str14;
        Date date2 = (i & 8388608) != 0 ? identityProfile.registrationDate : date;
        String str36 = (i & 16777216) != 0 ? identityProfile.status : str15;
        String str37 = (i & 33554432) != 0 ? identityProfile.suffix : str16;
        String str38 = (i & 67108864) != 0 ? identityProfile.swid : str17;
        String str39 = (i & 134217728) != 0 ? identityProfile.testProfileFlag : str18;
        if ((i & 268435456) != 0) {
            str21 = str39;
            str20 = identityProfile.username;
        } else {
            str20 = str19;
            str21 = str39;
        }
        return identityProfile.copy(list4, str22, bool8, bool9, str23, str24, str25, bool10, str26, str27, bool11, bool12, str28, str29, bool13, str30, str31, bool14, list5, str32, str33, str34, str35, date2, str36, str37, str38, str21, str20);
    }

    @Nullable
    public final List<IdentityAddress> component1() {
        return this.addresses;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsAdultVerified() {
        return this.isAdultVerified;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsShareable() {
        return this.isShareable;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getLinkedAccountsAvailable() {
        return this.linkedAccountsAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getParentEmail() {
        return this.parentEmail;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getParentEmailVerified() {
        return this.parentEmailVerified;
    }

    @Nullable
    public final List<IdentityPhone> component19() {
        return this.phones;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPrefix() {
        return this.prefix;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPronunciationName() {
        return this.pronunciationName;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Date getRegistrationDate() {
        return this.registrationDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getTestProfileFlag() {
        return this.testProfileFlag;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAgeBandAssumed() {
        return this.ageBandAssumed;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getComplete() {
        return this.complete;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public final IdentityProfile copy(@Nullable List<IdentityAddress> addresses, @Nullable String ageBand, @Nullable Boolean ageBandAssumed, @Nullable Boolean complete, @Nullable String countryCodeDetected, @Nullable String dateOfBirth, @Nullable String email, @Nullable Boolean emailVerified, @Nullable String firstName, @Nullable String gender, @Nullable Boolean isAdultVerified, @Nullable Boolean isShareable, @Nullable String languagePreference, @Nullable String lastName, @Nullable Boolean linkedAccountsAvailable, @Nullable String middleName, @Nullable String parentEmail, @Nullable Boolean parentEmailVerified, @Nullable List<IdentityPhone> phones, @Nullable String prefix, @Nullable String pronunciationName, @Nullable String referenceId, @Nullable String region, @Nullable Date registrationDate, @Nullable String status, @Nullable String suffix, @Nullable String swid, @Nullable String testProfileFlag, @Nullable String username) {
        return new IdentityProfile(addresses, ageBand, ageBandAssumed, complete, countryCodeDetected, dateOfBirth, email, emailVerified, firstName, gender, isAdultVerified, isShareable, languagePreference, lastName, linkedAccountsAvailable, middleName, parentEmail, parentEmailVerified, phones, prefix, pronunciationName, referenceId, region, registrationDate, status, suffix, swid, testProfileFlag, username);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityProfile)) {
            return false;
        }
        IdentityProfile identityProfile = (IdentityProfile) other;
        return Intrinsics.areEqual(this.addresses, identityProfile.addresses) && Intrinsics.areEqual(this.ageBand, identityProfile.ageBand) && Intrinsics.areEqual(this.ageBandAssumed, identityProfile.ageBandAssumed) && Intrinsics.areEqual(this.complete, identityProfile.complete) && Intrinsics.areEqual(this.countryCodeDetected, identityProfile.countryCodeDetected) && Intrinsics.areEqual(this.dateOfBirth, identityProfile.dateOfBirth) && Intrinsics.areEqual(this.email, identityProfile.email) && Intrinsics.areEqual(this.emailVerified, identityProfile.emailVerified) && Intrinsics.areEqual(this.firstName, identityProfile.firstName) && Intrinsics.areEqual(this.gender, identityProfile.gender) && Intrinsics.areEqual(this.isAdultVerified, identityProfile.isAdultVerified) && Intrinsics.areEqual(this.isShareable, identityProfile.isShareable) && Intrinsics.areEqual(this.languagePreference, identityProfile.languagePreference) && Intrinsics.areEqual(this.lastName, identityProfile.lastName) && Intrinsics.areEqual(this.linkedAccountsAvailable, identityProfile.linkedAccountsAvailable) && Intrinsics.areEqual(this.middleName, identityProfile.middleName) && Intrinsics.areEqual(this.parentEmail, identityProfile.parentEmail) && Intrinsics.areEqual(this.parentEmailVerified, identityProfile.parentEmailVerified) && Intrinsics.areEqual(this.phones, identityProfile.phones) && Intrinsics.areEqual(this.prefix, identityProfile.prefix) && Intrinsics.areEqual(this.pronunciationName, identityProfile.pronunciationName) && Intrinsics.areEqual(this.referenceId, identityProfile.referenceId) && Intrinsics.areEqual(this.region, identityProfile.region) && Intrinsics.areEqual(this.registrationDate, identityProfile.registrationDate) && Intrinsics.areEqual(this.status, identityProfile.status) && Intrinsics.areEqual(this.suffix, identityProfile.suffix) && Intrinsics.areEqual(this.swid, identityProfile.swid) && Intrinsics.areEqual(this.testProfileFlag, identityProfile.testProfileFlag) && Intrinsics.areEqual(this.username, identityProfile.username);
    }

    @Nullable
    public final List<IdentityAddress> getAddresses() {
        return this.addresses;
    }

    @Nullable
    public final String getAgeBand() {
        return this.ageBand;
    }

    @Nullable
    public final Boolean getAgeBandAssumed() {
        return this.ageBandAssumed;
    }

    @Nullable
    public final Boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final String getLanguagePreference() {
        return this.languagePreference;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final Boolean getLinkedAccountsAvailable() {
        return this.linkedAccountsAvailable;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getParentEmail() {
        return this.parentEmail;
    }

    @Nullable
    public final Boolean getParentEmailVerified() {
        return this.parentEmailVerified;
    }

    @Nullable
    public final List<IdentityPhone> getPhones() {
        return this.phones;
    }

    @Nullable
    public final String getPrefix() {
        return this.prefix;
    }

    @Nullable
    public final String getPronunciationName() {
        return this.pronunciationName;
    }

    @Nullable
    public final String getReferenceId() {
        return this.referenceId;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final Date getRegistrationDate() {
        return this.registrationDate;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getSuffix() {
        return this.suffix;
    }

    @Nullable
    public final String getSwid() {
        return this.swid;
    }

    @Nullable
    public final String getTestProfileFlag() {
        return this.testProfileFlag;
    }

    @Nullable
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        List<IdentityAddress> list = this.addresses;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.ageBand;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.ageBandAssumed;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.complete;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.countryCodeDetected;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dateOfBirth;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.emailVerified;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str5 = this.firstName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.gender;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool4 = this.isAdultVerified;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isShareable;
        int iHashCode12 = (iHashCode11 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str7 = this.languagePreference;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lastName;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool6 = this.linkedAccountsAvailable;
        int iHashCode15 = (iHashCode14 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str9 = this.middleName;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.parentEmail;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool7 = this.parentEmailVerified;
        int iHashCode18 = (iHashCode17 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        List<IdentityPhone> list2 = this.phones;
        int iHashCode19 = (iHashCode18 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str11 = this.prefix;
        int iHashCode20 = (iHashCode19 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.pronunciationName;
        int iHashCode21 = (iHashCode20 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.referenceId;
        int iHashCode22 = (iHashCode21 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.region;
        int iHashCode23 = (iHashCode22 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Date date = this.registrationDate;
        int iHashCode24 = (iHashCode23 + (date == null ? 0 : date.hashCode())) * 31;
        String str15 = this.status;
        int iHashCode25 = (iHashCode24 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.suffix;
        int iHashCode26 = (iHashCode25 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.swid;
        int iHashCode27 = (iHashCode26 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.testProfileFlag;
        int iHashCode28 = (iHashCode27 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.username;
        return iHashCode28 + (str19 != null ? str19.hashCode() : 0);
    }

    @Nullable
    public final Boolean isAdultVerified() {
        return this.isAdultVerified;
    }

    @Nullable
    public final Boolean isShareable() {
        return this.isShareable;
    }

    @NotNull
    public String toString() {
        return "IdentityProfile(addresses=" + this.addresses + ", ageBand=" + this.ageBand + ", ageBandAssumed=" + this.ageBandAssumed + ", complete=" + this.complete + ", countryCodeDetected=" + this.countryCodeDetected + ", dateOfBirth=" + this.dateOfBirth + ", email=" + this.email + ", emailVerified=" + this.emailVerified + ", firstName=" + this.firstName + ", gender=" + this.gender + ", isAdultVerified=" + this.isAdultVerified + ", isShareable=" + this.isShareable + ", languagePreference=" + this.languagePreference + ", lastName=" + this.lastName + ", linkedAccountsAvailable=" + this.linkedAccountsAvailable + ", middleName=" + this.middleName + ", parentEmail=" + this.parentEmail + ", parentEmailVerified=" + this.parentEmailVerified + ", phones=" + this.phones + ", prefix=" + this.prefix + ", pronunciationName=" + this.pronunciationName + ", referenceId=" + this.referenceId + ", region=" + this.region + ", registrationDate=" + this.registrationDate + ", status=" + this.status + ", suffix=" + this.suffix + ", swid=" + this.swid + ", testProfileFlag=" + this.testProfileFlag + ", username=" + this.username + ")";
    }
}
