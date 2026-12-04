package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.Map;
import p019d2.l;
import p059l2.p;

/* JADX INFO: compiled from: CommandHandler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements p024e2.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12978d = l.f("CommandHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, p024e2.b> f12980b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12981c = new Object();

    b(Context context) {
        this.f12979a = context;
    }

    static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent c(Context context, String str, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z4);
        return intent;
    }

    static Intent d(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent f(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    private void g(Intent intent, int i5, e eVar) {
        l.c().a(f12978d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new c(this.f12979a, i5, eVar).a();
    }

    private void h(Intent intent, int i5, e eVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.f12981c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                l lVarC = l.c();
                String str = f12978d;
                lVarC.a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f12980b.containsKey(string)) {
                    l.c().a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    d dVar = new d(this.f12979a, i5, string, eVar);
                    this.f12980b.put(string, dVar);
                    dVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Intent intent, int i5) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z4 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        l.c().a(f12978d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i5)), new Throwable[0]);
        e(string, z4);
    }

    private void j(Intent intent, int i5, e eVar) {
        l.c().a(f12978d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i5)), new Throwable[0]);
        eVar.g().x();
    }

    private void k(Intent intent, int i5, e eVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        l lVarC = l.c();
        String str = f12978d;
        lVarC.a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabaseT = eVar.g().t();
        workDatabaseT.c();
        try {
            p pVarE = workDatabaseT.D().e(string);
            if (pVarE == null) {
                l.c().h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (pVarE.f18076b.a()) {
                l.c().h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jA = pVarE.a();
            if (pVarE.b()) {
                l.c().a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                a.c(this.f12979a, eVar.g(), string, jA);
                eVar.k(new e.b(eVar, a(this.f12979a), i5));
            } else {
                l.c().a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jA)), new Throwable[0]);
                a.c(this.f12979a, eVar.g(), string, jA);
            }
            workDatabaseT.t();
        } finally {
            workDatabaseT.g();
        }
    }

    private void l(Intent intent, e eVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        l.c().a(f12978d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        eVar.g().C(string);
        a.a(this.f12979a, eVar.g(), string);
        eVar.e(string, false);
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p024e2.b
    public void e(String str, boolean z4) {
        synchronized (this.f12981c) {
            try {
                p024e2.b bVarRemove = this.f12980b.remove(str);
                if (bVarRemove != null) {
                    bVarRemove.e(str, z4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean n() {
        boolean z4;
        synchronized (this.f12981c) {
            z4 = !this.f12980b.isEmpty();
        }
        return z4;
    }

    void o(Intent intent, int i5, e eVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i5, eVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i5, eVar);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            l.c().b(f12978d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i5, eVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i5, eVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, eVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i5);
        } else {
            l.c().h(f12978d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
