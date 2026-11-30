package com.disney.wdpro.hybrid_framework.ui.fragment;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.baidu.platform.comapi.util.MD5;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.shdr.geo_location.GeoLocationUtil;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentResult;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.dynamic_payment_methods.PaymentMethodsManager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.BackPressHandler;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.SHDRStandByPassLandingActivity;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.httpclient.authentication.model.LoginResponse;
import com.disney.wdpro.hybrid_framework.bridge.BridgeHandler;
import com.disney.wdpro.hybrid_framework.bridge.BridgeUtil;
import com.disney.wdpro.hybrid_framework.bridge.BridgeWebView;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.bridge.DefaultHandler;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponent;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponentProvider;
import com.disney.wdpro.hybrid_framework.di.HybridZootopiaProvider;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.GetDynamicClientIdAction;
import com.disney.wdpro.hybrid_framework.hybridactions.shoppingcart.NavigationToMyPlanAction;
import com.disney.wdpro.hybrid_framework.model.CaptchaData;
import com.disney.wdpro.hybrid_framework.model.GetAccessTokenModel;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.OpenWXMiniProgramModel;
import com.disney.wdpro.hybrid_framework.model.PassRenewData;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.model.SendParameterModel;
import com.disney.wdpro.hybrid_framework.model.ShowMapViewModel;
import com.disney.wdpro.hybrid_framework.model.TokenModel;
import com.disney.wdpro.hybrid_framework.model.UserProfileModel;
import com.disney.wdpro.hybrid_framework.model.response.AccessibilityPopupResponse;
import com.disney.wdpro.hybrid_framework.model.response.ClientIdResponse;
import com.disney.wdpro.hybrid_framework.model.response.GetLoginInfoResponse;
import com.disney.wdpro.hybrid_framework.model.response.GetPrivateTokenResponse;
import com.disney.wdpro.hybrid_framework.model.response.HybridVisibilityData;
import com.disney.wdpro.hybrid_framework.model.response.HybridVisibilityResponse;
import com.disney.wdpro.hybrid_framework.model.response.IsInLandResponse;
import com.disney.wdpro.hybrid_framework.model.response.LoginHybridResponse;
import com.disney.wdpro.hybrid_framework.model.response.NetworkResponse;
import com.disney.wdpro.hybrid_framework.model.response.PaymentResponse;
import com.disney.wdpro.hybrid_framework.model.response.ProfileContactResponse;
import com.disney.wdpro.hybrid_framework.model.response.RefreshTokenResponse;
import com.disney.wdpro.hybrid_framework.model.response.ScanResponse;
import com.disney.wdpro.hybrid_framework.model.response.ShareBean;
import com.disney.wdpro.hybrid_framework.model.response.ShareEnableRequest;
import com.disney.wdpro.hybrid_framework.model.response.ShareEnableResponse;
import com.disney.wdpro.hybrid_framework.model.response.ShareResponse;
import com.disney.wdpro.hybrid_framework.model.response.Tracking;
import com.disney.wdpro.hybrid_framework.model.response.WXMiniProgramBean;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.model.zootopia.GetVSRedDotInfoResponse;
import com.disney.wdpro.hybrid_framework.model.zootopia.GetZootopiaInfoResponse;
import com.disney.wdpro.hybrid_framework.services.HybridWebViewEnvironment;
import com.disney.wdpro.hybrid_framework.ui.BackKeyListener;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridBaseAction;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridCaptchaInfoAction;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridCommonAction;
import com.disney.wdpro.hybrid_framework.ui.listener.HybridSmedAction;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.hybrid_framework.ui.util.HybridNetworkUtils;
import com.disney.wdpro.hybrid_framework.utils.ProfilerUserUtil;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.model.ProfileData;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.disney.wdpro.share_lib.BaseShare;
import com.disney.wdpro.share_lib.QQShareUtils;
import com.disney.wdpro.share_lib.ShareEnvironment;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.entity.WXMiniProgram;
import com.disney.wdpro.share_lib.response.Category;
import com.disney.wdpro.share_lib.response.ChannelMethods;
import com.disney.wdpro.share_lib.track.ShareAnalyticsHelper;
import com.disney.wdpro.share_lib.track.TrackingBean;
import com.disney.wdpro.share_lib.widget.ShareButton;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.dialog.TncDialog;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.util.NetworkStateUtils;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.support.views.AnimatedMulanLoadingView;
import com.disney.wdpro.support.views.CountdownButton;
import com.disney.wdpro.support.views.WatermarkView;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class HybridWebViewFragment extends BaseFragment implements BackKeyListener, HybridListener, BridgeWebView.BridgeWebViewListener, BackPressHandler {
    private static final String HYBRID_TYPE = "wdpr-shdr://hybrid?url=";
    private static final String HYBRID_WEBVIEW_FRAGMENT_TOAST_TAG = "hybrid_webview_fragment_toast_tag";
    protected static final String KEY_APP_USE_H5_TITLE = "KEY_APP_USE_H5_TITLE";
    protected static final String KEY_GET_HEADER_DATA = "hybrid_get_header_data_key";
    protected static final String KEY_IS_HIDE_CLOSE_BUTTON = "KEY_IS_HIDE_CLOSE_BUTTON";
    protected static final String KEY_POST_HEADER_DATA = "hybrid_post_header_data_key";
    protected static final String KEY_WEB_VIEW_COOKIE = "KEY_OF_WEB_VIEW_COOKIE";
    protected static final String KEY_WEB_VIEW_RENEW = "KEY_WEB_VIEW_RENEW";
    protected static final String KEY_WEB_VIEW_TITLE = "KEY_OF_WEB_VIEW_TITLE";
    protected static final String KEY_WEB_VIEW_URL = "KEY_OF_WEB_VIEW_URL";
    private static final String LOGIN_TYPE_EMAIL = "email";
    private static final String LOGIN_TYPE_MOBILE = "mobile";
    public static final String NEED_RELOAD_KEY = "need_reload";
    private static final String ORDER_SOURCR_DEFAULT_VALUE = "TICKETING";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String REQUEST_COOKIE_PREFIX = "PHPSESSID=";
    private static final String REQUEST_PARAM_PLU_PREFIX = "&plu=";
    private static final String REQUEST_PARAM_PRODUCT_INSTANCE_ID_PREFIX = "&productInstanceId=";
    private static final String REQUEST_PARAM_PRODUCT_TYPE_ID_PREFIX = "&productTypeId=";
    private static final String REQUEST_PARAM_RENNEW_OTHER = "&act=renew&autoSelect=1";
    private static final String REQUEST_PARAM_VID_PREFIX = "&vid=";
    private static final String ReQUEST_PARAM_METHOD_POST = "&method=POST";
    private GetAccessTokenModel accessTokenModel;

    @Inject
    ACPUtils acpUtils;

    @Inject
    HashMap<String, HybridAction> actionHashMap;
    private Boolean appUseH5Title;
    private BottomBarViewModel bottomBarViewModel;
    private AppCompatImageView closeImageView;
    private ProfileContactResponse contact;
    private Context context;
    private String cookie;
    private CountdownButton countdownButton;
    private PaymentType currentPaymentType;
    private View customView;
    private WebChromeClient.CustomViewCallback customViewCallback;
    protected boolean disneyBridgeIsReady;

    @Inject
    HybridWebViewEnvironment environment;
    private FullscreenHolder fullscreenContainer;

    @Inject
    GeoLocationUtil geoLocationUtil;
    private String getHeaderData;
    protected boolean hideCloseButton;

    @Inject
    OAuthApiClient httpApiClient;
    private HybridBaseAction hybridBaseAction;
    private HybridCaptchaInfoAction hybridCaptchaInfoAction;
    private HybridCommonAction hybridCommonAction;
    private HybridSmedAction hybridSmedAction;
    private HybridWebViewManager hybridWebViewManager;
    private boolean isOrderHistoryDetail;
    private AnimatedMulanLoadingView loader;

    @Inject
    protected LoginAccountManager loginAccountManager;
    private boolean loginSuccess;
    private ValueCallback<Uri> mUploadMessage;
    private NavigationToMyPlanAction.NavigationToMyPlanModel myPlanModel;

    @Inject
    HybridNavigationEntriesProvider navigationEntriesProvider;
    private RelativeLayout networkErrorLayout;
    protected String parameterFromOther;
    private PassRenewData passRenewData;
    PaymentMethodsManager paymentMethodsManager;
    private PaymentResult paymentResult;
    private String postHeaderData;
    private ProfileManager profileManager;
    private String refreshToken;
    private String sessionId;
    private ShareButton shareBtn;

    @Inject
    ShareEnvironment shareEnvironment;
    private SystemSetting systemSetting;
    private String title;
    private MaterialTextView titleTextView;
    private String url;
    private UserProfileModel userProfileModel;

    @Inject
    ViewModelProvider.Factory viewModelFactory;
    private WatermarkView watermarkView;
    private BridgeWebView webView;
    private FrameLayout webViewLayout;

    @Inject
    HybridZootopiaProvider zootopiaProvider;
    public int RESULT_CODE = 0;
    private Map<String, CallBackFunction> functionMap = Maps.newHashMap();
    private boolean isReady = false;
    private boolean isSaveUserInfo = false;

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment$16, reason: invalid class name */
    static /* synthetic */ class AnonymousClass16 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentResult;

        static {
            int[] iArr = new int[PaymentResult.values().length];
            $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentResult = iArr;
            try {
                iArr[PaymentResult.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentResult[PaymentResult.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static class FullscreenHolder extends FrameLayout {
        public FullscreenHolder(Context context) {
            super(context);
            setBackgroundColor(context.getResources().getColor(R.color.black));
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    public static /* synthetic */ void $r8$lambda$2G9T94IHKVjs6Driv8xMteohF7o(HybridWebViewFragment hybridWebViewFragment, View view) {
        hybridWebViewFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setMessage("success");
        hybridResponse.setResultCode(0);
        hybridWebViewFragment.webView.callHandler(HybridActionConstants.ACTION_SHARE_BUTTON_PRESSED, new Gson().toJson(hybridResponse), new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment$$ExternalSyntheticLambda3
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public final void onCallBack(String str) {
                HybridWebViewFragment.$r8$lambda$qrdc4GklMdCIsM2RfpaLnpTiRg0(str);
            }
        });
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$qrdc4GklMdCIsM2RfpaLnpTiRg0(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBackTncHybrid(boolean z, CallBackFunction callBackFunction) {
        HybridResponse hybridResponse = new HybridResponse();
        if (z) {
            hybridResponse.setResultCode(0);
            hybridResponse.setMessage("");
        } else {
            hybridResponse.setResultCode(HybridResponse.RESULT_USER_REJECT_TNC);
            hybridResponse.setMessage(HybridResponse.RESULT_USER_REJECT_TNC_MESSAGE);
        }
        callBackFunction.onCallBack(new Gson().toJson(hybridResponse));
    }

    private void combineProfileContactWithGuestToken(String str) {
        ProfileContactResponse profileContactResponse = this.contact;
        if (profileContactResponse == null) {
            getProfileContactResponse();
            return;
        }
        profileContactResponse.setGuestToken(str);
        this.contact.setRefreshToken(this.refreshToken);
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_GET_USER_INFO)) {
            this.contact.setResultCode(0);
            onHybridCallBack(HybridActionConstants.ACTION_GET_USER_INFO, this.contact);
        }
    }

    private void fetchUserInfoFailCallback() {
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(1001);
        onHybridCallBack(HybridActionConstants.ACTION_GET_USER_INFO, hybridResponse);
    }

    private ShareDataModel getShareDataModel(ShareResponse shareResponse) {
        List<ChannelMethods> channelMethodsForCodeStr;
        String strRemoveBackslashes;
        String strRemoveBackslashes2;
        String linkTitle;
        String strRemoveBackslashes3;
        String screenType;
        String contentDescription;
        String contentPosition = null;
        if (shareResponse != null && shareResponse.getData() != null) {
            String category = shareResponse.getData().getCategory();
            boolean needLanding = false;
            if (TextUtils.isEmpty(category)) {
                channelMethodsForCodeStr = null;
            } else {
                Category shareCategories = ShareUIUtils.getShareCategories(requireContext(), category);
                needLanding = shareCategories != null ? shareCategories.getNeedLanding() : false;
                channelMethodsForCodeStr = ShareUIUtils.getChannelMethodsForCodeStr(requireContext(), category);
            }
            if (channelMethodsForCodeStr != null && !channelMethodsForCodeStr.isEmpty()) {
                ShareDataModel shareDataModel = new ShareDataModel(ShareDataType.WEB_LINK);
                ShareBean data = shareResponse.getData();
                String linkDescription = "";
                if (data.getUrl() != null) {
                    strRemoveBackslashes = !TextUtils.isEmpty(data.getUrl().getUrl()) ? removeBackslashes(data.getUrl().getUrl(), "\\", "") : "";
                    strRemoveBackslashes2 = !TextUtils.isEmpty(data.getUrl().getThumbImage()) ? removeBackslashes(data.getUrl().getThumbImage(), "\\", "") : "";
                } else {
                    strRemoveBackslashes = "";
                    strRemoveBackslashes2 = strRemoveBackslashes;
                }
                ShareUIUtils.ShareWebLinkConfigs shareWebLinkConfigs = ShareUIUtils.getShareWebLinkConfigs(requireContext(), category, strRemoveBackslashes);
                if (TextUtils.isEmpty(strRemoveBackslashes2) && !TextUtils.isEmpty(shareWebLinkConfigs.getImageUrl())) {
                    strRemoveBackslashes2 = removeBackslashes(shareWebLinkConfigs.getImageUrl(), "\\", "");
                }
                if (TextUtils.isEmpty(data.getTitle())) {
                    linkTitle = !TextUtils.isEmpty(shareWebLinkConfigs.getLinkTitle()) ? shareWebLinkConfigs.getLinkTitle() : "";
                } else {
                    linkTitle = data.getTitle();
                }
                if (!TextUtils.isEmpty(data.getDescription())) {
                    linkDescription = data.getDescription();
                } else if (!TextUtils.isEmpty(shareWebLinkConfigs.getLinkDescription())) {
                    linkDescription = shareWebLinkConfigs.getLinkDescription();
                }
                WXMiniProgramBean wxMiniProgram = data.getWxMiniProgram();
                if (wxMiniProgram != null && !TextUtils.isEmpty(wxMiniProgram.getId())) {
                    shareDataModel.setWxMiniProgram(new WXMiniProgram(wxMiniProgram.getId(), TextUtils.isEmpty(wxMiniProgram.getThumbImage()) ? shareWebLinkConfigs.getImageUrl() : wxMiniProgram.getThumbImage(), wxMiniProgram.getSubPath()));
                }
                shareDataModel.setImageUrl(strRemoveBackslashes2);
                shareDataModel.setLinkTitle(linkTitle);
                shareDataModel.setDescription(linkDescription);
                shareDataModel.setChannelMethods(channelMethodsForCodeStr);
                if (needLanding) {
                    shareDataModel.setDeepLink("wdpr-shdr://hybrid?url=" + shareWebLinkConfigs.getWebLink());
                } else {
                    shareDataModel.setWebLink(shareWebLinkConfigs.getWebLink());
                }
                Tracking tracking = data.getTracking();
                if (tracking != null) {
                    if (tracking.getEventBean() != null) {
                        strRemoveBackslashes3 = removeBackslashes(tracking.getEventBean().getPageName(), "/", BridgeUtil.UNDERLINE_STR);
                        screenType = tracking.getEventBean().getScreenType();
                    } else {
                        strRemoveBackslashes3 = null;
                        screenType = null;
                    }
                    if (tracking.getUtmBean() != null) {
                        contentPosition = tracking.getUtmBean().getContentPosition();
                        contentDescription = tracking.getUtmBean().getContentDescription();
                    } else {
                        contentDescription = null;
                    }
                    shareDataModel.setTrackingBean(new TrackingBean(screenType, strRemoveBackslashes3, contentPosition, contentDescription));
                }
                return shareDataModel;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goIdentityScanPage(String str) {
        IntentNavigationEntry identityScanEntry = this.navigationEntriesProvider.getIdentityScanEntry(str);
        ((BaseActivity) requireActivity()).navigate("", ((IntentNavigationEntry.Builder) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder((Intent) identityScanEntry.getTarget()).withAnimations(identityScanEntry.getAnimations())).withRequestCode(HybridActionConstants.REQUEST_CODE_IDENTITY_SCAN).withLoginCheck()).build());
    }

    private void handleHybridBackPress() {
        hybridHandleBackPressCallback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideCustomView() {
        if (this.customView == null) {
            return;
        }
        setStatusBarVisibility(true);
        ((FrameLayout) getActivity().getWindow().getDecorView()).removeView(this.fullscreenContainer);
        this.fullscreenContainer = null;
        this.customView = null;
        this.customViewCallback.onCustomViewHidden();
        this.webView.setVisibility(0);
    }

    private void hybridHandleBackPressCallback() {
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(0);
        this.functionMap.get(HybridActionConstants.ACTION_HYBRID_HANDLE_BACK_PRESS).onCallBack(new Gson().toJson(hybridResponse));
    }

    private void initView() {
        this.webView.setDefaultHandler(new DefaultHandler());
        this.webView.setBridgeWebViewListener(this);
        this.webView.setWebChromeClient(new WebChromeClient() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.5
            private void showNativeDialog(String str, final JsResult jsResult) {
                AlertDialog.Builder builder = new AlertDialog.Builder(HybridWebViewFragment.this.getActivity());
                builder.setMessage(str);
                builder.setCancelable(true);
                builder.setPositiveButton("confirm", new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.5.1
                    @Override // android.content.DialogInterface.OnClickListener
                    @SensorsDataInstrumented
                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
                    }
                });
                builder.create().show();
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                super.onHideCustomView();
                if (HybridWebViewFragment.this.getActivity() != null) {
                    HybridWebViewFragment.this.hideCustomView();
                    HybridWebViewFragment.this.getActivity().setRequestedOrientation(1);
                }
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                showNativeDialog(str2, jsResult);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                showNativeDialog(str2, jsResult);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                showNativeDialog(str2, jsPromptResult);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onPermissionRequest(PermissionRequest permissionRequest) {
                for (String str : permissionRequest.getResources()) {
                    if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                        permissionRequest.grant(new String[]{"android.webkit.resource.VIDEO_CAPTURE"});
                        return;
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (!HybridWebViewFragment.this.appUseH5Title.booleanValue() || TextUtils.isEmpty(str) || str.equals("about:blank")) {
                    HybridWebViewFragment.this.titleTextView.setVisibility(4);
                } else {
                    HybridWebViewFragment.this.titleTextView.setVisibility(0);
                    HybridWebViewFragment.this.titleTextView.setText(str);
                }
            }

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
                if (HybridWebViewFragment.this.getActivity() != null) {
                    HybridWebViewFragment.this.showCustomView(customViewCallback, view);
                    HybridWebViewFragment.this.getActivity().setRequestedOrientation(4);
                }
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback) {
                HybridWebViewFragment.this.mUploadMessage = valueCallback;
                HybridWebViewFragment.this.pickFile();
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
                openFileChooser(valueCallback);
            }

            public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
                openFileChooser(valueCallback);
            }
        });
        if (!TextUtils.isEmpty(this.cookie)) {
            if (this.passRenewData != null) {
                String str = this.url + ReQUEST_PARAM_METHOD_POST + REQUEST_PARAM_VID_PREFIX + this.passRenewData.getVid() + REQUEST_PARAM_PRODUCT_TYPE_ID_PREFIX + this.passRenewData.getProductTypeId() + REQUEST_PARAM_PLU_PREFIX + this.passRenewData.getPlu() + REQUEST_PARAM_PRODUCT_INSTANCE_ID_PREFIX + this.passRenewData.getProductInstanceId() + REQUEST_PARAM_RENNEW_OTHER;
                this.url = str;
                synCookies(this.context, str, this.cookie);
            } else if (!TextUtils.isEmpty(this.getHeaderData)) {
                String str2 = this.url + this.getHeaderData;
                this.url = str2;
                synCookies(this.context, str2, this.cookie);
            } else if (!TextUtils.isEmpty(this.postHeaderData)) {
                this.webView.setPostHeaderData(this.postHeaderData, this.cookie);
            }
        }
        BridgeWebView bridgeWebView = this.webView;
        String str3 = this.url;
        JSHookAop.loadUrl(bridgeWebView, str3);
        if (bridgeWebView == null) {
            bridgeWebView.loadUrl(str3);
        } else {
            NBSWebLoadInstrument.loadUrl((View) bridgeWebView, str3);
        }
        for (final String str4 : this.actionHashMap.keySet()) {
            this.webView.registerHandler(str4, new BridgeHandler() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.6
                @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeHandler
                public void handler(String str5, CallBackFunction callBackFunction) {
                    HybridWebViewFragment.this.actionHashMap.get(str4).onAction(HybridWebViewFragment.this, str5, callBackFunction);
                }
            });
        }
    }

    private boolean isTokenEventLogin(HybridWebViewManager.TokenEvent tokenEvent) {
        return (tokenEvent.getPayload() == null || !tokenEvent.getPayload().isTokenExpire() || this.accessTokenModel == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToHybridWebView(String str) {
        if (!(requireActivity() instanceof BaseActivity) || this.navigationEntriesProvider == null) {
            return;
        }
        ((BaseActivity) requireActivity()).navigate("", this.navigationEntriesProvider.getHybridWebViewNavigationEntry(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToTncHybridWebViewPage(String str) {
        Intent intent = new Intent(this.context, (Class<?>) HybridWebViewActivity.class);
        intent.setFlags(268435456);
        Bundle bundle = new Bundle();
        bundle.putString(HybridConstant.HYBRID_URL_KEY, str);
        bundle.putBoolean(HybridConstant.HYBRID_FORM_RIGHT_ANIMATION, true);
        bundle.putBoolean(HybridConstant.HYBRID_APP_USE_H5_TITLE_KEY, true);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public static HybridWebViewFragment newInstance(String str, String str2, Boolean bool, String str3, String str4, String str5, PassRenewData passRenewData, boolean z, String str6) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_WEB_VIEW_URL, str);
        bundle.putString(KEY_WEB_VIEW_TITLE, str2);
        bundle.putBoolean(KEY_APP_USE_H5_TITLE, bool.booleanValue());
        bundle.putString("hybrid_post_header_data_key", str3);
        bundle.putString("hybrid_get_header_data_key", str4);
        bundle.putString(KEY_WEB_VIEW_COOKIE, str5);
        bundle.putString(HybridConstant.HYBRID_USER_REFRESH_TOKEN, str6);
        bundle.putParcelable(KEY_WEB_VIEW_RENEW, passRenewData);
        bundle.putBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL, z);
        HybridWebViewFragment hybridWebViewFragment = new HybridWebViewFragment();
        hybridWebViewFragment.setArguments(bundle);
        return hybridWebViewFragment;
    }

    private void parsePaymentResult() {
        PaymentResponse paymentResponse = new PaymentResponse();
        int i = AnonymousClass16.$SwitchMap$com$disney$wdpro$base_payment_lib$PaymentResult[this.paymentResult.ordinal()];
        if (i == 1) {
            paymentResponse.setResultCode(0);
        } else if (i == 2) {
            paymentResponse.setResultCode(1001);
        }
        paymentResponse.setSessionId(this.sessionId);
        if (this.currentPaymentType != null) {
            paymentResponse.setSelectedPaymentMethod(getResources().getString(this.hybridCommonAction.getPaymentResMap().get(this.currentPaymentType).getAnalyticsName()));
        }
        onHybridCallBack(HybridActionConstants.ACTION_PAY, paymentResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pickFile() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        startActivityForResult(intent, this.RESULT_CODE);
    }

    private void refreshTokenCallBack(boolean z, HybridWebViewManager.TokenEvent tokenEvent) {
        RefreshTokenResponse refreshTokenResponse = new RefreshTokenResponse();
        if (z) {
            refreshTokenResponse.setGuestToken(tokenEvent.getPayload().getGuestToken());
            refreshTokenResponse.setResultCode(0);
        } else {
            refreshTokenResponse.setResultCode(1001);
        }
        onHybridCallBack(HybridActionConstants.ACTION_REFRESH_TOKEN, refreshTokenResponse);
    }

    private String removeBackslashes(String str, String str2, String str3) {
        return (TextUtils.isEmpty(str) || str2 == null || str3 == null) ? str : str.replace(str2, str3);
    }

    private void sendViewStatusChangedMessageToWebView(boolean z) {
        this.webView.callHandler(HybridActionConstants.ACTION_VIEW_STATUS_WILL_CHANGE, new Gson().toJson(new HybridVisibilityResponse(new HybridVisibilityData(z))), new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.14
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public void onCallBack(String str) {
            }
        });
    }

    private void sendZootopiaTicketBindingResult() {
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_TICKET_LINKING)) {
            onHybridCallBack(HybridActionConstants.ACTION_ZOOTOPIA_NAVIGATION_TICKET_LINKING, HybridResponse.constructDefaultSuccessResponse());
        }
    }

    private void setAPRenewAnalytics(String str) {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        defaultContext.put("link.category", HybridConstant.ANALYTICS_LINK_CATEGORY_APRENEWAL);
        this.analyticsHelper.trackAction(str, defaultContext);
    }

    private void setStatusBarVisibility(boolean z) {
        getActivity().getWindow().setFlags(z ? 0 : 1024, 1024);
    }

    private void setTokenToWebView(TokenModel tokenModel) {
        this.webView.callHandler(HybridActionConstants.ACTION_SET_TOKEN, new Gson().toJson(tokenModel), new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.4
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public void onCallBack(String str) {
                HybridResponse hybridResponse = (HybridResponse) new Gson().fromJson(str, HybridResponse.class);
                Objects.toString(hybridResponse);
                if (hybridResponse.getResultCode() == 0) {
                    return;
                }
                Toast.makeText((Context) HybridWebViewFragment.this.getActivity(), (CharSequence) ("setToken failed" + str), 1).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCustomView(WebChromeClient.CustomViewCallback customViewCallback, View view) {
        if (this.customView != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        FrameLayout frameLayout = (FrameLayout) getActivity().getWindow().getDecorView();
        this.fullscreenContainer = new FullscreenHolder(getActivity());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.fullscreenContainer.addView(view, layoutParams);
        frameLayout.addView(this.fullscreenContainer, layoutParams);
        this.customView = view;
        setStatusBarVisibility(false);
        this.customViewCallback = customViewCallback;
    }

    private void showShareDialogFragment(ShareResponse shareResponse) {
        ShareDataModel shareDataModel = getShareDataModel(shareResponse);
        if (shareDataModel != null) {
            TrackingBean trackingBean = shareDataModel.getTrackingBean();
            if (trackingBean != null) {
                new ShareAnalyticsHelper(this.analyticsHelper).analyticsShareBtnClickTrack(trackingBean.getScreenType(), trackingBean.getPageName());
            }
            ShareUIUtils.showShareDialogFragment(requireActivity(), shareDataModel, this.acpUtils, this.httpApiClient, this.shareEnvironment, new ShareUIUtils.ShareUICallbackInterface() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.share_lib.ShareUIUtils.ShareUICallbackInterface
                public final void onLinkClick(String str) {
                    this.f$0.navigateToHybridWebView(str);
                }
            });
        }
    }

    private void startLoginCallBack(boolean z, HybridWebViewManager.TokenEvent tokenEvent, String str) {
        LoginHybridResponse loginHybridResponse = new LoginHybridResponse();
        if (z) {
            loginHybridResponse.setSwid(this.authenticationManager.getUserSwid());
            loginHybridResponse.setGuestToken(tokenEvent.getPayload().getGuestToken());
            loginHybridResponse.setResultCode(0);
        } else {
            loginHybridResponse.setResultCode(1001);
        }
        onHybridCallBack(str, loginHybridResponse);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void addToFunctions(String str, CallBackFunction callBackFunction) {
        this.functionMap.put(str, callBackFunction);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeCloseButtonStatus(boolean z) {
        if (z) {
            this.closeImageView.setVisibility(8);
        } else {
            this.closeImageView.setVisibility(0);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeHomeTabShowStatus(boolean z) {
        if (!z) {
            this.bottomBarViewModel.show();
        } else if (isVisible()) {
            this.bottomBarViewModel.hide();
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void changeShareButtonStatus(boolean z) {
        this.shareBtn.setVisibility(z ? 4 : 0);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void checkIncognitoMode(final CallBackFunction callBackFunction) {
        if (SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false)) {
            callBackTncHybrid(true, callBackFunction);
        } else {
            TncDialog.showTncPopupDialogUtil(this.context, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.12
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                    HybridWebViewFragment.this.callBackTncHybrid(false, callBackFunction);
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    HybridWebViewFragment.this.callBackTncHybrid(true, callBackFunction);
                }
            }, new HybridWebViewFragment$$ExternalSyntheticLambda1(this), null, TncDialog.getAcpTncVersion(this.acpUtils));
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void closeActivity(boolean z) {
        this.hybridBaseAction.closeActivity(z);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void closeAllPresentView(String str) {
        navigateToDashboard();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void dataIntegration(GetDynamicClientIdAction.DynamicClientData dynamicClientData) {
        onHybridCallBack(HybridActionConstants.ACTION_GET_DYNAMIC_CLIENT_ID, new ClientIdResponse(MD5.getMD5String(this.acpUtils.getClientIdConfig().getProfile() + dynamicClientData.getData())));
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void deleteZootopiaInfo() {
        this.zootopiaProvider.deleteZootopiaInfo();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void disneyBridgeIsReady(String str) {
        if (!this.disneyBridgeIsReady) {
            sendParametersToWebView(this.parameterFromOther);
        }
        this.disneyBridgeIsReady = true;
        this.isReady = true;
    }

    public void fetchPaymentMethods(ProductInfoModel productInfoModel) {
        if (productInfoModel != null) {
            this.paymentMethodsManager.noCache().fetchPaymentMethods(productInfoModel.isInstallmentSupported(), productInfoModel.getProductCategory() == null ? "" : productInfoModel.getProductCategory(), productInfoModel.getProductType() == null ? "" : productInfoModel.getProductType(), productInfoModel.getOperationType() == null ? "" : productInfoModel.getOperationType(), TextUtils.isEmpty(productInfoModel.getOrderSource()) ? ORDER_SOURCR_DEFAULT_VALUE : productInfoModel.getOrderSource(), productInfoModel.getOrderType() != null ? productInfoModel.getOrderType() : "");
        } else {
            this.paymentMethodsManager.noCache().fetchPaymentMethods();
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public String getDataFromNativeStorageAction(String str) {
        return SharedPreferenceUtility.getString(this.context, str, "");
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public String getForceUpgradeUrl() {
        return ((HybridWebViewActivity) getActivity()).getForceUpgradeUrl();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public FragmentActivity getHybridActivity() {
        return getActivity();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getIsInLand() {
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_IS_INLAND)) {
            IsInLandResponse isInLandResponse = new IsInLandResponse();
            isInLandResponse.setLand(this.geoLocationUtil.isInParkBounds(this.context));
            isInLandResponse.setMessage("");
            isInLandResponse.setResultCode(0);
            onHybridCallBack(HybridActionConstants.ACTION_IS_INLAND, isInLandResponse);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getProfileContactResponse() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            fetchUserInfoFailCallback();
            return;
        }
        ProfileContactResponse.Builder builder = new ProfileContactResponse.Builder();
        if (!this.isSaveUserInfo) {
            builder.setFirstName(this.loginAccountManager.getFirstName()).setLastName(this.loginAccountManager.getLastName()).setProfileId(this.authenticationManager.getUserSwid()).setCountryCode(this.loginAccountManager.getCountryCode(this.context)).setEmail(this.loginAccountManager.getEmailAddress()).setPhoneNumber(this.loginAccountManager.getPhoneNumber()).setHasFirstName(!TextUtils.isEmpty(this.loginAccountManager.getFirstName())).setHasLastName(!TextUtils.isEmpty(this.loginAccountManager.getLastName()));
        }
        if (this.loginAccountManager.getLoginType() == ProfileData.LoginType.EMAIL) {
            builder.setEmail(this.loginAccountManager.getEmailAddress());
            builder.setProfilePhoneCode(this.loginAccountManager.getPhoneCodeForEmailUser());
            builder.setProfilePhoneNumber(this.loginAccountManager.getPhoneNumberForEmailUser());
            builder.setIsoCountryCode2(this.loginAccountManager.getIsoCountryCode2ForEmailUser(getContext()));
        } else if (this.loginAccountManager.getLoginType() == ProfileData.LoginType.MOBILE) {
            builder.setPhoneNumber(this.loginAccountManager.getPhoneNumberPrefix(this.context) + this.loginAccountManager.getPhoneNumber());
            builder.setProfilePhoneCode(this.loginAccountManager.getPhoneNumberPrefix(this.context));
            builder.setProfilePhoneNumber(this.loginAccountManager.getPhoneNumber());
            builder.setIsoCountryCode2(this.loginAccountManager.getIsoCountryCode2(getContext()));
        } else {
            Objects.toString(this.loginAccountManager.getLoginType());
        }
        builder.setMobileCountryiSO2(this.loginAccountManager.getIsoCountryCode2(getContext()));
        builder.setMobileAreaNum(this.loginAccountManager.getPhoneNumberPrefix(getContext()));
        builder.setRecommendToggleStatus(this.loginAccountManager.getRecommendToggleStatus());
        this.contact = builder.build();
        this.hybridWebViewManager.getToken("com.disney.wdpro.android.mdx.guest", this.authenticationManager.getUserSwid());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getVSRedDotInfo() {
        String string = SharedPreferenceUtility.getString(this.context, HybridActionConstants.ACTION_SET_VS_RED_DOT_INFO, "");
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_GET_VS_RED_DOT_INFO)) {
            onHybridCallBack(HybridActionConstants.ACTION_GET_VS_RED_DOT_INFO, new GetVSRedDotInfoResponse(string));
        }
    }

    public BridgeWebView getWebView() {
        return this.webView;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void getZootopiaInfoData() {
        this.hybridWebViewManager.getZootopiaTokens();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleCaptchaInfo(CaptchaData captchaData) {
        this.hybridCaptchaInfoAction.handleCaptchaInfo(captchaData);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleCompleteInfoH5Callback(HybridResponse hybridResponse) {
        this.hybridCommonAction.handleCompleteInfoH5Callback(hybridResponse);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleEasyLoginInfo(HybridResponse hybridResponse) {
        GetLoginInfoResponse getLoginInfoResponse = (GetLoginInfoResponse) SharedPreferenceUtility.getObject(this.context, ProfilerUserUtil.EASY_LOGIN_SAVE_USER_INFO_KEY, null, GetLoginInfoResponse.class);
        if (getLoginInfoResponse == null) {
            getLoginInfoResponse = new GetLoginInfoResponse(null);
        }
        if (!this.authenticationManager.isUserAuthenticated()) {
            getLoginInfoResponse.setResultCode(1001);
            getLoginInfoResponse.setInfo(null);
        }
        onHybridCallBack(HybridActionConstants.ACTION_GET_LOGIN_INFO, getLoginInfoResponse);
    }

    public void handleLoginResponse(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        this.isSaveUserInfo = userProfileModel.isSaveUserInfo();
        loginResponse.setSaveInfoStatus(userProfileModel.isSaveUserInfo());
        this.hybridWebViewManager.handleLoginResponse(loginResponse, userProfileModel);
    }

    public void handleLogout() {
        HybridWebViewManager hybridWebViewManager = this.hybridWebViewManager;
        if (hybridWebViewManager != null) {
            hybridWebViewManager.handleLogout();
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleShareEnableResponse(ShareEnableResponse shareEnableResponse) {
        if (shareEnableResponse == null || TextUtils.isEmpty(shareEnableResponse.getData().getCategory())) {
            return;
        }
        ShareEnableRequest shareEnableRequest = new ShareEnableRequest(ShareUIUtils.isHybridPageShareToggleOn(requireContext(), shareEnableResponse.getData().getCategory()));
        shareEnableRequest.setMessage("success");
        onHybridCallBack(HybridActionConstants.ACTION_IS_SHARE_ENABLE, shareEnableRequest);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void handleShareResponse(ShareResponse shareResponse) {
        showShareDialogFragment(shareResponse);
    }

    public void hideProgressLoader() {
        this.webView.setVisibility(0);
        this.loader.setVisibility(8);
        this.networkErrorLayout.setVisibility(8);
        this.countdownButton.stopCountdown();
    }

    public boolean isHybridBackPress() {
        return this.functionMap.containsKey(HybridActionConstants.ACTION_HYBRID_HANDLE_BACK_PRESS);
    }

    public boolean isLoginSuccess() {
        return this.loginSuccess;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void loginSuccess(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        this.hybridCommonAction.loginSuccess(loginResponse, userProfileModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void loginSuccessV2(LoginResponse loginResponse, UserProfileModel userProfileModel) {
        this.hybridCommonAction.loginSuccessV2(loginResponse, userProfileModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void logoutSuccess() {
        this.zootopiaProvider.logoutSuccess();
        this.hybridCommonAction.logoutSuccess();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateLandingToSmed(String str) {
        this.hybridSmedAction.navigateLandingToSmed(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigatePartyToDSP(String str) {
        this.hybridCommonAction.navigatePartyToDSP(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigatePartyToSmed(String str) {
        this.hybridCommonAction.navigatePartyToSmed(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToDashboard() {
        this.hybridCommonAction.navigateToDashboard();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToIdentityScan(final String str) {
        if (PermissionUtils.cameraGranted(requireActivity(), new DoubleChecker())) {
            goIdentityScanPage(str);
        } else {
            AndPermission.with(this).permission(Permission.Group.CAMERA).onGranted(new Action() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.10
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    HybridWebViewFragment.this.goIdentityScanPage(str);
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.9
                @Override // com.disney.wdpro.support.permission.action.Action
                public void onAction(List<String> list) {
                    if (!AndPermission.hasAlwaysDeniedPermission((Activity) HybridWebViewFragment.this.requireActivity(), list) || HybridWebViewFragment.this.systemSetting == null) {
                        return;
                    }
                    HybridWebViewFragment.this.systemSetting.showSetting(com.disney.wdpro.support.R.string.camera_permissions, com.disney.wdpro.support.R.string.camera_permissions_setting);
                }
            }).displayTipDialog(new PermissionModel(getString(com.disney.wdpro.support.R.string.camera_permissions), getString(com.disney.wdpro.support.R.string.camera_permissions_msg))).start();
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToLoginPageWithBusinessCode(final String str, final String str2) {
        if (SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false)) {
            this.hybridCommonAction.navigateToLoginPageWithBusinessCode(str, str2);
        } else {
            TncDialog.showTncPopupDialogUtil(this.context, new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.7
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                    HybridResponse hybridResponse = new HybridResponse();
                    hybridResponse.setResultCode(HybridResponse.RESULT_USER_REJECT_TNC);
                    hybridResponse.setMessage(HybridResponse.RESULT_USER_REJECT_TNC_MESSAGE);
                    HybridWebViewFragment.this.onHybridCallBack("login", hybridResponse);
                    HybridWebViewFragment.this.onHybridCallBack(HybridActionConstants.ACTION_GET_ACCESS_TOKEN, hybridResponse);
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                    HybridWebViewFragment.this.hybridCommonAction.navigateToLoginPageWithBusinessCode(str, str2);
                }
            }, new HybridWebViewFragment$$ExternalSyntheticLambda1(this), null, TncDialog.getAcpTncVersion(this.acpUtils));
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToMapPage(ShowMapViewModel showMapViewModel) {
        this.hybridCommonAction.navigateToMapPage(showMapViewModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToMyPlanPage(String str, boolean z) {
        this.hybridCommonAction.navigateToMyPlanPage(str, z);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToOptInOrOut(String str) {
        this.hybridCommonAction.navigateToOptInOrOut(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToPassActive(String str, String str2, boolean z) {
        this.hybridCommonAction.navigateToPassActive(str, str2, z);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToPayPage(HybridPaymentModel hybridPaymentModel) {
        this.sessionId = hybridPaymentModel.getSessionId();
        this.hybridCommonAction.navigateToPayPage(hybridPaymentModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToScanView(String str) {
        this.hybridCommonAction.navigateToScanView(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigateToWXMiniProgramPage(OpenWXMiniProgramModel openWXMiniProgramModel) {
        this.navigationEntriesProvider.navigateToWXMiniProgramPage(openWXMiniProgramModel);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaARCamera(String str) {
        this.hybridCommonAction.navigationZootopiaARCamera(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaARGame(String str) {
        this.hybridCommonAction.navigationZootopiaARGame(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaMailBox() {
        this.hybridCommonAction.navigationZootopiaMailBox();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaSharePage(String str) {
        this.hybridCommonAction.navigationZootopiaSharePage(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void navigationZootopiaTicketLinking(String str) {
        this.hybridCommonAction.navigationZootopiaTicketLinking(str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == this.RESULT_CODE) {
            if (this.mUploadMessage == null) {
                return;
            }
            this.mUploadMessage.onReceiveValue(intent == null ? null : intent.getData());
            this.mUploadMessage = null;
            return;
        }
        if (i == BaseActivity.REQUEST_SIGNIN.intValue()) {
            LoginHybridResponse loginHybridResponse = new LoginHybridResponse();
            if (i2 != -1) {
                if (i2 == 0) {
                    loginHybridResponse.setResultCode(1010);
                    onHybridCallBack("login", loginHybridResponse);
                    onHybridCallBack(HybridActionConstants.ACTION_GOTO_LOGIN, loginHybridResponse);
                    return;
                }
                return;
            }
            if (this.authenticationManager.isUserAuthenticated()) {
                this.hybridWebViewManager.getTokens(this.authenticationManager.getUserSwid());
                return;
            }
            loginHybridResponse.setResultCode(1001);
            onHybridCallBack("login", loginHybridResponse);
            onHybridCallBack(HybridActionConstants.ACTION_GOTO_LOGIN, loginHybridResponse);
            return;
        }
        if (i == 56) {
            this.paymentResult = (PaymentResult) intent.getSerializableExtra("result_extra");
            this.currentPaymentType = (PaymentType) intent.getSerializableExtra(PAYMENT_TYPE);
            parsePaymentResult();
            return;
        }
        if (i == 20001) {
            String stringExtra = intent.getStringExtra("ENTITLEMENT_ID");
            String stringExtra2 = intent.getStringExtra(HybridActionConstants.EXTRA_SCAN_FAILED_REASON);
            ScanResponse scanResponse = new ScanResponse(stringExtra, intent.getStringExtra("bind_method"));
            if (i2 == 0) {
                scanResponse.setResultCode(1001);
            } else if (i2 == -1) {
                scanResponse.setResultCode(0);
            }
            if (!TextUtils.isEmpty(stringExtra2)) {
                scanResponse.setMessage(stringExtra2);
            }
            onHybridCallBack("scan", scanResponse);
            return;
        }
        if (i == 102401) {
            if (i2 == -1) {
                sendZootopiaTicketBindingResult();
                return;
            }
            return;
        }
        if (i == 10003) {
            onNativeCallHybrid(HybridActionConstants.ACTION_NAVIGATION_SMED_TO_PARTY, intent.getStringExtra(HarmonyConstantsKt.PARTY_MEMBER_CONFLICTS));
            return;
        }
        if (i == 10004) {
            onNativeCallHybrid(HybridActionConstants.ACTION_NAVIGATION_DSP_TO_H5, intent.getStringExtra(SHDRStandByPassLandingActivity.DSP_BACK_TO_H5_MODEL));
            return;
        }
        if (i != 10005) {
            if (i == 10006) {
                this.functionMap.get(HybridActionConstants.ACTION_NAVIGATION_TO_IDENTITY_SCAN).onCallBack(intent.getStringExtra("documentType"));
                removeToFunctions(HybridActionConstants.ACTION_NAVIGATION_TO_IDENTITY_SCAN);
                return;
            }
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra(HybridActionConstants.SHOW_LOW_QUALITY_DIALOG, false);
        boolean booleanExtra2 = intent.getBooleanExtra("annualPassOptedIn", false);
        if (booleanExtra) {
            new MulanStyleDialog.Builder(this.context).setMulanTitle(getString(com.disney.wdpro.hybrid_framework.R.string.toast_title_reminder)).setMulanMessage(getString(com.disney.wdpro.hybrid_framework.R.string.low_quality_dialog_message)).setPositiveButton(getString(com.disney.wdpro.hybrid_framework.R.string.low_quality_dialog_button_text)).setMulanCancelable(false).show();
        } else if (booleanExtra2) {
            onNativeCallHybrid("annualPassOptedIn", new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
        } else {
            onNativeCallHybrid(HybridActionConstants.ACTION_NAVIGATION_OPT_IN_OR_OUT_TO_H5, new Gson().toJson(HybridResponse.constructDefaultSuccessResponse()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
        if (context instanceof HybridBaseAction) {
            this.hybridBaseAction = (HybridBaseAction) context;
        }
        if (context instanceof HybridCommonAction) {
            this.hybridCommonAction = (HybridCommonAction) context;
        }
        if (context instanceof HybridCaptchaInfoAction) {
            this.hybridCaptchaInfoAction = (HybridCaptchaInfoAction) context;
        }
        if (context instanceof HybridSmedAction) {
            this.hybridSmedAction = (HybridSmedAction) context;
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.BackKeyListener, com.disney.wdpro.commons.navigation.BackPressHandler
    public boolean onBackPressed() {
        if (isHybridBackPress()) {
            handleHybridBackPress();
            return true;
        }
        if (this.customView != null) {
            hideCustomView();
            return true;
        }
        if (!this.webView.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.url = bundle.getString(KEY_WEB_VIEW_URL);
            this.hideCloseButton = bundle.getBoolean(KEY_IS_HIDE_CLOSE_BUTTON);
            this.title = bundle.getString(KEY_WEB_VIEW_TITLE);
            this.appUseH5Title = Boolean.valueOf(bundle.getBoolean(KEY_APP_USE_H5_TITLE));
            this.postHeaderData = bundle.getString("hybrid_post_header_data_key");
            this.getHeaderData = bundle.getString("hybrid_get_header_data_key");
            this.cookie = bundle.getString(KEY_WEB_VIEW_COOKIE);
            this.passRenewData = (PassRenewData) bundle.getParcelable(KEY_WEB_VIEW_RENEW);
            this.isOrderHistoryDetail = bundle.getBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL);
            this.refreshToken = bundle.getString(HybridConstant.HYBRID_USER_REFRESH_TOKEN);
        } else if (bundle == null) {
            this.url = arguments.getString(KEY_WEB_VIEW_URL);
            this.hideCloseButton = arguments.getBoolean(KEY_IS_HIDE_CLOSE_BUTTON);
            this.title = arguments.getString(KEY_WEB_VIEW_TITLE);
            this.appUseH5Title = Boolean.valueOf(arguments.getBoolean(KEY_APP_USE_H5_TITLE));
            this.postHeaderData = arguments.getString("hybrid_post_header_data_key");
            this.getHeaderData = arguments.getString("hybrid_get_header_data_key");
            this.cookie = arguments.getString(KEY_WEB_VIEW_COOKIE);
            this.passRenewData = (PassRenewData) arguments.getParcelable(KEY_WEB_VIEW_RENEW);
            this.isOrderHistoryDetail = arguments.getBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL);
            this.refreshToken = arguments.getString(HybridConstant.HYBRID_USER_REFRESH_TOKEN);
        }
        HybridWebViewComponent hybridWebViewComponent = ((HybridWebViewComponentProvider) getActivity().getApplication()).getHybridWebViewComponent();
        hybridWebViewComponent.inject(this);
        this.profileManager = hybridWebViewComponent.getProfileManager();
        this.hybridWebViewManager = hybridWebViewComponent.getHybridWebViewManager();
        this.paymentMethodsManager = hybridWebViewComponent.getPaymentMethodsManager();
        BottomBarViewModel bottomBarViewModel = (BottomBarViewModel) ViewModelProviders.of(requireActivity(), this.viewModelFactory).get(BottomBarViewModel.class);
        this.bottomBarViewModel = bottomBarViewModel;
        bottomBarViewModel.show();
        this.systemSetting = new SystemSetting(requireActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        this.webView = BridgeWebView.newInstance(getContext());
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.hybrid_framework.R.layout.fragment_web_view, viewGroup, false);
        initView();
        this.webViewLayout = (FrameLayout) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.webView_layout);
        this.watermarkView = (WatermarkView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.watermarkView);
        this.loader = (AnimatedMulanLoadingView) this.webViewLayout.findViewById(com.disney.wdpro.hybrid_framework.R.id.webView_loader);
        this.closeImageView = (AppCompatImageView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.close_imageview);
        this.titleTextView = (MaterialTextView) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.title_tv);
        ShareButton shareButton = (ShareButton) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.shareBtn);
        this.shareBtn = shareButton;
        shareButton.setShareImageRrc(com.disney.wdpro.support.R.drawable.btn_share_dark);
        this.shareBtn.setShareViewBgRes(com.disney.wdpro.support.R.color.transparent);
        AccessibilityUtil.setAccessibilityDelegate(this.closeImageView, getString(com.disney.wdpro.support.R.string.accessibility_close_content_description), Button.class.getName());
        if (this.acpUtils.isUsingDrawerForH5() || this.hideCloseButton) {
            this.closeImageView.setVisibility(8);
        }
        this.networkErrorLayout = (RelativeLayout) viewInflate.findViewById(com.disney.wdpro.hybrid_framework.R.id.layout_network_error);
        this.closeImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                HybridWebViewFragment.this.getActivity().finish();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        this.shareBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HybridWebViewFragment.$r8$lambda$2G9T94IHKVjs6Driv8xMteohF7o(this.f$0, view);
            }
        });
        CountdownButton countdownButton = (CountdownButton) this.networkErrorLayout.findViewById(com.disney.wdpro.support.R.id.button_network_retry);
        this.countdownButton = countdownButton;
        countdownButton.setCountdownSeconds(5);
        this.countdownButton.stopCountdown();
        this.countdownButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                HybridWebViewFragment.this.countdownButton.startCountdown();
                if (HybridWebViewFragment.this.webView != null) {
                    HybridWebViewFragment.this.webView.reload();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        if (this.appUseH5Title.booleanValue()) {
            layoutParams.setMargins(0, getResources().getDimensionPixelSize(com.disney.wdpro.hybrid_framework.R.dimen.hybrid_button_height), 0, 0);
        }
        this.webView.setLayoutParams(layoutParams);
        if (this.webView.getParent() != null) {
            ((ViewGroup) this.webView.getParent()).removeView(this.webView);
        }
        this.webViewLayout.addView(this.webView, 0);
        showProgressLoader(null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BridgeWebView bridgeWebView = this.webView;
        if (bridgeWebView != null) {
            bridgeWebView.getSettings().setJavaScriptEnabled(false);
            this.webViewLayout.removeView(this.webView);
            this.webView.destroy();
            this.webView = null;
        }
        this.hybridCommonAction = null;
        this.hybridCaptchaInfoAction = null;
        this.hybridSmedAction = null;
        this.hybridBaseAction = null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        boolean z2 = SharedPreferenceUtility.getBoolean(requireContext(), NEED_RELOAD_KEY, false);
        if ((!z && !this.isReady) || (!z && z2)) {
            this.webView.reload();
            SharedPreferenceUtility.putBoolean(requireContext(), NEED_RELOAD_KEY, false);
            this.isReady = false;
        }
        sendViewStatusChangedMessageToWebView(z);
    }

    public void onHybridCallBack(String str, HybridResponse hybridResponse) {
        Preconditions.checkNotNull(str, "Key must not be null");
        Preconditions.checkNotNull(hybridResponse, "Response must not be null");
        if (str == null || hybridResponse == null || !this.functionMap.containsKey(str)) {
            return;
        }
        this.functionMap.get(str).onCallBack(new Gson().toJson(hybridResponse));
        this.functionMap.remove(str);
    }

    @Subscribe
    public void onLoginResponseEvent(HybridWebViewManager.HandleLoginResponseEvent handleLoginResponseEvent) {
        UserProfileModel payload = handleLoginResponseEvent.getPayload();
        this.userProfileModel = payload;
        this.loginAccountManager.updateMemberStatus(payload.isMember());
        if (handleLoginResponseEvent.isSuccess() && !this.acpUtils.isSensorLoginToggleOff()) {
            this.analyticsHelper.trackSetUniqueId(this.authenticationManager.getUserSwid());
        }
        this.loginSuccess = true;
        KeyboardUtil.hideKeyboard((Activity) getActivity());
        SharedPreferenceUtility.putBoolean(getActivity(), HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGIN, true);
        SharedPreferenceUtility.putBoolean(getActivity(), HybridActionConstants.MYPLAN_REFRESH_WHEN_LOGOUT, false);
        getActivity().setResult(-1);
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(0);
        if (this.userProfileModel.isSaveUserInfo()) {
            onHybridCallBack(HybridActionConstants.ACTION_SAVE_USER_INFO, hybridResponse);
        } else {
            onHybridCallBack(HybridActionConstants.ACTION_LOGIN_SUCCESS, hybridResponse);
            onHybridCallBack(HybridActionConstants.ACTION_LOGIN_SUCCESS_V2, hybridResponse);
        }
        SharedPreferenceUtility.putBoolean(getActivity(), HybridActionConstants.CLEAR_DATA_STATUS, true);
        this.zootopiaProvider.loginSuccess();
        this.profileManager.getUserBaseInfo();
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onMessageSend(String str) {
        this.context.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse(str)));
    }

    public void onNativeCallHybrid(String str, String str2) {
        this.webView.callHandler(str, str2, new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.3
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public void onCallBack(String str3) {
                Objects.toString((HybridResponse) new Gson().fromJson(str3, HybridResponse.class));
            }
        });
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.webView.onPause();
        sendViewStatusChangedMessageToWebView(true);
    }

    @Subscribe
    public void onPaymentMethodsEvent(PaymentMethodsManager.PaymentMethodsEvent paymentMethodsEvent) {
        ArrayList<PaymentType> payload;
        if (paymentMethodsEvent.isSuccess()) {
            payload = paymentMethodsEvent.getPayload();
            this.hybridCommonAction.setSupportedPaymentTypeList(payload);
            SharedPreferenceUtility.putObject(getContext(), PaymentConstants.SUPPORTED_PAYMENT_TYPES_KEY, payload, ArrayList.class);
            if (payload.contains(PaymentType.MOBILE_PAY)) {
                MobilePayManager.checkMobilePaySEPayInfo(getActivity());
            }
        } else {
            ArrayList<PaymentType> arrayList = null;
            List<String> list = (List) SharedPreferenceUtility.getObject(getContext(), PaymentConstants.SUPPORTED_PAYMENT_TYPES_KEY, null, ArrayList.class);
            if (list != null) {
                arrayList = new ArrayList<>();
                for (String str : list) {
                    if (PaymentType.valueOf(str) != PaymentType.ICBC_DOMESTIC_CARD) {
                        arrayList.add(PaymentType.valueOf(str));
                    }
                }
                this.hybridCommonAction.setSupportedPaymentTypeList(arrayList);
            }
            payload = arrayList;
        }
        if (payload != null) {
            HybridResponse hybridResponse = new HybridResponse();
            hybridResponse.setResultCode(0);
            onHybridCallBack(HybridActionConstants.ACTION_IS_CHECKOUT, hybridResponse);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onPhoneCall(String str) {
        this.context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.webView.onResume();
        updateWatermarkVisibility();
        sendViewStatusChangedMessageToWebView(false);
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.resumeTimers();
        boolean z = SharedPreferenceUtility.getBoolean(this.context, Utils.PRIVACY_POLICY, false);
        if (!this.functionMap.containsKey("login") && z) {
            this.hybridWebViewManager.getTokens(this.authenticationManager.getUserSwid());
        }
        if (this.webView.isClosed() && (getActivity() instanceof HybridWebViewActivity)) {
            this.webView.setClosed(false);
            setMyPlanModel(null);
            closeActivity(false);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(KEY_WEB_VIEW_URL, this.url);
        bundle.putBoolean(KEY_IS_HIDE_CLOSE_BUTTON, this.hideCloseButton);
        bundle.putString(KEY_WEB_VIEW_TITLE, this.title);
        bundle.putBoolean(KEY_APP_USE_H5_TITLE, this.appUseH5Title.booleanValue());
        bundle.putString("hybrid_post_header_data_key", this.postHeaderData);
        bundle.putString("hybrid_get_header_data_key", this.getHeaderData);
        bundle.putString(KEY_WEB_VIEW_COOKIE, this.cookie);
        bundle.putParcelable(KEY_WEB_VIEW_RENEW, this.passRenewData);
        bundle.putBoolean(HybridConstant.HYBRID_ORDER_HISTORY_DETAIL, this.isOrderHistoryDetail);
        bundle.putString(HybridConstant.HYBRID_USER_REFRESH_TOKEN, this.refreshToken);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onTokenEvent(HybridWebViewManager.TokenEvent tokenEvent) {
        GetAccessTokenModel getAccessTokenModel;
        if (isTokenEventLogin(tokenEvent)) {
            navigateToLoginPageWithBusinessCode("", this.accessTokenModel.getBusinessCode());
            return;
        }
        if (!tokenEvent.isSuccess()) {
            if (this.functionMap.containsKey("login")) {
                startLoginCallBack(false, tokenEvent, "login");
                return;
            }
            if (this.functionMap.containsKey(HybridActionConstants.ACTION_GOTO_LOGIN)) {
                startLoginCallBack(true, tokenEvent, HybridActionConstants.ACTION_GOTO_LOGIN);
                return;
            }
            if (this.functionMap.containsKey(HybridActionConstants.ACTION_GET_USER_INFO)) {
                combineProfileContactWithGuestToken(tokenEvent.getPayload().getGuestToken());
                return;
            } else if (this.functionMap.containsKey(HybridActionConstants.ACTION_REFRESH_TOKEN)) {
                refreshTokenCallBack(false, tokenEvent);
                return;
            } else {
                setTokenToWebView(null);
                return;
            }
        }
        if (this.functionMap.containsKey("login")) {
            startLoginCallBack(true, tokenEvent, "login");
            return;
        }
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_GOTO_LOGIN)) {
            startLoginCallBack(true, tokenEvent, HybridActionConstants.ACTION_GOTO_LOGIN);
            return;
        }
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_GET_USER_INFO)) {
            combineProfileContactWithGuestToken(tokenEvent.getPayload().getGuestToken());
            return;
        }
        if (!this.functionMap.containsKey(HybridActionConstants.ACTION_GET_ACCESS_TOKEN)) {
            if (this.functionMap.containsKey(HybridActionConstants.ACTION_REFRESH_TOKEN)) {
                refreshTokenCallBack(true, tokenEvent);
                return;
            } else {
                setTokenToWebView(tokenEvent.getPayload());
                return;
            }
        }
        if ((!tokenEvent.isSuccess() || TextUtils.isEmpty(tokenEvent.getPayload().getGuestToken())) && (getAccessTokenModel = this.accessTokenModel) != null && Boolean.TRUE.equals(getAccessTokenModel.getGoLoginPage())) {
            navigateToLoginPageWithBusinessCode("", this.accessTokenModel.getBusinessCode());
        }
        GetPrivateTokenResponse getPrivateTokenResponse = new GetPrivateTokenResponse(tokenEvent.getPayload().getGuestToken());
        getPrivateTokenResponse.setResultCode(tokenEvent.isSuccess() ? 0 : 1001);
        onHybridCallBack(HybridActionConstants.ACTION_GET_ACCESS_TOKEN, getPrivateTokenResponse);
    }

    @Subscribe
    public void onUserBaseInfo(ProfileManager.UserBaseInfoEvent userBaseInfoEvent) {
        UserBaseInfoResponse.UserBaseInfoData payload = userBaseInfoEvent.getPayload();
        if (!userBaseInfoEvent.isSuccess() || payload == null) {
            return;
        }
        String mobile = payload.getMobile();
        String areaNumber = payload.getAreaNumber();
        this.loginAccountManager.updateIsoCountryCode2(payload.getMobileCountryISO2());
        this.loginAccountManager.updateCountryCode(payload.getMobileCountryISO2());
        this.loginAccountManager.updatePhoneNumber(payload.getMobile());
        this.loginAccountManager.updatePhoneNumberPrefix(areaNumber);
        this.loginAccountManager.updateFirstName(payload.getFirstName());
        this.loginAccountManager.updateLastName(payload.getLastName());
        this.loginAccountManager.updateRecommendToggleStatus(Boolean.valueOf(payload.isPersonalizedOptIn()));
        this.loginAccountManager.updateShdrMktOptInStatus(Integer.valueOf(payload.getShdrMktOptIn()));
        this.loginAccountManager.updateShdrMktFamilyOptInStatus(Integer.valueOf(payload.getShdrMktFamilyOptIn()));
        this.loginAccountManager.updateDateOfBirth(payload.getDateOfBirth());
        this.profileManager.bindDeviceWithProfile(this.authenticationManager.getUserSwid(), mobile, areaNumber, payload.getEmail(), "login");
        FragmentActivity activity = getActivity();
        if (activity instanceof HybridWebViewActivity) {
            ((HybridWebViewActivity) activity).navigateToNext();
        }
        if (this.loginSuccess) {
            UserProfileModel userProfileModel = this.userProfileModel;
            if (userProfileModel == null || !userProfileModel.getRegisterCoupon()) {
                getActivity().finish();
            }
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageFinished() {
        hideProgressLoader();
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageLoadError(String str) {
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.BridgeWebViewListener
    public void onWebPageStarted() {
        AnimatedMulanLoadingView animatedMulanLoadingView = this.loader;
        if (animatedMulanLoadingView != null && animatedMulanLoadingView.getVisibility() == 8) {
            showProgressLoader(null);
        }
        if (NetworkStateUtils.INSTANCE.checkNetworkAvailable(requireContext())) {
            return;
        }
        showNetworkErrorPage();
    }

    @Subscribe
    public void onZootopiaTokenEvent(HybridWebViewManager.ZootopiaTokenEvent zootopiaTokenEvent) {
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_ZOOTOPIA_GET_INFO)) {
            GetZootopiaInfoResponse getZootopiaInfoResponse = new GetZootopiaInfoResponse();
            if (zootopiaTokenEvent.isSuccess() && zootopiaTokenEvent.getPayload() != null) {
                getZootopiaInfoResponse.setGuestToken(zootopiaTokenEvent.getPayload().getGuestToken());
            }
            getZootopiaInfoResponse.setLoggedIn(this.authenticationManager.isUserAuthenticated());
            if (this.authenticationManager.isUserAuthenticated()) {
                getZootopiaInfoResponse.setUserId(this.authenticationManager.getUserSwid());
                getZootopiaInfoResponse.setZid(this.zootopiaProvider.getZid());
                getZootopiaInfoResponse.setDateOfBirth(this.zootopiaProvider.getDateOfBirth());
            }
            onHybridCallBack(HybridActionConstants.ACTION_ZOOTOPIA_GET_INFO, getZootopiaInfoResponse);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void removeToFunctions(String str) {
        Map<String, CallBackFunction> map = this.functionMap;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.functionMap.remove(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void returnBack() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void returnToMerchant() {
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveImage(final String str) {
        QQShareUtils.INSTANCE.getInstance().checkPermission(this.context, new BaseShare.CheckPermissionCallback() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment$$ExternalSyntheticLambda4
            @Override // com.disney.wdpro.share_lib.BaseShare.CheckPermissionCallback
            public final void approved() {
                HybridWebViewFragment hybridWebViewFragment = this.f$0;
                Glide.with(hybridWebViewFragment.context).asBitmap().skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).load(str).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.13
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(Drawable drawable) {
                    }

                    public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                        boolean zSaveImageToGallery = QQShareUtils.INSTANCE.getInstance().saveImageToGallery(HybridWebViewFragment.this.context, bitmap, "", "");
                        MulanBanner.from(zSaveImageToGallery ? HybridWebViewFragment.this.getString(com.disney.wdpro.share_lib.R.string.share_dialog_save_success_tips) : HybridWebViewFragment.this.getString(com.disney.wdpro.share_lib.R.string.share_dialog_save_fail_tips), HybridWebViewFragment.HYBRID_WEBVIEW_FRAGMENT_TOAST_TAG, HybridWebViewFragment.this.requireActivity()).setBannerType(zSaveImageToGallery ? MulanBanner.BannerType.SUCCESS : MulanBanner.BannerType.ERROR).setAutoCancelTime(3000).cancelable().build().showAllowingStateLoss(HybridWebViewFragment.this.requireActivity().getSupportFragmentManager(), HybridWebViewFragment.HYBRID_WEBVIEW_FRAGMENT_TOAST_TAG);
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }
                });
            }
        });
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveIsFirstEnterZootopia(Boolean bool) {
        this.zootopiaProvider.saveIsFirstEnterZootopia(bool.booleanValue());
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveUserBirthDay(String str) {
        this.zootopiaProvider.saveUserBirthDay(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void saveUserSwid(String str) {
        this.hybridCommonAction.saveUserSwid(str);
    }

    public void sendParametersToWebView(String str) {
        if (TextUtils.isEmpty(str) || this.webView == null) {
            return;
        }
        SendParameterModel sendParameterModel = new SendParameterModel(new SendParameterModel.DataBean(str));
        this.webView.callHandler(HybridActionConstants.ACTION_SEND_PARAMETERS, new GsonBuilder().disableHtmlEscaping().create().toJson(sendParameterModel), new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.15
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public void onCallBack(String str2) {
            }
        });
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setDataToNativeStorageAction(String str, String str2) {
        SharedPreferenceUtility.putString(this.context, str, str2);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setIsCheckout() {
        this.hybridCommonAction.setIsCheckout();
    }

    public void setLocationIsInPark(boolean z) {
        if (this.functionMap.containsKey(HybridActionConstants.ACTION_UPDATE_INLAND)) {
            IsInLandResponse isInLandResponse = new IsInLandResponse();
            isInLandResponse.setLand(z);
            isInLandResponse.setMessage("");
            isInLandResponse.setResultCode(0);
            onHybridCallBack(HybridActionConstants.ACTION_UPDATE_INLAND, isInLandResponse);
        }
    }

    public void setLoginSuccessStatus(boolean z) {
        this.loginSuccess = z;
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setMediaPlaybackRequiresUserGestureStatus(boolean z) {
        this.webView.setMediaPlaybackRequiresUserGestureStatus(z);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setMyPlanModel(NavigationToMyPlanAction.NavigationToMyPlanModel navigationToMyPlanModel) {
        this.myPlanModel = navigationToMyPlanModel;
        if (getActivity() == null || !(getActivity() instanceof HybridWebViewActivity)) {
            return;
        }
        ((HybridWebViewActivity) getActivity()).setMyPlanModel(navigationToMyPlanModel);
    }

    public void setParameterFromOther(String str) {
        this.parameterFromOther = str;
        if (this.disneyBridgeIsReady) {
            sendParametersToWebView(str);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setProductInfo(ProductInfoModel productInfoModel) {
        this.hybridCommonAction.setProductInfo(productInfoModel);
    }

    public void setUpdateNetwork(NetworkInfo networkInfo, boolean z) {
        if (this.webView == null) {
            return;
        }
        NetworkResponse networkResponse = new NetworkResponse();
        if (z) {
            networkResponse.setMessage("");
            networkResponse.setStatus(HybridNetworkUtils.getNetworkType(this.context).getName());
            networkResponse.setResultCode(0);
        } else {
            networkResponse.setMessage("");
            networkResponse.setStatus(NetworkResponse.NetworkType.NA.name());
            networkResponse.setResultCode(1001);
        }
        this.webView.callHandler(HybridActionConstants.ACTION_UPDATE_NETWORK, new Gson().toJson(networkResponse), new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.8
            @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
            public void onCallBack(String str) {
                HybridResponse hybridResponse = (HybridResponse) new Gson().fromJson(str, HybridResponse.class);
                Objects.toString(hybridResponse);
                if (hybridResponse.getResultCode() == 0) {
                    return;
                }
                Toast.makeText((Context) HybridWebViewFragment.this.getActivity(), (CharSequence) ("update Network failed" + str), 1).show();
            }
        });
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void setVSRedDotInfo(String str) {
        SharedPreferenceUtility.putString(this.context, HybridActionConstants.ACTION_SET_VS_RED_DOT_INFO, str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void showAccessibilityPopup() {
        AccessibilityUtil.getInstance(requireContext()).showAccessibilityDialog(requireContext(), new AccessibilityUtil.DialogButtonCallback() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.HybridWebViewFragment.11
            @Override // com.disney.wdpro.support.util.AccessibilityUtil.DialogButtonCallback
            public void onNegativeButtonClick() {
                AccessibilityPopupResponse accessibilityPopupResponse = new AccessibilityPopupResponse(true);
                accessibilityPopupResponse.setResultCode(0);
                HybridWebViewFragment.this.onHybridCallBack(HybridActionConstants.ACTION_SHOW_ACCESSIBILITY_POP_UP, accessibilityPopupResponse);
            }
        });
    }

    protected void showNetworkErrorPage() {
        this.networkErrorLayout.setVisibility(0);
        this.webView.setVisibility(4);
        this.loader.setVisibility(8);
    }

    public void showProgressLoader(String str) {
        BridgeWebView bridgeWebView = this.webView;
        if (bridgeWebView == null) {
            return;
        }
        bridgeWebView.setVisibility(4);
        this.loader.setVisibility(0);
        this.networkErrorLayout.setVisibility(8);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void showToast(String str) {
        this.hybridCommonAction.showToast(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void signout() {
        this.zootopiaProvider.logoutSuccess();
        this.hybridCommonAction.signout();
    }

    public void synCookies(Context context, String str, String str2) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.removeSessionCookies(null);
        cookieManager.setCookie(this.environment.getDomain(), REQUEST_COOKIE_PREFIX + str2);
        cookieManager.flush();
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void syncZProfileEditInfo(String str) {
        this.zootopiaProvider.syncZProfileEditInfo(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void transferAccessTokenModel(GetAccessTokenModel getAccessTokenModel) {
        this.accessTokenModel = getAccessTokenModel;
    }

    public void unBindPush() {
        this.profileManager.bindDeviceWithProfile(this.authenticationManager.getUserSwid(), this.loginAccountManager.getPhoneNumber(), this.loginAccountManager.getPhoneNumberPrefix(this.context), this.loginAccountManager.getEmailAddress(), Constants.LOGOUT);
    }

    protected void updateWatermarkVisibility() {
        if (SharedPreferenceUtility.getBoolean(getActivity(), "webview_water_marker", false)) {
            this.watermarkView.setVisibility(0);
        } else {
            this.watermarkView.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void updateZootopiaACP(String str) {
        this.zootopiaProvider.updateZootopiaACP(str);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.HybridListener
    public void updateZootopiaZidInfo(String str) {
        this.zootopiaProvider.updateZootopiaZidInfo(str);
    }
}
