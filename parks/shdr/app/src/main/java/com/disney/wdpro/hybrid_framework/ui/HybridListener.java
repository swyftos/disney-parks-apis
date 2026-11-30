package com.disney.wdpro.hybrid_framework.ui;

import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.GetDynamicClientIdAction;
import com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart.NavigationToMyPlanAction;
import com.disney.wdpro.hybrid_framework.model.CaptchaData;
import com.disney.wdpro.hybrid_framework.model.GetAccessTokenModel;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.OpenWXMiniProgramModel;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.ShareEnableResponse;
import com.disney.wdpro.hybrid_framework.model.response.ShareResponse;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridListener {
    void addToFunctions(String str, CallBackFunction callBackFunction);

    void changeCloseButtonStatus(boolean z);

    void changeHomeTabShowStatus(boolean z);

    void changeShareButtonStatus(boolean z);

    void checkIncognitoMode(CallBackFunction callBackFunction);

    void closeActivity(boolean z);

    default void closeAllPresentView(String str) {
    }

    void dataIntegration(GetDynamicClientIdAction.DynamicClientData dynamicClientData);

    default void deleteZootopiaInfo() {
    }

    void disneyBridgeIsReady(String str);

    default String getDataFromNativeStorageAction(String str) {
        return "";
    }

    String getForceUpgradeUrl();

    FragmentActivity getHybridActivity();

    void getIsInLand();

    void getProfileContactResponse();

    default void getVSRedDotInfo() {
    }

    default void getZootopiaInfoData() {
    }

    void handleCaptchaInfo(CaptchaData captchaData);

    void handleCompleteInfoH5Callback(HybridResponse hybridResponse);

    void handleEasyLoginInfo(HybridResponse hybridResponse);

    void handleShareEnableResponse(ShareEnableResponse shareEnableResponse);

    void handleShareResponse(ShareResponse shareResponse);

    void loginSuccess(LoginResponse loginResponse, UserProfileModel userProfileModel);

    void loginSuccessV2(LoginResponse loginResponse, UserProfileModel userProfileModel);

    void logoutSuccess();

    void navigateLandingToSmed(String str);

    void navigatePartyToDSP(String str);

    void navigatePartyToSmed(String str);

    void navigateToDashboard();

    void navigateToIdentityScan(String str);

    void navigateToLoginPageWithBusinessCode(String str, String str2);

    void navigateToMapPage(ShowMapViewModel showMapViewModel);

    void navigateToMyPlanPage(String str, boolean z);

    void navigateToOptInOrOut(String str);

    void navigateToPassActive(String str, String str2, boolean z);

    void navigateToPayPage(HybridPaymentModel hybridPaymentModel);

    void navigateToScanView(String str);

    void navigateToWXMiniProgramPage(OpenWXMiniProgramModel openWXMiniProgramModel);

    void navigationZootopiaARCamera(String str);

    void navigationZootopiaARGame(String str);

    void navigationZootopiaMailBox();

    void navigationZootopiaSharePage(String str);

    void navigationZootopiaTicketLinking(String str);

    void removeToFunctions(String str);

    void returnBack();

    void returnToMerchant();

    void saveImage(String str);

    default void saveIsFirstEnterZootopia(Boolean bool) {
    }

    default void saveUserBirthDay(String str) {
    }

    void saveUserSwid(String str);

    default void setDataToNativeStorageAction(String str, String str2) {
    }

    void setIsCheckout();

    void setMediaPlaybackRequiresUserGestureStatus(boolean z);

    void setMyPlanModel(NavigationToMyPlanAction.NavigationToMyPlanModel navigationToMyPlanModel);

    void setProductInfo(ProductInfoModel productInfoModel);

    default void setVSRedDotInfo(String str) {
    }

    void showAccessibilityPopup();

    void showToast(String str);

    void signout();

    default void syncZProfileEditInfo(String str) {
    }

    void transferAccessTokenModel(GetAccessTokenModel getAccessTokenModel);

    default void updateZootopiaACP(String str) {
    }

    default void updateZootopiaZidInfo(String str) {
    }
}
