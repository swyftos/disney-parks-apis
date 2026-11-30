package hl0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class g0 {
    private static g0 g;
    private static final Object h = new Object();
    private SharedPreferences a;
    private SharedPreferences.Editor b;
    private final List<c0> c;
    private final Semaphore d = new Semaphore(1);
    int e = 0;
    final ConcurrentHashMap<String, String> f = new ConcurrentHashMap<>();

    class a implements Runnable {
        final /* synthetic */ CountDownLatch a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        a(CountDownLatch countDownLatch, int i, b bVar) {
            this.a = countDownLatch;
            this.b = i;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.this.c(this.a, this.b, this.c);
        }
    }

    private class b extends e {
        c0 b;
        final CountDownLatch c;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                g0.this.t("onPostExecuteInner");
            }
        }

        public b(c0 c0Var, CountDownLatch countDownLatch) {
            this.b = c0Var;
            this.c = countDownLatch;
        }

        private void f(j0 j0Var) {
            boolean z;
            j.l("onRequestSuccess " + j0Var);
            JSONObject jSONObjectC = j0Var.c();
            if (jSONObjectC == null) {
                this.b.p(n36.ARES_TRY_ON_CAPTURE_FIELD_NUMBER, "Null response json.");
            }
            c0 c0Var = this.b;
            if ((c0Var instanceof d0) && jSONObjectC != null) {
                try {
                    ((d0) c0Var).O();
                    c.P().j.put(null, jSONObjectC.getString("url"));
                } catch (JSONException e) {
                    j.m("Caught JSONException " + e.getMessage());
                }
            }
            if (this.b instanceof f0) {
                if (!c.P().h0() && jSONObjectC != null) {
                    try {
                        t tVar = t.SessionID;
                        boolean z2 = true;
                        if (jSONObjectC.has(tVar.getKey())) {
                            c.P().c.P0(jSONObjectC.getString(tVar.getKey()));
                            z = true;
                        } else {
                            z = false;
                        }
                        t tVar2 = t.RandomizedBundleToken;
                        if (jSONObjectC.has(tVar2.getKey())) {
                            String string = jSONObjectC.getString(tVar2.getKey());
                            if (!c.P().c.M().equals(string)) {
                                c.P().j.clear();
                                c.P().c.K0(string);
                                z = true;
                            }
                        }
                        t tVar3 = t.RandomizedDeviceToken;
                        if (jSONObjectC.has(tVar3.getKey())) {
                            c.P().c.L0(jSONObjectC.getString(tVar3.getKey()));
                        } else {
                            z2 = z;
                        }
                        if (z2) {
                            g0.this.x();
                        }
                    } catch (JSONException e2) {
                        j.m("Caught JSONException " + e2.getMessage());
                    }
                }
                if (this.b instanceof f0) {
                    c.P().z0(c.g.INITIALISED);
                    c.P().k();
                    if (c.P().q != null) {
                        c.P().q.countDown();
                    }
                    if (c.P().p != null) {
                        c.P().p.countDown();
                    }
                }
            }
            if (jSONObjectC != null) {
                this.b.v(j0Var, c.P());
                g0.this.u(this.b);
            } else if (this.b.F()) {
                this.b.e();
            } else {
                g0.this.u(this.b);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j0 doInBackground(Void... voidArr) {
            j0 j0VarF;
            this.b.f();
            if (c.P().W().c() && !this.b.x()) {
                return new j0(this.b.m(), -117, Utils.Str.EMPTY_STRING, "Tracking is disabled");
            }
            String strN = c.P().c.n();
            j0 j0Var = null;
            try {
                if (this.b.r()) {
                    j0VarF = c.P().H().e(this.b.n(), this.b.j(), this.b.m(), strN);
                } else {
                    j.l("BranchPostTask doInBackground beginning rest post for " + this.b);
                    j0VarF = c.P().H().f(this.b.l(g0.this.f), this.b.n(), this.b.m(), strN);
                }
                j0Var = j0VarF;
                CountDownLatch countDownLatch = this.c;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                return j0Var;
            } catch (Exception e) {
                j.l("BranchPostTask doInBackground caught exception: " + e.getMessage());
                return j0Var;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(j0 j0Var) {
            super.onPostExecute(j0Var);
            d(j0Var);
        }

        void d(j0 j0Var) {
            try {
                j.l("onPostExecuteInner " + this.b);
                c.I();
            } catch (Exception e) {
                j.b("Failed to invoke tracing request callback:" + e.getMessage());
            }
            CountDownLatch countDownLatch = this.c;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            if (j0Var == null) {
                this.b.p(-122, "Null response.");
                return;
            }
            int iD = j0Var.d();
            if (iD == 200) {
                f(j0Var);
            } else {
                e(j0Var, iD);
            }
            g0.this.e = 0;
            new Handler(Looper.getMainLooper()).post(new a());
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        /* JADX WARN: Instruction removed from duplicated block: B:14:0x004d, please report this as an issue */
        void e(j0 j0Var, int i) {
            j.l("onRequestFailed " + j0Var.b());
            if ((this.b instanceof f0) && "bnc_no_value".equals(c.P().c.W())) {
                c.P().z0(c.g.UNINITIALISED);
            }
            if (i == 400 || i == 409) {
                c0 c0Var = this.b;
                if (c0Var instanceof d0) {
                    ((d0) c0Var).P();
                } else {
                    g0.this.e = 0;
                    this.b.p(i, j0Var.a() + i + Constants.SINGLE_SPACE + j0Var.b());
                }
            } else {
                g0.this.e = 0;
                this.b.p(i, j0Var.a() + i + Constants.SINGLE_SPACE + j0Var.b());
            }
            if ((400 > i || i > 451) && i != -117 && this.b.F() && this.b.j < c.P().c.K()) {
                this.b.e();
            } else {
                c.P().i.u(this.b);
            }
            this.b.j++;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            this.b.u();
            this.b.g();
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    private g0(Context context) {
        j.l("Creating ServerRequestQueue " + context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("BNC_Server_Request_Queue", 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
        List<c0> listSynchronizedList = Collections.synchronizedList(new LinkedList());
        this.c = listSynchronizedList;
        j.l("Created queue " + listSynchronizedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(CountDownLatch countDownLatch, int i, b bVar) {
        try {
            if (countDownLatch.await(i, TimeUnit.MILLISECONDS)) {
                return;
            }
            bVar.cancel(true);
            bVar.d(new j0(bVar.b.m(), -120, Utils.Str.EMPTY_STRING, "Thread task timed out. Timeout: " + i));
        } catch (InterruptedException e) {
            j.b("Caught InterruptedException " + e.getMessage());
            bVar.cancel(true);
            bVar.d(new j0(bVar.b.m(), -120, Utils.Str.EMPTY_STRING, e.getMessage()));
        }
    }

    private void f(c0 c0Var, int i) {
        j.l("executeTimedBranchPostTask " + c0Var);
        if (c0Var instanceof f0) {
            j.l("callback to be returned " + ((f0) c0Var).m);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        b bVar = new b(c0Var, countDownLatch);
        bVar.a(new Void[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(new a(countDownLatch, i, bVar)).start();
        } else {
            c(countDownLatch, i, bVar);
        }
    }

    public static g0 g(Context context) {
        if (g == null) {
            synchronized (g0.class) {
                try {
                    if (g == null) {
                        g = new g0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    private boolean j() {
        return !c.P().c.N().equals("bnc_no_value");
    }

    private boolean k() {
        return !c.P().c.V().equals("bnc_no_value");
    }

    private boolean o() {
        return k() && j();
    }

    private boolean v(c0 c0Var) {
        return ((c0Var instanceof f0) || (c0Var instanceof d0)) ? false : true;
    }

    public void b(String str, String str2) {
        this.f.put(str, str2);
    }

    public boolean d() {
        int i;
        synchronized (h) {
            i = 0;
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                try {
                    if (this.c.get(i2) instanceof f0) {
                        i++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i <= 1;
    }

    void e() {
        synchronized (h) {
            try {
                j.l("Queue operation clear: " + this.c);
                this.c.clear();
                j.l("Queue cleared.");
            } catch (UnsupportedOperationException e) {
                j.b("Caught UnsupportedOperationException " + e.getMessage());
            }
        }
    }

    f0 h() {
        synchronized (h) {
            try {
                for (c0 c0Var : this.c) {
                    j.l("Checking if " + c0Var + " is instanceof ServerRequestInitSession");
                    if (c0Var instanceof f0) {
                        f0 f0Var = (f0) c0Var;
                        j.l(f0Var + " is initiated by client: " + f0Var.n);
                        if (f0Var.n) {
                            return f0Var;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i() {
        int size;
        synchronized (h) {
            size = this.c.size();
        }
        return size;
    }

    boolean l() {
        return !c.P().c.M().equals("bnc_no_value");
    }

    void m(c0 c0Var, int i) {
        synchronized (h) {
            try {
                try {
                    j.l("Queue operation insert. Request: " + c0Var + " Size: " + this.c.size() + " Index: " + i);
                    if (this.c.size() < i) {
                        i = this.c.size();
                    }
                    this.c.add(i, c0Var);
                } catch (IndexOutOfBoundsException e) {
                    j.b("Caught IndexOutOfBoundsException " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void n(c0 c0Var) {
        j.l("Queue operation insertRequestAtFront " + c0Var + " networkCount_: " + this.e);
        if (this.e == 0) {
            m(c0Var, 0);
        } else {
            m(c0Var, 1);
        }
    }

    c0 p() {
        c0 c0Var;
        synchronized (h) {
            try {
                c0Var = this.c.get(0);
            } catch (IndexOutOfBoundsException | NoSuchElementException e) {
                j.m("Caught Exception ServerRequestQueue peek: " + e.getMessage());
                c0Var = null;
            }
        }
        return c0Var;
    }

    c0 q(int i) {
        Throwable e;
        c0 c0Var;
        synchronized (h) {
            try {
                c0Var = this.c.get(i);
                try {
                    j.l("Queue operation peekAt " + c0Var);
                } catch (IndexOutOfBoundsException | NoSuchElementException e2) {
                    e = e2;
                    j.b("Caught Exception ServerRequestQueue peekAt " + i + ": " + e.getMessage());
                }
            } catch (IndexOutOfBoundsException | NoSuchElementException e3) {
                e = e3;
                c0Var = null;
            }
        }
        return c0Var;
    }

    public void r() {
        y yVarT = c.P().T();
        boolean zD = d();
        j.l("postInitClear " + yVarT + " can clear init data " + zD);
        if (yVarT == null || !zD) {
            return;
        }
        yVarT.H0("bnc_no_value");
        yVarT.y0("bnc_no_value");
        yVarT.o0("bnc_no_value");
        yVarT.x0("bnc_no_value");
        yVarT.w0("bnc_no_value");
        yVarT.n0("bnc_no_value");
        yVarT.J0("bnc_no_value");
        yVarT.B0("bnc_no_value");
        yVarT.E0(false);
        yVarT.z0("bnc_no_value");
        if (yVarT.I("bnc_previous_update_time") == 0) {
            yVarT.I0("bnc_previous_update_time", yVarT.I("bnc_last_known_update_time"));
        }
    }

    public void s() {
        if (j.c().getLevel() == j.a.VERBOSE.getLevel()) {
            synchronized (h) {
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < this.c.size(); i++) {
                        sb.append(this.c.get(i));
                        sb.append(" with locks ");
                        sb.append(this.c.get(i).y());
                        sb.append("\n");
                    }
                    j.l("Queue is: " + ((Object) sb));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void t(String str) {
        j.l("processNextQueueItem " + str);
        s();
        try {
            this.d.acquire();
            if (this.e != 0 || i() <= 0) {
                this.d.release();
                return;
            }
            this.e = 1;
            c0 c0VarP = p();
            this.d.release();
            if (c0VarP == null) {
                u(null);
                return;
            }
            j.a("processNextQueueItem, req " + c0VarP);
            if (c0VarP.t()) {
                this.e = 0;
                return;
            }
            if (!(c0VarP instanceof h0) && !l()) {
                j.a("Branch Error: User session has not been initialized!");
                this.e = 0;
                j.l("Invoking " + c0VarP + " handleFailure. Has no session. hasUser: " + l());
                StringBuilder sb = new StringBuilder();
                sb.append("Request ");
                sb.append(c0VarP);
                sb.append(" has no session.");
                c0VarP.p(-101, sb.toString());
                return;
            }
            if (!v(c0VarP) || o()) {
                f(c0VarP, c.P().c.Y());
                return;
            }
            this.e = 0;
            j.l("Invoking " + c0VarP + " handleFailure. Has no session.");
            c0VarP.p(-101, "Request " + c0VarP + " has no session.");
        } catch (Exception e) {
            j.b("Caught Exception " + str + " processNextQueueItem: " + e.getMessage() + " stacktrace: " + j.j(e));
        }
    }

    public boolean u(c0 c0Var) {
        boolean z;
        synchronized (h) {
            z = false;
            try {
                try {
                    j.l("Queue operation remove. Request: " + c0Var);
                    z = this.c.remove(c0Var) || !this.c.contains(c0Var);
                    j.l("Queue operation remove. Removed: " + z);
                } catch (UnsupportedOperationException e) {
                    j.b("Caught UnsupportedOperationException " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    void w(c0.b bVar) {
        synchronized (h) {
            try {
                for (c0 c0Var : this.c) {
                    if (c0Var != null) {
                        c0Var.B(bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void x() {
        JSONObject jSONObjectK;
        for (int i = 0; i < i(); i++) {
            try {
                c0 c0VarQ = q(i);
                j.l("Queue operation updateAllRequestsInQueue updating: " + c0VarQ);
                if (c0VarQ != null && (jSONObjectK = c0VarQ.k()) != null) {
                    t tVar = t.SessionID;
                    if (jSONObjectK.has(tVar.getKey())) {
                        c0VarQ.k().put(tVar.getKey(), c.P().c.V());
                    }
                    t tVar2 = t.RandomizedBundleToken;
                    if (jSONObjectK.has(tVar2.getKey())) {
                        c0VarQ.k().put(tVar2.getKey(), c.P().c.M());
                    }
                    t tVar3 = t.RandomizedDeviceToken;
                    if (jSONObjectK.has(tVar3.getKey())) {
                        c0VarQ.k().put(tVar3.getKey(), c.P().c.N());
                    }
                }
            } catch (JSONException e) {
                j.b("Caught JSONException " + e.getMessage());
                return;
            }
        }
    }
}
