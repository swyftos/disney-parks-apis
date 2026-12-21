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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class MultiInstanceInvalidationClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f21887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f21888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final androidx.room.d f21890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final androidx.room.d.c f21891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    IMultiInstanceInvalidationService f21892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Executor f21893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final IMultiInstanceInvalidationCallback f21894h = new IMultiInstanceInvalidationCallback.Stub() { // from class: androidx.room.MultiInstanceInvalidationClient.1

        /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$1$a */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String[] f21901a;

            a(String[] strArr) {
                this.f21901a = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                MultiInstanceInvalidationClient.this.f21890d.g(this.f21901a);
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationCallback
        public void w0(String[] strArr) {
            MultiInstanceInvalidationClient.this.f21893g.execute(new a(strArr));
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final AtomicBoolean f21895i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ServiceConnection f21896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Runnable f21897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Runnable f21898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Runnable f21899m;

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MultiInstanceInvalidationClient.this.f21892f = IMultiInstanceInvalidationService.Stub.G(iBinder);
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f21893g.execute(multiInstanceInvalidationClient.f21897k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f21893g.execute(multiInstanceInvalidationClient.f21898l);
            MultiInstanceInvalidationClient.this.f21892f = null;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.f21892f;
                if (iMultiInstanceInvalidationService != null) {
                    multiInstanceInvalidationClient.f21889c = iMultiInstanceInvalidationService.f3(multiInstanceInvalidationClient.f21894h, multiInstanceInvalidationClient.f21888b);
                    MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = MultiInstanceInvalidationClient.this;
                    multiInstanceInvalidationClient2.f21890d.a(multiInstanceInvalidationClient2.f21891e);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f21890d.i(multiInstanceInvalidationClient.f21891e);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient.f21890d.i(multiInstanceInvalidationClient.f21891e);
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient2.f21892f;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.o4(multiInstanceInvalidationClient2.f21894h, multiInstanceInvalidationClient2.f21889c);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            MultiInstanceInvalidationClient multiInstanceInvalidationClient3 = MultiInstanceInvalidationClient.this;
            multiInstanceInvalidationClient3.f21887a.unbindService(multiInstanceInvalidationClient3.f21896j);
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
            if (MultiInstanceInvalidationClient.this.f21895i.get()) {
                return;
            }
            try {
                MultiInstanceInvalidationClient multiInstanceInvalidationClient = MultiInstanceInvalidationClient.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = multiInstanceInvalidationClient.f21892f;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.e2(multiInstanceInvalidationClient.f21889c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    MultiInstanceInvalidationClient(Context context, String str, androidx.room.d dVar, Executor executor) {
        a aVar = new a();
        this.f21896j = aVar;
        this.f21897k = new b();
        this.f21898l = new c();
        this.f21899m = new d();
        Context applicationContext = context.getApplicationContext();
        this.f21887a = applicationContext;
        this.f21888b = str;
        this.f21890d = dVar;
        this.f21893g = executor;
        this.f21891e = new e((String[]) dVar.f21932a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), aVar, 1);
    }
}
