package com.disney.wdpro.qr_core.display.data;

import c50.c;
import c50.e;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import g50.QRStatusResponse;
import java.io.IOException;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.HttpException;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/qr_core/display/data/a;", "", "Lcom/disney/wdpro/qr_core/display/data/QRCodeData;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "", "primarySwid", "Lcom/disney/wdpro/qr_core/display/data/QRStatus;", "b", "(Lcom/disney/wdpro/qr_core/display/rest/AgeBand;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lg50/a;", "qrClient", "Lg50/a;", "Lc50/e;", "swidProvider", "Lc50/e;", "Lc50/c;", "env", "Lc50/c;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final c env;

    @NotNull
    private final g50.a qrClient;

    @NotNull
    private final e swidProvider;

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

        public final Object invokeSuspend(Object obj) throws c50.b {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a.a(a.this);
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                QRStatus status = ((QRStatusResponse) obj).getStatus();
                if (status != null) {
                    return status;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (IOException e) {
                throw new c50.b(c50.a.NETWORK_ERROR, "Something went wrong", e);
            } catch (IllegalArgumentException e2) {
                throw new c50.b(c50.a.ILLEGAL_ARGUMENT, "Unexpected null", e2);
            } catch (HttpException e3) {
                throw new c50.b(c50.a.UNKNOWN, "Something went wrong", e3);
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

        public final Object invokeSuspend(Object obj) throws c50.b {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a.a(a.this);
                throw null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.throwOnFailure(obj);
                QRCodeData qRCodeData = (QRCodeData) obj;
                if (qRCodeData != null) {
                    return qRCodeData;
                }
                throw new IllegalArgumentException("Required value was null.");
            } catch (HttpException unused) {
                throw new c50.b(c50.a.UNKNOWN, "Something went wrong", null, 4, null);
            } catch (IOException e) {
                throw new c50.b(c50.a.NETWORK_ERROR, "Something went wrong", e);
            } catch (IllegalArgumentException e2) {
                throw new c50.b(c50.a.ILLEGAL_ARGUMENT, "Unexpected null", e2);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super QRCodeData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ e a(a aVar) {
        aVar.getClass();
        return null;
    }

    @Nullable
    public final Object b(@NotNull AgeBand ageBand, @Nullable String str, @NotNull Continuation<? super QRStatus> continuation) {
        return i.g(g1.b(), new C0036a(ageBand, str, null), continuation);
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super QRCodeData> continuation) {
        return i.g(g1.b(), new b(null), continuation);
    }
}
