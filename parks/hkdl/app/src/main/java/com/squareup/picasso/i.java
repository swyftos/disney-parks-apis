package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.venuenext.vnfmdata.data.Order;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
class i {
    final b a;
    final Context b;
    final ExecutorService c;
    final j d;
    final Map<String, com.squareup.picasso.c> e;
    final Map<Object, com.squareup.picasso.a> f;
    final Map<Object, com.squareup.picasso.a> g;
    final Set<Object> h;
    final Handler i;
    final Handler j;
    final d k;
    final f0 l;
    final List<com.squareup.picasso.c> m;
    final c n;
    final boolean o;
    boolean p;

    private static class a extends Handler {
        private final i a;

        /* JADX INFO: renamed from: com.squareup.picasso.i$a$a, reason: collision with other inner class name */
        class RunnableC0013a implements Runnable {
            final /* synthetic */ Message a;

            RunnableC0013a(Message message) {
                this.a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unknown handler message received: " + this.a.what);
            }
        }

        a(Looper looper, i iVar) {
            super(looper);
            this.a = iVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.a.v((com.squareup.picasso.a) message.obj);
                    break;
                case 2:
                    this.a.o((com.squareup.picasso.a) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    v.o.post(new RunnableC0013a(message));
                    break;
                case 4:
                    this.a.p((com.squareup.picasso.c) message.obj);
                    break;
                case 5:
                    this.a.u((com.squareup.picasso.c) message.obj);
                    break;
                case 6:
                    this.a.q((com.squareup.picasso.c) message.obj, false);
                    break;
                case 7:
                    this.a.n();
                    break;
                case Order.State.DeliveryFailed /* 9 */:
                    this.a.r((NetworkInfo) message.obj);
                    break;
                case Order.State.SubmissionFailed /* 10 */:
                    this.a.m(message.arg1 == 1);
                    break;
                case Order.State.PaymentFailed /* 11 */:
                    this.a.s(message.obj);
                    break;
                case Order.State.OrderCancelled /* 12 */:
                    this.a.t(message.obj);
                    break;
            }
        }
    }

    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class c extends BroadcastReceiver {
        private final i a;

        c(i iVar) {
            this.a = iVar;
        }

        void a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.a.o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.a.b.registerReceiver(this, intentFilter);
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    this.a.b(intent.getBooleanExtra("state", false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.a.f(((ConnectivityManager) k0.o(context, "connectivity")).getActiveNetworkInfo());
            }
        }
    }

    i(Context context, ExecutorService executorService, Handler handler, j jVar, d dVar, f0 f0Var) {
        b bVar = new b();
        this.a = bVar;
        bVar.start();
        k0.i(bVar.getLooper());
        this.b = context;
        this.c = executorService;
        this.e = new LinkedHashMap();
        this.f = new WeakHashMap();
        this.g = new WeakHashMap();
        this.h = new LinkedHashSet();
        this.i = new a(bVar.getLooper(), this);
        this.d = jVar;
        this.j = handler;
        this.k = dVar;
        this.l = f0Var;
        this.m = new ArrayList(4);
        this.p = k0.q(context);
        this.o = k0.p(context, "android.permission.ACCESS_NETWORK_STATE");
        c cVar = new c(this);
        this.n = cVar;
        cVar.a();
    }

    private void a(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        Bitmap bitmap = cVar.m;
        if (bitmap != null) {
            bitmap.prepareToDraw();
        }
        this.m.add(cVar);
        if (this.i.hasMessages(7)) {
            return;
        }
        this.i.sendEmptyMessageDelayed(7, 200L);
    }

    private void i() {
        if (this.f.isEmpty()) {
            return;
        }
        Iterator<com.squareup.picasso.a> it = this.f.values().iterator();
        while (it.hasNext()) {
            com.squareup.picasso.a next = it.next();
            it.remove();
            if (next.g().m) {
                k0.t("Dispatcher", "replaying", next.i().d());
            }
            w(next, false);
        }
    }

    private void j(List<com.squareup.picasso.c> list) {
        if (list == null || list.isEmpty() || !list.get(0).q().m) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (com.squareup.picasso.c cVar : list) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(k0.k(cVar));
        }
        k0.t("Dispatcher", "delivered", sb.toString());
    }

    private void k(com.squareup.picasso.a aVar) {
        Object objK = aVar.k();
        if (objK != null) {
            aVar.k = true;
            this.f.put(objK, aVar);
        }
    }

    private void l(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a aVarH = cVar.h();
        if (aVarH != null) {
            k(aVarH);
        }
        List<com.squareup.picasso.a> listI = cVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                k(listI.get(i));
            }
        }
    }

    void b(boolean z) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(10, z ? 1 : 0, 0));
    }

    void c(com.squareup.picasso.a aVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    void d(com.squareup.picasso.c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    void e(com.squareup.picasso.c cVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    void f(NetworkInfo networkInfo) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    void g(com.squareup.picasso.c cVar) {
        Handler handler = this.i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500L);
    }

    void h(com.squareup.picasso.a aVar) {
        Handler handler = this.i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    void m(boolean z) {
        this.p = z;
    }

    void n() {
        ArrayList arrayList = new ArrayList(this.m);
        this.m.clear();
        Handler handler = this.j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        j(arrayList);
    }

    void o(com.squareup.picasso.a aVar) {
        String strD = aVar.d();
        com.squareup.picasso.c cVar = this.e.get(strD);
        if (cVar != null) {
            cVar.f(aVar);
            if (cVar.c()) {
                this.e.remove(strD);
                if (aVar.g().m) {
                    k0.t("Dispatcher", "canceled", aVar.i().d());
                }
            }
        }
        if (this.h.contains(aVar.j())) {
            this.g.remove(aVar.k());
            if (aVar.g().m) {
                k0.u("Dispatcher", "canceled", aVar.i().d(), "because paused request got canceled");
            }
        }
        com.squareup.picasso.a aVarRemove = this.f.remove(aVar.k());
        if (aVarRemove == null || !aVarRemove.g().m) {
            return;
        }
        k0.u("Dispatcher", "canceled", aVarRemove.i().d(), "from replaying");
    }

    void p(com.squareup.picasso.c cVar) {
        if (r.shouldWriteToMemoryCache(cVar.p())) {
            this.k.b(cVar.n(), cVar.s());
        }
        this.e.remove(cVar.n());
        a(cVar);
        if (cVar.q().m) {
            k0.u("Dispatcher", "batched", k0.k(cVar), "for completion");
        }
    }

    void q(com.squareup.picasso.c cVar, boolean z) {
        if (cVar.q().m) {
            String strK = k0.k(cVar);
            StringBuilder sb = new StringBuilder();
            sb.append("for error");
            sb.append(z ? " (will replay)" : "");
            k0.u("Dispatcher", "batched", strK, sb.toString());
        }
        this.e.remove(cVar.n());
        a(cVar);
    }

    void r(NetworkInfo networkInfo) {
        ExecutorService executorService = this.c;
        if (executorService instanceof a0) {
            ((a0) executorService).a(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        i();
    }

    void s(Object obj) {
        if (this.h.add(obj)) {
            Iterator<com.squareup.picasso.c> it = this.e.values().iterator();
            while (it.hasNext()) {
                com.squareup.picasso.c next = it.next();
                boolean z = next.q().m;
                com.squareup.picasso.a aVarH = next.h();
                List<com.squareup.picasso.a> listI = next.i();
                boolean z2 = (listI == null || listI.isEmpty()) ? false : true;
                if (aVarH != null || z2) {
                    if (aVarH != null && aVarH.j().equals(obj)) {
                        next.f(aVarH);
                        this.g.put(aVarH.k(), aVarH);
                        if (z) {
                            k0.u("Dispatcher", "paused", aVarH.b.d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z2) {
                        for (int size = listI.size() - 1; size >= 0; size--) {
                            com.squareup.picasso.a aVar = listI.get(size);
                            if (aVar.j().equals(obj)) {
                                next.f(aVar);
                                this.g.put(aVar.k(), aVar);
                                if (z) {
                                    k0.u("Dispatcher", "paused", aVar.b.d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.c()) {
                        it.remove();
                        if (z) {
                            k0.u("Dispatcher", "canceled", k0.k(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    void t(Object obj) {
        if (this.h.remove(obj)) {
            Iterator<com.squareup.picasso.a> it = this.g.values().iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                com.squareup.picasso.a next = it.next();
                if (next.j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    void u(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        boolean z = false;
        if (this.c.isShutdown()) {
            q(cVar, false);
            return;
        }
        if (cVar.w(this.p, this.o ? ((ConnectivityManager) k0.o(this.b, "connectivity")).getActiveNetworkInfo() : null)) {
            if (cVar.q().m) {
                k0.t("Dispatcher", "retrying", k0.k(cVar));
            }
            if (cVar.k() instanceof t.a) {
                cVar.i |= s.NO_CACHE.index;
            }
            cVar.n = this.c.submit(cVar);
            return;
        }
        if (this.o && cVar.x()) {
            z = true;
        }
        q(cVar, z);
        if (z) {
            l(cVar);
        }
    }

    void v(com.squareup.picasso.a aVar) {
        w(aVar, true);
    }

    void w(com.squareup.picasso.a aVar, boolean z) {
        if (this.h.contains(aVar.j())) {
            this.g.put(aVar.k(), aVar);
            if (aVar.g().m) {
                k0.u("Dispatcher", "paused", aVar.b.d(), "because tag '" + aVar.j() + "' is paused");
                return;
            }
            return;
        }
        com.squareup.picasso.c cVar = this.e.get(aVar.d());
        if (cVar != null) {
            cVar.b(aVar);
            return;
        }
        if (this.c.isShutdown()) {
            if (aVar.g().m) {
                k0.u("Dispatcher", "ignored", aVar.b.d(), "because shut down");
                return;
            }
            return;
        }
        com.squareup.picasso.c cVarG = com.squareup.picasso.c.g(aVar.g(), this, this.k, this.l, aVar);
        cVarG.n = this.c.submit(cVarG);
        this.e.put(aVar.d(), cVarG);
        if (z) {
            this.f.remove(aVar.k());
        }
        if (aVar.g().m) {
            k0.t("Dispatcher", "enqueued", aVar.b.d());
        }
    }
}
