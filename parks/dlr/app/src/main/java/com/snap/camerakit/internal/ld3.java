package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ld3 {
    public static final yn3 a;
    public static final se5[] b;
    public static final Map c;

    static {
        yn3 yn3Var = new yn3(by0.b(":"));
        yn3Var.c = ":";
        a = yn3Var;
        se5 se5Var = new se5(se5.h, Utils.Str.EMPTY_STRING);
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
        b = new se5[]{se5Var, se5Var2, se5Var3, se5Var4, se5Var5, se5Var6, se5Var7, new se5(yn3Var5, "200"), new se5(yn3Var5, "204"), new se5(yn3Var5, "206"), new se5(yn3Var5, "304"), new se5(yn3Var5, "400"), new se5(yn3Var5, "404"), new se5(yn3Var5, "500"), new se5("accept-charset", Utils.Str.EMPTY_STRING), new se5("accept-encoding", "gzip, deflate"), new se5("accept-language", Utils.Str.EMPTY_STRING), new se5("accept-ranges", Utils.Str.EMPTY_STRING), new se5("accept", Utils.Str.EMPTY_STRING), new se5("access-control-allow-origin", Utils.Str.EMPTY_STRING), new se5("age", Utils.Str.EMPTY_STRING), new se5("allow", Utils.Str.EMPTY_STRING), new se5("authorization", Utils.Str.EMPTY_STRING), new se5("cache-control", Utils.Str.EMPTY_STRING), new se5("content-disposition", Utils.Str.EMPTY_STRING), new se5("content-encoding", Utils.Str.EMPTY_STRING), new se5("content-language", Utils.Str.EMPTY_STRING), new se5("content-length", Utils.Str.EMPTY_STRING), new se5("content-location", Utils.Str.EMPTY_STRING), new se5("content-range", Utils.Str.EMPTY_STRING), new se5("content-type", Utils.Str.EMPTY_STRING), new se5("cookie", Utils.Str.EMPTY_STRING), new se5("date", Utils.Str.EMPTY_STRING), new se5("etag", Utils.Str.EMPTY_STRING), new se5("expect", Utils.Str.EMPTY_STRING), new se5("expires", Utils.Str.EMPTY_STRING), new se5("from", Utils.Str.EMPTY_STRING), new se5("host", Utils.Str.EMPTY_STRING), new se5("if-match", Utils.Str.EMPTY_STRING), new se5("if-modified-since", Utils.Str.EMPTY_STRING), new se5("if-none-match", Utils.Str.EMPTY_STRING), new se5("if-range", Utils.Str.EMPTY_STRING), new se5("if-unmodified-since", Utils.Str.EMPTY_STRING), new se5("last-modified", Utils.Str.EMPTY_STRING), new se5("link", Utils.Str.EMPTY_STRING), new se5("location", Utils.Str.EMPTY_STRING), new se5("max-forwards", Utils.Str.EMPTY_STRING), new se5("proxy-authenticate", Utils.Str.EMPTY_STRING), new se5("proxy-authorization", Utils.Str.EMPTY_STRING), new se5("range", Utils.Str.EMPTY_STRING), new se5("referer", Utils.Str.EMPTY_STRING), new se5("refresh", Utils.Str.EMPTY_STRING), new se5("retry-after", Utils.Str.EMPTY_STRING), new se5("server", Utils.Str.EMPTY_STRING), new se5("set-cookie", Utils.Str.EMPTY_STRING), new se5("strict-transport-security", Utils.Str.EMPTY_STRING), new se5("transfer-encoding", Utils.Str.EMPTY_STRING), new se5("user-agent", Utils.Str.EMPTY_STRING), new se5("vary", Utils.Str.EMPTY_STRING), new se5("via", Utils.Str.EMPTY_STRING), new se5("www-authenticate", Utils.Str.EMPTY_STRING)};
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
