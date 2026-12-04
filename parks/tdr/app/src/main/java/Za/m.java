package Za;

import Xa.Y0;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.y;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0001\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r038\u0002X\u0082\u0004¨\u00065"}, d2 = {"LZa/m;", "E", "Lcb/y;", "", "id", "prev", "LZa/e;", "channel", "", "pointers", "<init>", "(JLZa/m;LZa/e;I)V", "index", "", "value", "Lza/G;", "(ILjava/lang/Object;)V", "element", "G", "A", "(I)Ljava/lang/Object;", "D", "w", "(I)V", "B", "F", "from", "to", "", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "LCa/i;", "context", "s", "(ILjava/lang/Throwable;LCa/i;)V", "receiver", "C", "(IZ)V", "e", "LZa/e;", "_channel", "y", "()LZa/e;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", "data", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class m<E> extends y<m<E>> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final e<E> _channel;
    private final /* synthetic */ AtomicReferenceArray f;

    public m(long j, m<E> mVar, e<E> eVar, int i) {
        super(j, mVar, i);
        this._channel = eVar;
        this.f = new AtomicReferenceArray(f.b * 2);
    }

    private final void E(int index, Object value) {
        getF().set(index * 2, value);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    private final /* synthetic */ AtomicReferenceArray getF() {
        return this.f;
    }

    public final E A(int index) {
        return (E) getF().get(index * 2);
    }

    public final Object B(int index) {
        return getF().get((index * 2) + 1);
    }

    public final void C(int index, boolean receiver) {
        if (receiver) {
            y().e1((this.id * ((long) f.b)) + ((long) index));
        }
        t();
    }

    public final E D(int index) {
        E eA = A(index);
        w(index);
        return eA;
    }

    public final void F(int index, Object value) {
        getF().set((index * 2) + 1, value);
    }

    public final void G(int index, E element) {
        E(index, element);
    }

    @Override // p007cb.y
    public int r() {
        return f.b;
    }

    @Override // p007cb.y
    public void s(int index, Throwable cause, Ca.i context) {
        Ka.l<E, G> lVar;
        Ka.l<E, G> lVar2;
        int i = f.b;
        boolean z = index >= i;
        if (z) {
            index -= i;
        }
        E eA = A(index);
        while (true) {
            Object objB = B(index);
            if ((objB instanceof Y0) || (objB instanceof WaiterEB)) {
                if (v(index, objB, z ? f.j : f.k)) {
                    w(index);
                    C(index, !z);
                    if (!z || (lVar = y().onUndeliveredElement) == null) {
                        return;
                    }
                    p007cb.u.a(lVar, eA, context);
                    return;
                }
            } else {
                if (objB == f.j || objB == f.k) {
                    break;
                }
                if (objB != f.g && objB != f.f) {
                    if (objB == f.i || objB == f.d || objB == f.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objB).toString());
                }
            }
        }
        w(index);
        if (!z || (lVar2 = y().onUndeliveredElement) == null) {
            return;
        }
        p007cb.u.a(lVar2, eA, context);
    }

    public final boolean v(int index, Object from, Object to) {
        return l.a(getF(), (index * 2) + 1, from, to);
    }

    public final void w(int index) {
        E(index, null);
    }

    public final Object x(int index, Object update) {
        return getF().getAndSet((index * 2) + 1, update);
    }

    public final e<E> y() {
        e<E> eVar = this._channel;
        C1346t.c(eVar);
        return eVar;
    }
}
