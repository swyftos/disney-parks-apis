package p124z1;

import N0.C0574a;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.O;
import p023e1.r;
import p023e1.u;

/* JADX INFO: compiled from: OggExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements InterfaceC1161p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f21815d = new u() { // from class: z1.c
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return d.d();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f21816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f21817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21818c;

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new d()};
    }

    private static v g(v vVar) {
        vVar.U(0);
        return vVar;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    private boolean i(InterfaceC1162q interfaceC1162q) throws IOException {
        f fVar = new f();
        if (fVar.a(interfaceC1162q, true) && (fVar.f21825b & 2) == 2) {
            int iMin = Math.min(fVar.f21832i, 8);
            v vVar = new v(iMin);
            interfaceC1162q.o(vVar.e(), 0, iMin);
            if (b.p(g(vVar))) {
                this.f21817b = new b();
            } else if (j.r(g(vVar))) {
                this.f21817b = new j();
            } else if (h.o(g(vVar))) {
                this.f21817b = new h();
            }
            return true;
        }
        return false;
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        i iVar = this.f21817b;
        if (iVar != null) {
            iVar.m(j5, j6);
        }
    }

    @Override // p023e1.InterfaceC1161p
    public boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        try {
            return i(interfaceC1162q);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p023e1.InterfaceC1161p
    public int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        C0574a.i(this.f21816a);
        if (this.f21817b == null) {
            if (!i(interfaceC1162q)) {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
            interfaceC1162q.g();
        }
        if (!this.f21818c) {
            O oS = this.f21816a.s(0, 1);
            this.f21816a.n();
            this.f21817b.d(this.f21816a, oS);
            this.f21818c = true;
        }
        return this.f21817b.g(interfaceC1162q, i5);
    }

    @Override // p023e1.InterfaceC1161p
    public void h(r rVar) {
        this.f21816a = rVar;
    }

    @Override // p023e1.InterfaceC1161p
    public void a() {
    }
}
