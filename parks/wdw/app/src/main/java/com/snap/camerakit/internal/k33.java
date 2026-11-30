package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
public abstract class k33 {
    public static final v45[] a;
    public static final Map b;

    static {
        v45 v45Var = new v45(v45.i, "");
        yn3 yn3Var = v45.f;
        v45 v45Var2 = new v45(yn3Var, HybridContentServer.WebRequestMethodType.GET);
        v45 v45Var3 = new v45(yn3Var, HybridContentServer.WebRequestMethodType.POST);
        yn3 yn3Var2 = v45.g;
        v45 v45Var4 = new v45(yn3Var2, Constants.SEPARATOR);
        v45 v45Var5 = new v45(yn3Var2, "/index.html");
        yn3 yn3Var3 = v45.h;
        v45 v45Var6 = new v45(yn3Var3, Constants.HTTP_SCHEME);
        v45 v45Var7 = new v45(yn3Var3, Constants.HTTPS_SCHEME);
        yn3 yn3Var4 = v45.e;
        a = new v45[]{v45Var, v45Var2, v45Var3, v45Var4, v45Var5, v45Var6, v45Var7, new v45(yn3Var4, "200"), new v45(yn3Var4, "204"), new v45(yn3Var4, "206"), new v45(yn3Var4, "304"), new v45(yn3Var4, "400"), new v45(yn3Var4, "404"), new v45(yn3Var4, "500"), new v45("accept-charset", ""), new v45("accept-encoding", "gzip, deflate"), new v45("accept-language", ""), new v45("accept-ranges", ""), new v45("accept", ""), new v45("access-control-allow-origin", ""), new v45("age", ""), new v45("allow", ""), new v45("authorization", ""), new v45("cache-control", ""), new v45("content-disposition", ""), new v45("content-encoding", ""), new v45("content-language", ""), new v45("content-length", ""), new v45("content-location", ""), new v45("content-range", ""), new v45("content-type", ""), new v45("cookie", ""), new v45("date", ""), new v45("etag", ""), new v45("expect", ""), new v45("expires", ""), new v45("from", ""), new v45("host", ""), new v45("if-match", ""), new v45("if-modified-since", ""), new v45("if-none-match", ""), new v45("if-range", ""), new v45("if-unmodified-since", ""), new v45("last-modified", ""), new v45("link", ""), new v45("location", ""), new v45("max-forwards", ""), new v45("proxy-authenticate", ""), new v45("proxy-authorization", ""), new v45("range", ""), new v45("referer", ""), new v45("refresh", ""), new v45("retry-after", ""), new v45("server", ""), new v45("set-cookie", ""), new v45("strict-transport-security", ""), new v45("transfer-encoding", ""), new v45("user-agent", ""), new v45("vary", ""), new v45("via", ""), new v45("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            v45[] v45VarArr = a;
            if (!linkedHashMap.containsKey(v45VarArr[i].a)) {
                linkedHashMap.put(v45VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        vc0.i(mapUnmodifiableMap, "unmodifiableMap(result)");
        b = mapUnmodifiableMap;
    }
}
