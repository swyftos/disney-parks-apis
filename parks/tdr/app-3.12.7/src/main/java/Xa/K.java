package Xa;

import p039cb.C2484g;
import p039cb.C2487j;
import p039cb.C2488k;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00132\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"LXa/K;", "LCa/a;", "LCa/f;", "<init>", "()V", "LCa/i;", "context", "", "W0", "(LCa/i;)Z", "", "parallelism", "", "name", "X0", "(ILjava/lang/String;)LXa/K;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lza/G;", "V0", "(LCa/i;Ljava/lang/Runnable;)V", "T", "LCa/e;", "continuation", "G0", "(LCa/e;)LCa/e;", "M0", "(LCa/e;)V", "toString", "()Ljava/lang/String;", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class K extends Ca.a implements Ca.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Xa.K$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LXa/K$a;", "LCa/b;", "LCa/f;", "LXa/K;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion extends Ca.b<Ca.f, K> {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K d(Ca.i.b bVar) {
            if (bVar instanceof K) {
                return (K) bVar;
            }
            return null;
        }

        private Companion() {
            super(Ca.f.INSTANCE, new Ka.l() { // from class: Xa.J
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return K.Companion.d((Ca.i.b) obj);
                }
            });
        }
    }

    public K() {
        super(Ca.f.INSTANCE);
    }

    public static /* synthetic */ K Y0(K k10, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return k10.X0(i10, str);
    }

    @Override // Ca.f
    public final <T> Ca.e<T> G0(Ca.e<? super T> continuation) {
        return new C2484g(this, continuation);
    }

    @Override // Ca.f
    public final void M0(Ca.e<?> continuation) {
        C4448t.d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C2484g) continuation).u();
    }

    public abstract void V0(Ca.i context, Runnable block);

    public boolean W0(Ca.i context) {
        return true;
    }

    public K X0(int parallelism, String name) {
        C2488k.a(parallelism);
        return new C2487j(this, parallelism, name);
    }

    @Override // Ca.a, Ca.i.b, Ca.i
    public <E extends Ca.i.b> E get(Ca.i.c<E> cVar) {
        return (E) Ca.f.a.a(this, cVar);
    }

    @Override // Ca.a, Ca.i
    public Ca.i minusKey(Ca.i.c<?> cVar) {
        return Ca.f.a.b(this, cVar);
    }

    public String toString() {
        return P.a(this) + '@' + P.b(this);
    }
}
