package com.disney.wdpro.hybrid_framework.ui.listener;

import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart.NavigationToMyPlanAction;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface HybridCommonAction extends HybridBaseAction {
    HashMap<PaymentType, PaymentTypeRes> getPaymentResMap();

    default void handleCompleteInfoH5Callback(HybridResponse hybridResponse) {
    }

    void loginSuccess(LoginResponse loginResponse, UserProfileModel userProfileModel);

    void loginSuccessV2(LoginResponse loginResponse, UserProfileModel userProfileModel);

    void logoutSuccess();

    void navigatePartyToDSP(String str);

    void navigatePartyToSmed(String str);

    void navigateToDashboard();

    void navigateToLoginPageWithBusinessCode(String str, String str2);

    void navigateToMapPage(ShowMapViewModel showMapViewModel);

    void navigateToMyPlanPage(String str, boolean z);

    default void navigateToOptInOrOut(String str) {
    }

    void navigateToPassActive(String str, String str2, boolean z);

    void navigateToPayPage(HybridPaymentModel hybridPaymentModel);

    void navigateToScanView(String str);

    default void navigationZootopiaARCamera(String str) {
    }

    default void navigationZootopiaARGame(String str) {
    }

    default void navigationZootopiaMailBox() {
    }

    default void navigationZootopiaSharePage(String str) {
    }

    default void navigationZootopiaTicketLinking(String str) {
    }

    default void saveUserSwid(String str) {
    }

    void setIsCheckout();

    default void setMyPlanModel(NavigationToMyPlanAction.NavigationToMyPlanModel navigationToMyPlanModel) {
    }

    void setProductInfo(ProductInfoModel productInfoModel);

    void setSupportedPaymentTypeList(ArrayList<PaymentType> arrayList);

    void showToast(String str);

    void signout();
}
