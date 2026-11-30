package com.disney.wdpro.opp.dine.mvvm.promo.domain.repository;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.data.services.order.moo.MobileOrderApiClient;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsModule;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import oq.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;", "Loq/b;", "dispatcherProvider", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;", "mobileOrderApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Loq/b;Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", "fetchCurrentPromotions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loq/b;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/MobileOrderApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderPromotionsRepositoryImpl implements MobileOrderPromotionsRepository {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final MobileOrderApiClient mobileOrderApiClient;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl$fetchCurrentPromotions$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl", f = "MobileOrderPromotionsRepositoryImpl.kt", i = {}, l = {21}, m = "fetchCurrentPromotions", n = {}, s = {}, v = 1)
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
            return MobileOrderPromotionsRepositoryImpl.this.fetchCurrentPromotions(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl$fetchCurrentPromotions$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepositoryImpl$fetchCurrentPromotions$2", f = "MobileOrderPromotionsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super GuestPromotionsResponse>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileOrderPromotionsRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MobileOrderPromotionsRepositoryImpl.this.mobileOrderApiClient.getCurrentPromotions(a.a(MobileOrderPromotionsRepositoryImpl.this.authenticationManager));
        }

        public final Object invoke(p0 p0Var, Continuation<? super GuestPromotionsResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MobileOrderPromotionsRepositoryImpl(@Named(MobileOrderPromotionsModule.MO_PROMOTIONS_DISPATCHER_PROVIDER) @NotNull b bVar, @NotNull MobileOrderApiClient mobileOrderApiClient, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(mobileOrderApiClient, "mobileOrderApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.dispatcherProvider = bVar;
        this.mobileOrderApiClient = mobileOrderApiClient;
        this.authenticationManager = authenticationManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.promo.domain.repository.MobileOrderPromotionsRepository
    @Nullable
    public Object fetchCurrentPromotions(@NotNull Continuation<? super GuestPromotionsResponse> continuation) {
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
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            l0 l0VarIo = this.dispatcherProvider.io();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            objG = i.g(l0VarIo, anonymousClass2, anonymousClass1);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objG);
        }
        Intrinsics.checkNotNullExpressionValue(objG, "withContext(...)");
        return objG;
    }
}
