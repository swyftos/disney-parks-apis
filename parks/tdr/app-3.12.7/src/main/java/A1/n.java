package A1;

import M0.C1466a;
import M0.G;
import M0.InterfaceC1472g;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p042d1.E;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.O;

/* JADX INFO: compiled from: SubtitleExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class n implements InterfaceC3281p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f64a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J0.r f66c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f70g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f71h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f65b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f69f = G.f7404f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M0.v f68e = new M0.v();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f67d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f73j = G.f7405g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f74k = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SubtitleExtractor.java */
    static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f75a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f76b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f75a, bVar.f75a);
        }

        private b(long j10, byte[] bArr) {
            this.f75a = j10;
            this.f76b = bArr;
        }
    }

    public n(r rVar, J0.r rVar2) {
        this.f64a = rVar;
        this.f66c = rVar2.a().o0("application/x-media3-cues").O(rVar2.f3463n).S(rVar.f()).K();
    }

    public static /* synthetic */ void d(n nVar, e eVar) {
        nVar.getClass();
        b bVar = new b(eVar.f55b, nVar.f65b.a(eVar.f54a, eVar.f56c));
        nVar.f67d.add(bVar);
        long j10 = nVar.f74k;
        if (j10 == -9223372036854775807L || eVar.f55b >= j10) {
            nVar.m(bVar);
        }
    }

    private void f() throws IOException {
        try {
            long j10 = this.f74k;
            this.f64a.c(this.f69f, j10 != -9223372036854775807L ? r.b.c(j10) : r.b.b(), new InterfaceC1472g() { // from class: A1.m
                @Override // M0.InterfaceC1472g
                public final void accept(Object obj) {
                    n.d(this.f63a, (e) obj);
                }
            });
            Collections.sort(this.f67d);
            this.f73j = new long[this.f67d.size()];
            for (int i10 = 0; i10 < this.f67d.size(); i10++) {
                this.f73j[i10] = this.f67d.get(i10).f75a;
            }
            this.f69f = G.f7404f;
        } catch (RuntimeException e10) {
            throw ParserException.a("SubtitleParser failed.", e10);
        }
    }

    private boolean g(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr = this.f69f;
        if (bArr.length == this.f71h) {
            this.f69f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f69f;
        int i10 = this.f71h;
        int iC = interfaceC3282q.c(bArr2, i10, bArr2.length - i10);
        if (iC != -1) {
            this.f71h += iC;
        }
        long jB = interfaceC3282q.b();
        return (jB != -1 && ((long) this.f71h) == jB) || iC == -1;
    }

    private boolean h(InterfaceC3282q interfaceC3282q) throws IOException {
        return interfaceC3282q.a((interfaceC3282q.b() > (-1L) ? 1 : (interfaceC3282q.b() == (-1L) ? 0 : -1)) != 0 ? p306x5.f.d(interfaceC3282q.b()) : 1024) == -1;
    }

    private void l() {
        long j10 = this.f74k;
        for (int iG = j10 == -9223372036854775807L ? 0 : G.g(this.f73j, j10, true, true); iG < this.f67d.size(); iG++) {
            m(this.f67d.get(iG));
        }
    }

    private void m(b bVar) {
        C1466a.i(this.f70g);
        int length = bVar.f76b.length;
        this.f68e.R(bVar.f76b);
        this.f70g.d(this.f68e, length);
        this.f70g.c(bVar.f75a, 1, length, 0, null);
    }

    @Override // p042d1.InterfaceC3281p
    public void a() {
        if (this.f72i == 5) {
            return;
        }
        this.f64a.b();
        this.f72i = 5;
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        int i10 = this.f72i;
        C1466a.g((i10 == 0 || i10 == 5) ? false : true);
        this.f74k = j11;
        if (this.f72i == 2) {
            this.f72i = 1;
        }
        if (this.f72i == 4) {
            this.f72i = 3;
        }
    }

    @Override // p042d1.InterfaceC3281p
    public void c(p042d1.r rVar) {
        C1466a.g(this.f72i == 0);
        O oS = rVar.s(0, 3);
        this.f70g = oS;
        oS.f(this.f66c);
        rVar.n();
        rVar.k(new E(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f72i = 1;
    }

    @Override // p042d1.InterfaceC3281p
    public int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        int i11 = this.f72i;
        C1466a.g((i11 == 0 || i11 == 5) ? false : true);
        if (this.f72i == 1) {
            int iD = interfaceC3282q.b() != -1 ? p306x5.f.d(interfaceC3282q.b()) : 1024;
            if (iD > this.f69f.length) {
                this.f69f = new byte[iD];
            }
            this.f71h = 0;
            this.f72i = 2;
        }
        if (this.f72i == 2 && g(interfaceC3282q)) {
            f();
            this.f72i = 4;
        }
        if (this.f72i == 3 && h(interfaceC3282q)) {
            l();
            this.f72i = 4;
        }
        return this.f72i == 4 ? -1 : 0;
    }

    @Override // p042d1.InterfaceC3281p
    public boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return true;
    }
}
