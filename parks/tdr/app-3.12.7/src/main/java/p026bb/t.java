package p026bb;

import Ca.i;
import Da.b;
import Ka.p;
import p012ab.e;
import p039cb.I;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R0\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lbb/t;", "T", "Lab/e;", "downstream", "LCa/i;", "emitContext", "<init>", "(Lab/e;LCa/i;)V", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "LCa/i;", "", "b", "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "LCa/e;", "c", "LKa/p;", "emitRef", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i emitContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object countOrElement;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p<T, Ca.e<? super G>, Object> emitRef;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {208}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n"}, d2 = {"T", "it", "Lza/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements p<T, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f22902j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f22903k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e<T> f22904l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(e<? super T> eVar, Ca.e<? super a> eVar2) {
            super(2, eVar2);
            this.f22904l = eVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t10, Ca.e<? super G> eVar) {
            return ((a) create(t10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f22904l, eVar);
            aVar.f22903k = obj;
            return aVar;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type Ca.e to bb.t$a for r3v4 'this'  Ca.e
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // p144kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = Da.b.f()
                int r1 = r3.f22902j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p337za.s.b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p337za.s.b(r4)
                java.lang.Object r4 = r3.f22903k
                ab.e<T> r1 = r3.f22904l
                r3.f22902j = r2
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                za.G r3 = p337za.G.f62060a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: bb.t.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public t(e<? super T> eVar, i iVar) {
        this.emitContext = iVar;
        this.countOrElement = I.g(iVar);
        this.emitRef = new a(eVar, null);
    }

    @Override // p012ab.e
    public Object emit(T t10, Ca.e<? super G> eVar) {
        Object objB = e.b(this.emitContext, t10, this.countOrElement, this.emitRef, eVar);
        return objB == b.f() ? objB : G.f62060a;
    }
}
