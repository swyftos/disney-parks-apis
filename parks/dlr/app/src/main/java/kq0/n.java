package kq0;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class n {
    public static int i = 7868;
    public static int j = 5256;
    static String k;
    static String l;
    static SZI m;
    static String n;
    static String o;
    private final Context b;
    private Future e;

    /* JADX INFO: Incorrect field signature: LOmG; */
    private int f;
    private long h;

    /* JADX INFO: Incorrect field signature: Llong; */
    private ArrayList c = new ArrayList();
    private AtomicBoolean d = new AtomicBoolean(false);
    private final Map g = new HashMap();
    private final b a = new b();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair<String, Long> call() {
            return n.this.a();
        }
    }

    private class b implements Observer {
        static QJw d;
        static String e;

        /* JADX INFO: Incorrect field signature: Lshort; */
        private long a;
        private int b;

        static {
            b(false);
        }

        private b() {
            this.b = -1;
        }

        public static /* synthetic */ void b(boolean z) {
            if (z) {
                b(false);
            }
            d = s0.b("ux`{vj@MMLeF@LKNq");
            e = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013N\\@C\u001e^TZ\\Fe\u001eQWam~");
        }

        public void a() {
            this.a = SystemClock.uptimeMillis();
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            try {
                n.d(n.this);
                if (obj == null || n.this.c.size() >= 50 || n.this.d.get() || !(obj instanceof i)) {
                    return;
                }
                i iVar = (i) obj;
                i iVar2 = new i(iVar.d().longValue() - this.a, iVar.a(), iVar.b(), iVar.e(), iVar.c());
                if (this.b != iVar.b()) {
                    n.this.f = 0;
                    this.b = iVar.b();
                }
                if (n.this.f < 9) {
                    n.i(n.this);
                    n.this.c.add(iVar2);
                }
                this.a = iVar.d().longValue();
                if (n.this.c.size() >= 50) {
                    n.this.b();
                }
            } catch (Exception e2) {
                a.a.h(d, e, new Throwable[]{e2});
                f0.b(e2);
            }
        }
    }

    static {
        c(false);
    }

    public n(Context context) {
        this.b = context;
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00eb, code lost:
    
        if (kq0.n.i <= 7867) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0127, code lost:
    
        if (kq0.n.i <= 7867) goto L79;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0127 -> B:58:0x015c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<String, Long> a() {
        int i2;
        int i3;
        long jLongValue = 0;
        String str = "";
        if (this.c.size() == 0) {
            return new Pair<>("", 0L);
        }
        if (!this.d.compareAndSet(false, true)) {
            return null;
        }
        for (i iVar : this.c) {
            String str2 = iVar.a() + "," + iVar.d() + "," + iVar.b() + "," + iVar.e();
            if (iVar.c() != -1) {
                str2 = str2 + "," + iVar.c();
            }
            str = str + (str2 + ";");
            jLongValue += iVar.d().longValue() + h.h(iVar.a()) + ((long) iVar.b());
            SystemClock.uptimeMillis();
            String str3 = w0.b;
            iVar.d().longValue();
            if (j <= 5255) {
                while (true) {
                    int i4 = j;
                    int i5 = i4 + 65;
                    if (i5 != 26) {
                        if (i5 != 77) {
                            if (i5 == 219) {
                                j = ((i4 ^ 2172) * OppErrorCodes.ORDERS_NOT_ENABLED) + i4;
                            } else if (i5 != 338) {
                            }
                            j = ((j + i4) * 62) % 114;
                        }
                        while (true) {
                            i3 = i;
                            int i6 = i3 + 130;
                            if (i6 != 70) {
                                if (i6 == 209) {
                                    i = (i3 + i3) ^ 3621;
                                } else {
                                    if (i6 == 288) {
                                        break;
                                    }
                                    if (i6 == 319) {
                                        i = (i3 * 63) + i3;
                                    }
                                }
                            }
                            i = ((i >> 126) % OppErrorCodes.INVALID_PARAMETERS) % 27;
                        }
                        while (true) {
                            i = (i + i3) >> 34;
                        }
                    } else {
                        j = ((i4 ^ 3887) * 91) >> 65;
                        if (i <= 7867) {
                            while (true) {
                                i2 = i;
                                int i7 = i2 + OppErrorCodes.INVALID_PARAMETERS;
                                if (i7 == 18) {
                                    break;
                                }
                                if (i7 == 128) {
                                    i = i2 ^ 216;
                                    break;
                                }
                                if (i7 == 284) {
                                    i = (i2 % 83) >> 120;
                                }
                            }
                            while (true) {
                                i = ((i % 74) + i2) * 13;
                            }
                        }
                    }
                    j = (j + i4) * 118;
                }
            }
        }
        this.d.set(false);
        return new Pair<>(str, Long.valueOf(jLongValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            Future future = this.e;
            if (future == null || future.isCancelled() || this.e.isDone()) {
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
                this.e = executorServiceNewFixedThreadPool.submit(new a());
                executorServiceNewFixedThreadPool.shutdown();
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void c(boolean z) {
        if (z) {
            c(false);
        }
        k = s0.b("g|qcPf\u0001WE\tOBZ\rxN{D\u000elaDS\t\u001a");
        l = s0.b("mtk{PlHMM\tGI\u000eHHBw\u0010ZmxD\b\u0013");
        m = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013N\\@C\u001eXJ^\\U");
        n = s0.b("ux`{vj@MMLeF@LKNq");
        o = s0.b("de{jEvHLD\tKKKLB^s\n\u000e");
    }

    static /* synthetic */ long d(n nVar) {
        long j2 = nVar.h;
        nVar.h = 1 + j2;
        return j2;
    }

    static /* synthetic */ int i(n nVar) {
        int i2 = nVar.f;
        nVar.f = i2 + 1;
        return i2;
    }

    private void l() {
        int i2;
        Future future = this.e;
        if (future != null) {
            if (!future.isCancelled()) {
                boolean zIsDone = this.e.isDone();
                if ((i ^ 7868) != 0) {
                    while (true) {
                        int i3 = i;
                        int i4 = i3 + 39;
                        if (i4 == 64) {
                            i2 = ((i3 % 53) % 113) % 51;
                            break;
                        } else if (i4 == 136) {
                            i2 = (i3 * 119) >> 112;
                            break;
                        }
                    }
                    i = i2;
                }
                if (!zIsDone) {
                    this.e.cancel(true);
                }
            }
            this.e = null;
        }
    }

    public void m(View view) {
        s0 s0Var;
        try {
            if (!(view instanceof EditText) || (s0Var = (s0) this.g.remove(view)) == null) {
                return;
            }
            ((EditText) view).removeTextChangedListener(s0Var);
            s0Var.deleteObserver(this.a);
        } catch (Exception e) {
            a.a.h(n, o + e.getMessage(), new Throwable[0]);
        }
    }

    public Pair<String, Long> n() {
        Future future;
        Pair<String, Long> pairA = null;
        try {
            Future future2 = this.e;
            if (future2 != null) {
                try {
                    try {
                        pairA = (Pair) future2.get();
                    } catch (InterruptedException e) {
                        a.a.h(n, k + e.getMessage(), new Throwable[0]);
                    }
                } catch (ExecutionException e2) {
                    a.a.h(n, k + e2.getMessage(), new Throwable[0]);
                }
            }
            if (pairA != null) {
                return pairA;
            }
            pairA = a();
            if (pairA != null || (future = this.e) == null) {
                return pairA;
            }
            try {
                return (Pair) future.get();
            } catch (InterruptedException e3) {
                a.a.h(n, k + e3.getMessage(), new Throwable[0]);
                return pairA;
            } catch (ExecutionException e4) {
                a.a.h(n, k + e4.getMessage(), new Throwable[0]);
                return pairA;
            }
        } catch (Exception e5) {
            a.a.h(n, m, new Throwable[]{e5});
            f0.b(e5);
            return pairA;
        }
    }

    public long o() {
        return this.h;
    }

    public void p(EditText editText) {
        a.a.g(n, l + editText.getId(), new Throwable[0]);
        int iE = h.e(editText.getId());
        String strC = h.c(editText);
        s0 s0Var = ((editText.getInputType() & 129) == 129 || (editText.getInputType() & 18) == 18 || (editText.getInputType() & 145) == 145 || (editText.getInputType() & 225) == 225) ? new s0(this.b, iE, strC, true) : new s0(this.b, iE, strC, false);
        editText.addTextChangedListener(s0Var);
        s0Var.addObserver(this.a);
        this.g.put(editText, s0Var);
    }

    public void q() {
        this.a.a();
        this.f = 0;
        this.h = 0L;
        this.c.clear();
        l();
    }

    public void r(f fVar) {
        fVar.addObserver(this.a);
    }
}
