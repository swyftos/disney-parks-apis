package com.disney.wdpro.photopasslib.gallery.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BÉ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010+J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010+J\u0010\u00101\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b1\u0010+J\u0010\u00102\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0010\u00103\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b3\u0010+J\u0010\u00104\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0010\u00105\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b5\u0010#J\u0010\u00106\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b6\u0010#J\u0010\u00107\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b7\u0010#J\u0010\u00108\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b8\u0010#J\u0010\u00109\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b9\u0010+J\u0010\u0010:\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0010\u0010<\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b<\u0010+J\u0010\u0010=\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0017HÆ\u0003¢\u0006\u0004\b?\u0010>J\u0010\u0010@\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b@\u0010+J\u0010\u0010A\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bA\u0010+J\u0010\u0010B\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bB\u0010+J\u0010\u0010C\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\bC\u0010+J\u0010\u0010D\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0080\u0002\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u001eHÆ\u0001¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bH\u0010+J\u0010\u0010I\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\bI\u0010#J\u001a\u0010L\u001a\u00020\u001e2\b\u0010K\u001a\u0004\u0018\u00010JHÖ\u0003¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010N\u001a\u0004\bO\u0010+R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010N\u001a\u0004\bP\u0010+R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010N\u001a\u0004\bQ\u0010+R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010N\u001a\u0004\bR\u0010+R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010N\u001a\u0004\bS\u0010+R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010N\u001a\u0004\bT\u0010+R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010N\u001a\u0004\bU\u0010+R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010N\u001a\u0004\bV\u0010+R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010N\u001a\u0004\bW\u0010+R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bX\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010Y\u001a\u0004\bZ\u0010#R\u0017\u0010\u0010\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010Y\u001a\u0004\b[\u0010#R\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\b\\\u0010#R\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010Y\u001a\u0004\b]\u0010#R\u0017\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010N\u001a\u0004\b^\u0010+R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010_\u001a\u0004\b`\u0010;R\u0017\u0010\u0016\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010N\u001a\u0004\ba\u0010+R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010b\u001a\u0004\bc\u0010>R\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010b\u001a\u0004\bd\u0010>R\u0017\u0010\u001a\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010N\u001a\u0004\be\u0010+R\u0017\u0010\u001b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010N\u001a\u0004\bf\u0010+R\u0017\u0010\u001c\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010N\u001a\u0004\bg\u0010+R\u0017\u0010\u001d\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010N\u001a\u0004\bh\u0010+R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010i\u001a\u0004\bj\u0010E¨\u0006k"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "", "encounterName", "encounterId", "attractionId", "park", PhotoPassNewRelic.DownloadMetrics.MEDIA_ID, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "mediaCategory", "imageThumbUrl", "mediaMediumUrl", "mediaBaseUrl", "", "mediaMediumWidth", "mediaMediumHeight", "artCardMediumWidth", "artCardMediumHeight", "videoThumbnailUrl", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "Ljava/util/Date;", "captureDate", "expirationDate", "captureDateFormatted", "captureDateTimeFormatted", "expirationDateFormatted", "analyticsUri", "", "guestEntitledToMedia", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "component17", "component18", "()Ljava/util/Date;", "component19", "component20", "component21", "component22", "component23", "component24", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEncounterName", "getEncounterId", "getAttractionId", "getPark", "getMediaId", "getGuestMediaId", "getMediaCategory", "getImageThumbUrl", "getMediaMediumUrl", "getMediaBaseUrl", "I", "getMediaMediumWidth", "getMediaMediumHeight", "getArtCardMediumWidth", "getArtCardMediumHeight", "getVideoThumbnailUrl", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", "getMediaType", "getMimeType", "Ljava/util/Date;", "getCaptureDate", "getExpirationDate", "getCaptureDateFormatted", "getCaptureDateTimeFormatted", "getExpirationDateFormatted", "getAnalyticsUri", "Z", "getGuestEntitledToMedia", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MediaItemUI implements Parcelable, j {

    @NotNull
    private final String analyticsUri;
    private final int artCardMediumHeight;
    private final int artCardMediumWidth;

    @NotNull
    private final String attractionId;

    @NotNull
    private final Date captureDate;

    @NotNull
    private final String captureDateFormatted;

    @NotNull
    private final String captureDateTimeFormatted;

    @NotNull
    private final String encounterId;

    @NotNull
    private final String encounterName;

    @NotNull
    private final Date expirationDate;

    @NotNull
    private final String expirationDateFormatted;
    private final boolean guestEntitledToMedia;

    @NotNull
    private final String guestMediaId;

    @NotNull
    private final String imageThumbUrl;

    @NotNull
    private final String mediaBaseUrl;

    @NotNull
    private final String mediaCategory;

    @NotNull
    private final String mediaId;
    private final int mediaMediumHeight;

    @NotNull
    private final String mediaMediumUrl;
    private final int mediaMediumWidth;

    @NotNull
    private final MediaType mediaType;

    @NotNull
    private final String mimeType;

    @NotNull
    private final String park;

    @NotNull
    private final String videoThumbnailUrl;

    @NotNull
    public static final Parcelable.Creator<MediaItemUI> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MediaItemUI> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaItemUI createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            String string11 = parcel.readString();
            MediaType mediaTypeValueOf = MediaType.valueOf(parcel.readString());
            String string12 = parcel.readString();
            DateParceler dateParceler = DateParceler.INSTANCE;
            return new MediaItemUI(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, i, i2, i3, i4, string11, mediaTypeValueOf, string12, dateParceler.create(parcel), dateParceler.create(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaItemUI[] newArray(int i) {
            return new MediaItemUI[i];
        }
    }

    public MediaItemUI(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, int i, int i2, int i3, int i4, @NotNull String str11, @NotNull MediaType mediaType, @NotNull String str12, @NotNull Date date, @NotNull Date date2, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, boolean z) {
        Intrinsics.checkNotNullParameter(str, "encounterName");
        Intrinsics.checkNotNullParameter(str2, "encounterId");
        Intrinsics.checkNotNullParameter(str3, "attractionId");
        Intrinsics.checkNotNullParameter(str4, "park");
        Intrinsics.checkNotNullParameter(str5, PhotoPassNewRelic.DownloadMetrics.MEDIA_ID);
        Intrinsics.checkNotNullParameter(str6, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(str7, "mediaCategory");
        Intrinsics.checkNotNullParameter(str8, "imageThumbUrl");
        Intrinsics.checkNotNullParameter(str9, "mediaMediumUrl");
        Intrinsics.checkNotNullParameter(str10, "mediaBaseUrl");
        Intrinsics.checkNotNullParameter(str11, "videoThumbnailUrl");
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(str12, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
        Intrinsics.checkNotNullParameter(date, "captureDate");
        Intrinsics.checkNotNullParameter(date2, "expirationDate");
        Intrinsics.checkNotNullParameter(str13, "captureDateFormatted");
        Intrinsics.checkNotNullParameter(str14, "captureDateTimeFormatted");
        Intrinsics.checkNotNullParameter(str15, "expirationDateFormatted");
        Intrinsics.checkNotNullParameter(str16, "analyticsUri");
        this.encounterName = str;
        this.encounterId = str2;
        this.attractionId = str3;
        this.park = str4;
        this.mediaId = str5;
        this.guestMediaId = str6;
        this.mediaCategory = str7;
        this.imageThumbUrl = str8;
        this.mediaMediumUrl = str9;
        this.mediaBaseUrl = str10;
        this.mediaMediumWidth = i;
        this.mediaMediumHeight = i2;
        this.artCardMediumWidth = i3;
        this.artCardMediumHeight = i4;
        this.videoThumbnailUrl = str11;
        this.mediaType = mediaType;
        this.mimeType = str12;
        this.captureDate = date;
        this.expirationDate = date2;
        this.captureDateFormatted = str13;
        this.captureDateTimeFormatted = str14;
        this.expirationDateFormatted = str15;
        this.analyticsUri = str16;
        this.guestEntitledToMedia = z;
    }

    public static /* synthetic */ MediaItemUI copy$default(MediaItemUI mediaItemUI, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, int i3, int i4, String str11, MediaType mediaType, String str12, Date date, Date date2, String str13, String str14, String str15, String str16, boolean z, int i5, Object obj) {
        boolean z2;
        String str17;
        String str18 = (i5 & 1) != 0 ? mediaItemUI.encounterName : str;
        String str19 = (i5 & 2) != 0 ? mediaItemUI.encounterId : str2;
        String str20 = (i5 & 4) != 0 ? mediaItemUI.attractionId : str3;
        String str21 = (i5 & 8) != 0 ? mediaItemUI.park : str4;
        String str22 = (i5 & 16) != 0 ? mediaItemUI.mediaId : str5;
        String str23 = (i5 & 32) != 0 ? mediaItemUI.guestMediaId : str6;
        String str24 = (i5 & 64) != 0 ? mediaItemUI.mediaCategory : str7;
        String str25 = (i5 & 128) != 0 ? mediaItemUI.imageThumbUrl : str8;
        String str26 = (i5 & 256) != 0 ? mediaItemUI.mediaMediumUrl : str9;
        String str27 = (i5 & 512) != 0 ? mediaItemUI.mediaBaseUrl : str10;
        int i6 = (i5 & 1024) != 0 ? mediaItemUI.mediaMediumWidth : i;
        int i7 = (i5 & 2048) != 0 ? mediaItemUI.mediaMediumHeight : i2;
        int i8 = (i5 & 4096) != 0 ? mediaItemUI.artCardMediumWidth : i3;
        int i9 = (i5 & 8192) != 0 ? mediaItemUI.artCardMediumHeight : i4;
        String str28 = str18;
        String str29 = (i5 & 16384) != 0 ? mediaItemUI.videoThumbnailUrl : str11;
        MediaType mediaType2 = (i5 & 32768) != 0 ? mediaItemUI.mediaType : mediaType;
        String str30 = (i5 & 65536) != 0 ? mediaItemUI.mimeType : str12;
        Date date3 = (i5 & 131072) != 0 ? mediaItemUI.captureDate : date;
        Date date4 = (i5 & 262144) != 0 ? mediaItemUI.expirationDate : date2;
        String str31 = (i5 & 524288) != 0 ? mediaItemUI.captureDateFormatted : str13;
        String str32 = (i5 & 1048576) != 0 ? mediaItemUI.captureDateTimeFormatted : str14;
        String str33 = (i5 & 2097152) != 0 ? mediaItemUI.expirationDateFormatted : str15;
        String str34 = (i5 & 4194304) != 0 ? mediaItemUI.analyticsUri : str16;
        if ((i5 & 8388608) != 0) {
            str17 = str34;
            z2 = mediaItemUI.guestEntitledToMedia;
        } else {
            z2 = z;
            str17 = str34;
        }
        return mediaItemUI.copy(str28, str19, str20, str21, str22, str23, str24, str25, str26, str27, i6, i7, i8, i9, str29, mediaType2, str30, date3, date4, str31, str32, str33, str17, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEncounterName() {
        return this.encounterName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMediaBaseUrl() {
        return this.mediaBaseUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getMediaMediumWidth() {
        return this.mediaMediumWidth;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getMediaMediumHeight() {
        return this.mediaMediumHeight;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getArtCardMediumWidth() {
        return this.artCardMediumWidth;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getArtCardMediumHeight() {
        return this.artCardMediumHeight;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVideoThumbnailUrl() {
        return this.videoThumbnailUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getCaptureDateFormatted() {
        return this.captureDateFormatted;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getCaptureDateTimeFormatted() {
        return this.captureDateTimeFormatted;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getExpirationDateFormatted() {
        return this.expirationDateFormatted;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getAnalyticsUri() {
        return this.analyticsUri;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAttractionId() {
        return this.attractionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMediaCategory() {
        return this.mediaCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageThumbUrl() {
        return this.imageThumbUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMediaMediumUrl() {
        return this.mediaMediumUrl;
    }

    @NotNull
    public final MediaItemUI copy(@NotNull String encounterName, @NotNull String encounterId, @NotNull String attractionId, @NotNull String park, @NotNull String mediaId, @NotNull String guestMediaId, @NotNull String mediaCategory, @NotNull String imageThumbUrl, @NotNull String mediaMediumUrl, @NotNull String mediaBaseUrl, int mediaMediumWidth, int mediaMediumHeight, int artCardMediumWidth, int artCardMediumHeight, @NotNull String videoThumbnailUrl, @NotNull MediaType mediaType, @NotNull String mimeType, @NotNull Date captureDate, @NotNull Date expirationDate, @NotNull String captureDateFormatted, @NotNull String captureDateTimeFormatted, @NotNull String expirationDateFormatted, @NotNull String analyticsUri, boolean guestEntitledToMedia) {
        Intrinsics.checkNotNullParameter(encounterName, "encounterName");
        Intrinsics.checkNotNullParameter(encounterId, "encounterId");
        Intrinsics.checkNotNullParameter(attractionId, "attractionId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(mediaId, PhotoPassNewRelic.DownloadMetrics.MEDIA_ID);
        Intrinsics.checkNotNullParameter(guestMediaId, PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID);
        Intrinsics.checkNotNullParameter(mediaCategory, "mediaCategory");
        Intrinsics.checkNotNullParameter(imageThumbUrl, "imageThumbUrl");
        Intrinsics.checkNotNullParameter(mediaMediumUrl, "mediaMediumUrl");
        Intrinsics.checkNotNullParameter(mediaBaseUrl, "mediaBaseUrl");
        Intrinsics.checkNotNullParameter(videoThumbnailUrl, "videoThumbnailUrl");
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(mimeType, PhotoPassNewRelic.DownloadMetrics.MIME_TYPE);
        Intrinsics.checkNotNullParameter(captureDate, "captureDate");
        Intrinsics.checkNotNullParameter(expirationDate, "expirationDate");
        Intrinsics.checkNotNullParameter(captureDateFormatted, "captureDateFormatted");
        Intrinsics.checkNotNullParameter(captureDateTimeFormatted, "captureDateTimeFormatted");
        Intrinsics.checkNotNullParameter(expirationDateFormatted, "expirationDateFormatted");
        Intrinsics.checkNotNullParameter(analyticsUri, "analyticsUri");
        return new MediaItemUI(encounterName, encounterId, attractionId, park, mediaId, guestMediaId, mediaCategory, imageThumbUrl, mediaMediumUrl, mediaBaseUrl, mediaMediumWidth, mediaMediumHeight, artCardMediumWidth, artCardMediumHeight, videoThumbnailUrl, mediaType, mimeType, captureDate, expirationDate, captureDateFormatted, captureDateTimeFormatted, expirationDateFormatted, analyticsUri, guestEntitledToMedia);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaItemUI)) {
            return false;
        }
        MediaItemUI mediaItemUI = (MediaItemUI) other;
        return Intrinsics.areEqual(this.encounterName, mediaItemUI.encounterName) && Intrinsics.areEqual(this.encounterId, mediaItemUI.encounterId) && Intrinsics.areEqual(this.attractionId, mediaItemUI.attractionId) && Intrinsics.areEqual(this.park, mediaItemUI.park) && Intrinsics.areEqual(this.mediaId, mediaItemUI.mediaId) && Intrinsics.areEqual(this.guestMediaId, mediaItemUI.guestMediaId) && Intrinsics.areEqual(this.mediaCategory, mediaItemUI.mediaCategory) && Intrinsics.areEqual(this.imageThumbUrl, mediaItemUI.imageThumbUrl) && Intrinsics.areEqual(this.mediaMediumUrl, mediaItemUI.mediaMediumUrl) && Intrinsics.areEqual(this.mediaBaseUrl, mediaItemUI.mediaBaseUrl) && this.mediaMediumWidth == mediaItemUI.mediaMediumWidth && this.mediaMediumHeight == mediaItemUI.mediaMediumHeight && this.artCardMediumWidth == mediaItemUI.artCardMediumWidth && this.artCardMediumHeight == mediaItemUI.artCardMediumHeight && Intrinsics.areEqual(this.videoThumbnailUrl, mediaItemUI.videoThumbnailUrl) && this.mediaType == mediaItemUI.mediaType && Intrinsics.areEqual(this.mimeType, mediaItemUI.mimeType) && Intrinsics.areEqual(this.captureDate, mediaItemUI.captureDate) && Intrinsics.areEqual(this.expirationDate, mediaItemUI.expirationDate) && Intrinsics.areEqual(this.captureDateFormatted, mediaItemUI.captureDateFormatted) && Intrinsics.areEqual(this.captureDateTimeFormatted, mediaItemUI.captureDateTimeFormatted) && Intrinsics.areEqual(this.expirationDateFormatted, mediaItemUI.expirationDateFormatted) && Intrinsics.areEqual(this.analyticsUri, mediaItemUI.analyticsUri) && this.guestEntitledToMedia == mediaItemUI.guestEntitledToMedia;
    }

    @NotNull
    public final String getAnalyticsUri() {
        return this.analyticsUri;
    }

    public final int getArtCardMediumHeight() {
        return this.artCardMediumHeight;
    }

    public final int getArtCardMediumWidth() {
        return this.artCardMediumWidth;
    }

    @NotNull
    public final String getAttractionId() {
        return this.attractionId;
    }

    @NotNull
    public final Date getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    public final String getCaptureDateFormatted() {
        return this.captureDateFormatted;
    }

    @NotNull
    public final String getCaptureDateTimeFormatted() {
        return this.captureDateTimeFormatted;
    }

    @NotNull
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    public final String getEncounterName() {
        return this.encounterName;
    }

    @NotNull
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    @NotNull
    public final String getExpirationDateFormatted() {
        return this.expirationDateFormatted;
    }

    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    public final String getGuestMediaId() {
        return this.guestMediaId;
    }

    @NotNull
    public final String getImageThumbUrl() {
        return this.imageThumbUrl;
    }

    @NotNull
    public final String getMediaBaseUrl() {
        return this.mediaBaseUrl;
    }

    @NotNull
    public final String getMediaCategory() {
        return this.mediaCategory;
    }

    @NotNull
    public final String getMediaId() {
        return this.mediaId;
    }

    public final int getMediaMediumHeight() {
        return this.mediaMediumHeight;
    }

    @NotNull
    public final String getMediaMediumUrl() {
        return this.mediaMediumUrl;
    }

    public final int getMediaMediumWidth() {
        return this.mediaMediumWidth;
    }

    @NotNull
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    public final String getPark() {
        return this.park;
    }

    @NotNull
    public final String getVideoThumbnailUrl() {
        return this.videoThumbnailUrl;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((this.encounterName.hashCode() * 31) + this.encounterId.hashCode()) * 31) + this.attractionId.hashCode()) * 31) + this.park.hashCode()) * 31) + this.mediaId.hashCode()) * 31) + this.guestMediaId.hashCode()) * 31) + this.mediaCategory.hashCode()) * 31) + this.imageThumbUrl.hashCode()) * 31) + this.mediaMediumUrl.hashCode()) * 31) + this.mediaBaseUrl.hashCode()) * 31) + Integer.hashCode(this.mediaMediumWidth)) * 31) + Integer.hashCode(this.mediaMediumHeight)) * 31) + Integer.hashCode(this.artCardMediumWidth)) * 31) + Integer.hashCode(this.artCardMediumHeight)) * 31) + this.videoThumbnailUrl.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.captureDate.hashCode()) * 31) + this.expirationDate.hashCode()) * 31) + this.captureDateFormatted.hashCode()) * 31) + this.captureDateTimeFormatted.hashCode()) * 31) + this.expirationDateFormatted.hashCode()) * 31) + this.analyticsUri.hashCode()) * 31) + Boolean.hashCode(this.guestEntitledToMedia);
    }

    @NotNull
    public String toString() {
        return "MediaItemUI(encounterName=" + this.encounterName + ", encounterId=" + this.encounterId + ", attractionId=" + this.attractionId + ", park=" + this.park + ", mediaId=" + this.mediaId + ", guestMediaId=" + this.guestMediaId + ", mediaCategory=" + this.mediaCategory + ", imageThumbUrl=" + this.imageThumbUrl + ", mediaMediumUrl=" + this.mediaMediumUrl + ", mediaBaseUrl=" + this.mediaBaseUrl + ", mediaMediumWidth=" + this.mediaMediumWidth + ", mediaMediumHeight=" + this.mediaMediumHeight + ", artCardMediumWidth=" + this.artCardMediumWidth + ", artCardMediumHeight=" + this.artCardMediumHeight + ", videoThumbnailUrl=" + this.videoThumbnailUrl + ", mediaType=" + this.mediaType + ", mimeType=" + this.mimeType + ", captureDate=" + this.captureDate + ", expirationDate=" + this.expirationDate + ", captureDateFormatted=" + this.captureDateFormatted + ", captureDateTimeFormatted=" + this.captureDateTimeFormatted + ", expirationDateFormatted=" + this.expirationDateFormatted + ", analyticsUri=" + this.analyticsUri + ", guestEntitledToMedia=" + this.guestEntitledToMedia + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.encounterName);
        dest.writeString(this.encounterId);
        dest.writeString(this.attractionId);
        dest.writeString(this.park);
        dest.writeString(this.mediaId);
        dest.writeString(this.guestMediaId);
        dest.writeString(this.mediaCategory);
        dest.writeString(this.imageThumbUrl);
        dest.writeString(this.mediaMediumUrl);
        dest.writeString(this.mediaBaseUrl);
        dest.writeInt(this.mediaMediumWidth);
        dest.writeInt(this.mediaMediumHeight);
        dest.writeInt(this.artCardMediumWidth);
        dest.writeInt(this.artCardMediumHeight);
        dest.writeString(this.videoThumbnailUrl);
        dest.writeString(this.mediaType.name());
        dest.writeString(this.mimeType);
        DateParceler dateParceler = DateParceler.INSTANCE;
        dateParceler.write(this.captureDate, dest, flags);
        dateParceler.write(this.expirationDate, dest, flags);
        dest.writeString(this.captureDateFormatted);
        dest.writeString(this.captureDateTimeFormatted);
        dest.writeString(this.expirationDateFormatted);
        dest.writeString(this.analyticsUri);
        dest.writeInt(this.guestEntitledToMedia ? 1 : 0);
    }

    public /* synthetic */ MediaItemUI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, int i3, int i4, String str11, MediaType mediaType, String str12, Date date, Date date2, String str13, String str14, String str15, String str16, boolean z, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, i, i2, i3, i4, str11, mediaType, str12, date, date2, str13, str14, str15, str16, (i5 & 8388608) != 0 ? false : z);
    }
}
