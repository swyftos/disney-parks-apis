package com.disney.wdpro.photopass.services.dto;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0002\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0010\b\u0003\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0010\b\u0003\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016\u0012\u0010\b\u0003\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010O\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0011\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016HÆ\u0003J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0016HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\"HÆ\u0003J\u0090\u0002\u0010X\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0010\b\u0003\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0003\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00162\u0010\b\u0003\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00162\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0002\u0010YJ\u0013\u0010Z\u001a\u00020\u00052\b\u0010[\u001a\u0004\u0018\u00010\\HÖ\u0003J\t\u0010]\u001a\u00020^HÖ\u0001J\t\u0010_\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0004\u0010'R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0006\u0010'R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b0\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b2\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010(\u001a\u0004\b3\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b?\u00109R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bB\u0010C¨\u0006`"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBLens;", "Ljava/io/Serializable;", "lensId", "", "isGeolocated", "", "isEntitlementExclusive", "hasTip", "shouldBeHidden", "lensUnlockedSeconds", "", "publish", "Lcom/disney/wdpro/photopass/services/dto/CBPublish;", "frontCameraEnabled", "deeplink", "shouldShowShare", "useBiometricData", "badges", "Lcom/disney/wdpro/photopass/services/dto/CBBadges;", "analytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "regions", "", "Lcom/disney/wdpro/photopass/services/dto/CBRegion;", "carouselIcon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "infoDrawer", "Lcom/disney/wdpro/photopass/services/dto/CBInfoDrawer;", "gates", PhotoPassConstants.AFFILIATIONS_KEY, "Lcom/disney/wdpro/photopass/services/dto/CBAffiliation;", "ranking", "Lcom/disney/wdpro/photopass/services/dto/CBRanking;", "lensPreview", "Lcom/disney/wdpro/photopass/services/dto/CBLensPreview;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Lcom/disney/wdpro/photopass/services/dto/CBPublish;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/photopass/services/dto/CBBadges;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBInfoDrawer;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBRanking;Lcom/disney/wdpro/photopass/services/dto/CBLensPreview;)V", "getLensId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasTip", "getShouldBeHidden", "getLensUnlockedSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPublish", "()Lcom/disney/wdpro/photopass/services/dto/CBPublish;", "getFrontCameraEnabled", "getDeeplink", "getShouldShowShare", "getUseBiometricData", "getBadges", "()Lcom/disney/wdpro/photopass/services/dto/CBBadges;", "getAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getRegions", "()Ljava/util/List;", "getCarouselIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "getInfoDrawer", "()Lcom/disney/wdpro/photopass/services/dto/CBInfoDrawer;", "getGates", "getAffiliations", "getRanking", "()Lcom/disney/wdpro/photopass/services/dto/CBRanking;", "getLensPreview", "()Lcom/disney/wdpro/photopass/services/dto/CBLensPreview;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Lcom/disney/wdpro/photopass/services/dto/CBPublish;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/wdpro/photopass/services/dto/CBBadges;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopass/services/dto/CBInfoDrawer;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBRanking;Lcom/disney/wdpro/photopass/services/dto/CBLensPreview;)Lcom/disney/wdpro/photopass/services/dto/CBLens;", "equals", "other", "", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBLens implements Serializable {

    @Nullable
    private final List<CBAffiliation> affiliations;

    @Nullable
    private final CBAnalytics analytics;

    @Nullable
    private final CBBadges badges;

    @Nullable
    private final CBMedia carouselIcon;

    @Nullable
    private final String deeplink;

    @Nullable
    private final Boolean frontCameraEnabled;

    @Nullable
    private final List<String> gates;

    @Nullable
    private final Boolean hasTip;

    @Nullable
    private final CBInfoDrawer infoDrawer;

    @Nullable
    private final Boolean isEntitlementExclusive;

    @Nullable
    private final Boolean isGeolocated;

    @Nullable
    private final String lensId;

    @Nullable
    private final CBLensPreview lensPreview;

    @Nullable
    private final Long lensUnlockedSeconds;

    @Nullable
    private final CBPublish publish;

    @Nullable
    private final CBRanking ranking;

    @Nullable
    private final List<CBRegion> regions;

    @Nullable
    private final Boolean shouldBeHidden;

    @Nullable
    private final Boolean shouldShowShare;

    @Nullable
    private final Boolean useBiometricData;

    @JsonCreator
    public CBLens() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBLens copy$default(CBLens cBLens, String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l, CBPublish cBPublish, Boolean bool5, String str2, Boolean bool6, Boolean bool7, CBBadges cBBadges, CBAnalytics cBAnalytics, List list, CBMedia cBMedia, CBInfoDrawer cBInfoDrawer, List list2, List list3, CBRanking cBRanking, CBLensPreview cBLensPreview, int i, Object obj) {
        CBLensPreview cBLensPreview2;
        CBRanking cBRanking2;
        String str3 = (i & 1) != 0 ? cBLens.lensId : str;
        Boolean bool8 = (i & 2) != 0 ? cBLens.isGeolocated : bool;
        Boolean bool9 = (i & 4) != 0 ? cBLens.isEntitlementExclusive : bool2;
        Boolean bool10 = (i & 8) != 0 ? cBLens.hasTip : bool3;
        Boolean bool11 = (i & 16) != 0 ? cBLens.shouldBeHidden : bool4;
        Long l2 = (i & 32) != 0 ? cBLens.lensUnlockedSeconds : l;
        CBPublish cBPublish2 = (i & 64) != 0 ? cBLens.publish : cBPublish;
        Boolean bool12 = (i & 128) != 0 ? cBLens.frontCameraEnabled : bool5;
        String str4 = (i & 256) != 0 ? cBLens.deeplink : str2;
        Boolean bool13 = (i & 512) != 0 ? cBLens.shouldShowShare : bool6;
        Boolean bool14 = (i & 1024) != 0 ? cBLens.useBiometricData : bool7;
        CBBadges cBBadges2 = (i & 2048) != 0 ? cBLens.badges : cBBadges;
        CBAnalytics cBAnalytics2 = (i & 4096) != 0 ? cBLens.analytics : cBAnalytics;
        List list4 = (i & 8192) != 0 ? cBLens.regions : list;
        String str5 = str3;
        CBMedia cBMedia2 = (i & 16384) != 0 ? cBLens.carouselIcon : cBMedia;
        CBInfoDrawer cBInfoDrawer2 = (i & 32768) != 0 ? cBLens.infoDrawer : cBInfoDrawer;
        List list5 = (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? cBLens.gates : list2;
        List list6 = (i & 131072) != 0 ? cBLens.affiliations : list3;
        CBRanking cBRanking3 = (i & 262144) != 0 ? cBLens.ranking : cBRanking;
        if ((i & ImageMetadata.LENS_APERTURE) != 0) {
            cBRanking2 = cBRanking3;
            cBLensPreview2 = cBLens.lensPreview;
        } else {
            cBLensPreview2 = cBLensPreview;
            cBRanking2 = cBRanking3;
        }
        return cBLens.copy(str5, bool8, bool9, bool10, bool11, l2, cBPublish2, bool12, str4, bool13, bool14, cBBadges2, cBAnalytics2, list4, cBMedia2, cBInfoDrawer2, list5, list6, cBRanking2, cBLensPreview2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLensId() {
        return this.lensId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getShouldShowShare() {
        return this.shouldShowShare;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getUseBiometricData() {
        return this.useBiometricData;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final CBBadges getBadges() {
        return this.badges;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final List<CBRegion> component14() {
        return this.regions;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CBMedia getCarouselIcon() {
        return this.carouselIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final CBInfoDrawer getInfoDrawer() {
        return this.infoDrawer;
    }

    @Nullable
    public final List<String> component17() {
        return this.gates;
    }

    @Nullable
    public final List<CBAffiliation> component18() {
        return this.affiliations;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final CBRanking getRanking() {
        return this.ranking;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsGeolocated() {
        return this.isGeolocated;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final CBLensPreview getLensPreview() {
        return this.lensPreview;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsEntitlementExclusive() {
        return this.isEntitlementExclusive;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getHasTip() {
        return this.hasTip;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getShouldBeHidden() {
        return this.shouldBeHidden;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getLensUnlockedSeconds() {
        return this.lensUnlockedSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CBPublish getPublish() {
        return this.publish;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getFrontCameraEnabled() {
        return this.frontCameraEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    @NotNull
    public final CBLens copy(@JsonProperty("lensId") @Nullable String lensId, @JsonProperty("isGeolocated") @Nullable Boolean isGeolocated, @JsonProperty("isEntitlementExclusive") @Nullable Boolean isEntitlementExclusive, @JsonProperty("hasTip") @Nullable Boolean hasTip, @JsonProperty("shouldBeHidden") @Nullable Boolean shouldBeHidden, @JsonProperty("lensUnlockedSeconds") @Nullable Long lensUnlockedSeconds, @JsonProperty("publish") @Nullable CBPublish publish, @JsonProperty("frontCameraEnabled") @Nullable Boolean frontCameraEnabled, @JsonProperty("deeplink") @Nullable String deeplink, @JsonProperty("shouldShowShare") @Nullable Boolean shouldShowShare, @JsonProperty("useBiometricData") @Nullable Boolean useBiometricData, @JsonProperty("badges") @Nullable CBBadges badges, @JsonProperty("analytics") @Nullable CBAnalytics analytics, @JsonProperty("regions") @Nullable List<CBRegion> regions, @JsonProperty("carouselIcon") @Nullable CBMedia carouselIcon, @JsonProperty("infoDrawer") @Nullable CBInfoDrawer infoDrawer, @JsonProperty("gates") @Nullable List<String> gates, @JsonProperty(PhotoPassConstants.AFFILIATIONS_KEY) @Nullable List<CBAffiliation> affiliations, @JsonProperty("ranking") @Nullable CBRanking ranking, @JsonProperty("lensPreview") @Nullable CBLensPreview lensPreview) {
        return new CBLens(lensId, isGeolocated, isEntitlementExclusive, hasTip, shouldBeHidden, lensUnlockedSeconds, publish, frontCameraEnabled, deeplink, shouldShowShare, useBiometricData, badges, analytics, regions, carouselIcon, infoDrawer, gates, affiliations, ranking, lensPreview);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBLens)) {
            return false;
        }
        CBLens cBLens = (CBLens) other;
        return Intrinsics.areEqual(this.lensId, cBLens.lensId) && Intrinsics.areEqual(this.isGeolocated, cBLens.isGeolocated) && Intrinsics.areEqual(this.isEntitlementExclusive, cBLens.isEntitlementExclusive) && Intrinsics.areEqual(this.hasTip, cBLens.hasTip) && Intrinsics.areEqual(this.shouldBeHidden, cBLens.shouldBeHidden) && Intrinsics.areEqual(this.lensUnlockedSeconds, cBLens.lensUnlockedSeconds) && Intrinsics.areEqual(this.publish, cBLens.publish) && Intrinsics.areEqual(this.frontCameraEnabled, cBLens.frontCameraEnabled) && Intrinsics.areEqual(this.deeplink, cBLens.deeplink) && Intrinsics.areEqual(this.shouldShowShare, cBLens.shouldShowShare) && Intrinsics.areEqual(this.useBiometricData, cBLens.useBiometricData) && Intrinsics.areEqual(this.badges, cBLens.badges) && Intrinsics.areEqual(this.analytics, cBLens.analytics) && Intrinsics.areEqual(this.regions, cBLens.regions) && Intrinsics.areEqual(this.carouselIcon, cBLens.carouselIcon) && Intrinsics.areEqual(this.infoDrawer, cBLens.infoDrawer) && Intrinsics.areEqual(this.gates, cBLens.gates) && Intrinsics.areEqual(this.affiliations, cBLens.affiliations) && Intrinsics.areEqual(this.ranking, cBLens.ranking) && Intrinsics.areEqual(this.lensPreview, cBLens.lensPreview);
    }

    @Nullable
    public final List<CBAffiliation> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final CBAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    public final CBBadges getBadges() {
        return this.badges;
    }

    @Nullable
    public final CBMedia getCarouselIcon() {
        return this.carouselIcon;
    }

    @Nullable
    public final String getDeeplink() {
        return this.deeplink;
    }

    @Nullable
    public final Boolean getFrontCameraEnabled() {
        return this.frontCameraEnabled;
    }

    @Nullable
    public final List<String> getGates() {
        return this.gates;
    }

    @Nullable
    public final Boolean getHasTip() {
        return this.hasTip;
    }

    @Nullable
    public final CBInfoDrawer getInfoDrawer() {
        return this.infoDrawer;
    }

    @Nullable
    public final String getLensId() {
        return this.lensId;
    }

    @Nullable
    public final CBLensPreview getLensPreview() {
        return this.lensPreview;
    }

    @Nullable
    public final Long getLensUnlockedSeconds() {
        return this.lensUnlockedSeconds;
    }

    @Nullable
    public final CBPublish getPublish() {
        return this.publish;
    }

    @Nullable
    public final CBRanking getRanking() {
        return this.ranking;
    }

    @Nullable
    public final List<CBRegion> getRegions() {
        return this.regions;
    }

    @Nullable
    public final Boolean getShouldBeHidden() {
        return this.shouldBeHidden;
    }

    @Nullable
    public final Boolean getShouldShowShare() {
        return this.shouldShowShare;
    }

    @Nullable
    public final Boolean getUseBiometricData() {
        return this.useBiometricData;
    }

    public int hashCode() {
        String str = this.lensId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isGeolocated;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isEntitlementExclusive;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.hasTip;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.shouldBeHidden;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l = this.lensUnlockedSeconds;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        CBPublish cBPublish = this.publish;
        int iHashCode7 = (iHashCode6 + (cBPublish == null ? 0 : cBPublish.hashCode())) * 31;
        Boolean bool5 = this.frontCameraEnabled;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str2 = this.deeplink;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool6 = this.shouldShowShare;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.useBiometricData;
        int iHashCode11 = (iHashCode10 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        CBBadges cBBadges = this.badges;
        int iHashCode12 = (iHashCode11 + (cBBadges == null ? 0 : cBBadges.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.analytics;
        int iHashCode13 = (iHashCode12 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        List<CBRegion> list = this.regions;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        CBMedia cBMedia = this.carouselIcon;
        int iHashCode15 = (iHashCode14 + (cBMedia == null ? 0 : cBMedia.hashCode())) * 31;
        CBInfoDrawer cBInfoDrawer = this.infoDrawer;
        int iHashCode16 = (iHashCode15 + (cBInfoDrawer == null ? 0 : cBInfoDrawer.hashCode())) * 31;
        List<String> list2 = this.gates;
        int iHashCode17 = (iHashCode16 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CBAffiliation> list3 = this.affiliations;
        int iHashCode18 = (iHashCode17 + (list3 == null ? 0 : list3.hashCode())) * 31;
        CBRanking cBRanking = this.ranking;
        int iHashCode19 = (iHashCode18 + (cBRanking == null ? 0 : cBRanking.hashCode())) * 31;
        CBLensPreview cBLensPreview = this.lensPreview;
        return iHashCode19 + (cBLensPreview != null ? cBLensPreview.hashCode() : 0);
    }

    @Nullable
    public final Boolean isEntitlementExclusive() {
        return this.isEntitlementExclusive;
    }

    @Nullable
    public final Boolean isGeolocated() {
        return this.isGeolocated;
    }

    @NotNull
    public String toString() {
        return "CBLens(lensId=" + this.lensId + ", isGeolocated=" + this.isGeolocated + ", isEntitlementExclusive=" + this.isEntitlementExclusive + ", hasTip=" + this.hasTip + ", shouldBeHidden=" + this.shouldBeHidden + ", lensUnlockedSeconds=" + this.lensUnlockedSeconds + ", publish=" + this.publish + ", frontCameraEnabled=" + this.frontCameraEnabled + ", deeplink=" + this.deeplink + ", shouldShowShare=" + this.shouldShowShare + ", useBiometricData=" + this.useBiometricData + ", badges=" + this.badges + ", analytics=" + this.analytics + ", regions=" + this.regions + ", carouselIcon=" + this.carouselIcon + ", infoDrawer=" + this.infoDrawer + ", gates=" + this.gates + ", affiliations=" + this.affiliations + ", ranking=" + this.ranking + ", lensPreview=" + this.lensPreview + ")";
    }

    @JsonCreator
    public CBLens(@JsonProperty("lensId") @Nullable String str, @JsonProperty("isGeolocated") @Nullable Boolean bool, @JsonProperty("isEntitlementExclusive") @Nullable Boolean bool2, @JsonProperty("hasTip") @Nullable Boolean bool3, @JsonProperty("shouldBeHidden") @Nullable Boolean bool4, @JsonProperty("lensUnlockedSeconds") @Nullable Long l, @JsonProperty("publish") @Nullable CBPublish cBPublish, @JsonProperty("frontCameraEnabled") @Nullable Boolean bool5, @JsonProperty("deeplink") @Nullable String str2, @JsonProperty("shouldShowShare") @Nullable Boolean bool6, @JsonProperty("useBiometricData") @Nullable Boolean bool7, @JsonProperty("badges") @Nullable CBBadges cBBadges, @JsonProperty("analytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("regions") @Nullable List<CBRegion> list, @JsonProperty("carouselIcon") @Nullable CBMedia cBMedia, @JsonProperty("infoDrawer") @Nullable CBInfoDrawer cBInfoDrawer, @JsonProperty("gates") @Nullable List<String> list2, @JsonProperty(PhotoPassConstants.AFFILIATIONS_KEY) @Nullable List<CBAffiliation> list3, @JsonProperty("ranking") @Nullable CBRanking cBRanking, @JsonProperty("lensPreview") @Nullable CBLensPreview cBLensPreview) {
        this.lensId = str;
        this.isGeolocated = bool;
        this.isEntitlementExclusive = bool2;
        this.hasTip = bool3;
        this.shouldBeHidden = bool4;
        this.lensUnlockedSeconds = l;
        this.publish = cBPublish;
        this.frontCameraEnabled = bool5;
        this.deeplink = str2;
        this.shouldShowShare = bool6;
        this.useBiometricData = bool7;
        this.badges = cBBadges;
        this.analytics = cBAnalytics;
        this.regions = list;
        this.carouselIcon = cBMedia;
        this.infoDrawer = cBInfoDrawer;
        this.gates = list2;
        this.affiliations = list3;
        this.ranking = cBRanking;
        this.lensPreview = cBLensPreview;
    }

    public /* synthetic */ CBLens(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l, CBPublish cBPublish, Boolean bool5, String str2, Boolean bool6, Boolean bool7, CBBadges cBBadges, CBAnalytics cBAnalytics, List list, CBMedia cBMedia, CBInfoDrawer cBInfoDrawer, List list2, List list3, CBRanking cBRanking, CBLensPreview cBLensPreview, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : bool3, (i & 16) != 0 ? null : bool4, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : cBPublish, (i & 128) != 0 ? null : bool5, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : bool6, (i & 1024) != 0 ? null : bool7, (i & 2048) != 0 ? null : cBBadges, (i & 4096) != 0 ? null : cBAnalytics, (i & 8192) != 0 ? null : list, (i & 16384) != 0 ? null : cBMedia, (i & 32768) != 0 ? null : cBInfoDrawer, (i & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? null : list2, (i & 131072) != 0 ? null : list3, (i & 262144) != 0 ? null : cBRanking, (i & ImageMetadata.LENS_APERTURE) != 0 ? null : cBLensPreview);
    }
}
