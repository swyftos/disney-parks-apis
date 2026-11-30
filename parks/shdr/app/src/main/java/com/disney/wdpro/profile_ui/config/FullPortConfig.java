package com.disney.wdpro.profile_ui.config;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.profile_ui.manager.OneKeyLoginManager;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.easyLogin.ActionLink;
import com.disney.wdpro.support.acp.model.easyLogin.TandCDialogInfo;
import com.mobile.auth.gatewayauth.ActivityResultListener;
import com.mobile.auth.gatewayauth.AuthUIConfig;
import com.mobile.auth.gatewayauth.AuthUIControlClickListener;
import com.mobile.auth.gatewayauth.PhoneNumberAuthHelper;
import com.mobile.auth.gatewayauth.ResultCode;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/config/FullPortConfig;", "Lcom/disney/wdpro/profile_ui/config/BaseUIConfig;", ActionFloatingViewItem.a, "Landroidx/fragment/app/FragmentActivity;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authHelper", "Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;", "listener", "Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$OneKeyLoginListener;", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/mobile/auth/gatewayauth/PhoneNumberAuthHelper;Lcom/disney/wdpro/profile_ui/manager/OneKeyLoginManager$OneKeyLoginListener;)V", "TAG", "", "configAuthPage", "", "Companion", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FullPortConfig extends BaseUIConfig {
    private static final int REQUEST_CODE_QUIT_LOGIN_PAGE = 1002;
    private final String TAG;
    private final ACPUtils acpUtils;
    private final OneKeyLoginManager.OneKeyLoginListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullPortConfig(FragmentActivity activity, ACPUtils acpUtils, PhoneNumberAuthHelper authHelper, OneKeyLoginManager.OneKeyLoginListener listener) {
        super(activity, authHelper);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(authHelper, "authHelper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.acpUtils = acpUtils;
        this.listener = listener;
        this.TAG = "FullPortConfig";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configAuthPage$lambda$0(FullPortConfig fullPortConfig, String str, Context context, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case 1620409945:
                    if (!str.equals(ResultCode.CODE_ERROR_USER_CANCEL)) {
                        return;
                    }
                    break;
                case 1620409947:
                    str.equals(ResultCode.CODE_ERROR_USER_LOGIN_BTN);
                    return;
                case 1620409976:
                    if (!str.equals(ResultCode.CODE_ERROR_USER_CONTROL_CANCEL_BYBTN)) {
                        return;
                    }
                    break;
                case 1620409977:
                    if (!str.equals(ResultCode.CODE_ERROR_USER_CONTROL_CANCEL_BYKEY)) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            OneKeyLoginManager.INSTANCE.getInstance().resetLaunchedOneKeyLoginPageStatus();
            fullPortConfig.listener.quitLoginPage();
            fullPortConfig.mAuthHelper.quitLoginPage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configAuthPage$lambda$1(FullPortConfig fullPortConfig, int i, int i2, Intent intent) {
        if (i == 1002 && i2 == 1) {
            fullPortConfig.mAuthHelper.quitLoginPage();
        }
    }

    @Override // com.disney.wdpro.profile_ui.config.BaseUIConfig
    public void configAuthPage() {
        this.mAuthHelper.setUIClickListener(new AuthUIControlClickListener() { // from class: com.disney.wdpro.profile_ui.config.FullPortConfig$$ExternalSyntheticLambda0
            @Override // com.mobile.auth.gatewayauth.AuthUIControlClickListener
            public final void onClick(String str, Context context, String str2) {
                FullPortConfig.configAuthPage$lambda$0(this.f$0, str, context, str2);
            }
        });
        this.mAuthHelper.setActivityResultListener(new ActivityResultListener() { // from class: com.disney.wdpro.profile_ui.config.FullPortConfig$$ExternalSyntheticLambda1
            @Override // com.mobile.auth.gatewayauth.ActivityResultListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                FullPortConfig.configAuthPage$lambda$1(this.f$0, i, i2, intent);
            }
        });
        updateScreenSize(7);
        TandCDialogInfo tandC = this.acpUtils.getEasyLoginConfig().getTandC();
        String privacyPreText = tandC != null ? tandC.getPrivacyPreText() : null;
        String str = this.acpUtils.getEasyLoginTerms().getSummaryTitle() + "\n1." + (privacyPreText != null ? StringsKt.replace$default(privacyPreText, "\\n", "\n2.", false, 4, (Object) null) : null);
        if (!TextUtils.isEmpty(privacyPreText)) {
            privacyPreText = privacyPreText != null ? StringsKt.replace$default(privacyPreText, "\\n", "\n", false, 4, (Object) null) : null;
        }
        int i = !LanguageChangeManager.INSTANCE.isSimpleChinese(this.mContext) ? 262 : 228;
        Typeface font = ResourcesCompat.getFont(this.mContext, R.font.inspire_twdc_heavy);
        Typeface font2 = ResourcesCompat.getFont(this.mContext, R.font.inspire_twdc_roman);
        PhoneNumberAuthHelper phoneNumberAuthHelper = this.mAuthHelper;
        AuthUIConfig.Builder switchTypeface = new AuthUIConfig.Builder().setStatusBarHidden(false).setNavColor(this.mContext.getResources().getColor(R.color.white)).setStatusBarColor(this.mContext.getResources().getColor(R.color.white)).setNavHidden(false).setNavText(this.acpUtils.getEasyLoginConfig().getTitle()).setNavTypeface(font2).setLightColor(true).setNavColor(this.mContext.getResources().getColor(R.color.white, this.mContext.getTheme())).setNavTextSizeDp(16).setNavReturnHidden(false).setNavReturnImgPath("ic_one_login_back").setNavTextColor(this.mContext.getResources().getColor(R.color.shdr_mulan_text_color)).setLogoHidden(false).setLogoImgPath("ic_one_key_login_logo").setLogoOffsetY(54).setLogoWidth(393).setLogoHeight(148).setLogoScaleType(ImageView.ScaleType.FIT_XY).setSloganHidden(true).setNumberColor(this.mContext.getResources().getColor(R.color.shdr_mulan_text_color)).setNumberSizeDp(24).setNumFieldOffsetY(196).setNumberTypeface(font).setNumberLayoutGravity(1).setLogBtnText(this.acpUtils.getEasyLoginConfig().getLoginButton()).setLogBtnTextColor(-1).setLogBtnTextSizeDp(16).setLogBtnHeight(36).setLogBtnMarginLeftAndRight(20).setLogBtnBackgroundPath("bg_one_key_login_button").setLogBtnOffsetY(258).setLogBtnLayoutGravity(1).setLogBtnTypeface(font).setSwitchAccHidden(false).setSwitchAccText(this.acpUtils.getEasyLoginConfig().getOtherLogin()).setSwitchAccTextColor(this.mContext.getResources().getColor(R.color.shdr_mulan_text_color)).setSwitchAccTextSizeDp(14).setSwitchOffsetY(318).setSwitchTypeface(font2);
        TandCDialogInfo tandC2 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC2);
        ActionLink privacyOne = tandC2.getPrivacyOne();
        Objects.requireNonNull(privacyOne);
        String connectText = privacyOne.getConnectText();
        TandCDialogInfo tandC3 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC3);
        ActionLink privacyTwo = tandC3.getPrivacyTwo();
        Objects.requireNonNull(privacyTwo);
        String connectText2 = privacyTwo.getConnectText();
        TandCDialogInfo tandC4 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC4);
        ActionLink privacyThree = tandC4.getPrivacyThree();
        Objects.requireNonNull(privacyThree);
        AuthUIConfig.Builder privacyBefore = switchTypeface.setPrivacyConectTexts(new String[]{connectText, connectText2, privacyThree.getConnectText()}).setUncheckedImgPath("ic_login_checkbox_unselect").setCheckedImgPath("ic_login_checkbox_select").setVendorPrivacyPrefix("《").setVendorPrivacySuffix("》").setPrivacyOperatorIndex(3).setProtocolGravity(8388611).setPrivacyBefore(privacyPreText);
        TandCDialogInfo tandC5 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC5);
        ActionLink privacyOne2 = tandC5.getPrivacyOne();
        Intrinsics.checkNotNull(privacyOne2);
        String title = privacyOne2.getTitle();
        TandCDialogInfo tandC6 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC6);
        ActionLink privacyOne3 = tandC6.getPrivacyOne();
        Intrinsics.checkNotNull(privacyOne3);
        AuthUIConfig.Builder appPrivacyOne = privacyBefore.setAppPrivacyOne(title, privacyOne3.getUrl());
        TandCDialogInfo tandC7 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC7);
        ActionLink privacyTwo2 = tandC7.getPrivacyTwo();
        Intrinsics.checkNotNull(privacyTwo2);
        String title2 = privacyTwo2.getTitle();
        TandCDialogInfo tandC8 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC8);
        ActionLink privacyTwo3 = tandC8.getPrivacyTwo();
        Intrinsics.checkNotNull(privacyTwo3);
        AuthUIConfig.Builder appPrivacyTwo = appPrivacyOne.setAppPrivacyTwo(title2, privacyTwo3.getUrl());
        TandCDialogInfo tandC9 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC9);
        ActionLink privacyThree2 = tandC9.getPrivacyThree();
        Intrinsics.checkNotNull(privacyThree2);
        String title3 = privacyThree2.getTitle();
        TandCDialogInfo tandC10 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC10);
        ActionLink privacyThree3 = tandC10.getPrivacyThree();
        Intrinsics.checkNotNull(privacyThree3);
        AuthUIConfig.Builder appPrivacyThree = appPrivacyTwo.setAppPrivacyThree(title3, privacyThree3.getUrl());
        TandCDialogInfo tandC11 = this.acpUtils.getEasyLoginConfig().getTandC();
        Intrinsics.checkNotNull(tandC11);
        phoneNumberAuthHelper.setAuthUIConfig(appPrivacyThree.setPrivacyEnd(tandC11.getPrivacySufText()).setPageBackgroundPath("bg_one_key_login").setAppPrivacyColor(ContextCompat.getColor(this.mContext, R.color.shdr_mulan_gray_eighty), ContextCompat.getColor(this.mContext, R.color.bottom_bar_selected_color)).setPrivacyOffsetY(362).setPrivacyTextSize(14).setProtocolTypeface(font2).setCheckboxHidden(false).setLogBtnToastHidden(true).setWebViewStatusBarColor(this.mContext.getResources().getColor(R.color.white, this.mContext.getTheme())).setWebNavColor(this.mContext.getResources().getColor(R.color.white, this.mContext.getTheme())).setWebNavTextColor(this.mContext.getResources().getColor(R.color.shdr_mulan_text_color, this.mContext.getTheme())).setWebNavReturnImgPath("ic_one_login_back").setWebHiddeProgress(true).setPrivacyAlertIsNeedShow(true).setPrivacyAlertIsNeedAutoLogin(true).setPrivacyAlertMaskIsNeedShow(true).setPrivacyAlertMaskAlpha(0.8f).setPrivacyAlertBackgroundColor(-1).setPrivacyAlertCornerRadiusArray(new int[]{12, 12, 12, 12}).setPrivacyAlertAlignment(17).setPrivacyAlertWidth(319).setPrivacyAlertHeight(i).setPrivacyAlertTitleContent(this.acpUtils.getEasyLoginTerms().getTitle()).setPrivacyAlertTitleTypeface(Typeface.DEFAULT_BOLD).setPrivacyAlertTitleOffsetX(20).setPrivacyAlertTitleAlignment(3).setPrivacyAlertTitleTextSize(18).setPrivacyAlertTitleColor(this.mContext.getResources().getColor(R.color.shdr_mulan_text_color, this.mContext.getTheme())).setPrivacyAlertContentTextSize(14).setPrivacyAlertContentAlignment(3).setPrivacyAlertBtnBackgroundImgPath("bg_one_key_login_button").setPrivacyAlertBtnTextColor(-1).setPrivacyAlertBtnContent(this.acpUtils.getEasyLoginTerms().getButton()).setPrivacyAlertBtnTextSize(16).setPrivacyAlertBtnWidth(279).setPrivacyAlertBtnHeigth(36).setPrivacyAlertBtnTypeface(font).setPrivacyAlertBtnHorizontalMargin(20).setPrivacyAlertCloseBtnShow(true).setPrivacyAlertCloseImagPath("ic_close").setPrivacyAlertCloseScaleType(ImageView.ScaleType.CENTER).setPrivacyAlertCloseImgWidth(22).setPrivacyAlertCloseImgHeight(22).setPrivacyAlertContentHorizontalMargin(20).setPrivacyAlertBefore(str).setPrivacyAlertEnd("。").setPrivacyAlertContentColor(this.mContext.getResources().getColor(R.color.bottom_bar_selected_color)).setPrivacyAlertOperatorColor(this.mContext.getResources().getColor(R.color.bottom_bar_selected_color)).setBottomNavColor(0).setWebNavTextSizeDp(20).setScreenOrientation(7).create());
    }
}
