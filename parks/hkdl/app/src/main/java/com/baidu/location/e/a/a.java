package com.baidu.location.e.a;

import android.os.Handler;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private final Map<Integer, Object> a = new ConcurrentHashMap();
    private Handler b;

    /* JADX INFO: renamed from: com.baidu.location.e.a.a$a, reason: collision with other inner class name */
    private static class C0081a {
        private static a a = new a();
    }

    public static a a() {
        return C0081a.a;
    }

    public void b() {
        this.b = new Handler();
    }
}
