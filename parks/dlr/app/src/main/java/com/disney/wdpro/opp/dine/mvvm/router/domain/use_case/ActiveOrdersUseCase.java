package com.disney.wdpro.opp.dine.mvvm.router.domain.use_case;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.MobileOrderRouterRepository;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.entity.FetchOrdersWrapper;
import com.disney.wdpro.opp.dine.mvvm.router.domain.repository.entity.ShortOrder;
import com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.entity.ActiveOrderResultWrapper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.FetchFoodPodPickupQrUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.util.OppOrderUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0086B¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "repository", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepository;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/router/domain/repository/MobileOrderRouterRepository;)V", "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/entity/ActiveOrderResultWrapper;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActiveOrdersUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActiveOrdersUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1761#2,3:27\n*S KotlinDebug\n*F\n+ 1 ActiveOrdersUseCase.kt\ncom/disney/wdpro/opp/dine/mvvm/router/domain/use_case/ActiveOrdersUseCase\n*L\n17#1:27,3\n*E\n"})
public final class ActiveOrdersUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderRouterRepository repository;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.ActiveOrdersUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.router.domain.use_case.ActiveOrdersUseCase", f = "ActiveOrdersUseCase.kt", i = {}, l = {FetchFoodPodPickupQrUseCaseImpl.MIN_TTL_SECONDS}, m = "invoke", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActiveOrdersUseCase.this.invoke(this);
        }
    }

    @Inject
    public ActiveOrdersUseCase(@NotNull MobileOrderRouterRepository mobileOrderRouterRepository) {
        Intrinsics.checkNotNullParameter(mobileOrderRouterRepository, "repository");
        this.repository = mobileOrderRouterRepository;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object invoke(@NotNull Continuation<? super ActiveOrderResultWrapper> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFetchOrders = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchOrders);
            MobileOrderRouterRepository mobileOrderRouterRepository = this.repository;
            anonymousClass1.label = 1;
            objFetchOrders = mobileOrderRouterRepository.fetchOrders(anonymousClass1);
            if (objFetchOrders == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFetchOrders);
        }
        FetchOrdersWrapper fetchOrdersWrapper = (FetchOrdersWrapper) objFetchOrders;
        List<ShortOrder> orders = fetchOrdersWrapper.getOrders();
        if ((orders instanceof Collection) && orders.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = orders.iterator();
            while (it.hasNext()) {
                if (!OppOrderUtils.isOrderInFinalizedState(((ShortOrder) it.next()).getOrderState())) {
                }
            }
            z = false;
        }
        return new ActiveOrderResultWrapper(z, fetchOrdersWrapper.getError());
    }
}
