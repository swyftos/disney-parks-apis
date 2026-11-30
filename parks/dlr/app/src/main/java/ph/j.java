package ph;

import android.graphics.drawable.Drawable;
import mh.m;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface j<R> extends m {
    com.bumptech.glide.request.e getRequest();

    void getSize(i iVar);

    void onLoadCleared(Drawable drawable);

    void onLoadFailed(Drawable drawable);

    void onLoadStarted(Drawable drawable);

    void onResourceReady(R r, qh.b<? super R> bVar);

    void removeCallback(i iVar);

    void setRequest(com.bumptech.glide.request.e eVar);
}
