package com.disney.wdpro.photopasslib.gallery.ui;

import com.disney.wdpro.photopass.services.dto.CBActivationDTO;
import com.disney.wdpro.photopasslib.domain.EntitlementUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "", "<init>", "()V", "mediaItemListHolder", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "getMediaItemListHolder", "()Ljava/util/List;", "setMediaItemListHolder", "(Ljava/util/List;)V", "mediaItemFilteredListHolder", "getMediaItemFilteredListHolder", "setMediaItemFilteredListHolder", "entitlementsHolder", "Lcom/disney/wdpro/photopasslib/domain/EntitlementUI;", "getEntitlementsHolder", "setEntitlementsHolder", "cbActivationDTO", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;", "getCbActivationDTO", "()Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;", "setCbActivationDTO", "(Lcom/disney/wdpro/photopass/services/dto/CBActivationDTO;)V", "mediaListHasItems", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GalleryDataHolder {
    public static final int $stable = 8;

    @Nullable
    private CBActivationDTO cbActivationDTO;

    @NotNull
    private List<MediaItemUI> mediaItemListHolder = CollectionsKt.emptyList();

    @NotNull
    private List<MediaItemUI> mediaItemFilteredListHolder = CollectionsKt.emptyList();

    @NotNull
    private List<EntitlementUI> entitlementsHolder = CollectionsKt.emptyList();

    @Nullable
    public final CBActivationDTO getCbActivationDTO() {
        return this.cbActivationDTO;
    }

    @NotNull
    public final List<EntitlementUI> getEntitlementsHolder() {
        return this.entitlementsHolder;
    }

    @NotNull
    public final List<MediaItemUI> getMediaItemFilteredListHolder() {
        return this.mediaItemFilteredListHolder;
    }

    @NotNull
    public final List<MediaItemUI> getMediaItemListHolder() {
        return this.mediaItemListHolder;
    }

    public final boolean mediaListHasItems() {
        return !this.mediaItemFilteredListHolder.isEmpty();
    }

    public final void setCbActivationDTO(@Nullable CBActivationDTO cBActivationDTO) {
        this.cbActivationDTO = cBActivationDTO;
    }

    public final void setEntitlementsHolder(@NotNull List<EntitlementUI> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.entitlementsHolder = list;
    }

    public final void setMediaItemFilteredListHolder(@NotNull List<MediaItemUI> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mediaItemFilteredListHolder = list;
    }

    public final void setMediaItemListHolder(@NotNull List<MediaItemUI> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mediaItemListHolder = list;
    }
}
