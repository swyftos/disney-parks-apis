package com.disney.wdpro.photopasslib.gallery.manager;

import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.gallery.ui.model.GalleryUIModel;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "", "", "pageSize", "encounterPageSize", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "filterOptions", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/GalleryUIModel;", "fetchGuestMedia", "(IILcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GalleryManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ m fetchGuestMedia$default(GalleryManager galleryManager, int i, int i2, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchGuestMedia");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        if ((i3 & 4) != 0) {
            photoPassFilterOptions = new PhotoPassFilterOptions(Boolean.TRUE, "", CollectionsKt.listOf(PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION()), false, 8, (DefaultConstructorMarker) null);
        }
        if ((i3 & 8) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return galleryManager.fetchGuestMedia(i, i2, photoPassFilterOptions, photoPassCacheRequestAction);
    }

    @NotNull
    m<GalleryUIModel> fetchGuestMedia(int pageSize, int encounterPageSize, @NotNull PhotoPassFilterOptions filterOptions, @NotNull PhotoPassCacheRequestAction cacheAction);
}
