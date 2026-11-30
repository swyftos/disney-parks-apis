package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v31 implements pq2 {
    public final /* synthetic */ jc3 a;

    public v31(jc3 jc3Var) {
        this.a = jc3Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final wj3 a(final wb0 wb0Var) {
        xa5 xa5VarC;
        vc0.j(wb0Var, "request");
        if (!gn3.b.contains(wb0Var.f)) {
            this.a.getClass();
            return wj3.m(new eg1(wb0Var, 415, "Unsupported media type: ".concat(wb0Var.f), (byte[]) null, (Map) null, 56));
        }
        if (!wb0Var.e.equals(HybridContentServer.WebRequestMethodType.POST)) {
            this.a.getClass();
            return wj3.m(new eg1(wb0Var, n36.CONTACT_BOOK_SERVER_DEBUG_FIELD_NUMBER, "Method not allowed: ".concat(wb0Var.e), (byte[]) null, (Map) null, 56));
        }
        jc3 jc3Var = this.a;
        jc3Var.getClass();
        String str = wb0Var.c;
        int iHashCode = str.hashCode();
        if (iHashCode == -1107479791) {
            if (str.equals("https://us-central1-gcp.api.snapchat.com/marker-metadata/markers")) {
                xa5VarC = jc3Var.f.C(new j23(jc3Var, wb0Var));
                wj3 wj3VarJ = xa5VarC.t(this.a.b.j).j(this.a.c.b(i8.b));
                final jc3 jc3Var2 = this.a;
                return wj3VarJ.D(new pq2() { // from class: com.snap.camerakit.internal.u31
                    @Override // com.snap.camerakit.internal.pq2
                    public final Object a(Object obj) {
                        return v31.a(jc3Var2, wb0Var, (Throwable) obj);
                    }
                });
            }
            throw new IllegalStateException("Unexpected Uri ".concat(wb0Var.c));
        }
        if (iHashCode == -1041757828) {
            if (str.equals("https://gcp.api.snapchat.com/games.api.geostorage/games.services.GeoStorage/QueryGeoData")) {
                xa5VarC = jc3Var.e.C(new ai2(jc3Var, wb0Var));
                wj3 wj3VarJ2 = xa5VarC.t(this.a.b.j).j(this.a.c.b(i8.b));
                final jc3 jc3Var3 = this.a;
                return wj3VarJ2.D(new pq2() { // from class: com.snap.camerakit.internal.u31
                    @Override // com.snap.camerakit.internal.pq2
                    public final Object a(Object obj) {
                        return v31.a(jc3Var3, wb0Var, (Throwable) obj);
                    }
                });
            }
            throw new IllegalStateException("Unexpected Uri ".concat(wb0Var.c));
        }
        if (iHashCode == 72611388 && str.equals("https://gcp.api.snapchat.com/games.api.geostorage/games.services.GeoStorage/ReadGeoData")) {
            xa5VarC = jc3Var.e.C(new ay1(jc3Var, wb0Var));
            wj3 wj3VarJ3 = xa5VarC.t(this.a.b.j).j(this.a.c.b(i8.b));
            final jc3 jc3Var4 = this.a;
            return wj3VarJ3.D(new pq2() { // from class: com.snap.camerakit.internal.u31
                @Override // com.snap.camerakit.internal.pq2
                public final Object a(Object obj) {
                    return v31.a(jc3Var4, wb0Var, (Throwable) obj);
                }
            });
        }
        throw new IllegalStateException("Unexpected Uri ".concat(wb0Var.c));
    }

    public static final ja2 a(jc3 jc3Var, wb0 wb0Var, Throwable th) {
        vc0.j(jc3Var, "this$0");
        vc0.j(wb0Var, "$request");
        vc0.j(th, "error");
        if (th instanceof rv3) {
            rv3 rv3Var = (rv3) th;
            int iB = rv3Var.a.a.b();
            String str = rv3Var.a.b;
            if (str == null) {
                str = "Remote call failure";
            }
            return new eg1(wb0Var, iB, str, (byte[]) null, (Map) null, 56);
        }
        if (th instanceof hr1) {
            String message = th.getMessage();
            if (message == null) {
                message = "Protobuf parse failure";
            }
            return new nw0(wb0Var, message, ru2.a, bi.a, Utils.Str.EMPTY_STRING);
        }
        String message2 = th.getMessage();
        if (message2 == null) {
            message2 = "Unexpected failure";
        }
        return new eg1(wb0Var, n36.ARES_TRY_ON_CAPTURE_FIELD_NUMBER, message2, (byte[]) null, (Map) null, 56);
    }
}
