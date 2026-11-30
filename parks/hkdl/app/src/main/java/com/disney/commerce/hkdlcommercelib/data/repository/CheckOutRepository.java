package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteCheckOutDataSource;
import com.disney.commerce.hkdlcommercelib.domain.WebCoordinatorUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreationData;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.requests.OrderCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.responses.BasketCreateResponse;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/CheckOutRepository;", C4Constants.LogDomain.DEFAULT, "remoteCheckOutDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteCheckOutDataSource;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "applicationContext", "Landroid/content/Context;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteCheckOutDataSource;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", "createBasket", C4Constants.LogDomain.DEFAULT, "request", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;", "(Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", "Lcom/disney/commerce/hkdlcommercelib/models/requests/OrderCreateRequest;", "(Lcom/disney/commerce/hkdlcommercelib/models/requests/OrderCreateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CheckOutRepository {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final LoginTokenRepository loginTokenRepository;
    private final RemoteCheckOutDataSource remoteCheckOutDataSource;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository$createBasket$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository", f = "CheckOutRepository.kt", i = {0}, l = {20}, m = "createBasket", n = {"request"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckOutRepository.this.createBasket(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository$createOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository", f = "CheckOutRepository.kt", i = {0, 1, 1}, l = {26, 30}, m = "createOrder", n = {"request", "request", WebCoordinatorUseCase.KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C01731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01731(Continuation<? super C01731> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckOutRepository.this.createOrder(null, this);
        }
    }

    @Inject
    public CheckOutRepository(RemoteCheckOutDataSource remoteCheckOutDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(remoteCheckOutDataSource, "remoteCheckOutDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteCheckOutDataSource = remoteCheckOutDataSource;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createBasket(BasketCreateRequest basketCreateRequest, Continuation<? super String> continuation) throws NoWhenBranchMatchedException, CustomError {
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
        Object objCreateBasket = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateBasket);
            RemoteCheckOutDataSource remoteCheckOutDataSource = this.remoteCheckOutDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(basketCreateRequest);
            anonymousClass1.label = 1;
            objCreateBasket = remoteCheckOutDataSource.createBasket(basketCreateRequest, anonymousClass1);
            if (objCreateBasket == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateBasket);
        }
        return ((BasketCreateResponse) objCreateBasket).getBasketId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createOrder(OrderCreateRequest orderCreateRequest, Continuation<? super OrderCreationData> continuation) throws NoWhenBranchMatchedException, CustomError {
        C01731 c01731;
        if (continuation instanceof C01731) {
            c01731 = (C01731) continuation;
            int i = c01731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01731.label = i - Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(continuation);
            }
        } else {
            c01731 = new C01731(continuation);
        }
        Object profileA2SAccessToken = c01731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            c01731.L$0 = orderCreateRequest;
            c01731.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, c01731);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
            return profileA2SAccessToken;
        }
        orderCreateRequest = (OrderCreateRequest) c01731.L$0;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        String str = (String) profileA2SAccessToken;
        if (str == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        RemoteCheckOutDataSource remoteCheckOutDataSource = this.remoteCheckOutDataSource;
        c01731.L$0 = SpillingKt.nullOutSpilledVariable(orderCreateRequest);
        c01731.L$1 = SpillingKt.nullOutSpilledVariable(str);
        c01731.label = 2;
        Object objCreateOrder = remoteCheckOutDataSource.createOrder(str, orderCreateRequest, c01731);
        return objCreateOrder == coroutine_suspended ? coroutine_suspended : objCreateOrder;
    }
}
