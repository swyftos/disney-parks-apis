package com.disney.wdpro.support.dialog;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import com.disney.wdpro.commons.incognitomode.IncognitoModeApiClient;
import com.disney.wdpro.commons.utils.ContextUtil;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.PrivacyPolicySetting;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/dialog/TncDialog;", "", "<init>", "()V", "showTncPopupDialogUtil", "", "context", "Landroid/content/Context;", "buttonListener", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickButtonListener;", "linkListener", "Lcom/disney/wdpro/support/dialog/MulanStyleDialog$ClickLinkListener;", "incognitoModeApiClient", "Lcom/disney/wdpro/commons/incognitomode/IncognitoModeApiClient;", "acpPrivacyPolicyVersion", "", "tncType", "", "getAcpTncVersion", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TncDialog {
    public static final TncDialog INSTANCE = new TncDialog();

    private TncDialog() {
    }

    public static final int getAcpTncVersion(ACPUtils acpUtils) {
        PrivacyPolicySetting privacyPolicySetting;
        String string = null;
        String privacyPolicyVersion = (acpUtils == null || (privacyPolicySetting = acpUtils.getPrivacyPolicySetting()) == null) ? null : privacyPolicySetting.getPrivacyPolicyVersion();
        if (privacyPolicyVersion != null) {
            try {
                string = StringsKt.trim(privacyPolicyVersion).toString();
            } catch (Exception e) {
                ExceptionHandler.normal(e).handleException();
                return 0;
            }
        }
        if (TextUtils.isEmpty(string)) {
            return 0;
        }
        Intrinsics.checkNotNull(privacyPolicyVersion);
        return Integer.parseInt(privacyPolicyVersion);
    }

    public static final void showTncPopupDialogUtil(Context context, MulanStyleDialog.ClickButtonListener buttonListener, MulanStyleDialog.ClickLinkListener linkListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        showTncPopupDialogUtil$default(context, buttonListener, linkListener, null, 0, null, 56, null);
    }

    public static final void showTncPopupDialogUtil(Context context, MulanStyleDialog.ClickButtonListener buttonListener, MulanStyleDialog.ClickLinkListener linkListener, IncognitoModeApiClient incognitoModeApiClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        showTncPopupDialogUtil$default(context, buttonListener, linkListener, incognitoModeApiClient, 0, null, 48, null);
    }

    public static final void showTncPopupDialogUtil(Context context, MulanStyleDialog.ClickButtonListener buttonListener, MulanStyleDialog.ClickLinkListener linkListener, IncognitoModeApiClient incognitoModeApiClient, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        showTncPopupDialogUtil$default(context, buttonListener, linkListener, incognitoModeApiClient, i, null, 32, null);
    }

    public static final void showTncPopupDialogUtil(final Context context, final MulanStyleDialog.ClickButtonListener buttonListener, final MulanStyleDialog.ClickLinkListener linkListener, IncognitoModeApiClient incognitoModeApiClient, final int acpPrivacyPolicyVersion, String tncType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
        Intrinsics.checkNotNullParameter(linkListener, "linkListener");
        Intrinsics.checkNotNullParameter(tncType, "tncType");
        String string = context.getString(R.string.privacy_policy_again_content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new MulanStyleDialog.Builder(context).setMulanTitle(context.getString(R.string.privacy_policy_again_title)).setMulanSpanMessage(new SpannableString(Html.fromHtml(string, 0))).setMulanHeightScale(0.4f).setClickLinkListener(new MulanStyleDialog.ClickLinkListener() { // from class: com.disney.wdpro.support.dialog.TncDialog.showTncPopupDialogUtil.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickLinkListener
            public void onLinkClick(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                linkListener.onLinkClick(url);
            }
        }).setMulanCancelable(false).setPositiveButton(context.getString(R.string.privacy_policy_positive_button)).setMulanCancelText(context.getString(R.string.privacy_policy_cancel_again_button)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.support.dialog.TncDialog.showTncPopupDialogUtil.2
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
                SharedPreferenceUtility.putBoolean(context, Utils.PRIVACY_POLICY, false);
                buttonListener.onCancelTextClick();
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
                buttonListener.onNegativeButtonClick();
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                ContextUtil.initAndroidID(context);
                SharedPreferenceUtility.putBoolean(context, Utils.PRIVACY_POLICY, true);
                SharedPreferenceUtility.putInt(context, Utils.PRIVATE_POLICY_ACP_VERSION, Math.max(acpPrivacyPolicyVersion, 33));
                SharedPreferenceUtility.putBoolean(context, Utils.SHOW_TNC_POPUP_ON_SPLASH_PAGE, false);
                buttonListener.onPositiveButtonClick();
            }
        }).show();
    }

    public static /* synthetic */ void showTncPopupDialogUtil$default(Context context, MulanStyleDialog.ClickButtonListener clickButtonListener, MulanStyleDialog.ClickLinkListener clickLinkListener, IncognitoModeApiClient incognitoModeApiClient, int i, String str, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            incognitoModeApiClient = null;
        }
        IncognitoModeApiClient incognitoModeApiClient2 = incognitoModeApiClient;
        if ((i2 & 16) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str = "";
        }
        showTncPopupDialogUtil(context, clickButtonListener, clickLinkListener, incognitoModeApiClient2, i3, str);
    }
}
