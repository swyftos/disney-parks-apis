package com.disney.wdpro.hybrid_framework.hybridactions.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.activity.ComponentActivity;
import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridAction;
import com.disney.wdpro.hybrid_framework.model.response.base.HybridResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class RouteHybridAction implements HybridAction {

    class RouteData {
        String url;

        RouteData() {
        }
    }

    private boolean isEmptyForData(String str, CallBackFunction callBackFunction) {
        if (!TextUtils.isEmpty(str)) {
            return false;
        }
        HybridResponse hybridResponse = new HybridResponse();
        hybridResponse.setResultCode(1001);
        hybridResponse.setMessage("param is empty");
        callBackFunction.onCallBack(new Gson().toJson(hybridResponse));
        return true;
    }

    private boolean isNavigateToHomeTab(String str) {
        return str.contains("tabbar?path=");
    }

    @Override // com.disney.wdpro.hybrid_framework.hybridactions.HybridAction
    public void onAction(HybridListener hybridListener, String str, CallBackFunction callBackFunction) {
        if (isEmptyForData(str, callBackFunction)) {
            return;
        }
        RouteData routeData = (RouteData) new Gson().fromJson(str, RouteData.class);
        String strDecode = "";
        if (isEmptyForData(routeData == null ? "" : routeData.url, callBackFunction)) {
            return;
        }
        Intent intent = new Intent((Context) hybridListener.getHybridActivity(), (Class<?>) DeepLinkDispatcherActivity.class);
        try {
            strDecode = URLDecoder.decode(routeData.url, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(strDecode)) {
            return;
        }
        intent.setData(Uri.parse(strDecode));
        ComponentActivity hybridActivity = hybridListener.getHybridActivity();
        hybridActivity.startActivity(intent);
        if ((hybridActivity instanceof HybridWebViewActivity) && isNavigateToHomeTab(strDecode)) {
            hybridActivity.finish();
        }
    }
}
