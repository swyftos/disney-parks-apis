package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0010HÆ\u0003J«\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u00109\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%¨\u0006>"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/MediaItem;", "", "mediaId", "", "guestMediaId", "mediaCategory", "mediaType", "mimeType", "captureDate", "Ljava/util/Date;", "expirationDate", "guestEntitledToMedia", "", "subjects", "", "mediaThumb", "Lcom/disney/wdpro/photopass/services/model/MediaData;", "mediaMedium", "mediaBase", "artCardThumb", "artCardMedium", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/util/List;Lcom/disney/wdpro/photopass/services/model/MediaData;Lcom/disney/wdpro/photopass/services/model/MediaData;Lcom/disney/wdpro/photopass/services/model/MediaData;Lcom/disney/wdpro/photopass/services/model/MediaData;Lcom/disney/wdpro/photopass/services/model/MediaData;)V", "getMediaId", "()Ljava/lang/String;", "getGuestMediaId", "getMediaCategory", "getMediaType", "getMimeType", "getCaptureDate", "()Ljava/util/Date;", "getExpirationDate", "getGuestEntitledToMedia", "()Z", "getSubjects", "()Ljava/util/List;", "getMediaThumb", "()Lcom/disney/wdpro/photopass/services/model/MediaData;", "getMediaMedium", "getMediaBase", "getArtCardThumb", "getArtCardMedium", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MediaItem {

    @Nullable
    private final MediaData artCardMedium;

    @Nullable
    private final MediaData artCardThumb;

    @Nullable
    private final Date captureDate;

    @Nullable
    private final Date expirationDate;
    private final boolean guestEntitledToMedia;

    @NotNull
    private final String guestMediaId;

    @Nullable
    private final MediaData mediaBase;

    @NotNull
    private final String mediaCategory;

    @NotNull
    private final String mediaId;

    @Nullable
    private final MediaData mediaMedium;

    @Nullable
    private final MediaData mediaThumb;

    @NotNull
    private final String mediaType;

    @Nullable
    private final String mimeType;

    @NotNull
    private final List<String> subjects;

    public MediaItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable Date date, @Nullable Date date2, boolean z, @NotNull List<String> list, @Nullable MediaData mediaData, @Nullable MediaData mediaData2, @Nullable MediaData mediaData3, @Nullable MediaData mediaData4, @Nullable MediaData mediaData5) {
        Intrinsics.checkNotNullParameter(str, "mediaId");
        Intrinsics.checkNotNullParameter(str2, "guestMediaId");
        Intrinsics.checkNotNullParameter(str3, "mediaCategory");
        Intrinsics.checkNotNullParameter(str4, "mediaType");
        Intrinsics.checkNotNullParameter(list, "subjects");
        this.mediaId = str;
        this.guestMediaId = str2;
        this.mediaCategory = str3;
        this.mediaType = str4;
        this.mimeType = str5;
        this.captureDate = date;
        this.expirationDate = date2;
        this.guestEntitledToMedia = z;
        this.subjects = list;
        this.mediaThumb = mediaData;
        this.mediaMedium = mediaData2;
        this.mediaBase = mediaData3;
        this.artCardThumb = mediaData4;
        this.artCardMedium = mediaData5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MediaData getMediaThumb() {
        return this.mediaThumb;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MediaData getMediaMedium() {
        return this.mediaMedium;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MediaData getMediaBase() {
        return this.mediaBase;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MediaData getArtCardThumb() {
        return this.artCardThumb;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final MediaData getArtCardMedium() {
        return this.artCardMedium;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMediaCategory() {
        return this.mediaCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    public final List<String> component9() {
        return this.subjects;
    }

    @NotNull
    public final MediaItem copy(@NotNull String mediaId, @NotNull String guestMediaId, @NotNull String mediaCategory, @NotNull String mediaType, @Nullable String mimeType, @Nullable Date captureDate, @Nullable Date expirationDate, boolean guestEntitledToMedia, @NotNull List<String> subjects, @Nullable MediaData mediaThumb, @Nullable MediaData mediaMedium, @Nullable MediaData mediaBase, @Nullable MediaData artCardThumb, @Nullable MediaData artCardMedium) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(guestMediaId, "guestMediaId");
        Intrinsics.checkNotNullParameter(mediaCategory, "mediaCategory");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        return new MediaItem(mediaId, guestMediaId, mediaCategory, mediaType, mimeType, captureDate, expirationDate, guestEntitledToMedia, subjects, mediaThumb, mediaMedium, mediaBase, artCardThumb, artCardMedium);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) other;
        return Intrinsics.areEqual(this.mediaId, mediaItem.mediaId) && Intrinsics.areEqual(this.guestMediaId, mediaItem.guestMediaId) && Intrinsics.areEqual(this.mediaCategory, mediaItem.mediaCategory) && Intrinsics.areEqual(this.mediaType, mediaItem.mediaType) && Intrinsics.areEqual(this.mimeType, mediaItem.mimeType) && Intrinsics.areEqual(this.captureDate, mediaItem.captureDate) && Intrinsics.areEqual(this.expirationDate, mediaItem.expirationDate) && this.guestEntitledToMedia == mediaItem.guestEntitledToMedia && Intrinsics.areEqual(this.subjects, mediaItem.subjects) && Intrinsics.areEqual(this.mediaThumb, mediaItem.mediaThumb) && Intrinsics.areEqual(this.mediaMedium, mediaItem.mediaMedium) && Intrinsics.areEqual(this.mediaBase, mediaItem.mediaBase) && Intrinsics.areEqual(this.artCardThumb, mediaItem.artCardThumb) && Intrinsics.areEqual(this.artCardMedium, mediaItem.artCardMedium);
    }

    @Nullable
    public final MediaData getArtCardMedium() {
        return this.artCardMedium;
    }

    @Nullable
    public final MediaData getArtCardThumb() {
        return this.artCardThumb;
    }

    @Nullable
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @Nullable
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @Nullable
    public final MediaData getMediaBase() {
        return this.mediaBase;
    }

    @NotNull
    public final String getMediaCategory() {
        return this.mediaCategory;
    }

    @NotNull
    public final String getMediaId() {
        return this.mediaId;
    }

    @Nullable
    public final MediaData getMediaMedium() {
        return this.mediaMedium;
    }

    @Nullable
    public final MediaData getMediaThumb() {
        return this.mediaThumb;
    }

    @NotNull
    public final String getMediaType() {
        return this.mediaType;
    }

    @Nullable
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final List<String> getSubjects() {
        return this.subjects;
    }

    public int hashCode() {
        int iHashCode = ((((((this.mediaId.hashCode() * 31) + this.guestMediaId.hashCode()) * 31) + this.mediaCategory.hashCode()) * 31) + this.mediaType.hashCode()) * 31;
        String str = this.mimeType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.captureDate;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.expirationDate;
        int iHashCode4 = (((((iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31) + Boolean.hashCode(this.guestEntitledToMedia)) * 31) + this.subjects.hashCode()) * 31;
        MediaData mediaData = this.mediaThumb;
        int iHashCode5 = (iHashCode4 + (mediaData == null ? 0 : mediaData.hashCode())) * 31;
        MediaData mediaData2 = this.mediaMedium;
        int iHashCode6 = (iHashCode5 + (mediaData2 == null ? 0 : mediaData2.hashCode())) * 31;
        MediaData mediaData3 = this.mediaBase;
        int iHashCode7 = (iHashCode6 + (mediaData3 == null ? 0 : mediaData3.hashCode())) * 31;
        MediaData mediaData4 = this.artCardThumb;
        int iHashCode8 = (iHashCode7 + (mediaData4 == null ? 0 : mediaData4.hashCode())) * 31;
        MediaData mediaData5 = this.artCardMedium;
        return iHashCode8 + (mediaData5 != null ? mediaData5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MediaItem(mediaId=" + this.mediaId + ", guestMediaId=" + this.guestMediaId + ", mediaCategory=" + this.mediaCategory + ", mediaType=" + this.mediaType + ", mimeType=" + this.mimeType + ", captureDate=" + this.captureDate + ", expirationDate=" + this.expirationDate + ", guestEntitledToMedia=" + this.guestEntitledToMedia + ", subjects=" + this.subjects + ", mediaThumb=" + this.mediaThumb + ", mediaMedium=" + this.mediaMedium + ", mediaBase=" + this.mediaBase + ", artCardThumb=" + this.artCardThumb + ", artCardMedium=" + this.artCardMedium + ")";
    }

    public /* synthetic */ MediaItem(String str, String str2, String str3, String str4, String str5, Date date, Date date2, boolean z, List list, MediaData mediaData, MediaData mediaData2, MediaData mediaData3, MediaData mediaData4, MediaData mediaData5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, date, date2, (i & 128) != 0 ? false : z, (i & 256) != 0 ? CollectionsKt.emptyList() : list, mediaData, mediaData2, mediaData3, mediaData4, mediaData5);
    }
}
