package kotlin;

import Ca.i;
import Da.b;
import Ka.p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p002ab.e;
import p007cb.I;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p079za.G;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@p032kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R0\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lbb/t;", "T", "Lab/e;", "downstream", "LCa/i;", "emitContext", "<init>", "(Lab/e;LCa/i;)V", "value", "Lza/G;", "emit", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "a", "LCa/i;", "", "b", "Ljava/lang/Object;", "countOrElement", "Lkotlin/Function2;", "LCa/e;", "c", "LKa/p;", "emitRef", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class t<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final i emitContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object countOrElement;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p<T, Ca.e<? super G>, Object> emitRef;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @f(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {208}, m = "invokeSuspend")
    @p032kotlin.Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n"}, d2 = {"T", "it", "Lza/G;", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements p<T, Ca.e<? super G>, Object> {
        int j;
        /* synthetic */ Object k;
        final /* synthetic */ e<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(e<? super T> eVar, Ca.e<? super a> eVar2) {
            super(2, eVar2);
            this.l = eVar;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t, Ca.e<? super G> eVar) {
            return ((a) create(t, eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.l, eVar);
            aVar.k = obj;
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
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = Da.b.f()
                int r1 = r3.j
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p079za.s.b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L17:
                p079za.s.b(r4)
                java.lang.Object r4 = r3.k
                ab.e<T> r1 = r3.l
                r3.j = r2
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                za.G r3 = p079za.G.a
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

    @Override // p002ab.e
    public Object emit(T t, Ca.e<? super G> eVar) {
        Object objB = e.b(this.emitContext, t, this.countOrElement, this.emitRef, eVar);
        return objB == b.f() ? objB : G.a;
    }
}
