package Za;

import kotlinx.coroutines.internal.UndeliveredElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.O;
import p079za.C1965e;
import p079za.G;

/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LZa/p;", "E", "LZa/e;", "", "capacity", "LZa/a;", "onBufferOverflow", "Lkotlin/Function1;", "Lza/G;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILZa/a;LKa/l;)V", "element", "", "isSendOp", "LZa/k;", "h1", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "g1", "b", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "m", "I", "n", "LZa/a;", "r0", "()Z", "isConflatedDropOldest", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class p<E> extends e<E> {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final a onBufferOverflow;

    public p(int i, a aVar, Ka.l<? super E, G> lVar) {
        super(i, lVar);
        this.capacity = i;
        this.onBufferOverflow = aVar;
        if (aVar == a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + O.b(e.class).getSimpleName() + " instead").toString());
        }
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
    }

    static /* synthetic */ <E> Object f1(p<E> pVar, E e, Ca.e<? super G> eVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        Object objH1 = pVar.h1(e, true);
        if (!(objH1 instanceof k.Closed)) {
            return G.a;
        }
        k.e(objH1);
        Ka.l<E, G> lVar = pVar.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionC = p007cb.u.c(lVar, e, null, 2, null)) == null) {
            throw pVar.d0();
        }
        C1965e.a(undeliveredElementExceptionC, pVar.d0());
        throw undeliveredElementExceptionC;
    }

    private final Object g1(E element, boolean isSendOp) {
        Ka.l<E, G> lVar;
        UndeliveredElementException undeliveredElementExceptionC;
        Object objF = super.f(element);
        if (k.i(objF) || k.h(objF)) {
            return objF;
        }
        if (!isSendOp || (lVar = this.onUndeliveredElement) == null || (undeliveredElementExceptionC = p007cb.u.c(lVar, element, null, 2, null)) == null) {
            return k.INSTANCE.c(G.a);
        }
        throw undeliveredElementExceptionC;
    }

    private final Object h1(E element, boolean isSendOp) {
        return this.onBufferOverflow == a.DROP_LATEST ? g1(element, isSendOp) : V0(element);
    }

    @Override // Za.e, Za.v
    public Object b(E e, Ca.e<? super G> eVar) {
        return f1(this, e, eVar);
    }

    @Override // Za.e, Za.v
    public Object f(E element) {
        return h1(element, false);
    }

    @Override // Za.e
    protected boolean r0() {
        return this.onBufferOverflow == a.DROP_OLDEST;
    }
}
