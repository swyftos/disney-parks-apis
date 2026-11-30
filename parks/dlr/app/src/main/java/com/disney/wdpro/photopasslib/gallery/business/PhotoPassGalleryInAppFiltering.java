package com.disney.wdpro.photopasslib.gallery.business;

import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "", "filterByLocations", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "locationsSelected", "Lcom/disney/wdpro/photopass/services/model/filter/PhotoPassFilterLocation;", "sortMedias", "sort", "Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassGalleryInAppFiltering {
    @NotNull
    List<MediaItemUI> filterByLocations(@NotNull List<PhotoPassFilterLocation> locationsSelected);

    @NotNull
    List<MediaItemUI> sortMedias(@NotNull PhotoPassFilterSort sort);
}
