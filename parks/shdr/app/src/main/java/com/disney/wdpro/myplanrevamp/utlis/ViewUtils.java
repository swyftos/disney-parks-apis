package com.disney.wdpro.myplanrevamp.utlis;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.media_player_lib.utils.PlayerUtils;
import com.disney.wdpro.myplanrevamp.constants.DialogCopyCase;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.constants.ToastCopyCase;
import com.disney.wdpro.myplanrevamp.model.ColorOrientation;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyPlanShareConfig;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanBannerFragment;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.ColorUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.Utils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u0016*\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\t*\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001cJQ\u0010'\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J1\u0010.\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/J3\u00101\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+¢\u0006\u0004\b1\u00102J\u001d\u00101\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b1\u00105J)\u0010;\u001a\u00020:2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u00107\u001a\u0002062\n\b\u0002\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b;\u0010<J+\u0010=\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b=\u0010\fJ}\u0010H\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010\u00112\b\u0010C\u001a\u0004\u0018\u00010\u00112\"\b\u0002\u0010F\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020)0E\u0012\u0004\u0012\u00020\t\u0018\u00010D2\u0016\b\u0002\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u00010D¢\u0006\u0004\bH\u0010IJ)\u0010L\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u00112\b\b\u0002\u0010K\u001a\u00020+H\u0007¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u0004\u0018\u00010\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bQ\u0010RJ\u0015\u0010U\u001a\u00020T2\u0006\u0010S\u001a\u00020\u0011¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020\u00112\u0006\u0010W\u001a\u00020\u0011¢\u0006\u0004\bX\u0010RJ\u0015\u0010Y\u001a\u00020+2\u0006\u0010J\u001a\u00020\u0011¢\u0006\u0004\bY\u0010ZJ!\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110E2\u0006\u0010[\u001a\u00020\u0011¢\u0006\u0004\b\\\u0010]R\u001a\u0010^\u001a\u00020\u000f8\u0006X\u0086D¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010b\u001a\u00020\u00168\u0006X\u0086D¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006k"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/ViewUtils;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lkotlin/Function0;", "", "approveTncCallback", "showTncPopupDialog", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/support/acp/ACPUtils;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "", "radiusDp", "", "color", "Landroid/graphics/drawable/GradientDrawable;", "createRoundRectDrawable", "(Landroid/content/Context;ILjava/lang/String;)Landroid/graphics/drawable/GradientDrawable;", "", "dpToPx", "(ILandroid/content/Context;)F", "Landroid/widget/TextView;", "colorString", "setTextColorStr", "(Landroid/widget/TextView;Ljava/lang/String;)V", "textView", "setTextViewColor", "Landroid/view/ViewGroup;", "view", "imageUrl", "startColor", "centerColor", "endColor", "Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;", "colorOrientation", "setGradientBackground", "(Landroid/view/ViewGroup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/myplanrevamp/model/ColorOrientation;)V", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "bannerType", "", "isShowCloseBtn", "marginBottom", "showNotNetworkToast", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;ZF)V", "message", "showToast", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;Z)V", "Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;", "toastCopyCase", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/myplanrevamp/constants/ToastCopyCase;)V", "Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;", "dialogCopyCase", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "clickListener", "Landroid/app/Dialog;", "showDialog", "(Landroid/content/Context;Lcom/disney/wdpro/myplanrevamp/constants/DialogCopyCase;Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;)Landroid/app/Dialog;", "checkIsTncAccepted", "Lcom/disney/wdpro/share_lib/ShareEnvironment;", "shareEnvironment", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "httpApiClient", "planId", "pageName", "Lkotlin/Function1;", "Lkotlin/Pair;", "onShareFailure", "onLinkClick", "showShareMenuPopWindow", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/share_lib/ShareEnvironment;Lcom/disney/wdpro/httpclient/OAuthApiClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "url", "needNewTask", "navigateToTncHybridWebpage", "(Landroid/content/Context;Ljava/lang/String;Z)V", "isNotConnectNetwork", "(Landroid/content/Context;)Z", "colorValue", "formatColorValue", "(Ljava/lang/String;)Ljava/lang/String;", "htmlContext", "", "buildHtmlDescription", "(Ljava/lang/String;)Ljava/lang/CharSequence;", "htmlString", "stripHtml", "isImageTypeUrl", "(Ljava/lang/String;)Z", "input", "splitTimeRange", "(Ljava/lang/String;)Lkotlin/Pair;", "bannerAutoCancelLongTime", "I", "getBannerAutoCancelLongTime", "()I", "marginTabbarBottom", "F", "getMarginTabbarBottom", "()F", "notNetworkToastTag", "Ljava/lang/String;", "Lcom/disney/wdpro/support/dialog/MulanBannerFragment;", "notNetworkToastBanner", "Lcom/disney/wdpro/support/dialog/MulanBannerFragment;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewUtils {
    private static MulanBannerFragment notNetworkToastBanner;
    public static final ViewUtils INSTANCE = new ViewUtils();
    private static final int bannerAutoCancelLongTime = 3000;
    private static final float marginTabbarBottom = 55.0f;
    private static final String notNetworkToastTag = "not network toast tag";

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ColorOrientation.values().length];
            try {
                iArr[ColorOrientation.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorOrientation.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorOrientation.Clockwise.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ColorOrientation.CounterClockwise.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ViewUtils() {
    }

    public static /* synthetic */ GradientDrawable createRoundRectDrawable$default(ViewUtils viewUtils, Context context, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        if ((i2 & 4) != 0) {
            str = "#E5EFFD";
        }
        return viewUtils.createRoundRectDrawable(context, i, str);
    }

    public static /* synthetic */ void navigateToTncHybridWebpage$default(ViewUtils viewUtils, Context context, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        viewUtils.navigateToTncHybridWebpage(context, str, z);
    }

    public static /* synthetic */ void setGradientBackground$default(ViewUtils viewUtils, ViewGroup viewGroup, String str, String str2, String str3, String str4, ColorOrientation colorOrientation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            colorOrientation = ColorOrientation.Horizontal;
        }
        viewUtils.setGradientBackground(viewGroup, str, str2, str3, str4, colorOrientation);
    }

    public static /* synthetic */ Dialog showDialog$default(ViewUtils viewUtils, Context context, DialogCopyCase dialogCopyCase, MulanStyleDialog.ClickButtonListener clickButtonListener, int i, Object obj) {
        if ((i & 4) != 0) {
            clickButtonListener = null;
        }
        return viewUtils.showDialog(context, dialogCopyCase, clickButtonListener);
    }

    public static /* synthetic */ void showNotNetworkToast$default(ViewUtils viewUtils, FragmentActivity fragmentActivity, MulanBanner.BannerType bannerType, boolean z, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            f = marginTabbarBottom;
        }
        viewUtils.showNotNetworkToast(fragmentActivity, bannerType, z, f);
    }

    public static /* synthetic */ void showShareMenuPopWindow$default(ViewUtils viewUtils, FragmentActivity fragmentActivity, ACPUtils aCPUtils, ShareEnvironment shareEnvironment, OAuthApiClient oAuthApiClient, String str, String str2, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 64) != 0) {
            function1 = null;
        }
        if ((i & 128) != 0) {
            function2 = null;
        }
        viewUtils.showShareMenuPopWindow(fragmentActivity, aCPUtils, shareEnvironment, oAuthApiClient, str, str2, function1, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showTncPopupDialog(final FragmentActivity fragmentActivity, ACPUtils acpUtils, final Function0 approveTncCallback) {
        TncDialog.showTncPopupDialogUtil$default(fragmentActivity, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.myplanrevamp.utlis.ViewUtils.showTncPopupDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                approveTncCallback.mo3339invoke();
            }
        }, new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.myplanrevamp.utlis.ViewUtils.showTncPopupDialog.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public void onLinkClick(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                ViewUtils.navigateToTncHybridWebpage$default(ViewUtils.INSTANCE, fragmentActivity, url, false, 4, null);
            }
        }, null, TncDialog.getAcpTncVersion(acpUtils), null, 32, null);
    }

    public static /* synthetic */ void showToast$default(ViewUtils viewUtils, FragmentActivity fragmentActivity, String str, MulanBanner.BannerType bannerType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 8) != 0) {
            z = true;
        }
        viewUtils.showToast(fragmentActivity, str, bannerType, z);
    }

    public final CharSequence buildHtmlDescription(String htmlContext) {
        Intrinsics.checkNotNullParameter(htmlContext, "htmlContext");
        if (TextUtils.isEmpty(htmlContext)) {
            return new SpannableString("");
        }
        Spanned spannedFromHtml = Html.fromHtml(StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim(htmlContext).toString(), "<p>", "", false, 4, (Object) null), "</p>", "", false, 4, (Object) null), 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkIsTncAccepted(FragmentActivity fragmentActivity, ACPUtils acpUtils, Function0 approveTncCallback) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(approveTncCallback, "approveTncCallback");
        if (SharedPreferenceUtility.getBoolean(fragmentActivity, Utils.PRIVACY_POLICY, false)) {
            approveTncCallback.mo3339invoke();
        } else {
            showTncPopupDialog(fragmentActivity, acpUtils, approveTncCallback);
        }
    }

    public final GradientDrawable createRoundRectDrawable(Context context, int radiusDp, String color) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(color, "color");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(INSTANCE.dpToPx(radiusDp, context));
        if (color.length() != 7 && color.length() != 9) {
            return gradientDrawable;
        }
        gradientDrawable.setColor(Color.parseColor(color));
        return gradientDrawable;
    }

    public final float dpToPx(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return i * context.getResources().getDisplayMetrics().density;
    }

    public final String formatColorValue(String colorValue) {
        if (colorValue == null || colorValue.length() == 0 || !ColorUtil.INSTANCE.isValidColorFormat(colorValue) || colorValue.length() != 9) {
            if (ColorUtil.INSTANCE.isValidColorFormat(colorValue)) {
                return colorValue;
            }
            return null;
        }
        String strSubstring = colorValue.substring(1, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = colorValue.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return "#" + strSubstring2 + strSubstring;
    }

    public final int getBannerAutoCancelLongTime() {
        return bannerAutoCancelLongTime;
    }

    public final float getMarginTabbarBottom() {
        return marginTabbarBottom;
    }

    public final boolean isImageTypeUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String lowerCase = StringsKt.substringAfterLast(url, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return CollectionsKt.listOf((Object[]) new String[]{"png", "jpg", "jpeg"}).contains(lowerCase);
    }

    public final boolean isNotConnectNetwork(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PlayerUtils.getNetworkType(context) == 0 || -1 == PlayerUtils.getNetworkType(context);
    }

    public final void navigateToTncHybridWebpage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        navigateToTncHybridWebpage$default(this, context, url, false, 4, null);
    }

    public final void navigateToTncHybridWebpage(Context context, String url, boolean needNewTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) HybridWebViewActivity.class);
        if (needNewTask) {
            intent.setFlags(268435456);
        }
        Bundle bundle = new Bundle();
        bundle.putString(HybridConstant.HYBRID_URL_KEY, url);
        bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, true);
        bundle.putBoolean(HybridConstant.HYBRID_APP_USE_H5_TITLE_KEY, true);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public final void setGradientBackground(final ViewGroup view, String imageUrl, String startColor, String centerColor, String endColor, ColorOrientation colorOrientation) {
        int i;
        GradientDrawable.Orientation orientation;
        Intrinsics.checkNotNullParameter(view, "view");
        if (imageUrl != null && imageUrl.length() != 0) {
            Intrinsics.checkNotNull(Glide.with(view.getContext()).load(imageUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.utlis.ViewUtils.setGradientBackground.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    view.setBackground(resource);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }
            }));
            return;
        }
        ArrayList arrayList = new ArrayList();
        String colorValue = formatColorValue(startColor);
        if (colorValue != null) {
            arrayList.add(Integer.valueOf(Color.parseColor(colorValue)));
        }
        String colorValue2 = formatColorValue(centerColor);
        if (colorValue2 != null) {
            arrayList.add(Integer.valueOf(Color.parseColor(colorValue2)));
        }
        String colorValue3 = formatColorValue(endColor);
        if (colorValue3 != null) {
            arrayList.add(Integer.valueOf(Color.parseColor(colorValue3)));
        }
        if (arrayList.isEmpty()) {
            view.setBackgroundColor(0);
            return;
        }
        if (arrayList.size() == 1) {
            view.setBackgroundColor(((Number) CollectionsKt.first((List) arrayList)).intValue());
            return;
        }
        if (colorOrientation == null) {
            i = -1;
        } else {
            try {
                i = WhenMappings.$EnumSwitchMapping$0[colorOrientation.ordinal()];
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                view.setBackgroundColor(0);
                return;
            }
        }
        if (i == 1) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (i == 2) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if (i != 3) {
            orientation = i != 4 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.BR_TL;
        } else {
            orientation = GradientDrawable.Orientation.TL_BR;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.toIntArray(arrayList));
        gradientDrawable.setGradientType(0);
        if (centerColor != null) {
            if (centerColor.length() <= 0) {
                centerColor = null;
            }
            if (centerColor != null) {
                gradientDrawable.setGradientCenter(0.5f, 0.5f);
            }
        }
        view.setBackground(gradientDrawable);
    }

    public final void setTextColorStr(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        String colorValue = formatColorValue(str);
        if (colorValue != null) {
            textView.setTextColor(Color.parseColor(colorValue));
        }
    }

    public final void setTextViewColor(TextView textView, String colorString) {
        if (textView != null) {
            setTextColorStr(textView, colorString);
        }
    }

    public final Dialog showDialog(Context context, DialogCopyCase dialogCopyCase, MulanStyleDialog.ClickButtonListener clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogCopyCase, "dialogCopyCase");
        return new MulanStyleDialog.Builder(context).setMulanTitle(dialogCopyCase.getHitTitle()).setMulanMessage(dialogCopyCase.getHintDescriptor()).setPositiveButton(dialogCopyCase.getPositiveBtnText()).setNegativeButton(dialogCopyCase.getNegativeBtnText()).setMulanButtonClickListener(clickListener).showDialog();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showNotNetworkToast(FragmentActivity context, MulanBanner.BannerType bannerType, boolean isShowCloseBtn, float marginBottom) {
        MulanBannerFragment mulanBannerFragment;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        if (notNetworkToastBanner == null) {
            notNetworkToastBanner = MulanBanner.from(context.getString(R.string.common_no_internet_connection), notNetworkToastTag, context).setBannerType(bannerType).setAutoCancelTime(isShowCloseBtn ? -1 : bannerAutoCancelLongTime).cancelable().withBannerPositionY(DensityUtils.INSTANCE.dipToPx(context, marginBottom)).build();
        }
        MulanBannerFragment mulanBannerFragment2 = notNetworkToastBanner;
        if (mulanBannerFragment2 != null) {
            Intrinsics.checkNotNull(mulanBannerFragment2);
            if (mulanBannerFragment2.isVisible() || (mulanBannerFragment = notNetworkToastBanner) == null) {
                return;
            }
            mulanBannerFragment.showAllowingStateLoss(context.getSupportFragmentManager(), notNetworkToastTag);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showShareMenuPopWindow(FragmentActivity fragmentActivity, ACPUtils acpUtils, ShareEnvironment shareEnvironment, OAuthApiClient httpApiClient, String planId, String pageName, Function1 onShareFailure, Function1 onLinkClick) {
        String shareMenuTitle;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(shareEnvironment, "shareEnvironment");
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        if (planId == null || planId.length() == 0) {
            return;
        }
        List<ChannelMethods> channelMethodsForCodeStr = ShareUIUtils.getChannelMethodsForCodeStr(fragmentActivity, ShareCategoriesCode.MyPlanList.getCode());
        TrackingBean trackingBean = new TrackingBean("myplan", pageName, null, null);
        ShareDataModel shareDataModel = new ShareDataModel(ShareDataType.MY_PLAN, onShareFailure);
        MyPlanShareConfig myPlanShareConfig = acpUtils.getMyPlanShareConfig();
        if (myPlanShareConfig == null || (shareMenuTitle = myPlanShareConfig.getShareMenuTitle()) == null) {
            shareMenuTitle = "";
        }
        shareDataModel.setShareMenuTitle(shareMenuTitle);
        shareDataModel.setChannelMethods(channelMethodsForCodeStr);
        shareDataModel.setPlanId(planId);
        shareDataModel.setPlanSource(MyPlanConstants.UPCOMING_SOURCE);
        shareDataModel.setTrackingBean(trackingBean);
        ShareUIUtils.showShareDialogFragment(fragmentActivity, shareDataModel, acpUtils, httpApiClient, shareEnvironment, new ShareUIUtils.ShareUICallbackInterface() { // from class: com.disney.wdpro.myplanrevamp.utlis.ViewUtils.showShareMenuPopWindow.1
            @Override // com.disney.wdpro.share_lib.ShareUIUtils.ShareUICallbackInterface
            public void onLinkClick(String linkUrl) {
                Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
                onLinkClick(linkUrl);
            }
        });
    }

    public final void showToast(FragmentActivity fragmentActivity, ToastCopyCase toastCopyCase) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(toastCopyCase, "toastCopyCase");
        MulanBanner.from(toastCopyCase.getMessage(), fragmentActivity).setBannerType(toastCopyCase.getBannerType()).setAutoCancelTime(toastCopyCase.isHideCloseBtn() ? 3000 : -1).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showToast(FragmentActivity context, String message, MulanBanner.BannerType bannerType, boolean isShowCloseBtn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        MulanBanner.from(message, "tag", context).setBannerType(bannerType).setAutoCancelTime(isShowCloseBtn ? bannerAutoCancelLongTime : -1).cancelable().withBannerPositionY(DensityUtils.INSTANCE.dipToPx(context, marginTabbarBottom)).build().showAllowingStateLoss(context.getSupportFragmentManager(), "tag");
    }

    public final Pair splitTimeRange(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MatchResult matchResultMatchEntire = new Regex("(\\d{1,2}:\\d{2}(?:\\s*-\\s*\\d{1,2}:\\d{2})?)\\s*(.*)?").matchEntire(input);
        if (matchResultMatchEntire == null) {
            return new Pair("", "");
        }
        String str = (String) matchResultMatchEntire.getGroupValues().get(1);
        List groupValues = matchResultMatchEntire.getGroupValues();
        return new Pair(str, StringsKt.trim((String) (2 < groupValues.size() ? groupValues.get(2) : "")).toString());
    }

    public final String stripHtml(String htmlString) {
        Intrinsics.checkNotNullParameter(htmlString, "htmlString");
        String strReplace = new Regex("<[^>]*>").replace(Html.fromHtml(htmlString, 0).toString(), "");
        String strLineSeparator = System.lineSeparator();
        if (strLineSeparator == null) {
            strLineSeparator = "\n";
        }
        return StringsKt.replace$default(strReplace, "\n", strLineSeparator, false, 4, (Object) null);
    }
}
