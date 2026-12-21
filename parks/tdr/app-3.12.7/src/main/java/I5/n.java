package I5;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f2925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f2926f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f2928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0873a f2929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Q5.d f2930d;

    static {
        HashMap map = new HashMap();
        f2925e = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f2926f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.12");
    }

    public n(Context context, v vVar, C0873a c0873a, Q5.d dVar) {
        this.f2927a = context;
        this.f2928b = vVar;
        this.f2929c = c0873a;
        this.f2930d = dVar;
    }

    private K5.A.b a() {
        return K5.A.b().h("18.2.12").d(this.f2929c.f2812a).e(this.f2928b.a()).b(this.f2929c.f2816e).c(this.f2929c.f2817f).g(4);
    }

    private static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f2925e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private K5.A.e.d.a.b.AbstractC0059a f() {
        return K5.A.e.d.a.b.AbstractC0059a.a().b(0L).d(0L).c(this.f2929c.f2815d).e(this.f2929c.f2813b).a();
    }

    private K5.B<K5.A.e.d.a.b.AbstractC0059a> g() {
        return K5.B.d(f());
    }

    private K5.A.e.d.a h(int i10, K5.A.a aVar) {
        return K5.A.e.d.a.a().b(Boolean.valueOf(aVar.b() != 100)).f(i10).d(m(aVar)).a();
    }

    private K5.A.e.d.a i(int i10, Q5.e eVar, Thread thread, int i11, int i12, boolean z10) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = C0879g.j(this.f2929c.f2815d, this.f2927a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        return K5.A.e.d.a.a().b(boolValueOf).f(i10).d(n(eVar, thread, i11, i12, z10)).a();
    }

    private K5.A.e.d.c j(int i10) {
        C0876d c0876dA = C0876d.a(this.f2927a);
        Float fB = c0876dA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = c0876dA.c();
        boolean zO = C0879g.o(this.f2927a);
        return K5.A.e.d.c.a().b(dValueOf).c(iC).f(zO).e(i10).g(C0879g.s() - C0879g.a(this.f2927a)).d(C0879g.b(Environment.getDataDirectory().getPath())).a();
    }

    private K5.A.e.d.a.b.c k(Q5.e eVar, int i10, int i11) {
        return l(eVar, i10, i11, 0);
    }

    private K5.A.e.d.a.b.c l(Q5.e eVar, int i10, int i11, int i12) {
        String str = eVar.f10112b;
        String str2 = eVar.f10111a;
        StackTraceElement[] stackTraceElementArr = eVar.f10113c;
        int i13 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        Q5.e eVar2 = eVar.f10114d;
        if (i12 >= i11) {
            Q5.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f10114d;
                i13++;
            }
        }
        K5.A.e.d.a.b.c.AbstractC0062a abstractC0062aD = K5.A.e.d.a.b.c.a().f(str).e(str2).c(K5.B.a(p(stackTraceElementArr, i10))).d(i13);
        if (eVar2 != null && i13 == 0) {
            abstractC0062aD.b(l(eVar2, i10, i11, i12 + 1));
        }
        return abstractC0062aD.a();
    }

    private K5.A.e.d.a.b m(K5.A.a aVar) {
        return K5.A.e.d.a.b.a().b(aVar).e(u()).c(g()).a();
    }

    private K5.A.e.d.a.b n(Q5.e eVar, Thread thread, int i10, int i11, boolean z10) {
        return K5.A.e.d.a.b.a().f(x(eVar, thread, i10, z10)).d(k(eVar, i10, i11)).e(u()).c(g()).a();
    }

    private K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b o(StackTraceElement stackTraceElement, K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.AbstractC0068a abstractC0068a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0068a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    private K5.B<K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b> p(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(o(stackTraceElement, K5.A.e.d.a.b.AbstractC0065e.AbstractC0067b.a().c(i10)));
        }
        return K5.B.a(arrayList);
    }

    private K5.A.e.a q() {
        return K5.A.e.a.a().e(this.f2928b.f()).g(this.f2929c.f2816e).d(this.f2929c.f2817f).f(this.f2928b.a()).b(this.f2929c.f2818g.d()).c(this.f2929c.f2818g.e()).a();
    }

    private K5.A.e r(String str, long j10) {
        return K5.A.e.a().l(j10).i(str).g(f2926f).b(q()).k(t()).d(s()).h(3).a();
    }

    private K5.A.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iE = e();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jS = C0879g.s();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zX = C0879g.x();
        int iM = C0879g.m();
        String str = Build.MANUFACTURER;
        return K5.A.e.c.a().b(iE).f(Build.MODEL).c(iAvailableProcessors).h(jS).d(blockCount).i(zX).j(iM).e(str).g(Build.PRODUCT).a();
    }

    private K5.A.e.AbstractC0070e t() {
        return K5.A.e.AbstractC0070e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(C0879g.y()).a();
    }

    private K5.A.e.d.a.b.AbstractC0063d u() {
        return K5.A.e.d.a.b.AbstractC0063d.a().d("0").c("0").b(0L).a();
    }

    private K5.A.e.d.a.b.AbstractC0065e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    private K5.A.e.d.a.b.AbstractC0065e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i10) {
        return K5.A.e.d.a.b.AbstractC0065e.a().d(thread.getName()).c(i10).b(K5.B.a(p(stackTraceElementArr, i10))).a();
    }

    private K5.B<K5.A.e.d.a.b.AbstractC0065e> x(Q5.e eVar, Thread thread, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, eVar.f10113c, i10));
        if (z10) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.f2930d.a(entry.getValue())));
                }
            }
        }
        return K5.B.a(arrayList);
    }

    public K5.A.e.d b(K5.A.a aVar) {
        int i10 = this.f2927a.getResources().getConfiguration().orientation;
        return K5.A.e.d.a().f("anr").e(aVar.h()).b(h(i10, aVar)).c(j(i10)).a();
    }

    public K5.A.e.d c(Throwable th, Thread thread, String str, long j10, int i10, int i11, boolean z10) {
        int i12 = this.f2927a.getResources().getConfiguration().orientation;
        return K5.A.e.d.a().f(str).e(j10).b(i(i12, new Q5.e(th, this.f2930d), thread, i10, i11, z10)).c(j(i12)).a();
    }

    public K5.A d(String str, long j10) {
        return a().i(r(str, j10)).a();
    }
}
