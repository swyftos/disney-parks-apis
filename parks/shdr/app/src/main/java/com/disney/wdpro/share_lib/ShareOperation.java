package com.disney.wdpro.share_lib;

import android.content.Context;
import com.disney.wdpro.share_lib.shareimpl.ShareImageImpl;
import com.disney.wdpro.share_lib.shareimpl.ShareMiniProgramImpl;
import com.disney.wdpro.share_lib.shareimpl.WXLinkShareImpl;
import com.disney.wdpro.share_lib.wechatshare.WeChatShare;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class ShareOperation {
    private Context context;
    private int scene;
    private ShareContent shareContent;
    private ShareType shareType;

    public static ShareOperation newInstance(Context context, ShareType shareType, ShareContent shareContent) {
        ShareOperation shareOperation = new ShareOperation();
        shareOperation.shareType = shareType;
        shareOperation.shareContent = shareContent;
        shareOperation.context = context;
        return shareOperation;
    }

    public static ShareImageImpl withImage(Context context) {
        return new ShareImageImpl(context);
    }

    public static ShareMiniProgramImpl withMiniProgram(Context context) {
        return new ShareMiniProgramImpl(context);
    }

    public static WXLinkShareImpl withWXLinkShareImpl(Context context) {
        return new WXLinkShareImpl(context);
    }

    public void setScene(int i) {
        this.scene = i;
    }

    public void share() {
        int shareType = this.shareType.getShareType();
        if (shareType == 0) {
            WeChatShare weChatShare = new WeChatShare(this.context, this.shareContent);
            weChatShare.setScene(this.scene);
            weChatShare.shareContentWithUrl(this.shareContent);
        } else if (shareType == 1) {
            new WeChatShare(this.context, this.shareContent).shareMiniProgram(this.shareContent);
        } else {
            if (shareType != 2) {
                return;
            }
            WeChatShare weChatShare2 = new WeChatShare(this.context, this.shareContent);
            weChatShare2.setScene(this.scene);
            weChatShare2.shareImageToWx(this.shareContent);
        }
    }
}
