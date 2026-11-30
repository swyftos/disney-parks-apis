package com.disney.wdpro.photopasslib.download.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.b;
import com.bumptech.glide.k;
import com.bumptech.glide.request.d;
import com.disney.wdpro.photopasscommons.ext.e;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.models.RequestImage;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zg.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/photopasslib/download/image/ImageDownloadManagerImpl;", "Lcom/disney/wdpro/photopasslib/download/image/ImageDownloadManager;", "Landroid/content/Context;", "context", "", "timeout", "<init>", "(Landroid/content/Context;J)V", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/models/RequestImage;", "requestImage", "Landroid/graphics/Bitmap$CompressFormat;", "compressFormat", "", "quality", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lkotlin/Pair;", "", "downloadImage", "(Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/models/RequestImage;Landroid/graphics/Bitmap$CompressFormat;I)Lcom/disney/wdpro/photopasscommons/ext/m;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "J", "getTimeout", "()J", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageDownloadManagerImpl implements ImageDownloadManager {
    public static final int DEFAULT_QUALITY_COMPRESS = 100;
    public static final long TIMEOUT_SECONDS = 20;

    @NotNull
    private final Context context;
    private final long timeout;
    public static final int $stable = 8;

    public ImageDownloadManagerImpl(@NotNull Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.timeout = j;
    }

    @Override // com.disney.wdpro.photopasslib.download.image.ImageDownloadManager
    @NotNull
    public m<Pair<RequestImage, byte[]>> downloadImage(@NotNull RequestImage requestImage, @NotNull Bitmap.CompressFormat compressFormat, int quality) {
        Intrinsics.checkNotNullParameter(requestImage, "requestImage");
        Intrinsics.checkNotNullParameter(compressFormat, "compressFormat");
        try {
            k kVarT = b.t(this.context);
            Intrinsics.checkNotNullExpressionValue(kVarT, "with(...)");
            d dVarP0 = kVarT.b().g(j.c).K0(requestImage.getImageUrl()).P0();
            Intrinsics.checkNotNullExpressionValue(dVarP0, "submit(...)");
            Bitmap bitmap = (Bitmap) dVarP0.get(this.timeout, TimeUnit.SECONDS);
            Intrinsics.checkNotNull(bitmap);
            byte[] bArrB = e.b(bitmap, compressFormat, quality);
            kVarT.f(dVarP0);
            return !(bArrB.length == 0) ? new m.c(new Pair(requestImage, bArrB)) : new m.a((Object) null, new Exception("The image couldn't download"), 1, (DefaultConstructorMarker) null);
        } catch (Exception e) {
            e.getLocalizedMessage();
            return new m.a((Object) null, e, 1, (DefaultConstructorMarker) null);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public /* synthetic */ ImageDownloadManagerImpl(Context context, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? 20L : j);
    }
}
