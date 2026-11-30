package com.baidu.mapsdkplatform.comapi.commonutils;

import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.util.j;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    private static boolean a = true;
    private static boolean b = false;

    class a implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        a(c cVar, String str, String str2) {
            this.a = cVar;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NAEngine.a(this.a.ordinal(), this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.commonutils.b$b, reason: collision with other inner class name */
    private enum EnumC0095b {
        eMonitorConsole(1),
        eMonitorNative(2),
        eMonitorNet(4);

        private int e;

        EnumC0095b(int i) {
            this.e = i;
        }

        public int a() {
            return this.e;
        }
    }

    public enum c {
        eNone,
        eMonitorVerbose,
        eMonitorDebug,
        eMonitorInfo,
        eMonitorWarn,
        eMonitorError,
        eMonitorRealTime
    }

    private static class d {
        private static final b a = new b(null);
    }

    public enum e {
        SDK_MAP,
        Net,
        Engine
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    public static b a() {
        return d.a;
    }

    private void d() {
        NAEngine.a(new String[]{e.SDK_MAP.name(), e.Engine.name()});
    }

    public void b() {
        boolean zIsMapLogEnable = OpenLogUtil.isMapLogEnable();
        a = zIsMapLogEnable;
        if (!zIsMapLogEnable || b) {
            return;
        }
        String mapLogFilePath = OpenLogUtil.getMapLogFilePath();
        if (TextUtils.isEmpty(mapLogFilePath)) {
            mapLogFilePath = SysOSUtil.getInstance().getExternalFilesDir();
        }
        NAEngine.a(false);
        NAEngine.a(mapLogFilePath);
        NAEngine.b(EnumC0095b.eMonitorNative.a());
        NAEngine.a(c.eMonitorError.ordinal());
        d();
        NAEngine.a(true);
        b = true;
    }

    public void c() {
        if (a && b) {
            b = false;
            a = false;
            NAEngine.a(false);
        }
    }

    private b() {
    }

    public void a(String str) {
        a(c.eMonitorRealTime, e.SDK_MAP.name(), str);
    }

    private void a(c cVar, String str, String str2) {
        if (a) {
            j.b().submit(new a(cVar, str, str2));
        }
    }
}
