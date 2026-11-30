package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xq0 implements hx {
    public final URI a;

    public xq0(URI uri) {
        this.a = uri;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a8  */
    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        URI uriCreate;
        gr grVar;
        gr grVar2;
        xm0 xm0Var = (xm0) obj;
        vc0.j(xm0Var, "payload");
        if (xm0Var instanceof n7) {
            n7 n7Var = (n7) xm0Var;
            int i = kg0.a[n7Var.a.c.ordinal()];
            if (i == 1 || i == 2) {
                Map map = n7Var.a.b;
                tj tjVar = tj.b;
                g95 g95Var = (g95) map.get(tjVar);
                if (g95Var == null || (grVar = g95Var.a) == null) {
                    grVar = ea4.a;
                }
                if (g95Var == null || !(grVar instanceof i06)) {
                    fu0.a.a("LensPlainRemoteAssetHttpResourceFactory", "Missing " + tjVar + " resource in asset manifest item [" + n7Var.a + "], other resource formats are not currently supported", new Object[0]);
                    uriCreate = null;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.a.toASCIIString());
                    sb.append("/lens_remote_asset/plain/");
                    sb.append(URLEncoder.encode(((i06) grVar).a(), hn0.a.name()));
                    sb.append('/');
                    String str = g95Var.c;
                    if (str == null) {
                        str = "_";
                    }
                    sb.append(str);
                    uriCreate = URI.create(sb.toString());
                }
            } else if (i != 3) {
                uriCreate = null;
            } else {
                Map map2 = n7Var.a.b;
                e36 e36Var = e36.b;
                g95 g95Var2 = (g95) map2.get(e36Var);
                if (g95Var2 == null || (grVar2 = g95Var2.a) == null) {
                    grVar2 = ea4.a;
                }
                if (g95Var2 == null || !(grVar2 instanceof i06)) {
                    fu0.a.a("LensPlainRemoteAssetHttpResourceFactory", "Missing " + e36Var + " resource in asset manifest item [" + n7Var.a + "], other resource formats are not currently supported", new Object[0]);
                    uriCreate = null;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.a.toASCIIString());
                    sb2.append("/lens_remote_asset/plain/");
                    sb2.append(URLEncoder.encode(((i06) grVar2).a(), hn0.a.name()));
                    sb2.append('/');
                    String str2 = g95Var2.c;
                    if (str2 == null) {
                        str2 = Utils.Str.EMPTY_STRING;
                    }
                    sb2.append(str2);
                    uriCreate = URI.create(sb2.toString());
                }
            }
        } else if (xm0Var instanceof cx4) {
            uriCreate = URI.create(((cx4) xm0Var).a.a());
        } else {
            uriCreate = null;
        }
        if (uriCreate == null) {
            return xo3.b;
        }
        String rawPath = uriCreate.getRawPath();
        vc0.i(rawPath, "resolvedUri.rawPath");
        List listJ = rn.j(rn.t(rawPath, Constants.SEPARATOR), new char[]{'/'});
        ArrayList arrayList = new ArrayList(listJ.size());
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(URLDecoder.decode((String) it.next(), hn0.a.name()));
        }
        if (arrayList.size() < 4) {
            return xo3.b;
        }
        String str3 = (String) arrayList.get(0);
        String str4 = (String) arrayList.get(1);
        String str5 = (String) arrayList.get(2);
        String strA = (String) arrayList.get(3);
        Object objB = gp3.b(str5);
        if (objB == null) {
            objB = ea4.a;
        }
        if (vc0.f(str3, "lens_remote_asset") && vc0.f(str4, "plain")) {
            vc0.i(str5, "url");
            if (rn.l(rn.v(str5).toString())) {
                fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] url path param [" + str5 + "] is not recognized", new Object[0]);
                return xo3.b;
            }
            if (!(objB instanceof t6)) {
                fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] is missing HTTPS URL path param", new Object[0]);
                return xo3.b;
            }
            if (!vc0.f(strA, "_")) {
                fa0 fa0VarJ = wj0.j(new z33((t6) objB, strA.length() == 0 ? null : strA, new tb0(str5), null));
                if (strA.length() == 0) {
                    strA = yk4.a(str5);
                }
                return new be3(gp3.a(uriCreate.toASCIIString()), fa0VarJ, strA);
            }
            fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] checksum path param is missing", new Object[0]);
            return xo3.b;
        }
        return xo3.b;
    }
}
