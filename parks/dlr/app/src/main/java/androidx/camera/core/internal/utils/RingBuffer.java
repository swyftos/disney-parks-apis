package androidx.camera.core.internal.utils;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface RingBuffer<T> {

    public interface OnRemoveCallback<T> {
        void onRemove(T t5);
    }

    T dequeue();

    void enqueue(T t5);

    int getMaxCapacity();

    boolean isEmpty();
}
