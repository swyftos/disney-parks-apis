package com.disney.hkdlprofile.data.model;

import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001f\u0010 J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010J\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jº\u0002\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020UHÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0004\u0010#R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0006\u0010#R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0007\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b)\u0010#R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b*\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0011\u0010#R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0012\u0010#R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0013\u0010#R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0014\u0010#R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b.\u0010#R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b/\u0010#R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\u0017\u0010#R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\"¨\u0006W"}, d2 = {"Lcom/disney/hkdlprofile/data/model/MagicAccessCard;", "", HKDLProfileConstants.DEEPLINK_PARAM_KEY_PASS_ACCT, "", "isPrimary", "", "isRenewable", "isExpired", "firstName", "lastName", "guestType", "tier", "printed", "canBePrimary", "validUntilUtc", "Ljava/util/Date;", "vidh", "isActivated", "isPassedActivationDate", "isAllowUpgrade", "isTransferable", "showQrCode", "needRenewPhoto", "isAllowBenefit", "cardFaceMappings", "Lcom/disney/hkdlprofile/data/model/CardFaceMappings;", NotificationCenterActivity.NOTIFICATION_ID, "number", UXProxyConstants.SemanticAction.STATUS_KEY, SensitiveDataObfuscator.SharedKeys.ASSERTION, "offerRenewEndDateUtc", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/hkdlprofile/data/model/CardFaceMappings;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPassAcct", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFirstName", "getLastName", "getGuestType", "getTier", "getPrinted", "getCanBePrimary", "getValidUntilUtc", "()Ljava/util/Date;", "getVidh", "getShowQrCode", "getNeedRenewPhoto", "getCardFaceMappings", "()Lcom/disney/hkdlprofile/data/model/CardFaceMappings;", "getId", "getNumber", "getStatus", "getAssertion", "getOfferRenewEndDateUtc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/hkdlprofile/data/model/CardFaceMappings;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/hkdlprofile/data/model/MagicAccessCard;", "equals", "other", "hashCode", "", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MagicAccessCard {
    private final String assertion;
    private final Boolean canBePrimary;
    private final CardFaceMappings cardFaceMappings;
    private final String firstName;
    private final String guestType;
    private final String id;
    private final Boolean isActivated;
    private final Boolean isAllowBenefit;
    private final Boolean isAllowUpgrade;
    private final Boolean isExpired;
    private final Boolean isPassedActivationDate;
    private final Boolean isPrimary;
    private final Boolean isRenewable;
    private final Boolean isTransferable;
    private final String lastName;
    private final Boolean needRenewPhoto;
    private final String number;
    private final String offerRenewEndDateUtc;
    private final String passAcct;
    private final Boolean printed;
    private final Boolean showQrCode;
    private final String status;
    private final String tier;
    private final Date validUntilUtc;
    private final String vidh;

    public MagicAccessCard(String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, String str4, String str5, Boolean bool4, Boolean bool5, Date date, String str6, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, CardFaceMappings cardFaceMappings, String str7, String str8, String str9, String str10, String str11) {
        this.passAcct = str;
        this.isPrimary = bool;
        this.isRenewable = bool2;
        this.isExpired = bool3;
        this.firstName = str2;
        this.lastName = str3;
        this.guestType = str4;
        this.tier = str5;
        this.printed = bool4;
        this.canBePrimary = bool5;
        this.validUntilUtc = date;
        this.vidh = str6;
        this.isActivated = bool6;
        this.isPassedActivationDate = bool7;
        this.isAllowUpgrade = bool8;
        this.isTransferable = bool9;
        this.showQrCode = bool10;
        this.needRenewPhoto = bool11;
        this.isAllowBenefit = bool12;
        this.cardFaceMappings = cardFaceMappings;
        this.id = str7;
        this.number = str8;
        this.status = str9;
        this.assertion = str10;
        this.offerRenewEndDateUtc = str11;
    }

    public static /* synthetic */ MagicAccessCard copy$default(MagicAccessCard magicAccessCard, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, String str3, String str4, String str5, Boolean bool4, Boolean bool5, Date date, String str6, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, CardFaceMappings cardFaceMappings, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        String str12;
        String str13;
        String str14 = (i & 1) != 0 ? magicAccessCard.passAcct : str;
        Boolean bool13 = (i & 2) != 0 ? magicAccessCard.isPrimary : bool;
        Boolean bool14 = (i & 4) != 0 ? magicAccessCard.isRenewable : bool2;
        Boolean bool15 = (i & 8) != 0 ? magicAccessCard.isExpired : bool3;
        String str15 = (i & 16) != 0 ? magicAccessCard.firstName : str2;
        String str16 = (i & 32) != 0 ? magicAccessCard.lastName : str3;
        String str17 = (i & 64) != 0 ? magicAccessCard.guestType : str4;
        String str18 = (i & Barcode.ITF) != 0 ? magicAccessCard.tier : str5;
        Boolean bool16 = (i & 256) != 0 ? magicAccessCard.printed : bool4;
        Boolean bool17 = (i & Barcode.UPC_A) != 0 ? magicAccessCard.canBePrimary : bool5;
        Date date2 = (i & Barcode.UPC_E) != 0 ? magicAccessCard.validUntilUtc : date;
        String str19 = (i & Barcode.PDF417) != 0 ? magicAccessCard.vidh : str6;
        Boolean bool18 = (i & Barcode.AZTEC) != 0 ? magicAccessCard.isActivated : bool6;
        Boolean bool19 = (i & 8192) != 0 ? magicAccessCard.isPassedActivationDate : bool7;
        String str20 = str14;
        Boolean bool20 = (i & 16384) != 0 ? magicAccessCard.isAllowUpgrade : bool8;
        Boolean bool21 = (i & 32768) != 0 ? magicAccessCard.isTransferable : bool9;
        Boolean bool22 = (i & 65536) != 0 ? magicAccessCard.showQrCode : bool10;
        Boolean bool23 = (i & 131072) != 0 ? magicAccessCard.needRenewPhoto : bool11;
        Boolean bool24 = (i & 262144) != 0 ? magicAccessCard.isAllowBenefit : bool12;
        CardFaceMappings cardFaceMappings2 = (i & 524288) != 0 ? magicAccessCard.cardFaceMappings : cardFaceMappings;
        String str21 = (i & 1048576) != 0 ? magicAccessCard.id : str7;
        String str22 = (i & 2097152) != 0 ? magicAccessCard.number : str8;
        String str23 = (i & 4194304) != 0 ? magicAccessCard.status : str9;
        String str24 = (i & 8388608) != 0 ? magicAccessCard.assertion : str10;
        if ((i & 16777216) != 0) {
            str13 = str24;
            str12 = magicAccessCard.offerRenewEndDateUtc;
        } else {
            str12 = str11;
            str13 = str24;
        }
        return magicAccessCard.copy(str20, bool13, bool14, bool15, str15, str16, str17, str18, bool16, bool17, date2, str19, bool18, bool19, bool20, bool21, bool22, bool23, bool24, cardFaceMappings2, str21, str22, str23, str13, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPassAcct() {
        return this.passAcct;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getCanBePrimary() {
        return this.canBePrimary;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Date getValidUntilUtc() {
        return this.validUntilUtc;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getVidh() {
        return this.vidh;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsActivated() {
        return this.isActivated;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsPassedActivationDate() {
        return this.isPassedActivationDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsAllowUpgrade() {
        return this.isAllowUpgrade;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsTransferable() {
        return this.isTransferable;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getShowQrCode() {
        return this.showQrCode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getNeedRenewPhoto() {
        return this.needRenewPhoto;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getIsAllowBenefit() {
        return this.isAllowBenefit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final CardFaceMappings getCardFaceMappings() {
        return this.cardFaceMappings;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getAssertion() {
        return this.assertion;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getOfferRenewEndDateUtc() {
        return this.offerRenewEndDateUtc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsRenewable() {
        return this.isRenewable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsExpired() {
        return this.isExpired;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGuestType() {
        return this.guestType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPrinted() {
        return this.printed;
    }

    public final MagicAccessCard copy(String passAcct, Boolean isPrimary, Boolean isRenewable, Boolean isExpired, String firstName, String lastName, String guestType, String tier, Boolean printed, Boolean canBePrimary, Date validUntilUtc, String vidh, Boolean isActivated, Boolean isPassedActivationDate, Boolean isAllowUpgrade, Boolean isTransferable, Boolean showQrCode, Boolean needRenewPhoto, Boolean isAllowBenefit, CardFaceMappings cardFaceMappings, String id, String number, String status, String assertion, String offerRenewEndDateUtc) {
        return new MagicAccessCard(passAcct, isPrimary, isRenewable, isExpired, firstName, lastName, guestType, tier, printed, canBePrimary, validUntilUtc, vidh, isActivated, isPassedActivationDate, isAllowUpgrade, isTransferable, showQrCode, needRenewPhoto, isAllowBenefit, cardFaceMappings, id, number, status, assertion, offerRenewEndDateUtc);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicAccessCard)) {
            return false;
        }
        MagicAccessCard magicAccessCard = (MagicAccessCard) other;
        return Intrinsics.areEqual(this.passAcct, magicAccessCard.passAcct) && Intrinsics.areEqual(this.isPrimary, magicAccessCard.isPrimary) && Intrinsics.areEqual(this.isRenewable, magicAccessCard.isRenewable) && Intrinsics.areEqual(this.isExpired, magicAccessCard.isExpired) && Intrinsics.areEqual(this.firstName, magicAccessCard.firstName) && Intrinsics.areEqual(this.lastName, magicAccessCard.lastName) && Intrinsics.areEqual(this.guestType, magicAccessCard.guestType) && Intrinsics.areEqual(this.tier, magicAccessCard.tier) && Intrinsics.areEqual(this.printed, magicAccessCard.printed) && Intrinsics.areEqual(this.canBePrimary, magicAccessCard.canBePrimary) && Intrinsics.areEqual(this.validUntilUtc, magicAccessCard.validUntilUtc) && Intrinsics.areEqual(this.vidh, magicAccessCard.vidh) && Intrinsics.areEqual(this.isActivated, magicAccessCard.isActivated) && Intrinsics.areEqual(this.isPassedActivationDate, magicAccessCard.isPassedActivationDate) && Intrinsics.areEqual(this.isAllowUpgrade, magicAccessCard.isAllowUpgrade) && Intrinsics.areEqual(this.isTransferable, magicAccessCard.isTransferable) && Intrinsics.areEqual(this.showQrCode, magicAccessCard.showQrCode) && Intrinsics.areEqual(this.needRenewPhoto, magicAccessCard.needRenewPhoto) && Intrinsics.areEqual(this.isAllowBenefit, magicAccessCard.isAllowBenefit) && Intrinsics.areEqual(this.cardFaceMappings, magicAccessCard.cardFaceMappings) && Intrinsics.areEqual(this.id, magicAccessCard.id) && Intrinsics.areEqual(this.number, magicAccessCard.number) && Intrinsics.areEqual(this.status, magicAccessCard.status) && Intrinsics.areEqual(this.assertion, magicAccessCard.assertion) && Intrinsics.areEqual(this.offerRenewEndDateUtc, magicAccessCard.offerRenewEndDateUtc);
    }

    public final String getAssertion() {
        return this.assertion;
    }

    public final Boolean getCanBePrimary() {
        return this.canBePrimary;
    }

    public final CardFaceMappings getCardFaceMappings() {
        return this.cardFaceMappings;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getGuestType() {
        return this.guestType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Boolean getNeedRenewPhoto() {
        return this.needRenewPhoto;
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getOfferRenewEndDateUtc() {
        return this.offerRenewEndDateUtc;
    }

    public final String getPassAcct() {
        return this.passAcct;
    }

    public final Boolean getPrinted() {
        return this.printed;
    }

    public final Boolean getShowQrCode() {
        return this.showQrCode;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTier() {
        return this.tier;
    }

    public final Date getValidUntilUtc() {
        return this.validUntilUtc;
    }

    public final String getVidh() {
        return this.vidh;
    }

    public int hashCode() {
        String str = this.passAcct;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isRenewable;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isExpired;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.firstName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guestType;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tier;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool4 = this.printed;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.canBePrimary;
        int iHashCode10 = (iHashCode9 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Date date = this.validUntilUtc;
        int iHashCode11 = (iHashCode10 + (date == null ? 0 : date.hashCode())) * 31;
        String str6 = this.vidh;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool6 = this.isActivated;
        int iHashCode13 = (iHashCode12 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isPassedActivationDate;
        int iHashCode14 = (iHashCode13 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.isAllowUpgrade;
        int iHashCode15 = (iHashCode14 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.isTransferable;
        int iHashCode16 = (iHashCode15 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.showQrCode;
        int iHashCode17 = (iHashCode16 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.needRenewPhoto;
        int iHashCode18 = (iHashCode17 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.isAllowBenefit;
        int iHashCode19 = (iHashCode18 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        CardFaceMappings cardFaceMappings = this.cardFaceMappings;
        int iHashCode20 = (iHashCode19 + (cardFaceMappings == null ? 0 : cardFaceMappings.hashCode())) * 31;
        String str7 = this.id;
        int iHashCode21 = (iHashCode20 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.number;
        int iHashCode22 = (iHashCode21 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.status;
        int iHashCode23 = (iHashCode22 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.assertion;
        int iHashCode24 = (iHashCode23 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.offerRenewEndDateUtc;
        return iHashCode24 + (str11 != null ? str11.hashCode() : 0);
    }

    public final Boolean isActivated() {
        return this.isActivated;
    }

    public final Boolean isAllowBenefit() {
        return this.isAllowBenefit;
    }

    public final Boolean isAllowUpgrade() {
        return this.isAllowUpgrade;
    }

    public final Boolean isExpired() {
        return this.isExpired;
    }

    public final Boolean isPassedActivationDate() {
        return this.isPassedActivationDate;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final Boolean isRenewable() {
        return this.isRenewable;
    }

    public final Boolean isTransferable() {
        return this.isTransferable;
    }

    public String toString() {
        return "MagicAccessCard(passAcct=" + this.passAcct + ", isPrimary=" + this.isPrimary + ", isRenewable=" + this.isRenewable + ", isExpired=" + this.isExpired + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", guestType=" + this.guestType + ", tier=" + this.tier + ", printed=" + this.printed + ", canBePrimary=" + this.canBePrimary + ", validUntilUtc=" + this.validUntilUtc + ", vidh=" + this.vidh + ", isActivated=" + this.isActivated + ", isPassedActivationDate=" + this.isPassedActivationDate + ", isAllowUpgrade=" + this.isAllowUpgrade + ", isTransferable=" + this.isTransferable + ", showQrCode=" + this.showQrCode + ", needRenewPhoto=" + this.needRenewPhoto + ", isAllowBenefit=" + this.isAllowBenefit + ", cardFaceMappings=" + this.cardFaceMappings + ", id=" + this.id + ", number=" + this.number + ", status=" + this.status + ", assertion=" + this.assertion + ", offerRenewEndDateUtc=" + this.offerRenewEndDateUtc + ")";
    }
}
