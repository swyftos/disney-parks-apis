package androidx.media3.exoplayer.rtsp;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class g {
    private final TreeSet<a> a = new TreeSet<>(new Comparator() { // from class: androidx.media3.exoplayer.rtsp.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g.c(((g.a) obj).a.g, ((g.a) obj2).a.g);
        }
    });
    private int b;
    private int c;
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {
        public final t6.a a;
        public final long b;

        public a(t6.a aVar, long j) {
            this.a = aVar;
            this.b = j;
        }
    }

    public g() {
        f();
    }

    private synchronized void b(a aVar) {
        this.b = aVar.a.g;
        this.a.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        int iMin;
        int i3 = i - i2;
        if (Math.abs(i3) <= 1000 || (iMin = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) {
            return i3;
        }
        return i < i2 ? iMin : -iMin;
    }

    public synchronized boolean d(t6.a aVar, long j) {
        if (this.a.size() >= 5000) {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
        int i = aVar.g;
        if (!this.d) {
            f();
            this.c = t6.a.c(i);
            this.d = true;
            b(new a(aVar, j));
            return true;
        }
        if (Math.abs(c(i, t6.a.b(this.b))) < 1000) {
            if (c(i, this.c) <= 0) {
                return false;
            }
            b(new a(aVar, j));
            return true;
        }
        this.c = t6.a.c(i);
        this.a.clear();
        b(new a(aVar, j));
        return true;
    }

    public synchronized t6.a e(long j) {
        if (this.a.isEmpty()) {
            return null;
        }
        a aVarFirst = this.a.first();
        int i = aVarFirst.a.g;
        if (i != t6.a.b(this.c) && j < aVarFirst.b) {
            return null;
        }
        this.a.pollFirst();
        this.c = i;
        return aVarFirst.a;
    }

    public synchronized void f() {
        this.a.clear();
        this.d = false;
        this.c = -1;
        this.b = -1;
    }
}
