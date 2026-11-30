package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aR\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012-\u0010\b\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\n\u001ai\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012D\u0010\b\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001ap\u0010\u0014\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032D\u0010\b\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"T", "Lzm0/i;", "Lkotlin/Function2;", "Lzm0/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "e", "(Lzm0/i;Lkotlin/jvm/functions/Function2;)Lzm0/i;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "cause", "d", "(Lzm0/i;Lkotlin/jvm/functions/Function3;)Lzm0/i;", "b", "(Lzm0/j;)V", "c", "(Lzm0/j;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,218:1\n105#2:219\n105#2:220\n105#2:221\n105#2:222\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n46#1:219\n72#1:220\n142#1:221\n177#1:222\n*E\n"})
final /* synthetic */ class u {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {212}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
    static final class a<T> extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int q;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            return u.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/u$b", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n143#2,13:109\n156#2,6:123\n375#3:122\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n155#1:122\n*E\n"})
    public static final class b<T> implements i<T> {
        final /* synthetic */ i a;
        final /* synthetic */ Function3 b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 1, 2}, l = {110, 117, 124}, m = "collect", n = {"this", "$this$onCompletion_u24lambda_u242", "e", "sc"}, s = {"L$0", "L$1", "L$0", "L$0"})
        public static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            int p;
            Object r;
            Object s;

            public a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(i iVar, Function3 function3) {
            this.a = iVar;
            this.b = function3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // zm0.i
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            kotlin.w wVar;
            kotlin.w wVar2;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.p = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.p;
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        i iVar = this.a;
                        aVar.r = this;
                        aVar.s = jVar;
                        aVar.p = 1;
                        if (iVar.collect(jVar, aVar) != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Throwable th = (Throwable) aVar.r;
                            ResultKt.throwOnFailure(obj);
                            throw th;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        wVar2 = (kotlin.w) aVar.r;
                        try {
                            ResultKt.throwOnFailure(obj);
                            wVar2.releaseIntercepted();
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            wVar2.releaseIntercepted();
                            throw th;
                        }
                    }
                    jVar = (j) aVar.s;
                    this = (b) aVar.r;
                    ResultKt.throwOnFailure(obj);
                    Function3 function3 = this.b;
                    aVar.r = wVar;
                    aVar.s = null;
                    aVar.p = 3;
                    InlineMarker.mark(6);
                    Object objInvoke = function3.invoke(wVar, (Object) null, aVar);
                    InlineMarker.mark(7);
                    if (objInvoke != coroutine_suspended) {
                        wVar2 = wVar;
                        wVar2.releaseIntercepted();
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    wVar2 = wVar;
                    wVar2.releaseIntercepted();
                    throw th;
                }
                wVar = new kotlin.w(jVar, aVar.getContext());
            } catch (Throwable th4) {
                b<T> bVar = this;
                w0 w0Var = new w0(th4);
                Function3 function4 = bVar.b;
                aVar.r = th4;
                aVar.s = null;
                aVar.p = 2;
                if (u.c(w0Var, function4, th4, aVar) != coroutine_suspended) {
                    throw th4;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/u$c", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n73#2:109\n74#2,7:111\n375#3:110\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n73#1:110\n*E\n"})
    public static final class c<T> implements i<T> {
        final /* synthetic */ Function2 a;
        final /* synthetic */ i b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0}, l = {DineAdapterConstants.DINE_SIMPLE_HEADER_VIEW_TYPE, 116}, m = "collect", n = {"this", "$this$onStart_u24lambda_u241", "safeCollector"}, s = {"L$0", "L$1", "L$2"})
        public static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            int p;
            Object r;
            Object s;
            Object t;

            public a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(Function2 function2, i iVar) {
            this.a = function2;
            this.b = iVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r5.collect(r6, r0) == r1) goto L27;
         */
        @Override // zm0.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            kotlin.w wVar;
            c<T> cVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.p = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.p;
            if (i2 != 0) {
                if (i2 == 1) {
                    wVar = (kotlin.w) aVar.t;
                    jVar = (j) aVar.s;
                    cVar = (c) aVar.r;
                    try {
                        ResultKt.throwOnFailure(obj);
                        wVar.releaseIntercepted();
                        i iVar = cVar.b;
                        aVar.r = null;
                        aVar.s = null;
                        aVar.t = null;
                        aVar.p = 2;
                    } catch (Throwable th) {
                        th = th;
                        wVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            kotlin.w wVar2 = new kotlin.w(jVar, aVar.getContext());
            try {
                Function2 function2 = this.a;
                aVar.r = this;
                aVar.s = jVar;
                aVar.t = wVar2;
                aVar.p = 1;
                InlineMarker.mark(6);
                Object objInvoke = function2.invoke(wVar2, aVar);
                InlineMarker.mark(7);
                if (objInvoke != coroutine_suspended) {
                    cVar = this;
                    wVar = wVar2;
                    wVar.releaseIntercepted();
                    i iVar2 = cVar.b;
                    aVar.r = null;
                    aVar.s = null;
                    aVar.t = null;
                    aVar.p = 2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                wVar = wVar2;
                wVar.releaseIntercepted();
                throw th;
            }
        }
    }

    public static final void b(@NotNull j<?> jVar) {
        if (jVar instanceof w0) {
            throw ((w0) jVar).e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object c(j<? super T> jVar, Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3, Throwable th, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.q = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.q;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar.o = th;
                aVar.q = 1;
                if (function3.invoke(jVar, th, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.o;
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                ExceptionsKt.addSuppressed(th2, th);
            }
            throw th2;
        }
    }

    @NotNull
    public static final <T> i<T> d(@NotNull i<? extends T> iVar, @NotNull Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new b(iVar, function3);
    }

    @NotNull
    public static final <T> i<T> e(@NotNull i<? extends T> iVar, @NotNull Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new c(function2, iVar);
    }
}
