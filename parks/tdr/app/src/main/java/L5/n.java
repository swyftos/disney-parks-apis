package L5;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class n {
    private static final Map<String, Integer> e;
    static final String f;
    private final Context a;
    private final v b;
    private final C0217a c;
    private final T5.d d;

    static {
        HashMap map = new HashMap();
        e = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.12");
    }

    public n(Context context, v vVar, C0217a c0217a, T5.d dVar) {
        this.a = context;
        this.b = vVar;
        this.c = c0217a;
        this.d = dVar;
    }

    private N5.A.b a() {
        return N5.A.b().h("18.2.12").d(this.c.a).e(this.b.a()).b(this.c.e).c(this.c.f).g(4);
    }

    private static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private N5.A.e.d.a.b.AbstractC0015a f() {
        return N5.A.e.d.a.b.AbstractC0015a.a().b(0L).d(0L).c(this.c.d).e(this.c.b).a();
    }

    private N5.B<N5.A.e.d.a.b.AbstractC0015a> g() {
        return N5.B.d(f());
    }

    private N5.A.e.d.a h(int i, N5.A.a aVar) {
        return N5.A.e.d.a.a().b(Boolean.valueOf(aVar.b() != 100)).f(i).d(m(aVar)).a();
    }

    private N5.A.e.d.a i(int i, T5.e eVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = C0223g.j(this.c.d, this.a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        return N5.A.e.d.a.a().b(boolValueOf).f(i).d(n(eVar, thread, i2, i3, z)).a();
    }

    private N5.A.e.d.c j(int i) {
        C0220d c0220dA = C0220d.a(this.a);
        Float fB = c0220dA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = c0220dA.c();
        boolean zO = C0223g.o(this.a);
        return N5.A.e.d.c.a().b(dValueOf).c(iC).f(zO).e(i).g(C0223g.s() - C0223g.a(this.a)).d(C0223g.b(Environment.getDataDirectory().getPath())).a();
    }

    private N5.A.e.d.a.b.c k(T5.e eVar, int i, int i2) {
        return l(eVar, i, i2, 0);
    }

    private N5.A.e.d.a.b.c l(T5.e eVar, int i, int i2, int i3) {
        String str = eVar.b;
        String str2 = eVar.a;
        StackTraceElement[] stackTraceElementArr = eVar.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        T5.e eVar2 = eVar.d;
        if (i3 >= i2) {
            T5.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.d;
                i4++;
            }
        }
        N5.A.e.d.a.b.c.AbstractC0018a abstractC0018aD = N5.A.e.d.a.b.c.a().f(str).e(str2).c(N5.B.a(p(stackTraceElementArr, i))).d(i4);
        if (eVar2 != null && i4 == 0) {
            abstractC0018aD.b(l(eVar2, i, i2, i3 + 1));
        }
        return abstractC0018aD.a();
    }

    private N5.A.e.d.a.b m(N5.A.a aVar) {
        return N5.A.e.d.a.b.a().b(aVar).e(u()).c(g()).a();
    }

    private N5.A.e.d.a.b n(T5.e eVar, Thread thread, int i, int i2, boolean z) {
        return N5.A.e.d.a.b.a().f(x(eVar, thread, i, z)).d(k(eVar, i, i2)).e(u()).c(g()).a();
    }

    private N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b o(StackTraceElement stackTraceElement, N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.AbstractC0024a abstractC0024a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0024a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    private N5.B<N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b> p(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(o(stackTraceElement, N5.A.e.d.a.b.AbstractC0021e.AbstractC0023b.a().c(i)));
        }
        return N5.B.a(arrayList);
    }

    private N5.A.e.a q() {
        return N5.A.e.a.a().e(this.b.f()).g(this.c.e).d(this.c.f).f(this.b.a()).b(this.c.g.d()).c(this.c.g.e()).a();
    }

    private N5.A.e r(String str, long j) {
        return N5.A.e.a().l(j).i(str).g(f).b(q()).k(t()).d(s()).h(3).a();
    }

    private N5.A.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iE = e();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jS = C0223g.s();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zX = C0223g.x();
        int iM = C0223g.m();
        String str = Build.MANUFACTURER;
        return N5.A.e.c.a().b(iE).f(Build.MODEL).c(iAvailableProcessors).h(jS).d(blockCount).i(zX).j(iM).e(str).g(Build.PRODUCT).a();
    }

    private N5.A.e.AbstractC0026e t() {
        return N5.A.e.AbstractC0026e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(C0223g.y()).a();
    }

    private N5.A.e.d.a.b.AbstractC0019d u() {
        return N5.A.e.d.a.b.AbstractC0019d.a().d("0").c("0").b(0L).a();
    }

    private N5.A.e.d.a.b.AbstractC0021e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    private N5.A.e.d.a.b.AbstractC0021e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        return N5.A.e.d.a.b.AbstractC0021e.a().d(thread.getName()).c(i).b(N5.B.a(p(stackTraceElementArr, i))).a();
    }

    private N5.B<N5.A.e.d.a.b.AbstractC0021e> x(T5.e eVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, eVar.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.d.a(entry.getValue())));
                }
            }
        }
        return N5.B.a(arrayList);
    }

    public N5.A.e.d b(N5.A.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        return N5.A.e.d.a().f("anr").e(aVar.h()).b(h(i, aVar)).c(j(i)).a();
    }

    public N5.A.e.d c(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        return N5.A.e.d.a().f(str).e(j).b(i(i3, new T5.e(th, this.d), thread, i, i2, z)).c(j(i3)).a();
    }

    public N5.A d(String str, long j) {
        return a().i(r(str, j)).a();
    }
}
