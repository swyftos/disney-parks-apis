package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f11100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11101b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11102c = 0;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a0 f11103a = new a0();
    }

    class b extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f11104o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private String f11105p = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f11106q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f11107r = 0;

        public b() {
            ((com.baidu.location.e.g) this).g = new HashMap();
        }

        public void a() {
            String strC = com.baidu.location.e.c.a().c();
            if (strC != null) {
                strC = strC + "&gnsst=" + this.f11107r;
            }
            String strA = p.a().a(strC);
            String strReplaceAll = !TextUtils.isEmpty(strA) ? strA.trim().replaceAll("\r|\n", "") : "null";
            String strA2 = p.a().a(this.f11105p);
            String strReplaceAll2 = TextUtils.isEmpty(strA2) ? "null" : strA2.trim().replaceAll("\r|\n", "");
            try {
                ((com.baidu.location.e.g) this).g.put("info", URLEncoder.encode(strReplaceAll, "utf-8"));
                ((com.baidu.location.e.g) this).g.put("enl", URLEncoder.encode(strReplaceAll2, "utf-8"));
            } catch (Exception unused) {
            }
        }

        public boolean b() {
            return this.f11104o;
        }

        public void a(String str, long j6) {
            if (this.f11104o) {
                return;
            }
            this.f11104o = true;
            this.f11105p = str;
            this.f11107r = j6;
            ExecutorService executorServiceC = z.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.e.e.h);
            } else {
                b(com.baidu.location.e.e.h);
            }
        }

        public void a(boolean z6) {
            if (z6 && ((com.baidu.location.e.g) this).e != null) {
                try {
                    new JSONObject(((com.baidu.location.e.g) this).e);
                    this.f11106q = true;
                } catch (Throwable unused) {
                }
            }
            Map map = ((com.baidu.location.e.g) this).g;
            if (map != null) {
                map.clear();
            }
            this.f11104o = false;
        }
    }

    public static a0 a() {
        return a.f11103a;
    }

    public void b() {
        ArrayList<String> arrayListB;
        if (this.f11101b == 0 || Math.abs(System.currentTimeMillis() - this.f11101b) >= 20000) {
            return;
        }
        if (this.f11100a == null) {
            this.f11100a = new b();
        }
        b bVar = this.f11100a;
        if (bVar == null || bVar.b() || (arrayListB = v.a().b()) == null || arrayListB.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListB.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i6++;
            if (i6 != arrayListB.size()) {
                stringBuffer.append(";");
            }
        }
        this.f11100a.a(stringBuffer.toString(), this.f11102c);
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j6) {
        v.a().a(gnssNavigationMessage, j6);
        this.f11101b = System.currentTimeMillis();
        this.f11102c = j6;
    }
}
