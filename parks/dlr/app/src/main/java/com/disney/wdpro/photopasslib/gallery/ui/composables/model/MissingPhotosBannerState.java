package com.disney.wdpro.photopasslib.gallery.ui.composables.model;

import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B?\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006!"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;", "", "headerResId", "", "subheaderResId", "linkPhotosResId", "linkPhotosAccessibility", "", "visitSupportResId", "visitSupportAccessibility", "<init>", "(IIILjava/lang/String;ILjava/lang/String;)V", "getHeaderResId", "()I", "getSubheaderResId", "getLinkPhotosResId", "getLinkPhotosAccessibility", "()Ljava/lang/String;", "getVisitSupportResId", "getVisitSupportAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MissingPhotosBannerState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int headerResId;

    @NotNull
    private final String linkPhotosAccessibility;
    private final int linkPhotosResId;
    private final int subheaderResId;

    @NotNull
    private final String visitSupportAccessibility;
    private final int visitSupportResId;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState$Companion;", "", "<init>", "()V", "default", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;", "linkPhotosAccessibility", "", "visitSupportAccessibility", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final MissingPhotosBannerState m393default(@NotNull String linkPhotosAccessibility, @NotNull String visitSupportAccessibility) {
            Intrinsics.checkNotNullParameter(linkPhotosAccessibility, "linkPhotosAccessibility");
            Intrinsics.checkNotNullParameter(visitSupportAccessibility, "visitSupportAccessibility");
            return new MissingPhotosBannerState(R.string.pp_gallery_missing_photos_banner_header, R.string.pp_gallery_missing_photos_banner_subheader, R.string.pp_gallery_missing_photos_banner_link_photos_headline, linkPhotosAccessibility, R.string.pp_gallery_missing_photos_banner_visit_support_headline, visitSupportAccessibility);
        }

        private Companion() {
        }
    }

    public MissingPhotosBannerState(int i, int i2, int i3, @NotNull String str, int i4, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "linkPhotosAccessibility");
        Intrinsics.checkNotNullParameter(str2, "visitSupportAccessibility");
        this.headerResId = i;
        this.subheaderResId = i2;
        this.linkPhotosResId = i3;
        this.linkPhotosAccessibility = str;
        this.visitSupportResId = i4;
        this.visitSupportAccessibility = str2;
    }

    public static /* synthetic */ MissingPhotosBannerState copy$default(MissingPhotosBannerState missingPhotosBannerState, int i, int i2, int i3, String str, int i4, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = missingPhotosBannerState.headerResId;
        }
        if ((i5 & 2) != 0) {
            i2 = missingPhotosBannerState.subheaderResId;
        }
        if ((i5 & 4) != 0) {
            i3 = missingPhotosBannerState.linkPhotosResId;
        }
        if ((i5 & 8) != 0) {
            str = missingPhotosBannerState.linkPhotosAccessibility;
        }
        if ((i5 & 16) != 0) {
            i4 = missingPhotosBannerState.visitSupportResId;
        }
        if ((i5 & 32) != 0) {
            str2 = missingPhotosBannerState.visitSupportAccessibility;
        }
        int i6 = i4;
        String str3 = str2;
        return missingPhotosBannerState.copy(i, i2, i3, str, i6, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHeaderResId() {
        return this.headerResId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSubheaderResId() {
        return this.subheaderResId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLinkPhotosResId() {
        return this.linkPhotosResId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLinkPhotosAccessibility() {
        return this.linkPhotosAccessibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVisitSupportResId() {
        return this.visitSupportResId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVisitSupportAccessibility() {
        return this.visitSupportAccessibility;
    }

    @NotNull
    public final MissingPhotosBannerState copy(int headerResId, int subheaderResId, int linkPhotosResId, @NotNull String linkPhotosAccessibility, int visitSupportResId, @NotNull String visitSupportAccessibility) {
        Intrinsics.checkNotNullParameter(linkPhotosAccessibility, "linkPhotosAccessibility");
        Intrinsics.checkNotNullParameter(visitSupportAccessibility, "visitSupportAccessibility");
        return new MissingPhotosBannerState(headerResId, subheaderResId, linkPhotosResId, linkPhotosAccessibility, visitSupportResId, visitSupportAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissingPhotosBannerState)) {
            return false;
        }
        MissingPhotosBannerState missingPhotosBannerState = (MissingPhotosBannerState) other;
        return this.headerResId == missingPhotosBannerState.headerResId && this.subheaderResId == missingPhotosBannerState.subheaderResId && this.linkPhotosResId == missingPhotosBannerState.linkPhotosResId && Intrinsics.areEqual(this.linkPhotosAccessibility, missingPhotosBannerState.linkPhotosAccessibility) && this.visitSupportResId == missingPhotosBannerState.visitSupportResId && Intrinsics.areEqual(this.visitSupportAccessibility, missingPhotosBannerState.visitSupportAccessibility);
    }

    public final int getHeaderResId() {
        return this.headerResId;
    }

    @NotNull
    public final String getLinkPhotosAccessibility() {
        return this.linkPhotosAccessibility;
    }

    public final int getLinkPhotosResId() {
        return this.linkPhotosResId;
    }

    public final int getSubheaderResId() {
        return this.subheaderResId;
    }

    @NotNull
    public final String getVisitSupportAccessibility() {
        return this.visitSupportAccessibility;
    }

    public final int getVisitSupportResId() {
        return this.visitSupportResId;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.headerResId) * 31) + Integer.hashCode(this.subheaderResId)) * 31) + Integer.hashCode(this.linkPhotosResId)) * 31) + this.linkPhotosAccessibility.hashCode()) * 31) + Integer.hashCode(this.visitSupportResId)) * 31) + this.visitSupportAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "MissingPhotosBannerState(headerResId=" + this.headerResId + ", subheaderResId=" + this.subheaderResId + ", linkPhotosResId=" + this.linkPhotosResId + ", linkPhotosAccessibility=" + this.linkPhotosAccessibility + ", visitSupportResId=" + this.visitSupportResId + ", visitSupportAccessibility=" + this.visitSupportAccessibility + ")";
    }
}
