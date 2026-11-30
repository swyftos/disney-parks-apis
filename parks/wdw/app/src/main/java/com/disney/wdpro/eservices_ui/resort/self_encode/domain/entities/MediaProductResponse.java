package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J±\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaProductResponse;", "", "assignmentDateTime", "", "createData", c.EXTERNAL_NUMBER, "displayExternalNumber", c.PUBLIC_ID, "productId", "secondaryState", "associatedGuest", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/AssociatedGuest;", "state", "xbandId", "xbandOwnerId", "firmwareChangeLod", c.CATEGORY, "image", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/BandImage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/AssociatedGuest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/BandImage;)V", "getAssignmentDateTime", "()Ljava/lang/String;", "getCreateData", "getExternalNumber", "getDisplayExternalNumber", "getPublicId", "getProductId", "getSecondaryState", "getAssociatedGuest", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/AssociatedGuest;", "getState", "getXbandId", "getXbandOwnerId", "getFirmwareChangeLod", "getCategory", "getImage", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/BandImage;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class MediaProductResponse {

    @Nullable
    private final String assignmentDateTime;

    @Nullable
    private final AssociatedGuest associatedGuest;

    @Nullable
    private final String category;

    @Nullable
    private final String createData;

    @Nullable
    private final String displayExternalNumber;

    @Nullable
    private final String externalNumber;

    @Nullable
    private final String firmwareChangeLod;

    @Nullable
    private final BandImage image;

    @Nullable
    private final String productId;

    @Nullable
    private final String publicId;

    @Nullable
    private final String secondaryState;

    @Nullable
    private final String state;

    @Nullable
    private final String xbandId;

    @Nullable
    private final String xbandOwnerId;

    public MediaProductResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public static /* synthetic */ MediaProductResponse copy$default(MediaProductResponse mediaProductResponse, String str, String str2, String str3, String str4, String str5, String str6, String str7, AssociatedGuest associatedGuest, String str8, String str9, String str10, String str11, String str12, BandImage bandImage, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = mediaProductResponse.getAssignmentDateTime();
        }
        return mediaProductResponse.copy(str, (i & 2) != 0 ? mediaProductResponse.getCreateData() : str2, (i & 4) != 0 ? mediaProductResponse.getExternalNumber() : str3, (i & 8) != 0 ? mediaProductResponse.getDisplayExternalNumber() : str4, (i & 16) != 0 ? mediaProductResponse.getPublicId() : str5, (i & 32) != 0 ? mediaProductResponse.getProductId() : str6, (i & 64) != 0 ? mediaProductResponse.getSecondaryState() : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? mediaProductResponse.getAssociatedGuest() : associatedGuest, (i & 256) != 0 ? mediaProductResponse.getState() : str8, (i & 512) != 0 ? mediaProductResponse.getXbandId() : str9, (i & 1024) != 0 ? mediaProductResponse.getXbandOwnerId() : str10, (i & 2048) != 0 ? mediaProductResponse.getFirmwareChangeLod() : str11, (i & 4096) != 0 ? mediaProductResponse.getCategory() : str12, (i & 8192) != 0 ? mediaProductResponse.getImage() : bandImage);
    }

    @Nullable
    public final String component1() {
        return getAssignmentDateTime();
    }

    @Nullable
    public final String component10() {
        return getXbandId();
    }

    @Nullable
    public final String component11() {
        return getXbandOwnerId();
    }

    @Nullable
    public final String component12() {
        return getFirmwareChangeLod();
    }

    @Nullable
    public final String component13() {
        return getCategory();
    }

    @Nullable
    public final BandImage component14() {
        return getImage();
    }

    @Nullable
    public final String component2() {
        return getCreateData();
    }

    @Nullable
    public final String component3() {
        return getExternalNumber();
    }

    @Nullable
    public final String component4() {
        return getDisplayExternalNumber();
    }

    @Nullable
    public final String component5() {
        return getPublicId();
    }

    @Nullable
    public final String component6() {
        return getProductId();
    }

    @Nullable
    public final String component7() {
        return getSecondaryState();
    }

    @Nullable
    public final AssociatedGuest component8() {
        return getAssociatedGuest();
    }

    @Nullable
    public final String component9() {
        return getState();
    }

    @NotNull
    public final MediaProductResponse copy(@Nullable String assignmentDateTime, @Nullable String createData, @Nullable String externalNumber, @Nullable String displayExternalNumber, @Nullable String publicId, @Nullable String productId, @Nullable String secondaryState, @Nullable AssociatedGuest associatedGuest, @Nullable String state, @Nullable String xbandId, @Nullable String xbandOwnerId, @Nullable String firmwareChangeLod, @Nullable String category, @Nullable BandImage image) {
        return new MediaProductResponse(assignmentDateTime, createData, externalNumber, displayExternalNumber, publicId, productId, secondaryState, associatedGuest, state, xbandId, xbandOwnerId, firmwareChangeLod, category, image);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaProductResponse)) {
            return false;
        }
        MediaProductResponse mediaProductResponse = (MediaProductResponse) other;
        return Intrinsics.areEqual(getAssignmentDateTime(), mediaProductResponse.getAssignmentDateTime()) && Intrinsics.areEqual(getCreateData(), mediaProductResponse.getCreateData()) && Intrinsics.areEqual(getExternalNumber(), mediaProductResponse.getExternalNumber()) && Intrinsics.areEqual(getDisplayExternalNumber(), mediaProductResponse.getDisplayExternalNumber()) && Intrinsics.areEqual(getPublicId(), mediaProductResponse.getPublicId()) && Intrinsics.areEqual(getProductId(), mediaProductResponse.getProductId()) && Intrinsics.areEqual(getSecondaryState(), mediaProductResponse.getSecondaryState()) && Intrinsics.areEqual(getAssociatedGuest(), mediaProductResponse.getAssociatedGuest()) && Intrinsics.areEqual(getState(), mediaProductResponse.getState()) && Intrinsics.areEqual(getXbandId(), mediaProductResponse.getXbandId()) && Intrinsics.areEqual(getXbandOwnerId(), mediaProductResponse.getXbandOwnerId()) && Intrinsics.areEqual(getFirmwareChangeLod(), mediaProductResponse.getFirmwareChangeLod()) && Intrinsics.areEqual(getCategory(), mediaProductResponse.getCategory()) && Intrinsics.areEqual(getImage(), mediaProductResponse.getImage());
    }

    @Nullable
    public String getAssignmentDateTime() {
        return this.assignmentDateTime;
    }

    @Nullable
    public AssociatedGuest getAssociatedGuest() {
        return this.associatedGuest;
    }

    @Nullable
    public String getCategory() {
        return this.category;
    }

    @Nullable
    public String getCreateData() {
        return this.createData;
    }

    @Nullable
    public String getDisplayExternalNumber() {
        return this.displayExternalNumber;
    }

    @Nullable
    public String getExternalNumber() {
        return this.externalNumber;
    }

    @Nullable
    public String getFirmwareChangeLod() {
        return this.firmwareChangeLod;
    }

    @Nullable
    public BandImage getImage() {
        return this.image;
    }

    @Nullable
    public String getProductId() {
        return this.productId;
    }

    @Nullable
    public String getPublicId() {
        return this.publicId;
    }

    @Nullable
    public String getSecondaryState() {
        return this.secondaryState;
    }

    @Nullable
    public String getState() {
        return this.state;
    }

    @Nullable
    public String getXbandId() {
        return this.xbandId;
    }

    @Nullable
    public String getXbandOwnerId() {
        return this.xbandOwnerId;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((getAssignmentDateTime() == null ? 0 : getAssignmentDateTime().hashCode()) * 31) + (getCreateData() == null ? 0 : getCreateData().hashCode())) * 31) + (getExternalNumber() == null ? 0 : getExternalNumber().hashCode())) * 31) + (getDisplayExternalNumber() == null ? 0 : getDisplayExternalNumber().hashCode())) * 31) + (getPublicId() == null ? 0 : getPublicId().hashCode())) * 31) + (getProductId() == null ? 0 : getProductId().hashCode())) * 31) + (getSecondaryState() == null ? 0 : getSecondaryState().hashCode())) * 31) + (getAssociatedGuest() == null ? 0 : getAssociatedGuest().hashCode())) * 31) + (getState() == null ? 0 : getState().hashCode())) * 31) + (getXbandId() == null ? 0 : getXbandId().hashCode())) * 31) + (getXbandOwnerId() == null ? 0 : getXbandOwnerId().hashCode())) * 31) + (getFirmwareChangeLod() == null ? 0 : getFirmwareChangeLod().hashCode())) * 31) + (getCategory() == null ? 0 : getCategory().hashCode())) * 31) + (getImage() != null ? getImage().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaProductResponse(assignmentDateTime=" + getAssignmentDateTime() + ", createData=" + getCreateData() + ", externalNumber=" + getExternalNumber() + ", displayExternalNumber=" + getDisplayExternalNumber() + ", publicId=" + getPublicId() + ", productId=" + getProductId() + ", secondaryState=" + getSecondaryState() + ", associatedGuest=" + getAssociatedGuest() + ", state=" + getState() + ", xbandId=" + getXbandId() + ", xbandOwnerId=" + getXbandOwnerId() + ", firmwareChangeLod=" + getFirmwareChangeLod() + ", category=" + getCategory() + ", image=" + getImage() + ")";
    }

    public MediaProductResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable AssociatedGuest associatedGuest, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable BandImage bandImage) {
        this.assignmentDateTime = str;
        this.createData = str2;
        this.externalNumber = str3;
        this.displayExternalNumber = str4;
        this.publicId = str5;
        this.productId = str6;
        this.secondaryState = str7;
        this.associatedGuest = associatedGuest;
        this.state = str8;
        this.xbandId = str9;
        this.xbandOwnerId = str10;
        this.firmwareChangeLod = str11;
        this.category = str12;
        this.image = bandImage;
    }

    public /* synthetic */ MediaProductResponse(String str, String str2, String str3, String str4, String str5, String str6, String str7, AssociatedGuest associatedGuest, String str8, String str9, String str10, String str11, String str12, BandImage bandImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : associatedGuest, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : bandImage);
    }
}
