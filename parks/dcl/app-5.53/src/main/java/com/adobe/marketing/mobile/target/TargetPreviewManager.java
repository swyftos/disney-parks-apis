package com.adobe.marketing.mobile.target;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Base64;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.Networking;
import com.adobe.marketing.mobile.services.ui.FloatingButton;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.util.DefaultPresentationUtilityProvider;
import com.adobe.marketing.mobile.util.StreamUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.adobe.marketing.mobile.util.URLBuilder;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Instrumented
class TargetPreviewManager {
    static final String CHARSET_UTF_8 = "UTF-8";
    private static final String CLASS_NAME = "TargetPreviewManager";
    private String clientCode;
    private final Context context;
    protected String endPoint;
    private Boolean fetchingWebView = Boolean.FALSE;
    protected Presentable<FloatingButton> floatingButtonPresentable;
    private final Networking networkService;
    protected String previewParams;
    protected String restartUrl;
    protected String token;
    private final UIService uiService;
    private final UriOpening uriService;
    protected String webViewHtml;

    TargetPreviewManager(Networking networking, UIService uIService, UriOpening uriOpening, Context context) {
        this.networkService = networking;
        this.uiService = uIService;
        this.uriService = uriOpening;
        this.context = context;
    }

    protected String getPreviewParameters() {
        return this.previewParams;
    }

    protected String getPreviewToken() {
        return this.token;
    }

    protected void setRestartDeepLink(String str) {
        this.restartUrl = str;
    }

    protected void enterPreviewModeWithDeepLinkParams(String str, String str2) {
        if (this.networkService == null) {
            Log.warning("Target", CLASS_NAME, "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, NetworkServices is not available.", new Object[0]);
            return;
        }
        if (this.uiService == null) {
            Log.warning("Target", CLASS_NAME, "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UIService is not available.", new Object[0]);
            return;
        }
        if (this.uriService == null) {
            Log.warning("Target", CLASS_NAME, "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UriOpening is not available.", new Object[0]);
            return;
        }
        this.clientCode = str;
        if (StringUtils.isNullOrEmpty(str2)) {
            Log.warning("Target", CLASS_NAME, "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode with empty/invalid url", new Object[0]);
            return;
        }
        try {
            Map<String, String> mapExtractQueryParameters = TargetUtils.extractQueryParameters(URI.create(str2).getRawQuery());
            if (TargetUtils.isNullOrEmpty(mapExtractQueryParameters)) {
                Log.warning("Target", CLASS_NAME, String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode. Cannot retrieve preview token from provided deeplink : %s", str2), new Object[0]);
            } else if (setupTargetPreviewParameters(mapExtractQueryParameters)) {
                createAndShowFloatingButton();
                fetchWebView();
            }
        } catch (IllegalArgumentException e) {
            Log.warning("Target", CLASS_NAME, String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, Invalid deep link provided, %s. Error (%s)", str2, e.getMessage()), new Object[0]);
        }
    }

    protected void previewConfirmedWithUrl(Presentable<InAppMessage> presentable, String str) {
        presentable.dismiss();
        try {
            URI uriCreate = URI.create(str);
            if (!"adbinapp".equals(uriCreate.getScheme())) {
                Log.debug("Target", CLASS_NAME, "previewConfirmedWithUrl - Provided deeplink scheme is not equal to the target scheme", new Object[0]);
                return;
            }
            String host = uriCreate.getHost();
            if ("cancel".equals(host)) {
                resetTargetPreviewProperties();
                return;
            }
            if ("confirm".equals(host)) {
                String rawQuery = uriCreate.getRawQuery();
                Map<String, String> mapExtractQueryParameters = TargetUtils.extractQueryParameters(rawQuery);
                if (TargetUtils.isNullOrEmpty(mapExtractQueryParameters)) {
                    Log.warning("Target", CLASS_NAME, String.format("previewConfirmedWithUrl - Target Preview URL does not have preview query parameter : URL : %s", rawQuery), new Object[0]);
                    return;
                }
                String str2 = mapExtractQueryParameters.get("at_preview_params");
                try {
                    if (!StringUtils.isNullOrEmpty(str2)) {
                        this.previewParams = URLDecoder.decode(str2, CHARSET_UTF_8);
                    }
                } catch (UnsupportedEncodingException e) {
                    Log.error("Target", CLASS_NAME, "Unable to URL decode the preview parameters, Error %s", new Object[]{e});
                }
                if (StringUtils.isNullOrEmpty(this.restartUrl)) {
                    Log.debug("Target", CLASS_NAME, "previewConfirmedWithUrl - Empty Preview restart url", new Object[0]);
                } else {
                    if (this.uriService.openUri(this.restartUrl)) {
                        return;
                    }
                    Log.debug("Target", CLASS_NAME, "previewConfirmedWithUrl - Failed to load given preview restart url %s", new Object[]{this.restartUrl});
                }
            }
        } catch (Exception unused) {
            Log.debug("Target", CLASS_NAME, "previewConfirmedWithUrl - Invalid URL obtained from Target Preview Message %s", new Object[]{str});
        }
    }

    protected void fetchWebView() {
        if (this.fetchingWebView.booleanValue()) {
            Log.debug("Target", CLASS_NAME, "fetchWebView - TargetPreview was already initialized. Fetching webView in progress.", new Object[0]);
            return;
        }
        this.fetchingWebView = Boolean.TRUE;
        String urlForTargetPreviewRequest = getUrlForTargetPreviewRequest();
        Log.debug("Target", CLASS_NAME, "fetchWebView - Sending preview request to url %s", new Object[]{urlForTargetPreviewRequest});
        HashMap map = new HashMap();
        map.put("Accept", "text/html");
        map.put("Content-Type", "application/x-www-form-urlencoded");
        this.networkService.connectAsync(new NetworkRequest(urlForTargetPreviewRequest, HttpMethod.GET, (byte[]) null, map, 2, 2), new NetworkCallback() { // from class: com.adobe.marketing.mobile.target.TargetPreviewManager$$ExternalSyntheticLambda0
            public final void call(HttpConnecting httpConnecting) {
                TargetPreviewManager.$r8$lambda$75WwIwWs_tGlaStlNvXSNQ7t00A(this.f$0, httpConnecting);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$75WwIwWs_tGlaStlNvXSNQ7t00A(TargetPreviewManager targetPreviewManager, HttpConnecting httpConnecting) {
        targetPreviewManager.getClass();
        if (httpConnecting == null) {
            Log.error("Target", CLASS_NAME, "Target Preview unable to open connect to fetch webview", new Object[0]);
            targetPreviewManager.fetchingWebView = Boolean.FALSE;
            return;
        }
        if (httpConnecting.getResponseCode() == 200) {
            String asString = StreamUtils.readAsString(httpConnecting.getInputStream());
            if (!StringUtils.isNullOrEmpty(asString)) {
                targetPreviewManager.webViewHtml = asString;
                Log.debug("Target", CLASS_NAME, "Successfully fetched webview for preview mode, response body %s", new Object[]{asString});
                targetPreviewManager.createAndShowMessage();
            }
        } else {
            Log.error("Target", CLASS_NAME, String.format("Failed to fetch preview webview with connection status %s, response body %s", Integer.valueOf(httpConnecting.getResponseCode()), httpConnecting.getResponseMessage()), new Object[0]);
        }
        httpConnecting.close();
        targetPreviewManager.fetchingWebView = Boolean.FALSE;
    }

    protected void resetTargetPreviewProperties() {
        this.token = null;
        this.webViewHtml = null;
        this.endPoint = null;
        this.restartUrl = null;
        this.previewParams = null;
        Presentable<FloatingButton> presentable = this.floatingButtonPresentable;
        if (presentable != null) {
            presentable.dismiss();
            this.floatingButtonPresentable = null;
        }
    }

    private boolean setupTargetPreviewParameters(Map<String, String> map) {
        try {
            String str = map.get("at_preview_endpoint");
            if (!StringUtils.isNullOrEmpty(str)) {
                this.endPoint = URLDecoder.decode(str, CHARSET_UTF_8);
            } else {
                Log.debug("Target", CLASS_NAME, "setupTargetPreviewParameters - Using the Default endpoint", new Object[0]);
                this.endPoint = "hal.testandtarget.omniture.com";
            }
        } catch (UnsupportedEncodingException e) {
            Log.debug("Target", CLASS_NAME, "Decode error while extracting preview endpoint, Error %s", new Object[]{e});
        }
        try {
            String str2 = map.get("at_preview_token");
            if (!StringUtils.isNullOrEmpty(str2)) {
                this.token = URLDecoder.decode(str2, CHARSET_UTF_8);
                return true;
            }
        } catch (UnsupportedEncodingException e2) {
            Log.debug("Target", CLASS_NAME, "Decode error while extracting preview token, Error %s", new Object[]{e2});
        }
        return false;
    }

    private void createAndShowFloatingButton() {
        if (this.floatingButtonPresentable != null) {
            Log.debug("Target", CLASS_NAME, "createAndShowFloatingButton - Floating button already exists", new Object[0]);
            return;
        }
        AssetManager assets = this.context.getAssets();
        if (assets == null) {
            Log.debug("Target", CLASS_NAME, "createAndShowFloatingButton - Unable to instantiate the floating button for target preview, cannot find button image", new Object[0]);
            return;
        }
        try {
            Presentable<FloatingButton> presentableCreate = this.uiService.create(new FloatingButton(new FloatingButtonSettings.Builder().initialGraphic(BitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(Base64.decode(StreamUtils.readAsString(assets.open("encoded_button_image.txt")), 0)))).build(), new TargetPreviewButtonEventListener(this)), new DefaultPresentationUtilityProvider());
            this.floatingButtonPresentable = presentableCreate;
            presentableCreate.show();
        } catch (Exception e) {
            Log.debug("Target", CLASS_NAME, "createAndShowFloatingButton - Unable to instantiate the floating button for target preview %s", new Object[]{e.getMessage()});
        }
    }

    private void createAndShowMessage() {
        try {
            this.uiService.create(new InAppMessage(new InAppMessageSettings.Builder().content(this.webViewHtml).backgroundColor("#FFFFFFF").backdropOpacity(1.0f).build(), new TargetPreviewFullscreenEventListener(this)), new DefaultPresentationUtilityProvider()).show();
        } catch (Exception e) {
            Log.debug("Target", CLASS_NAME, "createAndShowMessage - Unable to instantiate the full screen message for target preview %s", new Object[]{e.getMessage()});
        }
    }

    private String getUrlForTargetPreviewRequest() {
        return new URLBuilder().enableSSL(true).setServer(this.endPoint).addPath("ui").addPath("admin").addPath(this.clientCode).addPath("preview").addQueryParameter("token", this.token).build();
    }
}
