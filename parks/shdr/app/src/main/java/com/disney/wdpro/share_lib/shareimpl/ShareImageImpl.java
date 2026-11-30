package com.disney.wdpro.share_lib.shareimpl;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.share_lib.Utils;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0014J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/share_lib/shareimpl/ShareImageImpl;", "Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "image", "Landroid/graphics/Bitmap;", "thumbImage", "getMediaObject", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "setImage", "setThumbImage", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareImageImpl extends ShareBaseImpl {
    private Bitmap image;
    private Bitmap thumbImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareImageImpl(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl
    protected WXMediaMessage getMediaObject() throws Throwable {
        if (this.image == null) {
            throw new Throwable("image cannot be null");
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        while (true) {
            Bitmap bitmap = this.image;
            Intrinsics.checkNotNull(bitmap);
            if (bitmap.getByteCount() <= 10485760) {
                break;
            }
            Bitmap bitmap2 = this.image;
            Intrinsics.checkNotNull(bitmap2);
            this.image = Utils.compressMatrix(bitmap2);
        }
        wXMediaMessage.mediaObject = new WXImageObject(this.image);
        ShareBaseImpl.Companion companion = ShareBaseImpl.INSTANCE;
        Bitmap bitmap3 = this.thumbImage;
        if (bitmap3 == null) {
            bitmap3 = this.image;
            Intrinsics.checkNotNull(bitmap3);
        }
        wXMediaMessage.thumbData = companion.scaleThumb(bitmap3, 400, 600, 32768);
        return wXMediaMessage;
    }

    public final ShareImageImpl setImage(Bitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        return this;
    }

    public final ShareImageImpl setThumbImage(Bitmap thumbImage) {
        Intrinsics.checkNotNullParameter(thumbImage, "thumbImage");
        this.thumbImage = thumbImage;
        return this;
    }
}
