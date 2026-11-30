package com.disney.shanghaidisneyland_goo.wxapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.disney.wdpro.hybrid_framework.hybridactions.profile.bind.WeChatCallbackManager;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import wdpro.disney.com.shdr.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {
    private IWXAPI wxApi;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return JniLib0.cZ(WXEntryActivity.class, this, motionEvent, 4);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, getString(R.string.wechat_app_key));
        this.wxApi = iwxapiCreateWXAPI;
        iwxapiCreateWXAPI.handleIntent(getIntent(), this);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return JniLib0.cZ(WXEntryActivity.class, this, Integer.valueOf(i), keyEvent, 5);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        JniLib0.cV(WXEntryActivity.class, this, intent, 6);
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq baseReq) {
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp baseResp) {
        WeChatCallbackManager.INSTANCE.onResult(baseResp);
        finish();
    }

    @Override // android.app.Activity
    public void onRestart() {
        JniLib0.cV(WXEntryActivity.class, this, 7);
    }

    @Override // android.app.Activity
    public void onResume() {
        JniLib0.cV(WXEntryActivity.class, this, 8);
    }

    @Override // android.app.Activity
    public void onStart() {
        JniLib0.cV(WXEntryActivity.class, this, 9);
    }

    @Override // android.app.Activity
    public void onStop() {
        JniLib0.cV(WXEntryActivity.class, this, 10);
    }
}
