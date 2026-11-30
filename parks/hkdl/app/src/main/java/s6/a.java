package s6;

import java.io.Closeable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface a extends Closeable {
    androidx.media3.exoplayer.offline.c C();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getPosition();

    default boolean moveToNext() {
        return moveToPosition(getPosition() + 1);
    }

    boolean moveToPosition(int i);
}
