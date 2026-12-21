package C3;

import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q3.h<b<A>, B> f945a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends Q3.h<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // Q3.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b<A> bVar, B b10) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f947d = Q3.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f950c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> bVar;
            Queue<b<?>> queue = f947d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a10, i10, i11);
            return bVar;
        }

        private void b(A a10, int i10, int i11) {
            this.f950c = a10;
            this.f949b = i10;
            this.f948a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f947d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f949b == bVar.f949b && this.f948a == bVar.f948a && this.f950c.equals(bVar.f950c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f948a * 31) + this.f949b) * 31) + this.f950c.hashCode();
        }
    }

    public n(long j10) {
        this.f945a = new a(j10);
    }

    public B a(A a10, int i10, int i11) {
        b<A> bVarA = b.a(a10, i10, i11);
        B bG = this.f945a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a10, int i10, int i11, B b10) {
        this.f945a.k(b.a(a10, i10, i11), b10);
    }
}
