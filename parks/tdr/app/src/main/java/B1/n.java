package B1;

import N0.C0574a;
import N0.G;
import N0.InterfaceC0580g;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p023e1.E;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.O;

/* JADX INFO: compiled from: SubtitleExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class n implements InterfaceC1161p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f170a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K0.r f172c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private O f176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f177h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f171b = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f175f = G.f3057f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final N0.v f174e = new N0.v();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b> f173d = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f178i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f179j = G.f3058g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f180k = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SubtitleExtractor.java */
    static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f182b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f181a, bVar.f181a);
        }

        private b(long j5, byte[] bArr) {
            this.f181a = j5;
            this.f182b = bArr;
        }
    }

    public n(r rVar, K0.r rVar2) {
        this.f170a = rVar;
        this.f172c = rVar2.a().o0("application/x-media3-cues").O(rVar2.f1908n).S(rVar.g()).K();
    }

    public static /* synthetic */ void d(n nVar, e eVar) {
        nVar.getClass();
        b bVar = new b(eVar.f161b, nVar.f171b.a(eVar.f160a, eVar.f162c));
        nVar.f173d.add(bVar);
        long j5 = nVar.f180k;
        if (j5 == -9223372036854775807L || eVar.f161b >= j5) {
            nVar.m(bVar);
        }
    }

    private void g() throws IOException {
        try {
            long j5 = this.f180k;
            this.f170a.d(this.f175f, j5 != -9223372036854775807L ? r.b.c(j5) : r.b.b(), new InterfaceC0580g() { // from class: B1.m
                @Override // N0.InterfaceC0580g
                public final void accept(Object obj) {
                    n.d(this.f169a, (e) obj);
                }
            });
            Collections.sort(this.f173d);
            this.f179j = new long[this.f173d.size()];
            for (int i5 = 0; i5 < this.f173d.size(); i5++) {
                this.f179j[i5] = this.f173d.get(i5).f181a;
            }
            this.f175f = G.f3057f;
        } catch (RuntimeException e5) {
            throw ParserException.a("SubtitleParser failed.", e5);
        }
    }

    private boolean i(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr = this.f175f;
        if (bArr.length == this.f177h) {
            this.f175f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f175f;
        int i5 = this.f177h;
        int iC = interfaceC1162q.c(bArr2, i5, bArr2.length - i5);
        if (iC != -1) {
            this.f177h += iC;
        }
        long jB = interfaceC1162q.b();
        return (jB != -1 && ((long) this.f177h) == jB) || iC == -1;
    }

    private boolean j(InterfaceC1162q interfaceC1162q) throws IOException {
        return interfaceC1162q.a((interfaceC1162q.b() > (-1L) ? 1 : (interfaceC1162q.b() == (-1L) ? 0 : -1)) != 0 ? y5.f.d(interfaceC1162q.b()) : 1024) == -1;
    }

    private void l() {
        long j5 = this.f180k;
        for (int iG = j5 == -9223372036854775807L ? 0 : G.g(this.f179j, j5, true, true); iG < this.f173d.size(); iG++) {
            m(this.f173d.get(iG));
        }
    }

    private void m(b bVar) {
        C0574a.i(this.f176g);
        int length = bVar.f182b.length;
        this.f174e.R(bVar.f182b);
        this.f176g.e(this.f174e, length);
        this.f176g.b(bVar.f181a, 1, length, 0, null);
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
        if (this.f178i == 5) {
            return;
        }
        this.f170a.c();
        this.f178i = 5;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        int i5 = this.f178i;
        C0574a.g((i5 == 0 || i5 == 5) ? false : true);
        this.f180k = j6;
        if (this.f178i == 2) {
            this.f178i = 1;
        }
        if (this.f178i == 4) {
            this.f178i = 3;
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return true;
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        int i6 = this.f178i;
        C0574a.g((i6 == 0 || i6 == 5) ? false : true);
        if (this.f178i == 1) {
            int iD = interfaceC1162q.b() != -1 ? y5.f.d(interfaceC1162q.b()) : 1024;
            if (iD > this.f175f.length) {
                this.f175f = new byte[iD];
            }
            this.f177h = 0;
            this.f178i = 2;
        }
        if (this.f178i == 2 && i(interfaceC1162q)) {
            g();
            this.f178i = 4;
        }
        if (this.f178i == 3 && j(interfaceC1162q)) {
            l();
            this.f178i = 4;
        }
        return this.f178i == 4 ? -1 : 0;
    }

    @Override // p023e1.InterfaceC1161p
    public void h(p023e1.r rVar) {
        C0574a.g(this.f178i == 0);
        O oS = rVar.s(0, 3);
        this.f176g = oS;
        oS.a(this.f172c);
        rVar.n();
        rVar.q(new E(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f178i = 1;
    }
}
