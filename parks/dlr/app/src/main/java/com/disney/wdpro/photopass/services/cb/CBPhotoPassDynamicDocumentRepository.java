package com.disney.wdpro.photopass.services.cb;

import com.google.ar.core.ImageMetadata;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J#\u0010\u0004\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDynamicDocumentRepository;", "T", "Ljava/io/Serializable;", "", "getDocument", "docName", "Lcom/disney/wdpro/photopass/services/cb/CBDocumentName;", "docParam", "", "(Lcom/disney/wdpro/photopass/services/cb/CBDocumentName;Ljava/lang/String;)Ljava/io/Serializable;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface CBPhotoPassDynamicDocumentRepository<T extends Serializable> {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Serializable getDocument$default(CBPhotoPassDynamicDocumentRepository cBPhotoPassDynamicDocumentRepository, CBDocumentName cBDocumentName, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDocument");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return cBPhotoPassDynamicDocumentRepository.getDocument(cBDocumentName, str);
    }

    @Nullable
    T getDocument(@NotNull CBDocumentName docName, @Nullable String docParam);
}
