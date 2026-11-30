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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosScreen;", "Ljava/io/Serializable;", "header", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "items", "", "Lcom/disney/wdpro/photopass/services/dto/CBMissingPhotosItem;", "screenAnalytics", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "screenTitle", PhotoPassConstants.EXPIRATION_VERSION_PATH, "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;)V", "getHeader", "()Lcom/disney/wdpro/photopass/services/dto/CBText;", "getItems", "()Ljava/util/List;", "getScreenAnalytics", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getScreenTitle", "getV2", "()Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class CBMissingPhotosScreen implements Serializable {

    @Nullable
    private final CBText header;

    @Nullable
    private final List<CBMissingPhotosItem> items;

    @Nullable
    private final CBAnalytics screenAnalytics;

    @Nullable
    private final CBText screenTitle;

    @Nullable
    private final CBHelpScreenV2 v2;

    @JsonCreator
    public CBMissingPhotosScreen() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CBMissingPhotosScreen copy$default(CBMissingPhotosScreen cBMissingPhotosScreen, CBText cBText, List list, CBAnalytics cBAnalytics, CBText cBText2, CBHelpScreenV2 cBHelpScreenV2, int i, Object obj) {
        if ((i & 1) != 0) {
            cBText = cBMissingPhotosScreen.header;
        }
        if ((i & 2) != 0) {
            list = cBMissingPhotosScreen.items;
        }
        if ((i & 4) != 0) {
            cBAnalytics = cBMissingPhotosScreen.screenAnalytics;
        }
        if ((i & 8) != 0) {
            cBText2 = cBMissingPhotosScreen.screenTitle;
        }
        if ((i & 16) != 0) {
            cBHelpScreenV2 = cBMissingPhotosScreen.v2;
        }
        CBHelpScreenV2 cBHelpScreenV3 = cBHelpScreenV2;
        CBAnalytics cBAnalytics2 = cBAnalytics;
        return cBMissingPhotosScreen.copy(cBText, list, cBAnalytics2, cBText2, cBHelpScreenV3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    public final List<CBMissingPhotosItem> component2() {
        return this.items;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CBHelpScreenV2 getV2() {
        return this.v2;
    }

    @NotNull
    public final CBMissingPhotosScreen copy(@JsonProperty("header") @Nullable CBText header, @JsonProperty("items") @Nullable List<CBMissingPhotosItem> items, @JsonProperty("screenAnalytics") @Nullable CBAnalytics screenAnalytics, @JsonProperty("screenTitle") @Nullable CBText screenTitle, @JsonProperty(PhotoPassConstants.EXPIRATION_VERSION_PATH) @Nullable CBHelpScreenV2 v2) {
        return new CBMissingPhotosScreen(header, items, screenAnalytics, screenTitle, v2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CBMissingPhotosScreen)) {
            return false;
        }
        CBMissingPhotosScreen cBMissingPhotosScreen = (CBMissingPhotosScreen) other;
        return Intrinsics.areEqual(this.header, cBMissingPhotosScreen.header) && Intrinsics.areEqual(this.items, cBMissingPhotosScreen.items) && Intrinsics.areEqual(this.screenAnalytics, cBMissingPhotosScreen.screenAnalytics) && Intrinsics.areEqual(this.screenTitle, cBMissingPhotosScreen.screenTitle) && Intrinsics.areEqual(this.v2, cBMissingPhotosScreen.v2);
    }

    @Nullable
    public final CBText getHeader() {
        return this.header;
    }

    @Nullable
    public final List<CBMissingPhotosItem> getItems() {
        return this.items;
    }

    @Nullable
    public final CBAnalytics getScreenAnalytics() {
        return this.screenAnalytics;
    }

    @Nullable
    public final CBText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final CBHelpScreenV2 getV2() {
        return this.v2;
    }

    public int hashCode() {
        CBText cBText = this.header;
        int iHashCode = (cBText == null ? 0 : cBText.hashCode()) * 31;
        List<CBMissingPhotosItem> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CBAnalytics cBAnalytics = this.screenAnalytics;
        int iHashCode3 = (iHashCode2 + (cBAnalytics == null ? 0 : cBAnalytics.hashCode())) * 31;
        CBText cBText2 = this.screenTitle;
        int iHashCode4 = (iHashCode3 + (cBText2 == null ? 0 : cBText2.hashCode())) * 31;
        CBHelpScreenV2 cBHelpScreenV2 = this.v2;
        return iHashCode4 + (cBHelpScreenV2 != null ? cBHelpScreenV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CBMissingPhotosScreen(header=" + this.header + ", items=" + this.items + ", screenAnalytics=" + this.screenAnalytics + ", screenTitle=" + this.screenTitle + ", v2=" + this.v2 + ")";
    }

    @JsonCreator
    public CBMissingPhotosScreen(@JsonProperty("header") @Nullable CBText cBText, @JsonProperty("items") @Nullable List<CBMissingPhotosItem> list, @JsonProperty("screenAnalytics") @Nullable CBAnalytics cBAnalytics, @JsonProperty("screenTitle") @Nullable CBText cBText2, @JsonProperty(PhotoPassConstants.EXPIRATION_VERSION_PATH) @Nullable CBHelpScreenV2 cBHelpScreenV2) {
        this.header = cBText;
        this.items = list;
        this.screenAnalytics = cBAnalytics;
        this.screenTitle = cBText2;
        this.v2 = cBHelpScreenV2;
    }

    public /* synthetic */ CBMissingPhotosScreen(CBText cBText, List list, CBAnalytics cBAnalytics, CBText cBText2, CBHelpScreenV2 cBHelpScreenV2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cBText, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : cBAnalytics, (i & 8) != 0 ? null : cBText2, (i & 16) != 0 ? null : cBHelpScreenV2);
    }
}
