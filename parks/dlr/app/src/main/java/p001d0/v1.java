package p001d0;

import h2.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.y;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Ld0/v1;", "Ls2/a;", "Ld0/p1;", "scrollingLogic", "", "enabled", "<init>", "(Ld0/p1;Z)V", "Lh2/e;", "consumed", "available", "Ls2/e;", "source", "g0", "(JJI)J", "Lx3/y;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ld0/p1;", "getScrollingLogic", "()Ld0/p1;", "b", "Z", "getEnabled", "()Z", "(Z)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v1 implements s2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1 scrollingLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enabled;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", f = "Scrollable.kt", i = {0}, l = {924}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f10971o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f10972p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10974r;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10972p = obj;
            this.f10974r |= androidx.customview.widget.a.INVALID_ID;
            return v1.this.M(0L, 0L, this);
        }
    }

    public v1(@NotNull p1 p1Var, boolean z5) {
        this.scrollingLogic = p1Var;
        this.enabled = z5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // s2.a
    @Nullable
    public Object M(long j6, long j7, @NotNull Continuation<? super y> continuation) {
        a aVar;
        long jA;
        long jA2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10974r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f10974r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.f10972p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10974r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objA);
            if (this.enabled) {
                if (this.scrollingLogic.b()) {
                    jA2 = y.INSTANCE.a();
                } else {
                    p1 p1Var = this.scrollingLogic;
                    aVar.f10971o = j7;
                    aVar.f10974r = 1;
                    objA = p1Var.a(j7, aVar);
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
        j7 = aVar.f10971o;
        ResultKt.throwOnFailure(objA);
        jA2 = ((y) objA).getPackedValue();
        jA = y.k(j7, jA2);
        return y.b(jA);
    }

    public final void a(boolean z5) {
        this.enabled = z5;
    }

    @Override // s2.a
    public long g0(long consumed, long available, int source) {
        return this.enabled ? this.scrollingLogic.c(available) : e.INSTANCE.c();
    }
}
