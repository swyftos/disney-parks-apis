package androidx.camera.core.impl.utils.futures;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface FutureCallback<V> {
    void onFailure(Throwable th);

    void onSuccess(V v6);
}
