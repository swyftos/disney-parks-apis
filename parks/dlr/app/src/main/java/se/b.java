package se;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class b extends se.a {
    private int a = 0;
    private final Context b;
    private h90.a c;
    private ServiceConnection d;

    /* JADX INFO: renamed from: se.b$b, reason: collision with other inner class name */
    private final class ServiceConnectionC0091b implements ServiceConnection {
        private final c a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            te.a.a("InstallReferrerClient", "Install Referrer service connected.");
            b.this.c = h90.a.a.B(iBinder);
            b.this.a = 2;
            this.a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            te.a.b("InstallReferrerClient", "Install Referrer service disconnected.");
            b.this.c = null;
            b.this.a = 0;
            this.a.b();
        }

        private ServiceConnectionC0091b(c cVar) {
            if (cVar == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.a = cVar;
        }
    }

    public b(Context context) {
        this.b = context.getApplicationContext();
    }

    private boolean g() {
        try {
            return this.b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Override // se.a
    public void a() {
        this.a = 3;
        if (this.d != null) {
            te.a.a("InstallReferrerClient", "Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override // se.a
    public d b() throws RemoteException {
        if (!h()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.b.getPackageName());
        try {
            return new d(this.c.c(bundle));
        } catch (RemoteException e) {
            te.a.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    @Override // se.a
    public void d(c cVar) {
        ServiceInfo serviceInfo;
        if (h()) {
            te.a.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            cVar.a(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            te.a.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            cVar.a(3);
            return;
        }
        if (i == 3) {
            te.a.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            cVar.a(3);
            return;
        }
        te.a.a("InstallReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            te.a.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            cVar.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !g()) {
            te.a.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.a = 0;
            cVar.a(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        ServiceConnectionC0091b serviceConnectionC0091b = new ServiceConnectionC0091b(cVar);
        this.d = serviceConnectionC0091b;
        try {
            if (this.b.bindService(intent2, serviceConnectionC0091b, 1)) {
                te.a.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            te.a.b("InstallReferrerClient", "Connection to service is blocked.");
            this.a = 0;
            cVar.a(1);
        } catch (SecurityException unused) {
            te.a.b("InstallReferrerClient", "No permission to connect to service.");
            this.a = 0;
            cVar.a(4);
        }
    }

    public boolean h() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }
}
