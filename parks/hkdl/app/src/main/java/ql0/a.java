package ql0;

import android.content.Context;
import android.text.TextUtils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class a {
    private static String a = "bnc_no_value";

    public static String a() {
        return a;
    }

    public static void b(Context context, String str, long j, long j2, String str2, Boolean bool, Long l, Long l2) {
        y yVarD = y.D(context);
        if (!TextUtils.isEmpty(str2)) {
            yVarD.p0(str2);
            if (str2.equals(t.Meta_Install_Referrer.getKey())) {
                yVarD.F0(bool.booleanValue());
            }
        }
        if (j > 0) {
            yVarD.I0("bnc_referrer_click_ts", j);
        }
        if (j2 > 0) {
            yVarD.I0("bnc_install_begin_ts", j2);
        }
        if (str != null) {
            try {
                String strDecode = URLDecoder.decode(str, Constants.UTF_8);
                HashMap map = new HashMap();
                String[] strArrSplit = strDecode.split("&");
                yVarD.o0(strDecode);
                for (String str3 : strArrSplit) {
                    if (!TextUtils.isEmpty(str3)) {
                        String[] strArrSplit2 = str3.split((str3.contains("=") || !str3.contains("-")) ? "=" : "-");
                        if (strArrSplit2.length > 1) {
                            map.put(URLDecoder.decode(strArrSplit2[0], Constants.UTF_8), URLDecoder.decode(strArrSplit2[1], Constants.UTF_8));
                        }
                    }
                }
                t tVar = t.LinkClickID;
                if (map.containsKey(tVar.getKey())) {
                    String str4 = (String) map.get(tVar.getKey());
                    a = str4;
                    yVarD.H0(str4);
                }
                t tVar2 = t.IsFullAppConv;
                if (map.containsKey(tVar2.getKey())) {
                    t tVar3 = t.ReferringLink;
                    if (map.containsKey(tVar3.getKey())) {
                        yVarD.E0(Boolean.parseBoolean((String) map.get(tVar2.getKey())));
                        yVarD.n0((String) map.get(tVar3.getKey()));
                    }
                }
                t tVar4 = t.GoogleSearchInstallReferrer;
                if (map.containsKey(tVar4.getKey())) {
                    yVarD.y0((String) map.get(tVar4.getKey()));
                }
                if (map.containsValue(t.PlayAutoInstalls.getKey())) {
                    m.e(context, map);
                }
            } catch (UnsupportedEncodingException e) {
                j.m("Caught UnsupportedEncodingException " + e.getMessage());
            } catch (IllegalArgumentException e2) {
                j.m("Caught IllegalArgumentException " + e2.getMessage());
            }
        }
        if (l != null && l.longValue() > 0) {
            yVarD.I0("bnc_install_begin_server_ts", l.longValue());
        }
        if (l2 == null || l2.longValue() <= 0) {
            return;
        }
        yVarD.I0("bnc_referrer_click_server_ts", l2.longValue());
    }
}
