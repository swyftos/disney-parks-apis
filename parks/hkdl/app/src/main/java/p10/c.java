package p10;

import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lp10/c;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "digitalPassApi", "<init>", "(Lcom/disney/wdpro/mmdp/api/DigitalPass;)V", "", "onProperty", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "d", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchStatus", "Lcom/disney/wdpro/mmdp/api/DigitalPass;", "Lkotlinx/coroutines/w0;", "future", "Lkotlinx/coroutines/w0;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class c implements ClientCardSource {
    private final DigitalPass digitalPassApi;
    private w0<? extends ClientCardSource.EnrollmentStatus> future;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DigitalPass.EnrollmentStatus.values().length];
            try {
                iArr[DigitalPass.EnrollmentStatus.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigitalPass.EnrollmentStatus.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DigitalPass.EnrollmentStatus.INCOMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.client.DigitalPassSource$fetchStatus$2", f = "DigitalPassSource.kt", i = {0}, l = {33}, m = "invokeSuspend", n = {"$this$coroutineScope"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nDigitalPassSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DigitalPassSource.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/client/DigitalPassSource$fetchStatus$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super ClientCardSource.EnrollmentStatus>, Object> {
        final /* synthetic */ boolean $onProperty;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource$EnrollmentStatus;"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.client.DigitalPassSource$fetchStatus$2$2", f = "DigitalPassSource.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super ClientCardSource.EnrollmentStatus>, Object> {
            final /* synthetic */ boolean $onProperty;
            int label;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
                this.$onProperty = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$onProperty, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                c cVar = this.this$0;
                boolean z = this.$onProperty;
                this.label = 1;
                Object objD = cVar.d(z, this);
                return objD == coroutine_suspended ? coroutine_suspended : objD;
            }

            public final Object invoke(p0 p0Var, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$onProperty = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = c.this.new b(this.$onProperty, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            w0 w0Var = c.this.future;
            if (w0Var != null) {
                f2.a.b(w0Var, (CancellationException) null, 1, (Object) null);
            }
            c cVar = c.this;
            cVar.future = i.b(p0Var, (CoroutineContext) null, (r0) null, new a(cVar, this.$onProperty, null), 3, (Object) null);
            w0 w0Var2 = c.this.future;
            Intrinsics.checkNotNull(w0Var2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 1;
            Object objAwait = w0Var2.await(this);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public c(DigitalPass digitalPass) {
        Intrinsics.checkNotNullParameter(digitalPass, "digitalPassApi");
        this.digitalPassApi = digitalPass;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object d(boolean z, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[this.digitalPassApi.getEnrollmentStatus(new DigitalPass.EnrollmentStatusRequest(z)).ordinal()];
        if (i == 1) {
            return ClientCardSource.EnrollmentStatus.DISABLED;
        }
        if (i == 2) {
            return ClientCardSource.EnrollmentStatus.COMPLETED;
        }
        if (i == 3) {
            return ClientCardSource.EnrollmentStatus.INCOMPLETE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public Object fetchStatus(boolean z, Continuation<? super ClientCardSource.EnrollmentStatus> continuation) {
        return q0.g(new b(z, null), continuation);
    }
}
