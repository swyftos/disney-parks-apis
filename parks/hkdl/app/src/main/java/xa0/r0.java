package xa0;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class r0 implements ServiceConnection {
    final /* synthetic */ s0 a;

    /* synthetic */ r0(s0 s0Var, q0 q0Var) {
        this.a = s0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.b.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        s0 s0Var = this.a;
        s0Var.c().post(new o0(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.b.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        s0 s0Var = this.a;
        s0Var.c().post(new p0(this));
    }
}
