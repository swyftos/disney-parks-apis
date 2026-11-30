package com.disney.wdpro.ma.orion.pam.payments.domain;

import androidx.fragment.app.r;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.utils.DpayHighTrustError;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ym0.k;
import ym0.t;
import ym0.v;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentDPayGetOneClickEligibilityUseCase;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPaymentGetOneClickEligibilityUseCase;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "checkout", "Landroidx/fragment/app/r;", "activity", "<init>", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;Landroidx/fragment/app/r;)V", "", "authToken", "clientId", "Lzm0/i;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentOneClickEligibility;", "invoke", "(Ljava/lang/String;Ljava/lang/String;)Lzm0/i;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", "Landroidx/fragment/app/r;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPaymentDPayGetOneClickEligibilityUseCase implements OrionPaymentGetOneClickEligibilityUseCase {
    public static final int $stable = 8;

    @NotNull
    private final r activity;

    @NotNull
    private final PaymentFragment.Checkout checkout;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentDPayGetOneClickEligibilityUseCase$invoke$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentOneClickEligibility;", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentDPayGetOneClickEligibilityUseCase$invoke$1", f = "OrionPamPaymentOneClickEligibility.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<v<? super OrionPamPaymentOneClickEligibility>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $authToken;
        final /* synthetic */ String $clientId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$authToken = str;
            this.$clientId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OrionPamPaymentDPayGetOneClickEligibilityUseCase.this.new AnonymousClass1(this.$authToken, this.$clientId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            final v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPamPaymentDPayGetOneClickEligibilityUseCase.this.checkout.preview(OrionPamPaymentDPayGetOneClickEligibilityUseCase.this.activity, this.$authToken, this.$clientId, new PaymentFragment.Checkout.PaymentPreviewInterface() { // from class: com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentDPayGetOneClickEligibilityUseCase.invoke.1.1
                    public void previewCallback(boolean isOneClickEligible, boolean hasUnconsentedWalletCards) {
                        k.j(vVar.e(isOneClickEligible ? OrionPamPaymentOneClickEligibility.ELIGIBLE : OrionPamPaymentOneClickEligibility.NOT_ELIGIBLE));
                    }

                    public void previewErrorCallback(Throwable error) {
                        OrionPamPaymentOneClickEligibility orionPamPaymentOneClickEligibility;
                        if (error instanceof DpayHighTrustError) {
                            orionPamPaymentOneClickEligibility = OrionPamPaymentOneClickEligibility.HIGH_TRUST_ERROR_ON_ELIGIBILITY;
                        } else {
                            orionPamPaymentOneClickEligibility = ((error instanceof j0) && ((j0) error).getStatusCode() == 403) ? OrionPamPaymentOneClickEligibility.HIGH_TRUST_ERROR_ON_ELIGIBILITY : OrionPamPaymentOneClickEligibility.NOT_ELIGIBLE;
                        }
                        k.j(vVar.e(orionPamPaymentOneClickEligibility));
                    }
                });
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.label = 1;
                if (t.c(vVar, (Function0) null, this, 1, (Object) null) == coroutine_suspended) {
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

        public final Object invoke(v<? super OrionPamPaymentOneClickEligibility> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPamPaymentDPayGetOneClickEligibilityUseCase(@NotNull PaymentFragment.Checkout checkout, @NotNull r rVar) {
        Intrinsics.checkNotNullParameter(checkout, "checkout");
        Intrinsics.checkNotNullParameter(rVar, "activity");
        this.checkout = checkout;
        this.activity = rVar;
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.domain.OrionPaymentGetOneClickEligibilityUseCase
    @NotNull
    public i<OrionPamPaymentOneClickEligibility> invoke(@NotNull String authToken, @NotNull String clientId) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        return zm0.k.f(new AnonymousClass1(authToken, clientId, null));
    }
}
