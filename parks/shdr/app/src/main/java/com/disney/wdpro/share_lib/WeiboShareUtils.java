package com.disney.wdpro.share_lib;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.sina.weibo.sdk.api.ImageObject;
import com.sina.weibo.sdk.api.MultiImageObject;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.openapi.IWBAPI;
import com.sina.weibo.sdk.openapi.SdkListener;
import com.sina.weibo.sdk.openapi.WBAPIFactory;
import com.sina.weibo.sdk.share.WbShareCallback;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 K2\u00020\u0001:\u0001KB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2 \b\u0002\u0010\u0018\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b#\u0010$J'\u0010'\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010(J)\u0010+\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,JE\u0010/\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010)¢\u0006\u0004\b/\u00100JC\u00101\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b1\u00100J9\u00102\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b2\u00103J'\u00105\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u00104\u001a\u00020)¢\u0006\u0004\b5\u0010,J9\u00108\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u00104\u001a\u00020)2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u000106¢\u0006\u0004\b8\u00109J7\u0010>\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0016\u0010=\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<¢\u0006\u0004\b>\u0010?JI\u0010@\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u00042\u0016\u0010=\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u000106¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010GR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/disney/wdpro/share_lib/WeiboShareUtils;", "Lcom/disney/wdpro/share_lib/BaseShare;", "<init>", "()V", "", "linkTitle", "linkDescription", "linkUrl", "Ljava/io/File;", "imageFile", "Lcom/sina/weibo/sdk/api/WebpageObject;", "buildWeiboLinkShareModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Lcom/sina/weibo/sdk/api/WebpageObject;", "Landroid/app/Activity;", ActionFloatingViewItem.a, "", "wbAppInstalledOnError", "(Landroid/app/Activity;)V", "Landroid/content/Context;", "context", "initWeiBoSdk", "(Landroid/content/Context;)V", "Lkotlin/Function2;", "", "bindStatus", "startAuth", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function2;)V", "Lcom/sina/weibo/sdk/share/WbShareCallback;", "wbShareCallback", "setWbShareCallback", "(Lcom/sina/weibo/sdk/share/WbShareCallback;)V", "Landroid/content/Intent;", "data", "onActivityResult", "(Landroid/content/Intent;)V", "doResultIntent", "(Landroid/content/Intent;Lcom/sina/weibo/sdk/share/WbShareCallback;)V", "shareContent", "imageUrl", "shareNetworkImageToWeibo", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "shareToWeibo", "(Landroid/app/Activity;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "iconUrl", "iconBitmap", "shareLinkToWeibo", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "shareWebLinkToWeibo", "shareImageTextLinkToWeibo", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "imageBitmap", "shareCompressionImagesToWeibo", "Lkotlin/Function0;", "onShareSuccess", "shareCompressionImagesToWeiboCallback", "(Landroid/app/Activity;Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/ArrayList;", "Landroid/net/Uri;", "Lkotlin/collections/ArrayList;", "imageUris", "shareMultiImagesToWeibo", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/ArrayList;)V", "shareMultiImagesToWeiboCallback", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;)V", "Lcom/sina/weibo/sdk/openapi/IWBAPI;", "getWeiBoApi", "()Lcom/sina/weibo/sdk/openapi/IWBAPI;", "weiBoApi", "Lcom/sina/weibo/sdk/openapi/IWBAPI;", "Lcom/sina/weibo/sdk/share/WbShareCallback;", "", "isInitSDK", "Z", "Companion", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WeiboShareUtils extends BaseShare {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return WeiboShareUtils.instance_delegate$lambda$0();
        }
    });
    private boolean isInitSDK;
    private WbShareCallback wbShareCallback;
    private IWBAPI weiBoApi;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/share_lib/WeiboShareUtils$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/share_lib/WeiboShareUtils;", "getInstance", "()Lcom/disney/wdpro/share_lib/WeiboShareUtils;", "instance$delegate", "Lkotlin/Lazy;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WeiboShareUtils getInstance() {
            return (WeiboShareUtils) WeiboShareUtils.instance$delegate.getValue();
        }
    }

    private WeiboShareUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebpageObject buildWeiboLinkShareModel(String linkTitle, String linkDescription, String linkUrl, File imageFile) {
        WebpageObject webpageObject = new WebpageObject();
        webpageObject.identify = UUID.randomUUID().toString();
        if (!TextUtils.isEmpty(linkTitle)) {
            webpageObject.title = linkTitle != null ? Utils.truncate$default(linkTitle, 0, 1, null) : null;
        }
        if (!TextUtils.isEmpty(linkDescription)) {
            webpageObject.description = linkDescription != null ? Utils.truncate$default(linkDescription, 0, 1, null) : null;
        }
        webpageObject.thumbData = ByteStreamsKt.readBytes(new FileInputStream(imageFile));
        webpageObject.actionUrl = linkUrl;
        return webpageObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WeiboShareUtils instance_delegate$lambda$0() {
        return new WeiboShareUtils();
    }

    public static /* synthetic */ void shareCompressionImagesToWeiboCallback$default(WeiboShareUtils weiboShareUtils, Activity activity, String str, Bitmap bitmap, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        weiboShareUtils.shareCompressionImagesToWeiboCallback(activity, str, bitmap, function0);
    }

    public static /* synthetic */ void shareMultiImagesToWeiboCallback$default(WeiboShareUtils weiboShareUtils, Activity activity, String str, ArrayList arrayList, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        weiboShareUtils.shareMultiImagesToWeiboCallback(activity, str, arrayList, function0);
    }

    public static /* synthetic */ void startAuth$default(WeiboShareUtils weiboShareUtils, Activity activity, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        weiboShareUtils.startAuth(activity, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wbAppInstalledOnError(Activity activity) {
        WbShareCallback wbShareCallback = this.wbShareCallback;
        if (wbShareCallback != null) {
            wbShareCallback.onError(new UiError(getNotInstalledAppErrorCode(), activity.getString(R.string.share_not_installed_weibo_tips), ""));
        }
    }

    public final void doResultIntent(Intent data, WbShareCallback wbShareCallback) {
        Intrinsics.checkNotNullParameter(wbShareCallback, "wbShareCallback");
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi == null || iwbapi == null) {
            return;
        }
        iwbapi.doResultIntent(data, wbShareCallback);
    }

    public final IWBAPI getWeiBoApi() {
        return this.weiBoApi;
    }

    public final void initWeiBoSdk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.isInitSDK) {
            return;
        }
        this.isInitSDK = true;
        this.weiBoApi = WBAPIFactory.createWBAPI(context);
        AuthInfo authInfo = new AuthInfo(context, context.getResources().getString(R.string.weibo_app_id), context.getResources().getString(R.string.weibo_app_redirect_url), "SCOPE");
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi != null) {
            iwbapi.registerApp(context, authInfo, new SdkListener() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.initWeiBoSdk.1
                public void onInitFailure(Exception p0) {
                }

                @Override // com.sina.weibo.sdk.openapi.SdkListener
                public void onInitSuccess() {
                }
            });
        }
    }

    public final void onActivityResult(Intent data) {
        WbShareCallback wbShareCallback;
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi == null || (wbShareCallback = this.wbShareCallback) == null || iwbapi == null) {
            return;
        }
        iwbapi.doResultIntent(data, wbShareCallback);
    }

    public final void setWbShareCallback(WbShareCallback wbShareCallback) {
        Intrinsics.checkNotNullParameter(wbShareCallback, "wbShareCallback");
        this.wbShareCallback = wbShareCallback;
    }

    public final void shareCompressionImagesToWeibo(Activity activity, String shareContent, Bitmap imageBitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        shareCompressionImagesToWeiboCallback(activity, shareContent, imageBitmap, null);
    }

    public final void shareCompressionImagesToWeiboCallback(final Activity activity, final String shareContent, Bitmap imageBitmap, final Function0 onShareSuccess) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        compressImageInBackground(activity, imageBitmap, getMaxImageSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.shareCompressionImagesToWeiboCallback.1
            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionComplete(File imageFile) {
                Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                Uri fileUri = WeiboShareUtils.this.getFileUri(activity, imageFile);
                ArrayList<Uri> arrayList = new ArrayList<>();
                arrayList.add(fileUri);
                WeiboShareUtils.this.shareMultiImagesToWeiboCallback(activity, shareContent, arrayList, onShareSuccess);
            }

            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionError() {
            }
        });
    }

    public final void shareImageTextLinkToWeibo(final Activity activity, final String linkTitle, final String linkDescription, final String linkUrl, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        compressImageInBackground(activity, bitmap, getMaxThumbDataSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.shareImageTextLinkToWeibo.1
            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionComplete(File imageFile) {
                Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                if (WeiboShareUtils.this.weiBoApi == null) {
                    return;
                }
                IWBAPI iwbapi = WeiboShareUtils.this.weiBoApi;
                if (iwbapi != null && !iwbapi.isWBAppInstalled()) {
                    WeiboShareUtils.this.wbAppInstalledOnError(activity);
                    return;
                }
                WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
                String str = linkTitle + " " + linkDescription + " " + linkUrl;
                TextObject textObject = new TextObject();
                if (!TextUtils.isEmpty(str)) {
                    textObject.text = str;
                    weiboMultiMessage.textObject = textObject;
                }
                Uri fileUri = WeiboShareUtils.this.getFileUri(activity, imageFile);
                ArrayList arrayList = new ArrayList();
                arrayList.add(fileUri);
                if (!arrayList.isEmpty()) {
                    MultiImageObject multiImageObject = new MultiImageObject();
                    multiImageObject.imageList = arrayList;
                    weiboMultiMessage.multiImageObject = multiImageObject;
                }
                IWBAPI iwbapi2 = WeiboShareUtils.this.weiBoApi;
                if (iwbapi2 != null) {
                    iwbapi2.shareMessage(activity, weiboMultiMessage, false);
                }
            }

            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionError() {
                WbShareCallback wbShareCallback = WeiboShareUtils.this.wbShareCallback;
                if (wbShareCallback != null) {
                    wbShareCallback.onError(new UiError(WeiboShareUtils.this.getImageCompressionErrorCode(), "", ""));
                }
            }
        });
    }

    public final void shareLinkToWeibo(final Activity activity, final String linkUrl, String iconUrl, final String linkTitle, final String linkDescription, Bitmap iconBitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi == null) {
            return;
        }
        if (iwbapi != null && !iwbapi.isWBAppInstalled()) {
            wbAppInstalledOnError(activity);
        } else if (!TextUtils.isEmpty(iconUrl)) {
            Glide.with(activity.getBaseContext()).asBitmap().load(iconUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.shareLinkToWeibo.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    WeiboShareUtils.this.shareImageTextLinkToWeibo(activity, linkTitle, linkDescription, linkUrl, bitmap);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        } else if (iconBitmap != null) {
            shareImageTextLinkToWeibo(activity, linkTitle, linkDescription, linkUrl, iconBitmap);
        }
    }

    public final void shareMultiImagesToWeibo(Activity activity, String shareContent, ArrayList<Uri> imageUris) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        shareMultiImagesToWeiboCallback(activity, shareContent, imageUris, null);
    }

    public final void shareMultiImagesToWeiboCallback(Activity activity, String shareContent, ArrayList<Uri> imageUris, Function0 onShareSuccess) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi == null) {
            return;
        }
        if (iwbapi != null && !iwbapi.isWBAppInstalled()) {
            wbAppInstalledOnError(activity);
            return;
        }
        WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
        if (!TextUtils.isEmpty(shareContent)) {
            TextObject textObject = new TextObject();
            textObject.text = shareContent;
            weiboMultiMessage.textObject = textObject;
        }
        MultiImageObject multiImageObject = new MultiImageObject();
        multiImageObject.imageList = imageUris;
        weiboMultiMessage.multiImageObject = multiImageObject;
        if (onShareSuccess != null) {
            onShareSuccess.mo3339invoke();
        }
        IWBAPI iwbapi2 = this.weiBoApi;
        if (iwbapi2 != null) {
            iwbapi2.shareMessage(activity, weiboMultiMessage, true);
        }
    }

    public final void shareNetworkImageToWeibo(final Activity activity, final String shareContent, String imageUrl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Glide.with(activity.getBaseContext()).asBitmap().load(imageUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.shareNetworkImageToWeibo.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                WeiboShareUtils.this.shareCompressionImagesToWeibo(activity, shareContent, bitmap);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }
        });
    }

    public final void shareToWeibo(Activity activity, String shareContent, Bitmap bitmap) {
        IWBAPI iwbapi;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IWBAPI iwbapi2 = this.weiBoApi;
        if (iwbapi2 == null) {
            return;
        }
        if (iwbapi2 != null && !iwbapi2.isWBAppInstalled()) {
            wbAppInstalledOnError(activity);
            return;
        }
        WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
        if (!TextUtils.isEmpty(shareContent)) {
            TextObject textObject = new TextObject();
            textObject.text = shareContent;
            weiboMultiMessage.textObject = textObject;
        }
        if (bitmap != null) {
            ImageObject imageObject = new ImageObject();
            imageObject.setImageData(bitmap);
            weiboMultiMessage.imageObject = imageObject;
        }
        if ((TextUtils.isEmpty(shareContent) && bitmap == null) || (iwbapi = this.weiBoApi) == null) {
            return;
        }
        iwbapi.shareMessage(activity, weiboMultiMessage, true);
    }

    public final void shareWebLinkToWeibo(final Activity activity, final String shareContent, final String linkTitle, final String linkDescription, final String linkUrl, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        compressImageInBackground(activity, bitmap, getMaxThumbDataSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.shareWebLinkToWeibo.1
            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionComplete(File imageFile) {
                Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                if (WeiboShareUtils.this.weiBoApi == null) {
                    return;
                }
                IWBAPI iwbapi = WeiboShareUtils.this.weiBoApi;
                if (iwbapi != null && !iwbapi.isWBAppInstalled()) {
                    WeiboShareUtils.this.wbAppInstalledOnError(activity);
                    return;
                }
                WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
                weiboMultiMessage.mediaObject = WeiboShareUtils.this.buildWeiboLinkShareModel(linkTitle, linkDescription, linkUrl, imageFile);
                if (!TextUtils.isEmpty(shareContent)) {
                    TextObject textObject = new TextObject();
                    textObject.text = shareContent;
                    weiboMultiMessage.textObject = textObject;
                }
                IWBAPI iwbapi2 = WeiboShareUtils.this.weiBoApi;
                if (iwbapi2 != null) {
                    iwbapi2.shareMessage(activity, weiboMultiMessage, true);
                }
            }

            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionError() {
                WbShareCallback wbShareCallback = WeiboShareUtils.this.wbShareCallback;
                if (wbShareCallback != null) {
                    wbShareCallback.onError(new UiError(WeiboShareUtils.this.getImageCompressionErrorCode(), "", ""));
                }
            }
        });
    }

    public final void startAuth(Activity activity, final Function2 bindStatus) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IWBAPI iwbapi = this.weiBoApi;
        if (iwbapi != null) {
            iwbapi.authorizeClient(activity, new WbAuthListener() { // from class: com.disney.wdpro.share_lib.WeiboShareUtils.startAuth.1
                @Override // com.sina.weibo.sdk.auth.WbAuthListener
                public void onCancel() {
                    Function2 function2 = bindStatus;
                    if (function2 != null) {
                        function2.invoke(-1, "");
                    }
                }

                @Override // com.sina.weibo.sdk.auth.WbAuthListener
                public void onComplete(Oauth2AccessToken p0) {
                    Function2 function2 = bindStatus;
                    if (function2 != null) {
                        function2.invoke(0, p0 != null ? p0.getUid() : null);
                    }
                }

                @Override // com.sina.weibo.sdk.auth.WbAuthListener
                public void onError(UiError p0) {
                    Function2 function2 = bindStatus;
                    if (function2 != null) {
                        function2.invoke(p0 != null ? Integer.valueOf(p0.errorCode) : null, "");
                    }
                }
            });
        }
    }
}
