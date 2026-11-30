package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.b;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class a {
    static boolean a = false;
    private NAEngine b;

    public boolean a(Context context) {
        a = false;
        this.b = new NAEngine();
        boolean zA = NAEngine.a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            b.a().a("initEngine isEngineSuccess = " + zA);
        }
        if (zA) {
            return zA;
        }
        com.baidu.platform.comapi.e.a.a().a("engine_init_failed");
        return false;
    }

    public boolean b(Context context) {
        boolean zInitLongLinkClient = NAEngine.initLongLinkClient();
        if (zInitLongLinkClient) {
            return zInitLongLinkClient;
        }
        return false;
    }

    public boolean b() {
        a = false;
        return true;
    }

    public void a() {
        if (a) {
            b();
        }
        MessageProxy.destroy();
        NAEngine.c();
        if (this.b != null) {
            this.b = null;
        }
    }
}
