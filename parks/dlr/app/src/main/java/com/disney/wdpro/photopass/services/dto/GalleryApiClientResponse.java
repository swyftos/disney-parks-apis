package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse;", "", "<init>", "()V", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MetadataResponse;", "metadataResponse", "Lcom/google/common/base/p;", "getMetadataResponse", "()Lcom/google/common/base/p;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$GuestMediaResponse;", "guestMediaResponse", "getGuestMediaResponse", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$GuestAdsResponse;", "guestAdsResponse", "getGuestAdsResponse", "MetadataResponse", "GuestMediaResponse", "EncounterResponse", "MediaItemResponse", "MediaFileResponse", "GuestAdsResponse", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class GalleryApiClientResponse {

    @SerializedName("ads")
    @NotNull
    private final p<GuestAdsResponse> guestAdsResponse;

    @SerializedName("guestMedia")
    @NotNull
    private final p<GuestMediaResponse> guestMediaResponse;

    @SerializedName("metaData")
    @NotNull
    private final p<MetadataResponse> metadataResponse;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R,\u0010+\u001a\f\u0012\b\u0012\u00060)R\u00020*0(8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$EncounterResponse;", "", "<init>", "()V", "", "origPark", "Ljava/lang/String;", "getOrigPark", "()Ljava/lang/String;", "setOrigPark", "(Ljava/lang/String;)V", "encounterName", "getEncounterName", "setEncounterName", "encounterId", "getEncounterId", "setEncounterId", "park", "getPark", "setPark", "resort", "getResort", "setResort", "attraction", "getAttraction", "setAttraction", "Lcom/google/common/base/p;", "attractionId", "Lcom/google/common/base/p;", "getAttractionId", "()Lcom/google/common/base/p;", "setAttractionId", "(Lcom/google/common/base/p;)V", "", "encounterCount", "I", "getEncounterCount", "()I", "setEncounterCount", "(I)V", "", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaItemResponse;", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse;", "mediaList", "Ljava/util/List;", "getMediaList", "()Ljava/util/List;", "setMediaList", "(Ljava/util/List;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class EncounterResponse {
        public String attraction;

        @NotNull
        private p<String> attractionId;
        private int encounterCount;
        public String encounterId;
        public String encounterName;

        @SerializedName("mediaList")
        @NotNull
        private List<MediaItemResponse> mediaList;
        public String origPark;
        public String park;
        public String resort;

        public EncounterResponse() {
            p<String> pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
            this.attractionId = pVarA;
            this.mediaList = CollectionsKt.emptyList();
        }

        @NotNull
        public final String getAttraction() {
            String str = this.attraction;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("attraction");
            return null;
        }

        @NotNull
        public final p<String> getAttractionId() {
            return this.attractionId;
        }

        public final int getEncounterCount() {
            return this.encounterCount;
        }

        @NotNull
        public final String getEncounterId() {
            String str = this.encounterId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("encounterId");
            return null;
        }

        @NotNull
        public final String getEncounterName() {
            String str = this.encounterName;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("encounterName");
            return null;
        }

        @NotNull
        public final List<MediaItemResponse> getMediaList() {
            return this.mediaList;
        }

        @NotNull
        public final String getOrigPark() {
            String str = this.origPark;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("origPark");
            return null;
        }

        @NotNull
        public final String getPark() {
            String str = this.park;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("park");
            return null;
        }

        @NotNull
        public final String getResort() {
            String str = this.resort;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("resort");
            return null;
        }

        public final void setAttraction(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.attraction = str;
        }

        public final void setAttractionId(@NotNull p<String> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.attractionId = pVar;
        }

        public final void setEncounterCount(int i) {
            this.encounterCount = i;
        }

        public final void setEncounterId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.encounterId = str;
        }

        public final void setEncounterName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.encounterName = str;
        }

        public final void setMediaList(@NotNull List<MediaItemResponse> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.mediaList = list;
        }

        public final void setOrigPark(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.origPark = str;
        }

        public final void setPark(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.park = str;
        }

        public final void setResort(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.resort = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$GuestAdsResponse;", "", "<init>", "()V", "entitlementBannerType", "", "getEntitlementBannerType", "()Ljava/lang/String;", "setEntitlementBannerType", "(Ljava/lang/String;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class GuestAdsResponse {
        public String entitlementBannerType;

        @NotNull
        public final String getEntitlementBannerType() {
            String str = this.entitlementBannerType;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("entitlementBannerType");
            return null;
        }

        public final void setEntitlementBannerType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.entitlementBannerType = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$GuestMediaResponse;", "", "<init>", "()V", "encounters", "", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$EncounterResponse;", "getEncounters", "()Ljava/util/List;", "setEncounters", "(Ljava/util/List;)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class GuestMediaResponse {

        @SerializedName("encounters")
        @NotNull
        private List<EncounterResponse> encounters = CollectionsKt.emptyList();

        @NotNull
        public final List<EncounterResponse> getEncounters() {
            return this.encounters;
        }

        public final void setEncounters(@NotNull List<EncounterResponse> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.encounters = list;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaFileResponse;", "", "<init>", "()V", "", "uri", "Ljava/lang/String;", "getUri", "()Ljava/lang/String;", "setUri", "(Ljava/lang/String;)V", "Lcom/google/common/base/p;", "analyticsUri", "Lcom/google/common/base/p;", "getAnalyticsUri", "()Lcom/google/common/base/p;", "setAnalyticsUri", "(Lcom/google/common/base/p;)V", "", "width", "I", "getWidth", "()I", "setWidth", "(I)V", "height", "getHeight", "setHeight", "renditionType", "getRenditionType", "setRenditionType", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class MediaFileResponse {

        @NotNull
        private p<String> analyticsUri;
        private int height;

        @NotNull
        private String renditionType;
        public String uri;
        private int width;

        public MediaFileResponse() {
            p<String> pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
            this.analyticsUri = pVarA;
            this.renditionType = "";
        }

        @NotNull
        public final p<String> getAnalyticsUri() {
            return this.analyticsUri;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getRenditionType() {
            return this.renditionType;
        }

        @NotNull
        public final String getUri() {
            String str = this.uri;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("uri");
            return null;
        }

        public final int getWidth() {
            return this.width;
        }

        public final void setAnalyticsUri(@NotNull p<String> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.analyticsUri = pVar;
        }

        public final void setHeight(int i) {
            this.height = i;
        }

        public final void setRenditionType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.renditionType = str;
        }

        public final void setUri(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.uri = str;
        }

        public final void setWidth(int i) {
            this.width = i;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00103\u001a\b\u0012\u0004\u0012\u0002020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R(\u00106\u001a\b\u0012\u0004\u0012\u0002020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/\"\u0004\b8\u00101R(\u00109\u001a\b\u0012\u0004\u0012\u0002020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R(\u0010<\u001a\b\u0012\u0004\u0012\u0002020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010-\u001a\u0004\b=\u0010/\"\u0004\b>\u00101R(\u0010?\u001a\b\u0012\u0004\u0012\u0002020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010-\u001a\u0004\b@\u0010/\"\u0004\bA\u00101¨\u0006B"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaItemResponse;", "", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse;)V", "", "mediaId", "Ljava/lang/String;", "getMediaId", "()Ljava/lang/String;", "setMediaId", "(Ljava/lang/String;)V", "guestMediaId", "getGuestMediaId", "setGuestMediaId", "mediaCategory", "getMediaCategory", "setMediaCategory", "mediaType", "getMediaType", "setMediaType", "captureDate", "getCaptureDate", "setCaptureDate", "expirationDate", "getExpirationDate", "setExpirationDate", "", "guestEntitledToMedia", "Z", "getGuestEntitledToMedia", "()Z", "setGuestEntitledToMedia", "(Z)V", "mimeType", "getMimeType", "setMimeType", "", "subjects", "Ljava/util/List;", "getSubjects", "()Ljava/util/List;", "setSubjects", "(Ljava/util/List;)V", "Lcom/google/common/base/p;", "guestMediaModifiedDate", "Lcom/google/common/base/p;", "getGuestMediaModifiedDate", "()Lcom/google/common/base/p;", "setGuestMediaModifiedDate", "(Lcom/google/common/base/p;)V", "Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MediaFileResponse;", "mediaThumbResponse", "getMediaThumbResponse", "setMediaThumbResponse", "mediaMediumResponse", "getMediaMediumResponse", "setMediaMediumResponse", "mediaBaseResponse", "getMediaBaseResponse", "setMediaBaseResponse", "artCardThumbResponse", "getArtCardThumbResponse", "setArtCardThumbResponse", "artCardMediumResponse", "getArtCardMediumResponse", "setArtCardMediumResponse", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public final class MediaItemResponse {

        @SerializedName("artCardMedium")
        @NotNull
        private p<MediaFileResponse> artCardMediumResponse;

        @SerializedName("artCardThumb")
        @NotNull
        private p<MediaFileResponse> artCardThumbResponse;
        public String captureDate;
        public String expirationDate;
        private boolean guestEntitledToMedia;
        public String guestMediaId;

        @NotNull
        private p<String> guestMediaModifiedDate;

        @SerializedName("mediaBase")
        @NotNull
        private p<MediaFileResponse> mediaBaseResponse;
        public String mediaCategory;
        public String mediaId;

        @SerializedName("mediaMedium")
        @NotNull
        private p<MediaFileResponse> mediaMediumResponse;

        @SerializedName("mediaThumb")
        @NotNull
        private p<MediaFileResponse> mediaThumbResponse;
        public String mediaType;
        public String mimeType;

        @NotNull
        private List<String> subjects = CollectionsKt.emptyList();

        public MediaItemResponse() {
            p<String> pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
            this.guestMediaModifiedDate = pVarA;
            p<MediaFileResponse> pVarA2 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
            this.mediaThumbResponse = pVarA2;
            p<MediaFileResponse> pVarA3 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
            this.mediaMediumResponse = pVarA3;
            p<MediaFileResponse> pVarA4 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA4, "absent(...)");
            this.mediaBaseResponse = pVarA4;
            p<MediaFileResponse> pVarA5 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA5, "absent(...)");
            this.artCardThumbResponse = pVarA5;
            p<MediaFileResponse> pVarA6 = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA6, "absent(...)");
            this.artCardMediumResponse = pVarA6;
        }

        @NotNull
        public final p<MediaFileResponse> getArtCardMediumResponse() {
            return this.artCardMediumResponse;
        }

        @NotNull
        public final p<MediaFileResponse> getArtCardThumbResponse() {
            return this.artCardThumbResponse;
        }

        @NotNull
        public final String getCaptureDate() {
            String str = this.captureDate;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("captureDate");
            return null;
        }

        @NotNull
        public final String getExpirationDate() {
            String str = this.expirationDate;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("expirationDate");
            return null;
        }

        public final boolean getGuestEntitledToMedia() {
            return this.guestEntitledToMedia;
        }

        @NotNull
        public final String getGuestMediaId() {
            String str = this.guestMediaId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("guestMediaId");
            return null;
        }

        @NotNull
        public final p<String> getGuestMediaModifiedDate() {
            return this.guestMediaModifiedDate;
        }

        @NotNull
        public final p<MediaFileResponse> getMediaBaseResponse() {
            return this.mediaBaseResponse;
        }

        @NotNull
        public final String getMediaCategory() {
            String str = this.mediaCategory;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mediaCategory");
            return null;
        }

        @NotNull
        public final String getMediaId() {
            String str = this.mediaId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mediaId");
            return null;
        }

        @NotNull
        public final p<MediaFileResponse> getMediaMediumResponse() {
            return this.mediaMediumResponse;
        }

        @NotNull
        public final p<MediaFileResponse> getMediaThumbResponse() {
            return this.mediaThumbResponse;
        }

        @NotNull
        public final String getMediaType() {
            String str = this.mediaType;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mediaType");
            return null;
        }

        @NotNull
        public final String getMimeType() {
            String str = this.mimeType;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mimeType");
            return null;
        }

        @NotNull
        public final List<String> getSubjects() {
            return this.subjects;
        }

        public final void setArtCardMediumResponse(@NotNull p<MediaFileResponse> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.artCardMediumResponse = pVar;
        }

        public final void setArtCardThumbResponse(@NotNull p<MediaFileResponse> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.artCardThumbResponse = pVar;
        }

        public final void setCaptureDate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.captureDate = str;
        }

        public final void setExpirationDate(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.expirationDate = str;
        }

        public final void setGuestEntitledToMedia(boolean z) {
            this.guestEntitledToMedia = z;
        }

        public final void setGuestMediaId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.guestMediaId = str;
        }

        public final void setGuestMediaModifiedDate(@NotNull p<String> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.guestMediaModifiedDate = pVar;
        }

        public final void setMediaBaseResponse(@NotNull p<MediaFileResponse> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.mediaBaseResponse = pVar;
        }

        public final void setMediaCategory(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mediaCategory = str;
        }

        public final void setMediaId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mediaId = str;
        }

        public final void setMediaMediumResponse(@NotNull p<MediaFileResponse> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.mediaMediumResponse = pVar;
        }

        public final void setMediaThumbResponse(@NotNull p<MediaFileResponse> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.mediaThumbResponse = pVar;
        }

        public final void setMediaType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mediaType = str;
        }

        public final void setMimeType(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mimeType = str;
        }

        public final void setSubjects(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.subjects = list;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/GalleryApiClientResponse$MetadataResponse;", "", "<init>", "()V", "", "", "resorts", "Ljava/util/List;", "getResorts", "()Ljava/util/List;", "setResorts", "(Ljava/util/List;)V", "parks", "getParks", "setParks", "encounters", "getEncounters", "setEncounters", "Lcom/google/common/base/p;", "lastCapture", "Lcom/google/common/base/p;", "getLastCapture", "()Lcom/google/common/base/p;", "setLastCapture", "(Lcom/google/common/base/p;)V", "", "hasOwnedMedia", "Z", "getHasOwnedMedia", "()Z", "setHasOwnedMedia", "(Z)V", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class MetadataResponse {
        private boolean hasOwnedMedia;

        @NotNull
        private p<String> lastCapture;

        @NotNull
        private List<String> resorts = CollectionsKt.emptyList();

        @NotNull
        private List<String> parks = CollectionsKt.emptyList();

        @NotNull
        private List<String> encounters = CollectionsKt.emptyList();

        public MetadataResponse() {
            p<String> pVarA = p.a();
            Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
            this.lastCapture = pVarA;
        }

        @NotNull
        public final List<String> getEncounters() {
            return this.encounters;
        }

        public final boolean getHasOwnedMedia() {
            return this.hasOwnedMedia;
        }

        @NotNull
        public final p<String> getLastCapture() {
            return this.lastCapture;
        }

        @NotNull
        public final List<String> getParks() {
            return this.parks;
        }

        @NotNull
        public final List<String> getResorts() {
            return this.resorts;
        }

        public final void setEncounters(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.encounters = list;
        }

        public final void setHasOwnedMedia(boolean z) {
            this.hasOwnedMedia = z;
        }

        public final void setLastCapture(@NotNull p<String> pVar) {
            Intrinsics.checkNotNullParameter(pVar, "<set-?>");
            this.lastCapture = pVar;
        }

        public final void setParks(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.parks = list;
        }

        public final void setResorts(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.resorts = list;
        }
    }

    public GalleryApiClientResponse() {
        p<MetadataResponse> pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        this.metadataResponse = pVarA;
        p<GuestMediaResponse> pVarA2 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        this.guestMediaResponse = pVarA2;
        p<GuestAdsResponse> pVarA3 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
        this.guestAdsResponse = pVarA3;
    }

    @NotNull
    public final p<GuestAdsResponse> getGuestAdsResponse() {
        return this.guestAdsResponse;
    }

    @NotNull
    public final p<GuestMediaResponse> getGuestMediaResponse() {
        return this.guestMediaResponse;
    }

    @NotNull
    public final p<MetadataResponse> getMetadataResponse() {
        return this.metadataResponse;
    }
}
