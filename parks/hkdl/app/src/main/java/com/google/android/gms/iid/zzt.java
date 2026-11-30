package com.google.android.gms.iid;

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
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class zzt implements ServiceConnection {
    int state;
    final Messenger zzch;
    zzy zzci;
    final Queue<zzz<?>> zzcj;
    final SparseArray<zzz<?>> zzck;
    final /* synthetic */ zzr zzcl;

    private zzt(zzr zzrVar) {
        this.zzcl = zzrVar;
        this.state = 0;
        this.zzch = new Messenger((Handler) new com.google.android.gms.internal.gcm.zzj(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.android.gms.iid.zzu
            private final zzt zzcm;

            {
                this.zzcm = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.zzcm.zzd(message);
            }
        }));
        this.zzcj = new ArrayDeque();
        this.zzck = new SparseArray<>();
    }

    private final void zzt() {
        this.zzcl.zzce.execute(new Runnable(this) { // from class: com.google.android.gms.iid.zzw
            private final zzt zzcm;

            {
                this.zzcm = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final zzt zztVar = this.zzcm;
                while (true) {
                    synchronized (zztVar) {
                        try {
                            if (zztVar.state != 2) {
                                return;
                            }
                            if (zztVar.zzcj.isEmpty()) {
                                zztVar.zzu();
                                return;
                            }
                            final zzz<?> zzzVarPoll = zztVar.zzcj.poll();
                            zztVar.zzck.put(zzzVarPoll.zzcp, zzzVarPoll);
                            zztVar.zzcl.zzce.schedule(new Runnable(zztVar, zzzVarPoll) { // from class: com.google.android.gms.iid.zzx
                                private final zzt zzcm;
                                private final zzz zzcn;

                                {
                                    this.zzcm = zztVar;
                                    this.zzcn = zzzVarPoll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.zzcm.zzg(this.zzcn.zzcp);
                                }
                            }, 30L, TimeUnit.SECONDS);
                            if (Log.isLoggable("MessengerIpcClient", 3)) {
                                String strValueOf = String.valueOf(zzzVarPoll);
                                StringBuilder sb = new StringBuilder(strValueOf.length() + 8);
                                sb.append("Sending ");
                                sb.append(strValueOf);
                                LogInstrumentation.d("MessengerIpcClient", sb.toString());
                            }
                            Context context = zztVar.zzcl.zzl;
                            Messenger messenger = zztVar.zzch;
                            Message messageObtain = Message.obtain();
                            messageObtain.what = zzzVarPoll.what;
                            messageObtain.arg1 = zzzVarPoll.zzcp;
                            messageObtain.replyTo = messenger;
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("oneWay", zzzVarPoll.zzw());
                            bundle.putString("pkg", context.getPackageName());
                            bundle.putBundle("data", zzzVarPoll.zzcr);
                            messageObtain.setData(bundle);
                            try {
                                zzy zzyVar = zztVar.zzci;
                                Messenger messenger2 = zzyVar.zzad;
                                if (messenger2 != null) {
                                    messenger2.send(messageObtain);
                                } else {
                                    MessengerCompat messengerCompat = zzyVar.zzco;
                                    if (messengerCompat == null) {
                                        throw new IllegalStateException("Both messengers are null");
                                    }
                                    messengerCompat.send(messageObtain);
                                }
                            } catch (RemoteException e) {
                                zztVar.zzd(2, e.getMessage());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                LogInstrumentation.v("MessengerIpcClient", "Service connected");
            }
            if (iBinder == null) {
                zzd(0, "Null service connection");
                return;
            }
            try {
                this.zzci = new zzy(iBinder);
                this.state = 2;
                zzt();
            } catch (RemoteException e) {
                zzd(0, e.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceDisconnected(ComponentName componentName) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                LogInstrumentation.v("MessengerIpcClient", "Service disconnected");
            }
            zzd(2, "Service disconnected");
        } catch (Throwable th) {
            throw th;
        }
    }

    final boolean zzd(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            LogInstrumentation.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            try {
                zzz<?> zzzVar = this.zzck.get(i);
                if (zzzVar == null) {
                    StringBuilder sb2 = new StringBuilder(50);
                    sb2.append("Received response for unknown request: ");
                    sb2.append(i);
                    LogInstrumentation.w("MessengerIpcClient", sb2.toString());
                    return true;
                }
                this.zzck.remove(i);
                zzu();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    zzzVar.zzd(new zzaa(4, "Not supported by GmsCore"));
                } else {
                    zzzVar.zzh(data);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final synchronized boolean zze(zzz zzzVar) {
        int i = this.state;
        if (i == 0) {
            this.zzcj.add(zzzVar);
            Preconditions.checkState(this.state == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                LogInstrumentation.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.state = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (ConnectionTracker.getInstance().bindService(this.zzcl.zzl, intent, this, 1)) {
                this.zzcl.zzce.schedule(new Runnable(this) { // from class: com.google.android.gms.iid.zzv
                    private final zzt zzcm;

                    {
                        this.zzcm = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zzcm.zzv();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                zzd(0, "Unable to bind to service");
            }
            return true;
        }
        if (i == 1) {
            this.zzcj.add(zzzVar);
            return true;
        }
        if (i == 2) {
            this.zzcj.add(zzzVar);
            zzt();
            return true;
        }
        if (i != 3 && i != 4) {
            int i2 = this.state;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        return false;
    }

    final synchronized void zzg(int i) {
        zzz<?> zzzVar = this.zzck.get(i);
        if (zzzVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            LogInstrumentation.w("MessengerIpcClient", sb.toString());
            this.zzck.remove(i);
            zzzVar.zzd(new zzaa(3, "Timed out waiting for response"));
            zzu();
        }
    }

    final synchronized void zzu() {
        try {
            if (this.state == 2 && this.zzcj.isEmpty() && this.zzck.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    LogInstrumentation.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.state = 3;
                ConnectionTracker.getInstance().unbindService(this.zzcl.zzl, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void zzv() {
        if (this.state == 1) {
            zzd(1, "Timed out while binding");
        }
    }

    final synchronized void zzd(int i, String str) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String strValueOf = String.valueOf(str);
                LogInstrumentation.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
            }
            int i2 = this.state;
            if (i2 == 0) {
                throw new IllegalStateException();
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return;
                    }
                    int i3 = this.state;
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("Unknown state: ");
                    sb.append(i3);
                    throw new IllegalStateException(sb.toString());
                }
                this.state = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                LogInstrumentation.v("MessengerIpcClient", "Unbinding service");
            }
            this.state = 4;
            ConnectionTracker.getInstance().unbindService(this.zzcl.zzl, this);
            zzaa zzaaVar = new zzaa(i, str);
            Iterator<zzz<?>> it = this.zzcj.iterator();
            while (it.hasNext()) {
                it.next().zzd(zzaaVar);
            }
            this.zzcj.clear();
            for (int i4 = 0; i4 < this.zzck.size(); i4++) {
                this.zzck.valueAt(i4).zzd(zzaaVar);
            }
            this.zzck.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}
