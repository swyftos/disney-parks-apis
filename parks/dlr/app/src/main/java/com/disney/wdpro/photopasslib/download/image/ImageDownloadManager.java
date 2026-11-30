package com.disney.wdpro.photopasslib.download.image;

import android.graphics.Bitmap;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.models.RequestImage;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/download/image/ImageDownloadManager;", "", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/models/RequestImage;", "requestImage", "Landroid/graphics/Bitmap$CompressFormat;", "compressFormat", "", "quality", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lkotlin/Pair;", "", "downloadImage", "(Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/models/RequestImage;Landroid/graphics/Bitmap$CompressFormat;I)Lcom/disney/wdpro/photopasscommons/ext/m;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ImageDownloadManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ m downloadImage$default(ImageDownloadManager imageDownloadManager, RequestImage requestImage, Bitmap.CompressFormat compressFormat, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadImage");
        }
        if ((i2 & 2) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i2 & 4) != 0) {
            i = 100;
        }
        return imageDownloadManager.downloadImage(requestImage, compressFormat, i);
    }

    @NotNull
    m<Pair<RequestImage, byte[]>> downloadImage(@NotNull RequestImage requestImage, @NotNull Bitmap.CompressFormat compressFormat, int quality);
}
