package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b>\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010U\u001a\u00020\u001cHÆ\u0003J\u0010\u0010V\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010<J¸\u0002\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÆ\u0001¢\u0006\u0002\u0010XJ\u0013\u0010Y\u001a\u00020\u001c2\b\u0010Z\u001a\u0004\u0018\u00010[HÖ\u0003J\t\u0010\\\u001a\u00020]HÖ\u0001J\t\u0010^\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<¨\u0006_"}, d2 = {"Lcom/disney/wdpro/support/acp/model/GeneralSetting;", "Ljava/io/Serializable;", "messageNotification", "", "shangHaiDisneyMessageTitle", "shangHaiDisneyMessageDescription", "waltDisneyMessageTitle", "waltDisneyMessageDescription", "changeNotificationStatusFailed", "changeNotificationStatusFrequently", "systemPermissionSetting", "allowed", "goSetting", "locationPermissionTitle", "locationPermissionDescription", "notificationPermissionTitle", "notificationPermissionDescription", "cameraPermissionTitle", "cameraPermissionDescription", "photoAlbumPermissionTitle", "photoAlbumPermissionDescription", "faceIDPermissionTitle", "faceIDPermissionDescription", "microphonePermissionTitle", "microphonePermissionDescription", "personalizedRecommendation", "Lcom/disney/wdpro/support/acp/model/PersonalizedRecommendation;", "verifyingSignatureToggleOn", "", "aliTigerTallySignatureToggle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/PersonalizedRecommendation;ZLjava/lang/Boolean;)V", "getMessageNotification", "()Ljava/lang/String;", "getShangHaiDisneyMessageTitle", "getShangHaiDisneyMessageDescription", "getWaltDisneyMessageTitle", "getWaltDisneyMessageDescription", "getChangeNotificationStatusFailed", "getChangeNotificationStatusFrequently", "getSystemPermissionSetting", "getAllowed", "getGoSetting", "getLocationPermissionTitle", "getLocationPermissionDescription", "getNotificationPermissionTitle", "getNotificationPermissionDescription", "getCameraPermissionTitle", "getCameraPermissionDescription", "getPhotoAlbumPermissionTitle", "getPhotoAlbumPermissionDescription", "getFaceIDPermissionTitle", "getFaceIDPermissionDescription", "getMicrophonePermissionTitle", "getMicrophonePermissionDescription", "getPersonalizedRecommendation", "()Lcom/disney/wdpro/support/acp/model/PersonalizedRecommendation;", "getVerifyingSignatureToggleOn", "()Z", "getAliTigerTallySignatureToggle", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/PersonalizedRecommendation;ZLjava/lang/Boolean;)Lcom/disney/wdpro/support/acp/model/GeneralSetting;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GeneralSetting implements Serializable {
    private final Boolean aliTigerTallySignatureToggle;
    private final String allowed;
    private final String cameraPermissionDescription;
    private final String cameraPermissionTitle;
    private final String changeNotificationStatusFailed;
    private final String changeNotificationStatusFrequently;
    private final String faceIDPermissionDescription;
    private final String faceIDPermissionTitle;
    private final String goSetting;
    private final String locationPermissionDescription;
    private final String locationPermissionTitle;
    private final String messageNotification;
    private final String microphonePermissionDescription;
    private final String microphonePermissionTitle;
    private final String notificationPermissionDescription;
    private final String notificationPermissionTitle;
    private final PersonalizedRecommendation personalizedRecommendation;
    private final String photoAlbumPermissionDescription;
    private final String photoAlbumPermissionTitle;
    private final String shangHaiDisneyMessageDescription;
    private final String shangHaiDisneyMessageTitle;
    private final String systemPermissionSetting;
    private final boolean verifyingSignatureToggleOn;
    private final String waltDisneyMessageDescription;
    private final String waltDisneyMessageTitle;

    public GeneralSetting(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, PersonalizedRecommendation personalizedRecommendation, boolean z, Boolean bool) {
        this.messageNotification = str;
        this.shangHaiDisneyMessageTitle = str2;
        this.shangHaiDisneyMessageDescription = str3;
        this.waltDisneyMessageTitle = str4;
        this.waltDisneyMessageDescription = str5;
        this.changeNotificationStatusFailed = str6;
        this.changeNotificationStatusFrequently = str7;
        this.systemPermissionSetting = str8;
        this.allowed = str9;
        this.goSetting = str10;
        this.locationPermissionTitle = str11;
        this.locationPermissionDescription = str12;
        this.notificationPermissionTitle = str13;
        this.notificationPermissionDescription = str14;
        this.cameraPermissionTitle = str15;
        this.cameraPermissionDescription = str16;
        this.photoAlbumPermissionTitle = str17;
        this.photoAlbumPermissionDescription = str18;
        this.faceIDPermissionTitle = str19;
        this.faceIDPermissionDescription = str20;
        this.microphonePermissionTitle = str21;
        this.microphonePermissionDescription = str22;
        this.personalizedRecommendation = personalizedRecommendation;
        this.verifyingSignatureToggleOn = z;
        this.aliTigerTallySignatureToggle = bool;
    }

    public /* synthetic */ GeneralSetting(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, PersonalizedRecommendation personalizedRecommendation, boolean z, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, personalizedRecommendation, (i & 8388608) != 0 ? false : z, (i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? Boolean.FALSE : bool);
    }

    public static /* synthetic */ GeneralSetting copy$default(GeneralSetting generalSetting, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, PersonalizedRecommendation personalizedRecommendation, boolean z, Boolean bool, int i, Object obj) {
        Boolean bool2;
        boolean z2;
        String str23 = (i & 1) != 0 ? generalSetting.messageNotification : str;
        String str24 = (i & 2) != 0 ? generalSetting.shangHaiDisneyMessageTitle : str2;
        String str25 = (i & 4) != 0 ? generalSetting.shangHaiDisneyMessageDescription : str3;
        String str26 = (i & 8) != 0 ? generalSetting.waltDisneyMessageTitle : str4;
        String str27 = (i & 16) != 0 ? generalSetting.waltDisneyMessageDescription : str5;
        String str28 = (i & 32) != 0 ? generalSetting.changeNotificationStatusFailed : str6;
        String str29 = (i & 64) != 0 ? generalSetting.changeNotificationStatusFrequently : str7;
        String str30 = (i & 128) != 0 ? generalSetting.systemPermissionSetting : str8;
        String str31 = (i & 256) != 0 ? generalSetting.allowed : str9;
        String str32 = (i & 512) != 0 ? generalSetting.goSetting : str10;
        String str33 = (i & 1024) != 0 ? generalSetting.locationPermissionTitle : str11;
        String str34 = (i & 2048) != 0 ? generalSetting.locationPermissionDescription : str12;
        String str35 = (i & 4096) != 0 ? generalSetting.notificationPermissionTitle : str13;
        String str36 = (i & 8192) != 0 ? generalSetting.notificationPermissionDescription : str14;
        String str37 = str23;
        String str38 = (i & 16384) != 0 ? generalSetting.cameraPermissionTitle : str15;
        String str39 = (i & 32768) != 0 ? generalSetting.cameraPermissionDescription : str16;
        String str40 = (i & 65536) != 0 ? generalSetting.photoAlbumPermissionTitle : str17;
        String str41 = (i & 131072) != 0 ? generalSetting.photoAlbumPermissionDescription : str18;
        String str42 = (i & 262144) != 0 ? generalSetting.faceIDPermissionTitle : str19;
        String str43 = (i & PKIFailureInfo.signerNotTrusted) != 0 ? generalSetting.faceIDPermissionDescription : str20;
        String str44 = (i & 1048576) != 0 ? generalSetting.microphonePermissionTitle : str21;
        String str45 = (i & 2097152) != 0 ? generalSetting.microphonePermissionDescription : str22;
        PersonalizedRecommendation personalizedRecommendation2 = (i & 4194304) != 0 ? generalSetting.personalizedRecommendation : personalizedRecommendation;
        boolean z3 = (i & 8388608) != 0 ? generalSetting.verifyingSignatureToggleOn : z;
        if ((i & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0) {
            z2 = z3;
            bool2 = generalSetting.aliTigerTallySignatureToggle;
        } else {
            bool2 = bool;
            z2 = z3;
        }
        return generalSetting.copy(str37, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str38, str39, str40, str41, str42, str43, str44, str45, personalizedRecommendation2, z2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageNotification() {
        return this.messageNotification;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGoSetting() {
        return this.goSetting;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLocationPermissionTitle() {
        return this.locationPermissionTitle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLocationPermissionDescription() {
        return this.locationPermissionDescription;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNotificationPermissionTitle() {
        return this.notificationPermissionTitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getNotificationPermissionDescription() {
        return this.notificationPermissionDescription;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCameraPermissionTitle() {
        return this.cameraPermissionTitle;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCameraPermissionDescription() {
        return this.cameraPermissionDescription;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPhotoAlbumPermissionTitle() {
        return this.photoAlbumPermissionTitle;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPhotoAlbumPermissionDescription() {
        return this.photoAlbumPermissionDescription;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFaceIDPermissionTitle() {
        return this.faceIDPermissionTitle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShangHaiDisneyMessageTitle() {
        return this.shangHaiDisneyMessageTitle;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFaceIDPermissionDescription() {
        return this.faceIDPermissionDescription;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getMicrophonePermissionTitle() {
        return this.microphonePermissionTitle;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getMicrophonePermissionDescription() {
        return this.microphonePermissionDescription;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final PersonalizedRecommendation getPersonalizedRecommendation() {
        return this.personalizedRecommendation;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getVerifyingSignatureToggleOn() {
        return this.verifyingSignatureToggleOn;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getAliTigerTallySignatureToggle() {
        return this.aliTigerTallySignatureToggle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShangHaiDisneyMessageDescription() {
        return this.shangHaiDisneyMessageDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWaltDisneyMessageTitle() {
        return this.waltDisneyMessageTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWaltDisneyMessageDescription() {
        return this.waltDisneyMessageDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChangeNotificationStatusFailed() {
        return this.changeNotificationStatusFailed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getChangeNotificationStatusFrequently() {
        return this.changeNotificationStatusFrequently;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSystemPermissionSetting() {
        return this.systemPermissionSetting;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAllowed() {
        return this.allowed;
    }

    public final GeneralSetting copy(String messageNotification, String shangHaiDisneyMessageTitle, String shangHaiDisneyMessageDescription, String waltDisneyMessageTitle, String waltDisneyMessageDescription, String changeNotificationStatusFailed, String changeNotificationStatusFrequently, String systemPermissionSetting, String allowed, String goSetting, String locationPermissionTitle, String locationPermissionDescription, String notificationPermissionTitle, String notificationPermissionDescription, String cameraPermissionTitle, String cameraPermissionDescription, String photoAlbumPermissionTitle, String photoAlbumPermissionDescription, String faceIDPermissionTitle, String faceIDPermissionDescription, String microphonePermissionTitle, String microphonePermissionDescription, PersonalizedRecommendation personalizedRecommendation, boolean verifyingSignatureToggleOn, Boolean aliTigerTallySignatureToggle) {
        return new GeneralSetting(messageNotification, shangHaiDisneyMessageTitle, shangHaiDisneyMessageDescription, waltDisneyMessageTitle, waltDisneyMessageDescription, changeNotificationStatusFailed, changeNotificationStatusFrequently, systemPermissionSetting, allowed, goSetting, locationPermissionTitle, locationPermissionDescription, notificationPermissionTitle, notificationPermissionDescription, cameraPermissionTitle, cameraPermissionDescription, photoAlbumPermissionTitle, photoAlbumPermissionDescription, faceIDPermissionTitle, faceIDPermissionDescription, microphonePermissionTitle, microphonePermissionDescription, personalizedRecommendation, verifyingSignatureToggleOn, aliTigerTallySignatureToggle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneralSetting)) {
            return false;
        }
        GeneralSetting generalSetting = (GeneralSetting) other;
        return Intrinsics.areEqual(this.messageNotification, generalSetting.messageNotification) && Intrinsics.areEqual(this.shangHaiDisneyMessageTitle, generalSetting.shangHaiDisneyMessageTitle) && Intrinsics.areEqual(this.shangHaiDisneyMessageDescription, generalSetting.shangHaiDisneyMessageDescription) && Intrinsics.areEqual(this.waltDisneyMessageTitle, generalSetting.waltDisneyMessageTitle) && Intrinsics.areEqual(this.waltDisneyMessageDescription, generalSetting.waltDisneyMessageDescription) && Intrinsics.areEqual(this.changeNotificationStatusFailed, generalSetting.changeNotificationStatusFailed) && Intrinsics.areEqual(this.changeNotificationStatusFrequently, generalSetting.changeNotificationStatusFrequently) && Intrinsics.areEqual(this.systemPermissionSetting, generalSetting.systemPermissionSetting) && Intrinsics.areEqual(this.allowed, generalSetting.allowed) && Intrinsics.areEqual(this.goSetting, generalSetting.goSetting) && Intrinsics.areEqual(this.locationPermissionTitle, generalSetting.locationPermissionTitle) && Intrinsics.areEqual(this.locationPermissionDescription, generalSetting.locationPermissionDescription) && Intrinsics.areEqual(this.notificationPermissionTitle, generalSetting.notificationPermissionTitle) && Intrinsics.areEqual(this.notificationPermissionDescription, generalSetting.notificationPermissionDescription) && Intrinsics.areEqual(this.cameraPermissionTitle, generalSetting.cameraPermissionTitle) && Intrinsics.areEqual(this.cameraPermissionDescription, generalSetting.cameraPermissionDescription) && Intrinsics.areEqual(this.photoAlbumPermissionTitle, generalSetting.photoAlbumPermissionTitle) && Intrinsics.areEqual(this.photoAlbumPermissionDescription, generalSetting.photoAlbumPermissionDescription) && Intrinsics.areEqual(this.faceIDPermissionTitle, generalSetting.faceIDPermissionTitle) && Intrinsics.areEqual(this.faceIDPermissionDescription, generalSetting.faceIDPermissionDescription) && Intrinsics.areEqual(this.microphonePermissionTitle, generalSetting.microphonePermissionTitle) && Intrinsics.areEqual(this.microphonePermissionDescription, generalSetting.microphonePermissionDescription) && Intrinsics.areEqual(this.personalizedRecommendation, generalSetting.personalizedRecommendation) && this.verifyingSignatureToggleOn == generalSetting.verifyingSignatureToggleOn && Intrinsics.areEqual(this.aliTigerTallySignatureToggle, generalSetting.aliTigerTallySignatureToggle);
    }

    public final Boolean getAliTigerTallySignatureToggle() {
        return this.aliTigerTallySignatureToggle;
    }

    public final String getAllowed() {
        return this.allowed;
    }

    public final String getCameraPermissionDescription() {
        return this.cameraPermissionDescription;
    }

    public final String getCameraPermissionTitle() {
        return this.cameraPermissionTitle;
    }

    public final String getChangeNotificationStatusFailed() {
        return this.changeNotificationStatusFailed;
    }

    public final String getChangeNotificationStatusFrequently() {
        return this.changeNotificationStatusFrequently;
    }

    public final String getFaceIDPermissionDescription() {
        return this.faceIDPermissionDescription;
    }

    public final String getFaceIDPermissionTitle() {
        return this.faceIDPermissionTitle;
    }

    public final String getGoSetting() {
        return this.goSetting;
    }

    public final String getLocationPermissionDescription() {
        return this.locationPermissionDescription;
    }

    public final String getLocationPermissionTitle() {
        return this.locationPermissionTitle;
    }

    public final String getMessageNotification() {
        return this.messageNotification;
    }

    public final String getMicrophonePermissionDescription() {
        return this.microphonePermissionDescription;
    }

    public final String getMicrophonePermissionTitle() {
        return this.microphonePermissionTitle;
    }

    public final String getNotificationPermissionDescription() {
        return this.notificationPermissionDescription;
    }

    public final String getNotificationPermissionTitle() {
        return this.notificationPermissionTitle;
    }

    public final PersonalizedRecommendation getPersonalizedRecommendation() {
        return this.personalizedRecommendation;
    }

    public final String getPhotoAlbumPermissionDescription() {
        return this.photoAlbumPermissionDescription;
    }

    public final String getPhotoAlbumPermissionTitle() {
        return this.photoAlbumPermissionTitle;
    }

    public final String getShangHaiDisneyMessageDescription() {
        return this.shangHaiDisneyMessageDescription;
    }

    public final String getShangHaiDisneyMessageTitle() {
        return this.shangHaiDisneyMessageTitle;
    }

    public final String getSystemPermissionSetting() {
        return this.systemPermissionSetting;
    }

    public final boolean getVerifyingSignatureToggleOn() {
        return this.verifyingSignatureToggleOn;
    }

    public final String getWaltDisneyMessageDescription() {
        return this.waltDisneyMessageDescription;
    }

    public final String getWaltDisneyMessageTitle() {
        return this.waltDisneyMessageTitle;
    }

    public int hashCode() {
        String str = this.messageNotification;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shangHaiDisneyMessageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shangHaiDisneyMessageDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.waltDisneyMessageTitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.waltDisneyMessageDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.changeNotificationStatusFailed;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.changeNotificationStatusFrequently;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.systemPermissionSetting;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.allowed;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.goSetting;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.locationPermissionTitle;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.locationPermissionDescription;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.notificationPermissionTitle;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.notificationPermissionDescription;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.cameraPermissionTitle;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.cameraPermissionDescription;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.photoAlbumPermissionTitle;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.photoAlbumPermissionDescription;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.faceIDPermissionTitle;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.faceIDPermissionDescription;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.microphonePermissionTitle;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.microphonePermissionDescription;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        PersonalizedRecommendation personalizedRecommendation = this.personalizedRecommendation;
        int iHashCode23 = (((iHashCode22 + (personalizedRecommendation == null ? 0 : personalizedRecommendation.hashCode())) * 31) + Boolean.hashCode(this.verifyingSignatureToggleOn)) * 31;
        Boolean bool = this.aliTigerTallySignatureToggle;
        return iHashCode23 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "GeneralSetting(messageNotification=" + this.messageNotification + ", shangHaiDisneyMessageTitle=" + this.shangHaiDisneyMessageTitle + ", shangHaiDisneyMessageDescription=" + this.shangHaiDisneyMessageDescription + ", waltDisneyMessageTitle=" + this.waltDisneyMessageTitle + ", waltDisneyMessageDescription=" + this.waltDisneyMessageDescription + ", changeNotificationStatusFailed=" + this.changeNotificationStatusFailed + ", changeNotificationStatusFrequently=" + this.changeNotificationStatusFrequently + ", systemPermissionSetting=" + this.systemPermissionSetting + ", allowed=" + this.allowed + ", goSetting=" + this.goSetting + ", locationPermissionTitle=" + this.locationPermissionTitle + ", locationPermissionDescription=" + this.locationPermissionDescription + ", notificationPermissionTitle=" + this.notificationPermissionTitle + ", notificationPermissionDescription=" + this.notificationPermissionDescription + ", cameraPermissionTitle=" + this.cameraPermissionTitle + ", cameraPermissionDescription=" + this.cameraPermissionDescription + ", photoAlbumPermissionTitle=" + this.photoAlbumPermissionTitle + ", photoAlbumPermissionDescription=" + this.photoAlbumPermissionDescription + ", faceIDPermissionTitle=" + this.faceIDPermissionTitle + ", faceIDPermissionDescription=" + this.faceIDPermissionDescription + ", microphonePermissionTitle=" + this.microphonePermissionTitle + ", microphonePermissionDescription=" + this.microphonePermissionDescription + ", personalizedRecommendation=" + this.personalizedRecommendation + ", verifyingSignatureToggleOn=" + this.verifyingSignatureToggleOn + ", aliTigerTallySignatureToggle=" + this.aliTigerTallySignatureToggle + ")";
    }
}
