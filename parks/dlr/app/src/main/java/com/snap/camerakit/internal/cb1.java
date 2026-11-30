package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cb1 implements hx {
    public final URI a;
    public final LinkedHashMap b = new LinkedHashMap();

    public cb1(URI uri) {
        this.a = uri;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        URI uriCreate;
        xm0 xm0Var = (xm0) obj;
        vc0.j(xm0Var, "payload");
        if (xm0Var instanceof nh) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.toASCIIString());
            sb.append("/lens_remote_asset/user_generated/");
            nh nhVar = (nh) xm0Var;
            String str = nhVar.a.a;
            Charset charset = hn0.a;
            sb.append(URLEncoder.encode(str, charset.name()));
            sb.append('/');
            sb.append(URLEncoder.encode(nhVar.b.a, charset.name()));
            String string = sb.toString();
            this.b.put(string, nhVar.c);
            uriCreate = URI.create(string);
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
            return xo3.b;
        }
        String str2 = (String) arrayList.get(0);
        String str3 = (String) arrayList.get(1);
        String str4 = (String) arrayList.get(2);
        String str5 = (String) arrayList.get(3);
        fx1 fx1Var = (fx1) this.b.get(uriCreate.toString());
        Object objB = gp3.b(str5);
        if (objB == null) {
            objB = ea4.a;
        }
        if (vc0.f(str2, "lens_remote_asset") && vc0.f(str3, "user_generated")) {
            vc0.i(str5, "url");
            if (rn.l(rn.v(str5).toString())) {
                fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] url path param [" + str5 + "] is not recognized", new Object[0]);
                return xo3.b;
            }
            if (fx1Var == null) {
                fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] encryption algorithm is missing.", new Object[0]);
                return xo3.b;
            }
            if (!(objB instanceof t6)) {
                fu0.a.f("LensPlainRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] is missing HTTPS URL path param", new Object[0]);
                return xo3.b;
            }
            fa0 fa0VarJ = wj0.j(new z33((t6) objB, null, new tb0(str5), fx1Var));
            return new be3(gp3.a(uriCreate.toASCIIString()), fa0VarJ, yk4.a(str4 + '-' + str5));
        }
        return xo3.b;
    }
}
