package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w16 implements b53 {
    public final e11 a;

    public w16(e11 e11Var) {
        vc0.j(e11Var, "client");
        this.a = e11Var;
    }

    @Override // com.snap.camerakit.internal.b53
    public final z20 a(b94 b94Var) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        z20 z20VarA;
        SSLSocketFactory sSLSocketFactory;
        f15 f15Var;
        er1 er1Var;
        w43 w43Var = b94Var.e;
        z82 z82Var = b94Var.a;
        List list = y7.a;
        z20 z20Var = null;
        int i = 0;
        w43 w43VarB = w43Var;
        while (true) {
            boolean z3 = true;
            while (true) {
                z82Var.getClass();
                if (z82Var.l != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (z82Var) {
                    try {
                        if (z82Var.n) {
                            throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                        }
                        if (z82Var.m) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z3) {
                    jy3 jy3Var = z82Var.d;
                    g43 g43Var = w43VarB.a;
                    if (g43Var.j) {
                        e11 e11Var = z82Var.a;
                        SSLSocketFactory sSLSocketFactory2 = e11Var.o;
                        if (sSLSocketFactory2 == null) {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                        f15 f15Var2 = e11Var.s;
                        er1Var = e11Var.t;
                        sSLSocketFactory = sSLSocketFactory2;
                        f15Var = f15Var2;
                    } else {
                        sSLSocketFactory = null;
                        f15Var = null;
                        er1Var = null;
                    }
                    String str = g43Var.d;
                    int i2 = g43Var.e;
                    e11 e11Var2 = z82Var.a;
                    z82Var.i = new g26(jy3Var, new wx2(str, i2, e11Var2.k, e11Var2.n, sSLSocketFactory, f15Var, er1Var, e11Var2.m, e11Var2.r, e11Var2.q, e11Var2.l), z82Var, z82Var.e);
                }
                try {
                    if (z82Var.p) {
                        throw new IOException("Canceled");
                    }
                    try {
                        z20VarA = b94Var.a(w43VarB);
                    } catch (gi5 e) {
                        z = false;
                        if (!c(e.b, z82Var, w43VarB, false)) {
                            IOException iOException = e.a;
                            vc0.j(iOException, "<this>");
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                lo4.a(iOException, (Exception) it.next());
                            }
                            throw iOException;
                        }
                        IOException iOException2 = e.a;
                        z2 = true;
                        arrayList = new ArrayList(list.size() + 1);
                        arrayList.addAll(list);
                        arrayList.add(iOException2);
                        list = arrayList;
                        z82Var.f(z2);
                        z3 = z;
                    } catch (IOException e2) {
                        if (!c(e2, z82Var, w43VarB, !(e2 instanceof xt1))) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                lo4.a(e2, (Exception) it2.next());
                            }
                            throw e2;
                        }
                        arrayList = new ArrayList(list.size() + 1);
                        arrayList.addAll(list);
                        arrayList.add(e2);
                        z = false;
                        z2 = true;
                        list = arrayList;
                        z82Var.f(z2);
                        z3 = z;
                    }
                } catch (Throwable th2) {
                    z82Var.f(true);
                    throw th2;
                }
                z82Var.f(z2);
                z3 = z;
            }
            if (z20Var != null) {
                w43 w43Var2 = z20VarA.a;
                qj0 qj0Var = z20VarA.b;
                int i3 = z20VarA.d;
                String str2 = z20VarA.c;
                qo1 qo1Var = z20VarA.e;
                qo5 qo5VarA = z20VarA.f.a();
                fn0 fn0Var = z20VarA.g;
                z20 z20Var2 = z20VarA.h;
                z20 z20Var3 = z20VarA.i;
                long j = z20VarA.k;
                long j2 = z20VarA.l;
                ki5 ki5Var = z20VarA.m;
                w43 w43Var3 = z20Var.a;
                qj0 qj0Var2 = z20Var.b;
                int i4 = z20Var.d;
                String str3 = z20Var.c;
                qo1 qo1Var2 = z20Var.e;
                qo5 qo5VarA2 = z20Var.f.a();
                z20 z20Var4 = z20Var.h;
                z20 z20Var5 = z20Var.i;
                z20 z20Var6 = z20Var.j;
                long j3 = z20Var.k;
                long j4 = z20Var.l;
                ki5 ki5Var2 = z20Var.m;
                if (i4 < 0) {
                    throw new IllegalStateException(("code < 0: " + i4).toString());
                }
                if (w43Var3 == null) {
                    throw new IllegalStateException("request == null");
                }
                if (qj0Var2 == null) {
                    throw new IllegalStateException("protocol == null");
                }
                if (str3 == null) {
                    throw new IllegalStateException("message == null");
                }
                z20 z20Var7 = new z20(w43Var3, qj0Var2, str3, i4, qo1Var2, qo5VarA2.a(), null, z20Var4, z20Var5, z20Var6, j3, j4, ki5Var2);
                if (i3 < 0) {
                    throw new IllegalStateException(("code < 0: " + i3).toString());
                }
                if (w43Var2 == null) {
                    throw new IllegalStateException("request == null");
                }
                if (qj0Var == null) {
                    throw new IllegalStateException("protocol == null");
                }
                if (str2 == null) {
                    throw new IllegalStateException("message == null");
                }
                z20Var = new z20(w43Var2, qj0Var, str2, i3, qo1Var, qo5VarA.a(), fn0Var, z20Var2, z20Var3, z20Var7, j, j2, ki5Var);
            } else {
                z20Var = z20VarA;
            }
            w43VarB = b(z20Var, z82Var.l);
            if (w43VarB == null) {
                z82Var.f(false);
                return z20Var;
            }
            fn0 fn0Var2 = z20Var.g;
            if (fn0Var2 != null) {
                bf3.o(fn0Var2);
            }
            i++;
            if (i > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i);
            }
            z82Var.f(true);
        }
    }

    public final w43 b(z20 z20Var, ki5 ki5Var) throws ProtocolException {
        String strA;
        y92 y92VarA;
        gd3 gd3Var;
        hy4 hy4Var = (ki5Var == null || (gd3Var = ki5Var.f) == null) ? null : gd3Var.b;
        int i = z20Var.d;
        String str = z20Var.a.b;
        int iIntValue = 0;
        if (i != 307 && i != 308) {
            if (i == 401) {
                this.a.g.getClass();
                return null;
            }
            if (i == 421) {
                if (ki5Var == null || vc0.f(ki5Var.c.b.h.d, ki5Var.f.b.a.h.d)) {
                    return null;
                }
                gd3 gd3Var2 = ki5Var.f;
                synchronized (gd3Var2) {
                    gd3Var2.k = true;
                }
                return z20Var.a;
            }
            int iIntValue2 = IntCompanionObject.MAX_VALUE;
            if (i == 503) {
                z20 z20Var2 = z20Var.j;
                if (z20Var2 != null && z20Var2.d == 503) {
                    return null;
                }
                String strA2 = z20.a(z20Var, "Retry-After");
                if (strA2 != null) {
                    Pattern patternCompile = Pattern.compile("\\d+");
                    vc0.i(patternCompile, "compile(pattern)");
                    if (patternCompile.matcher(strA2).matches()) {
                        Integer numValueOf = Integer.valueOf(strA2);
                        vc0.i(numValueOf, "valueOf(header)");
                        iIntValue2 = numValueOf.intValue();
                    }
                }
                if (iIntValue2 == 0) {
                    return z20Var.a;
                }
                return null;
            }
            if (i == 407) {
                vc0.d(hy4Var);
                if (hy4Var.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                this.a.m.getClass();
                return null;
            }
            if (i == 408) {
                if (!this.a.f) {
                    return null;
                }
                z20 z20Var3 = z20Var.j;
                if (z20Var3 != null && z20Var3.d == 408) {
                    return null;
                }
                String strA3 = z20.a(z20Var, "Retry-After");
                if (strA3 != null) {
                    Pattern patternCompile2 = Pattern.compile("\\d+");
                    vc0.i(patternCompile2, "compile(pattern)");
                    if (patternCompile2.matcher(strA3).matches()) {
                        Integer numValueOf2 = Integer.valueOf(strA3);
                        vc0.i(numValueOf2, "valueOf(header)");
                        iIntValue = numValueOf2.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                }
                if (iIntValue > 0) {
                    return null;
                }
                return z20Var.a;
            }
            switch (i) {
                case n36.BITMOJI_APP_REGISTRATION_EVENT_FIELD_NUMBER /* 300 */:
                case n36.WEB_OFF_PLATFORM_SHARE_FIELD_NUMBER /* 301 */:
                case 302:
                case n36.WEB_PAGE_SHARE_FIELD_NUMBER /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.h || (strA = z20.a(z20Var, "Location")) == null) {
            return null;
        }
        g43 g43Var = z20Var.a.a;
        g43Var.getClass();
        try {
            y92VarA = new y92().a(g43Var, strA);
        } catch (IllegalArgumentException unused) {
            y92VarA = null;
        }
        g43 g43VarB = y92VarA != null ? y92VarA.b() : null;
        if (g43VarB == null) {
            return null;
        }
        if (!vc0.f(g43VarB.a, z20Var.a.a.a) && !this.a.i) {
            return null;
        }
        w43 w43Var = z20Var.a;
        w43Var.getClass();
        ok2 ok2Var = new ok2(w43Var);
        if (rj2.a(str)) {
            int i2 = z20Var.d;
            iIntValue = (str.equals("PROPFIND") || i2 == 308 || i2 == 307) ? 1 : 0;
            if (str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                ok2Var.b(str, iIntValue != 0 ? z20Var.a.d : null);
            } else {
                ok2Var.b(HybridContentServer.WebRequestMethodType.GET, null);
            }
            if (iIntValue == 0) {
                ok2Var.c.b("Transfer-Encoding");
                ok2Var.c.b("Content-Length");
                ok2Var.c.b("Content-Type");
            }
        }
        if (!bf3.q(z20Var.a.a, g43VarB)) {
            ok2Var.c.b(Constants.AUTHORIZATION);
        }
        ok2Var.a = g43VarB;
        return ok2Var.c();
    }

    public final boolean c(IOException iOException, z82 z82Var, w43 w43Var, boolean z) {
        d26 d26Var;
        gd3 gd3Var;
        if (!this.a.f) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        g26 g26Var = z82Var.i;
        vc0.d(g26Var);
        int i = g26Var.g;
        if (i != 0 || g26Var.h != 0 || g26Var.i != 0) {
            if (g26Var.j == null) {
                hy4 hy4Var = null;
                if (i <= 1 && g26Var.h <= 1 && g26Var.i <= 0 && (gd3Var = g26Var.c.j) != null) {
                    synchronized (gd3Var) {
                        if (gd3Var.l == 0 && bf3.q(gd3Var.b.a.h, g26Var.b.h)) {
                            hy4Var = gd3Var.b;
                        }
                    }
                }
                if (hy4Var != null) {
                    g26Var.j = hy4Var;
                } else {
                    bs5 bs5Var = g26Var.e;
                    if ((bs5Var == null || bs5Var.b >= bs5Var.a.size()) && (d26Var = g26Var.f) != null && d26Var.f >= d26Var.e.size() && d26Var.h.isEmpty()) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
