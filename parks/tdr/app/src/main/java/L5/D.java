package L5;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import android.app.ApplicationExitInfo;
import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class D {
    private final n a;
    private final Q5.e b;
    private final R5.b c;
    private final M5.c d;
    private final M5.h e;

    D(n nVar, Q5.e eVar, R5.b bVar, M5.c cVar, M5.h hVar) {
        this.a = nVar;
        this.b = eVar;
        this.c = bVar;
        this.d = cVar;
        this.e = hVar;
    }

    private N5.A.e.d c(N5.A.e.d dVar) {
        return d(dVar, this.d, this.e);
    }

    private N5.A.e.d d(N5.A.e.d dVar, M5.c cVar, M5.h hVar) {
        N5.A.e.d.b bVarG = dVar.g();
        String strC = cVar.c();
        if (strC != null) {
            bVarG.d(N5.A.e.d.AbstractC0025d.a().b(strC).a());
        } else {
            I5.f.f().i("No log data to include with this event.");
        }
        List<N5.A.c> listK = k(hVar.b());
        List<N5.A.c> listK2 = k(hVar.c());
        if (!listK.isEmpty() || !listK2.isEmpty()) {
            bVarG.b(dVar.b().g().c(N5.B.a(listK)).e(N5.B.a(listK2)).a());
        }
        return bVarG.a();
    }

    private static N5.A.a e(ApplicationExitInfo applicationExitInfo) {
        String strF = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strF = f(traceInputStream);
            }
        } catch (IOException e) {
            I5.f.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return N5.A.a.a().b(applicationExitInfo.getImportance()).d(applicationExitInfo.getProcessName()).f(applicationExitInfo.getReason()).h(applicationExitInfo.getTimestamp()).c(applicationExitInfo.getPid()).e(applicationExitInfo.getPss()).g(applicationExitInfo.getRss()).i(strF).a();
    }

    public static String f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static D g(Context context, v vVar, Q5.f fVar, C0217a c0217a, M5.c cVar, M5.h hVar, T5.d dVar, S5.i iVar, A a) {
        return new D(new n(context, vVar, c0217a, dVar), new Q5.e(fVar, iVar), R5.b.b(context, iVar, a), cVar, hVar);
    }

    private ApplicationExitInfo j(String str, List<ApplicationExitInfo> list) {
        long jQ = this.b.q(str);
        for (ApplicationExitInfo applicationExitInfo : list) {
            if (applicationExitInfo.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfo.getReason() == 6) {
                return applicationExitInfo;
            }
        }
        return null;
    }

    private static List<N5.A.c> k(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(N5.A.c.a().b(entry.getKey()).c(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: L5.B
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((N5.A.c) obj).b().compareTo(((N5.A.c) obj2).b());
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(AbstractC0766j<o> abstractC0766j) {
        if (!abstractC0766j.r()) {
            I5.f.f().l("Crashlytics report could not be enqueued to DataTransport", abstractC0766j.m());
            return false;
        }
        o oVarN = abstractC0766j.n();
        I5.f.f().b("Crashlytics report successfully enqueued to DataTransport: " + oVarN.d());
        File fileC = oVarN.c();
        if (fileC.delete()) {
            I5.f.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        I5.f.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void p(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.b.w(c(this.a.c(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public void h(String str, List<y> list) {
        I5.f.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<y> it = list.iterator();
        while (it.hasNext()) {
            N5.A.d.b bVarK = it.next().k();
            if (bVarK != null) {
                arrayList.add(bVarK);
            }
        }
        this.b.l(str, N5.A.d.a().b(N5.B.a(arrayList)).a());
    }

    public void i(long j, String str) {
        this.b.k(str, j);
    }

    public boolean l() {
        return this.b.r();
    }

    public SortedSet<String> m() {
        return this.b.p();
    }

    public void n(String str, long j) {
        this.b.x(this.a.d(str, j));
    }

    public void q(Throwable th, Thread thread, String str, long j) {
        I5.f.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j, true);
    }

    public void r(Throwable th, Thread thread, String str, long j) {
        I5.f.f().i("Persisting non-fatal event for session " + str);
        p(th, thread, str, "error", j, false);
    }

    public void s(String str, List<ApplicationExitInfo> list, M5.c cVar, M5.h hVar) {
        ApplicationExitInfo applicationExitInfoJ = j(str, list);
        if (applicationExitInfoJ == null) {
            I5.f.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        N5.A.e.d dVarB = this.a.b(e(applicationExitInfoJ));
        I5.f.f().b("Persisting anr for session " + str);
        this.b.w(d(dVarB, cVar, hVar), str, true);
    }

    public void t() {
        this.b.i();
    }

    public AbstractC0766j<Void> u(Executor executor) {
        return v(executor, null);
    }

    public AbstractC0766j<Void> v(Executor executor, String str) {
        List<o> listU = this.b.u();
        ArrayList arrayList = new ArrayList();
        for (o oVar : listU) {
            if (str == null || str.equals(oVar.d())) {
                arrayList.add(this.c.c(oVar, str != null).k(executor, new InterfaceC0759c() { // from class: L5.C
                    @Override // X4.InterfaceC0759c
                    public final Object a(AbstractC0766j abstractC0766j) {
                        return Boolean.valueOf(this.a.o(abstractC0766j));
                    }
                }));
            }
        }
        return C0769m.g(arrayList);
    }
}
