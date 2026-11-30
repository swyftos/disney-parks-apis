package com.baidu.platform.comapi.c;

import com.baidu.mapsdkplatform.comapi.map.e;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.platform.comapi.util.NetworkUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.j;
import com.baidu.platform.comjni.base.networkdetect.NANetworkDetect;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class b {
    private NANetworkDetect a;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a("netchanged");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.c.b$b, reason: collision with other inner class name */
    private static final class C0120b {
        private static final b a = new b(null);
    }

    /* synthetic */ b(com.baidu.platform.comapi.c.a aVar) {
        this();
    }

    public void b(String str) {
        String netType = SysOSUtil.getInstance().getNetType();
        LogInstrumentation.d("NetworkLogic", "onNetWorkChanged-" + str + ", oldType = " + netType);
        if (str == null || str.equals(netType)) {
            return;
        }
        j.b().submit(new a());
    }

    private b() {
    }

    public static b a() {
        return C0120b.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (e.b() <= 0) {
            return;
        }
        LogInstrumentation.d("NetworkLogic", "NetworkDetect");
        if (this.a == null) {
            this.a = new NANetworkDetect();
        }
        String currentNetMode = NetworkUtil.getCurrentNetMode(JNIInitializer.getCachedContext());
        SysOSUtil.getInstance().updateNetType(currentNetMode);
        if (this.a != null) {
            try {
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.object();
                try {
                    jsonBuilder.key("nettype").value(Integer.parseInt(currentNetMode));
                } catch (NumberFormatException unused) {
                    jsonBuilder.key("nettype").value(-1);
                }
                jsonBuilder.key("telecomtype").value(NetworkUtil.getNetworkOperatorType(JNIInitializer.getCachedContext()));
                jsonBuilder.key("triggerType").value(str);
                jsonBuilder.endObject();
                this.a.a(jsonBuilder.toString());
            } catch (Exception unused2) {
            }
        }
    }
}
