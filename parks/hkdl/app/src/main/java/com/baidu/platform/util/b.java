package com.baidu.platform.util;

import android.text.TextUtils;
import com.baidu.mapapi.http.wrapper.HttpManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    private static volatile b a;
    private final Map<Integer, HttpManager> b = new HashMap();

    private b() {
    }

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    public HttpManager b(int i) {
        if (this.b.containsKey(Integer.valueOf(i))) {
            return this.b.get(Integer.valueOf(i));
        }
        a(i);
        return this.b.get(Integer.valueOf(i));
    }

    private synchronized void a(int i) {
        if (this.b.containsKey(Integer.valueOf(i))) {
            return;
        }
        String str = com.baidu.platform.domain.a.a.get(Integer.valueOf(i));
        String str2 = com.baidu.platform.domain.a.b.get(Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            this.b.put(Integer.valueOf(i), new HttpManager(str, str2));
        }
    }
}
