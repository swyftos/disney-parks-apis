package wx;

import ux.d;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public abstract class a<T> extends d<T> {
    private final Object busEventListener;

    @Override // ux.d, ux.c
    public void onPause() {
        this.bus.unregister(this.busEventListener);
        super.onPause();
    }

    @Override // ux.d, ux.c
    public void onResume() {
        super.onResume();
        this.bus.register(this.busEventListener);
    }
}
