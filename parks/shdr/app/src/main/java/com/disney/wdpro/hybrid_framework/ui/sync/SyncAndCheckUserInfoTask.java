package com.disney.wdpro.hybrid_framework.ui.sync;

import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewApiClient;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.Bus;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class SyncAndCheckUserInfoTask implements Runnable {
    private static final String PHP_SESSION_ID_COOKIE_KEY = "PHPSESSID=";
    private static final String SERVER_RESPONSE_COOKIE_HEADER_KEY = "Set-Cookie";
    private Bus bus;
    private HybridWebViewApiClient hybridWebViewApiClient;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private UserInfoCookieSetRequest userInfoCookieSetRequest;

    public SyncAndCheckUserInfoTask(UserInfoCookieSetRequest userInfoCookieSetRequest, HybridWebViewApiClient hybridWebViewApiClient, Bus bus) {
        this.userInfoCookieSetRequest = userInfoCookieSetRequest;
        this.bus = bus;
        this.hybridWebViewApiClient = hybridWebViewApiClient;
    }

    private String parseServerCookieFromHeader(Response response) {
        List<String> header;
        if (response == null || response.getHeader("Set-Cookie") == null || (header = response.getHeader("Set-Cookie")) == null || header.size() <= 0) {
            return "";
        }
        for (String str : header) {
            if (str.contains(PHP_SESSION_ID_COOKIE_KEY)) {
                return str.substring(0, str.indexOf(Constants.SEMICOLON_STRING)).replace(PHP_SESSION_ID_COOKIE_KEY, "");
            }
        }
        return "";
    }

    private void postEvent(Handler handler, final Object obj, final Bus bus) {
        handler.post(new Runnable() { // from class: com.disney.wdpro.hybrid_framework.ui.sync.SyncAndCheckUserInfoTask.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                bus.post(obj);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Handler handler = new Handler(Looper.getMainLooper());
        UserInfoCookieSetEvent userInfoCookieSetEvent = new UserInfoCookieSetEvent();
        try {
            Response responseSyncAndCheckUserInfo = this.hybridWebViewApiClient.syncAndCheckUserInfo(this.userInfoCookieSetRequest);
            userInfoCookieSetEvent.setResult(true);
            userInfoCookieSetEvent.setCookie(parseServerCookieFromHeader(responseSyncAndCheckUserInfo));
        } catch (Exception e) {
            userInfoCookieSetEvent.setException(e);
            userInfoCookieSetEvent.setResult(false);
        }
        postEvent(handler, userInfoCookieSetEvent, this.bus);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
