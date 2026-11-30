package com.baidu.platform.domain;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static final Map<Integer, String> a = new C0127a();
    public static final Map<Integer, String> b = new b();

    /* JADX INFO: renamed from: com.baidu.platform.domain.a$a, reason: collision with other inner class name */
    static class C0127a extends HashMap<Integer, String> {
        C0127a() {
            put(1, "https://api.map.baidu.com");
        }
    }

    static class b extends HashMap<Integer, String> {
        b() {
            put(1, "/sdkproxy/lbs_androidsdk");
        }
    }
}
