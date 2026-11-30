package kn0;

import android.app.Activity;
import ba.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.g1;
import ln0.k;
import s6.q;
import t4.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Laa/i;", "Laa/f;", "Laa/l;", "windowMetricsCalculator", "Lba/a;", "windowBackend", "<init>", "(Laa/l;Lba/a;)V", "Landroid/app/Activity;", "activity", "Lln0/i;", "Laa/j;", "a", "(Landroid/app/Activity;)Lln0/i;", "b", "Laa/l;", "c", "Lba/a;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l windowMetricsCalculator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a windowBackend;

    /* JADX INFO: renamed from: aa.i$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkn0/v;", "Laa/j;", "", "<anonymous>", "(Lkn0/v;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
    static final class v extends SuspendLambda implements Function2<kn0.v<? super j>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ Activity m;

        /* JADX INFO: renamed from: aa.i$a$a */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ i a;
            final /* synthetic */ b<j> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, b<j> bVar) {
                super(0);
                this.a = iVar;
                this.b = bVar;
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m4invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4invoke() {
                this.a.windowBackend.b(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(Activity activity, Continuation<? super v> continuation) {
            super(2, continuation);
            this.m = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(kn0.v vVar, j jVar) {
            vVar.d(jVar);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = i.this.new v(this.m, continuation);
            vVar.k = obj;
            return vVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final kn0.v vVar = (kn0.v) this.k;
                b<j> bVar = new b() { // from class: aa.h
                    public final void accept(Object obj2) {
                        i.v.c(vVar, (j) obj2);
                    }
                };
                i.this.windowBackend.a(this.m, new q(), bVar);
                a aVar = new a(i.this, bVar);
                this.j = 1;
                if (t.b(vVar, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kn0.v<? super j> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public i(l lVar, a aVar) {
        Intrinsics.checkNotNullParameter(lVar, "windowMetricsCalculator");
        Intrinsics.checkNotNullParameter(aVar, "windowBackend");
        this.windowMetricsCalculator = lVar;
        this.windowBackend = aVar;
    }

    @Override // kn0.f
    public ln0.i<j> a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return k.N(k.f(new v(activity, null)), g1.c());
    }
}
