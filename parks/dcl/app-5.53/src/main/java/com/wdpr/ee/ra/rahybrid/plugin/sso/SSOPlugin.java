package com.wdpr.ee.ra.rahybrid.plugin.sso;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.CallbackHandler;
import com.wdpr.ee.ra.rahybrid.WebMessageSender;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.CookieInjectable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.HTTPHeaderInjectable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable;
import com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import com.wdpr.ee.ra.rahybrid.util.PluginUtil;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.UnsupportedEncodingException;
import java.net.HttpCookie;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class SSOPlugin extends Plugin implements CookieInjectable, HTTPHeaderInjectable, NavigationActionDecidable, WebMessageSendable, WebMessageReceivable {
    private List<HttpCookie> cookieList;
    private SimpleDateFormat dateFormat;
    private EntryPointsConfig entryPointsConfig;
    private GetOneIDAccessTokenForSSOListener getOneIDAccessTokenForSSOListener;
    private Map<String, String> httpHeaderList;
    private String jwt;
    private String jwtCookieName;
    private String loginURLRegEx;
    private WebMessageSender messageSender;
    private String replaceReturnUrlKey;
    private RequestTokenForSSOListener requestTokenForSSOListener;
    private List<SSOTokenUpdateListener> ssoTokenUpdateListeners;
    private String tokenURL;

    public interface GetOneIDAccessTokenForSSOListener {
        void getOneIDAccessTokenForSSO(GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener);
    }

    public interface GetOneIDAccessTokenReadyForSSOListener {
        void onOneIDAccessTokenReadyForSSO(String str, String str2);
    }

    public interface RequestTokenForSSOListener {
        void requestTokenForSSO(RequestTokenReadyForSSOListener requestTokenReadyForSSOListener);
    }

    public interface RequestTokenReadyForSSOListener {
        void onJWTReadyForSSO(String str);
    }

    public interface SSOTokenUpdateListener {
        void onTokenUpdateFailure(SSOPlugin sSOPlugin, String str);

        void onTokenUpdateReady(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig);

        void onTokenUpdateSuccess(SSOPlugin sSOPlugin, EntryPointsConfig entryPointsConfig);
    }

    public SSOPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        this.ssoTokenUpdateListeners = new LinkedList();
        this.cookieList = new ArrayList();
        this.httpHeaderList = new HashMap();
        if (pluginConfig == null || pluginConfig.getConfig() == null) {
            return;
        }
        Map<String, Object> config = pluginConfig.getConfig();
        this.tokenURL = PluginUtil.getConfigString(config, "tokenUrl");
        this.loginURLRegEx = PluginUtil.getConfigString(config, "loginUrlRegEx");
        this.replaceReturnUrlKey = PluginUtil.getConfigString(config, "replaceReturnUrlKey");
        this.jwtCookieName = PluginUtil.getConfigString(config, "jwtCookieName");
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
    }

    public void setRequestTokenForSSOListener(RequestTokenForSSOListener requestTokenForSSOListener) {
        this.requestTokenForSSOListener = requestTokenForSSOListener;
    }

    public void setGetOneIdAccessTokenForSSOListener(GetOneIDAccessTokenForSSOListener getOneIDAccessTokenForSSOListener) {
        this.getOneIDAccessTokenForSSOListener = getOneIDAccessTokenForSSOListener;
    }

    public void addSSOTokenUpdateListener(SSOTokenUpdateListener sSOTokenUpdateListener) {
        this.ssoTokenUpdateListeners.add(sSOTokenUpdateListener);
    }

    public String getJwt() {
        return this.jwt;
    }

    public void setEntryPointsConfig(EntryPointsConfig entryPointsConfig) {
        if (entryPointsConfig == null) {
            notifyErrorToSSOTokenUpdateListeners(Constants.getSSOErrorCode("setEntryPointsConfig(): entryPointsConfig is null"));
        }
        this.entryPointsConfig = entryPointsConfig;
    }

    public void requestToken() {
        RequestTokenForSSOListener requestTokenForSSOListener = this.requestTokenForSSOListener;
        if (requestTokenForSSOListener == null) {
            RAHybridLog.e("SSOPlugin", "requestTokenForSSOListener is null");
            notifyErrorToSSOTokenUpdateListeners(Constants.getSSOErrorCode("RequestTokenForSSOListener not set"));
        } else {
            requestTokenForSSOListener.requestTokenForSSO(new RequestTokenReadyForSSOListener() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.1
                @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.RequestTokenReadyForSSOListener
                public void onJWTReadyForSSO(String str) {
                    SSOPlugin.this.setCookiesIfJWTNotNullAndNotifySuccess(str);
                }
            });
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.Plugin
    public String getId() {
        return "SSOPlugin";
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.CookieInjectable
    public List<HttpCookie> getCookies() {
        return this.cookieList;
    }

    public void setCookies(List<HttpCookie> list) {
        this.cookieList.clear();
        if (list != null) {
            this.cookieList.addAll(list);
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.HTTPHeaderInjectable
    public Map<String, String> getHTTPHeaders() {
        return this.httpHeaderList;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable
    public int decidePolicy(String str) {
        String str2;
        RAHybridLog.d("SSOPlugin", "decidePolicy() loginUrl : " + str);
        if (str == null || str.length() == 0 || (str2 = this.loginURLRegEx) == null || !str.matches(str2)) {
            return 1;
        }
        this.jwt = null;
        if (TextUtils.isEmpty(this.replaceReturnUrlKey)) {
            this.entryPointsConfig.setStartUrl(str);
        } else {
            String strReplace = str.replace(this.replaceReturnUrlKey, "");
            try {
                this.entryPointsConfig.setStartUrl(URLDecoder.decode(strReplace, "UTF-8"));
            } catch (UnsupportedEncodingException e) {
                RAHybridLog.e("SSOPlugin", "Failed to decode login callback url, " + strReplace, e);
                this.entryPointsConfig.setStartUrl(str);
            }
        }
        notifyReadyToSSOTokenUpdateListeners();
        requestToken();
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCookiesIfJWTNotNullAndNotifySuccess(final String str) {
        runOnUIThread(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SSOPlugin.m1290$r8$lambda$ySL6XQgCZTeYLpCGAgkucALwo(this.f$0, str);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$ySL6XQgCZTeYLpCGAgkuc-AL-wo, reason: not valid java name */
    public static /* synthetic */ void m1290$r8$lambda$ySL6XQgCZTeYLpCGAgkucALwo(SSOPlugin sSOPlugin, String str) {
        sSOPlugin.getClass();
        if (!TextUtils.isEmpty(str)) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, 1800);
            String str2 = sSOPlugin.dateFormat.format(calendar.getTime());
            ArrayList arrayList = new ArrayList();
            if (TextUtils.isEmpty(sSOPlugin.jwtCookieName)) {
                arrayList.add(new HttpCookie("pep_jwt_token", str));
            } else {
                arrayList.add(new HttpCookie(sSOPlugin.jwtCookieName, str));
            }
            arrayList.add(new HttpCookie("SESSION_TIMEOUT", str2));
            sSOPlugin.setCookies(arrayList);
            sSOPlugin.notifySuccessToSSOTokenUpdateListeners();
            return;
        }
        RAHybridLog.e("SSOPlugin", "JWT value is null or empty");
        sSOPlugin.notifyErrorToSSOTokenUpdateListeners(Constants.getSSOErrorCode("JWT value is null or empty"));
    }

    private void notifyReadyToSSOTokenUpdateListeners() {
        runOnUIThread(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SSOPlugin.m1288$r8$lambda$5wAp5XMj4XiEW76d6wI_UB4Y(this.f$0);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$5wAp5XMj4XiE-W76d6-wI_U-B4Y, reason: not valid java name */
    public static /* synthetic */ void m1288$r8$lambda$5wAp5XMj4XiEW76d6wI_UB4Y(SSOPlugin sSOPlugin) {
        Iterator<SSOTokenUpdateListener> it = sSOPlugin.ssoTokenUpdateListeners.iterator();
        while (it.hasNext()) {
            it.next().onTokenUpdateReady(sSOPlugin, sSOPlugin.entryPointsConfig);
        }
    }

    public void notifySuccessToSSOTokenUpdateListeners() {
        runOnUIThread(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SSOPlugin.m1289$r8$lambda$i6eJte9LCfNOmL3s9yK_H7YAQU(this.f$0);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$i6-eJte9LCfNOmL3s9yK_H7YAQU, reason: not valid java name */
    public static /* synthetic */ void m1289$r8$lambda$i6eJte9LCfNOmL3s9yK_H7YAQU(SSOPlugin sSOPlugin) {
        Iterator<SSOTokenUpdateListener> it = sSOPlugin.ssoTokenUpdateListeners.iterator();
        while (it.hasNext()) {
            it.next().onTokenUpdateSuccess(sSOPlugin, sSOPlugin.entryPointsConfig);
        }
    }

    private void notifyErrorToSSOTokenUpdateListeners(final String str) {
        runOnUIThread(new Runnable() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SSOPlugin.$r8$lambda$LUCklbfdUwL8b5_QKhYIq2DsmSA(this.f$0, str);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$LUCklbfdUwL8b5_QKhYIq2DsmSA(SSOPlugin sSOPlugin, String str) {
        Iterator<SSOTokenUpdateListener> it = sSOPlugin.ssoTokenUpdateListeners.iterator();
        while (it.hasNext()) {
            it.next().onTokenUpdateFailure(sSOPlugin, str);
        }
    }

    private void runOnUIThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }

    public void sendOneIDTokenData(String str, String str2) {
        WebMessageSender webMessageSender = this.messageSender;
        if (webMessageSender != null) {
            webMessageSender.send("sendTokenData", new String[]{str, str2});
        }
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageSendable
    public void setMessageSender(WebMessageSender webMessageSender) {
        this.messageSender = webMessageSender;
    }

    @Override // com.wdpr.ee.ra.rahybrid.plugin.capabilities.WebMessageReceivable
    public Map<String, CallbackHandler> getWebMessageHandlers() {
        HashMap map = new HashMap();
        map.put("getTokenData", new CallbackHandler<String>() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.2
            @Override // com.wdpr.ee.ra.rahybrid.CallbackHandler
            public void onMessage(String str, String str2) {
                RAHybridLog.d("SSOPlugin", "Received message from Web for Guest Access Token.");
                if (SSOPlugin.this.getOneIDAccessTokenForSSOListener != null) {
                    SSOPlugin.this.getOneIDAccessTokenForSSOListener.getOneIDAccessTokenForSSO(new GetOneIDAccessTokenReadyForSSOListener() { // from class: com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.2.1
                        @Override // com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin.GetOneIDAccessTokenReadyForSSOListener
                        public void onOneIDAccessTokenReadyForSSO(String str3, String str4) {
                            SSOPlugin.this.sendOneIDTokenData(str3, str4);
                        }
                    });
                } else {
                    RAHybridLog.e("SSOPlugin", "Native app hasn't implemented getOneIDAccessTokenForSSOListener");
                    SSOPlugin.this.sendOneIDTokenData(null, null);
                }
            }
        });
        return map;
    }
}
