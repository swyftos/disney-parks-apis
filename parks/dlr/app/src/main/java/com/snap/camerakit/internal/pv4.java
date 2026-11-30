package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pv4 implements es5 {
    public static final List g = bf3.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = bf3.m("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final gd3 a;
    public final b94 b;
    public final tl4 c;
    public volatile gb0 d;
    public final qj0 e;
    public volatile boolean f;

    public pv4(e11 e11Var, gd3 gd3Var, b94 b94Var, tl4 tl4Var) {
        vc0.j(e11Var, "client");
        vc0.j(gd3Var, "connection");
        vc0.j(tl4Var, "http2Connection");
        this.a = gd3Var;
        this.b = b94Var;
        this.c = tl4Var;
        List list = e11Var.r;
        qj0 qj0Var = qj0.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(qj0Var) ? qj0Var : qj0.HTTP_2;
    }

    @Override // com.snap.camerakit.internal.es5
    public final void a() {
        gb0 gb0Var = this.d;
        vc0.d(gb0Var);
        gb0Var.h().close();
    }

    @Override // com.snap.camerakit.internal.es5
    public final long b(z20 z20Var) {
        if (r92.b(z20Var)) {
            return bf3.f(z20Var);
        }
        return 0L;
    }

    @Override // com.snap.camerakit.internal.es5
    public final void c() {
        this.c.w.flush();
    }

    @Override // com.snap.camerakit.internal.es5
    public final gd3 d() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.es5
    public final np2 e(w43 w43Var, long j) {
        gb0 gb0Var = this.d;
        vc0.d(gb0Var);
        return gb0Var.h();
    }

    @Override // com.snap.camerakit.internal.es5
    public final ks a(boolean z) throws IOException {
        gb0 gb0Var = this.d;
        if (gb0Var == null) {
            throw new IOException("stream wasn't created");
        }
        ff ffVarK = gb0Var.k();
        qj0 qj0Var = this.e;
        vc0.j(qj0Var, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int length = ffVarK.a.length / 2;
        ua3 ua3VarA = null;
        for (int i = 0; i < length; i++) {
            String str = ffVarK.a[i * 2];
            String strE = ffVarK.e(i);
            if (vc0.f(str, ":status")) {
                ua3VarA = w03.a("HTTP/1.1 " + strE);
            } else if (!h.contains(str)) {
                vc0.j(str, "name");
                vc0.j(strE, "value");
                arrayList.add(str);
                arrayList.add(rn.v(strE).toString());
            }
        }
        if (ua3VarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        ks ksVar = new ks();
        ksVar.b = qj0Var;
        ksVar.c = ua3VarA.b;
        ksVar.d = ua3VarA.c;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        qo5 qo5Var = new qo5();
        ArrayList arrayList2 = qo5Var.a;
        vc0.j(arrayList2, "<this>");
        vc0.j(strArr, "elements");
        List listAsList = Arrays.asList(strArr);
        vc0.i(listAsList, "asList(this)");
        arrayList2.addAll(listAsList);
        ksVar.f = qo5Var;
        if (z && ksVar.c == 100) {
            return null;
        }
        return ksVar;
    }

    @Override // com.snap.camerakit.internal.es5
    public final void d(w43 w43Var) throws IOException {
        int i;
        gb0 gb0Var;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = w43Var.d != null;
        ff ffVar = w43Var.c;
        ArrayList arrayList = new ArrayList((ffVar.a.length / 2) + 4);
        arrayList.add(new v45(v45.f, w43Var.b));
        yn3 yn3Var = v45.g;
        g43 g43Var = w43Var.a;
        vc0.j(g43Var, "url");
        String strB = g43Var.b();
        String strD = g43Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new v45(yn3Var, strB));
        String strD2 = w43Var.c.d("Host");
        if (strD2 != null) {
            arrayList.add(new v45(v45.i, strD2));
        }
        arrayList.add(new v45(v45.h, w43Var.a.a));
        int length = ffVar.a.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            String str = ffVar.a[i2 * 2];
            Locale locale = Locale.US;
            vc0.i(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && vc0.f(ffVar.e(i2), "trailers"))) {
                arrayList.add(new v45(lowerCase, ffVar.e(i2)));
            }
        }
        tl4 tl4Var = this.c;
        tl4Var.getClass();
        boolean z3 = !z2;
        synchronized (tl4Var.w) {
            synchronized (tl4Var) {
                try {
                    if (tl4Var.e > 1073741823) {
                        tl4Var.m(ql2.REFUSED_STREAM);
                    }
                    if (tl4Var.f) {
                        throw new xt1();
                    }
                    i = tl4Var.e;
                    tl4Var.e = i + 2;
                    gb0Var = new gb0(i, tl4Var, z3, false, null);
                    z = !z2 || tl4Var.t >= tl4Var.u || gb0Var.e >= gb0Var.f;
                    if (gb0Var.j()) {
                        tl4Var.b.put(Integer.valueOf(i), gb0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            tl4Var.w.q(z3, i, arrayList);
        }
        if (z) {
            tl4Var.w.flush();
        }
        this.d = gb0Var;
        if (this.f) {
            gb0 gb0Var2 = this.d;
            vc0.d(gb0Var2);
            ql2 ql2Var = ql2.CANCEL;
            vc0.j(ql2Var, "errorCode");
            if (gb0Var2.f(ql2Var, null)) {
                gb0Var2.b.b(gb0Var2.a, ql2Var);
            }
            throw new IOException("Canceled");
        }
        gb0 gb0Var3 = this.d;
        vc0.d(gb0Var3);
        z00 z00Var = gb0Var3.k;
        long j = this.b.g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        z00Var.c(j, timeUnit);
        gb0 gb0Var4 = this.d;
        vc0.d(gb0Var4);
        gb0Var4.l.c(this.b.h, timeUnit);
    }

    @Override // com.snap.camerakit.internal.es5
    public final void b() {
        this.f = true;
        gb0 gb0Var = this.d;
        if (gb0Var != null) {
            ql2 ql2Var = ql2.CANCEL;
            vc0.j(ql2Var, "errorCode");
            if (gb0Var.f(ql2Var, null)) {
                gb0Var.b.b(gb0Var.a, ql2Var);
            }
        }
    }

    @Override // com.snap.camerakit.internal.es5
    public final f25 c(z20 z20Var) {
        gb0 gb0Var = this.d;
        vc0.d(gb0Var);
        return gb0Var.i;
    }
}
