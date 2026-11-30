package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import android.os.Build;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.easyLogin.Errors;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019JB\u0010\u0004\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00130\u001eJ\u0006\u0010\u001f\u001a\u00020\u0007J\u0012\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/ProfileUIUtil;", "", "<init>", "()V", "showEasyLoginFailDialog", "", "errorInfo", "", "NONE", "", "buildCompleteInfoUrl", "isEasyLogin", "agreeShdrInfo", ConfigurationName.TCP_PING_HOST, FacialPassConstants.KEY_REQUEST_CHANNEL_CODE, "businessCode", "language", "(ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "showCouponHintDialog", "", "context", "Landroid/content/Context;", "appUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "listener", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "errorMsg", "onPositiveButtonClick", "Lkotlin/Function0;", "onClickLinkClick", "Lkotlin/Function1;", "getMarketName", "getProp", ConfigurationName.KEY, "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProfileUIUtil {
    public static final ProfileUIUtil INSTANCE = new ProfileUIUtil();
    private static final int NONE = 0;
    private static String errorInfo;
    private static boolean showEasyLoginFailDialog;

    private ProfileUIUtil() {
    }

    private final String getProp(String key) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, key);
            if (objInvoke == null || !(objInvoke instanceof String) || StringsKt.isBlank((CharSequence) objInvoke)) {
                objInvoke = null;
            }
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final String buildCompleteInfoUrl(boolean isEasyLogin, Boolean agreeShdrInfo, String host, String channelCode, String businessCode, String language) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(language, "language");
        StringBuilder sb = new StringBuilder();
        sb.append(host);
        sb.append("/");
        sb.append(language);
        sb.append("/shprofile/register?");
        sb.append("isEasyLogin=" + (isEasyLogin ? "YES" : "NO"));
        sb.append("&channelCode=" + channelCode);
        if (businessCode == null) {
            businessCode = "";
        }
        sb.append("&businessCode=" + businessCode);
        if (agreeShdrInfo != null) {
            sb.append("&agreeShdrInfo=" + (agreeShdrInfo.booleanValue() ? "YES" : "NO"));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String getMarketName() {
        String prop = getProp("ro.product.marketname");
        if (prop != null || (prop = getProp("ro.product.market.name")) != null || (prop = getProp("ro.huawei.marketname")) != null || (prop = getProp("ro.config.marketing_name")) != null || (prop = getProp("ro.oppo.marketname")) != null || (prop = getProp("ro.product.model.market")) != null || (prop = getProp("ro.vivo.marketname")) != null) {
            return prop;
        }
        String prop2 = getProp("ro.vivo.product.model");
        if (prop2 != null) {
            return prop2;
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public final void showCouponHintDialog(Context context, ACPUtils appUtils, MulanStyleDialog.ClickButtonListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appUtils, "appUtils");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(context);
        String title = appUtils.getEasyLoginCTADialogInfo().getTitle();
        if (title == null) {
            title = "";
        }
        MulanStyleDialog.Builder mulanTitle = builder.setMulanTitle(title);
        String content = appUtils.getEasyLoginCTADialogInfo().getContent();
        if (content == null) {
            content = "";
        }
        MulanStyleDialog.Builder mulanCancelable = mulanTitle.setMulanMessage(content).setMulanCancelable(true);
        String cta1 = appUtils.getEasyLoginCTADialogInfo().getCta1();
        if (cta1 == null) {
            cta1 = "";
        }
        MulanStyleDialog.Builder positiveButton = mulanCancelable.setPositiveButton(cta1);
        String cta2 = appUtils.getEasyLoginCTADialogInfo().getCta2();
        positiveButton.setMulanCancelText(cta2 != null ? cta2 : "").setMulanButtonClickListener(listener).show();
    }

    public final void showEasyLoginFailDialog(Context context, String errorMsg, ACPUtils appUtils, final Function0 onPositiveButtonClick, final Function1 onClickLinkClick) {
        String title;
        String button;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appUtils, "appUtils");
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        Intrinsics.checkNotNullParameter(onClickLinkClick, "onClickLinkClick");
        if (errorMsg == null || errorMsg.length() == 0) {
            onPositiveButtonClick.mo3339invoke();
            return;
        }
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(context);
        Errors easyLoginErrors = appUtils.getEasyLoginErrors();
        String str = "";
        if (easyLoginErrors == null || (title = easyLoginErrors.getTitle()) == null) {
            title = "";
        }
        MulanStyleDialog.Builder mulanCancelable = builder.setMulanTitle(title).setAutoLinkMask(0).setMulanMessage(errorMsg).setMulanCancelable(false);
        Errors easyLoginErrors2 = appUtils.getEasyLoginErrors();
        if (easyLoginErrors2 != null && (button = easyLoginErrors2.getButton()) != null) {
            str = button;
        }
        mulanCancelable.setPositiveButton(str).setClickLinkListener(new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.profile_ui.utils.ProfileUIUtil.showEasyLoginFailDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public void onLinkClick(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                onClickLinkClick.invoke(url);
            }
        }).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.profile_ui.utils.ProfileUIUtil.showEasyLoginFailDialog.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                onPositiveButtonClick.mo3339invoke();
            }
        }).show();
    }
}
