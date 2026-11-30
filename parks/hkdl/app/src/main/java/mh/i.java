package mh;

import android.graphics.drawable.Drawable;
import jh.l;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface i<R> extends l {
    com.bumptech.glide.request.d getRequest();

    void getSize(h hVar);

    void onLoadCleared(Drawable drawable);

    void onLoadFailed(Drawable drawable);

    void onLoadStarted(Drawable drawable);

    void onResourceReady(R r, nh.b<? super R> bVar);

    void removeCallback(h hVar);

    void setRequest(com.bumptech.glide.request.d dVar);
}
