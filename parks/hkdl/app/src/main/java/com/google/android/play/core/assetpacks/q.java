package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
class q extends xa0.z {
    final TaskCompletionSource a;
    final /* synthetic */ b0 b;

    q(b0 b0Var, TaskCompletionSource taskCompletionSource) {
        this.b = b0Var;
        this.a = taskCompletionSource;
    }

    public void D(int i, Bundle bundle) {
        this.b.d.u(this.a);
        b0.g.d("onStartDownload(%d)", Integer.valueOf(i));
    }

    @Override // xa0.a0
    public void E(List list) {
        this.b.d.u(this.a);
        b0.g.d("onGetSessionStates", new Object[0]);
    }

    @Override // xa0.a0
    public final void H(Bundle bundle, Bundle bundle2) {
        this.b.d.u(this.a);
        b0.g.d("onNotifySessionFailed(%d)", Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // xa0.a0
    public final void J(Bundle bundle, Bundle bundle2) {
        this.b.d.u(this.a);
        b0.g.d("onRemoveModule()", new Object[0]);
    }

    @Override // xa0.a0
    public void L(Bundle bundle, Bundle bundle2) {
        this.b.d.u(this.a);
        b0.g.d("onRequestDownloadInfo()", new Object[0]);
    }

    @Override // xa0.a0
    public final void c(Bundle bundle) {
        this.b.d.u(this.a);
        b0.g.d("onCancelDownloads()", new Object[0]);
    }

    @Override // xa0.a0
    public void d(Bundle bundle) {
        this.b.d.u(this.a);
        int i = bundle.getInt("error_code");
        b0.g.b("onError(%d)", Integer.valueOf(i));
        this.a.trySetException(new a(i));
    }

    @Override // xa0.a0
    public final void k(int i, Bundle bundle) {
        this.b.d.u(this.a);
        b0.g.d("onGetSession(%d)", Integer.valueOf(i));
    }

    @Override // xa0.a0
    public void n(Bundle bundle, Bundle bundle2) {
        this.b.e.u(this.a);
        b0.g.d("onKeepAlive(%b)", Boolean.valueOf(bundle.getBoolean("keep_alive")));
    }

    @Override // xa0.a0
    public final void p(Bundle bundle, Bundle bundle2) {
        this.b.d.u(this.a);
        b0.g.d("onNotifyChunkTransferred(%s, %s, %d, session=%d)", bundle.getString("module_name"), bundle.getString("slice_id"), Integer.valueOf(bundle.getInt("chunk_number")), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // xa0.a0
    public final void s(Bundle bundle, Bundle bundle2) {
        this.b.d.u(this.a);
        b0.g.d("onNotifyModuleCompleted(%s, sessionId=%d)", bundle.getString("module_name"), Integer.valueOf(bundle.getInt("session_id")));
    }

    @Override // xa0.a0
    public final void v(int i, Bundle bundle) {
        this.b.d.u(this.a);
        b0.g.d("onCancelDownload(%d)", Integer.valueOf(i));
    }

    @Override // xa0.a0
    public void y(Bundle bundle, Bundle bundle2) throws RemoteException {
        this.b.d.u(this.a);
        b0.g.d("onGetChunkFileDescriptor", new Object[0]);
    }
}
