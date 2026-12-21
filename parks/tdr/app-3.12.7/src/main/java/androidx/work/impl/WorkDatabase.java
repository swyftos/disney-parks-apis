package androidx.work.impl;

import S1.c;
import android.content.Context;
import androidx.room.e;
import androidx.room.f;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p043d2.h;
import p134k2.k;
import p134k2.n;
import p134k2.q;
import p134k2.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class WorkDatabase extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f22300l = TimeUnit.DAYS.toMillis(1);

    class a implements c.InterfaceC0117c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f22301a;

        a(Context context) {
            this.f22301a = context;
        }

        @Override // S1.c.InterfaceC0117c
        public c a(c.b bVar) {
            c.b.a aVarA = c.b.a(this.f22301a);
            aVarA.c(bVar.f11045b).b(bVar.f11046c).d(true);
            return new T1.c().a(aVarA.a());
        }
    }

    class b extends f.b {
        b() {
        }

        @Override // androidx.room.f.b
        public void c(S1.b bVar) {
            super.c(bVar);
            bVar.beginTransaction();
            try {
                bVar.r(WorkDatabase.y());
                bVar.G();
            } finally {
                bVar.N();
            }
        }
    }

    public static WorkDatabase u(Context context, Executor executor, boolean z10) {
        f.a aVarA;
        if (z10) {
            aVarA = e.c(context, WorkDatabase.class).c();
        } else {
            aVarA = e.a(context, WorkDatabase.class, h.d());
            aVarA.f(new a(context));
        }
        return (WorkDatabase) aVarA.g(executor).a(w()).b(androidx.work.impl.a.f22310a).b(new androidx.work.impl.a.h(context, 2, 3)).b(androidx.work.impl.a.f22311b).b(androidx.work.impl.a.f22312c).b(new androidx.work.impl.a.h(context, 5, 6)).b(androidx.work.impl.a.f22313d).b(androidx.work.impl.a.f22314e).b(androidx.work.impl.a.f22315f).b(new androidx.work.impl.a.i(context)).b(new androidx.work.impl.a.h(context, 10, 11)).b(androidx.work.impl.a.f22316g).e().d();
    }

    static f.b w() {
        return new b();
    }

    static long x() {
        return System.currentTimeMillis() - f22300l;
    }

    static String y() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + x() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract p134k2.h A();

    public abstract k B();

    public abstract n C();

    public abstract q D();

    public abstract t E();

    public abstract p134k2.b v();

    public abstract p134k2.e z();
}
