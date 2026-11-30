package com.disney.wdpro.photopasslib.vpw.manager;

import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.service.PhotoPassCacheRequestAction;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWall;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "", "Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;", "cacheAction", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;", "fetchPreviewWall", "(Lcom/disney/wdpro/photopasslib/service/PhotoPassCacheRequestAction;)Lcom/disney/wdpro/photopasscommons/ext/m;", "guestPhotoSelections", "", "submitGuestPhotoSelections", "(Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWall;)Lcom/disney/wdpro/photopasscommons/ext/m;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AttractionPreviewWallManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ m fetchPreviewWall$default(AttractionPreviewWallManager attractionPreviewWallManager, PhotoPassCacheRequestAction photoPassCacheRequestAction, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchPreviewWall");
        }
        if ((i & 1) != 0) {
            photoPassCacheRequestAction = PhotoPassCacheRequestAction.USE_CACHE;
        }
        return attractionPreviewWallManager.fetchPreviewWall(photoPassCacheRequestAction);
    }

    @NotNull
    m<List<AttractionPreviewWall>> fetchPreviewWall(@NotNull PhotoPassCacheRequestAction cacheAction);

    @NotNull
    m<Boolean> submitGuestPhotoSelections(@NotNull AttractionPreviewWall guestPhotoSelections);
}
