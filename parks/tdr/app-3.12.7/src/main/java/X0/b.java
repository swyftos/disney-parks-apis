package X0;

import J0.InterfaceC0890i;
import M0.C1466a;
import android.net.Uri;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import androidx.media3.exoplayer.source.w;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p042d1.C3274i;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p267u5.AbstractC5173t;
import p267u5.C5179z;

/* JADX INFO: compiled from: BundledExtractorsAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p042d1.u f13014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC3281p f13015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC3282q f13016c;

    public b(p042d1.u uVar) {
        this.f13014a = uVar;
    }

    @Override // androidx.media3.exoplayer.source.w
    public void a() {
        InterfaceC3281p interfaceC3281p = this.f13015b;
        if (interfaceC3281p != null) {
            interfaceC3281p.a();
            this.f13015b = null;
        }
        this.f13016c = null;
    }

    @Override // androidx.media3.exoplayer.source.w
    public void b(long j10, long j11) {
        ((InterfaceC3281p) C1466a.e(this.f13015b)).b(j10, j11);
    }

    @Override // androidx.media3.exoplayer.source.w
    public void c() {
        InterfaceC3281p interfaceC3281p = this.f13015b;
        if (interfaceC3281p == null) {
            return;
        }
        InterfaceC3281p interfaceC3281pE = interfaceC3281p.e();
        if (interfaceC3281pE instanceof p289w1.f) {
            ((p289w1.f) interfaceC3281pE).m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // androidx.media3.exoplayer.source.w
    public void d(InterfaceC0890i interfaceC0890i, Uri uri, Map<String, List<String>> map, long j10, long j11, p042d1.r rVar) throws IOException {
        C3274i c3274i = new C3274i(interfaceC0890i, j10, j11);
        this.f13016c = c3274i;
        if (this.f13015b != null) {
            return;
        }
        InterfaceC3281p[] interfaceC3281pArrC = this.f13014a.c(uri, map);
        AbstractC5173t.a aVarT = AbstractC5173t.t(interfaceC3281pArrC.length);
        if (interfaceC3281pArrC.length == 1) {
            this.f13015b = interfaceC3281pArrC[0];
        } else {
            for (InterfaceC3281p interfaceC3281p : interfaceC3281pArrC) {
                try {
                    if (interfaceC3281p.k(c3274i)) {
                        this.f13015b = interfaceC3281p;
                        C1466a.g(true);
                        c3274i.f();
                        break;
                    } else {
                        aVarT.j(interfaceC3281p.j());
                        boolean z10 = this.f13015b != null || c3274i.getPosition() == j10;
                        C1466a.g(z10);
                        c3274i.f();
                    }
                } catch (EOFException unused) {
                    if (this.f13015b != null || c3274i.getPosition() == j10) {
                    }
                } catch (Throwable th) {
                    C1466a.g(this.f13015b != null || c3274i.getPosition() == j10);
                    c3274i.f();
                    throw th;
                }
                C1466a.g(z10);
                c3274i.f();
            }
            if (this.f13015b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + p254t5.h.g(", ").d(C5179z.i(AbstractC5173t.w(interfaceC3281pArrC), new p254t5.g() { // from class: X0.a
                    @Override // p254t5.g
                    public final Object apply(Object obj) {
                        return ((InterfaceC3281p) obj).e().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) C1466a.e(uri), aVarT.k());
            }
        }
        this.f13015b.c(rVar);
    }

    @Override // androidx.media3.exoplayer.source.w
    public int e(I i10) throws IOException {
        return ((InterfaceC3281p) C1466a.e(this.f13015b)).i((InterfaceC3282q) C1466a.e(this.f13016c), i10);
    }

    @Override // androidx.media3.exoplayer.source.w
    public long f() {
        InterfaceC3282q interfaceC3282q = this.f13016c;
        if (interfaceC3282q != null) {
            return interfaceC3282q.getPosition();
        }
        return -1L;
    }
}
