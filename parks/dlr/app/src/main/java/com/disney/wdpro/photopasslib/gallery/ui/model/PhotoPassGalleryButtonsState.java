package com.disney.wdpro.photopasslib.gallery.ui.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;", "", "familyAndFriendsEnabled", "", "filterAndSortEnabled", "<init>", "(ZZ)V", "getFamilyAndFriendsEnabled", "()Z", "getFilterAndSortEnabled", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhotoPassGalleryButtonsState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final PhotoPassGalleryButtonsState INITIAL_STATE = new PhotoPassGalleryButtonsState(true, true);
    private final boolean familyAndFriendsEnabled;
    private final boolean filterAndSortEnabled;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState$Companion;", "", "<init>", "()V", "INITIAL_STATE", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;", "getINITIAL_STATE", "()Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PhotoPassGalleryButtonsState getINITIAL_STATE() {
            return PhotoPassGalleryButtonsState.INITIAL_STATE;
        }

        private Companion() {
        }
    }

    public PhotoPassGalleryButtonsState(boolean z, boolean z2) {
        this.familyAndFriendsEnabled = z;
        this.filterAndSortEnabled = z2;
    }

    public static /* synthetic */ PhotoPassGalleryButtonsState copy$default(PhotoPassGalleryButtonsState photoPassGalleryButtonsState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = photoPassGalleryButtonsState.familyAndFriendsEnabled;
        }
        if ((i & 2) != 0) {
            z2 = photoPassGalleryButtonsState.filterAndSortEnabled;
        }
        return photoPassGalleryButtonsState.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFamilyAndFriendsEnabled() {
        return this.familyAndFriendsEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFilterAndSortEnabled() {
        return this.filterAndSortEnabled;
    }

    @NotNull
    public final PhotoPassGalleryButtonsState copy(boolean familyAndFriendsEnabled, boolean filterAndSortEnabled) {
        return new PhotoPassGalleryButtonsState(familyAndFriendsEnabled, filterAndSortEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoPassGalleryButtonsState)) {
            return false;
        }
        PhotoPassGalleryButtonsState photoPassGalleryButtonsState = (PhotoPassGalleryButtonsState) other;
        return this.familyAndFriendsEnabled == photoPassGalleryButtonsState.familyAndFriendsEnabled && this.filterAndSortEnabled == photoPassGalleryButtonsState.filterAndSortEnabled;
    }

    public final boolean getFamilyAndFriendsEnabled() {
        return this.familyAndFriendsEnabled;
    }

    public final boolean getFilterAndSortEnabled() {
        return this.filterAndSortEnabled;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.familyAndFriendsEnabled) * 31) + Boolean.hashCode(this.filterAndSortEnabled);
    }

    @NotNull
    public String toString() {
        return "PhotoPassGalleryButtonsState(familyAndFriendsEnabled=" + this.familyAndFriendsEnabled + ", filterAndSortEnabled=" + this.filterAndSortEnabled + ")";
    }
}
