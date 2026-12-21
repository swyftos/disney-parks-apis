package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.disney.id.android.Guest;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    y f26331c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C f26334f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f26329a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f26330b = new Messenger(new H4.f(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.u
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i10);
            }
            x xVar = this.f26326a;
            synchronized (xVar) {
                try {
                    A a10 = (A) xVar.f26333e.get(i10);
                    if (a10 == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i10);
                        return true;
                    }
                    xVar.f26333e.remove(i10);
                    xVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        a10.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    a10.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Queue f26332d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final SparseArray f26333e = new SparseArray();

    /* synthetic */ x(C c10, w wVar) {
        this.f26334f = c10;
    }

    final synchronized void a(int i10, String str) {
        b(i10, str, null);
    }

    final synchronized void b(int i10, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i11 = this.f26329a;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f26329a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f26329a = 4;
            p331z4.a.b().c(this.f26334f.f26276a, this);
            zzt zztVar = new zzt(i10, str, th);
            Iterator it = this.f26332d.iterator();
            while (it.hasNext()) {
                ((A) it.next()).c(zztVar);
            }
            this.f26332d.clear();
            for (int i12 = 0; i12 < this.f26333e.size(); i12++) {
                ((A) this.f26333e.valueAt(i12)).c(zztVar);
            }
            this.f26333e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        this.f26334f.f26277b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.r
            @Override // java.lang.Runnable
            public final void run() {
                final A a10;
                while (true) {
                    final x xVar = this.f26323a;
                    synchronized (xVar) {
                        try {
                            if (xVar.f26329a != 2) {
                                return;
                            }
                            if (xVar.f26332d.isEmpty()) {
                                xVar.f();
                                return;
                            } else {
                                a10 = (A) xVar.f26332d.poll();
                                xVar.f26333e.put(a10.f26271a, a10);
                                xVar.f26334f.f26277b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.v
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xVar.e(a10.f26271a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(a10)));
                    }
                    C c10 = xVar.f26334f;
                    Messenger messenger = xVar.f26330b;
                    int i10 = a10.f26273c;
                    Context context = c10.f26276a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = a10.f26271a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", a10.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle(Guest.DATA, a10.f26274d);
                    messageObtain.setData(bundle);
                    try {
                        xVar.f26331c.a(messageObtain);
                    } catch (RemoteException e10) {
                        xVar.a(2, e10.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f26329a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i10) {
        A a10 = (A) this.f26333e.get(i10);
        if (a10 != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i10);
            this.f26333e.remove(i10);
            a10.c(new zzt(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.f26329a == 2 && this.f26332d.isEmpty() && this.f26333e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f26329a = 3;
                p331z4.a.b().c(this.f26334f.f26276a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(A a10) {
        int i10 = this.f26329a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f26332d.add(a10);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f26332d.add(a10);
            c();
            return true;
        }
        this.f26332d.add(a10);
        C2608m.p(this.f26329a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f26329a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (p331z4.a.b().a(this.f26334f.f26276a, intent, this, 1)) {
                this.f26334f.f26277b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26324a.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e10) {
            b(0, "Unable to bind to service", e10);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f26334f.f26277b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.q
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.f26321a;
                IBinder iBinder2 = iBinder;
                synchronized (xVar) {
                    if (iBinder2 == null) {
                        xVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        xVar.f26331c = new y(iBinder2);
                        xVar.f26329a = 2;
                        xVar.c();
                    } catch (RemoteException e10) {
                        xVar.a(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f26334f.f26277b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f26325a.a(2, "Service disconnected");
            }
        });
    }
}
