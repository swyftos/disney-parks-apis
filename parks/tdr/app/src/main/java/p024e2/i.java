package p024e2;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.p005lifecycle.LiveData;
import androidx.work.R$bool;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p019d2.d;
import p019d2.e;
import p019d2.l;
import p019d2.n;
import p019d2.o;
import p019d2.q;
import p019d2.u;
import p019d2.v;
import p019d2.w;
import p034g2.c;
import p059l2.p;
import p064m2.f;
import p064m2.j;
import p068n2.b;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f17215j = l.f("WorkManagerImpl");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static i f17216k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static i f17217l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f17218m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f17219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f17220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkDatabase f17221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p068n2.a f17222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<e> f17223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f17224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f17225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f17226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f17227i;

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    class a implements p051k.a<List<p.c>, u> {
        a() {
        }

        @Override // p051k.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u apply(List<p.c> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).a();
        }
    }

    public i(Context context, androidx.work.a aVar, p068n2.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }

    public static void i(Context context, androidx.work.a aVar) {
        synchronized (f17218m) {
            try {
                i iVar = f17216k;
                if (iVar != null && f17217l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (iVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f17217l == null) {
                        f17217l = new i(applicationContext, aVar, new b(aVar.l()));
                    }
                    f17216k = f17217l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static i o() {
        synchronized (f17218m) {
            try {
                i iVar = f17216k;
                if (iVar != null) {
                    return iVar;
                }
                return f17217l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i p(Context context) {
        i iVarO;
        synchronized (f17218m) {
            try {
                iVarO = o();
                if (iVarO == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof androidx.work.a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    i(applicationContext, ((androidx.work.a.c) applicationContext).a());
                    iVarO = p(applicationContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVarO;
    }

    private void v(Context context, androidx.work.a aVar, p068n2.a aVar2, WorkDatabase workDatabase, List<e> list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f17219a = applicationContext;
        this.f17220b = aVar;
        this.f17222d = aVar2;
        this.f17221c = workDatabase;
        this.f17223e = list;
        this.f17224f = dVar;
        this.f17225g = new f(workDatabase);
        this.f17226h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f17222d.b(new ForceStopRunnable(applicationContext, this));
    }

    public void A(String str, WorkerParameters.a aVar) {
        this.f17222d.b(new p064m2.i(this, str, aVar));
    }

    public void B(String str) {
        this.f17222d.b(new j(this, str, true));
    }

    public void C(String str) {
        this.f17222d.b(new j(this, str, false));
    }

    @Override // p019d2.v
    public o a(String str) {
        p064m2.a aVarC = p064m2.a.c(str, this, true);
        this.f17222d.b(aVarC);
        return aVarC.d();
    }

    @Override // p019d2.v
    public o c(List<? extends w> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    @Override // p019d2.v
    public o d(String str, d dVar, q qVar) {
        return l(str, dVar, qVar).a();
    }

    @Override // p019d2.v
    public o f(String str, e eVar, List<n> list) {
        return new g(this, str, eVar, list).a();
    }

    @Override // p019d2.v
    public LiveData<u> h(UUID uuid) {
        return p064m2.d.a(this.f17221c.D().r(Collections.singletonList(uuid.toString())), new a(), this.f17222d);
    }

    public o j(UUID uuid) {
        p064m2.a aVarB = p064m2.a.b(uuid, this);
        this.f17222d.b(aVarB);
        return aVarB.d();
    }

    public List<e> k(Context context, androidx.work.a aVar, p068n2.a aVar2) {
        return Arrays.asList(f.a(context, this), new p029f2.b(context, aVar, aVar2, this));
    }

    public g l(String str, d dVar, q qVar) {
        return new g(this, str, dVar == d.KEEP ? e.KEEP : e.REPLACE, Collections.singletonList(qVar));
    }

    public Context m() {
        return this.f17219a;
    }

    public androidx.work.a n() {
        return this.f17220b;
    }

    public f q() {
        return this.f17225g;
    }

    public d r() {
        return this.f17224f;
    }

    public List<e> s() {
        return this.f17223e;
    }

    public WorkDatabase t() {
        return this.f17221c;
    }

    public p068n2.a u() {
        return this.f17222d;
    }

    public void w() {
        synchronized (f17218m) {
            try {
                this.f17226h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f17227i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f17227i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x() {
        c.b(m());
        t().D().h();
        f.b(n(), t(), s());
    }

    public void y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f17218m) {
            try {
                this.f17227i = pendingResult;
                if (this.f17226h) {
                    pendingResult.finish();
                    this.f17227i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(String str) {
        A(str, null);
    }

    public i(Context context, androidx.work.a aVar, p068n2.a aVar2, boolean z4) {
        this(context, aVar, aVar2, WorkDatabase.u(context.getApplicationContext(), aVar2.c(), z4));
    }

    public i(Context context, androidx.work.a aVar, p068n2.a aVar2, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        l.e(new l.a(aVar.j()));
        List<e> listK = k(applicationContext, aVar, aVar2);
        v(context, aVar, aVar2, workDatabase, listK, new d(context, aVar, aVar2, workDatabase, listK));
    }
}
