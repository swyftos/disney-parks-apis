package com.disney.wdpro.share_lib.shareimpl;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.share_lib.ShareConstants;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\u0000J\u0006\u0010\u0016\u001a\u00020\u0000J\u0006\u0010\u0017\u001a\u00020\u0000J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/share_lib/shareimpl/ShareMiniProgramImpl;", "Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "miniProgramType", "", "miniProgramID", "", "miniProgramPath", "title", "description", "thumbImage", "Landroid/graphics/Bitmap;", "webpageUrl", "getMediaObject", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "setTitle", "setDescription", "setWebpageUrl", "setTypeTest", "setTypeRelease", "setTypePreview", "setMiniProgramID", "setMiniProgramPath", "setThumbImage", "shareToFavorite", "", "shareToTimeline", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareMiniProgramImpl extends ShareBaseImpl {
    private String description;
    private String miniProgramID;
    private String miniProgramPath;
    private int miniProgramType;
    private Bitmap thumbImage;
    private String title;
    private String webpageUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMiniProgramImpl(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.miniProgramID = ShareConstants.ZOOTOPIA_MINI_PROGRAM_ID;
        this.miniProgramPath = ShareConstants.ZOOTOPIA_MINI_PROGRAM_PATH;
        this.title = "";
        this.description = "";
        this.webpageUrl = "";
    }

    @Override // com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl
    protected WXMediaMessage getMediaObject() {
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.webpageUrl = this.webpageUrl;
        wXMiniProgramObject.miniprogramType = this.miniProgramType;
        wXMiniProgramObject.userName = this.miniProgramID;
        wXMiniProgramObject.path = this.miniProgramPath;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXMiniProgramObject);
        wXMediaMessage.title = this.title;
        wXMediaMessage.description = this.description;
        Bitmap bitmap = this.thumbImage;
        if (bitmap != null) {
            wXMediaMessage.thumbData = ShareBaseImpl.INSTANCE.scaleThumb(bitmap, 500, 400, 131072);
        }
        setTransaction("transaction_miniProgram" + System.currentTimeMillis());
        return wXMediaMessage;
    }

    public final ShareMiniProgramImpl setDescription(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.description = description;
        return this;
    }

    public final ShareMiniProgramImpl setMiniProgramID(String miniProgramID) {
        Intrinsics.checkNotNullParameter(miniProgramID, "miniProgramID");
        this.miniProgramID = miniProgramID;
        return this;
    }

    public final ShareMiniProgramImpl setMiniProgramPath(String miniProgramPath) {
        Intrinsics.checkNotNullParameter(miniProgramPath, "miniProgramPath");
        this.miniProgramPath = miniProgramPath;
        return this;
    }

    public final ShareMiniProgramImpl setThumbImage(Bitmap thumbImage) {
        Intrinsics.checkNotNullParameter(thumbImage, "thumbImage");
        this.thumbImage = thumbImage;
        return this;
    }

    public final ShareMiniProgramImpl setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        return this;
    }

    public final ShareMiniProgramImpl setTypePreview() {
        this.miniProgramType = 2;
        return this;
    }

    public final ShareMiniProgramImpl setTypeRelease() {
        this.miniProgramType = 0;
        return this;
    }

    public final ShareMiniProgramImpl setTypeTest() {
        this.miniProgramType = 1;
        return this;
    }

    public final ShareMiniProgramImpl setWebpageUrl(String webpageUrl) {
        Intrinsics.checkNotNullParameter(webpageUrl, "webpageUrl");
        this.webpageUrl = webpageUrl;
        return this;
    }

    @Override // com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl
    public void shareToFavorite() {
    }

    @Override // com.disney.wdpro.share_lib.shareimpl.ShareBaseImpl
    public void shareToTimeline() {
    }
}
