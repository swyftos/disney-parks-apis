package xr0;

import QQX.OLb;
import android.app.Application;
import android.hardware.SensorManager;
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
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class z implements Observer {
    public static int k = 5545;
    private static final a.b l = new a.b(new Pair("", ""), 0L, 0L);

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private final r0 a;
    private boolean b;
    private long c;
    private Future f;
    private boolean i;
    private final e j;
    private final ArrayList d = new ArrayList();
    private final Set e = new LinkedHashSet();
    private final OLb g = Executors.newSingleThreadExecutor();
    private final AtomicBoolean h = new AtomicBoolean(false);

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a.b<Pair<String, String>, Long, Long> call() {
            return z.this.a();
        }
    }

    public z(Application application, e eVar) {
        a.a.g(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("hsq{\\cMJP@F@\u000eB^Bf^ZitY]]\u001aTYY_ZYI"), new Throwable[0]);
        this.c = SystemClock.uptimeMillis();
        this.a = new r0(application, eVar);
        this.j = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b<Pair<String, String>, Long, Long> a() throws Throwable {
        ArrayList arrayList;
        int i;
        int i2;
        float[] fArr;
        float f;
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null) {
            int i3 = 1;
            if (arrayList2.size() > 1) {
                synchronized (this.d) {
                    arrayList = new ArrayList(this.d);
                }
                int i4 = 0;
                try {
                    if (!this.h.compareAndSet(false, true)) {
                        return null;
                    }
                    try {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int iB = (int) rm0.a.b(arrayList.size());
                        float[] fArr2 = new float[iB];
                        float[] fArr3 = new float[iB];
                        float[] fArr4 = new float[iB];
                        float[] fArr5 = new float[iB];
                        float[] fArr6 = new float[9];
                        float[] fArr7 = new float[9];
                        float[] fArr8 = new float[3];
                        long jA = this.c;
                        Iterator it = arrayList.iterator();
                        int i5 = 0;
                        while (true) {
                            i = i3;
                            if (!it.hasNext()) {
                                arrayList = arrayList;
                                i2 = i4;
                                jUptimeMillis = jUptimeMillis;
                                fArr = fArr2;
                                f = 0.0f;
                                break;
                            }
                            try {
                                w wVar = (w) it.next();
                                i2 = i4;
                                try {
                                    f = 0.0f;
                                    if (SensorManager.getRotationMatrix(fArr6, fArr7, wVar.c(), wVar.d())) {
                                        SensorManager.getOrientation(fArr6, fArr8);
                                        float degrees = (float) Math.toDegrees(fArr8[i2]);
                                        float degrees2 = (float) Math.toDegrees(fArr8[i]);
                                        float degrees3 = (float) Math.toDegrees(fArr8[2]);
                                        float f2 = degrees * (-1.0f);
                                        if (f2 < 0.0f) {
                                            f2 += 360.0f;
                                        }
                                        fArr2[i5] = f2;
                                        fArr3[i5] = degrees2 * (-1.0f);
                                        fArr4[i5] = degrees3;
                                        fArr = fArr2;
                                        long jMax = Math.max(0L, wVar.a() - jA);
                                        if (wVar.e() && i5 != 0) {
                                            jMax = Math.max(0L, wVar.b());
                                            this.e.add(new Pair(Integer.valueOf(i5), Long.valueOf(wVar.a() - jA)));
                                        }
                                        fArr5[i5] = jMax;
                                    } else {
                                        arrayList = arrayList;
                                        fArr = fArr2;
                                        fArr[i5] = 0.0f;
                                        fArr3[i5] = 0.0f;
                                        fArr4[i5] = 0.0f;
                                        fArr5[i5] = 0.0f;
                                    }
                                    jA = wVar.a();
                                    int i6 = i5 + 1;
                                    if (i6 >= iB) {
                                        break;
                                    }
                                    i5 = i6;
                                    fArr2 = fArr;
                                    i3 = i;
                                    i4 = i2;
                                    jUptimeMillis = jUptimeMillis;
                                    arrayList = arrayList;
                                } catch (Exception e) {
                                    e = e;
                                    String strB = s0.b("noqj[v@WCFFjOCMLfB");
                                    String strB2 = s0.b("de{jEvHLD\tAI\u000eJI_wY@o _@Z_WLVJTSU\u0012Dv[ZUw");
                                    Throwable[] thArr = new Throwable[i];
                                    thArr[0] = e;
                                    a.a.h(strB, strB2, thArr);
                                    f0.b(e);
                                    this.h.set(false);
                                    return l;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                String strB3 = s0.b("noqj[v@WCFFjOCMLfB");
                                String strB4 = s0.b("de{jEvHLD\tAI\u000eJI_wY@o _@Z_WLVJTSU\u0012Dv[ZUw");
                                Throwable[] thArr2 = new Throwable[i];
                                thArr2[0] = e;
                                a.a.h(strB3, strB4, thArr2);
                                f0.b(e);
                                this.h.set(false);
                                return l;
                            } catch (Throwable th) {
                                th = th;
                                this.h.set(false);
                                throw th;
                            }
                        }
                        Pair pairC = rm0.c.c(fArr);
                        Pair pairC2 = rm0.c.c(fArr3);
                        Pair pairC3 = rm0.c.c(fArr4);
                        Pair pair = new Pair(((String) pairC.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC2.first) + MyPlansAnalytics.COLON_SEPARATOR + ((String) pairC3.first), (String) rm0.c.d(fArr5, f).first);
                        long jLongValue = ((Long) pairC.second).longValue() + ((Long) pairC2.second).longValue() + ((Long) pairC3.second).longValue();
                        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                        a.a.g(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("noqj[v@WCFF\u0007k[IEw\u0010mgu^F\t\u001a") + iB + "/" + arrayList.size(), new Throwable[i2]);
                        a.a.g(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("noqj[v@WCFF\u0007}ioJoS\u0003\\i]W\t\u001a") + jUptimeMillis2 + s0.b("Ln"), new Throwable[0]);
                        a.b<Pair<String, String>, Long, Long> bVar = new a.b<>(pair, Long.valueOf(jLongValue), Long.valueOf((long) iB));
                        this.h.set(false);
                        return bVar;
                    } catch (Exception e3) {
                        e = e3;
                        i = i3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return l;
    }

    private void b() {
        try {
            Future future = this.f;
            if (future != null && !future.isCancelled() && !this.f.isDone()) {
                return;
            }
            this.f = this.g.submit(new a());
        } catch (Exception e) {
            a.a.d(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("Riy}ADTW_[M\u0007K_^Dq"), new Throwable[]{e});
        }
    }

    private void d() {
        int i;
        Future future = this.f;
        if (future != null) {
            if (!future.isCancelled()) {
                boolean zIsDone = this.f.isDone();
                if (k <= 5544) {
                    while (true) {
                        i = k;
                        int i2 = i + 39;
                        if (i2 != 48) {
                            if (i2 == 164) {
                                k = ((i % 33) % 2) >> 20;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    while (true) {
                        k = ((k ^ 3967) % 31) + i;
                    }
                } else if (!zIsDone) {
                    this.f.cancel(true);
                }
            }
            this.f = null;
        }
    }

    public String e() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Pair pair : this.e) {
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
            a.a.d(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("de{jEvHLD\tAI\u000eJI_AQMcgB]FT]}A[SH"), new Throwable[]{e});
            f0.b(e);
            return "";
        }
    }

    public a.b<Pair<String, String>, Long, Long> f() {
        Future future;
        this.e.clear();
        a.b<Pair<String, String>, Long, Long> bVarA = null;
        try {
            Future future2 = this.f;
            if (future2 != null) {
                try {
                    bVarA = (a.b) future2.get();
                } catch (InterruptedException | ExecutionException e) {
                    a.a.h(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("g|qcPf\u0001WE\tOBZ\rCYjU@|aD[\\T\u0019\\VJ\\\u0006\u001b") + e.getMessage(), new Throwable[0]);
                }
                if (bVarA == null && (bVarA = a()) == null && (future = this.f) != null) {
                    try {
                        bVarA = (a.b) future.get();
                    } catch (InterruptedException | ExecutionException e2) {
                        a.a.h(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("g|qcPf\u0001WE\tOBZ\rCYjU@|aD[\\T\u0019\\VJ\\\u0006\u001b") + e2.getMessage(), new Throwable[0]);
                    }
                }
            } else if (bVarA == null) {
                bVarA = (a.b) future.get();
            }
        } catch (Exception e3) {
            a.a.d(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("de{jEvHLD\tAI\u000eb^Bf^ZitY]]wXVVYXN"), new Throwable[]{e3});
            f0.b(e3);
        }
        if (bVarA != null) {
            return bVarA;
        }
        a.a.h(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("noqj[v@WCFF\u0007IHXxf^]grtSG[\u0019JRJHNU[Og\u001ePDbb\u007fe|'k`|\u007f[1D}Oexvn9~vrq~zpi"), new Throwable[0]);
        return l;
    }

    public long g() {
        return this.d.size();
    }

    public boolean h() {
        return this.b;
    }

    public boolean i() {
        return this.a.b();
    }

    public void j() {
        this.c = SystemClock.uptimeMillis();
        this.d.clear();
        d();
        this.e.clear();
    }

    public void k() {
        if (this.d.size() < 128 && !this.h.get()) {
            try {
                if (!this.a.c()) {
                    a.a.d(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("noqj[v@WCFF\u0007BD__f^Kz BWTSJLE_IUT\\\u0001f_]Mag"), new Throwable[0]);
                } else {
                    this.b = true;
                    this.a.addObserver(this);
                }
            } catch (Exception e) {
                a.a.d(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("mtk{PlDQ\n[M@G^XNq\u0010Z`rUE\u0013_A[RNIUT\\"), new Throwable[]{e});
                f0.b(e);
            }
        }
    }

    public void l() {
        try {
            this.a.d();
        } catch (Exception e) {
            a.a.h(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("mtk{PlDQ\n\\FUKJEXwU\\(fQ[__]"), new Throwable[]{e});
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
            if (this.d.size() >= 16 && !this.i) {
                this.i = true;
                this.j.b();
            }
            w wVar = (w) obj;
            synchronized (this.d) {
                this.d.add(wVar);
            }
        } catch (Exception e) {
            a.a.h(s0.b("noqj[v@WCFFjOCMLfB"), s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013UKQRPI]O[Nn\u001eQWam~"), new Throwable[]{e});
            f0.b(e);
        }
    }
}
