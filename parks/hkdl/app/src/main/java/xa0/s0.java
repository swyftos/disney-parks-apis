package xa0;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class s0 {
    private static final Map o = new HashMap();
    private final Context a;
    private final h0 b;
    private final String c;
    private boolean g;
    private final Intent h;
    private ServiceConnection l;
    private IInterface m;
    private final wa0.n n;
    private final List d = new ArrayList();
    private final Set e = new HashSet();
    private final Object f = new Object();
    private final IBinder.DeathRecipient j = new IBinder.DeathRecipient() { // from class: xa0.k0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            s0.j(this.a);
        }
    };
    private final AtomicInteger k = new AtomicInteger(0);
    private final WeakReference i = new WeakReference(null);

    public s0(Context context, h0 h0Var, String str, Intent intent, wa0.n nVar, n0 n0Var) {
        this.a = context;
        this.b = h0Var;
        this.c = str;
        this.h = intent;
        this.n = nVar;
    }

    public static /* synthetic */ void j(s0 s0Var) {
        s0Var.b.d("reportBinderDeath", new Object[0]);
        n0 n0Var = (n0) s0Var.i.get();
        if (n0Var != null) {
            s0Var.b.d("calling onBinderDied", new Object[0]);
            n0Var.a();
        } else {
            s0Var.b.d("%s : Binder has died.", s0Var.c);
            Iterator it = s0Var.d.iterator();
            while (it.hasNext()) {
                ((i0) it.next()).c(s0Var.v());
            }
            s0Var.d.clear();
        }
        synchronized (s0Var.f) {
            s0Var.w();
        }
    }

    static /* bridge */ /* synthetic */ void n(final s0 s0Var, final TaskCompletionSource taskCompletionSource) {
        s0Var.e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: xa0.j0
            public final void onComplete(Task task) {
                this.a.t(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void p(s0 s0Var, i0 i0Var) {
        if (s0Var.m != null || s0Var.g) {
            if (!s0Var.g) {
                i0Var.run();
                return;
            } else {
                s0Var.b.d("Waiting to bind to the service.", new Object[0]);
                s0Var.d.add(i0Var);
                return;
            }
        }
        s0Var.b.d("Initiate binding to the service.", new Object[0]);
        s0Var.d.add(i0Var);
        r0 r0Var = new r0(s0Var, null);
        s0Var.l = r0Var;
        s0Var.g = true;
        if (s0Var.a.bindService(s0Var.h, r0Var, 1)) {
            return;
        }
        s0Var.b.d("Failed to bind to the service.", new Object[0]);
        s0Var.g = false;
        Iterator it = s0Var.d.iterator();
        while (it.hasNext()) {
            ((i0) it.next()).c(new b());
        }
        s0Var.d.clear();
    }

    static /* bridge */ /* synthetic */ void q(s0 s0Var) {
        s0Var.b.d("linkToDeath", new Object[0]);
        try {
            s0Var.m.asBinder().linkToDeath(s0Var.j, 0);
        } catch (RemoteException e) {
            s0Var.b.c(e, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void r(s0 s0Var) {
        s0Var.b.d("unlinkToDeath", new Object[0]);
        s0Var.m.asBinder().unlinkToDeath(s0Var.j, 0);
    }

    private final RemoteException v() {
        return new RemoteException(String.valueOf(this.c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(v());
        }
        this.e.clear();
    }

    public final Handler c() {
        Handler handler;
        Map map = o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.m;
    }

    public final void s(i0 i0Var, TaskCompletionSource taskCompletionSource) {
        c().post(new l0(this, i0Var.b(), taskCompletionSource, i0Var));
    }

    final /* synthetic */ void t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
    }

    public final void u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        c().post(new m0(this));
    }
}
