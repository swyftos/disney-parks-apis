package com.disney.wdpro.share_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0016\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b¢\u0006\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/share_lib/Utils;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "bm", "compressMatrix", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "", "maxLength", "truncate", "(Ljava/lang/String;I)Ljava/lang/String;", "shareChannel", "Lcom/disney/wdpro/share_lib/track/TrackingBean;", "trackingBean", "getDeeplinkName", "(Ljava/lang/String;Lcom/disney/wdpro/share_lib/track/TrackingBean;)Ljava/lang/String;", "input", "removeBackslashes", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "thumbUrl", "Lkotlin/Function1;", "", "callback", "loadThumb", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "staticBaseUrl", "routerCodeValue", "shareChannelTrackingValue", "getShareRouterCodeUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/share_lib/track/TrackingBean;)Ljava/lang/String;", "shareUrl", "getShareUrlFormat", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/share_lib/track/TrackingBean;)Ljava/lang/String;", "pageCategory", "originPage", "getSharePageCategoryUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "shareTextStrMaxLength", "I", "omitStr", "Ljava/lang/String;", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Utils {
    public static final Utils INSTANCE = new Utils();
    private static final String omitStr = "...";
    public static final int shareTextStrMaxLength = 40;

    private Utils() {
    }

    public static final Bitmap compressMatrix(Bitmap bm) {
        Intrinsics.checkNotNullParameter(bm, "bm");
        Matrix matrix = new Matrix();
        matrix.setScale(0.5f, 0.5f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bm, 0, 0, bm.getWidth(), bm.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final String getDeeplinkName(String shareChannel, TrackingBean trackingBean) {
        if (trackingBean == null) {
            return "";
        }
        String str = "&deeplink_name=" + trackingBean.getScreenType() + "-na-" + INSTANCE.removeBackslashes(trackingBean.getPageName()) + "-share-" + shareChannel;
        return str == null ? "" : str;
    }

    private final String removeBackslashes(String input) {
        return (input == null || input.length() == 0) ? "" : StringsKt.replace$default(input, "/", BridgeUtil.UNDERLINE_STR, false, 4, (Object) null);
    }

    public static final String truncate(String str, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i <= 0 || str.length() <= i || (i2 = i - 3) <= 0) {
            return str;
        }
        return StringsKt.take(str, i2) + omitStr;
    }

    public static /* synthetic */ String truncate$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 40;
        }
        return truncate(str, i);
    }

    public final String getSharePageCategoryUrl(String staticBaseUrl, String pageCategory, String originPage) {
        Intrinsics.checkNotNullParameter(staticBaseUrl, "staticBaseUrl");
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        Intrinsics.checkNotNullParameter(originPage, "originPage");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(staticBaseUrl + "/smed-landing-web/share/poster?category=%s&language=%s&isMobile=true&originPage=%s", Arrays.copyOf(new Object[]{pageCategory, ACPUtils.getLanguage(), originPage}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getShareRouterCodeUrl(String staticBaseUrl, String routerCodeValue, String shareChannelTrackingValue, TrackingBean trackingBean) {
        Intrinsics.checkNotNullParameter(staticBaseUrl, "staticBaseUrl");
        Intrinsics.checkNotNullParameter(routerCodeValue, "routerCodeValue");
        Intrinsics.checkNotNullParameter(shareChannelTrackingValue, "shareChannelTrackingValue");
        String deeplinkName = getDeeplinkName(shareChannelTrackingValue, trackingBean);
        String str = staticBaseUrl + "/smed-landing-web/share/category?isMobile=true&routerCode=" + routerCodeValue + "&language=" + ACPUtils.getLanguage();
        if (TextUtils.isEmpty(deeplinkName)) {
            return str;
        }
        return str + deeplinkName;
    }

    public final String getShareUrlFormat(String shareUrl, String shareChannelTrackingValue, TrackingBean trackingBean) {
        Intrinsics.checkNotNullParameter(shareChannelTrackingValue, "shareChannelTrackingValue");
        String str = shareUrl + getDeeplinkName(shareChannelTrackingValue, trackingBean);
        if (trackingBean == null) {
            return str;
        }
        return str + "&utm_source=shdr_app&utm_medium=redirect&utm_campaign=share&utm_content=" + (shareChannelTrackingValue + Constants.STRIP_LINE + trackingBean.getContentPosition() + Constants.STRIP_LINE + trackingBean.getContentDescription()) + "&utm_term=na";
    }

    public final void loadThumb(Context context, String thumbUrl, final Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(thumbUrl)) {
            Glide.with(context).asBitmap().load(thumbUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.share_lib.Utils.loadThumb.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(Drawable errorDrawable) {
                    Function1 function1 = callback;
                    if (function1 != null) {
                        function1.invoke(null);
                    }
                }

                public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    Function1 function1 = callback;
                    if (function1 != null) {
                        function1.invoke(bitmap);
                    }
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                }
            });
        } else if (callback != null) {
            callback.invoke(null);
        }
    }
}
