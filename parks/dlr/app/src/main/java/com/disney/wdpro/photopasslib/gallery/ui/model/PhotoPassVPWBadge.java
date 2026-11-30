package com.disney.wdpro.photopasslib.gallery.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassVPWBadge;", "", "photoCount", "", "badgePhotoCount", "", "bannerDashboard", "moreScreen", "stockImageUri", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhotoCount", "()I", "getBadgePhotoCount", "()Ljava/lang/String;", "getBannerDashboard", "getMoreScreen", "getStockImageUri", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhotoPassVPWBadge {
    public static final int $stable = 0;

    @NotNull
    private final String badgePhotoCount;

    @NotNull
    private final String bannerDashboard;

    @NotNull
    private final String moreScreen;
    private final int photoCount;

    @NotNull
    private final String stockImageUri;

    public PhotoPassVPWBadge() {
        this(0, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PhotoPassVPWBadge copy$default(PhotoPassVPWBadge photoPassVPWBadge, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = photoPassVPWBadge.photoCount;
        }
        if ((i2 & 2) != 0) {
            str = photoPassVPWBadge.badgePhotoCount;
        }
        if ((i2 & 4) != 0) {
            str2 = photoPassVPWBadge.bannerDashboard;
        }
        if ((i2 & 8) != 0) {
            str3 = photoPassVPWBadge.moreScreen;
        }
        if ((i2 & 16) != 0) {
            str4 = photoPassVPWBadge.stockImageUri;
        }
        String str5 = str4;
        String str6 = str2;
        return photoPassVPWBadge.copy(i, str, str6, str3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPhotoCount() {
        return this.photoCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBadgePhotoCount() {
        return this.badgePhotoCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerDashboard() {
        return this.bannerDashboard;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMoreScreen() {
        return this.moreScreen;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStockImageUri() {
        return this.stockImageUri;
    }

    @NotNull
    public final PhotoPassVPWBadge copy(int photoCount, @NotNull String badgePhotoCount, @NotNull String bannerDashboard, @NotNull String moreScreen, @NotNull String stockImageUri) {
        Intrinsics.checkNotNullParameter(badgePhotoCount, "badgePhotoCount");
        Intrinsics.checkNotNullParameter(bannerDashboard, "bannerDashboard");
        Intrinsics.checkNotNullParameter(moreScreen, "moreScreen");
        Intrinsics.checkNotNullParameter(stockImageUri, "stockImageUri");
        return new PhotoPassVPWBadge(photoCount, badgePhotoCount, bannerDashboard, moreScreen, stockImageUri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassVPWBadge)) {
            return false;
        }
        PhotoPassVPWBadge photoPassVPWBadge = (PhotoPassVPWBadge) other;
        return this.photoCount == photoPassVPWBadge.photoCount && Intrinsics.areEqual(this.badgePhotoCount, photoPassVPWBadge.badgePhotoCount) && Intrinsics.areEqual(this.bannerDashboard, photoPassVPWBadge.bannerDashboard) && Intrinsics.areEqual(this.moreScreen, photoPassVPWBadge.moreScreen) && Intrinsics.areEqual(this.stockImageUri, photoPassVPWBadge.stockImageUri);
    }

    @NotNull
    public final String getBadgePhotoCount() {
        return this.badgePhotoCount;
    }

    @NotNull
    public final String getBannerDashboard() {
        return this.bannerDashboard;
    }

    @NotNull
    public final String getMoreScreen() {
        return this.moreScreen;
    }

    public final int getPhotoCount() {
        return this.photoCount;
    }

    @NotNull
    public final String getStockImageUri() {
        return this.stockImageUri;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.photoCount) * 31) + this.badgePhotoCount.hashCode()) * 31) + this.bannerDashboard.hashCode()) * 31) + this.moreScreen.hashCode()) * 31) + this.stockImageUri.hashCode();
    }

    @NotNull
    public String toString() {
        return "PhotoPassVPWBadge(photoCount=" + this.photoCount + ", badgePhotoCount=" + this.badgePhotoCount + ", bannerDashboard=" + this.bannerDashboard + ", moreScreen=" + this.moreScreen + ", stockImageUri=" + this.stockImageUri + ")";
    }

    public PhotoPassVPWBadge(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "badgePhotoCount");
        Intrinsics.checkNotNullParameter(str2, "bannerDashboard");
        Intrinsics.checkNotNullParameter(str3, "moreScreen");
        Intrinsics.checkNotNullParameter(str4, "stockImageUri");
        this.photoCount = i;
        this.badgePhotoCount = str;
        this.bannerDashboard = str2;
        this.moreScreen = str3;
        this.stockImageUri = str4;
    }

    public /* synthetic */ PhotoPassVPWBadge(int i, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4);
    }
}
