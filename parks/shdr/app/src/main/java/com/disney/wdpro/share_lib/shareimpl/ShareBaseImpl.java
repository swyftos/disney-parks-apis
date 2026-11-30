package com.disney.wdpro.share_lib.shareimpl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.widget.Toast;
import com.disney.wdpro.share_lib.R;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H$J\u0010\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u001a\u0010\u0018\u001a\u00020\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\"\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001e2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\f8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "wxApi", "Lcom/tencent/mm/opensdk/openapi/IWXAPI;", "transaction", "", "getTransaction", "()Ljava/lang/String;", "getMediaObject", "Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;", "setTransaction", "shareToSession", "", "shareToSessionWithCallback", "onShareSuccess", "Lkotlin/Function0;", "shareToTimeline", "shareToTimelineCallback", "shareToFavorite", "isWXAppInstalled", "", "share", "scene", "", "shareCallback", "Companion", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ShareBaseImpl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_THUMB_HEIGHT = 600;
    public static final int DEFAULT_THUMB_WIDTH = 400;
    private Context context;
    private String transaction;
    private IWXAPI wxApi;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007J \u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J(\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/share_lib/shareimpl/ShareBaseImpl$Companion;", "", "<init>", "()V", "DEFAULT_THUMB_WIDTH", "", "DEFAULT_THUMB_HEIGHT", "getBytesFromCompressBitmap", "", "bitmap", "Landroid/graphics/Bitmap;", "targetSizeKB", "zoomBitmap", "srcBitmap", "newWidth", "newHeight", "scaleThumb", "thumbBitmap", "dstWidth", "dstHeight", "maxThumbSize", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final byte[] getBytesFromCompressBitmap(Bitmap bitmap, int targetSizeKB) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 100;
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            while (byteArray.length > targetSizeKB && i >= 5) {
                i -= 5;
                byteArrayOutputStream.reset();
                bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            }
            try {
                byteArrayOutputStream.close();
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
            }
            Intrinsics.checkNotNull(byteArray);
            return byteArray;
        }

        public final byte[] scaleThumb(Bitmap thumbBitmap, int dstWidth, int dstHeight, int maxThumbSize) {
            Bitmap bitmapZoomBitmap;
            Intrinsics.checkNotNullParameter(thumbBitmap, "thumbBitmap");
            if (thumbBitmap.getWidth() > dstWidth || thumbBitmap.getHeight() > dstHeight) {
                bitmapZoomBitmap = zoomBitmap(thumbBitmap, dstWidth, dstHeight);
            } else {
                bitmapZoomBitmap = Bitmap.createBitmap(thumbBitmap);
                Intrinsics.checkNotNull(bitmapZoomBitmap);
            }
            byte[] bytesFromCompressBitmap = getBytesFromCompressBitmap(bitmapZoomBitmap, maxThumbSize);
            try {
                bitmapZoomBitmap.recycle();
                return bytesFromCompressBitmap;
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                return bytesFromCompressBitmap;
            }
        }

        public final Bitmap zoomBitmap(Bitmap srcBitmap, int newWidth, int newHeight) {
            Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
            int width = srcBitmap.getWidth();
            int height = srcBitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale((newWidth * 1.0f) / width, (newHeight * 1.0f) / height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(srcBitmap, 0, 0, width, height, matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        }
    }

    public ShareBaseImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.transaction = "";
        this.wxApi = WXAPIFactory.createWXAPI(context, context.getResources().getString(R.string.wechat_app_key), false);
    }

    public static final byte[] getBytesFromCompressBitmap(Bitmap bitmap, int i) {
        return INSTANCE.getBytesFromCompressBitmap(bitmap, i);
    }

    private final String getTransaction() {
        if (this.transaction.length() == 0) {
            this.transaction = String.valueOf(System.currentTimeMillis());
        }
        return this.transaction;
    }

    public static final byte[] scaleThumb(Bitmap bitmap, int i, int i2, int i3) {
        return INSTANCE.scaleThumb(bitmap, i, i2, i3);
    }

    private final void share(int scene) {
        shareCallback$default(this, scene, null, 2, null);
    }

    private final void shareCallback(int scene, Function0 onShareSuccess) {
        if (!isWXAppInstalled()) {
            Context context = this.context;
            Toast.makeText(context, context.getString(R.string.wx_uninstall_tips), 0).show();
            return;
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = getTransaction();
        req.message = getMediaObject();
        req.scene = scene;
        IWXAPI iwxapi = this.wxApi;
        if (iwxapi != null) {
            iwxapi.sendReq(req);
        }
        if (onShareSuccess != null) {
            onShareSuccess.mo3339invoke();
        }
    }

    static /* synthetic */ void shareCallback$default(ShareBaseImpl shareBaseImpl, int i, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareCallback");
        }
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        shareBaseImpl.shareCallback(i, function0);
    }

    public static /* synthetic */ void shareToSessionWithCallback$default(ShareBaseImpl shareBaseImpl, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareToSessionWithCallback");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        shareBaseImpl.shareToSessionWithCallback(function0);
    }

    public static /* synthetic */ void shareToTimelineCallback$default(ShareBaseImpl shareBaseImpl, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shareToTimelineCallback");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        shareBaseImpl.shareToTimelineCallback(function0);
    }

    public static final Bitmap zoomBitmap(Bitmap bitmap, int i, int i2) {
        return INSTANCE.zoomBitmap(bitmap, i, i2);
    }

    public final Context getContext() {
        return this.context;
    }

    protected abstract WXMediaMessage getMediaObject();

    public final boolean isWXAppInstalled() {
        IWXAPI iwxapi = this.wxApi;
        if (iwxapi != null) {
            return iwxapi.isWXAppInstalled();
        }
        return false;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public ShareBaseImpl setTransaction(String transaction) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.transaction = transaction;
        return this;
    }

    public void shareToFavorite() {
        share(2);
    }

    public void shareToSession() {
        shareToSessionWithCallback$default(this, null, 1, null);
    }

    public void shareToSessionWithCallback(Function0 onShareSuccess) {
        shareCallback(0, onShareSuccess);
    }

    public void shareToTimeline() {
        shareToTimelineCallback$default(this, null, 1, null);
    }

    public void shareToTimelineCallback(Function0 onShareSuccess) {
        shareCallback(1, onShareSuccess);
    }
}
