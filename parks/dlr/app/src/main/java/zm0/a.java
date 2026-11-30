package zm0;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lzm0/a;", "T", "Lzm0/i;", "Lzm0/c;", "<init>", "()V", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: zm0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", i = {0}, l = {226}, m = "collect", n = {"safeCollector"}, s = {"L$0"})
    static final class C0162a extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        final /* synthetic */ a<T> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0162a(a<T> aVar, Continuation<? super C0162a> continuation) {
            super(continuation);
            this.q = aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // zm0.i
    @Nullable
    public final Object collect(@NotNull j<? super T> jVar, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C0162a c0162a;
        kotlin.w wVar;
        if (continuation instanceof C0162a) {
            c0162a = (C0162a) continuation;
            int i = c0162a.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0162a.r = i - Integer.MIN_VALUE;
            } else {
                c0162a = new C0162a(this, continuation);
            }
        } else {
            c0162a = new C0162a(this, continuation);
        }
        Object obj = c0162a.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0162a.r;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = (kotlin.w) c0162a.o;
            try {
                ResultKt.throwOnFailure(obj);
                wVar.releaseIntercepted();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                wVar.releaseIntercepted();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        kotlin.w wVar2 = new kotlin.w(jVar, c0162a.getContext());
        try {
            c0162a.o = wVar2;
            c0162a.r = 1;
            if (d(wVar2, c0162a) == coroutine_suspended) {
                return coroutine_suspended;
            }
            wVar = wVar2;
            wVar.releaseIntercepted();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            wVar = wVar2;
            wVar.releaseIntercepted();
            throw th;
        }
    }

    @Nullable
    public abstract Object d(@NotNull j<? super T> jVar, @NotNull Continuation<? super Unit> continuation);
}
