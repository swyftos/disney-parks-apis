package Da;

import Ca.e;
import Ca.i;
import Ka.p;
import Ka.q;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.h;
import p144kotlin.coroutines.jvm.internal.j;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.V;
import p337za.G;
import p337za.s;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: IntrinsicsJvm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\u0007\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\t\"\u0004\b\u0002\u0010\u0001*$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003H\u0001¢\u0006\u0004\b\f\u0010\r\u001aW\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"R", "T", "Lkotlin/Function2;", "LCa/e;", "", "receiver", "completion", "d", "(LKa/p;Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "P", "Lkotlin/Function3;", "param", "e", "(LKa/q;Ljava/lang/Object;Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "Lza/G;", "a", "(LKa/p;Ljava/lang/Object;LCa/e;)LCa/e;", "c", "(LCa/e;)LCa/e;", "b", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/coroutines/intrinsics/IntrinsicsKt")
public class c {

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Da/c$a", "Lkotlin/coroutines/jvm/internal/j;", "Lza/r;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "j", "I", "label", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends j {

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private int label;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p f1756k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Object f1757l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, p pVar, Object obj) {
            super(eVar);
            this.f1756k = pVar;
            this.f1757l = obj;
            C4448t.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object result) {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                s.b(result);
                C4448t.d(this.f1756k, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((p) V.f(this.f1756k, 2)).invoke(this.f1757l, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.label = 2;
            s.b(result);
            return result;
        }
    }

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Da/c$b", "Lkotlin/coroutines/jvm/internal/d;", "Lza/r;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "j", "I", "label", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends p144kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private int label;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p f1759k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Object f1760l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, i iVar, p pVar, Object obj) {
            super(eVar, iVar);
            this.f1759k = pVar;
            this.f1760l = obj;
            C4448t.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object result) {
            int i10 = this.label;
            if (i10 == 0) {
                this.label = 1;
                s.b(result);
                C4448t.d(this.f1759k, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((p) V.f(this.f1759k, 2)).invoke(this.f1760l, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.label = 2;
            s.b(result);
            return result;
        }
    }

    /* JADX INFO: renamed from: Da.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Da/c$c", "Lkotlin/coroutines/jvm/internal/j;", "Lza/r;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0027c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0027c(e<? super T> eVar) {
            super(eVar);
            C4448t.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object result) {
            s.b(result);
            return result;
        }
    }

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Da/c$d", "Lkotlin/coroutines/jvm/internal/d;", "Lza/r;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends p144kotlin.coroutines.jvm.internal.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e<? super T> eVar, i iVar) {
            super(eVar, iVar);
            C4448t.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object result) {
            s.b(result);
            return result;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> e<G> a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> completion) {
        C4448t.f(pVar, "<this>");
        C4448t.f(completion, "completion");
        e<?> eVarA = h.a(completion);
        if (pVar instanceof p144kotlin.coroutines.jvm.internal.a) {
            return ((p144kotlin.coroutines.jvm.internal.a) pVar).create(r10, eVarA);
        }
        i context = eVarA.getContext();
        return context == Ca.j.f1408a ? new a(eVarA, pVar, r10) : new b(eVarA, context, pVar, r10);
    }

    private static final <T> e<T> b(e<? super T> eVar) {
        i context = eVar.getContext();
        return context == Ca.j.f1408a ? new C0027c(eVar) : new d(eVar, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> e<T> c(e<? super T> eVar) {
        e<T> eVar2;
        C4448t.f(eVar, "<this>");
        p144kotlin.coroutines.jvm.internal.d dVar = eVar instanceof p144kotlin.coroutines.jvm.internal.d ? (p144kotlin.coroutines.jvm.internal.d) eVar : null;
        return (dVar == null || (eVar2 = (e<T>) dVar.intercepted()) == null) ? eVar : eVar2;
    }

    public static <R, T> Object d(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> completion) {
        C4448t.f(pVar, "<this>");
        C4448t.f(completion, "completion");
        return ((p) V.f(pVar, 2)).invoke(r10, b(h.a(completion)));
    }

    public static <R, P, T> Object e(q<? super R, ? super P, ? super e<? super T>, ? extends Object> qVar, R r10, P p10, e<? super T> completion) {
        C4448t.f(qVar, "<this>");
        C4448t.f(completion, "completion");
        return ((q) V.f(qVar, 3)).invoke(r10, p10, b(h.a(completion)));
    }
}
