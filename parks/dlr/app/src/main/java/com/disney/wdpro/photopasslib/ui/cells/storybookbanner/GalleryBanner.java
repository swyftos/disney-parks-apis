package com.disney.wdpro.photopasslib.ui.cells.storybookbanner;

import com.disney.wdpro.photopass.services.dto.CBGalleryBanner;
import com.disney.wdpro.photopasscommons.ext.ui.universaladapter.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBanner;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "data", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;)V", "component1", "()Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "copy", "(Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;)Lcom/disney/wdpro/photopasslib/ui/cells/storybookbanner/GalleryBanner;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryBanner;", "getData", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GalleryBanner implements j {
    public static final int $stable = 8;

    @NotNull
    private final CBGalleryBanner data;

    public GalleryBanner(@NotNull CBGalleryBanner cBGalleryBanner) {
        Intrinsics.checkNotNullParameter(cBGalleryBanner, "data");
        this.data = cBGalleryBanner;
    }

    public static /* synthetic */ GalleryBanner copy$default(GalleryBanner galleryBanner, CBGalleryBanner cBGalleryBanner, int i, Object obj) {
        if ((i & 1) != 0) {
            cBGalleryBanner = galleryBanner.data;
        }
        return galleryBanner.copy(cBGalleryBanner);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CBGalleryBanner getData() {
        return this.data;
    }

    @NotNull
    public final GalleryBanner copy(@NotNull CBGalleryBanner data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new GalleryBanner(data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GalleryBanner) && Intrinsics.areEqual(this.data, ((GalleryBanner) other).data);
    }

    @NotNull
    public final CBGalleryBanner getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "GalleryBanner(data=" + this.data + ")";
    }
}
