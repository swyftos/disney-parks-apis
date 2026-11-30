package ga0;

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

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class t {
    private static final Map o = new HashMap();
    private final Context a;
    private final i b;
    private boolean g;
    private final Intent h;
    private ServiceConnection l;
    private IInterface m;
    private final fa0.c n;
    private final List d = new ArrayList();
    private final Set e = new HashSet();
    private final Object f = new Object();
    private final IBinder.DeathRecipient j = new IBinder.DeathRecipient() { // from class: ga0.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.h(this.a);
        }
    };
    private final AtomicInteger k = new AtomicInteger(0);
    private final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    private final WeakReference i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, fa0.c cVar, o oVar, byte[] bArr) {
        this.a = context;
        this.b = iVar;
        this.h = intent;
        this.n = cVar;
    }

    public static /* synthetic */ void h(t tVar) {
        tVar.b.d("reportBinderDeath", new Object[0]);
        o oVar = (o) tVar.i.get();
        if (oVar != null) {
            tVar.b.d("calling onBinderDied", new Object[0]);
            oVar.zza();
        } else {
            tVar.b.d("%s : Binder has died.", tVar.c);
            Iterator it = tVar.d.iterator();
            while (it.hasNext()) {
                ((j) it.next()).c(tVar.s());
            }
            tVar.d.clear();
        }
        tVar.t();
    }

    static /* bridge */ /* synthetic */ void m(t tVar, j jVar) {
        if (tVar.m != null || tVar.g) {
            if (!tVar.g) {
                jVar.run();
                return;
            } else {
                tVar.b.d("Waiting to bind to the service.", new Object[0]);
                tVar.d.add(jVar);
                return;
            }
        }
        tVar.b.d("Initiate binding to the service.", new Object[0]);
        tVar.d.add(jVar);
        s sVar = new s(tVar, null);
        tVar.l = sVar;
        tVar.g = true;
        if (tVar.a.bindService(tVar.h, sVar, 1)) {
            return;
        }
        tVar.b.d("Failed to bind to the service.", new Object[0]);
        tVar.g = false;
        Iterator it = tVar.d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new u());
        }
        tVar.d.clear();
    }

    static /* bridge */ /* synthetic */ void n(t tVar) {
        tVar.b.d("linkToDeath", new Object[0]);
        try {
            tVar.m.asBinder().linkToDeath(tVar.j, 0);
        } catch (RemoteException e) {
            tVar.b.c(e, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(t tVar) {
        tVar.b.d("unlinkToDeath", new Object[0]);
        tVar.m.asBinder().unlinkToDeath(tVar.j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f) {
            try {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).trySetException(s());
                }
                this.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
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

    public final void p(j jVar, final TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: ga0.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.a.q(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f) {
            try {
                if (this.k.getAndIncrement() > 0) {
                    this.b.a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().post(new m(this, jVar.b(), jVar));
    }

    final /* synthetic */ void q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
    }

    public final void r(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        synchronized (this.f) {
            try {
                if (this.k.get() > 0 && this.k.decrementAndGet() > 0) {
                    this.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    c().post(new n(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
