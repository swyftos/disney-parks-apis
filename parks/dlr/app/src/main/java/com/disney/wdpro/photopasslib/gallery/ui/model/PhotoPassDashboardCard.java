package com.disney.wdpro.photopasslib.gallery.ui.model;

import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassDashboardCard;", "", "title", "", "subTitle", "url", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, "guestEntitledToMedia", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getUrl", "getMediaType", "getGuestEntitledToMedia", "()Z", "setGuestEntitledToMedia", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhotoPassDashboardCard {
    public static final int $stable = 8;
    private boolean guestEntitledToMedia;

    @NotNull
    private final String mediaType;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public PhotoPassDashboardCard() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ PhotoPassDashboardCard copy$default(PhotoPassDashboardCard photoPassDashboardCard, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoPassDashboardCard.title;
        }
        if ((i & 2) != 0) {
            str2 = photoPassDashboardCard.subTitle;
        }
        if ((i & 4) != 0) {
            str3 = photoPassDashboardCard.url;
        }
        if ((i & 8) != 0) {
            str4 = photoPassDashboardCard.mediaType;
        }
        if ((i & 16) != 0) {
            z = photoPassDashboardCard.guestEntitledToMedia;
        }
        boolean z2 = z;
        String str5 = str3;
        return photoPassDashboardCard.copy(str, str2, str5, str4, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    public final PhotoPassDashboardCard copy(@NotNull String title, @NotNull String subTitle, @NotNull String url, @NotNull String mediaType, boolean guestEntitledToMedia) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        return new PhotoPassDashboardCard(title, subTitle, url, mediaType, guestEntitledToMedia);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassDashboardCard)) {
            return false;
        }
        PhotoPassDashboardCard photoPassDashboardCard = (PhotoPassDashboardCard) other;
        return Intrinsics.areEqual(this.title, photoPassDashboardCard.title) && Intrinsics.areEqual(this.subTitle, photoPassDashboardCard.subTitle) && Intrinsics.areEqual(this.url, photoPassDashboardCard.url) && Intrinsics.areEqual(this.mediaType, photoPassDashboardCard.mediaType) && this.guestEntitledToMedia == photoPassDashboardCard.guestEntitledToMedia;
    }

    public final boolean getGuestEntitledToMedia() {
        return this.guestEntitledToMedia;
    }

    @NotNull
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.url.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + Boolean.hashCode(this.guestEntitledToMedia);
    }

    public final void setGuestEntitledToMedia(boolean z) {
        this.guestEntitledToMedia = z;
    }

    @NotNull
    public String toString() {
        return "PhotoPassDashboardCard(title=" + this.title + ", subTitle=" + this.subTitle + ", url=" + this.url + ", mediaType=" + this.mediaType + ", guestEntitledToMedia=" + this.guestEntitledToMedia + ")";
    }

    public PhotoPassDashboardCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subTitle");
        Intrinsics.checkNotNullParameter(str3, "url");
        Intrinsics.checkNotNullParameter(str4, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        this.title = str;
        this.subTitle = str2;
        this.url = str3;
        this.mediaType = str4;
        this.guestEntitledToMedia = z;
    }

    public /* synthetic */ PhotoPassDashboardCard(String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? false : z);
    }
}
