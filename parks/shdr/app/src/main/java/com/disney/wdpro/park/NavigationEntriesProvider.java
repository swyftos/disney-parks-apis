package com.disney.wdpro.park;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.hybrid_framework.model.EasyLoginParamsData;
import com.disney.wdpro.hybrid_framework.model.OpenWXMiniProgramModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.message_center.service.model.UnreadMessageResult;
import com.disney.wdpro.myplanrevamp.MyPlanLauncher;
import com.disney.wdpro.myplanrevamp.model.MyPlanDeepLinkEvent;
import com.disney.wdpro.park.dashboard.models.AboutAndPrivacyItem;
import com.disney.wdpro.park.helpers.HybridPartyUtils;
import com.disney.wdpro.park.model.UserInfoData;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.profile_ui.model.LoginSIMAuthResponse;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface NavigationEntriesProvider {
    AboutAndPrivacyItem getAboutAndPrivacyItem();

    IntentNavigationEntry getAllPlanListEntry();

    IntentNavigationEntry getBestSellerNavigationEntry();

    IntentNavigationEntry getBuyPassesNavigationEntry(NavigationEntry navigationEntry);

    IntentNavigationEntry getCallPhoneEntry(String str);

    IntentNavigationEntry getDCSViewMapNavigationEntry(ShowMapViewModel showMapViewModel);

    IntentNavigationEntry getDashboardNavigationEntry();

    IntentNavigationEntry getDeepLinkNavigationEntry(String str);

    IntentNavigationEntry getEarlyEntryPurchaseNavigationEntry(NavigationEntry navigationEntry);

    IntentNavigationEntry getEditProfileNavigationEntry(String str);

    IntentNavigationEntry getFacilityDetailsNavigationEntry(FinderItem finderItem, String str);

    IntentNavigationEntry getFacilityDetailsNavigationEntry(String str, String str2, String str3, String str4, String str5);

    IntentNavigationEntry getGeneralSettingEntry(UserInfoData userInfoData);

    IntentNavigationEntry getGlimmerBindingEntry();

    IntentNavigationEntry getGlimmerEntry();

    IntentNavigationEntry getHybridLoginNavigationEntry(NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridLoginNavigationEntry(String str, NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridLoginNavigationEntry(String str, String str2, NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridPartyToNativeNavigationEntry(HybridPartyUtils.PartyTypeEnum partyTypeEnum, String str);

    IntentNavigationEntry getHybridScanNavigationEntry(String str);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str, boolean z);

    IntentNavigationEntry getHybridWebViewNavigationEntry(String str, boolean z, EasyLoginParamsData easyLoginParamsData, LoginSIMAuthResponse.LoginSIMAuth loginSIMAuth, NavigationEntry navigationEntry);

    IntentNavigationEntry getHybridWebViewNavigationWithCustom(String str, NavigationEntry.CustomAnimations customAnimations, boolean z);

    IntentNavigationEntry getIdentityScanEntry(String str);

    IntentNavigationEntry getInteractionMiniProgramNavigationEntry(String str);

    IntentNavigationEntry getLanguageSwitchEntry();

    IntentNavigationEntry getLiveVideoNavigationEntry(String str, boolean z);

    IntentNavigationEntry getMessageCenterEntry(UnreadMessageResult unreadMessageResult);

    IntentNavigationEntry getMyFavoriteEntry();

    IntentNavigationEntry getMyPlanDetailNavigationEntry(String str, MyPlanLauncher.NavigationActivityType navigationActivityType, boolean z, NavigationEntry.CustomAnimations customAnimations);

    IntentNavigationEntry getMyPlanNavigationEntry(MyPlanLauncher.NavigationActivityType navigationActivityType, boolean z, NavigationEntry.CustomAnimations customAnimations);

    IntentNavigationEntry getMyPlanNavigationEntry(MyPlanLauncher.NavigationActivityType navigationActivityType, boolean z, NavigationEntry.CustomAnimations customAnimations, MyPlanDeepLinkEvent myPlanDeepLinkEvent, String str);

    IntentNavigationEntry getMyPlanNavigationEntry(MyPlanLauncher.NavigationActivityType navigationActivityType, boolean z, NavigationEntry.CustomAnimations customAnimations, boolean z2);

    IntentNavigationEntry getNativeToHybridPartyNavigationEntry(HybridPartyUtils.PartyTypeEnum partyTypeEnum);

    IntentNavigationEntry getNotificationListEntry();

    IntentNavigationEntry getOptInOrOutNavigationEntry(String str);

    IntentNavigationEntry getPDFPageEntry(String str);

    IntentNavigationEntry getPassActiveNavigationEntry(String str, String str2, boolean z, boolean z2);

    IntentNavigationEntry getPassBenefitNavigationEntry(String str);

    IntentNavigationEntry getPassRenewNavigationEntry();

    IntentNavigationEntry getPassUpgradeNavigationEntry();

    IntentNavigationEntry getPaymentNavigationEntry(String str, PaymentType paymentType, boolean z);

    IntentNavigationEntry getRevampMyPlanNavigationEntry(MyPlanLauncher.NavigationActivityType navigationActivityType, boolean z, NavigationEntry.CustomAnimations customAnimations, String str);

    IntentNavigationEntry getSbpNoticeNavigationEntry(NavigationEntry navigationEntry);

    IntentNavigationEntry getScanEntry(String str, String str2);

    IntentNavigationEntry getSmedNavigationEntry();

    IntentNavigationEntry getSmedToMyPlanDetailNavigationEntry(String str, List<String> list);

    IntentNavigationEntry getSurveyEntry(Context context);

    IntentNavigationEntry getSystemSettingEntry(Context context);

    IntentNavigationEntry getTicketUnlinkEntry(String str);

    IntentNavigationEntry getTncHybridWebViewNavigationEntry(String str);

    IntentNavigationEntry getWebPaymentNavigationEntry(WebPaymentSession webPaymentSession, PaymentType paymentType, boolean z);

    IntentNavigationEntry getZootopiaBirthdaySettingEntry();

    IntentNavigationEntry getZootopiaHomeNavigationEntry();

    IntentNavigationEntry getZootopiaMailBoxActivityEntry();

    IntentNavigationEntry getZootopiaShareActivityEntry(String str);

    IntentNavigationEntry getZootopiaTicketListNavigationEntry(String str);

    IntentNavigationEntry getZootopiaVirtualSpaceNavigationEntry();

    IntentNavigationEntry getZootopiaWebViewNavigationEntry(String str);

    IntentNavigationEntry getZootopiaWelcomePageVideoNavigationEntry();

    void navigateToWXMiniProgramPage(OpenWXMiniProgramModel openWXMiniProgramModel);
}
