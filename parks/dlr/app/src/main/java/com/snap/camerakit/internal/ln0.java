package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ln0 extends u21 {
    public static final boolean c;

    static {
        boolean z;
        String property = System.getProperty("java.specification.version");
        Integer numS = property != null ? rn.s(property) : null;
        if (numS != null) {
            if (numS.intValue() < 9) {
                z = false;
            }
            c = z;
        }
        try {
            SSLSocket.class.getMethod("getApplicationProtocol", null);
        } catch (NoSuchMethodException unused) {
            z = false;
        }
        z = true;
        c = z;
    }

    @Override // com.snap.camerakit.internal.u21
    public final void g(SSLSocket sSLSocket, String str, List list) {
        vc0.j(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((qj0) obj) != qj0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((qj0) it.next()).toString());
        }
        sSLParameters.setApplicationProtocols((String[]) arrayList2.toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // com.snap.camerakit.internal.u21
    public final String j(SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null ? true : applicationProtocol.equals(Utils.Str.EMPTY_STRING)) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
