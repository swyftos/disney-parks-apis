package mh;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.LinearLayoutManager;
import ph.l;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class c<T> implements i<T> {
    private final int height;
    private com.bumptech.glide.request.d request;
    private final int width;

    public c() {
        this(LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET);
    }

    @Override // mh.i
    public final com.bumptech.glide.request.d getRequest() {
        return this.request;
    }

    @Override // mh.i
    public final void getSize(h hVar) {
        hVar.e(this.width, this.height);
    }

    @Override // jh.l
    public void onDestroy() {
    }

    @Override // mh.i
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // mh.i
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // jh.l
    public void onStart() {
    }

    @Override // jh.l
    public void onStop() {
    }

    @Override // mh.i
    public final void removeCallback(h hVar) {
    }

    @Override // mh.i
    public final void setRequest(com.bumptech.glide.request.d dVar) {
        this.request = dVar;
    }

    public c(int i, int i2) {
        if (l.u(i, i2)) {
            this.width = i;
            this.height = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
