package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class x implements g0 {
    private static final long s = TimeUnit.SECONDS.toMillis(5);
    private final d0 a;
    private final g b;
    private final String c;
    private final String d;
    private final l0 e;
    private final k0 f;
    private final f0 g;
    private final HandlerThread h;
    private final Handler i;
    private final u j;
    private final z k;
    private final Set<a0> l;
    private final e m;
    private final v0 n;
    final k0.b o;
    private boolean p;
    private boolean q;
    final a0 r;

    class a implements k0.b {
        a() {
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.k0.b
        public void a(k kVar) {
            if ("startEventForwarding".equals(kVar.b())) {
                x.this.t();
            } else {
                x.this.j.b(kVar);
            }
        }
    }

    x(d0 d0Var, String str, String str2, g gVar, e eVar, List<q> list, List<k> list2, v0 v0Var, a0 a0Var) {
        HandlerThread handlerThread = new HandlerThread("com.adobe.assurance.mobile.socketreconnectworker");
        this.h = handlerThread;
        a aVar = new a();
        this.o = aVar;
        this.p = false;
        this.q = false;
        this.a = d0Var;
        this.b = gVar;
        this.c = str;
        this.d = str2;
        this.l = new HashSet();
        this.m = eVar;
        this.n = v0Var;
        this.k = new z(v0Var);
        this.r = a0Var;
        v(a0Var);
        this.j = new u(this);
        handlerThread.start();
        this.i = new Handler(handlerThread.getLooper());
        f0 f0Var = new f0(this);
        this.g = f0Var;
        this.e = new l0(Executors.newSingleThreadExecutor(), f0Var, new c());
        this.f = new k0(aVar);
        if (list2 != null) {
            Iterator it = new ArrayList(list2).iterator();
            while (it.hasNext()) {
                u((k) it.next());
            }
        } else {
            this.q = true;
        }
        if (list != null) {
            Iterator<q> it2 = list.iterator();
            while (it2.hasNext()) {
                h(it2.next());
            }
        }
    }

    private void i() {
        this.e.g();
        this.f.c();
        this.h.quit();
        this.q = true;
        this.m.b(null);
        this.a.a();
    }

    private void p() {
        for (a0 a0Var : this.l) {
            if (a0Var != null) {
                a0Var.a();
            }
        }
    }

    private void q(f fVar) {
        for (a0 a0Var : this.l) {
            if (a0Var != null) {
                a0Var.b(fVar);
            }
        }
    }

    private void r(f fVar) {
        q(fVar);
        this.l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.e.l();
        this.k.d();
        p();
        if (this.q) {
            Iterator<k> it = this.a.b().iterator();
            while (it.hasNext()) {
                u(it.next());
            }
        }
        this.j.c();
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.g0
    public void a(f0 f0Var, String str) {
        try {
            if (this.f.a(new k(str))) {
                return;
            }
            ed.t.f("Assurance", "AssuranceSession", "Cannnot process the inbound Assurance event from server, problem queuing event in inboundEventsQueue", new Object[0]);
        } catch (UnsupportedCharsetException e) {
            ed.t.f("Assurance", "AssuranceSession", String.format("Unable to marshal inbound event due to encoding. Error - %s", e.getLocalizedMessage()), new Object[0]);
        } catch (JSONException e2) {
            ed.t.f("Assurance", "AssuranceSession", String.format("Unable to marshal inbound event due to json format. Error - %s", e2.getLocalizedMessage()), new Object[0]);
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.g0
    public void b(f0 f0Var, f0.c cVar) {
        this.k.g(cVar);
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.g0
    public void c(f0 f0Var) {
        ed.t.a("Assurance", "AssuranceSession", "Websocket connected.", new Object[0]);
        this.p = false;
        this.m.b(f0Var.k());
        this.f.b();
        if (this.e.f()) {
            return;
        }
        this.e.j();
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.g0
    public void d(f0 f0Var, String str, int i, boolean z) {
        if (i == 1000) {
            i();
            this.k.e(i);
            this.j.e();
            r(null);
            return;
        }
        if (i != 4400) {
            switch (i) {
                case 4900:
                case 4901:
                case 4902:
                case 4903:
                    break;
                default:
                    ed.t.f("Assurance", "AssuranceSession", String.format("Abnornmal closure of websocket. Reason - %s and closeCode - %s", str, Integer.valueOf(i)), new Object[0]);
                    if (!this.p) {
                        this.e.h();
                        this.j.d(i);
                        q(i.a(i));
                        if (!this.k.a()) {
                            this.p = true;
                            this.k.f();
                            ed.t.f("Assurance", "AssuranceSession", "Assurance disconnected, attempting to reconnect..", new Object[0]);
                        }
                    }
                    this.i.postDelayed(new Runnable() { // from class: com.adobe.marketing.mobile.assurance.internal.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.j();
                        }
                    }, this.p ? s : 0L);
                    break;
            }
            return;
        }
        i();
        this.k.e(i);
        this.j.d(i);
        this.j.e();
        r(i.a(i));
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.g0
    public void e(f0 f0Var) {
    }

    void h(q qVar) {
        this.j.a(qVar);
    }

    void j() {
        String strC = e0.c(this.b);
        String strE = this.a.e(true);
        if (td.m.a(strE)) {
            String strA = this.m.a();
            if (strA == null) {
                ed.t.a("Assurance", "AssuranceSession", "Cannot connect. No orgId from Configuration state or stored url.", new Object[0]);
                return;
            } else {
                strE = Uri.parse(strA).getQueryParameter("orgId");
                ed.t.a("Assurance", "AssuranceSession", "Using orgId from stored reconnection url.", new Object[0]);
            }
        }
        String str = String.format("wss://connect%s.griffon.adobe.com/client/v1?sessionId=%s&token=%s&orgId=%s&clientId=%s", strC, this.c, this.d, strE, this.a.c());
        ed.t.a("Assurance", "AssuranceSession", "Connecting to session with URL: " + str, new Object[0]);
        this.g.i(str);
    }

    void k() {
        f0 f0Var = this.g;
        if (f0Var != null && f0Var.l() != f0.c.CLOSED) {
            this.g.j();
        }
        i();
        this.j.e();
    }

    g l() {
        return this.b;
    }

    v0 m() {
        return this.n;
    }

    String n() {
        return this.c;
    }

    void o(j jVar, String str) {
        this.k.b(jVar, str);
    }

    void s(Activity activity) {
        this.k.c(activity);
    }

    void u(k kVar) {
        if (kVar == null) {
            ed.t.f("Assurance", "AssuranceSession", "Assurance cannot send event, event cannot be null.", new Object[0]);
        } else {
            if (this.e.c(kVar)) {
                return;
            }
            ed.t.b("Assurance", "AssuranceSession", "Assurance cannot send event, problem queuing event in outBoundEventQueue", new Object[0]);
        }
    }

    void v(a0 a0Var) {
        if (a0Var != null) {
            this.l.add(a0Var);
        }
    }

    void w(a0 a0Var) {
        if (a0Var != null) {
            this.l.remove(a0Var);
        }
    }
}
