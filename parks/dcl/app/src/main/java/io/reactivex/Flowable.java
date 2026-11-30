package io.reactivex;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Flowable<T> {
    static final int BUFFER_SIZE = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int bufferSize() {
        return BUFFER_SIZE;
    }
}
