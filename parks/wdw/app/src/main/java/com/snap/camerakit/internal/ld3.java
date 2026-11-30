package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes31.dex */
public abstract class ld3 {
    public static final yn3 a;
    public static final se5[] b;
    public static final Map c;

    static {
        yn3 yn3Var = new yn3(by0.b(":"));
        yn3Var.c = ":";
        a = yn3Var;
        se5 se5Var = new se5(se5.h, "");
        yn3 yn3Var2 = se5.e;
        se5 se5Var2 = new se5(yn3Var2, HybridContentServer.WebRequestMethodType.GET);
        se5 se5Var3 = new se5(yn3Var2, HybridContentServer.WebRequestMethodType.POST);
        yn3 yn3Var3 = se5.f;
        se5 se5Var4 = new se5(yn3Var3, Constants.SEPARATOR);
        se5 se5Var5 = new se5(yn3Var3, "/index.html");
        yn3 yn3Var4 = se5.g;
        se5 se5Var6 = new se5(yn3Var4, Constants.HTTP_SCHEME);
        se5 se5Var7 = new se5(yn3Var4, Constants.HTTPS_SCHEME);
        yn3 yn3Var5 = se5.d;
        b = new se5[]{se5Var, se5Var2, se5Var3, se5Var4, se5Var5, se5Var6, se5Var7, new se5(yn3Var5, "200"), new se5(yn3Var5, "204"), new se5(yn3Var5, "206"), new se5(yn3Var5, "304"), new se5(yn3Var5, "400"), new se5(yn3Var5, "404"), new se5(yn3Var5, "500"), new se5("accept-charset", ""), new se5("accept-encoding", "gzip, deflate"), new se5("accept-language", ""), new se5("accept-ranges", ""), new se5("accept", ""), new se5("access-control-allow-origin", ""), new se5("age", ""), new se5("allow", ""), new se5("authorization", ""), new se5("cache-control", ""), new se5("content-disposition", ""), new se5("content-encoding", ""), new se5("content-language", ""), new se5("content-length", ""), new se5("content-location", ""), new se5("content-range", ""), new se5("content-type", ""), new se5("cookie", ""), new se5("date", ""), new se5("etag", ""), new se5("expect", ""), new se5("expires", ""), new se5("from", ""), new se5("host", ""), new se5("if-match", ""), new se5("if-modified-since", ""), new se5("if-none-match", ""), new se5("if-range", ""), new se5("if-unmodified-since", ""), new se5("last-modified", ""), new se5("link", ""), new se5("location", ""), new se5("max-forwards", ""), new se5("proxy-authenticate", ""), new se5("proxy-authorization", ""), new se5("range", ""), new se5("referer", ""), new se5("refresh", ""), new se5("retry-after", ""), new se5("server", ""), new se5("set-cookie", ""), new se5("strict-transport-security", ""), new se5("transfer-encoding", ""), new se5("user-agent", ""), new se5("vary", ""), new se5("via", ""), new se5("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        int i = 0;
        while (true) {
            se5[] se5VarArr = b;
            if (i >= se5VarArr.length) {
                c = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(se5VarArr[i].a)) {
                    linkedHashMap.put(se5VarArr[i].a, Integer.valueOf(i));
                }
                i++;
            }
        }
    }
}
