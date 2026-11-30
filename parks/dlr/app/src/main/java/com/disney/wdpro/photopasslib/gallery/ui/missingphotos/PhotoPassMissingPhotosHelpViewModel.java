package com.disney.wdpro.photopasslib.gallery.ui.missingphotos;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBHelpScreenV2;
import com.disney.wdpro.photopass.services.dto.CBMissingPhotosScreen;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "galleryMissingScreenDocument", "<init>", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "", "fetchPhotoPassMissingPhotosDocument", "()V", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "_helpScreenData", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getHelpScreenData", "()Landroidx/lifecycle/m0;", "helpScreenData", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassMissingPhotosHelpViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<CBHelpScreenV2> _helpScreenData;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> galleryMissingScreenDocument;

    @Inject
    public PhotoPassMissingPhotosHelpViewModel(@NotNull CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cBPhotoPassDocumentRepository) {
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "galleryMissingScreenDocument");
        this.galleryMissingScreenDocument = cBPhotoPassDocumentRepository;
        this._helpScreenData = new r0<>();
    }

    public final void fetchPhotoPassMissingPhotosDocument() {
        CBMissingPhotosScreen missingPhotosScreen;
        CBPhotopassGalleryScreenDocument document = this.galleryMissingScreenDocument.getDocument();
        this._helpScreenData.setValue((document == null || (missingPhotosScreen = document.getMissingPhotosScreen()) == null) ? null : missingPhotosScreen.getV2());
    }

    @NotNull
    public final m0<CBHelpScreenV2> getHelpScreenData() {
        return this._helpScreenData;
    }
}
