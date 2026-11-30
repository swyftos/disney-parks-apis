package com.disney.wdpro.park.data.api;

import com.disney.wdpro.commons.x;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import u30.d;
import un.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/data/api/a;", "", "Lu30/d;", "preferencesEnvironment", "Lun/m;", "preferencesApiClient", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lu30/d;Lun/m;Lcom/disney/wdpro/commons/x;)V", "", "buttonId", "", "expirationTime", "", "c", "(Ljava/lang/String;J)V", "Lu30/d;", "Lun/m;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final m preferencesApiClient;

    @NotNull
    private final d preferencesEnvironment;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: com.disney.wdpro.park.data.api.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.data.api.HealthCheckApiClient$sendHealthCheckState$1", f = "HealthCheckApiClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0008a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $expirationTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0008a(long j, Continuation<? super C0008a> continuation) {
            super(2, continuation);
            this.$expirationTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0008a(this.$expirationTime, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a.this.preferencesEnvironment.getHealthPreferenceId();
            try {
                a.this.preferencesApiClient.a();
            } catch (Exception e) {
                e.getCause();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull d dVar, @NotNull m mVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesEnvironment");
        Intrinsics.checkNotNullParameter(mVar, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.preferencesEnvironment = dVar;
        this.preferencesApiClient = mVar;
        this.time = xVar;
    }

    public final void c(@NotNull String buttonId, long expirationTime) {
        Intrinsics.checkNotNullParameter(buttonId, "buttonId");
        i.d(x1.a, g1.b(), (r0) null, new C0008a(expirationTime, null), 2, (Object) null);
    }
}
