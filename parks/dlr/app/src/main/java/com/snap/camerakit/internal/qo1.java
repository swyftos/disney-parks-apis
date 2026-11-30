package com.snap.camerakit.internal;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qo1 {
    public final aa0 a;
    public final wq3 b;
    public final List c;
    public final et4 d;

    public qo1(aa0 aa0Var, wq3 wq3Var, List list, hc hcVar) {
        vc0.j(aa0Var, "tlsVersion");
        this.a = aa0Var;
        this.b = wq3Var;
        this.c = list;
        this.d = new et4(new ke1(hcVar));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qo1)) {
            return false;
        }
        qo1 qo1Var = (qo1) obj;
        return qo1Var.a == this.a && qo1Var.b.equals(this.b) && vc0.f((List) qo1Var.d.getValue(), (List) this.d.getValue()) && qo1Var.c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((List) this.d.getValue()).hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> list = (List) this.d.getValue();
        ArrayList arrayList = new ArrayList(t26.e(list, 10));
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                vc0.i(type2, "type");
            }
            arrayList.add(type2);
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.a);
        sb.append(" cipherSuite=");
        sb.append(this.b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list2 = this.c;
        ArrayList arrayList2 = new ArrayList(list2.size());
        for (Certificate certificate2 : list2) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                vc0.i(type, "type");
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
