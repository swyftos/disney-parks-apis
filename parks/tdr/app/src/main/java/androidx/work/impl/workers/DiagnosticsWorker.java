package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p019d2.l;
import p024e2.i;
import p059l2.g;
import p059l2.h;
import p059l2.k;
import p059l2.p;
import p059l2.q;
import p059l2.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f13090g = l.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String s(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f18075a, pVar.f18077c, num, pVar.f18076b.name(), str, str2);
    }

    private static String t(k kVar, t tVar, h hVar, List<p> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (p pVar : list) {
            g gVarA = hVar.a(pVar.f18075a);
            sb.append(s(pVar, TextUtils.join(",", kVar.b(pVar.f18075a)), gVarA != null ? Integer.valueOf(gVarA.f18053b) : null, TextUtils.join(",", tVar.b(pVar.f18075a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a r() {
        WorkDatabase workDatabaseT = i.p(a()).t();
        q qVarD = workDatabaseT.D();
        k kVarB = workDatabaseT.B();
        t tVarE = workDatabaseT.E();
        h hVarA = workDatabaseT.A();
        List<p> listA = qVarD.a(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<p> listO = qVarD.o();
        List<p> listG = qVarD.g(200);
        if (listA != null && !listA.isEmpty()) {
            l lVarC = l.c();
            String str = f13090g;
            lVarC.d(str, "Recently completed work:\n\n", new Throwable[0]);
            l.c().d(str, t(kVarB, tVarE, hVarA, listA), new Throwable[0]);
        }
        if (listO != null && !listO.isEmpty()) {
            l lVarC2 = l.c();
            String str2 = f13090g;
            lVarC2.d(str2, "Running work:\n\n", new Throwable[0]);
            l.c().d(str2, t(kVarB, tVarE, hVarA, listO), new Throwable[0]);
        }
        if (listG != null && !listG.isEmpty()) {
            l lVarC3 = l.c();
            String str3 = f13090g;
            lVarC3.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            l.c().d(str3, t(kVarB, tVarE, hVarA, listG), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
