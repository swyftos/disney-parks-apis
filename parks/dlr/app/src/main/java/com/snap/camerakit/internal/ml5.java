package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.net.ProtocolException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ml5 extends h30 implements ss, gc0 {
    public final e11 a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public volatile boolean c;

    public ml5(e11 e11Var) {
        this.a = e11Var;
    }

    public final ew2 a(q16 q16Var) {
        for (ew2 ew2Var : this.b.values()) {
            if (ew2Var.c.equals(q16Var)) {
                return ew2Var;
            }
        }
        return null;
    }

    public final void b(n5 n5Var, int i, String str) {
        Consumer consumer;
        ew2 ew2VarA = a(n5Var);
        if (ew2VarA == null || (consumer = ew2VarA.d) == null) {
            return;
        }
        consumer.accept(new fi(ew2VarA.b, 3, "WebSocket Close", i45.e(new y56(":websocket_close_code", String.valueOf(i)), new y56(":websocket_close_reason", str)), x84.a, "application/json"));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c = true;
        synchronized (this.b) {
            try {
                Iterator it = this.b.values().iterator();
                while (it.hasNext()) {
                    z82 z82Var = ((ew2) it.next()).c.g;
                    vc0.d(z82Var);
                    z82Var.d();
                }
                this.b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(c8 c8Var, Consumer consumer) {
        ew2 ew2Var;
        Map mapUnmodifiableMap;
        vc0.j(consumer, "onResponse");
        if (c8Var.g) {
            ew2 ew2Var2 = (ew2) this.b.get(c8Var.a.toString());
            if (ew2Var2 != null) {
                ew2Var2.d.accept(new fi(ew2Var2.b, 3, "WebSocket Close", bi.a, x84.a, "application/json"));
                z82 z82Var = ew2Var2.c.g;
                vc0.d(z82Var);
                z82Var.d();
                this.b.remove(c8Var.a.toString());
                return;
            }
            return;
        }
        String str = (String) c8Var.f.get(":websocket_subscription_id");
        if (str != null) {
            if (str.length() <= 0 || (ew2Var = (ew2) this.b.get(str)) == null) {
                return;
            }
            if (c8Var.e.equals("application/octet-stream")) {
                yn3 yn3Var = yn3.d;
                ew2Var.c.g(2, si2.d(c8Var.d));
                return;
            }
            byte[] bArr = c8Var.d;
            Charset charset = hn0.a;
            String str2 = new String(bArr, charset);
            n5 n5Var = ew2Var.c;
            byte[] bytes = str2.getBytes(charset);
            vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
            yn3 yn3Var2 = new yn3(bytes);
            yn3Var2.c = str2;
            n5Var.g(1, yn3Var2);
            return;
        }
        ok2 ok2VarA = new ok2().a(c8Var.c);
        String str3 = (String) c8Var.f.get(":websocket_protocols");
        if (str3 != null) {
            qo5 qo5Var = ok2VarA.c;
            qo5Var.getClass();
            o86.b("Sec-WebSocket-Protocol");
            o86.c(str3, "Sec-WebSocket-Protocol");
            qo5Var.a.add("Sec-WebSocket-Protocol");
            qo5Var.a.add(rn.v(str3).toString());
        }
        e11 e11Var = this.a;
        w43 w43VarC = ok2VarA.c();
        n5 n5Var2 = new n5(m72.h, w43VarC, this, new Random(), 0, e11Var.y);
        if (w43VarC.c.d("Sec-WebSocket-Extensions") != null) {
            n5Var2.e(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        } else {
            gr0 gr0Var = new gr0();
            gr0Var.a = e11Var.a;
            gr0Var.b = e11Var.b;
            wt.f(e11Var.c, gr0Var.c);
            wt.f(e11Var.d, gr0Var.d);
            gr0Var.e = e11Var.e;
            gr0Var.f = e11Var.f;
            gr0Var.g = e11Var.g;
            gr0Var.h = e11Var.h;
            gr0Var.i = e11Var.i;
            gr0Var.j = e11Var.j;
            gr0Var.k = e11Var.k;
            gr0Var.l = e11Var.l;
            gr0Var.m = e11Var.m;
            gr0Var.n = e11Var.n;
            gr0Var.o = e11Var.o;
            gr0Var.p = e11Var.p;
            gr0Var.q = e11Var.q;
            gr0Var.r = e11Var.r;
            gr0Var.s = e11Var.s;
            gr0Var.t = e11Var.t;
            gr0Var.u = e11Var.u;
            gr0Var.v = e11Var.v;
            gr0Var.w = e11Var.w;
            gr0Var.x = e11Var.x;
            gr0Var.y = e11Var.y;
            gr0Var.z = e11Var.z;
            gr0Var.e = bf3.i();
            List list = n5.w;
            vc0.j(list, "protocols");
            ArrayList arrayList = new ArrayList(list);
            qj0 qj0Var = qj0.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(qj0Var) && !arrayList.contains(qj0.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
            }
            if (arrayList.contains(qj0Var) && arrayList.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
            }
            if (arrayList.contains(qj0.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(qj0.SPDY_3);
            if (!arrayList.equals(gr0Var.r)) {
                gr0Var.z = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            vc0.i(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            gr0Var.r = listUnmodifiableList;
            e11 e11Var2 = new e11(gr0Var);
            new LinkedHashMap();
            g43 g43Var = w43VarC.a;
            String str4 = w43VarC.b;
            sp3 sp3Var = w43VarC.d;
            LinkedHashMap linkedHashMap = w43VarC.e.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(w43VarC.e);
            qo5 qo5VarA = w43VarC.c.a();
            qo5VarA.c("Upgrade", "websocket");
            qo5VarA.c("Connection", "Upgrade");
            String str5 = n5Var2.f;
            vc0.j(str5, "value");
            qo5VarA.c("Sec-WebSocket-Key", str5);
            qo5VarA.c("Sec-WebSocket-Version", "13");
            qo5VarA.c("Sec-WebSocket-Extensions", "permessage-deflate");
            if (g43Var == null) {
                throw new IllegalStateException("url == null");
            }
            ff ffVarA = qo5VarA.a();
            if (linkedHashMap.isEmpty()) {
                mapUnmodifiableMap = bi.a;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                vc0.i(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            w43 w43Var = new w43(g43Var, str4, ffVarA, sp3Var, mapUnmodifiableMap);
            z82 z82Var2 = new z82(e11Var2, w43Var, true);
            n5Var2.g = z82Var2;
            yo5 yo5Var = new yo5(n5Var2, w43Var);
            if (!z82Var2.g.compareAndSet(false, true)) {
                throw new IllegalStateException("Already Executed");
            }
            u21 u21Var = u21.a;
            z82Var2.h = u21.a.b();
            z82Var2.e.getClass();
            e11Var2.a.b(new te1(z82Var2, yo5Var));
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        String str6 = c8Var.a;
        concurrentHashMap.put(str6, new ew2(str6, c8Var, n5Var2, consumer));
    }

    public final void j(n5 n5Var, int i, String str) {
        Consumer consumer;
        ew2 ew2VarA = a(n5Var);
        if (ew2VarA == null || (consumer = ew2VarA.d) == null) {
            return;
        }
        consumer.accept(new fi(ew2VarA.b, 3, "WebSocket Close", i45.e(new y56(":websocket_close_code", String.valueOf(i)), new y56(":websocket_close_reason", str)), x84.a, "application/json"));
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    public final void c(n5 n5Var, String str) {
        Consumer consumer;
        ew2 ew2VarA = a(n5Var);
        if (ew2VarA == null || (consumer = ew2VarA.d) == null) {
            return;
        }
        c8 c8Var = ew2VarA.b;
        bi biVar = bi.a;
        byte[] bytes = str.getBytes(hn0.a);
        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        consumer.accept(new fi(c8Var, 1, "WebSocket Message", biVar, bytes, "application/json"));
    }
}
