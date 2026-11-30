package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fo2 {
    public static final fo2 e;
    public static final fo2 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        wq3 wq3Var = wq3.r;
        wq3 wq3Var2 = wq3.s;
        wq3 wq3Var3 = wq3.t;
        wq3 wq3Var4 = wq3.l;
        wq3 wq3Var5 = wq3.n;
        wq3 wq3Var6 = wq3.m;
        wq3 wq3Var7 = wq3.o;
        wq3 wq3Var8 = wq3.q;
        wq3 wq3Var9 = wq3.p;
        wq3[] wq3VarArr = {wq3Var, wq3Var2, wq3Var3, wq3Var4, wq3Var5, wq3Var6, wq3Var7, wq3Var8, wq3Var9};
        wq3[] wq3VarArr2 = {wq3Var, wq3Var2, wq3Var3, wq3Var4, wq3Var5, wq3Var6, wq3Var7, wq3Var8, wq3Var9, wq3.j, wq3.k, wq3.h, wq3.i, wq3.f, wq3.g, wq3.e};
        j42 j42VarB = new j42().b((wq3[]) Arrays.copyOf(wq3VarArr, 9));
        aa0 aa0Var = aa0.TLS_1_3;
        aa0 aa0Var2 = aa0.TLS_1_2;
        j42 j42VarA = j42VarB.a(aa0Var, aa0Var2);
        if (!j42VarA.a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        j42VarA.d = true;
        j42 j42VarA2 = new j42().b((wq3[]) Arrays.copyOf(wq3VarArr2, 16)).a(aa0Var, aa0Var2);
        boolean z = j42VarA2.a;
        if (!z) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        j42VarA2.d = true;
        e = new fo2(z, true, j42VarA2.b, j42VarA2.c);
        j42 j42VarA3 = new j42().b((wq3[]) Arrays.copyOf(wq3VarArr2, 16)).a(aa0Var, aa0Var2, aa0.TLS_1_1, aa0.TLS_1_0);
        if (!j42VarA3.a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        j42VarA3.d = true;
        f = new fo2(false, false, null, null);
    }

    public fo2(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        List listM;
        if (this.c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            vc0.i(enabledCipherSuites2, "sslSocket.enabledCipherSuites");
            enabledCipherSuites = bf3.v(enabledCipherSuites2, this.c, wq3.c);
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            vc0.i(enabledProtocols2, "sslSocket.enabledProtocols");
            enabledProtocols = bf3.v(enabledProtocols2, this.d, gr3.a);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        vc0.i(supportedCipherSuites, "supportedCipherSuites");
        a63 a63Var = wq3.c;
        byte[] bArr = bf3.a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (a63Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            vc0.i(enabledCipherSuites, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i];
            vc0.i(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            vc0.i(objArrCopyOf, "copyOf(this, newSize)");
            enabledCipherSuites = (String[]) objArrCopyOf;
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        j42 j42Var = new j42(this);
        vc0.i(enabledCipherSuites, "cipherSuitesIntersection");
        j42 j42VarC = j42Var.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        vc0.i(enabledProtocols, "tlsVersionsIntersection");
        j42 j42VarD = j42VarC.d((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length));
        boolean z2 = j42VarD.a;
        boolean z3 = j42VarD.d;
        String[] strArr = j42VarD.b;
        String[] strArr2 = j42VarD.c;
        fo2 fo2Var = new fo2(z2, z3, strArr, strArr2);
        List listM2 = null;
        if (strArr2 != null) {
            ArrayList arrayList = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                aa0.Companion.getClass();
                arrayList.add(uz.a(str2));
            }
            listM = wy4.m(arrayList);
        } else {
            listM = null;
        }
        if (listM != null) {
            sSLSocket.setEnabledProtocols(fo2Var.d);
        }
        String[] strArr3 = fo2Var.c;
        if (strArr3 != null) {
            ArrayList arrayList2 = new ArrayList(strArr3.length);
            for (String str3 : strArr3) {
                arrayList2.add(wq3.b.a(str3));
            }
            listM2 = wy4.m(arrayList2);
        }
        if (listM2 != null) {
            sSLSocket.setEnabledCipherSuites(fo2Var.c);
        }
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !bf3.t(strArr, sSLSocket.getEnabledProtocols(), gr3.a)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || bf3.t(strArr2, sSLSocket.getEnabledCipherSuites(), wq3.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fo2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.a;
        fo2 fo2Var = (fo2) obj;
        if (z != fo2Var.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, fo2Var.c) && Arrays.equals(this.d, fo2Var.d) && this.b == fo2Var.b);
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = ((strArr != null ? Arrays.hashCode(strArr) : 0) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        List listM;
        if (!this.a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        String[] strArr = this.c;
        List listM2 = null;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(wq3.b.a(str));
            }
            listM = wy4.m(arrayList);
        } else {
            listM = null;
        }
        sb.append(Objects.toString(listM, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                aa0.Companion.getClass();
                arrayList2.add(uz.a(str2));
            }
            listM2 = wy4.m(arrayList2);
        }
        sb.append(Objects.toString(listM2, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        return t42.a(sb, this.b, ')');
    }
}
