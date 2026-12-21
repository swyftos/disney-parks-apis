package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f21908a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HashMap<Integer, String> f21909b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final RemoteCallbackList<IMultiInstanceInvalidationCallback> f21910c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IMultiInstanceInvalidationService.Stub f21911d = new IMultiInstanceInvalidationService.Stub() { // from class: androidx.room.MultiInstanceInvalidationService.2
        @Override // androidx.room.IMultiInstanceInvalidationService
        public void e2(int i10, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f21910c) {
                try {
                    String str = MultiInstanceInvalidationService.this.f21909b.get(Integer.valueOf(i10));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f21910c.beginBroadcast();
                    for (int i11 = 0; i11 < iBeginBroadcast; i11++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f21910c.getBroadcastCookie(i11);
                            int iIntValue = num.intValue();
                            String str2 = MultiInstanceInvalidationService.this.f21909b.get(num);
                            if (i10 != iIntValue && str.equals(str2)) {
                                try {
                                    ((IMultiInstanceInvalidationCallback) MultiInstanceInvalidationService.this.f21910c.getBroadcastItem(i11)).w0(strArr);
                                } catch (RemoteException e10) {
                                    Log.w("ROOM", "Error invoking a remote callback", e10);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f21910c.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f21910c.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public int f3(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f21910c) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i10 = multiInstanceInvalidationService.f21908a + 1;
                    multiInstanceInvalidationService.f21908a = i10;
                    if (multiInstanceInvalidationService.f21910c.register(iMultiInstanceInvalidationCallback, Integer.valueOf(i10))) {
                        MultiInstanceInvalidationService.this.f21909b.put(Integer.valueOf(i10), str);
                        return i10;
                    }
                    MultiInstanceInvalidationService.this.f21908a--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public void o4(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i10) {
            synchronized (MultiInstanceInvalidationService.this.f21910c) {
                MultiInstanceInvalidationService.this.f21910c.unregister(iMultiInstanceInvalidationCallback);
                MultiInstanceInvalidationService.this.f21909b.remove(Integer.valueOf(i10));
            }
        }
    };

    class a extends RemoteCallbackList<IMultiInstanceInvalidationCallback> {
        a() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, Object obj) {
            HashMap<Integer, String> map = MultiInstanceInvalidationService.this.f21909b;
            Integer num = (Integer) obj;
            num.intValue();
            map.remove(num);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f21911d;
    }
}
