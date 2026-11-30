package com.disney.wdpro.hybrid_framework.bridge;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.hybrid_framework.di.HybridConfiguration;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponentProvider;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridDeepLinkResponse;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridDeepLinkResponseItem;
import com.disney.wdpro.hybrid_framework.ui.util.LanguageUtil;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@SuppressLint({"SetJavaScriptEnabled"})
public class BridgeWebView extends WebView implements DisneyJSBridge {
    private static final String CUSTOM_USER_AGENT_PREFFIX = ",DISNEY_MOBILE_ANDROID/%1$s,language/%2$s";
    public static final String jsName = "DisneyJSBridge.js";
    private static BridgeWebView preloadWebView;
    private static BridgeWebView webView;
    private static Map<String, BridgeWebView> webViewMap = Maps.newHashMap();
    private Context context;
    private BridgeHandler defaultHandler;

    @Inject
    protected HybridConfiguration hybridConfigProvider;
    private boolean isClosed;
    private boolean isPaymentWebView;
    private Map<String, BridgeHandler> messageHandlers;
    private Map<String, CallBackFunction> responseCallbacks;
    private List<Message> startupMessage;
    private long uniqueId;
    private String userAgent;
    private BridgeWebViewClient webViewClient;

    public interface BridgeWebViewListener {
        void onMessageSend(String str);

        void onPhoneCall(String str);

        void onWebPageFinished();

        void onWebPageLoadError(String str);

        void onWebPageStarted();
    }

    public BridgeWebView(Context context) {
        super(context);
        this.responseCallbacks = new HashMap();
        this.messageHandlers = new HashMap();
        this.defaultHandler = new DefaultHandler();
        this.startupMessage = new ArrayList();
        this.uniqueId = 0L;
        this.context = context;
        init();
    }

    public BridgeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.responseCallbacks = new HashMap();
        this.messageHandlers = new HashMap();
        this.defaultHandler = new DefaultHandler();
        this.startupMessage = new ArrayList();
        this.uniqueId = 0L;
        this.context = context;
        init();
    }

    public BridgeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.responseCallbacks = new HashMap();
        this.messageHandlers = new HashMap();
        this.defaultHandler = new DefaultHandler();
        this.startupMessage = new ArrayList();
        this.uniqueId = 0L;
        this.context = context;
        init();
    }

    private void doSend(String str, String str2, CallBackFunction callBackFunction) {
        Message message = new Message();
        if (!TextUtils.isEmpty(str2)) {
            message.setData(str2);
        }
        if (callBackFunction != null) {
            StringBuilder sb = new StringBuilder();
            long j = this.uniqueId + 1;
            this.uniqueId = j;
            sb.append(j);
            sb.append(BridgeUtil.UNDERLINE_STR);
            sb.append(SystemClock.currentThreadTimeMillis());
            String str3 = String.format(BridgeUtil.CALLBACK_ID_FORMAT, sb.toString());
            this.responseCallbacks.put(str3, callBackFunction);
            message.setCallbackId(str3);
        }
        if (!TextUtils.isEmpty(str)) {
            message.setHandlerName(str);
        }
        queueMessage(message);
    }

    private final PackageInfo getAppPackageInfo() {
        try {
            return this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private void handleDeepLink(String str) {
        HybridDeepLinkResponse hybridDeepLinkResponse = (HybridDeepLinkResponse) new Gson().fromJson(str, HybridDeepLinkResponse.class);
        if (hybridDeepLinkResponse != null) {
            for (HybridDeepLinkResponseItem hybridDeepLinkResponseItem : hybridDeepLinkResponse) {
                if (hybridDeepLinkResponseItem.getData() != null) {
                    String url = hybridDeepLinkResponseItem.getData() != null ? hybridDeepLinkResponseItem.getData().getUrl() : "";
                    if (!TextUtils.isEmpty(url) && (url.toLowerCase().contains("wdpr-shdr://myplan") || url.toLowerCase().contains("wdpr-shdr://mytickets"))) {
                        webView.setClosed(true);
                    }
                }
            }
        }
    }

    private void init() {
        ComponentCallbacks2 application;
        Context context = this.context;
        if (context instanceof Activity) {
            application = ((Activity) context).getApplication();
        } else {
            application = context instanceof Service ? ((Service) context).getApplication() : null;
        }
        ((HybridWebViewComponentProvider) application).getHybridWebViewComponent().inject(this);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        WebSettings settings = getSettings();
        String str = settings.getUserAgentString() + String.format(CUSTOM_USER_AGENT_PREFFIX, Integer.valueOf(AppVersionUtils.getVersionCodeBase(this.context)), LanguageUtil.INSTANCE.getLocalLanguage(this.context));
        this.userAgent = str;
        settings.setUserAgentString(str);
        settings.getUserAgentString();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowFileAccess(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setSavePassword(false);
        WebView.setWebContentsDebuggingEnabled(this.hybridConfigProvider.isWebViewDebuggable());
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        BridgeWebViewClient bridgeWebViewClientGenerateBridgeWebViewClient = generateBridgeWebViewClient();
        this.webViewClient = bridgeWebViewClientGenerateBridgeWebViewClient;
        setWebViewClient(bridgeWebViewClientGenerateBridgeWebViewClient);
    }

    public static BridgeWebView newInstance(Context context) {
        BridgeWebView bridgeWebView = new BridgeWebView(context);
        webView = bridgeWebView;
        return bridgeWebView;
    }

    public static synchronized BridgeWebView newInstance(Context context, String str) {
        try {
            if (preloadWebView == null) {
                preloadWebView = new BridgeWebView(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return preloadWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queueMessage(Message message) {
        List<Message> list = this.startupMessage;
        if (list != null) {
            list.add(message);
        } else {
            dispatchMessage(message);
        }
    }

    public void callHandler(String str, String str2, CallBackFunction callBackFunction) {
        doSend(str, str2, callBackFunction);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        stopLoading();
        removeAllViews();
        clearHistory();
        super.destroy();
    }

    void dispatchMessage(Message message) {
        String str = String.format(BridgeUtil.JS_HANDLE_MESSAGE_FROM_JAVA, message.toJson().replaceAll("(\\\\)([^utrn])", "\\\\\\\\$1$2").replaceAll("(?<=[^\\\\])(\")", "\\\\\""));
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            JSHookAop.loadUrl(this, str);
            NBSWebLoadInstrument.loadUrl((View) this, str);
        }
    }

    void flushMessageQueue() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl(BridgeUtil.JS_FETCH_QUEUE_FROM_JAVA, new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.1
                @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
                public void onCallBack(String str) {
                    List<Message> arrayList;
                    try {
                        arrayList = Message.toArrayList(str);
                    } catch (Exception unused) {
                        arrayList = null;
                    }
                    int size = arrayList != null ? arrayList.size() : 0;
                    if (size == 0) {
                        return;
                    }
                    for (int i = 0; i < size; i++) {
                        Message message = arrayList.get(i);
                        String responseId = message.getResponseId();
                        if (TextUtils.isEmpty(responseId)) {
                            final String callbackId = message.getCallbackId();
                            CallBackFunction callBackFunction = !TextUtils.isEmpty(callbackId) ? new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.1.1
                                @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
                                public void onCallBack(String str2) {
                                    Message message2 = new Message();
                                    message2.setResponseId(callbackId);
                                    message2.setResponseData(str2);
                                    BridgeWebView.this.queueMessage(message2);
                                }
                            } : new CallBackFunction() { // from class: com.disney.wdpro.hybrid_framework.bridge.BridgeWebView.1.2
                                @Override // com.disney.wdpro.hybrid_framework.bridge.CallBackFunction
                                public void onCallBack(String str2) {
                                }
                            };
                            BridgeHandler bridgeHandler = !TextUtils.isEmpty(message.getHandlerName()) ? (BridgeHandler) BridgeWebView.this.messageHandlers.get(message.getHandlerName()) : BridgeWebView.this.defaultHandler;
                            if (bridgeHandler != null) {
                                bridgeHandler.handler(message.getData(), callBackFunction);
                            }
                        } else {
                            ((CallBackFunction) BridgeWebView.this.responseCallbacks.get(responseId)).onCallBack(message.getResponseData());
                            BridgeWebView.this.responseCallbacks.remove(responseId);
                        }
                    }
                }
            });
        }
    }

    protected BridgeWebViewClient generateBridgeWebViewClient() {
        return new BridgeWebViewClient(this);
    }

    public List<Message> getStartupMessage() {
        return this.startupMessage;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    void handlerReturnData(String str) {
        String functionFromReturnUrl = BridgeUtil.getFunctionFromReturnUrl(str);
        CallBackFunction callBackFunction = this.responseCallbacks.get(functionFromReturnUrl);
        String dataFromReturnUrl = BridgeUtil.getDataFromReturnUrl(str);
        handleDeepLink(dataFromReturnUrl);
        if (callBackFunction != null) {
            callBackFunction.onCallBack(dataFromReturnUrl);
            this.responseCallbacks.remove(functionFromReturnUrl);
        }
    }

    public boolean isClosed() {
        return this.isClosed;
    }

    public boolean isPaymentWebView() {
        return this.isPaymentWebView;
    }

    public boolean isPreloadUrl(String str) {
        Map<String, BridgeWebView> map = webViewMap;
        return (map == null || map.get(str) == null) ? false : true;
    }

    public void loadUrl(String str, CallBackFunction callBackFunction) {
        JSHookAop.loadUrl(this, str);
        NBSWebLoadInstrument.loadUrl((View) this, str);
        this.responseCallbacks.put(BridgeUtil.parseFunctionName(str), callBackFunction);
    }

    public void registerHandler(String str, BridgeHandler bridgeHandler) {
        if (bridgeHandler != null) {
            this.messageHandlers.put(str, bridgeHandler);
        }
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.DisneyJSBridge
    public void send(String str) {
        send(str, null);
    }

    @Override // com.disney.wdpro.hybrid_framework.bridge.DisneyJSBridge
    public void send(String str, CallBackFunction callBackFunction) {
        doSend(null, str, callBackFunction);
    }

    public void setBridgeWebViewListener(BridgeWebViewListener bridgeWebViewListener) {
        this.webViewClient.setBridgeWebViewListener(bridgeWebViewListener);
    }

    public void setClosed(boolean z) {
        this.isClosed = z;
    }

    public void setDefaultHandler(BridgeHandler bridgeHandler) {
        this.defaultHandler = bridgeHandler;
    }

    public void setIsPaymentWebView(boolean z) {
        this.isPaymentWebView = z;
    }

    public void setMediaPlaybackRequiresUserGestureStatus(boolean z) {
        getSettings().setMediaPlaybackRequiresUserGesture(z);
    }

    public void setPaymentWebViewListener(BridgeWebViewClient.PaymentWebViewListener paymentWebViewListener) {
        this.webViewClient.setPaymentWebViewListener(paymentWebViewListener);
    }

    public void setPostHeaderData(String str, String str2) {
        this.webViewClient.setPostHeaderData(str, str2);
    }

    public void setStartupMessage(List<Message> list) {
        this.startupMessage = list;
    }
}
