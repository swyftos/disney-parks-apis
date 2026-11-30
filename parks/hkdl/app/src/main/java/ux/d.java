package ux;

import android.os.Bundle;
import com.squareup.otto.StickyEventBus;
import ux.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class d<T extends e> implements c<T>, i70.a {
    protected StickyEventBus bus;
    private String stickyListenerId;
    protected T view;

    protected boolean A() {
        return this.view != null;
    }

    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    @Override // ux.c
    public void h() {
    }

    @Override // ux.c
    public void i(Bundle bundle) {
        this.stickyListenerId = bundle.getString("STICKY_LISTENER_ID");
    }

    @Override // ux.c
    public void l(T t) {
        this.view = t;
    }

    @Override // ux.c
    public void onDestroy() {
        this.view = null;
    }

    @Override // ux.c
    public void onPause() {
        this.bus.unregister(this);
    }

    @Override // ux.c
    public void onResume() {
        this.bus.register(this);
    }

    @Override // ux.c
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("STICKY_LISTENER_ID", this.stickyListenerId);
    }

    @Override // ux.c
    public void onStart() {
    }

    @Override // ux.c
    public void onStop() {
    }
}
