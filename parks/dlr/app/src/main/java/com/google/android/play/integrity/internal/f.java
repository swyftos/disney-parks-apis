package com.google.android.play.integrity.internal;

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
public final class f {
    private static final Map o = new HashMap();
    private final Context a;
    private final v0 b;
    private final String c;
    private boolean g;
    private final Intent h;
    private final c1 i;
    private ServiceConnection m;
    private IInterface n;
    private final List d = new ArrayList();
    private final Set e = new HashSet();
    private final Object f = new Object();
    private final IBinder.DeathRecipient k = new IBinder.DeathRecipient() { // from class: com.google.android.play.integrity.internal.x0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            f.k(this.a);
        }
    };
    private final AtomicInteger l = new AtomicInteger(0);
    private final WeakReference j = new WeakReference(null);

    public f(Context context, v0 v0Var, String str, Intent intent, c1 c1Var, b1 b1Var) {
        this.a = context;
        this.b = v0Var;
        this.c = str;
        this.h = intent;
        this.i = c1Var;
    }

    public static /* synthetic */ void k(f fVar) {
        fVar.b.d("reportBinderDeath", new Object[0]);
        b1 b1Var = (b1) fVar.j.get();
        if (b1Var != null) {
            fVar.b.d("calling onBinderDied", new Object[0]);
            b1Var.a();
        } else {
            fVar.b.d("%s : Binder has died.", fVar.c);
            Iterator it = fVar.d.iterator();
            while (it.hasNext()) {
                ((w0) it.next()).a(fVar.w());
            }
            fVar.d.clear();
        }
        synchronized (fVar.f) {
            fVar.x();
        }
    }

    static /* bridge */ /* synthetic */ void o(final f fVar, final TaskCompletionSource taskCompletionSource) {
        fVar.e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.integrity.internal.y0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.u(taskCompletionSource, task);
            }
        });
    }

    static /* bridge */ /* synthetic */ void q(f fVar, w0 w0Var) {
        if (fVar.n != null || fVar.g) {
            if (!fVar.g) {
                w0Var.run();
                return;
            } else {
                fVar.b.d("Waiting to bind to the service.", new Object[0]);
                fVar.d.add(w0Var);
                return;
            }
        }
        fVar.b.d("Initiate binding to the service.", new Object[0]);
        fVar.d.add(w0Var);
        e eVar = new e(fVar, null);
        fVar.m = eVar;
        fVar.g = true;
        if (fVar.a.bindService(fVar.h, eVar, 1)) {
            return;
        }
        fVar.b.d("Failed to bind to the service.", new Object[0]);
        fVar.g = false;
        Iterator it = fVar.d.iterator();
        while (it.hasNext()) {
            ((w0) it.next()).a(new g());
        }
        fVar.d.clear();
    }

    static /* bridge */ /* synthetic */ void r(f fVar) {
        fVar.b.d("linkToDeath", new Object[0]);
        try {
            fVar.n.asBinder().linkToDeath(fVar.k, 0);
        } catch (RemoteException e) {
            fVar.b.c(e, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void s(f fVar) {
        fVar.b.d("unlinkToDeath", new Object[0]);
        fVar.n.asBinder().unlinkToDeath(fVar.k, 0);
    }

    private final RemoteException w() {
        return new RemoteException(String.valueOf(this.c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(w());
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
        return this.n;
    }

    public final void t(w0 w0Var, TaskCompletionSource taskCompletionSource) {
        c().post(new z0(this, w0Var.c(), taskCompletionSource, w0Var));
    }

    final /* synthetic */ void u(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
    }

    public final void v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        c().post(new a1(this));
    }
}
