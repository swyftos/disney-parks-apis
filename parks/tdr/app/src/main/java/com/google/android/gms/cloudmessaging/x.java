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
import com.google.android.gms.common.internal.C0819m;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class x implements ServiceConnection {
    y c;
    final /* synthetic */ C f;
    int a = 0;
    final Messenger b = new Messenger(new I4.f(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.u
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i);
            }
            x xVar = this.a;
            synchronized (xVar) {
                try {
                    A a = (A) xVar.e.get(i);
                    if (a == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i);
                        return true;
                    }
                    xVar.e.remove(i);
                    xVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        a.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    a.a(data);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }));
    final Queue d = new ArrayDeque();
    final SparseArray e = new SparseArray();

    /* synthetic */ x(C c, w wVar) {
        this.f = c;
    }

    final synchronized void a(int i, String str) {
        b(i, str, null);
    }

    final synchronized void b(int i, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i2 = this.a;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.a = 4;
            A4.a.b().c(this.f.a, this);
            zzt zztVar = new zzt(i, str, th);
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((A) it.next()).c(zztVar);
            }
            this.d.clear();
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                ((A) this.e.valueAt(i3)).c(zztVar);
            }
            this.e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.r
            @Override // java.lang.Runnable
            public final void run() {
                final A a;
                while (true) {
                    final x xVar = this.a;
                    synchronized (xVar) {
                        try {
                            if (xVar.a != 2) {
                                return;
                            }
                            if (xVar.d.isEmpty()) {
                                xVar.f();
                                return;
                            } else {
                                a = (A) xVar.d.poll();
                                xVar.e.put(a.a, a);
                                xVar.f.b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.v
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        xVar.e(a.a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(a)));
                    }
                    C c = xVar.f;
                    Messenger messenger = xVar.b;
                    int i = a.c;
                    Context context = c.a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = a.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", a.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", a.d);
                    messageObtain.setData(bundle);
                    try {
                        xVar.c.a(messageObtain);
                    } catch (RemoteException e) {
                        xVar.a(2, e.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i) {
        A a = (A) this.e.get(i);
        if (a != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i);
            this.e.remove(i);
            a.c(new zzt(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.a == 2 && this.d.isEmpty() && this.e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.a = 3;
                A4.a.b().c(this.f.a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(A a) {
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                this.d.add(a);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.d.add(a);
            c();
            return true;
        }
        this.d.add(a);
        C0819m.p(this.a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (A4.a.b().a(this.f.a, intent, this, 1)) {
                this.f.b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            b(0, "Unable to bind to service", e);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.q
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.a;
                IBinder iBinder2 = iBinder;
                synchronized (xVar) {
                    if (iBinder2 == null) {
                        xVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        xVar.c = new y(iBinder2);
                        xVar.a = 2;
                        xVar.c();
                    } catch (RemoteException e) {
                        xVar.a(0, e.getMessage());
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
        this.f.b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(2, "Service disconnected");
            }
        });
    }
}
