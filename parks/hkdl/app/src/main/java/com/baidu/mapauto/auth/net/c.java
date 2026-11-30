package com.baidu.mapauto.auth.net;

import com.baidu.mapauto.auth.AuthCore;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public int a;
    public String b;
    public Map<String, Object> c;
    public HostnameVerifier d;

    public static final class a {
        public String b;
        public HostnameVerifier d;
        public int a = 5000;
        public final HashMap c = new HashMap();

        public final a a(AuthCore.a aVar) {
            this.d = aVar;
            return this;
        }

        public final a b() {
            this.b = "https://api.map.baidu.com";
            return this;
        }

        public final a c() {
            this.a = androidx.media3.exoplayer.trackselection.a.DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS;
            return this;
        }

        public final a d() {
            return this;
        }

        public final a a(HashMap map) {
            this.c.clear();
            this.c.putAll(map);
            return this;
        }

        public final c a() {
            return new c(this.b, this.a, this.c, this.d);
        }
    }

    public c(String str, int i, HashMap map, HostnameVerifier hostnameVerifier) {
        this.b = str;
        this.a = i;
        this.c = map;
        this.d = hostnameVerifier;
    }
}
