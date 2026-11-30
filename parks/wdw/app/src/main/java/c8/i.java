package c8;

import j7.n0;

/* JADX INFO: loaded from: classes13.dex */
interface i extends n0 {

    public static class a extends n0.b implements i {
        public a() {
            super(-9223372036854775807L);
        }

        @Override // c8.i
        public long a() {
            return 0L;
        }

        @Override // c8.i
        public int c() {
            return -2147483647;
        }

        @Override // c8.i
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // c8.i
        public long getTimeUs(long j) {
            return 0L;
        }
    }

    long a();

    int c();

    long getDataEndPosition();

    long getTimeUs(long j);
}
