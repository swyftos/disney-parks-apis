package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k33 {
    public static final v45[] a;
    public static final Map b;

    static {
        v45 v45Var = new v45(v45.i, Utils.Str.EMPTY_STRING);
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
        a = new v45[]{v45Var, v45Var2, v45Var3, v45Var4, v45Var5, v45Var6, v45Var7, new v45(yn3Var4, "200"), new v45(yn3Var4, "204"), new v45(yn3Var4, "206"), new v45(yn3Var4, "304"), new v45(yn3Var4, "400"), new v45(yn3Var4, "404"), new v45(yn3Var4, "500"), new v45("accept-charset", Utils.Str.EMPTY_STRING), new v45("accept-encoding", "gzip, deflate"), new v45("accept-language", Utils.Str.EMPTY_STRING), new v45("accept-ranges", Utils.Str.EMPTY_STRING), new v45("accept", Utils.Str.EMPTY_STRING), new v45("access-control-allow-origin", Utils.Str.EMPTY_STRING), new v45("age", Utils.Str.EMPTY_STRING), new v45("allow", Utils.Str.EMPTY_STRING), new v45("authorization", Utils.Str.EMPTY_STRING), new v45("cache-control", Utils.Str.EMPTY_STRING), new v45("content-disposition", Utils.Str.EMPTY_STRING), new v45("content-encoding", Utils.Str.EMPTY_STRING), new v45("content-language", Utils.Str.EMPTY_STRING), new v45("content-length", Utils.Str.EMPTY_STRING), new v45("content-location", Utils.Str.EMPTY_STRING), new v45("content-range", Utils.Str.EMPTY_STRING), new v45("content-type", Utils.Str.EMPTY_STRING), new v45("cookie", Utils.Str.EMPTY_STRING), new v45("date", Utils.Str.EMPTY_STRING), new v45("etag", Utils.Str.EMPTY_STRING), new v45("expect", Utils.Str.EMPTY_STRING), new v45("expires", Utils.Str.EMPTY_STRING), new v45("from", Utils.Str.EMPTY_STRING), new v45("host", Utils.Str.EMPTY_STRING), new v45("if-match", Utils.Str.EMPTY_STRING), new v45("if-modified-since", Utils.Str.EMPTY_STRING), new v45("if-none-match", Utils.Str.EMPTY_STRING), new v45("if-range", Utils.Str.EMPTY_STRING), new v45("if-unmodified-since", Utils.Str.EMPTY_STRING), new v45("last-modified", Utils.Str.EMPTY_STRING), new v45("link", Utils.Str.EMPTY_STRING), new v45("location", Utils.Str.EMPTY_STRING), new v45("max-forwards", Utils.Str.EMPTY_STRING), new v45("proxy-authenticate", Utils.Str.EMPTY_STRING), new v45("proxy-authorization", Utils.Str.EMPTY_STRING), new v45("range", Utils.Str.EMPTY_STRING), new v45("referer", Utils.Str.EMPTY_STRING), new v45("refresh", Utils.Str.EMPTY_STRING), new v45("retry-after", Utils.Str.EMPTY_STRING), new v45("server", Utils.Str.EMPTY_STRING), new v45("set-cookie", Utils.Str.EMPTY_STRING), new v45("strict-transport-security", Utils.Str.EMPTY_STRING), new v45("transfer-encoding", Utils.Str.EMPTY_STRING), new v45("user-agent", Utils.Str.EMPTY_STRING), new v45("vary", Utils.Str.EMPTY_STRING), new v45("via", Utils.Str.EMPTY_STRING), new v45("www-authenticate", Utils.Str.EMPTY_STRING)};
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
