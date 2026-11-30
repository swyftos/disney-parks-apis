package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a01 implements hx {
    public final URI a;

    public a01(URI uri) {
        this.a = uri;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        URI uriCreate;
        String str;
        xm0 xm0Var = (xm0) obj;
        vc0.j(xm0Var, "payload");
        if (xm0Var instanceof d75) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.toASCIIString());
            sb.append("/lens_content/");
            d75 d75Var = (d75) xm0Var;
            sb.append(URLEncoder.encode(d75Var.b.a(), hn0.a.name()));
            sb.append('/');
            gz4 gz4Var = d75Var.d;
            if (gz4Var == null || (str = gz4Var.a) == null) {
                str = "_";
            }
            sb.append(str);
            sb.append('/');
            sb.append(d75Var.a.a);
            uriCreate = URI.create(sb.toString());
        } else {
            uriCreate = xm0Var instanceof cx4 ? URI.create(((cx4) xm0Var).a.a()) : null;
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
            fu0.a.f("LensContentHttpResourceFactory", "Unexpected URI format, expected 4 path segments in [" + uriCreate + ']', new Object[0]);
            return xo3.b;
        }
        String str2 = (String) arrayList.get(0);
        String str3 = (String) arrayList.get(1);
        String str4 = (String) arrayList.get(2);
        String str5 = (String) arrayList.get(3);
        if (!vc0.f(str2, "lens_content")) {
            return xo3.b;
        }
        vc0.i(str3, "url");
        gr grVarA = gp3.a(rn.v(str3).toString());
        vc0.i(str4, "checksum");
        if (rn.l(rn.v(str4).toString()) || str4.equals("_")) {
            fu0.a.f("LensContentHttpResourceFactory", "Decoded URI [" + uriCreate + "] is missing checksum path param", new Object[0]);
            return xo3.b;
        }
        if (grVarA instanceof t6) {
            gr grVarA2 = gp3.a(uriCreate.toASCIIString());
            vc0.i(str5, "lensId");
            return new be3(grVarA2, wj0.j(new z33((t6) grVarA, str4, new tb0(str5), null)), str4);
        }
        fu0.a.f("LensContentHttpResourceFactory", "Decoded URI [" + uriCreate + "] is missing HTTPS URL path param", new Object[0]);
        return xo3.b;
    }
}
