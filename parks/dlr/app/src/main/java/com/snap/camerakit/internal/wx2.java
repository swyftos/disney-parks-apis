package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wx2 {
    public final k7 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final er1 e;
    public final yc f;
    public final ProxySelector g;
    public final g43 h;
    public final List i;
    public final List j;

    public wx2(String str, int i, k7 k7Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, er1 er1Var, yc ycVar, List list, List list2, ProxySelector proxySelector) {
        vc0.j(str, "uriHost");
        vc0.j(k7Var, "dns");
        vc0.j(socketFactory, "socketFactory");
        vc0.j(ycVar, "proxyAuthenticator");
        vc0.j(list, "protocols");
        vc0.j(list2, "connectionSpecs");
        vc0.j(proxySelector, "proxySelector");
        this.a = k7Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = er1Var;
        this.f = ycVar;
        this.g = proxySelector;
        y92 y92Var = new y92();
        String str2 = sSLSocketFactory != null ? Constants.HTTPS_SCHEME : Constants.HTTP_SCHEME;
        if (str2.equalsIgnoreCase(Constants.HTTP_SCHEME)) {
            y92Var.a = Constants.HTTP_SCHEME;
        } else {
            if (!str2.equalsIgnoreCase(Constants.HTTPS_SCHEME)) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            y92Var.a = Constants.HTTPS_SCHEME;
        }
        String strA = ep1.a(hu2.b(str, 0, 0, false, 7));
        if (strA == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        y92Var.d = strA;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(ue5.a(i, "unexpected port: ").toString());
        }
        y92Var.e = i;
        this.h = y92Var.b();
        byte[] bArr = bf3.a;
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        vc0.i(listUnmodifiableList, "unmodifiableList(toMutableList())");
        this.i = listUnmodifiableList;
        List listUnmodifiableList2 = Collections.unmodifiableList(new ArrayList(list2));
        vc0.i(listUnmodifiableList2, "unmodifiableList(toMutableList())");
        this.j = listUnmodifiableList2;
    }

    public final boolean a(wx2 wx2Var) {
        vc0.j(wx2Var, "that");
        return vc0.f(this.a, wx2Var.a) && vc0.f(this.f, wx2Var.f) && vc0.f(this.i, wx2Var.i) && vc0.f(this.j, wx2Var.j) && vc0.f(this.g, wx2Var.g) && vc0.f(null, null) && vc0.f(this.c, wx2Var.c) && vc0.f(this.d, wx2Var.d) && vc0.f(this.e, wx2Var.e) && this.h.e == wx2Var.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wx2)) {
            return false;
        }
        wx2 wx2Var = (wx2) obj;
        return vc0.f(this.h, wx2Var.h) && a(wx2Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.f.hashCode() + ((this.a.hashCode() + c21.a(this.h.i, n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER, 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.h.d);
        sb.append(':');
        sb.append(this.h.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
