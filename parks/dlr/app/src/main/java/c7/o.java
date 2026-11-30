package c7;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
public interface o {
    public static final o a = new a();

    class a implements o {
        a() {
        }

        @Override // c7.o
        public long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // c7.o
        public long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // c7.o
        public boolean next() {
            return false;
        }
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    boolean next();
}
