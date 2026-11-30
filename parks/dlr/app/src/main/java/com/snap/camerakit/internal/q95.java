package com.snap.camerakit.internal;

import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q95 extends u21 {
    public static final boolean d = "Dalvik".equals(System.getProperty("java.vm.name"));
    public final ArrayList c;

    public q95() {
        List list = (List) me2.e(new bv3[]{qj5.a() ? new nt5() : null, new k5(qd2.f), new k5(cu5.a), new k5(g82.a)}, new ArrayList());
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((bv3) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // com.snap.camerakit.internal.u21
    public final ah1 a(X509TrustManager x509TrustManager) {
        z9 z9VarA = i0.a(x509TrustManager);
        return z9VarA != null ? z9VarA : new ts0(i(x509TrustManager));
    }

    @Override // com.snap.camerakit.internal.u21
    public final void g(SSLSocket sSLSocket, String str, List list) {
        Object next;
        vc0.j(list, "protocols");
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((bv3) next).b(sSLSocket));
        bv3 bv3Var = (bv3) next;
        if (bv3Var != null) {
            bv3Var.c(sSLSocket, str, list);
        }
    }

    @Override // com.snap.camerakit.internal.u21
    public final boolean h(String str) {
        vc0.j(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // com.snap.camerakit.internal.u21
    public final String j(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((bv3) next).b(sSLSocket));
        bv3 bv3Var = (bv3) next;
        if (bv3Var != null) {
            return bv3Var.a(sSLSocket);
        }
        return null;
    }
}
