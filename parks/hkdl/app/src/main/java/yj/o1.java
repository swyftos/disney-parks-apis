package yj;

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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.initialize.ContentsquareInitializer$init$1$1", f = "ContentsquareInitializer.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
public final class o1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Context k;

    @DebugMetadata(c = "com.contentsquare.android.internal.features.initialize.ContentsquareInitializer$init$1$1$coreModule$1", f = "ContentsquareInitializer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super ni.a>, Object> {
        public final /* synthetic */ Context j;
        public final /* synthetic */ dj.e k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, dj.e eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.j = context;
            this.k = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.j, this.k, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return new a(this.j, this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            return ni.a.INSTANCE.b(this.j, this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(Context context, Continuation<? super o1> continuation) {
        super(2, continuation);
        this.k = context;
    }

    public static final void k() {
        if (b2.d) {
            return;
        }
        b2.d = true;
        b2.a();
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o1(this.k, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new o1(this.k, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.j;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = this.k;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
                dj.e eVar = new dj.e((Application) context, null, null, null, null, null, 62, null);
                kotlinx.coroutines.l0 l0Var = b2.a;
                a aVar = new a(this.k, eVar, null);
                this.j = 1;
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
            ni.a aVar2 = (ni.a) obj;
            rj.a aVar3 = rj.a.a;
            aVar3.l((Application) this.k);
            aj.c cVar = p5.a;
            if (uj.c.c() != null) {
                b2.e.j("Contentsquare SDK is already initialized.");
                b2.a();
            } else {
                aVar3.n("sdk_initialize");
                ContentsquareModule.c(this.k);
                aVar2.getPreferencesStore().h(bj.c.FORGET_ME, false);
                aVar2.getPreferencesStore().h(bj.c.PAUSE_TRACKING, false);
                pg.a aVar4 = pg.k;
                Application application = (Application) this.k;
                aVar4.getClass();
                pg.a.d(application, aVar2);
                p5.a(this.k, androidx.lifecycle.x0.i.a(), new xi.a() { // from class: yj.n1
                    @Override // xi.a
                    public final void a() {
                        o1.k();
                    }
                });
                vj.b(this.k);
                aVar3.o("sdk_initialize");
                if (!b2.c) {
                    b2.c = true;
                    b2.a();
                }
            }
        } catch (Exception e) {
            aj.c cVar2 = b2.e;
            cVar2.j("Something went wrong, Contentsquare SDK couldn't be initialized. " + e);
            wd.a(cVar2, "Failed to initialize Contentsquare SDK.", e);
        }
        return Unit.INSTANCE;
    }
}
