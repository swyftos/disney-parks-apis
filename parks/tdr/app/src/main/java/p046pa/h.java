package p046pa;

import J6.b;
import J6.c;
import Ka.a;
import Ka.l;
import X4.e;
import X4.g;
import X4.j;
import android.media.Image;
import androidx.camera.core.f;
import androidx.camera.core.n;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: BarcodeAnalyzer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0005*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lpa/h;", "Landroidx/camera/core/f$a;", "LJ6/b;", "options", "Lkotlin/Function1;", "", "Lza/G;", "onSuccessListener", "Lkotlin/Function0;", "onFailureListener", "onCompleteListener", "<init>", "(LJ6/b;LKa/l;LKa/a;LKa/a;)V", "Landroidx/camera/core/n;", "imageProxy", "b", "(Landroidx/camera/core/n;)V", "a", "LKa/l;", "LKa/a;", "c", "LJ6/a;", "d", "LJ6/a;", "barcodeScanner", "LK6/a;", "q", "(LK6/a;)Ljava/lang/String;", "barcodeValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h implements f.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l<String, G> onSuccessListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a<G> onFailureListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a<G> onCompleteListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private J6.a barcodeScanner;

    /* JADX WARN: Multi-variable type inference failed */
    public h(b options, l<? super String, G> onSuccessListener, a<G> onFailureListener, a<G> onCompleteListener) {
        C1346t.f(options, "options");
        C1346t.f(onSuccessListener, "onSuccessListener");
        C1346t.f(onFailureListener, "onFailureListener");
        C1346t.f(onCompleteListener, "onCompleteListener");
        this.onSuccessListener = onSuccessListener;
        this.onFailureListener = onFailureListener;
        this.onCompleteListener = onCompleteListener;
        J6.a aVarA = c.a(options);
        C1346t.e(aVarA, "getClient(...)");
        this.barcodeScanner = aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j(String it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m(h hVar, List list) {
        String strQ;
        C1346t.c(list);
        K6.a aVar = (K6.a) C1321q.n0(list);
        if (aVar != null && (strQ = hVar.q(aVar)) != null) {
            hVar.onSuccessListener.invoke(strQ);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(h hVar, Exception it) {
        C1346t.f(it, "it");
        hVar.onFailureListener.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(h hVar, n nVar, j it) {
        C1346t.f(it, "it");
        hVar.onCompleteListener.invoke();
        nVar.close();
    }

    private final String q(K6.a aVar) {
        String strC = aVar.c();
        if (strC == null || strC.length() == 0) {
            return null;
        }
        if (aVar.b() != 512) {
            return aVar.c();
        }
        return "0" + aVar.c();
    }

    public void b(final n imageProxy) {
        C1346t.f(imageProxy, "imageProxy");
        Image imageQ0 = imageProxy.Q0();
        if (imageQ0 == null) {
            return;
        }
        N6.a aVarA = N6.a.a(imageQ0, imageProxy.J0().d());
        C1346t.e(aVarA, "fromMediaImage(...)");
        j jVarA0 = this.barcodeScanner.A0(aVarA);
        final l lVar = new l() { // from class: pa.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return h.m(this.a, (List) obj);
            }
        };
        jVarA0.g(new g() { // from class: pa.e
            public final void onSuccess(Object obj) {
                h.n(lVar, obj);
            }
        }).d(new X4.f() { // from class: pa.f
            public final void b(Exception exc) {
                h.o(this.a, exc);
            }
        }).b(new e() { // from class: pa.g
            public final void a(j jVar) {
                h.p(this.a, imageProxy, jVar);
            }
        });
    }

    public /* synthetic */ h(b bVar, l lVar, a aVar, a aVar2, int i, C1338k c1338k) {
        this(bVar, (i & 2) != 0 ? new l() { // from class: pa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return h.j((String) obj);
            }
        } : lVar, (i & 4) != 0 ? new a() { // from class: pa.b
            @Override // Ka.a
            public final Object invoke() {
                return h.k();
            }
        } : aVar, (i & 8) != 0 ? new a() { // from class: pa.c
            @Override // Ka.a
            public final Object invoke() {
                return h.l();
            }
        } : aVar2);
    }
}
