package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p030c2.l;
import p043d2.i;
import p134k2.g;
import p134k2.h;
import p134k2.k;
import p134k2.p;
import p134k2.q;
import p134k2.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f22442g = l.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String s(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f47037a, pVar.f47039c, num, pVar.f47038b.name(), str, str2);
    }

    private static String t(k kVar, t tVar, h hVar, List<p> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (p pVar : list) {
            g gVarA = hVar.a(pVar.f47037a);
            sb2.append(s(pVar, TextUtils.join(",", kVar.b(pVar.f47037a)), gVarA != null ? Integer.valueOf(gVarA.f47015b) : null, TextUtils.join(",", tVar.a(pVar.f47037a))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a r() {
        WorkDatabase workDatabaseT = i.p(a()).t();
        q qVarD = workDatabaseT.D();
        k kVarB = workDatabaseT.B();
        t tVarE = workDatabaseT.E();
        h hVarA = workDatabaseT.A();
        List<p> listA = qVarD.a(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<p> listN = qVarD.n();
        List<p> listH = qVarD.h(200);
        if (listA != null && !listA.isEmpty()) {
            l lVarC = l.c();
            String str = f22442g;
            lVarC.d(str, "Recently completed work:\n\n", new Throwable[0]);
            l.c().d(str, t(kVarB, tVarE, hVarA, listA), new Throwable[0]);
        }
        if (listN != null && !listN.isEmpty()) {
            l lVarC2 = l.c();
            String str2 = f22442g;
            lVarC2.d(str2, "Running work:\n\n", new Throwable[0]);
            l.c().d(str2, t(kVarB, tVarE, hVarA, listN), new Throwable[0]);
        }
        if (listH != null && !listH.isEmpty()) {
            l lVarC3 = l.c();
            String str3 = f22442g;
            lVarC3.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            l.c().d(str3, t(kVarB, tVarE, hVarA, listH), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
