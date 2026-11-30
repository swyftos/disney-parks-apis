package com.disney.wdpro.share_lib;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import java.io.File;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J(\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010 \u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010 \u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0006\u001a\u00020\u0007J&\u0010!\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007JN\u0010$\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007JD\u0010$\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\b\u0010(\u001a\u0004\u0018\u00010\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010-\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/share_lib/QQShareUtils;", "Lcom/disney/wdpro/share_lib/BaseShare;", "<init>", "()V", "tencent", "Lcom/tencent/tauth/Tencent;", "listener", "Lcom/tencent/tauth/IUiListener;", "isInitSDK", "", "initTencentQQSdk", "", "applicationContext", "Landroid/content/Context;", "setShareCallbackIUiListener", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "", com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "shareToQQ", ActionFloatingViewItem.a, "Landroid/app/Activity;", "params", "Landroid/os/Bundle;", "shareToQzone", "shareImageToQQ", "imageFilePath", "", "imageBitmap", "Landroid/graphics/Bitmap;", "shareImageToQZone", "shareNetworkImageToQQ", "imageUrl", "isShareToQzone", "shareLinkToQQorQZone", "isShareQZone", "iconUrl", "bitmapIcon", "linkTitle", "linkDescription", "linkUrl", "iconFile", "Ljava/io/File;", "qqAppInstalledOnError", "Companion", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QQShareUtils extends BaseShare {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy instance$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.share_lib.QQShareUtils$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return QQShareUtils.instance_delegate$lambda$1();
        }
    });
    private boolean isInitSDK;
    private IUiListener listener;
    private Tencent tencent;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/share_lib/QQShareUtils$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/share_lib/QQShareUtils;", "getInstance", "()Lcom/disney/wdpro/share_lib/QQShareUtils;", "instance$delegate", "Lkotlin/Lazy;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QQShareUtils getInstance() {
            return (QQShareUtils) QQShareUtils.instance$delegate.getValue();
        }
    }

    private QQShareUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final QQShareUtils instance_delegate$lambda$1() {
        return new QQShareUtils();
    }

    private final void qqAppInstalledOnError(Activity activity, IUiListener listener) {
        listener.onError(new UiError(getNotInstalledAppErrorCode(), activity.getString(R.string.share_not_installed_qq_tips), ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shareLinkToQQorQZone(Activity activity, boolean isShareQZone, File iconFile, String linkTitle, String linkDescription, String linkUrl, IUiListener listener) {
        Tencent tencent = this.tencent;
        if (tencent == null) {
            return;
        }
        if (tencent != null && !tencent.isQQInstalled(activity)) {
            qqAppInstalledOnError(activity, listener);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", linkTitle != null ? Utils.truncate$default(linkTitle, 0, 1, null) : null);
        bundle.putString(ErrorBundle.SUMMARY_ENTRY, linkDescription != null ? Utils.truncate$default(linkDescription, 0, 1, null) : null);
        bundle.putString("targetUrl", linkUrl);
        if (!isShareQZone) {
            bundle.putString("imageUrl", iconFile.getAbsolutePath());
            bundle.putString("appName", activity.getString(R.string.app_name));
            Tencent tencent2 = this.tencent;
            if (tencent2 != null) {
                tencent2.shareToQQ(activity, bundle, listener);
                return;
            }
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(iconFile.getAbsolutePath());
        bundle.putStringArrayList("imageUrl", arrayList);
        Tencent tencent3 = this.tencent;
        if (tencent3 != null) {
            tencent3.shareToQzone(activity, bundle, listener);
        }
    }

    public final void initTencentQQSdk(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        if (this.isInitSDK) {
            return;
        }
        this.isInitSDK = true;
        Tencent.setIsPermissionGranted(true);
        this.tencent = Tencent.createInstance(applicationContext.getResources().getString(R.string.qq_app_id), applicationContext, getAppAuthorities(applicationContext));
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data) {
        IUiListener iUiListener = this.listener;
        if (iUiListener != null) {
            Tencent.onActivityResultData(requestCode, resultCode, data, iUiListener);
        }
    }

    public final void onActivityResult(int requestCode, int resultCode, Intent data, IUiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Tencent.onActivityResultData(requestCode, resultCode, data, listener);
    }

    public final void setShareCallbackIUiListener(IUiListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void shareImageToQQ(final Activity activity, Bitmap imageBitmap, final IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        compressImageInBackground(activity, imageBitmap, getMaxImageSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.QQShareUtils.shareImageToQQ.1
            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionComplete(File imageFile) {
                Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                String absolutePath = imageFile.getAbsolutePath();
                QQShareUtils qQShareUtils = QQShareUtils.this;
                Activity activity2 = activity;
                Intrinsics.checkNotNull(absolutePath);
                qQShareUtils.shareImageToQQ(activity2, absolutePath, listener);
            }

            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionError() {
                listener.onError(new UiError(QQShareUtils.this.getImageCompressionErrorCode(), "", ""));
            }
        });
    }

    public final void shareImageToQQ(Activity activity, String imageFilePath, IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageFilePath, "imageFilePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Tencent tencent = this.tencent;
        if (tencent == null) {
            return;
        }
        if (tencent != null && !tencent.isQQInstalled(activity)) {
            qqAppInstalledOnError(activity, listener);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 5);
        bundle.putString("appName", activity.getString(R.string.app_name));
        bundle.putString("imageLocalUrl", imageFilePath);
        Tencent tencent2 = this.tencent;
        if (tencent2 != null) {
            tencent2.shareToQQ(activity, bundle, listener);
        }
    }

    public final void shareImageToQZone(final Activity activity, Bitmap imageBitmap, final IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        compressImageInBackground(activity, imageBitmap, getMaxImageSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.QQShareUtils.shareImageToQZone.1
            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionComplete(File imageFile) {
                Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                String absolutePath = imageFile.getAbsolutePath();
                QQShareUtils qQShareUtils = QQShareUtils.this;
                Activity activity2 = activity;
                Intrinsics.checkNotNull(absolutePath);
                qQShareUtils.shareImageToQZone(activity2, absolutePath, listener);
            }

            @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
            public void onCompressionError() {
                listener.onError(new UiError(QQShareUtils.this.getImageCompressionErrorCode(), "", ""));
            }
        });
    }

    public final void shareImageToQZone(Activity activity, String imageFilePath, IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageFilePath, "imageFilePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Tencent tencent = this.tencent;
        if (tencent == null) {
            return;
        }
        if (tencent != null && !tencent.isQQInstalled(activity)) {
            qqAppInstalledOnError(activity, listener);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 3);
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(imageFilePath);
        bundle.putStringArrayList("imageUrl", arrayList);
        Tencent tencent2 = this.tencent;
        if (tencent2 != null) {
            tencent2.publishToQzone(activity, bundle, listener);
        }
    }

    public final void shareLinkToQQorQZone(final Activity activity, final boolean isShareQZone, String iconUrl, Bitmap bitmapIcon, final String linkTitle, final String linkDescription, final String linkUrl, final IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!TextUtils.isEmpty(iconUrl)) {
            Glide.with(activity.getBaseContext()).asBitmap().load(iconUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.QQShareUtils.shareLinkToQQorQZone.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    QQShareUtils.this.shareLinkToQQorQZone(activity, isShareQZone, "", bitmap, linkTitle, linkDescription, linkUrl, listener);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        } else if (bitmapIcon != null) {
            compressImageInBackground(activity, bitmapIcon, getMaxThumbDataSizeInKB(), new BaseShare.CompressionCallback() { // from class: com.disney.wdpro.share_lib.QQShareUtils.shareLinkToQQorQZone.2
                @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
                public void onCompressionComplete(File imageFile) {
                    Intrinsics.checkNotNullParameter(imageFile, "imageFile");
                    QQShareUtils.this.shareLinkToQQorQZone(activity, isShareQZone, imageFile, linkTitle, linkDescription, linkUrl, listener);
                }

                @Override // com.disney.wdpro.share_lib.BaseShare.CompressionCallback
                public void onCompressionError() {
                    listener.onError(new UiError(QQShareUtils.this.getImageCompressionErrorCode(), "", ""));
                }
            });
        }
    }

    public final void shareNetworkImageToQQ(final Activity activity, String imageUrl, final boolean isShareToQzone, final IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Glide.with(activity.getBaseContext()).asBitmap().load(imageUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.QQShareUtils.shareNetworkImageToQQ.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                if (isShareToQzone) {
                    this.shareImageToQZone(activity, bitmap, listener);
                } else {
                    this.shareImageToQQ(activity, bitmap, listener);
                }
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }
        });
    }

    public final void shareToQQ(Activity activity, Bundle params, IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Tencent tencent = this.tencent;
        if (tencent == null) {
            return;
        }
        if (tencent != null && !tencent.isQQInstalled(activity)) {
            qqAppInstalledOnError(activity, listener);
            return;
        }
        Tencent tencent2 = this.tencent;
        if (tencent2 != null) {
            tencent2.shareToQQ(activity, params, listener);
        }
    }

    public final void shareToQzone(Activity activity, Bundle params, IUiListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Tencent tencent = this.tencent;
        if (tencent == null) {
            return;
        }
        if (tencent != null && !tencent.isQQInstalled(activity)) {
            qqAppInstalledOnError(activity, listener);
            return;
        }
        Tencent tencent2 = this.tencent;
        if (tencent2 != null) {
            tencent2.shareToQzone(activity, params, listener);
        }
    }
}
