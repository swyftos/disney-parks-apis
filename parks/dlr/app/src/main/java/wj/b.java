package wj;

import ak.dg;
import ak.f2;
import ak.j8;
import ak.k5;
import ak.kd;
import ak.l1;
import ak.l5;
import ak.m0;
import ak.oe;
import ak.p3;
import ak.p8;
import ak.q7;
import ak.qk;
import ak.rc;
import ak.rm;
import ak.t4;
import ak.u2;
import ak.u3;
import ak.ub;
import ak.uj;
import ak.v2;
import ak.v5;
import ak.v8;
import ak.vj;
import ak.wg;
import ak.x7;
import ak.xc;
import ak.yc;
import ak.yi;
import ak.zj;
import android.app.Application;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import dj.d;
import gj.h;
import gj.t;
import gj.u;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b {
    public static cj.c t = new cj.c("CsApplicationModule");
    public static b u;
    public final Application a;
    public final l5 b;
    public final t c;
    public final u2 d;
    public final u3 e;
    public final u f;
    public final dj.a g;
    public final ExecutorService h;
    public final oe i;
    public final ej.b j;
    public final rm k;
    public final q7 l;
    public final p8 m;
    public final yc n;
    public final m0 o;
    public final di.a p;
    public final v2 q;
    public final qk r;
    public final rc s;

    public b(Application application) {
        this.a = application;
        pi.a aVarH = pi.a.h(application);
        this.c = new t();
        this.d = new u2();
        this.e = new u3(application);
        this.f = new u();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.h = executorServiceNewSingleThreadExecutor;
        d dVarG = aVarH.getPreferencesStore();
        dj.a aVar = new dj.a(dVarG);
        this.g = aVar;
        l5 l5Var = new l5(dVarG, new cj.c("InSampleIntervalValidator"));
        this.b = l5Var;
        oe oeVar = new oe(aVarH.getConfiguration(), l5Var, dVarG);
        this.i = oeVar;
        rc rcVar = new rc(oeVar);
        this.s = rcVar;
        ej.b bVar = new ej.b(application, rcVar, new dg(), aVar, dVarG, vj.a.a, ub.a);
        this.j = bVar;
        q7 q7Var = new q7(aVarH.e(), bVar, aVarH.getConfiguration());
        this.l = q7Var;
        l1 l1Var = new l1(xc.f);
        qk qkVar = new qk();
        this.r = qkVar;
        x7 x7Var = new x7(new j8(aVarH.e()), new v8(aVarH.e()));
        rm rmVar = new rm(xc.d, new uj(l1Var, application, x7Var, new wg(application, l1Var, new t(), new f2() { // from class: wj.a
            @Override // ak.f2
            public final Object get() {
                return vj.a();
            }
        }, x7Var), q7Var, rcVar, qkVar), ContentsquareModule.c(application).a());
        this.k = rmVar;
        q7Var.d = rmVar;
        this.m = new p8(new k5(application.getApplicationContext(), bVar), q7Var, executorServiceNewSingleThreadExecutor, rcVar, aVarH.getConfiguration(), dVarG, new t4(), new v5(aVarH.getConfiguration()));
        this.n = new yc(new bj.a(), new kd(application.getApplicationContext(), new h()));
        this.o = new m0(new zj(aVarH.getConfiguration()), new SrmKeysCache(new h(), application.getApplicationContext().getFilesDir().getAbsolutePath()), new yi(new h(), application.getApplicationContext().getFilesDir().getAbsolutePath()), aVarH.getConfiguration(), aVarH.e().getBuildInformation());
        this.p = new di.a(aVarH.getConfiguration(), dVarG, oeVar);
        this.q = new v2();
    }

    public static b i() {
        return u;
    }

    public static b j(Application application) {
        if (u == null) {
            u = new b(application);
            t.f("CsApplicationModule singleton is now initialized.");
        }
        return u;
    }

    public rc a() {
        return this.s;
    }

    public Application b() {
        return this.a;
    }

    public di.a c() {
        return this.p;
    }

    public q7 d() {
        return this.l;
    }

    public p8 e() {
        return this.m;
    }

    public dj.a f() {
        return this.g;
    }

    public qk g() {
        return this.r;
    }

    public p3 h() {
        return this.k;
    }

    public yc k() {
        return this.n;
    }

    public oe l() {
        return this.i;
    }

    public ej.c m() {
        return this.j;
    }

    public m0 n() {
        return this.o;
    }

    public u3 o() {
        return this.e;
    }

    public u p() {
        return this.f;
    }

    public u2 q() {
        return this.d;
    }

    public v2 r() {
        return this.q;
    }
}
