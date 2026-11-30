package com.samsung.android.sdk.sinstallreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.samsung.android.sdk.sinstallreferrer.commons.InstallReferrerCommons;
import com.sec.android.app.samsungapps.lib.IInstallReferrerAgentAPI;
import com.sec.android.app.samsungapps.lib.IInstallReferrerAgentResultCallback;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class a extends InstallReferrerClient {
    private int a = 0;
    private final Context b;
    private IInstallReferrerAgentAPI c;
    private ServiceConnection d;

    private final class b implements ServiceConnection {
        private final InstallReferrerStateListener a;
        private ReferrerDetails b;

        /* JADX INFO: renamed from: com.samsung.android.sdk.sinstallreferrer.api.a$b$a, reason: collision with other inner class name */
        class BinderC0013a extends IInstallReferrerAgentResultCallback.a {
            BinderC0013a() {
            }

            @Override // com.sec.android.app.samsungapps.lib.IInstallReferrerAgentResultCallback
            public void a(Bundle bundle) throws RemoteException {
                b.this.b = new ReferrerDetails(bundle);
                b.this.a.onInstallReferrerSetupFinished(0);
            }
        }

        private b(InstallReferrerStateListener installReferrerStateListener) {
            if (installReferrerStateListener == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.a = installReferrerStateListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ReferrerDetails a() {
            return this.b;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String str;
            InstallReferrerCommons.logVerbose("GSReferrerClient", "Install Referrer service connected.");
            a.this.c = IInstallReferrerAgentAPI.a.a(iBinder);
            a.this.a = 2;
            if (a.this.c == null) {
                str = "Install referrer service initialization fail";
            } else {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("guid", a.this.b.getPackageName());
                    a.this.c.a(bundle, new BinderC0013a());
                    return;
                } catch (RemoteException unused) {
                    str = "RemoteException getting install referrer information";
                }
            }
            InstallReferrerCommons.logWarn("GSReferrerClient", str);
            a.this.a = 0;
            this.a.onInstallReferrerServiceDisconnected();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            InstallReferrerCommons.logWarn("GSReferrerClient", "Install Referrer service disconnected.");
            a.this.c = null;
            a.this.a = 0;
            this.a.onInstallReferrerServiceDisconnected();
        }
    }

    public a(Context context) {
        this.b = context.getApplicationContext();
    }

    private boolean a() {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = this.b.getPackageManager().getApplicationInfo("com.sec.android.app.samsungapps", 128);
            return (applicationInfo == null || (bundle = applicationInfo.metaData) == null || bundle.getInt("com.sec.android.app.samsungapps.InstallReferrerAgent.version") < 1) ? false : true;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.a = 3;
        if (this.d != null) {
            InstallReferrerCommons.logVerbose("GSReferrerClient", "Unbinding from service.");
            this.b.unbindService(this.d);
            this.d = null;
        }
        this.c = null;
    }

    @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() {
        if (isReady()) {
            return ((b) this.d).a();
        }
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient
    public boolean isReady() {
        return (this.a != 2 || this.c == null || this.d == null) ? false : true;
    }

    @Override // com.samsung.android.sdk.sinstallreferrer.api.InstallReferrerClient
    public void startConnection(InstallReferrerStateListener installReferrerStateListener) {
        ServiceInfo serviceInfo;
        if (isReady()) {
            InstallReferrerCommons.logVerbose("GSReferrerClient", "Service connection is valid. No need to re-initialize.");
            installReferrerStateListener.onInstallReferrerSetupFinished(0);
            return;
        }
        int i = this.a;
        if (i == 1) {
            InstallReferrerCommons.logWarn("GSReferrerClient", "Client is already in the process of connecting to the service.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i == 3) {
            InstallReferrerCommons.logWarn("GSReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            installReferrerStateListener.onInstallReferrerSetupFinished(3);
            return;
        }
        InstallReferrerCommons.logVerbose("GSReferrerClient", "Starting install referrer service setup.");
        Intent intent = new Intent("com.sec.android.app.samsungapps.api.InstallReferrerAgent");
        intent.setPackage("com.sec.android.app.samsungapps");
        List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.a = 0;
            InstallReferrerCommons.logVerbose("GSReferrerClient", "Install Referrer service unavailable on device.");
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.sec.android.app.samsungapps".equals(str) || str2 == null || !a()) {
            InstallReferrerCommons.logWarn("GSReferrerClient", "GalaxyStore missing or incompatible.");
            this.a = 0;
            installReferrerStateListener.onInstallReferrerSetupFinished(2);
            return;
        }
        Intent intent2 = new Intent(intent);
        b bVar = new b(installReferrerStateListener);
        this.d = bVar;
        if (this.b.bindService(intent2, bVar, 1)) {
            InstallReferrerCommons.logVerbose("GSReferrerClient", "Service was bonded successfully.");
            return;
        }
        InstallReferrerCommons.logWarn("GSReferrerClient", "Connection to service is blocked.");
        this.a = 0;
        installReferrerStateListener.onInstallReferrerSetupFinished(1);
    }
}
