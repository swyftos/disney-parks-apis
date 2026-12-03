package Y0;

import K0.InterfaceC0402i;
import N0.C0574a;
import android.net.Uri;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import androidx.media3.exoplayer.source.w;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p023e1.C1154i;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import v5.z;

/* JADX INFO: compiled from: BundledExtractorsAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p023e1.u f5257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC1161p f5258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC1162q f5259c;

    public b(p023e1.u uVar) {
        this.f5257a = uVar;
    }

    @Override // androidx.media3.exoplayer.source.w
    public void a() {
        InterfaceC1161p interfaceC1161p = this.f5258b;
        if (interfaceC1161p != null) {
            interfaceC1161p.a();
            this.f5258b = null;
        }
        this.f5259c = null;
    }

    @Override // androidx.media3.exoplayer.source.w
    public void b(long j5, long j6) {
        ((InterfaceC1161p) C0574a.e(this.f5258b)).b(j5, j6);
    }

    @Override // androidx.media3.exoplayer.source.w
    public void c() {
        InterfaceC1161p interfaceC1161p = this.f5258b;
        if (interfaceC1161p == null) {
            return;
        }
        InterfaceC1161p interfaceC1161pF = interfaceC1161p.f();
        if (interfaceC1161pF instanceof p114x1.f) {
            ((p114x1.f) interfaceC1161pF).m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // androidx.media3.exoplayer.source.w
    public void d(InterfaceC0402i interfaceC0402i, Uri uri, Map<String, List<String>> map, long j5, long j6, p023e1.r rVar) throws IOException {
        C1154i c1154i = new C1154i(interfaceC0402i, j5, j6);
        this.f5259c = c1154i;
        if (this.f5258b != null) {
            return;
        }
        InterfaceC1161p[] interfaceC1161pArrC = this.f5257a.c(uri, map);
        v5.t.a aVarT = v5.t.t(interfaceC1161pArrC.length);
        if (interfaceC1161pArrC.length == 1) {
            this.f5258b = interfaceC1161pArrC[0];
        } else {
            for (InterfaceC1161p interfaceC1161p : interfaceC1161pArrC) {
                try {
                    if (interfaceC1161p.c(c1154i)) {
                        this.f5258b = interfaceC1161p;
                        C0574a.g(true);
                        c1154i.g();
                        break;
                    } else {
                        aVarT.j(interfaceC1161p.k());
                        boolean z4 = this.f5258b != null || c1154i.getPosition() == j5;
                        C0574a.g(z4);
                        c1154i.g();
                    }
                } catch (EOFException unused) {
                    if (this.f5258b != null || c1154i.getPosition() == j5) {
                    }
                } catch (Throwable th) {
                    C0574a.g(this.f5258b != null || c1154i.getPosition() == j5);
                    c1154i.g();
                    throw th;
                }
                C0574a.g(z4);
                c1154i.g();
            }
            if (this.f5258b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + u5.h.g(", ").d(z.i(v5.t.w(interfaceC1161pArrC), new u5.g() { // from class: Y0.a
                    public final Object apply(Object obj) {
                        return ((InterfaceC1161p) obj).f().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) C0574a.e(uri), aVarT.k());
            }
        }
        this.f5258b.h(rVar);
    }

    @Override // androidx.media3.exoplayer.source.w
    public int e(I i5) throws IOException {
        return ((InterfaceC1161p) C0574a.e(this.f5258b)).e((InterfaceC1162q) C0574a.e(this.f5259c), i5);
    }

    @Override // androidx.media3.exoplayer.source.w
    public long f() {
        InterfaceC1162q interfaceC1162q = this.f5259c;
        if (interfaceC1162q != null) {
            return interfaceC1162q.getPosition();
        }
        return -1L;
    }
}
