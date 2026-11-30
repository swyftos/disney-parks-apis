package com.disney.wdpro.share_lib.shareimpl;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.share_lib.Utils;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/share_lib/shareimpl/WXLinkShareImpl;", "Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "title", "", "description", "thumbImage", "Landroid/graphics/Bitmap;", "webpageUrl", "getMediaObject", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "setTitle", "setDescription", "setWebpageUrl", "linkUrl", "setThumbImage", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WXLinkShareImpl extends ShareBaseImpl {
    private String description;
    private Bitmap thumbImage;
    private String title;
    private String webpageUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WXLinkShareImpl(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = "";
        this.description = "";
        this.webpageUrl = "";
    }

    @Override // com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl
    protected WXMediaMessage getMediaObject() {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = this.webpageUrl;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        String str = this.title;
        wXMediaMessage.title = str != null ? Utils.truncate$default(str, 0, 1, null) : null;
        String str2 = this.description;
        wXMediaMessage.description = str2 != null ? Utils.truncate$default(str2, 0, 1, null) : null;
        Bitmap bitmap = this.thumbImage;
        if (bitmap != null) {
            wXMediaMessage.thumbData = ShareBaseImpl.INSTANCE.scaleThumb(bitmap, 500, 400, 131072);
        }
        setTransaction("transaction_miniProgram" + System.currentTimeMillis());
        return wXMediaMessage;
    }

    public final WXLinkShareImpl setDescription(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.description = description;
        return this;
    }

    public final WXLinkShareImpl setThumbImage(Bitmap thumbImage) {
        Intrinsics.checkNotNullParameter(thumbImage, "thumbImage");
        this.thumbImage = thumbImage;
        return this;
    }

    public final WXLinkShareImpl setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        return this;
    }

    public final WXLinkShareImpl setWebpageUrl(String linkUrl) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        this.webpageUrl = linkUrl;
        return this;
    }
}
