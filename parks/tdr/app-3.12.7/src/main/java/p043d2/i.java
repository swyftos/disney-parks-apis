package p043d2;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.p013lifecycle.LiveData;
import androidx.work.R$bool;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p030c2.d;
import p030c2.e;
import p030c2.l;
import p030c2.n;
import p030c2.o;
import p030c2.q;
import p030c2.u;
import p030c2.v;
import p030c2.w;
import p069f2.c;
import p134k2.p;
import p148l2.f;
import p148l2.j;
import p161m2.b;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends v {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f32722j = l.f("WorkManagerImpl");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static i f32723k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static i f32724l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f32725m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f32726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f32727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkDatabase f32728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p161m2.a f32729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<e> f32730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f32731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f32732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f32733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f32734i;

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    class a implements p131k.a<List<p.c>, u> {
        a() {
        }

        @Override // p131k.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u apply(List<p.c> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).a();
        }
    }

    public i(Context context, androidx.work.a aVar, p161m2.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }

    public static void i(Context context, androidx.work.a aVar) {
        synchronized (f32725m) {
            try {
                i iVar = f32723k;
                if (iVar != null && f32724l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (iVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f32724l == null) {
                        f32724l = new i(applicationContext, aVar, new b(aVar.l()));
                    }
                    f32723k = f32724l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Deprecated
    public static i o() {
        synchronized (f32725m) {
            try {
                i iVar = f32723k;
                if (iVar != null) {
                    return iVar;
                }
                return f32724l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i p(Context context) {
        i iVarO;
        synchronized (f32725m) {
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

    private void v(Context context, androidx.work.a aVar, p161m2.a aVar2, WorkDatabase workDatabase, List<e> list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f32726a = applicationContext;
        this.f32727b = aVar;
        this.f32729d = aVar2;
        this.f32728c = workDatabase;
        this.f32730e = list;
        this.f32731f = dVar;
        this.f32732g = new f(workDatabase);
        this.f32733h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f32729d.b(new ForceStopRunnable(applicationContext, this));
    }

    public void A(String str, WorkerParameters.a aVar) {
        this.f32729d.b(new p148l2.i(this, str, aVar));
    }

    public void B(String str) {
        this.f32729d.b(new j(this, str, true));
    }

    public void C(String str) {
        this.f32729d.b(new j(this, str, false));
    }

    @Override // p030c2.v
    public o a(String str) {
        p148l2.a aVarC = p148l2.a.c(str, this, true);
        this.f32729d.b(aVarC);
        return aVarC.d();
    }

    @Override // p030c2.v
    public o c(List<? extends w> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    @Override // p030c2.v
    public o d(String str, d dVar, q qVar) {
        return l(str, dVar, qVar).a();
    }

    @Override // p030c2.v
    public o f(String str, e eVar, List<n> list) {
        return new g(this, str, eVar, list).a();
    }

    @Override // p030c2.v
    public LiveData<u> h(UUID uuid) {
        return p148l2.d.a(this.f32728c.D().r(Collections.singletonList(uuid.toString())), new a(), this.f32729d);
    }

    public o j(UUID uuid) {
        p148l2.a aVarB = p148l2.a.b(uuid, this);
        this.f32729d.b(aVarB);
        return aVarB.d();
    }

    public List<e> k(Context context, androidx.work.a aVar, p161m2.a aVar2) {
        return Arrays.asList(f.a(context, this), new p056e2.b(context, aVar, aVar2, this));
    }

    public g l(String str, d dVar, q qVar) {
        return new g(this, str, dVar == d.KEEP ? e.KEEP : e.REPLACE, Collections.singletonList(qVar));
    }

    public Context m() {
        return this.f32726a;
    }

    public androidx.work.a n() {
        return this.f32727b;
    }

    public f q() {
        return this.f32732g;
    }

    public d r() {
        return this.f32731f;
    }

    public List<e> s() {
        return this.f32730e;
    }

    public WorkDatabase t() {
        return this.f32728c;
    }

    public p161m2.a u() {
        return this.f32729d;
    }

    public void w() {
        synchronized (f32725m) {
            try {
                this.f32733h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f32734i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f32734i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x() {
        c.b(m());
        t().D().i();
        f.b(n(), t(), s());
    }

    public void y(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f32725m) {
            try {
                this.f32734i = pendingResult;
                if (this.f32733h) {
                    pendingResult.finish();
                    this.f32734i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void z(String str) {
        A(str, null);
    }

    public i(Context context, androidx.work.a aVar, p161m2.a aVar2, boolean z10) {
        this(context, aVar, aVar2, WorkDatabase.u(context.getApplicationContext(), aVar2.c(), z10));
    }

    public i(Context context, androidx.work.a aVar, p161m2.a aVar2, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        l.e(new l.a(aVar.j()));
        List<e> listK = k(applicationContext, aVar, aVar2);
        v(context, aVar, aVar2, workDatabase, listK, new d(context, aVar, aVar2, workDatabase, listK));
    }
}
