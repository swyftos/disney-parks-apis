package go0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class a implements d {
    private final ReentrantReadWriteLock a = new ReentrantReadWriteLock(false);
    private Map<String, C0024a> b = new HashMap();
    private final AtomicInteger c = new AtomicInteger();
    private List<Object> d = new ArrayList();
    private d e;

    /* JADX INFO: renamed from: go0.a$a, reason: collision with other inner class name */
    static class C0024a {
        private final int a;
        private final String b;
        private final int c;
        private final int d;
        private final int e;
        private final List<Integer> f = new ArrayList(1);

        C0024a(int i, String str, int i2, int i3, int i4) {
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }

        synchronized boolean a(int i, String str, int i2, int i3, int i4, int i5) {
            if (this.f.size() >= 256) {
                return false;
            }
            this.f.add(Integer.valueOf(i2));
            return true;
        }
    }

    a() {
    }

    private void e(int i, String str, int i2, int i3, int i4, int i5) {
        int i6;
        String str2;
        int i7;
        int i8;
        int i9;
        C0024a c0024a = this.b.get(str);
        if (c0024a != null) {
            i6 = i;
            str2 = str;
            i7 = i3;
            i8 = i4;
            i9 = i5;
        } else {
            if (this.b.size() >= 256) {
                this.c.incrementAndGet();
                return;
            }
            c0024a = new C0024a(i, str, i3, i4, i5);
            this.b.put(str, c0024a);
            i8 = i4;
            i9 = i5;
            i7 = i3;
            str2 = str;
            i6 = i;
        }
        if (c0024a.a(i6, str2, i2, i7, i8, i9)) {
            return;
        }
        this.c.incrementAndGet();
    }

    private void f(int i, String str, int i2, int i3, int i4, int i5) {
        if (h(i, str, i2, i3, i4, i5)) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.e == null) {
                e(i, str, i2, i3, i4, i5);
                this.a.writeLock().unlock();
                return;
            }
            this.a.readLock().lock();
            this.a.writeLock().unlock();
            try {
                g(i, str, i2, i3, i4, i5);
            } finally {
                this.a.readLock().unlock();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    private void g(int i, String str, int i2, int i3, int i4, int i5) {
        if (i == 1) {
            this.e.c(str, i2 != 0);
            return;
        }
        if (i == 2) {
            this.e.d(str, i2, i3, i4, i5);
            return;
        }
        if (i == 3) {
            this.e.a(str, i2, i3, i4, i5);
        } else {
            if (i == 4) {
                this.e.b(str, i2);
                return;
            }
            throw new UnsupportedOperationException("Unknown histogram type " + i);
        }
    }

    private boolean h(int i, String str, int i2, int i3, int i4, int i5) {
        this.a.readLock().lock();
        try {
            if (this.e != null) {
                g(i, str, i2, i3, i4, i5);
            } else {
                C0024a c0024a = this.b.get(str);
                if (c0024a == null) {
                    return false;
                }
                if (!c0024a.a(i, str, i2, i3, i4, i5)) {
                    this.c.incrementAndGet();
                }
            }
            return true;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Override // go0.d
    public void a(String str, int i, int i2, int i3, int i4) {
        f(3, str, i, i2, i3, i4);
    }

    @Override // go0.d
    public void b(String str, int i) {
        f(4, str, i, 0, 0, 0);
    }

    @Override // go0.d
    public void c(String str, boolean z) {
        f(1, str, z ? 1 : 0, 0, 0, 0);
    }

    @Override // go0.d
    public void d(String str, int i, int i2, int i3, int i4) {
        f(2, str, i, i2, i3, i4);
    }
}
