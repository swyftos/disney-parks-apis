package androidx.camera.core.processing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class Edge<T> implements x4.b<T> {
    private x4.b<T> mListener;

    @Override // x4.b
    public void accept(T t5) {
        Intrinsics.checkNotNull(this.mListener, "Listener is not set.");
        this.mListener.accept(t5);
    }

    public void setListener(x4.b<T> bVar) {
        this.mListener = bVar;
    }
}
