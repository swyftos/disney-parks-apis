package cb0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class s implements ServiceConnection {
    final /* synthetic */ t a;

    /* synthetic */ s(t tVar, r rVar) {
        this.a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        t tVar = this.a;
        tVar.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        t tVar = this.a;
        tVar.c().post(new q(this));
    }
}
