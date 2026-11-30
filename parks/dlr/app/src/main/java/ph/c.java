package ph;

import android.graphics.drawable.Drawable;
import sh.l;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class c<T> implements j<T> {
    private final int height;
    private com.bumptech.glide.request.e request;
    private final int width;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // ph.j
    public final com.bumptech.glide.request.e getRequest() {
        return this.request;
    }

    @Override // ph.j
    public final void getSize(i iVar) {
        iVar.e(this.width, this.height);
    }

    @Override // mh.m
    public void onDestroy() {
    }

    @Override // ph.j
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // ph.j
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // mh.m
    public void onStart() {
    }

    @Override // mh.m
    public void onStop() {
    }

    @Override // ph.j
    public final void removeCallback(i iVar) {
    }

    @Override // ph.j
    public final void setRequest(com.bumptech.glide.request.e eVar) {
        this.request = eVar;
    }

    public c(int i, int i2) {
        if (l.t(i, i2)) {
            this.width = i;
            this.height = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
