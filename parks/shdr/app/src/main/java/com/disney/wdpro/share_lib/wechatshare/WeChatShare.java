package com.disney.wdpro.share_lib.wechatshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.share_lib.ShareContent;
import com.disney.wdpro.share_lib.Utils;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class WeChatShare {
    private static final int DEFAULT_IMAGE_WIDTH = 200;
    private static final int DEFAULT_THUMB_SIZE = 600;
    private static final String MINI_PROGRAM_ID = "gh_d0b91e484d76";
    public static final String MINI_PROGRAM_PAGE_FINDER = "/pages/finder/finder";
    private static final String MINI_PROGRAM_TRANSACTION_PREFIX = "transaction_miniProgram";
    private Context context;
    private int scene;
    private ShareContent shareContent;
    private IWXAPI wxApi;
    private int imageWidth = 200;
    private int imageHeight = 200;

    public WeChatShare(Context context, ShareContent shareContent) {
        this.wxApi = WXAPIFactory.createWXAPI(context, context.getResources().getString(R.string.wechat_app_key), false);
        this.shareContent = shareContent;
        this.context = context;
    }

    private String buildTransactionString(String str) {
        return str + String.valueOf(System.currentTimeMillis());
    }

    private void setThumbImage(final WXMediaMessage wXMediaMessage, Bitmap bitmap) {
        if (!TextUtils.isEmpty(this.shareContent.getImageUrl()) || bitmap == null) {
            Glide.with(this.context).asBitmap().skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).load(this.shareContent.getImageUrl()).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.wechatshare.WeChatShare.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable drawable) {
                }

                public void onResourceReady(Bitmap bitmap2, Transition<? super Bitmap> transition) {
                    WeChatShare.this.shareWebLinkToWx(wXMediaMessage, bitmap2);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        } else {
            shareWebLinkToWx(wXMediaMessage, bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareWebLinkToWx(WXMediaMessage wXMediaMessage, Bitmap bitmap) {
        if (!this.wxApi.isWXAppInstalled()) {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.wx_uninstall_tips), 0).show();
            return;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, getImageWidth(), getImageHeight(), true);
        if (bitmapCreateScaledBitmap.getByteCount() > 32768) {
            bitmapCreateScaledBitmap = Utils.compressMatrix(bitmapCreateScaledBitmap);
        }
        wXMediaMessage.setThumbImage(bitmapCreateScaledBitmap);
        bitmapCreateScaledBitmap.recycle();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = String.valueOf(System.currentTimeMillis());
        req.message = wXMediaMessage;
        req.scene = this.scene;
        this.wxApi.sendReq(req);
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public void setScene(int i) {
        this.scene = i;
    }

    public void shareContentWithUrl(ShareContent shareContent) {
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = shareContent.getWebPageUrl();
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        wXMediaMessage.title = Utils.truncate(shareContent.getTitle(), 40);
        wXMediaMessage.description = Utils.truncate(shareContent.getDescription(), 40);
        setThumbImage(wXMediaMessage, shareContent.getMiniProgramBackgroundImage());
    }

    public void shareImageToWx(ShareContent shareContent) {
        Bitmap miniProgramBackgroundImage = shareContent.getMiniProgramBackgroundImage();
        while (miniProgramBackgroundImage.getByteCount() > 10485760) {
            miniProgramBackgroundImage = Utils.compressMatrix(miniProgramBackgroundImage);
        }
        WXImageObject wXImageObject = new WXImageObject(miniProgramBackgroundImage);
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXImageObject;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(miniProgramBackgroundImage, 600, 600, true);
        if (bitmapCreateScaledBitmap.getByteCount() > 32768) {
            bitmapCreateScaledBitmap = Utils.compressMatrix(bitmapCreateScaledBitmap);
        }
        wXMediaMessage.setThumbImage(bitmapCreateScaledBitmap);
        bitmapCreateScaledBitmap.recycle();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = String.valueOf(System.currentTimeMillis());
        req.message = wXMediaMessage;
        req.scene = this.scene;
        this.wxApi.sendReq(req);
    }

    public void shareMiniProgram(ShareContent shareContent) {
        WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
        wXMiniProgramObject.webpageUrl = shareContent.getWebPageUrl();
        wXMiniProgramObject.miniprogramType = 1;
        wXMiniProgramObject.userName = MINI_PROGRAM_ID;
        wXMiniProgramObject.path = shareContent.getMiniProgramPage();
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXMiniProgramObject);
        wXMediaMessage.title = Utils.truncate(shareContent.getTitle(), 40);
        wXMediaMessage.description = Utils.truncate(shareContent.getDescription(), 40);
        wXMediaMessage.setThumbImage(shareContent.getMiniProgramBackgroundImage());
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = buildTransactionString(MINI_PROGRAM_TRANSACTION_PREFIX);
        req.message = wXMediaMessage;
        req.scene = 0;
        this.wxApi.sendReq(req);
    }
}
