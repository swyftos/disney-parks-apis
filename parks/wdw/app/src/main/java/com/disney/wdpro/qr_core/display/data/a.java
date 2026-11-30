package com.disney.wdpro.qr_core.display.data;

import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.display.rest.QRStatusResponse;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.c;
import p50.d;
import p50.f;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes23.dex */
@Singleton
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/qr_core/display/data/a;", "", "Lcom/disney/wdpro/qr_core/display/rest/b;", "qrClient", "Lp50/f;", "swidProvider", "Lp50/d;", "env", "<init>", "(Lcom/disney/wdpro/qr_core/display/rest/b;Lp50/f;Lp50/d;)V", "Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "", "primarySwid", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "d", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/qr_core/display/rest/b;", "Lp50/f;", "Lp50/d;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final d env;

    @NotNull
    private final com.disney.wdpro.qr_core.display.rest.b qrClient;

    @NotNull
    private final f swidProvider;

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.display.data.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/qr_core/display/data/QRStatus;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.display.data.QRCodeDisplayManager$checkQRStatus$2", f = "QRCodeDisplayManager.kt", i = {0}, l = {58}, m = "invokeSuspend", n = {"swid"}, s = {"L$0"}, v = 1)
    static final class C0036a extends SuspendLambda implements Function2<p0, Continuation<? super QRStatus>, Object> {
        final /* synthetic */ AgeBand $ageBand;
        final /* synthetic */ String $primarySwid;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0036a(AgeBand ageBand, String str, Continuation<? super C0036a> continuation) {
            super(2, continuation);
            this.$ageBand = ageBand;
            this.$primarySwid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0036a(this.$ageBand, this.$primarySwid, continuation);
        }

        public final Object invokeSuspend(Object obj) throws c {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String swid = a.this.swidProvider.getSwid();
                    com.disney.wdpro.qr_core.display.rest.b bVar = a.this.qrClient;
                    String authzClientId = a.this.env.getAuthzClientId();
                    if (swid == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    AgeBand ageBand = this.$ageBand;
                    String str = this.$primarySwid;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(swid);
                    this.label = 1;
                    obj = bVar.a(authzClientId, swid, ageBand, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                QRStatus status = ((QRStatusResponse) obj).getStatus();
                if (status != null) {
                    return status;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (HttpException e) {
                throw new c(p50.b.UNKNOWN, "Something went wrong", e);
            } catch (IOException e2) {
                throw new c(p50.b.NETWORK_ERROR, "Something went wrong", e2);
            } catch (IllegalArgumentException e3) {
                throw new c(p50.b.ILLEGAL_ARGUMENT, "Unexpected null", e3);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super QRStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/qr_core/display/data/QRCodeData;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.qr_core.display.data.QRCodeDisplayManager$getQRCode$2", f = "QRCodeDisplayManager.kt", i = {0}, l = {37}, m = "invokeSuspend", n = {"swid"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super QRCodeData>, Object> {
        Object L$0;
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) throws c {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String swid = a.this.swidProvider.getSwid();
                    com.disney.wdpro.qr_core.display.rest.b bVar = a.this.qrClient;
                    String authzClientId = a.this.env.getAuthzClientId();
                    if (swid == null) {
                        throw new c(p50.b.NULL_SWID, "SWID is null", null, 4, null);
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(swid);
                    this.label = 1;
                    obj = bVar.b(authzClientId, swid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                QRCodeData qRCodeData = (QRCodeData) obj;
                if (qRCodeData != null) {
                    return qRCodeData;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (HttpException unused) {
                throw new c(p50.b.UNKNOWN, "Something went wrong", null, 4, null);
            } catch (IOException e) {
                throw new c(p50.b.NETWORK_ERROR, "Something went wrong", e);
            } catch (IllegalArgumentException e2) {
                throw new c(p50.b.ILLEGAL_ARGUMENT, "Unexpected null", e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super QRCodeData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull com.disney.wdpro.qr_core.display.rest.b bVar, @NotNull f fVar, @NotNull d dVar) {
        Intrinsics.checkNotNullParameter(bVar, "qrClient");
        Intrinsics.checkNotNullParameter(fVar, "swidProvider");
        Intrinsics.checkNotNullParameter(dVar, "env");
        this.qrClient = bVar;
        this.swidProvider = fVar;
        this.env = dVar;
    }

    @Nullable
    public final Object d(@NotNull AgeBand ageBand, @Nullable String str, @NotNull Continuation<? super QRStatus> continuation) {
        return i.g(g1.b(), new C0036a(ageBand, str, null), continuation);
    }

    @Nullable
    public final Object e(@NotNull Continuation<? super QRCodeData> continuation) {
        return i.g(g1.b(), new b(null), continuation);
    }
}
