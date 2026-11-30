package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"T", "Lzm0/j;", "Lym0/x;", "channel", "", "c", "(Lzm0/j;Lym0/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "consume", "d", "(Lzm0/j;Lym0/x;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "e", "(Lym0/x;)Lzm0/i;", "b", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class m {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, l = {AbstractJsonLexerKt.asciiCaseMask, 33}, m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class a<T> extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        boolean r;
        /* synthetic */ Object s;
        int t;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.t |= Integer.MIN_VALUE;
            return m.d(null, null, false, this);
        }
    }

    @NotNull
    public static final <T> i<T> b(@NotNull ym0.x<? extends T> xVar) {
        return new e(xVar, true, null, 0, null, 28, null);
    }

    @Nullable
    public static final <T> Object c(@NotNull j<? super T> jVar, @NotNull ym0.x<? extends T> xVar, @NotNull Continuation<? super Unit> continuation) {
        Object objD = d(jVar, xVar, true, continuation);
        return objD == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objD : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object d(j<? super T> jVar, ym0.x<? extends T> xVar, boolean z, Continuation<? super Unit> continuation) {
        a aVar;
        ym0.i<? extends T> it;
        ym0.i<? extends T> iVar;
        j<? super T> jVar2;
        Object objB;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.t = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.t;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                k.z(jVar);
                it = xVar.iterator();
                aVar.o = jVar;
                aVar.p = xVar;
                aVar.q = it;
                aVar.r = z;
                aVar.t = 1;
                objB = it.b(aVar);
                if (objB == coroutine_suspended) {
                    jVar2 = jVar;
                    iVar = it;
                    obj = objB;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z) {
                            ym0.m.a(xVar, null);
                        }
                        return Unit.INSTANCE;
                    }
                    T next = iVar.next();
                    aVar.o = jVar2;
                    aVar.p = xVar;
                    aVar.q = iVar;
                    aVar.r = z;
                    aVar.t = 2;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                z = aVar.r;
                iVar = (ym0.i) aVar.q;
                xVar = (ym0.x) aVar.p;
                jVar2 = (j) aVar.o;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        ym0.m.a(xVar, null);
                    }
                    return Unit.INSTANCE;
                }
                T next2 = iVar.next();
                aVar.o = jVar2;
                aVar.p = xVar;
                aVar.q = iVar;
                aVar.r = z;
                aVar.t = 2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = aVar.r;
                iVar = (ym0.i) aVar.q;
                xVar = (ym0.x) aVar.p;
                jVar2 = (j) aVar.o;
                ResultKt.throwOnFailure(obj);
            }
            it = iVar;
            jVar = jVar2;
            aVar.o = jVar;
            aVar.p = xVar;
            aVar.q = it;
            aVar.r = z;
            aVar.t = 1;
            objB = it.b(aVar);
            if (objB == coroutine_suspended) {
                jVar2 = jVar;
                iVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    if (z) {
                        ym0.m.a(xVar, null);
                    }
                    return Unit.INSTANCE;
                }
                T next3 = iVar.next();
                aVar.o = jVar2;
                aVar.p = xVar;
                aVar.q = iVar;
                aVar.r = z;
                aVar.t = 2;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    ym0.m.a(xVar, th);
                }
                throw th2;
            }
        }
    }

    @NotNull
    public static final <T> i<T> e(@NotNull ym0.x<? extends T> xVar) {
        return new e(xVar, false, null, 0, null, 28, null);
    }
}
