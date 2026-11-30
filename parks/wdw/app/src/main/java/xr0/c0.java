package xr0;

import android.app.Application;
import android.os.SystemClock;
import android.util.Pair;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Observable;
import java.util.Observer;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class c0 implements Observer {
    public static int k = 1694;
    public static int l = 4362;
    private static final a.b m = new a.b(new Pair("", ""), 0L, 0L);
    private final g a;
    private boolean b;
    private long c;
    private Future e;
    private boolean h;
    private final e i;
    private final ArrayList d = new ArrayList();
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final Set g = new LinkedHashSet();
    private final ExecutorService j = Executors.newSingleThreadExecutor();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a.b<Pair<String, String>, Long, Long> call() {
            return c0.this.a();
        }
    }

    public c0(Application application, e eVar) {
        a.a.g(s0.b("lrlfZllBDHOB\\"), s0.b("hsq{\\cMJP@F@\u000e@C_j_@(mQ\\R]\\J"), new Throwable[0]);
        this.c = SystemClock.uptimeMillis();
        this.a = new g(application, eVar);
        this.i = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 30, insns: 0 */
    public a.b<Pair<String, String>, Long, Long> a() {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        float[] fArr;
        ArrayList arrayList2 = this.d;
        if (arrayList2 == null || arrayList2.size() <= 1) {
            return m;
        }
        synchronized (this.d) {
            arrayList = new ArrayList(this.d);
        }
        try {
            if (!this.f.compareAndSet(false, true)) {
                return null;
            }
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                int iB = (int) rm0.a.b(arrayList.size());
                float[] fArr2 = new float[iB];
                float[] fArr3 = new float[iB];
                float[] fArr4 = new float[iB];
                float[] fArr5 = new float[iB];
                float[] fArr6 = new float[iB];
                float[] fArr7 = new float[iB];
                float[] fArr8 = new float[iB];
                float[] fArr9 = new float[iB];
                float[] fArr10 = new float[iB];
                float[] fArr11 = new float[iB];
                long j = this.c;
                Iterator it = arrayList.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        arrayList = arrayList;
                        fArr = fArr2;
                        break;
                    }
                    y yVar = (y) it.next();
                    fArr2[i4] = yVar.a();
                    fArr3[i4] = yVar.b();
                    fArr4[i4] = yVar.c();
                    fArr5[i4] = yVar.d();
                    fArr6[i4] = yVar.e();
                    fArr7[i4] = yVar.f();
                    fArr8[i4] = yVar.g();
                    fArr9[i4] = yVar.h();
                    fArr10[i4] = yVar.i();
                    long j2 = j;
                    Iterator it2 = it;
                    fArr = fArr2;
                    long jMax = Math.max(0L, yVar.j() - j2);
                    if (yVar.l() && i4 != 0) {
                        long jMax2 = Math.max(0L, yVar.k());
                        this.g.add(new Pair(Integer.valueOf(i4), Long.valueOf(yVar.j() - j2)));
                        jMax = jMax2;
                    }
                    fArr11[i4] = jMax;
                    SystemClock.uptimeMillis();
                    yVar.j();
                    j = yVar.j();
                    int i5 = i4 + 1;
                    if (i5 >= iB) {
                        break;
                    }
                    i4 = i5;
                    fArr2 = fArr;
                    it = it2;
                    arrayList = arrayList;
                }
                Pair pairC = rm0.c.c(fArr);
                Pair pairC2 = rm0.c.c(fArr3);
                Pair pairC3 = rm0.c.c(fArr4);
                Pair pairC4 = rm0.c.c(fArr5);
                Pair pairC5 = rm0.c.c(fArr6);
                Pair pairC6 = rm0.c.c(fArr7);
                Pair pairC7 = rm0.c.c(fArr8);
                Pair pairC8 = rm0.c.c(fArr9);
                Pair pairC9 = rm0.c.c(fArr10);
                Pair pair = new Pair(((String) pairC.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC2.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC3.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC4.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC5.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC6.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC7.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC8.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC9.first), (String) rm0.c.d(fArr11, 0.0f).first);
                long jLongValue = ((Long) pairC.second).longValue() + ((Long) pairC2.second).longValue() + ((Long) pairC3.second).longValue() + ((Long) pairC4.second).longValue() + ((Long) pairC5.second).longValue() + ((Long) pairC6.second).longValue() + ((Long) pairC7.second).longValue() + ((Long) pairC8.second).longValue() + ((Long) pairC9.second).longValue();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                String strB = s0.b("lrlfZllBDHOB\\");
                StringBuilder sb = new StringBuilder();
                sb.append(s0.b("lrlfZl\u0001f\\LFS\u000enC^mD\u0014("));
                sb.append(iB);
                sb.append("/");
                sb.append(arrayList.size());
                a.a.g(strB, sb.toString(), new Throwable[0]);
                String strB2 = s0.b("lrlfZllBDHOB\\");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(s0.b("lrlfZl\u0001pnjIKM\u0000xBnU\u0014("));
                sb2.append(jUptimeMillis2);
                sb2.append(s0.b("Ln"));
                a.a.g(strB2, sb2.toString(), new Throwable[0]);
                a.b<Pair<String, String>, Long, Long> bVar = new a.b<>(pair, Long.valueOf(jLongValue), Long.valueOf((long) iB));
                this.f.set(false);
                return bVar;
            } catch (Exception e) {
                a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("de{jEvHLD\tAI\u000eJI_wY@o ]]GSVV\u0017[KYUFR"), new Throwable[]{e});
                f0.b(e);
                this.f.set(false);
                if ((l ^ 4362) != 0) {
                    while (true) {
                        i = l;
                        int i6 = i + 117;
                        if (i6 != 77) {
                            if (i6 == 244) {
                                l = (i >> 36) * 63;
                                if (k > 1693) {
                                    break;
                                }
                                while (true) {
                                    i3 = k;
                                    int i7 = i3 + 143;
                                    if (i7 == 40) {
                                        break;
                                    }
                                    if (i7 == 126) {
                                        k = ((i3 + i3) + i3) >> 45;
                                    }
                                }
                                while (true) {
                                    k = (k * 107) + i3;
                                }
                            }
                        } else {
                            break;
                        }
                    }
                    l = (l + i) ^ 2267;
                    if (k <= 1693) {
                        while (true) {
                            i2 = k;
                            int i8 = i2 + 117;
                            if (i8 == 34) {
                                k = ((i2 >> 120) ^ 5473) * 77;
                                break;
                            }
                            if (i8 == 143) {
                                break;
                            }
                            if (i8 == 278) {
                                k = (i2 ^ 3845) + i2 + i2;
                            }
                        }
                        while (true) {
                            k = ((k * 3) % 103) + i2;
                        }
                    }
                }
                return m;
            }
        } catch (Throwable th) {
            this.f.set(false);
            throw th;
        }
    }

    private void b() {
        try {
            Future future = this.e;
            if (future != null && !future.isCancelled() && !this.e.isDone()) {
                return;
            }
            this.e = this.j.submit(new a());
        } catch (Exception e) {
            a.a.d(s0.b("lrlfZllBDHOB\\"), s0.b("Riy}ADTW_[M\u0007K_^Dq"), new Throwable[]{e});
        }
    }

    private void d() {
        Future future = this.e;
        if (future != null) {
            if (!future.isCancelled() && !this.e.isDone()) {
                this.e.cancel(true);
            }
            this.e = null;
        }
    }

    public String e() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Pair pair : this.g) {
                sb.append(pair.first);
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(pair.second);
                sb.append(";");
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Exception e) {
            a.a.d(s0.b("lrlfZllBDHOB\\"), s0.b("de{jEvHLD\tAI\u000eJI_AQMcgB]FT]}A[SH"), new Throwable[]{e});
            f0.b(e);
            return "";
        }
    }

    public a.b<Pair<String, String>, Long, Long> f() {
        Future future;
        this.g.clear();
        a.b<Pair<String, String>, Long, Long> bVarA = null;
        try {
            Future future2 = this.e;
            if (future2 != null) {
                try {
                    bVarA = (a.b) future2.get();
                } catch (InterruptedException | ExecutionException e) {
                    a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("g|qcPf\u0001WE\tOBZ\rADwYAf TSG[\u0003\u0018") + e.getMessage(), new Throwable[0]);
                }
                if (bVarA == null && (bVarA = a()) == null && (future = this.e) != null) {
                    try {
                        bVarA = (a.b) future.get();
                    } catch (InterruptedException | ExecutionException e2) {
                        a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("g|qcPf\u0001WE\tOBZ\rADwYAf TSG[\u0003\u0018") + e2.getMessage(), new Throwable[0]);
                    }
                }
            } else if (bVarA == null) {
                bVarA = (a.b) future.get();
            }
        } catch (Exception e3) {
            a.a.d(s0.b("lrlfZllBDHOB\\"), s0.b("de{jEvHLD\tAI\u000e`C_j_@Ea^ST_K"), new Throwable[]{e3});
            f0.b(e3);
        }
        if (bVarA != null) {
            return bVarA;
        }
        a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("lrlfZl\u0001DO]{B@^CYGQZi BWGOKV^PZ\u001c_WGaKXU$fgy|~.Y~bR}u{\u0006su\u007fv{ytu"), new Throwable[0]);
        return m;
    }

    public long g() {
        return this.d.size();
    }

    public boolean h() {
        return this.b;
    }

    public boolean i() {
        return this.a.a();
    }

    public void j() {
        this.c = SystemClock.uptimeMillis();
        this.d.clear();
        d();
        this.g.clear();
    }

    public void k() {
        if (this.d.size() < 128 && !this.f.get()) {
            try {
                if (!this.a.c()) {
                    a.a.d(s0.b("lrlfZllBDHOB\\"), s0.b("lrlfZl\u0001OCZ\\B@H^\u000bqUIasD@RNPWY\u001e[]R^Dd"), new Throwable[0]);
                } else {
                    this.b = true;
                    this.a.addObserver(this);
                }
            } catch (Exception e) {
                a.a.d(s0.b("lrlfZllBDHOB\\"), s0.b("mtk{PlDQ\n[M@G^XNq\u0010Z`rUE\u0013_A[RNIUT\\"), new Throwable[]{e});
                f0.b(e);
            }
        }
    }

    public void l() {
        try {
            this.a.e();
        } catch (Exception e) {
            a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("mtk{PlDQ\n\\FUKJEXwU\\(fQ[__]"), new Throwable[]{e});
        }
        this.a.deleteObservers();
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (this.d.size() >= 128) {
                com.cyberfend.cyfsecurity.c.t().l0();
                l();
                b();
                return;
            }
            if (this.d.size() >= 16 && !this.h) {
                this.h = true;
                this.i.b();
            }
            y yVar = (y) obj;
            synchronized (this.d) {
                this.d.add(yVar);
            }
        } catch (Exception e) {
            a.a.h(s0.b("lrlfZllBDHOB\\"), s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013WVL^QS\u001c^DDnJ"), new Throwable[]{e});
            f0.b(e);
        }
    }
}
