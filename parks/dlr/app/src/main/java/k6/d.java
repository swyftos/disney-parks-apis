package k6;

import k6.e;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface d<I, O, E extends e> {
    void a(long j);

    I dequeueInputBuffer() throws e;

    O dequeueOutputBuffer() throws e;

    void flush();

    void queueInputBuffer(I i) throws e;

    void release();
}
