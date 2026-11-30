package com.disney.wdpro.facilityui.maps.tiles;

import com.disney.wdpro.commons.config.LiveConfigurations;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/tiles/a;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/facilityui/maps/tiles/a$b;", "onVersionChanged", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/facilityui/maps/tiles/a$b;)V", "", "c", "()V", "d", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/facilityui/maps/tiles/a$b;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private static final String TAG = "MapTilesVersionObserver";

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final b onVersionChanged;

    @Nullable
    private p0 scope;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/tiles/a$b;", "", "", "newVersion", "", "a", "(Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull String newVersion);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.maps.tiles.MapTilesVersionObserver$start$1", f = "MapTilesVersionObserver.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.tiles.a$c$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "newVersion", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.facilityui.maps.tiles.MapTilesVersionObserver$start$1$1", f = "MapTilesVersionObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0020a extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0020a(a aVar, Continuation<? super C0020a> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0020a c0020a = new C0020a(this.this$0, continuation);
                c0020a.L$0 = obj;
                return c0020a;
            }

            public final Object invokeSuspend(Object obj) {
                String str = (String) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.onVersionChanged.a(str);
                return Unit.INSTANCE;
            }

            public final Object invoke(String str, Continuation<? super Unit> continuation) {
                return create(str, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i iVarT = k.t(k.A(a.this.liveConfigurations.getMapTilesVersionFlow()));
                C0020a c0020a = new C0020a(a.this, null);
                this.label = 1;
                if (k.l(iVarT, c0020a, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull LiveConfigurations liveConfigurations, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(bVar, "onVersionChanged");
        this.liveConfigurations = liveConfigurations;
        this.onVersionChanged = bVar;
    }

    public final void c() {
        p0 p0VarA = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.c()));
        this.scope = p0VarA;
        if (p0VarA != null) {
            kotlinx.coroutines.i.d(p0VarA, (CoroutineContext) null, (r0) null, new c(null), 3, (Object) null);
        }
    }

    public final void d() {
        p0 p0Var = this.scope;
        if (p0Var != null) {
            q0.f(p0Var, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
    }
}
