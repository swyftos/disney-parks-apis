package com.google.android.exoplayer2.source.chunk;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public final class ChunkHolder {
    public Chunk chunk;
    public boolean endOfStream;

    public void clear() {
        this.chunk = null;
        this.endOfStream = false;
    }
}
