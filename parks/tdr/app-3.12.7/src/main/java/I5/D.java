package I5;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N5.e f2801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O5.b f2802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final J5.c f2803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J5.h f2804e;

    D(n nVar, N5.e eVar, O5.b bVar, J5.c cVar, J5.h hVar) {
        this.f2800a = nVar;
        this.f2801b = eVar;
        this.f2802c = bVar;
        this.f2803d = cVar;
        this.f2804e = hVar;
    }

    private K5.A.e.d c(K5.A.e.d dVar) {
        return d(dVar, this.f2803d, this.f2804e);
    }

    private K5.A.e.d d(K5.A.e.d dVar, J5.c cVar, J5.h hVar) {
        K5.A.e.d.b bVarG = dVar.g();
        String strC = cVar.c();
        if (strC != null) {
            bVarG.d(K5.A.e.d.AbstractC0069d.a().b(strC).a());
        } else {
            F5.f.f().i("No log data to include with this event.");
        }
        List<K5.A.c> listK = k(hVar.b());
        List<K5.A.c> listK2 = k(hVar.c());
        if (!listK.isEmpty() || !listK2.isEmpty()) {
            bVarG.b(dVar.b().g().c(K5.B.a(listK)).e(K5.B.a(listK2)).a());
        }
        return bVarG.a();
    }

    private static K5.A.a e(ApplicationExitInfo applicationExitInfo) {
        String strF = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strF = f(traceInputStream);
            }
        } catch (IOException e10) {
            F5.f.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e10);
        }
        return K5.A.a.a().b(applicationExitInfo.getImportance()).d(applicationExitInfo.getProcessName()).f(applicationExitInfo.getReason()).h(applicationExitInfo.getTimestamp()).c(applicationExitInfo.getPid()).e(applicationExitInfo.getPss()).g(applicationExitInfo.getRss()).i(strF).a();
    }

    public static String f(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static D g(Context context, v vVar, N5.f fVar, C0873a c0873a, J5.c cVar, J5.h hVar, Q5.d dVar, P5.i iVar, A a10) {
        return new D(new n(context, vVar, c0873a, dVar), new N5.e(fVar, iVar), O5.b.b(context, iVar, a10), cVar, hVar);
    }

    private ApplicationExitInfo j(String str, List<ApplicationExitInfo> list) {
        long jQ = this.f2801b.q(str);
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

    private static List<K5.A.c> k(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(K5.A.c.a().b(entry.getKey()).c(entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: I5.B
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((K5.A.c) obj).b().compareTo(((K5.A.c) obj2).b());
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(AbstractC2002j<o> abstractC2002j) {
        if (!abstractC2002j.r()) {
            F5.f.f().l("Crashlytics report could not be enqueued to DataTransport", abstractC2002j.m());
            return false;
        }
        o oVarN = abstractC2002j.n();
        F5.f.f().b("Crashlytics report successfully enqueued to DataTransport: " + oVarN.d());
        File fileC = oVarN.c();
        if (fileC.delete()) {
            F5.f.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        F5.f.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void p(Throwable th, Thread thread, String str, String str2, long j10, boolean z10) {
        this.f2801b.w(c(this.f2800a.c(th, thread, str2, j10, 4, 8, z10)), str, str2.equals("crash"));
    }

    public void h(String str, List<y> list) {
        F5.f.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<y> it = list.iterator();
        while (it.hasNext()) {
            K5.A.d.b bVarK = it.next().k();
            if (bVarK != null) {
                arrayList.add(bVarK);
            }
        }
        this.f2801b.l(str, K5.A.d.a().b(K5.B.a(arrayList)).a());
    }

    public void i(long j10, String str) {
        this.f2801b.k(str, j10);
    }

    public boolean l() {
        return this.f2801b.r();
    }

    public SortedSet<String> m() {
        return this.f2801b.p();
    }

    public void n(String str, long j10) {
        this.f2801b.x(this.f2800a.d(str, j10));
    }

    public void q(Throwable th, Thread thread, String str, long j10) {
        F5.f.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j10, true);
    }

    public void r(Throwable th, Thread thread, String str, long j10) {
        F5.f.f().i("Persisting non-fatal event for session " + str);
        p(th, thread, str, "error", j10, false);
    }

    public void s(String str, List<ApplicationExitInfo> list, J5.c cVar, J5.h hVar) {
        ApplicationExitInfo applicationExitInfoJ = j(str, list);
        if (applicationExitInfoJ == null) {
            F5.f.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        K5.A.e.d dVarB = this.f2800a.b(e(applicationExitInfoJ));
        F5.f.f().b("Persisting anr for session " + str);
        this.f2801b.w(d(dVarB, cVar, hVar), str, true);
    }

    public void t() {
        this.f2801b.i();
    }

    public AbstractC2002j<Void> u(Executor executor) {
        return v(executor, null);
    }

    public AbstractC2002j<Void> v(Executor executor, String str) {
        List<o> listU = this.f2801b.u();
        ArrayList arrayList = new ArrayList();
        for (o oVar : listU) {
            if (str == null || str.equals(oVar.d())) {
                arrayList.add(this.f2802c.c(oVar, str != null).k(executor, new InterfaceC1995c() { // from class: I5.C
                    @Override // W4.InterfaceC1995c
                    public final Object a(AbstractC2002j abstractC2002j) {
                        return Boolean.valueOf(this.f2799a.o(abstractC2002j));
                    }
                }));
            }
        }
        return C2005m.g(arrayList);
    }
}
