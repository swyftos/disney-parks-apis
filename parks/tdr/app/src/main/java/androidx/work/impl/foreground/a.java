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
import p019d2.f;
import p019d2.l;
import p024e2.i;
import p039h2.c;
import p039h2.d;
import p059l2.p;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements c, p024e2.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f13032k = l.f("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f13034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p068n2.a f13035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f13036d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f13037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map<String, f> f13038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map<String, p> f13039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Set<p> f13040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final d f13041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f13042j;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class RunnableC0136a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f13043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f13044b;

        RunnableC0136a(WorkDatabase workDatabase, String str) {
            this.f13043a = workDatabase;
            this.f13044b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVarE = this.f13043a.D().e(this.f13044b);
            if (pVarE == null || !pVarE.b()) {
                return;
            }
            synchronized (a.this.f13036d) {
                a.this.f13039g.put(this.f13044b, pVarE);
                a.this.f13040h.add(pVarE);
                a aVar = a.this;
                aVar.f13041i.d(aVar.f13040h);
            }
        }
    }

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface b {
        void a(int i5, Notification notification);

        void c(int i5, int i6, Notification notification);

        void d(int i5);

        void stop();
    }

    a(Context context) {
        this.f13033a = context;
        i iVarP = i.p(context);
        this.f13034b = iVarP;
        p068n2.a aVarU = iVarP.u();
        this.f13035c = aVarU;
        this.f13037e = null;
        this.f13038f = new LinkedHashMap();
        this.f13040h = new HashSet();
        this.f13039g = new HashMap();
        this.f13041i = new d(this.f13033a, aVarU, this);
        this.f13034b.r().c(this);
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
        l.c().d(f13032k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f13034b.j(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        l.c().a(f13032k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f13042j == null) {
            return;
        }
        this.f13038f.put(stringExtra, new f(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f13037e)) {
            this.f13037e = stringExtra;
            this.f13042j.c(intExtra, intExtra2, notification);
            return;
        }
        this.f13042j.a(intExtra, notification);
        if (intExtra2 != 0) {
            Iterator<Map.Entry<String, f>> it = this.f13038f.entrySet().iterator();
            while (it.hasNext()) {
                iA |= it.next().getValue().a();
            }
            f fVar = this.f13038f.get(this.f13037e);
            if (fVar != null) {
                this.f13042j.c(fVar.c(), iA, fVar.b());
            }
        }
    }

    private void i(Intent intent) {
        l.c().d(f13032k, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.f13035c.b(new RunnableC0136a(this.f13034b.t(), stringExtra));
    }

    @Override // p039h2.c
    public void b(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            l.c().a(f13032k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f13034b.B(str);
        }
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        Map.Entry<String, f> entry;
        synchronized (this.f13036d) {
            try {
                p pVarRemove = this.f13039g.remove(str);
                if (pVarRemove != null ? this.f13040h.remove(pVarRemove) : false) {
                    this.f13041i.d(this.f13040h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f fVarRemove = this.f13038f.remove(str);
        if (str.equals(this.f13037e) && this.f13038f.size() > 0) {
            Iterator<Map.Entry<String, f>> it = this.f13038f.entrySet().iterator();
            Map.Entry<String, f> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f13037e = entry.getKey();
            if (this.f13042j != null) {
                f value = entry.getValue();
                this.f13042j.c(value.c(), value.a(), value.b());
                this.f13042j.d(value.c());
            }
        }
        b bVar = this.f13042j;
        if (fVarRemove == null || bVar == null) {
            return;
        }
        l.c().a(f13032k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(fVarRemove.c()), str, Integer.valueOf(fVarRemove.a())), new Throwable[0]);
        bVar.d(fVarRemove.c());
    }

    void j(Intent intent) {
        l.c().d(f13032k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f13042j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void k() {
        this.f13042j = null;
        synchronized (this.f13036d) {
            this.f13041i.e();
        }
        this.f13034b.r().i(this);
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
        if (this.f13042j != null) {
            l.c().b(f13032k, "A callback already exists.", new Throwable[0]);
        } else {
            this.f13042j = bVar;
        }
    }

    @Override // p039h2.c
    public void f(List<String> list) {
    }
}
