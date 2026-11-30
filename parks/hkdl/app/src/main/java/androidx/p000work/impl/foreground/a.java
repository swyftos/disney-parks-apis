package androidx.p000work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.p000work.a0;
import androidx.p000work.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.f2;
import ln0.o0;
import na.WorkGenerationalId;
import na.u;
import na.z;
import p002ja.f;
import p002ja.h;
import p002ja.i;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a implements f, ln0.f {
    static final String k = a0.i("SystemFgDispatcher");
    private Context a;
    private o0 b;
    private final pa.b c;
    final Object d = new Object();
    WorkGenerationalId e;
    final Map<WorkGenerationalId, n> f;
    final Map<WorkGenerationalId, u> g;
    final Map<WorkGenerationalId, f2> h;
    final h i;
    private b j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    class RunnableC0057a implements Runnable {
        final /* synthetic */ String a;

        RunnableC0057a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            u uVarG = a.this.b.t().g(this.a);
            if (uVarG == null || !uVarG.l()) {
                return;
            }
            synchronized (a.this.d) {
                a.this.g.put(z.a(uVarG), uVarG);
                a aVar = a.this;
                a.this.h.put(z.a(uVarG), i.c(aVar.i, uVarG, aVar.c.a(), a.this));
            }
        }
    }

    interface b {
        void a(int i, Notification notification);

        void c(int i, int i2, Notification notification);

        void d(int i);

        void stop();
    }

    a(Context context) {
        this.a = context;
        o0 o0VarR = o0.r(context);
        this.b = o0VarR;
        this.c = o0VarR.x();
        this.e = null;
        this.f = new LinkedHashMap();
        this.h = new HashMap();
        this.g = new HashMap();
        this.i = new h(this.b.v());
        this.b.t().e(this);
    }

    public static Intent c(Context context, WorkGenerationalId workGenerationalId, n nVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", nVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", nVar.a());
        intent.putExtra("KEY_NOTIFICATION", nVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    public static Intent f(Context context, WorkGenerationalId workGenerationalId, n nVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_GENERATION", workGenerationalId.getGeneration());
        intent.putExtra("KEY_NOTIFICATION_ID", nVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", nVar.a());
        intent.putExtra("KEY_NOTIFICATION", nVar.b());
        return intent;
    }

    public static Intent g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void h(Intent intent) {
        a0.e().f(k, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.b.b(UUID.fromString(stringExtra));
    }

    private void i(Intent intent) {
        if (this.j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        WorkGenerationalId workGenerationalId = new WorkGenerationalId(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        a0.e().a(k, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        n nVar = new n(intExtra, notification, intExtra2);
        this.f.put(workGenerationalId, nVar);
        n nVar2 = this.f.get(this.e);
        if (nVar2 == null) {
            this.e = workGenerationalId;
        } else {
            this.j.a(intExtra, notification);
            Iterator<Map.Entry<WorkGenerationalId, n>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                iA |= it.next().getValue().a();
            }
            nVar = new n(nVar2.c(), nVar2.b(), iA);
        }
        this.j.c(nVar.c(), nVar.a(), nVar.b());
    }

    private void j(Intent intent) {
        a0.e().f(k, "Started foreground service " + intent);
        this.c.b(new RunnableC0057a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // ln0.f
    public void d(WorkGenerationalId workGenerationalId, boolean z) {
        Map.Entry<WorkGenerationalId, n> entry;
        synchronized (this.d) {
            try {
                f2 f2VarRemove = this.g.remove(workGenerationalId) != null ? this.h.remove(workGenerationalId) : null;
                if (f2VarRemove != null) {
                    f2VarRemove.cancel((CancellationException) null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        n nVarRemove = this.f.remove(workGenerationalId);
        if (workGenerationalId.equals(this.e)) {
            if (this.f.size() > 0) {
                Iterator<Map.Entry<WorkGenerationalId, n>> it = this.f.entrySet().iterator();
                Map.Entry<WorkGenerationalId, n> next = it.next();
                while (true) {
                    entry = next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.e = entry.getKey();
                if (this.j != null) {
                    n value = entry.getValue();
                    this.j.c(value.c(), value.a(), value.b());
                    this.j.d(value.c());
                }
            } else {
                this.e = null;
            }
        }
        b bVar = this.j;
        if (nVarRemove == null || bVar == null) {
            return;
        }
        a0.e().a(k, "Removing Notification (id: " + nVarRemove.c() + ", workSpecId: " + workGenerationalId + ", notificationType: " + nVarRemove.a());
        bVar.d(nVarRemove.c());
    }

    @Override // p002ja.f
    public void e(u uVar, p002ja.b bVar) {
        if (bVar instanceof p002ja.b.ConstraintsNotMet) {
            String str = uVar.id;
            a0.e().a(k, "Constraints unmet for WorkSpec " + str);
            this.b.B(z.a(uVar), ((p002ja.b.ConstraintsNotMet) bVar).getReason());
        }
    }

    void k(Intent intent) {
        a0.e().f(k, "Stopping foreground service");
        b bVar = this.j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void l() {
        this.j = null;
        synchronized (this.d) {
            try {
                Iterator<f2> it = this.h.values().iterator();
                while (it.hasNext()) {
                    it.next().cancel((CancellationException) null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.b.t().m(this);
    }

    void m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            j(intent);
            i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            k(intent);
        }
    }

    void n(int i, int i2) {
        a0.e().f(k, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry<WorkGenerationalId, n> entry : this.f.entrySet()) {
            if (entry.getValue().a() == i2) {
                this.b.B(entry.getKey(), -128);
            }
        }
        b bVar = this.j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void o(b bVar) {
        if (this.j != null) {
            a0.e().c(k, "A callback already exists.");
        } else {
            this.j = bVar;
        }
    }
}
