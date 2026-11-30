package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r83 implements hx {
    public final URI a;
    public final lk b;
    public final ou4 c;
    public final a5 d;

    public r83(URI uri, lk lkVar, ou4 ou4Var, a5 a5Var) {
        this.a = uri;
        this.b = lkVar;
        this.c = ou4Var;
        this.d = a5Var;
    }

    public static final at2 c(r83 r83Var, String str) {
        vc0.j(r83Var, "this$0");
        q0 q0VarA = r83Var.b.a(yj5.a);
        vc0.i(str, "id");
        zf4 zf4Var = new zf4(String.class, Utils.Str.EMPTY_STRING);
        zf4Var.c = str;
        return new kq0(new rq0(q0VarA.b(new j12(str, zf4Var)).u0(new po2(r83Var, str)).I(r83Var.d.i).v0(new xy2(r83Var, str))));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    @Override // com.snap.camerakit.internal.hx
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final dz3 a(xm0 xm0Var) {
        URI uriCreate;
        vc0.j(xm0Var, "payload");
        if (xm0Var instanceof n7) {
            n7 n7Var = (n7) xm0Var;
            if (n7Var.a.c == r01.DEVICE_DEPENDENT_ASSET) {
                uriCreate = URI.create(this.a.toASCIIString() + "/lens_remote_asset/device_dependent/" + URLEncoder.encode(n7Var.a.a.a, hn0.a.name()));
            } else {
                uriCreate = null;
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
        if (arrayList.size() < 3) {
            return xo3.b;
        }
        String str = (String) arrayList.get(0);
        String str2 = (String) arrayList.get(1);
        final String str3 = (String) arrayList.get(2);
        if (vc0.f(str, "lens_remote_asset") && vc0.f(str2, "device_dependent")) {
            vc0.i(str3, "id");
            if (!rn.l(rn.v(str3).toString())) {
                return new be3(gp3.a(uriCreate.toASCIIString()), wj0.b(new f72() { // from class: com.snap.camerakit.internal.q83
                    @Override // com.snap.camerakit.internal.f72
                    public final Object get() {
                        return r83.c(this.a, str3);
                    }
                }), yk4.a(str3));
            }
            fu0.a.f("LensDeviceDependentRemoteAssetHttpResourceFactory", "Decoded URI [" + uriCreate + "] id path param [" + str3 + "] is not recognized", new Object[0]);
            return xo3.b;
        }
        return xo3.b;
    }
}
