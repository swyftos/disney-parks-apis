package ak;

import android.app.Application;
import android.content.Context;
import com.contentsquare.android.internal.features.initialize.ContentsquareModule;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.initialize.ContentsquareInitializer$init$1$1", f = "ContentsquareInitializer.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
public final class o1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ Context p;

    @DebugMetadata(c = "com.contentsquare.android.internal.features.initialize.ContentsquareInitializer$init$1$1$coreModule$1", f = "ContentsquareInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super pi.a>, Object> {
        public final /* synthetic */ Context o;
        public final /* synthetic */ fj.e p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, fj.e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.o = context;
            this.p = eVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.o, this.p, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.o, this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            return pi.a.INSTANCE.b(this.o, this.p);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(Context context, Continuation<? super o1> continuation) {
        super(2, continuation);
        this.p = context;
    }

    public static final void k() {
        if (b2.d) {
            return;
        }
        b2.d = true;
        b2.a();
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new o1(this.p, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new o1(this.p, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.p;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
                fj.e eVar = new fj.e((Application) context, null, null, null, null, null, 62, null);
                kotlinx.coroutines.l0 l0Var = b2.a;
                a aVar = new a(this.p, eVar, null);
                this.o = 1;
                obj = kotlinx.coroutines.i.g(l0Var, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            pi.a aVar2 = (pi.a) obj;
            tj.a aVar3 = tj.a.a;
            aVar3.l((Application) this.p);
            cj.c cVar = p5.a;
            if (wj.c.c() != null) {
                b2.e.j("Contentsquare SDK is already initialized.");
                b2.a();
            } else {
                aVar3.n("sdk_initialize");
                ContentsquareModule.c(this.p);
                aVar2.getPreferencesStore().h(dj.c.FORGET_ME, false);
                aVar2.getPreferencesStore().h(dj.c.PAUSE_TRACKING, false);
                pg.a aVar4 = pg.k;
                Application application = (Application) this.p;
                aVar4.getClass();
                pg.a.d(application, aVar2);
                p5.a(this.p, androidx.view.x0.INSTANCE.a(), new zi.a() { // from class: ak.n1
                    @Override // zi.a
                    public final void a() {
                        o1.k();
                    }
                });
                vj.b(this.p);
                aVar3.o("sdk_initialize");
                if (!b2.c) {
                    b2.c = true;
                    b2.a();
                }
            }
        } catch (Exception e) {
            cj.c cVar2 = b2.e;
            cVar2.j("Something went wrong, Contentsquare SDK couldn't be initialized. " + e);
            wd.a(cVar2, "Failed to initialize Contentsquare SDK.", e);
        }
        return Unit.INSTANCE;
    }
}
