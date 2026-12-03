package D3;

import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R3.h<b<A>, B> f726a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends R3.h<b<A>, B> {
        a(long j5) {
            super(j5);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // R3.h
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(b<A> bVar, B b5) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f728d = R3.l.g(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f731c;

        private b() {
        }

        static <A> b<A> a(A a5, int i5, int i6) {
            b<A> bVar;
            Queue<b<?>> queue = f728d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a5, i5, i6);
            return bVar;
        }

        private void b(A a5, int i5, int i6) {
            this.f731c = a5;
            this.f730b = i5;
            this.f729a = i6;
        }

        public void c() {
            Queue<b<?>> queue = f728d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f730b == bVar.f730b && this.f729a == bVar.f729a && this.f731c.equals(bVar.f731c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f729a * 31) + this.f730b) * 31) + this.f731c.hashCode();
        }
    }

    public n(long j5) {
        this.f726a = new a(j5);
    }

    public B a(A a5, int i5, int i6) {
        b<A> bVarA = b.a(a5, i5, i6);
        B bG = this.f726a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a5, int i5, int i6, B b5) {
        this.f726a.k(b.a(a5, i5, i6), b5);
    }
}
