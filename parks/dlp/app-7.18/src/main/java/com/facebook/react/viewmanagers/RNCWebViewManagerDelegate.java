package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.viewmanagers.RNCWebViewManagerInterface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
public class RNCWebViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNCWebViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNCWebViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: setProperty */
    public void kotlinCompat$setProperty(T t, String str, @Nullable Object obj) {
        str.hashCode();
        switch (str) {
            case "allowFileAccessFromFileURLs":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccessFromFileURLs(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "sharedCookiesEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setSharedCookiesEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsPictureInPictureMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsPictureInPictureMediaPlayback(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsProtectedMedia":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsProtectedMedia(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "saveFormDataDisabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setSaveFormDataDisabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "textInteractionEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setTextInteractionEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "injectedJavaScriptBeforeContentLoaded":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoaded(t, obj != null ? (String) obj : null);
                break;
            case "directionalLockEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setDirectionalLockEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "javaScriptEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "messagingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "dataDetectorTypes":
                ((RNCWebViewManagerInterface) this.mViewManager).setDataDetectorTypes(t, (ReadableArray) obj);
                break;
            case "menuItems":
                ((RNCWebViewManagerInterface) this.mViewManager).setMenuItems(t, (ReadableArray) obj);
                break;
            case "incognito":
                ((RNCWebViewManagerInterface) this.mViewManager).setIncognito(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowingReadAccessToURL":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowingReadAccessToURL(t, obj != null ? (String) obj : null);
                break;
            case "overScrollMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setOverScrollMode(t, obj != null ? (String) obj : null);
                break;
            case "scrollEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setScrollEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "keyboardDisplayRequiresUserAction":
                ((RNCWebViewManagerInterface) this.mViewManager).setKeyboardDisplayRequiresUserAction(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "domStorageEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setDomStorageEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsLinkPreview":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsLinkPreview(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "useSharedProcessPool":
                ((RNCWebViewManagerInterface) this.mViewManager).setUseSharedProcessPool(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "textZoom":
                ((RNCWebViewManagerInterface) this.mViewManager).setTextZoom(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "showsVerticalScrollIndicator":
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsVerticalScrollIndicator(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "forceDarkOn":
                ((RNCWebViewManagerInterface) this.mViewManager).setForceDarkOn(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "minimumFontSize":
                ((RNCWebViewManagerInterface) this.mViewManager).setMinimumFontSize(t, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "hideKeyboardAccessoryView":
                ((RNCWebViewManagerInterface) this.mViewManager).setHideKeyboardAccessoryView(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowUniversalAccessFromFileURLs":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowUniversalAccessFromFileURLs(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "mediaCapturePermissionGrantType":
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaCapturePermissionGrantType(t, (String) obj);
                break;
            case "newSource":
                ((RNCWebViewManagerInterface) this.mViewManager).setNewSource(t, (ReadableMap) obj);
                break;
            case "hasOnFileDownload":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnFileDownload(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cacheMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheMode(t, (String) obj);
                break;
            case "pagingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setPagingEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "contentMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentMode(t, (String) obj);
                break;
            case "messagingModuleName":
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingModuleName(t, obj != null ? (String) obj : null);
                break;
            case "hasOnOpenWindowEvent":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnOpenWindowEvent(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "javaScriptCanOpenWindowsAutomatically":
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptCanOpenWindowsAutomatically(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "setDisplayZoomControls":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetDisplayZoomControls(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsFullscreenVideo":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsFullscreenVideo(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "nestedScrollEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setNestedScrollEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "injectedJavaScriptBeforeContentLoadedForMainFrameOnly":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "hasOnScroll":
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnScroll(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "bounces":
                ((RNCWebViewManagerInterface) this.mViewManager).setBounces(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "setSupportMultipleWindows":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetSupportMultipleWindows(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "lackPermissionToDownloadMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).setLackPermissionToDownloadMessage(t, obj != null ? (String) obj : null);
                break;
            case "injectedJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScript(t, obj != null ? (String) obj : null);
                break;
            case "automaticallyAdjustContentInsets":
                ((RNCWebViewManagerInterface) this.mViewManager).setAutomaticallyAdjustContentInsets(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "userAgent":
                ((RNCWebViewManagerInterface) this.mViewManager).setUserAgent(t, obj != null ? (String) obj : null);
                break;
            case "allowsInlineMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsInlineMediaPlayback(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "cacheEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "injectedJavaScriptForMainFrameOnly":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptForMainFrameOnly(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "webviewDebuggingEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setWebviewDebuggingEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "injectedJavaScriptObject":
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptObject(t, obj != null ? (String) obj : null);
                break;
            case "applicationNameForUserAgent":
                ((RNCWebViewManagerInterface) this.mViewManager).setApplicationNameForUserAgent(t, obj != null ? (String) obj : null);
                break;
            case "mixedContentMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setMixedContentMode(t, (String) obj);
                break;
            case "contentInset":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInset(t, (ReadableMap) obj);
                break;
            case "allowsBackForwardNavigationGestures":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsBackForwardNavigationGestures(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowsAirPlayForMediaPlayback":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsAirPlayForMediaPlayback(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "allowFileAccess":
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccess(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "limitsNavigationsToAppBoundDomains":
                ((RNCWebViewManagerInterface) this.mViewManager).setLimitsNavigationsToAppBoundDomains(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "setBuiltInZoomControls":
                ((RNCWebViewManagerInterface) this.mViewManager).setSetBuiltInZoomControls(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "pullToRefreshEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setPullToRefreshEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "refreshControlLightMode":
                ((RNCWebViewManagerInterface) this.mViewManager).setRefreshControlLightMode(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "fraudulentWebsiteWarningEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setFraudulentWebsiteWarningEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "geolocationEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setGeolocationEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "downloadingMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).setDownloadingMessage(t, obj != null ? (String) obj : null);
                break;
            case "basicAuthCredential":
                ((RNCWebViewManagerInterface) this.mViewManager).setBasicAuthCredential(t, (ReadableMap) obj);
                break;
            case "enableApplePay":
                ((RNCWebViewManagerInterface) this.mViewManager).setEnableApplePay(t, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "mediaPlaybackRequiresUserAction":
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaPlaybackRequiresUserAction(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "thirdPartyCookiesEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setThirdPartyCookiesEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "autoManageStatusBarEnabled":
                ((RNCWebViewManagerInterface) this.mViewManager).setAutoManageStatusBarEnabled(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "androidLayerType":
                ((RNCWebViewManagerInterface) this.mViewManager).setAndroidLayerType(t, (String) obj);
                break;
            case "suppressMenuItems":
                ((RNCWebViewManagerInterface) this.mViewManager).setSuppressMenuItems(t, (ReadableArray) obj);
                break;
            case "showsHorizontalScrollIndicator":
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsHorizontalScrollIndicator(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "scalesPageToFit":
                ((RNCWebViewManagerInterface) this.mViewManager).setScalesPageToFit(t, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "decelerationRate":
                ((RNCWebViewManagerInterface) this.mViewManager).setDecelerationRate(t, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case "contentInsetAdjustmentBehavior":
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInsetAdjustmentBehavior(t, (String) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t, str, obj);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* JADX INFO: renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t, String str, @Nullable ReadableArray readableArray) {
        str.hashCode();
        switch (str) {
            case "goBack":
                ((RNCWebViewManagerInterface) this.mViewManager).goBack(t);
                break;
            case "stopLoading":
                ((RNCWebViewManagerInterface) this.mViewManager).stopLoading(t);
                break;
            case "reload":
                ((RNCWebViewManagerInterface) this.mViewManager).reload(t);
                break;
            case "clearCache":
                ((RNCWebViewManagerInterface) this.mViewManager).clearCache(t, readableArray.getBoolean(0));
                break;
            case "goForward":
                ((RNCWebViewManagerInterface) this.mViewManager).goForward(t);
                break;
            case "clearFormData":
                ((RNCWebViewManagerInterface) this.mViewManager).clearFormData(t);
                break;
            case "loadUrl":
                ((RNCWebViewManagerInterface) this.mViewManager).loadUrl(t, readableArray.getString(0));
                break;
            case "clearHistory":
                ((RNCWebViewManagerInterface) this.mViewManager).clearHistory(t);
                break;
            case "requestFocus":
                ((RNCWebViewManagerInterface) this.mViewManager).requestFocus(t);
                break;
            case "postMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).postMessage(t, readableArray.getString(0));
                break;
            case "injectJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).injectJavaScript(t, readableArray.getString(0));
                break;
        }
    }
}
