package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContent;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamAddPaymentContentRepository;
import com.disney.wdpro.ma.orion.pam.payments.domain.OrionPamPaymentMethodRepository;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R+\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;", "orionPaymentRepo", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContentRepository;", "paymentContentRepo", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContentRepository;)V", "", "getAllItems", "()V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/AddPaymentState;", "emptyState", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/AddPaymentState;", "Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPamPaymentMethodRepository;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamAddPaymentContent;", "<set-?>", "addPaymentState$delegate", "Ln1/b2;", "getAddPaymentState", "setAddPaymentState", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/AddPaymentState;)V", "addPaymentState", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionAddPaymentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionAddPaymentViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentViewModel\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,53:1\n85#2:54\n117#2,2:55\n*S KotlinDebug\n*F\n+ 1 OrionAddPaymentViewModel.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/add_payment/OrionAddPaymentViewModel\n*L\n29#1:54\n29#1:55,2\n*E\n"})
public final class OrionAddPaymentViewModel extends r1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: addPaymentState$delegate, reason: from kotlin metadata */
    @NotNull
    private final b2 addPaymentState;

    @NotNull
    private final OrionPamPaymentMethodRepository orionPaymentRepo;

    @Nullable
    private final OrionPamAddPaymentContent screenContent;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentViewModel$getAllItems$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.add_payment.OrionAddPaymentViewModel$getAllItems$1", f = "OrionAddPaymentViewModel.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionAddPaymentViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            OrionAddPaymentViewModel orionAddPaymentViewModel;
            TextWithAccessibility textWithAccessibility;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionAddPaymentViewModel orionAddPaymentViewModel2 = OrionAddPaymentViewModel.this;
                OrionPamPaymentMethodRepository orionPamPaymentMethodRepository = orionAddPaymentViewModel2.orionPaymentRepo;
                this.L$0 = orionAddPaymentViewModel2;
                this.label = 1;
                Object allPaymentMethods = orionPamPaymentMethodRepository.getAllPaymentMethods(this);
                if (allPaymentMethods == coroutine_suspended) {
                    return coroutine_suspended;
                }
                orionAddPaymentViewModel = orionAddPaymentViewModel2;
                obj = allPaymentMethods;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                orionAddPaymentViewModel = (OrionAddPaymentViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            OrionPamAddPaymentContent orionPamAddPaymentContent = OrionAddPaymentViewModel.this.screenContent;
            if (orionPamAddPaymentContent == null || (textWithAccessibility = orionPamAddPaymentContent.getForwardAccessibility()) == null) {
                textWithAccessibility = new TextWithAccessibility("", (String) null, 2, (DefaultConstructorMarker) null);
            }
            orionAddPaymentViewModel.setAddPaymentState(new AddPaymentState(list, textWithAccessibility));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionAddPaymentViewModel(@NotNull OrionPamPaymentMethodRepository orionPamPaymentMethodRepository, @NotNull OrionPamAddPaymentContentRepository orionPamAddPaymentContentRepository) {
        Intrinsics.checkNotNullParameter(orionPamPaymentMethodRepository, "orionPaymentRepo");
        Intrinsics.checkNotNullParameter(orionPamAddPaymentContentRepository, "paymentContentRepo");
        this.orionPaymentRepo = orionPamPaymentMethodRepository;
        this.screenContent = (OrionPamAddPaymentContent) com.disney.wdpro.ma.support.core.result.ResultKt.getData(orionPamAddPaymentContentRepository.getContent());
        this.addPaymentState = j4.i(emptyState(), (i4) null, 2, (Object) null);
        getAllItems();
    }

    private final AddPaymentState emptyState() {
        return new AddPaymentState(CollectionsKt.emptyList(), new TextWithAccessibility("forward", (String) null, 2, (DefaultConstructorMarker) null));
    }

    private final void getAllItems() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAddPaymentState(AddPaymentState addPaymentState) {
        this.addPaymentState.setValue(addPaymentState);
    }

    @NotNull
    public final AddPaymentState getAddPaymentState() {
        return (AddPaymentState) this.addPaymentState.getValue();
    }
}
