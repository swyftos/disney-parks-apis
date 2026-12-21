package p194oa;

import F6.b;
import F6.c;
import Ka.a;
import Ka.l;
import W4.AbstractC2002j;
import W4.InterfaceC1997e;
import W4.InterfaceC1998f;
import W4.InterfaceC1999g;
import android.media.Image;
import androidx.camera.core.f;
import androidx.camera.core.n;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: BarcodeAnalyzer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0005*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Loa/h;", "Landroidx/camera/core/f$a;", "LF6/b;", "options", "Lkotlin/Function1;", "", "Lza/G;", "onSuccessListener", "Lkotlin/Function0;", "onFailureListener", "onCompleteListener", "<init>", "(LF6/b;LKa/l;LKa/a;LKa/a;)V", "Landroidx/camera/core/n;", "imageProxy", "b", "(Landroidx/camera/core/n;)V", "a", "LKa/l;", "LKa/a;", "c", "LF6/a;", "d", "LF6/a;", "barcodeScanner", "LG6/a;", "q", "(LG6/a;)Ljava/lang/String;", "barcodeValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l<String, G> onSuccessListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<G> onFailureListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a<G> onCompleteListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private F6.a barcodeScanner;

    /* JADX WARN: Multi-variable type inference failed */
    public h(b options, l<? super String, G> onSuccessListener, a<G> onFailureListener, a<G> onCompleteListener) {
        C4448t.f(options, "options");
        C4448t.f(onSuccessListener, "onSuccessListener");
        C4448t.f(onFailureListener, "onFailureListener");
        C4448t.f(onCompleteListener, "onCompleteListener");
        this.onSuccessListener = onSuccessListener;
        this.onFailureListener = onFailureListener;
        this.onCompleteListener = onCompleteListener;
        F6.a aVarA = c.a(options);
        C4448t.e(aVarA, "getClient(...)");
        this.barcodeScanner = aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(String it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m(h hVar, List list) {
        String strQ;
        C4448t.c(list);
        G6.a aVar = (G6.a) C4423q.n0(list);
        if (aVar != null && (strQ = hVar.q(aVar)) != null) {
            hVar.onSuccessListener.invoke(strQ);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(h hVar, Exception it) {
        C4448t.f(it, "it");
        hVar.onFailureListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(h hVar, n nVar, AbstractC2002j it) {
        C4448t.f(it, "it");
        hVar.onCompleteListener.invoke();
        nVar.close();
    }

    private final String q(G6.a aVar) {
        String strC = aVar.c();
        if (strC == null || strC.length() == 0) {
            return null;
        }
        if (aVar.b() != 512) {
            return aVar.c();
        }
        return "0" + aVar.c();
    }

    @Override // androidx.camera.core.f.a
    public void b(final n imageProxy) {
        C4448t.f(imageProxy, "imageProxy");
        Image imageQ0 = imageProxy.Q0();
        if (imageQ0 == null) {
            return;
        }
        J6.a aVarA = J6.a.a(imageQ0, imageProxy.K0().d());
        C4448t.e(aVarA, "fromMediaImage(...)");
        AbstractC2002j<List<G6.a>> abstractC2002jE0 = this.barcodeScanner.e0(aVarA);
        final l lVar = new l() { // from class: oa.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return h.m(this.f49607a, (List) obj);
            }
        };
        abstractC2002jE0.g(new InterfaceC1999g() { // from class: oa.e
            @Override // W4.InterfaceC1999g
            public final void onSuccess(Object obj) {
                h.n(lVar, obj);
            }
        }).d(new InterfaceC1998f() { // from class: oa.f
            @Override // W4.InterfaceC1998f
            public final void b(Exception exc) {
                h.o(this.f49609a, exc);
            }
        }).b(new InterfaceC1997e() { // from class: oa.g
            @Override // W4.InterfaceC1997e
            public final void a(AbstractC2002j abstractC2002j) {
                h.p(this.f49610a, imageProxy, abstractC2002j);
            }
        });
    }

    public /* synthetic */ h(b bVar, l lVar, a aVar, a aVar2, int i10, C4440k c4440k) {
        this(bVar, (i10 & 2) != 0 ? new l() { // from class: oa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return h.j((String) obj);
            }
        } : lVar, (i10 & 4) != 0 ? new a() { // from class: oa.b
            @Override // Ka.a
            public final Object invoke() {
                return h.k();
            }
        } : aVar, (i10 & 8) != 0 ? new a() { // from class: oa.c
            @Override // Ka.a
            public final Object invoke() {
                return h.l();
            }
        } : aVar2);
    }
}
