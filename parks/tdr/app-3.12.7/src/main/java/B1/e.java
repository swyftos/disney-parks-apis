package B1;

import A1.k;
import A1.l;
import A1.o;
import A1.p;
import M0.C1466a;
import M0.G;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: CeaDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class e implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<b> f525a = new ArrayDeque<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<p> f526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue<b> f527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f531g;

    /* JADX INFO: compiled from: CeaDecoder.java */
    private static final class b extends o implements Comparable<b> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f532k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (n() != bVar.n()) {
                return n() ? 1 : -1;
            }
            long j10 = this.f19320f - bVar.f19320f;
            if (j10 == 0) {
                j10 = this.f532k - bVar.f532k;
                if (j10 == 0) {
                    return 0;
                }
            }
            return j10 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CeaDecoder.java */
    static final class c extends p {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private P0.e.a<c> f533g;

        public c(P0.e.a<c> aVar) {
            this.f533g = aVar;
        }

        @Override // P0.e
        public final void s() {
            this.f533g.a(this);
        }
    }

    public e() {
        for (int i10 = 0; i10 < 10; i10++) {
            this.f525a.add(new b());
        }
        this.f526b = new ArrayDeque<>();
        for (int i11 = 0; i11 < 2; i11++) {
            this.f526b.add(new c(new P0.e.a() { // from class: B1.d
                @Override // P0.e.a
                public final void a(P0.e eVar) {
                    this.f524a.q((e.c) eVar);
                }
            }));
        }
        this.f527c = new PriorityQueue<>();
        this.f531g = -9223372036854775807L;
    }

    private void p(b bVar) {
        bVar.k();
        this.f525a.add(bVar);
    }

    @Override // A1.l
    public void c(long j10) {
        this.f529e = j10;
    }

    @Override // P0.d
    public final void e(long j10) {
        this.f531g = j10;
    }

    @Override // P0.d
    public void flush() {
        this.f530f = 0L;
        this.f529e = 0L;
        while (!this.f527c.isEmpty()) {
            p((b) G.h(this.f527c.poll()));
        }
        b bVar = this.f528d;
        if (bVar != null) {
            p(bVar);
            this.f528d = null;
        }
    }

    protected abstract k h();

    protected abstract void i(o oVar);

    @Override // P0.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public o f() throws SubtitleDecoderException {
        C1466a.g(this.f528d == null);
        if (this.f525a.isEmpty()) {
            return null;
        }
        b bVarPollFirst = this.f525a.pollFirst();
        this.f528d = bVarPollFirst;
        return bVarPollFirst;
    }

    @Override // P0.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p b() throws SubtitleDecoderException {
        if (this.f526b.isEmpty()) {
            return null;
        }
        while (!this.f527c.isEmpty() && ((b) G.h(this.f527c.peek())).f19320f <= this.f529e) {
            b bVar = (b) G.h(this.f527c.poll());
            if (bVar.n()) {
                p pVar = (p) G.h(this.f526b.pollFirst());
                pVar.j(4);
                p(bVar);
                return pVar;
            }
            i(bVar);
            if (n()) {
                k kVarH = h();
                p pVar2 = (p) G.h(this.f526b.pollFirst());
                pVar2.t(bVar.f19320f, kVarH, Long.MAX_VALUE);
                p(bVar);
                return pVar2;
            }
            p(bVar);
        }
        return null;
    }

    protected final p l() {
        return this.f526b.pollFirst();
    }

    protected final long m() {
        return this.f529e;
    }

    protected abstract boolean n();

    @Override // P0.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void d(o oVar) throws SubtitleDecoderException {
        C1466a.a(oVar == this.f528d);
        b bVar = (b) oVar;
        long j10 = this.f531g;
        if (j10 == -9223372036854775807L || bVar.f19320f >= j10) {
            long j11 = this.f530f;
            this.f530f = 1 + j11;
            bVar.f532k = j11;
            this.f527c.add(bVar);
        } else {
            p(bVar);
        }
        this.f528d = null;
    }

    protected void q(p pVar) {
        pVar.k();
        this.f526b.add(pVar);
    }

    @Override // P0.d
    public void a() {
    }
}
