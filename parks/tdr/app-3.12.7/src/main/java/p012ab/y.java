package p012ab;

import Ca.e;
import Ca.i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p026bb.j;
import p026bb.l;
import p039cb.B;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.d;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030!2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J-\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u0010\tR\u0011\u00103\u001a\b\u0012\u0004\u0012\u00020\u0005028\u0002X\u0082\u0004¨\u00064"}, d2 = {"Lab/y;", "T", "Lbb/a;", "Lab/A;", "Lab/p;", "", "Lbb/j;", "initialState", "<init>", "(Ljava/lang/Object;)V", "expectedState", "newState", "", "o", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "expect", "update", "c", "value", "a", "(Ljava/lang/Object;)Z", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "Lab/e;", "collector", "", "collect", "(Lab/e;LCa/e;)Ljava/lang/Object;", "l", "()Lab/A;", "", "size", "", "m", "(I)[Lab/A;", "LCa/i;", "context", "capacity", "LZa/a;", "onBufferOverflow", "Lab/d;", "b", "(LCa/i;ILZa/a;)Lab/d;", "d", "I", "sequence", "getValue", "()Ljava/lang/Object;", "setValue", "Lkotlinx/atomicfu/AtomicRef;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y<T> extends p026bb.a<A> implements p<T>, d, j<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14937e = AtomicReferenceFieldUpdater.newUpdater(y.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int sequence;

    /* JADX INFO: compiled from: StateFlow.kt */
    @f(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, 401, 406}, m = "collect")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f14939j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f14940k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f14941l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f14942m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f14943n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f14944o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ y<T> f14945p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f14946q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(y<T> yVar, e<? super a> eVar) {
            super(eVar);
            this.f14945p = yVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f14944o = obj;
            this.f14946q |= Integer.MIN_VALUE;
            return this.f14945p.collect(null, this);
        }
    }

    public y(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean o(Object expectedState, Object newState) {
        int i10;
        A[] aArrK;
        synchronized (this) {
            Object obj = f14937e.get(this);
            if (expectedState != null && !C4448t.a(obj, expectedState)) {
                return false;
            }
            if (C4448t.a(obj, newState)) {
                return true;
            }
            f14937e.set(this, newState);
            int i11 = this.sequence;
            if ((i11 & 1) != 0) {
                this.sequence = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.sequence = i12;
            A[] aArrK2 = k();
            G g10 = G.f62060a;
            while (true) {
                A[] aArr = aArrK2;
                if (aArr != null) {
                    for (A a10 : aArr) {
                        if (a10 != null) {
                            a10.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.sequence;
                    if (i10 == i12) {
                        this.sequence = i12 + 1;
                        return true;
                    }
                    aArrK = k();
                    G g11 = G.f62060a;
                }
                aArrK2 = aArrK;
                i12 = i10;
            }
        }
    }

    @Override // p012ab.o
    public boolean a(T value) {
        setValue(value);
        return true;
    }

    @Override // p026bb.j
    public d<T> b(i context, int capacity, Za.a onBufferOverflow) {
        return z.d(this, context, capacity, onBufferOverflow);
    }

    @Override // p012ab.p
    public boolean c(T expect, T update) {
        if (expect == null) {
            expect = (T) l.f22885a;
        }
        if (update == null) {
            update = (T) l.f22885a;
        }
        return o(expect, update);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ac A[Catch: all -> 0x0078, PHI: r2 r6 r10 r11 r12
  0x00ac: PHI (r2v7 ??) = (r2v18 ??), (r2v19 ??), (r2v20 ??), (r2v21 ??) binds: [B:51:0x00e4, B:53:0x00f6, B:34:0x009d, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r6v3 ??) = (r6v10 ??), (r6v11 ??), (r6v5 ??), (r6v12 ??) binds: [B:51:0x00e4, B:53:0x00f6, B:34:0x009d, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r10v7 'this' ab.y<T>) = (r10v6 'this' ab.y<T>), (r10v6 'this' ab.y<T>), (r10v9 'this' ab.y<T>), (r10v14 'this' ab.y<T>) binds: [B:51:0x00e4, B:53:0x00f6, B:34:0x009d, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r11v4 Xa.y0) = (r11v3 Xa.y0), (r11v3 Xa.y0), (r11v6 Xa.y0), (r11v11 Xa.y0) binds: [B:51:0x00e4, B:53:0x00f6, B:34:0x009d, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]
  0x00ac: PHI (r12v9 java.lang.Object) = (r12v8 java.lang.Object), (r12v8 java.lang.Object), (r12v18 java.lang.Object), (r12v19 java.lang.Object) binds: [B:51:0x00e4, B:53:0x00f6, B:34:0x009d, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #1 {all -> 0x0078, blocks: (B:35:0x00ac, B:37:0x00b6, B:39:0x00bb, B:50:0x00e0, B:52:0x00e6, B:41:0x00c1, B:45:0x00c8, B:24:0x0074, B:34:0x009d, B:29:0x0087, B:31:0x008b), top: B:58:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [bb.c] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [ab.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [ab.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00e4 -> B:35:0x00ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f6 -> B:35:0x00ac). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p012ab.t, p012ab.d
    public java.lang.Object collect(p012ab.e<? super T> r11, Ca.e<?> r12) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p012ab.y.collect(ab.e, Ca.e):java.lang.Object");
    }

    @Override // p012ab.o, p012ab.e
    public Object emit(T t10, e<? super G> eVar) {
        setValue(t10);
        return G.f62060a;
    }

    @Override // p012ab.p, p012ab.x
    public T getValue() {
        B b10 = l.f22885a;
        T t10 = (T) f14937e.get(this);
        if (t10 == b10) {
            return null;
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p026bb.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public A g() {
        return new A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p026bb.a
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public A[] h(int size) {
        return new A[size];
    }

    @Override // p012ab.p
    public void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) l.f22885a;
        }
        o(null, t10);
    }
}
