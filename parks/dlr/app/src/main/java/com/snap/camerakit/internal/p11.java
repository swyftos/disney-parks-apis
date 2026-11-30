package com.snap.camerakit.internal;

import android.content.Context;
import android.view.ViewStub;
import com.snap.camerakit.Session;
import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.extension.Extension;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class p11 implements Session.Builder {
    public String a;
    public i42 c;
    public Context d;
    public final LinkedHashMap b = new LinkedHashMap();
    public final pb1 e = new pb1();

    public final Session a() {
        Extension.Point pointExtend;
        dk0.t tVar;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        i42 i42Var = this.c;
        if (i42Var == null) {
            vc0.h("applicationInfo");
            throw null;
        }
        if (i42Var.equals(i42.q)) {
            Context context = this.d;
            if (context == null) {
                vc0.h("context");
                throw null;
            }
            i42 i42VarA = wt1.a(context, this.a, this.b);
            this.c = i42VarA;
            ((jr0) this).h = i42VarA;
        }
        LinkedHashMap linkedHashMap = this.b;
        jr0 jr0Var = (jr0) this;
        linkedHashMap.getClass();
        jr0Var.j = linkedHashMap;
        jr0Var.k = new AtomicReference(this.e);
        boolean andSet = wh0.c.getAndSet(true);
        if (!andSet) {
            ud0.a = new rr0(ud0.a);
        }
        vi0.b(Context.class, jr0Var.f);
        vi0.b(i42.class, jr0Var.h);
        vi0.b(sl3.class, jr0Var.i);
        vi0.b(Map.class, jr0Var.j);
        vi0.b(AtomicReference.class, jr0Var.k);
        vi0.b(Set.class, jr0Var.l);
        h11 h11Var = new h11(jr0Var.f, jr0Var.g, jr0Var.h, jr0Var.i, jr0Var.j, jr0Var.k, jr0Var.l);
        nj1 nj1Var = (nj1) h11Var.l.get();
        int i = xz3.c;
        qr3.a(3, "expectedSize");
        qp3 qp3VarB = new qp3(3).b((l45) h11Var.J0.get());
        Iterable iterable = (Iterable) h11Var.K0.get();
        iterable.getClass();
        if (qp3VarB.d != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                qp3VarB.b(it.next());
            }
        } else {
            qp3VarB.c(iterable);
        }
        bd4 bd4VarB = al3.b(qp3VarB.b((l45) h11Var.L0.get()).f());
        o62 o62Var = oi4.d;
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        nj1Var.a(bd4VarB.i(o62Var, mv3Var, jw1Var));
        nj1 nj1Var2 = (nj1) h11Var.l.get();
        kj5 kj5VarA = ((km1) ((tt5) h11Var.H0.get())).a();
        kr5 kr5Var = new kr5();
        kj5VarA.m(kr5Var);
        nj1Var2.a(kr5Var);
        pb1 pb1Var = (pb1) h11Var.f.get();
        if (pb1Var != null && (tVar = pb1Var.d) != null) {
            ((nj1) h11Var.l.get()).a(ki1.b(tVar.a((Session.Processor) h11Var.b.getValue())));
        }
        ((nj1) h11Var.l.get()).a(((bd4) h11Var.w0.get()).c0(new zm(h11Var)).i(o62Var, mv3Var, jw1Var));
        ((nj1) h11Var.l.get()).a(ki1.b((jv1) h11Var.N.get()));
        long jConvert2 = timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        long j = jConvert2 - jConvert;
        String str = andSet ? "warm" : "cold";
        ((cs1) h11Var.S.get()).a(new r56("session_build_latency", jConvert2, j).a("start_type", str));
        cs1 cs1Var = (cs1) h11Var.O.get();
        if (!bi1.a.equals(cs1Var)) {
            String str2 = "Session [" + str + "] built in " + j + "ms";
            vc0.j(str2, "message");
            cs1Var.a(new ag5(d65.INFO, "DefaultSession", str2, jConvert2));
        }
        Extension.Registry registry = (Extension.Registry) h11Var.m.get();
        if (registry != null && (pointExtend = registry.extend(h11Var, rn.h(rn.h(ez1.c(Session.class).toString(), " (Kotlin reflection is not available)", Utils.Str.EMPTY_STRING), "$", "."), (Extension.Transformer) null)) != null) {
            ((nj1) h11Var.l.get()).a(ki1.b(pointExtend));
            Session session = (Session) pointExtend.getValue();
            if (session != null) {
                return session;
            }
        }
        return h11Var;
    }

    public final Session.Builder apiToken(String str) {
        this.a = str;
        return this;
    }

    public final Session.Builder applicationId(String str) {
        return this;
    }

    public final Session.Builder attachTo(ViewStub viewStub, boolean z) {
        vc0.j(viewStub, "viewStub");
        if (viewStub.getParent() != null) {
            pb1 pb1Var = this.e;
            pb1Var.b = viewStub;
            pb1Var.c = z;
            return this;
        }
        throw new IllegalStateException("Expected ViewStub [" + viewStub + "] to have a non-null parent view!");
    }

    public final Session.Builder audioProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.e = tVar;
        return this;
    }

    public final Session build() throws Exception {
        try {
            return a();
        } catch (Exception e) {
            fu0.a.d("DefaultSession", e, "Failure while building a Session, sending it back to the caller and returning a no-op Session.", new Object[0]);
            Consumer consumer = this.e.k;
            u92 u92Var = null;
            if (consumer instanceof wv2) {
                consumer = null;
            }
            if (consumer != null) {
                consumer.accept(e);
                u92Var = u92.a;
            }
            if (u92Var != null) {
                return ty4.b;
            }
            throw e;
        }
    }

    public final Session.Builder configureLenses(Consumer consumer) {
        vc0.j(consumer, "withBuilder");
        pb1 pb1Var = this.e;
        pb1Var.getClass();
        pb1Var.l = consumer;
        return this;
    }

    public final Session.Builder configureWith(String str, String str2) {
        vc0.j(str, "key");
        vc0.j(str2, "value");
        this.b.put(str, str2);
        return this;
    }

    public final Session.Builder handleErrorsWith(Consumer consumer) {
        vc0.j(consumer, "errorHandler");
        pb1 pb1Var = this.e;
        pb1Var.getClass();
        pb1Var.k = consumer;
        return this;
    }

    public final Session.Builder imageProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.d = tVar;
        return this;
    }

    public final Session.Builder legalProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.j = tVar;
        return this;
    }

    public final Session.Builder locationProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.g = tVar;
        return this;
    }

    public final Session.Builder mediaProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.i = tVar;
        return this;
    }

    public final Session.Builder safeRenderAreaProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.h = tVar;
        return this;
    }

    public final Session.Builder userProcessorSource(dk0.t tVar) {
        vc0.j(tVar, "value");
        this.e.f = tVar;
        return this;
    }

    public final Session.Builder attachTo(ViewStub viewStub) {
        if (viewStub != null && viewStub.getParent() == null) {
            throw new IllegalStateException("Expected ViewStub [" + viewStub + "] to have a non-null parent view!");
        }
        pb1 pb1Var = this.e;
        pb1Var.b = viewStub;
        pb1Var.c = viewStub != null;
        return this;
    }
}
