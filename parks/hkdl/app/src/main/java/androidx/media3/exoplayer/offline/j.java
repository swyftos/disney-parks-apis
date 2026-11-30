package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.upstream.o;
import com.baidu.mapapi.UIMsg;
import com.google.common.base.p;
import com.google.common.base.w;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import s6.m;
import s6.q;
import x5.a0;
import x5.r;
import z5.g0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class j<M extends m<M>> implements h {
    public final long a;
    public final long b;
    private final c6.k c;
    private final o.a<M> d;
    private final ArrayList<StreamKey> e;
    private final d6.c.c f;
    private final d6.a g;
    private final d6.h h;
    private final a0 i;
    private final Executor j;
    private final long k;
    private final ArrayList<g0<?, ?>> l;
    private volatile boolean m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public class a extends g0<M, IOException> {
        final /* synthetic */ c6.g h;
        final /* synthetic */ c6.k i;

        a(c6.g gVar, c6.k kVar) {
            this.h = gVar;
            this.i = kVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public M d() throws IOException {
            return (M) o.g(this.h, j.this.d, this.i, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static abstract class b<M extends m<M>> implements k {
        protected final d6.c.c a;
        protected o.a<M> b;
        protected long e;
        protected Executor c = new q();
        protected long d = 20000;
        protected long f = -9223372036854775807L;

        public b(d6.c.c cVar, o.a<M> aVar) {
            this.a = cVar;
            this.b = aVar;
        }

        public b<M> e(long j) {
            this.f = j;
            return this;
        }

        public b<M> f(Executor executor) {
            this.c = executor;
            return this;
        }

        public b<M> g(long j) {
            this.e = j;
            return this;
        }
    }

    private static final class c implements d6.j.a {
        private final h.a a;
        private final long b;
        private final int c;
        private long d;
        private int e;

        public c(h.a aVar, long j, int i, long j2, int i2) {
            this.a = aVar;
            this.b = j;
            this.c = i;
            this.d = j2;
            this.e = i2;
        }

        private float b() {
            long j = this.b;
            if (j != -1 && j != 0) {
                return t0.e1(this.d, j);
            }
            int i = this.c;
            if (i != 0) {
                return t0.e1(this.e, i);
            }
            return -1.0f;
        }

        public void a(long j, long j2, long j3) {
            long j4 = this.d + j3;
            this.d = j4;
            this.a.a(this.b, j4, b());
        }

        public void c() {
            this.e++;
            this.a.a(this.b, this.d, b());
        }
    }

    protected static class d implements Comparable<d> {
        public final long a;
        public final c6.k b;

        public d(long j, c6.k kVar) {
            this.a = j;
            this.b = kVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Long.compare(this.a, dVar.a);
        }
    }

    private static final class e extends g0<Void, IOException> {
        public final d h;
        public final d6.c i;
        private final c j;
        public final byte[] k;
        private final d6.j l;

        public e(d dVar, d6.c cVar, c cVar2, byte[] bArr) {
            this.h = dVar;
            this.i = cVar;
            this.j = cVar2;
            this.k = bArr;
            this.l = new d6.j(cVar, dVar.b, bArr, cVar2);
        }

        protected void c() {
            this.l.b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void d() throws IOException {
            this.l.a();
            c cVar = this.j;
            if (cVar == null) {
                return null;
            }
            cVar.c();
            return null;
        }
    }

    public j(r rVar, o.a<M> aVar, d6.c.c cVar, Executor executor, long j, long j2, long j3) {
        p.s(rVar.b);
        this.c = g(rVar.b.a);
        this.d = aVar;
        this.e = new ArrayList<>(rVar.b.d);
        this.f = cVar;
        this.j = executor;
        this.a = j2;
        this.b = j3;
        this.g = (d6.a) p.s(cVar.e());
        this.h = cVar.f();
        this.i = cVar.g();
        this.l = new ArrayList<>();
        this.k = t0.U0(j);
    }

    public static /* synthetic */ g0 b(j jVar, c6.g gVar, c6.k kVar) {
        jVar.getClass();
        return new a(gVar, kVar);
    }

    private <T> void d(g0<T, ?> g0Var) throws InterruptedException {
        synchronized (this.l) {
            try {
                if (this.m) {
                    throw new InterruptedException();
                }
                this.l.add(g0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean e(c6.k kVar, c6.k kVar2) {
        if (!kVar.a.equals(kVar2.a)) {
            return false;
        }
        long j = kVar.h;
        return j != -1 && kVar.g + j == kVar2.g && Objects.equals(kVar.i, kVar2.i) && kVar.j == kVar2.j && kVar.c == kVar2.c && kVar.e.equals(kVar2.e);
    }

    protected static c6.k g(Uri uri) {
        return new c6.k.b().i(uri).b(1).a();
    }

    private static void j(List<d> list, d6.h hVar, long j) {
        HashMap map = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            d dVar = list.get(i2);
            String strB = hVar.b(dVar.b);
            Integer num = (Integer) map.get(strB);
            d dVar2 = num == null ? null : list.get(num.intValue());
            if (dVar2 == null || dVar.a > dVar2.a + j || !e(dVar2.b, dVar.b)) {
                map.put(strB, Integer.valueOf(i));
                list.set(i, dVar);
                i++;
            } else {
                long j2 = dVar.b.h;
                list.set(((Integer) p.s(num)).intValue(), new d(dVar2.a, dVar2.b.f(0L, j2 != -1 ? dVar2.b.h + j2 : -1L)));
            }
        }
        t0.i1(list, i, list.size());
    }

    private void k(int i) {
        synchronized (this.l) {
            this.l.remove(i);
        }
    }

    private void l(g0<?, ?> g0Var) {
        synchronized (this.l) {
            this.l.remove(g0Var);
        }
    }

    @Override // androidx.media3.exoplayer.offline.h
    public final void a(h.a aVar) throws InterruptedException, IOException {
        d6.c cVarB;
        byte[] bArr;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        a0 a0Var = this.i;
        if (a0Var != null) {
            a0Var.a(-4000);
        }
        try {
            d6.c cVarB2 = this.f.b();
            m mVarH = h(cVarB2, this.c, false);
            if (!this.e.isEmpty()) {
                mVarH = (m) mVarH.a(this.e);
            }
            List<d> listI = i(cVarB2, mVarH, false);
            Collections.sort(listI);
            j(listI, this.h, this.k);
            int size = listI.size();
            int i = 0;
            long j = 0;
            long j2 = 0;
            for (int size2 = listI.size() - 1; size2 >= 0; size2--) {
                c6.k kVar = listI.get(size2).b;
                String strB = this.h.b(kVar);
                long j3 = kVar.h;
                if (j3 == -1) {
                    long jB = d6.m.b(this.g.a(strB));
                    if (jB != -1) {
                        j3 = jB - kVar.g;
                    }
                }
                long j4 = j3;
                long jE = this.g.e(strB, kVar.g, j4);
                j2 += jE;
                if (j4 != -1) {
                    if (j4 == jE) {
                        i++;
                        listI.remove(size2);
                    }
                    if (j != -1) {
                        j += j4;
                    }
                } else {
                    j = -1;
                }
            }
            c cVar = aVar != null ? new c(aVar, j, size, j2, i) : null;
            arrayDeque.addAll(listI);
            while (!this.m && !arrayDeque.isEmpty()) {
                a0 a0Var2 = this.i;
                if (a0Var2 != null) {
                    a0Var2.b(-4000);
                }
                if (arrayDeque2.isEmpty()) {
                    cVarB = this.f.b();
                    bArr = new byte[UIMsg.m_AppUI.MSG_CLOUD_SEARCH_RETURN_RESULT];
                } else {
                    e eVar = (e) arrayDeque2.removeFirst();
                    cVarB = eVar.i;
                    bArr = eVar.k;
                }
                g0 eVar2 = new e((d) arrayDeque.removeFirst(), cVarB, cVar, bArr);
                d(eVar2);
                this.j.execute(eVar2);
                for (int size3 = this.l.size() - 1; size3 >= 0; size3--) {
                    e eVar3 = (e) this.l.get(size3);
                    if (arrayDeque.isEmpty() || eVar3.isDone()) {
                        try {
                            eVar3.get();
                            k(size3);
                            arrayDeque2.addLast(eVar3);
                        } catch (ExecutionException e2) {
                            Throwable th2 = (Throwable) p.s(e2.getCause());
                            if (th2 instanceof a0.a) {
                                arrayDeque.addFirst(eVar3.h);
                                k(size3);
                                arrayDeque2.addLast(eVar3);
                            } else {
                                if (th2 instanceof IOException) {
                                    throw ((IOException) th2);
                                }
                                t0.t1(th2);
                            }
                        }
                    }
                }
                eVar2.b();
            }
            for (int i2 = 0; i2 < this.l.size(); i2++) {
                this.l.get(i2).cancel(true);
            }
            for (int size4 = this.l.size() - 1; size4 >= 0; size4--) {
                this.l.get(size4).a();
                k(size4);
            }
            a0 a0Var3 = this.i;
            if (a0Var3 != null) {
                a0Var3.d(-4000);
            }
        } catch (Throwable th3) {
            for (int i3 = 0; i3 < this.l.size(); i3++) {
                this.l.get(i3).cancel(true);
            }
            for (int size5 = this.l.size() - 1; size5 >= 0; size5--) {
                this.l.get(size5).a();
                k(size5);
            }
            a0 a0Var4 = this.i;
            if (a0Var4 != null) {
                a0Var4.d(-4000);
            }
            throw th3;
        }
    }

    @Override // androidx.media3.exoplayer.offline.h
    public void cancel() {
        synchronized (this.l) {
            try {
                this.m = true;
                for (int i = 0; i < this.l.size(); i++) {
                    this.l.get(i).cancel(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final <T> T f(w<g0<T, ?>> wVar, boolean z) throws InterruptedException, IOException {
        if (z) {
            g0 g0Var = (g0) wVar.get();
            g0Var.run();
            try {
                return (T) g0Var.get();
            } catch (ExecutionException e2) {
                Throwable th2 = (Throwable) p.s(e2.getCause());
                if (th2 instanceof IOException) {
                    throw ((IOException) th2);
                }
                t0.t1(e2);
            }
        }
        while (!this.m) {
            a0 a0Var = this.i;
            if (a0Var != null) {
                a0Var.b(-4000);
            }
            Runnable runnable = (g0) wVar.get();
            d(runnable);
            this.j.execute(runnable);
            try {
                try {
                    T t = (T) runnable.get();
                    runnable.a();
                    l(runnable);
                    return t;
                } catch (ExecutionException e3) {
                    Throwable th3 = (Throwable) p.s(e3.getCause());
                    if (!(th3 instanceof a0.a)) {
                        if (th3 instanceof IOException) {
                            throw ((IOException) th3);
                        }
                        t0.t1(e3);
                    }
                    runnable.a();
                    l(runnable);
                }
            } catch (Throwable th4) {
                runnable.a();
                l(runnable);
                throw th4;
            }
        }
        throw new InterruptedException();
    }

    protected final M h(final c6.g gVar, final c6.k kVar, boolean z) throws InterruptedException, IOException {
        return (M) f(new w() { // from class: s6.p
            public final Object get() {
                return androidx.media3.exoplayer.offline.j.b(this.a, gVar, kVar);
            }
        }, z);
    }

    protected abstract List<d> i(c6.g gVar, M m, boolean z) throws InterruptedException, IOException;

    @Override // androidx.media3.exoplayer.offline.h
    public final void remove() {
        d6.c cVarC = this.f.c();
        try {
            List<d> listI = i(cVarC, h(cVarC, this.c, true), true);
            for (int i = 0; i < listI.size(); i++) {
                this.g.c(this.h.b(listI.get(i).b));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.g.c(this.h.b(this.c));
        }
    }
}
