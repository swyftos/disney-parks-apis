package C1;

import B1.k;
import B1.l;
import B1.o;
import B1.p;
import N0.C0574a;
import N0.G;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f365a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<p> f366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f371g;

    /* JADX INFO: compiled from: CeaDecoder.java */
    private static final class b extends o implements Comparable<b> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f372k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (n() != bVar.n()) {
                return n() ? 1 : -1;
            }
            long j5 = this.f9968f - bVar.f9968f;
            if (j5 == 0) {
                j5 = this.f372k - bVar.f372k;
                if (j5 == 0) {
                    return 0;
                }
            }
            return j5 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CeaDecoder.java */
    static final class c extends p {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Q0.e.a<c> f373g;

        public c(Q0.e.a<c> aVar) {
            this.f373g = aVar;
        }

        @Override // Q0.e
        public final void s() {
            this.f373g.a(this);
        }
    }

    public e() {
        for (int i5 = 0; i5 < 10; i5++) {
            this.f365a.add(new b());
        }
        this.f366b = new ArrayDeque<>();
        for (int i6 = 0; i6 < 2; i6++) {
            this.f366b.add(new c(new Q0.e.a() { // from class: C1.d
                @Override // Q0.e.a
                public final void a(Q0.e eVar) {
                    this.f364a.q((e.c) eVar);
                }
            }));
        }
        this.f367c = new PriorityQueue<>();
        this.f371g = -9223372036854775807L;
    }

    private void p(b bVar) {
        bVar.k();
        this.f365a.add(bVar);
    }

    @Override // B1.l
    public void c(long j5) {
        this.f369e = j5;
    }

    @Override // Q0.d
    public final void e(long j5) {
        this.f371g = j5;
    }

    @Override // Q0.d
    public void flush() {
        this.f370f = 0L;
        this.f369e = 0L;
        while (!this.f367c.isEmpty()) {
            p((b) G.h(this.f367c.poll()));
        }
        b bVar = this.f368d;
        if (bVar != null) {
            p(bVar);
            this.f368d = null;
        }
    }

    protected abstract k h();

    protected abstract void i(o oVar);

    @Override // Q0.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public o f() throws SubtitleDecoderException {
        C0574a.g(this.f368d == null);
        if (this.f365a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f365a.pollFirst();
        this.f368d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // Q0.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p b() throws SubtitleDecoderException {
        if (this.f366b.isEmpty()) {
            return null;
        }
        while (!this.f367c.isEmpty() && ((b) G.h(this.f367c.peek())).f9968f <= this.f369e) {
            b bVar = (b) G.h(this.f367c.poll());
            if (bVar.n()) {
                p pVar = (p) G.h(this.f366b.pollFirst());
                pVar.j(4);
                p(bVar);
                return pVar;
            }
            i(bVar);
            if (n()) {
                k kVarH = h();
                p pVar2 = (p) G.h(this.f366b.pollFirst());
                pVar2.t(bVar.f9968f, kVarH, Long.MAX_VALUE);
                p(bVar);
                return pVar2;
            }
            p(bVar);
        }
        return null;
    }

    protected final p l() {
        return this.f366b.pollFirst();
    }

    protected final long m() {
        return this.f369e;
    }

    protected abstract boolean n();

    @Override // Q0.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void d(o oVar) throws SubtitleDecoderException {
        C0574a.a(oVar == this.f368d);
        b bVar = (b) oVar;
        long j5 = this.f371g;
        if (j5 == -9223372036854775807L || bVar.f9968f >= j5) {
            long j6 = this.f370f;
            this.f370f = 1 + j6;
            bVar.f372k = j6;
            this.f367c.add(bVar);
        } else {
            p(bVar);
        }
        this.f368d = null;
    }

    protected void q(p pVar) {
        pVar.k();
        this.f366b.add(pVar);
    }

    @Override // Q0.d
    public void a() {
    }
}
