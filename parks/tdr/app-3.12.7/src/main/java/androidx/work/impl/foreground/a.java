package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p030c2.f;
import p030c2.l;
import p043d2.i;
import p082g2.c;
import p082g2.d;
import p134k2.p;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements c, p043d2.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f22384k = l.f("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f22386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p161m2.a f22387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f22388d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f22389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map<String, f> f22390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map<String, p> f22391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Set<p> f22392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final d f22393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f22394j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class RunnableC0252a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f22395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f22396b;

        RunnableC0252a(WorkDatabase workDatabase, String str) {
            this.f22395a = workDatabase;
            this.f22396b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVarF = this.f22395a.D().f(this.f22396b);
            if (pVarF == null || !pVarF.b()) {
                return;
            }
            synchronized (a.this.f22388d) {
                a.this.f22391g.put(this.f22396b, pVarF);
                a.this.f22392h.add(pVarF);
                a aVar = a.this;
                aVar.f22393i.d(aVar.f22392h);
            }
        }
    }

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface b {
        void a(int i10, Notification notification);

        void c(int i10, int i11, Notification notification);

        void d(int i10);

        void stop();
    }

    a(Context context) {
        this.f22385a = context;
        i iVarP = i.p(context);
        this.f22386b = iVarP;
        p161m2.a aVarU = iVarP.u();
        this.f22387c = aVarU;
        this.f22389e = null;
        this.f22390f = new LinkedHashMap();
        this.f22392h = new HashSet();
        this.f22391g = new HashMap();
        this.f22393i = new d(this.f22385a, aVarU, this);
        this.f22386b.r().c(this);
    }

    public static Intent a(Context context, String str, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.a());
        intent.putExtra("KEY_NOTIFICATION", fVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        l.c().d(f22384k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f22386b.j(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        l.c().a(f22384k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f22394j == null) {
            return;
        }
        this.f22390f.put(stringExtra, new f(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f22389e)) {
            this.f22389e = stringExtra;
            this.f22394j.c(intExtra, intExtra2, notification);
            return;
        }
        this.f22394j.a(intExtra, notification);
        if (intExtra2 != 0) {
            Iterator<Map.Entry<String, f>> it = this.f22390f.entrySet().iterator();
            while (it.hasNext()) {
                iA |= it.next().getValue().a();
            }
            f fVar = this.f22390f.get(this.f22389e);
            if (fVar != null) {
                this.f22394j.c(fVar.c(), iA, fVar.b());
            }
        }
    }

    private void i(Intent intent) {
        l.c().d(f22384k, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.f22387c.b(new RunnableC0252a(this.f22386b.t(), stringExtra));
    }

    @Override // p082g2.c
    public void b(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            l.c().a(f22384k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f22386b.B(str);
        }
    }

    @Override // p043d2.b
    public void e(String str, boolean z10) {
        Map.Entry<String, f> entry;
        synchronized (this.f22388d) {
            try {
                p pVarRemove = this.f22391g.remove(str);
                if (pVarRemove != null ? this.f22392h.remove(pVarRemove) : false) {
                    this.f22393i.d(this.f22392h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVarRemove = this.f22390f.remove(str);
        if (str.equals(this.f22389e) && this.f22390f.size() > 0) {
            Iterator<Map.Entry<String, f>> it = this.f22390f.entrySet().iterator();
            Map.Entry<String, f> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f22389e = entry.getKey();
            if (this.f22394j != null) {
                f value = entry.getValue();
                this.f22394j.c(value.c(), value.a(), value.b());
                this.f22394j.d(value.c());
            }
        }
        b bVar = this.f22394j;
        if (fVarRemove == null || bVar == null) {
            return;
        }
        l.c().a(f22384k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(fVarRemove.c()), str, Integer.valueOf(fVarRemove.a())), new Throwable[0]);
        bVar.d(fVarRemove.c());
    }

    void j(Intent intent) {
        l.c().d(f22384k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f22394j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void k() {
        this.f22394j = null;
        synchronized (this.f22388d) {
            this.f22393i.e();
        }
        this.f22386b.r().i(this);
    }

    void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    void m(b bVar) {
        if (this.f22394j != null) {
            l.c().b(f22384k, "A callback already exists.", new Throwable[0]);
        } else {
            this.f22394j = bVar;
        }
    }

    @Override // p082g2.c
    public void f(List<String> list) {
    }
}
