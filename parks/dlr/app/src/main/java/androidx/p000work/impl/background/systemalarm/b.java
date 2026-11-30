package androidx.p000work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.p000work.a0;
import androidx.p000work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ua.WorkGenerationalId;
import ua.u;
import zm0.f;
import zm0.y;
import zm0.z;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class b implements f {
    private static final String f = a0.i("CommandHandler");
    private final Context a;
    private final Map<WorkGenerationalId, f> b = new HashMap();
    private final Object c = new Object();
    private final androidx.p000work.b d;
    private final z e;

    b(Context context, androidx.p000work.b bVar, z zVar) {
        this.a = context;
        this.d = bVar;
        this.e = zVar;
    }

    static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent c(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return q(intent, workGenerationalId);
    }

    static Intent d(Context context, WorkGenerationalId workGenerationalId, boolean z) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        return q(intent, workGenerationalId);
    }

    static Intent e(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return q(intent, workGenerationalId);
    }

    static Intent f(Context context, WorkGenerationalId workGenerationalId) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return q(intent, workGenerationalId);
    }

    private void g(Intent intent, int i, g gVar) {
        a0.e().a(f, "Handling constraints changed " + intent);
        new c(this.a, this.d, i, gVar).a();
    }

    private void h(Intent intent, int i, g gVar) {
        synchronized (this.c) {
            try {
                WorkGenerationalId workGenerationalIdP = p(intent);
                a0 a0VarE = a0.e();
                String str = f;
                a0VarE.a(str, "Handing delay met for " + workGenerationalIdP);
                if (this.b.containsKey(workGenerationalIdP)) {
                    a0.e().a(str, "WorkSpec " + workGenerationalIdP + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    f fVar = new f(this.a, i, gVar, this.e.b(workGenerationalIdP));
                    this.b.put(workGenerationalIdP, fVar);
                    fVar.f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void i(Intent intent, int i) {
        WorkGenerationalId workGenerationalIdP = p(intent);
        boolean z = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        a0.e().a(f, "Handling onExecutionCompleted " + intent + ", " + i);
        b(workGenerationalIdP, z);
    }

    private void j(Intent intent, int i, g gVar) {
        a0.e().a(f, "Handling reschedule " + intent + ", " + i);
        gVar.g().C();
    }

    private void k(Intent intent, int i, g gVar) {
        WorkGenerationalId workGenerationalIdP = p(intent);
        a0 a0VarE = a0.e();
        String str = f;
        a0VarE.a(str, "Handling schedule work for " + workGenerationalIdP);
        WorkDatabase workDatabaseZ = gVar.g().z();
        workDatabaseZ.beginTransaction();
        try {
            u uVarU = workDatabaseZ.j().u(workGenerationalIdP.getWorkSpecId());
            if (uVarU == null) {
                a0.e().k(str, "Skipping scheduling " + workGenerationalIdP + " because it's no longer in the DB");
                return;
            }
            if (uVarU.com.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String.isFinished()) {
                a0.e().k(str, "Skipping scheduling " + workGenerationalIdP + "because it is finished.");
                return;
            }
            long jC = uVarU.c();
            if (uVarU.l()) {
                a0.e().a(str, "Opportunistically setting an alarm for " + workGenerationalIdP + "at " + jC);
                a.c(this.a, workDatabaseZ, workGenerationalIdP, jC);
                gVar.f().c().execute(new g.b(gVar, a(this.a), i));
            } else {
                a0.e().a(str, "Setting up Alarms for " + workGenerationalIdP + "at " + jC);
                a.c(this.a, workDatabaseZ, workGenerationalIdP, jC);
            }
            workDatabaseZ.setTransactionSuccessful();
        } finally {
            workDatabaseZ.endTransaction();
        }
    }

    private void l(Intent intent, g gVar) {
        List<y> listRemove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i = extras.getInt("KEY_WORKSPEC_GENERATION");
            listRemove = new ArrayList<>(1);
            y yVarA = this.e.a(new WorkGenerationalId(string, i));
            if (yVarA != null) {
                listRemove.add(yVarA);
            }
        } else {
            listRemove = this.e.remove(string);
        }
        for (y yVar : listRemove) {
            a0.e().a(f, "Handing stopWork work for " + string);
            gVar.i().b(yVar);
            a.a(this.a, gVar.g().z(), yVar.getId());
            gVar.b(yVar.getId(), false);
        }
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

    static WorkGenerationalId p(Intent intent) {
        return new WorkGenerationalId(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    private static Intent q(Intent intent, WorkGenerationalId workGenerationalId) {
        intent.putExtra("KEY_WORKSPEC_ID", workGenerationalId.getWorkSpecId());
        intent.putExtra("KEY_WORKSPEC_GENERATION", workGenerationalId.getGeneration());
        return intent;
    }

    @Override // zm0.f
    public void b(WorkGenerationalId workGenerationalId, boolean z) {
        synchronized (this.c) {
            try {
                f fVarRemove = this.b.remove(workGenerationalId);
                this.e.a(workGenerationalId);
                if (fVarRemove != null) {
                    fVarRemove.g(z);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    boolean n() {
        boolean z;
        synchronized (this.c) {
            z = !this.b.isEmpty();
        }
        return z;
    }

    void o(Intent intent, int i, g gVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i, gVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i, gVar);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            a0.e().c(f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i, gVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i, gVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, gVar);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i);
            return;
        }
        a0.e().k(f, "Ignoring intent " + intent);
    }
}
