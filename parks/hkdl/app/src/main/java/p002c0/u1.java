package p002c0;

import e2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import u3.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Lc0/u1;", "Lp2/a;", "Lc0/o1;", "scrollingLogic", "", "enabled", "<init>", "(Lc0/o1;Z)V", "Le2/e;", "consumed", "available", "Lp2/e;", "source", "g0", "(JJI)J", "Lu3/y;", "K", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lc0/o1;", "getScrollingLogic", "()Lc0/o1;", "b", "Z", "getEnabled", "()Z", "(Z)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u1 implements p2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o1 scrollingLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", i = {0}, l = {924}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f10445j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f10446k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10448m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10446k = obj;
            this.f10448m |= Integer.MIN_VALUE;
            return u1.this.K(0L, 0L, this);
        }
    }

    public u1(o1 o1Var, boolean z6) {
        this.scrollingLogic = o1Var;
        this.enabled = z6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p2.a
    public Object K(long j6, long j7, Continuation<? super y> continuation) {
        a aVar;
        long jA;
        long jA2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10448m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10448m = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f10446k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10448m;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objA);
            if (this.enabled) {
                if (this.scrollingLogic.b()) {
                    jA2 = y.INSTANCE.a();
                } else {
                    o1 o1Var = this.scrollingLogic;
                    aVar.f10445j = j7;
                    aVar.f10448m = 1;
                    objA = o1Var.a(j7, aVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                jA = y.k(j7, jA2);
            } else {
                jA = y.INSTANCE.a();
            }
            return y.b(jA);
        }
        if (i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j7 = aVar.f10445j;
        ResultKt.throwOnFailure(objA);
        jA2 = ((y) objA).getPackedValue();
        jA = y.k(j7, jA2);
        return y.b(jA);
    }

    public final void a(boolean z6) {
        this.enabled = z6;
    }

    @Override // p2.a
    public long g0(long consumed, long available, int source) {
        return this.enabled ? this.scrollingLogic.c(available) : e.INSTANCE.c();
    }
}
