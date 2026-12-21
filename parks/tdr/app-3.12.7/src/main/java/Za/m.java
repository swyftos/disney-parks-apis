package Za;

import Xa.a1;
import com.disney.id.android.Guest;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p039cb.y;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0000\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0001\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0019\u0010\u0010J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b \u0010!J)\u0010&\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u001c¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r038\u0002X\u0082\u0004¨\u00065"}, d2 = {"LZa/m;", "E", "Lcb/y;", "", "id", "prev", "LZa/e;", "channel", "", "pointers", "<init>", "(JLZa/m;LZa/e;I)V", "index", "", "value", "Lza/G;", "(ILjava/lang/Object;)V", "element", "G", "A", "(I)Ljava/lang/Object;", "D", "w", "(I)V", "B", "F", "from", "to", "", "v", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "update", "x", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "cause", "LCa/i;", "context", "s", "(ILjava/lang/Throwable;LCa/i;)V", "receiver", "C", "(IZ)V", "e", "LZa/e;", "_channel", "y", "()LZa/e;", "r", "()I", "numberOfSlots", "Lkotlinx/atomicfu/AtomicArray;", Guest.DATA, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m<E> extends y<m<E>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final e<E> _channel;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f14309f;

    public m(long j10, m<E> mVar, e<E> eVar, int i10) {
        super(j10, mVar, i10);
        this._channel = eVar;
        this.f14309f = new AtomicReferenceArray(f.f14281b * 2);
    }

    private final void E(int index, Object value) {
        getF14309f().set(index * 2, value);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    private final /* synthetic */ AtomicReferenceArray getF14309f() {
        return this.f14309f;
    }

    public final E A(int index) {
        return (E) getF14309f().get(index * 2);
    }

    public final Object B(int index) {
        return getF14309f().get((index * 2) + 1);
    }

    public final void C(int index, boolean receiver) {
        if (receiver) {
            y().e1((this.id * ((long) f.f14281b)) + ((long) index));
        }
        t();
    }

    public final E D(int index) {
        E eA = A(index);
        w(index);
        return eA;
    }

    public final void F(int index, Object value) {
        getF14309f().set((index * 2) + 1, value);
    }

    public final void G(int index, E element) {
        E(index, element);
    }

    @Override // p039cb.y
    public int r() {
        return f.f14281b;
    }

    @Override // p039cb.y
    public void s(int index, Throwable cause, Ca.i context) {
        Ka.l<E, G> lVar;
        Ka.l<E, G> lVar2;
        int i10 = f.f14281b;
        boolean z10 = index >= i10;
        if (z10) {
            index -= i10;
        }
        E eA = A(index);
        while (true) {
            Object objB = B(index);
            if ((objB instanceof a1) || (objB instanceof WaiterEB)) {
                if (v(index, objB, z10 ? f.f14289j : f.f14290k)) {
                    w(index);
                    C(index, !z10);
                    if (!z10 || (lVar = y().onUndeliveredElement) == null) {
                        return;
                    }
                    p039cb.u.a(lVar, eA, context);
                    return;
                }
            } else {
                if (objB == f.f14289j || objB == f.f14290k) {
                    break;
                }
                if (objB != f.f14286g && objB != f.f14285f) {
                    if (objB == f.f14288i || objB == f.f14283d || objB == f.z()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objB).toString());
                }
            }
        }
        w(index);
        if (!z10 || (lVar2 = y().onUndeliveredElement) == null) {
            return;
        }
        p039cb.u.a(lVar2, eA, context);
    }

    public final boolean v(int index, Object from, Object to) {
        return l.a(getF14309f(), (index * 2) + 1, from, to);
    }

    public final void w(int index) {
        E(index, null);
    }

    public final Object x(int index, Object update) {
        return getF14309f().getAndSet((index * 2) + 1, update);
    }

    public final e<E> y() {
        e<E> eVar = this._channel;
        C4448t.c(eVar);
        return eVar;
    }
}
