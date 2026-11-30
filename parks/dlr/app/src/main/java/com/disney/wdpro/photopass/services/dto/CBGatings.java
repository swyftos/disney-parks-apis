package com.disney.wdpro.photopass.services.dto;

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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003Ju\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBGatings;", "Ljava/io/Serializable;", "location", "Lcom/disney/wdpro/photopass/services/dto/CBGating;", "underage", "consent", "entitlements", "Lcom/disney/wdpro/photopass/services/dto/CBEntitlements;", "errorMessage", "Lcom/disney/wdpro/photopass/services/dto/CBGatingErrorMessage;", "bipaRestrictedLocationRegions", "", "Lcom/disney/wdpro/photopass/services/dto/CBRegion;", "gates", "Lcom/disney/wdpro/photopass/services/dto/CBGate;", "genericLensIcon", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBGating;Lcom/disney/wdpro/photopass/services/dto/CBGating;Lcom/disney/wdpro/photopass/services/dto/CBGating;Lcom/disney/wdpro/photopass/services/dto/CBEntitlements;Lcom/disney/wdpro/photopass/services/dto/CBGatingErrorMessage;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBMedia;)V", "getLocation", "()Lcom/disney/wdpro/photopass/services/dto/CBGating;", "getUnderage", "getConsent", "getEntitlements", "()Lcom/disney/wdpro/photopass/services/dto/CBEntitlements;", "getErrorMessage", "()Lcom/disney/wdpro/photopass/services/dto/CBGatingErrorMessage;", "getBipaRestrictedLocationRegions", "()Ljava/util/List;", "getGates", "getGenericLensIcon", "()Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBGatings implements Serializable {

    @Nullable
    private final List<CBRegion> bipaRestrictedLocationRegions;

    @Nullable
    private final CBGating consent;

    @Nullable
    private final CBEntitlements entitlements;

    @Nullable
    private final CBGatingErrorMessage errorMessage;

    @Nullable
    private final List<CBGate> gates;

    @Nullable
    private final CBMedia genericLensIcon;

    @Nullable
    private final CBGating location;

    @Nullable
    private final CBGating underage;

    @JsonCreator
    public CBGatings() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBGatings copy$default(CBGatings cBGatings, CBGating cBGating, CBGating cBGating2, CBGating cBGating3, CBEntitlements cBEntitlements, CBGatingErrorMessage cBGatingErrorMessage, List list, List list2, CBMedia cBMedia, int i, Object obj) {
        if ((i & 1) != 0) {
            cBGating = cBGatings.location;
        }
        if ((i & 2) != 0) {
            cBGating2 = cBGatings.underage;
        }
        if ((i & 4) != 0) {
            cBGating3 = cBGatings.consent;
        }
        if ((i & 8) != 0) {
            cBEntitlements = cBGatings.entitlements;
        }
        if ((i & 16) != 0) {
            cBGatingErrorMessage = cBGatings.errorMessage;
        }
        if ((i & 32) != 0) {
            list = cBGatings.bipaRestrictedLocationRegions;
        }
        if ((i & 64) != 0) {
            list2 = cBGatings.gates;
        }
        if ((i & 128) != 0) {
            cBMedia = cBGatings.genericLensIcon;
        }
        List list3 = list2;
        CBMedia cBMedia2 = cBMedia;
        CBGatingErrorMessage cBGatingErrorMessage2 = cBGatingErrorMessage;
        List list4 = list;
        return cBGatings.copy(cBGating, cBGating2, cBGating3, cBEntitlements, cBGatingErrorMessage2, list4, list3, cBMedia2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBGating getLocation() {
        return this.location;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CBGating getUnderage() {
        return this.underage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBGating getConsent() {
        return this.consent;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBEntitlements getEntitlements() {
        return this.entitlements;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBGatingErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final List<CBRegion> component6() {
        return this.bipaRestrictedLocationRegions;
    }

    @Nullable
    public final List<CBGate> component7() {
        return this.gates;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CBMedia getGenericLensIcon() {
        return this.genericLensIcon;
    }

    @NotNull
    public final CBGatings copy(@JsonProperty("location") @Nullable CBGating location, @JsonProperty("underage") @Nullable CBGating underage, @JsonProperty("consent") @Nullable CBGating consent, @JsonProperty("entitlements") @Nullable CBEntitlements entitlements, @JsonProperty("errorMessage") @Nullable CBGatingErrorMessage errorMessage, @JsonProperty("bipaRestrictedLocationRegions") @Nullable List<CBRegion> bipaRestrictedLocationRegions, @JsonProperty("gates") @Nullable List<CBGate> gates, @JsonProperty("genericLensIcon") @Nullable CBMedia genericLensIcon) {
        return new CBGatings(location, underage, consent, entitlements, errorMessage, bipaRestrictedLocationRegions, gates, genericLensIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBGatings)) {
            return false;
        }
        CBGatings cBGatings = (CBGatings) other;
        return Intrinsics.areEqual(this.location, cBGatings.location) && Intrinsics.areEqual(this.underage, cBGatings.underage) && Intrinsics.areEqual(this.consent, cBGatings.consent) && Intrinsics.areEqual(this.entitlements, cBGatings.entitlements) && Intrinsics.areEqual(this.errorMessage, cBGatings.errorMessage) && Intrinsics.areEqual(this.bipaRestrictedLocationRegions, cBGatings.bipaRestrictedLocationRegions) && Intrinsics.areEqual(this.gates, cBGatings.gates) && Intrinsics.areEqual(this.genericLensIcon, cBGatings.genericLensIcon);
    }

    @Nullable
    public final List<CBRegion> getBipaRestrictedLocationRegions() {
        return this.bipaRestrictedLocationRegions;
    }

    @Nullable
    public final CBGating getConsent() {
        return this.consent;
    }

    @Nullable
    public final CBEntitlements getEntitlements() {
        return this.entitlements;
    }

    @Nullable
    public final CBGatingErrorMessage getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final List<CBGate> getGates() {
        return this.gates;
    }

    @Nullable
    public final CBMedia getGenericLensIcon() {
        return this.genericLensIcon;
    }

    @Nullable
    public final CBGating getLocation() {
        return this.location;
    }

    @Nullable
    public final CBGating getUnderage() {
        return this.underage;
    }

    public int hashCode() {
        CBGating cBGating = this.location;
        int iHashCode = (cBGating == null ? 0 : cBGating.hashCode()) * 31;
        CBGating cBGating2 = this.underage;
        int iHashCode2 = (iHashCode + (cBGating2 == null ? 0 : cBGating2.hashCode())) * 31;
        CBGating cBGating3 = this.consent;
        int iHashCode3 = (iHashCode2 + (cBGating3 == null ? 0 : cBGating3.hashCode())) * 31;
        CBEntitlements cBEntitlements = this.entitlements;
        int iHashCode4 = (iHashCode3 + (cBEntitlements == null ? 0 : cBEntitlements.hashCode())) * 31;
        CBGatingErrorMessage cBGatingErrorMessage = this.errorMessage;
        int iHashCode5 = (iHashCode4 + (cBGatingErrorMessage == null ? 0 : cBGatingErrorMessage.hashCode())) * 31;
        List<CBRegion> list = this.bipaRestrictedLocationRegions;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<CBGate> list2 = this.gates;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CBMedia cBMedia = this.genericLensIcon;
        return iHashCode7 + (cBMedia != null ? cBMedia.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBGatings(location=" + this.location + ", underage=" + this.underage + ", consent=" + this.consent + ", entitlements=" + this.entitlements + ", errorMessage=" + this.errorMessage + ", bipaRestrictedLocationRegions=" + this.bipaRestrictedLocationRegions + ", gates=" + this.gates + ", genericLensIcon=" + this.genericLensIcon + ")";
    }

    @JsonCreator
    public CBGatings(@JsonProperty("location") @Nullable CBGating cBGating, @JsonProperty("underage") @Nullable CBGating cBGating2, @JsonProperty("consent") @Nullable CBGating cBGating3, @JsonProperty("entitlements") @Nullable CBEntitlements cBEntitlements, @JsonProperty("errorMessage") @Nullable CBGatingErrorMessage cBGatingErrorMessage, @JsonProperty("bipaRestrictedLocationRegions") @Nullable List<CBRegion> list, @JsonProperty("gates") @Nullable List<CBGate> list2, @JsonProperty("genericLensIcon") @Nullable CBMedia cBMedia) {
        this.location = cBGating;
        this.underage = cBGating2;
        this.consent = cBGating3;
        this.entitlements = cBEntitlements;
        this.errorMessage = cBGatingErrorMessage;
        this.bipaRestrictedLocationRegions = list;
        this.gates = list2;
        this.genericLensIcon = cBMedia;
    }

    public /* synthetic */ CBGatings(CBGating cBGating, CBGating cBGating2, CBGating cBGating3, CBEntitlements cBEntitlements, CBGatingErrorMessage cBGatingErrorMessage, List list, List list2, CBMedia cBMedia, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBGating, (i & 2) != 0 ? null : cBGating2, (i & 4) != 0 ? null : cBGating3, (i & 8) != 0 ? null : cBEntitlements, (i & 16) != 0 ? null : cBGatingErrorMessage, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : cBMedia);
    }
}
