package xn0;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.RemoteException;
import java.util.Iterator;
import java.util.List;
import org.altbeacon.beacon.Region;
import pn0.c;
import pn0.h;
import sn0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Deprecated
public class b {
    private c a;
    private h b;
    private Context c;
    private List<Region> d;
    private pn0.a f;
    private boolean e = false;
    private boolean g = false;

    /* JADX INFO: renamed from: xn0.b$b, reason: collision with other inner class name */
    private class C0011b implements pn0.a {
        private Intent a;

        private C0011b() {
        }

        @Override // pn0.g
        public void a(ServiceConnection serviceConnection) {
            b.this.c.unbindService(serviceConnection);
            b.this.c.stopService(this.a);
            b.this.g = false;
        }

        @Override // pn0.g
        public void b() {
            e.a("AppStarter", "Activating background region monitoring", new Object[0]);
            b.this.a.g(b.this.b);
            b.this.g = true;
            try {
                for (Region region : b.this.d) {
                    e.a("AppStarter", "Background region monitoring activated for region %s", region);
                    b.this.a.m0(region);
                }
            } catch (RemoteException e) {
                e.c(e, "AppStarter", "Can't set up bootstrap regions", new Object[0]);
            }
        }

        @Override // pn0.g
        public boolean c(Intent intent, ServiceConnection serviceConnection, int i) {
            this.a = intent;
            b.this.c.startService(intent);
            return b.this.c.bindService(intent, serviceConnection, i);
        }

        @Override // pn0.g
        public Context getApplicationContext() {
            return b.this.c;
        }
    }

    public b(xn0.a aVar, List<Region> list) {
        if (aVar.getApplicationContext() == null) {
            throw new NullPointerException("The BootstrapNotifier instance is returning null from its getApplicationContext() method.  Have you implemented this method?");
        }
        Context applicationContext = aVar.getApplicationContext();
        this.c = applicationContext;
        this.d = list;
        this.b = aVar;
        this.a = c.D(applicationContext);
        this.f = new C0011b();
        if (this.a.S()) {
            this.a.d0(true);
        }
        this.a.l(this.f);
        e.a("AppStarter", "Waiting for BeaconService connection", new Object[0]);
    }

    public void f(Region region) {
        if (this.d.contains(region)) {
            return;
        }
        if (this.g) {
            try {
                this.a.m0(region);
            } catch (RemoteException e) {
                e.c(e, "AppStarter", "Can't add bootstrap region", new Object[0]);
            }
        } else {
            e.h("AppStarter", "Adding a region: service not yet Connected", new Object[0]);
        }
        this.d.add(region);
    }

    public void g() {
        if (this.e) {
            return;
        }
        this.e = true;
        try {
            Iterator<Region> it = this.d.iterator();
            while (it.hasNext()) {
                this.a.o0(it.next());
            }
        } catch (RemoteException e) {
            e.c(e, "AppStarter", "Can't stop bootstrap regions", new Object[0]);
        }
        this.a.r0(this.f);
    }

    public void h(Region region) {
        if (this.d.contains(region)) {
            if (this.g) {
                try {
                    this.a.o0(region);
                } catch (RemoteException e) {
                    e.c(e, "AppStarter", "Can't stop bootstrap region", new Object[0]);
                }
            } else {
                e.h("AppStarter", "Removing a region: service not yet Connected", new Object[0]);
            }
            this.d.remove(region);
        }
    }
}
