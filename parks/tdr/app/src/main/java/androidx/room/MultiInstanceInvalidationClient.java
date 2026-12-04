package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class MultiInstanceInvalidationClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f12535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f12536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.room.d f12538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final androidx.room.d.c f12539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    IMultiInstanceInvalidationService f12540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Executor f12541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final IMultiInstanceInvalidationCallback f12542h = new IMultiInstanceInvalidationCallback.Stub() { // from class: androidx.room.MultiInstanceInvalidationClient.1

        /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$1$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String[] f12549a;

            a(String[] strArr) {
                this.f12549a = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                MultiInstanceInvalidationClient.this.f12538d.g(this.f12549a);
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationCallback
        public void w0(String[] strArr) {
            MultiInstanceInvalidationClient.this.f12541g.execute(new a(strArr));
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicBoolean f12543i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ServiceConnection f12544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Runnable f12545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Runnable f12546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f12547m;

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MultiInstanceInvalidationClient.this.f12540f = IMultiInstanceInvalidationService.Stub.G(iBinder);
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f12541g.execute(multiInstanceInvalidationClient.f12545k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f12541g.execute(multiInstanceInvalidationClient.f12546l);
            MultiInstanceInvalidationClient.this.f12540f = null;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.f12540f;
                if (iMultiInstanceInvalidationService != null) {
                    multiInstanceInvalidationClient.f12537c = iMultiInstanceInvalidationService.g3(multiInstanceInvalidationClient.f12542h, multiInstanceInvalidationClient.f12536b);
                    MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = MultiInstanceInvalidationClient.this;
                    multiInstanceInvalidationClient2.f12538d.a(multiInstanceInvalidationClient2.f12539e);
                }
            } catch (RemoteException e5) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e5);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f12538d.i(multiInstanceInvalidationClient.f12539e);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f12538d.i(multiInstanceInvalidationClient.f12539e);
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient2.f12540f;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.o4(multiInstanceInvalidationClient2.f12542h, multiInstanceInvalidationClient2.f12537c);
                }
            } catch (RemoteException e5) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e5);
            }
            MultiInstanceInvalidationClient multiInstanceInvalidationClient3 = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient3.f12535a.unbindService(multiInstanceInvalidationClient3.f12544j);
        }
    }

    class e extends androidx.room.d.c {
        e(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.d.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.d.c
        public void b(Set<String> set) {
            if (MultiInstanceInvalidationClient.this.f12543i.get()) {
                return;
            }
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.f12540f;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.e2(multiInstanceInvalidationClient.f12537c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e5) {
                Log.w("ROOM", "Cannot broadcast invalidation", e5);
            }
        }
    }

    MultiInstanceInvalidationClient(Context context, String str, androidx.room.d dVar, Executor executor) {
        a aVar = new a();
        this.f12544j = aVar;
        this.f12545k = new b();
        this.f12546l = new c();
        this.f12547m = new d();
        Context applicationContext = context.getApplicationContext();
        this.f12535a = applicationContext;
        this.f12536b = str;
        this.f12538d = dVar;
        this.f12541g = executor;
        this.f12539e = new e((String[]) dVar.f12580a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), aVar, 1);
    }
}
