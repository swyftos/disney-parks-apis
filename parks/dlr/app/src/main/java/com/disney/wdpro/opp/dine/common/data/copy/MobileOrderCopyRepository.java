package com.disney.wdpro.opp.dine.common.data.copy;

import com.disney.wdpro.opp.dine.common.data.config.MobileOrderMenuDisclaimers;
import com.disney.wdpro.opp.dine.common.data.gallery.MobileOrderMediaGallery;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyRepository;", "", "getRemoteCopy", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopy;", "getDisclaimersConfiguration", "Lcom/disney/wdpro/opp/dine/common/data/config/MobileOrderMenuDisclaimers;", "getMediaGalleryData", "Lcom/disney/wdpro/opp/dine/common/data/gallery/MobileOrderMediaGallery;", MooPath.PATH_LOCATIONS, "", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderCopyRepository {
    @Nullable
    MobileOrderMenuDisclaimers getDisclaimersConfiguration();

    @Nullable
    MobileOrderMediaGallery getMediaGalleryData(@NotNull List<String> locations);

    @Nullable
    MobileOrderCopy getRemoteCopy();
}
