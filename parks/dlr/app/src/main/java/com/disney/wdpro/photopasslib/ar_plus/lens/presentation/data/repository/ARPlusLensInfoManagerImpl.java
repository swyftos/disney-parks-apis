package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository;

import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUIKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManagerImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "cbCameraScreen", "<init>", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)V", "", ARPlusLensActivity.LENS_ID, "iconUri", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "getLensDrawerDataUi", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusLensInfoManagerImpl implements ARPlusLensInfoManager {
    public static final int $stable = 8;

    @NotNull
    private final CBPhotoPassDocumentRepository<CBCameraScreenDocument> cbCameraScreen;

    @Inject
    public ARPlusLensInfoManagerImpl(@NotNull CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository) {
        Intrinsics.checkNotNullParameter(cBPhotoPassDocumentRepository, "cbCameraScreen");
        this.cbCameraScreen = cBPhotoPassDocumentRepository;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManager
    @NotNull
    public m<ARPlusLensInfoDrawerUI> getLensDrawerDataUi(@NotNull String lensId, @NotNull String iconUri) {
        ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUITransformToARPlusInfoUI;
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        Intrinsics.checkNotNullParameter(iconUri, "iconUri");
        try {
            CBCameraScreenDocument document = this.cbCameraScreen.getDocument();
            return (document == null || (aRPlusLensInfoDrawerUITransformToARPlusInfoUI = ARPlusLensInfoDrawerUIKt.transformToARPlusInfoUI(document, lensId, iconUri)) == null) ? new m.a((Object) null, new Throwable("Lens Not Found"), 1, (DefaultConstructorMarker) null) : new m.c(aRPlusLensInfoDrawerUITransformToARPlusInfoUI);
        } catch (Exception e) {
            e.getMessage();
            return new m.a((Object) null, e, 1, (DefaultConstructorMarker) null);
        }
    }
}
