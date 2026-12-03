package androidx.work.impl;

import T1.c;
import android.content.Context;
import androidx.room.e;
import androidx.room.f;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p024e2.h;
import p059l2.k;
import p059l2.n;
import p059l2.q;
import p059l2.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class WorkDatabase extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f12948l = TimeUnit.DAYS.toMillis(1);

    class a implements c.InterfaceC0047c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f12949a;

        a(Context context) {
            this.f12949a = context;
        }

        @Override // T1.c.InterfaceC0047c
        public c a(c.b bVar) {
            c.b.a aVarA = c.b.a(this.f12949a);
            aVarA.c(bVar.f4290b).b(bVar.f4291c).d(true);
            return new U1.c().a(aVarA.a());
        }
    }

    class b extends f.b {
        b() {
        }

        @Override // androidx.room.f.b
        public void c(T1.b bVar) {
            super.c(bVar);
            bVar.beginTransaction();
            try {
                bVar.q(WorkDatabase.y());
                bVar.C();
            } finally {
                bVar.K();
            }
        }
    }

    public static WorkDatabase u(Context context, Executor executor, boolean z4) {
        f.a aVarA;
        if (z4) {
            aVarA = e.c(context, WorkDatabase.class).c();
        } else {
            aVarA = e.a(context, WorkDatabase.class, h.d());
            aVarA.f(new a(context));
        }
        return (WorkDatabase) aVarA.g(executor).a(w()).b(androidx.work.impl.a.f12958a).b(new androidx.work.impl.a.h(context, 2, 3)).b(androidx.work.impl.a.f12959b).b(androidx.work.impl.a.f12960c).b(new androidx.work.impl.a.h(context, 5, 6)).b(androidx.work.impl.a.f12961d).b(androidx.work.impl.a.f12962e).b(androidx.work.impl.a.f12963f).b(new androidx.work.impl.a.i(context)).b(new androidx.work.impl.a.h(context, 10, 11)).b(androidx.work.impl.a.f12964g).e().d();
    }

    static f.b w() {
        return new b();
    }

    static long x() {
        return System.currentTimeMillis() - f12948l;
    }

    static String y() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + x() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    public abstract p059l2.h A();

    public abstract k B();

    public abstract n C();

    public abstract q D();

    public abstract t E();

    public abstract p059l2.b v();

    public abstract p059l2.e z();
}
