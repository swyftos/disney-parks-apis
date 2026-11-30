package b7;

import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class i implements c1 {
    private final com.google.common.collect.v0<a> a;
    private long b;

    private static final class a implements c1 {
        private final c1 a;
        private final com.google.common.collect.v0<Integer> b;

        public a(c1 c1Var, List<Integer> list) {
            this.a = c1Var;
            this.b = com.google.common.collect.v0.r(list);
        }

        @Override // b7.c1
        public boolean b(androidx.media3.exoplayer.k1 k1Var) {
            return this.a.b(k1Var);
        }

        public com.google.common.collect.v0<Integer> d() {
            return this.b;
        }

        @Override // b7.c1
        public long getBufferedPositionUs() {
            return this.a.getBufferedPositionUs();
        }

        @Override // b7.c1
        public long getNextLoadPositionUs() {
            return this.a.getNextLoadPositionUs();
        }

        @Override // b7.c1
        public boolean isLoading() {
            return this.a.isLoading();
        }

        @Override // b7.c1
        public void reevaluateBuffer(long j) {
            this.a.reevaluateBuffer(j);
        }
    }

    public i(List<? extends c1> list, List<List<Integer>> list2) {
        com.google.common.collect.v0.a aVarM = com.google.common.collect.v0.m();
        com.google.common.base.s.d(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            aVarM.i(new a(list.get(i), list2.get(i)));
        }
        this.a = aVarM.m();
        this.b = -9223372036854775807L;
    }

    @Override // b7.c1
    public boolean b(androidx.media3.exoplayer.k1 k1Var) {
        boolean zB;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z;
            }
            zB = false;
            for (int i = 0; i < this.a.size(); i++) {
                long nextLoadPositionUs2 = ((a) this.a.get(i)).getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= k1Var.a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zB |= ((a) this.a.get(i)).b(k1Var);
                }
            }
            z |= zB;
        } while (zB);
        return z;
    }

    @Override // b7.c1
    public long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = (a) this.a.get(i);
            long bufferedPositionUs = aVar.getBufferedPositionUs();
            if ((aVar.d().contains(1) || aVar.d().contains(2) || aVar.d().contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.b;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // b7.c1
    public long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            long nextLoadPositionUs = ((a) this.a.get(i)).getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // b7.c1
    public boolean isLoading() {
        for (int i = 0; i < this.a.size(); i++) {
            if (((a) this.a.get(i)).isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // b7.c1
    public void reevaluateBuffer(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            ((a) this.a.get(i)).reevaluateBuffer(j);
        }
    }
}
