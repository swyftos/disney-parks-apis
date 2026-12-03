package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12556a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HashMap<Integer, String> f12557b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final RemoteCallbackList<IMultiInstanceInvalidationCallback> f12558c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IMultiInstanceInvalidationService.Stub f12559d = new IMultiInstanceInvalidationService.Stub() { // from class: androidx.room.MultiInstanceInvalidationService.2
        @Override // androidx.room.IMultiInstanceInvalidationService
        public void e2(int i5, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f12558c) {
                try {
                    String str = MultiInstanceInvalidationService.this.f12557b.get(Integer.valueOf(i5));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f12558c.beginBroadcast();
                    for (int i6 = 0; i6 < iBeginBroadcast; i6++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f12558c.getBroadcastCookie(i6);
                            int iIntValue = num.intValue();
                            String str2 = MultiInstanceInvalidationService.this.f12557b.get(num);
                            if (i5 != iIntValue && str.equals(str2)) {
                                try {
                                    ((IMultiInstanceInvalidationCallback) MultiInstanceInvalidationService.this.f12558c.getBroadcastItem(i6)).w0(strArr);
                                } catch (RemoteException e5) {
                                    Log.w("ROOM", "Error invoking a remote callback", e5);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f12558c.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f12558c.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public int g3(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f12558c) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i5 = multiInstanceInvalidationService.f12556a + 1;
                    multiInstanceInvalidationService.f12556a = i5;
                    if (multiInstanceInvalidationService.f12558c.register(iMultiInstanceInvalidationCallback, Integer.valueOf(i5))) {
                        MultiInstanceInvalidationService.this.f12557b.put(Integer.valueOf(i5), str);
                        return i5;
                    }
                    MultiInstanceInvalidationService.this.f12556a--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public void o4(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i5) {
            synchronized (MultiInstanceInvalidationService.this.f12558c) {
                MultiInstanceInvalidationService.this.f12558c.unregister(iMultiInstanceInvalidationCallback);
                MultiInstanceInvalidationService.this.f12557b.remove(Integer.valueOf(i5));
            }
        }
    };

    class a extends RemoteCallbackList<IMultiInstanceInvalidationCallback> {
        a() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, Object obj) {
            HashMap<Integer, String> map = MultiInstanceInvalidationService.this.f12557b;
            Integer num = (Integer) obj;
            num.intValue();
            map.remove(num);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f12559d;
    }
}
