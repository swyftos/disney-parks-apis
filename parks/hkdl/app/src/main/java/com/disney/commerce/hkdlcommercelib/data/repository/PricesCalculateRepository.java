package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemotePricesCalculateDataSource;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.PricesCalculateProduct;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.VoucherRequest;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import java.util.List;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/PricesCalculateRepository;", C4Constants.LogDomain.DEFAULT, "remotePricesCalculateDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemotePricesCalculateDataSource;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "applicationContext", "Landroid/content/Context;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemotePricesCalculateDataSource;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", "pricesCalculate", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "productList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/PricesCalculateProduct;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/VoucherRequest;", "card", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "(Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PricesCalculateRepository {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final LoginTokenRepository loginTokenRepository;
    private final RemotePricesCalculateDataSource remotePricesCalculateDataSource;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.PricesCalculateRepository$pricesCalculate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.PricesCalculateRepository", f = "PricesCalculateRepository.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {25, 29}, m = "pricesCalculate", n = {"productList", "vouchers", "card", "productList", "vouchers", "card", C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PricesCalculateRepository.this.pricesCalculate(null, null, null, this);
        }
    }

    @Inject
    public PricesCalculateRepository(RemotePricesCalculateDataSource remotePricesCalculateDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(remotePricesCalculateDataSource, "remotePricesCalculateDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remotePricesCalculateDataSource = remotePricesCalculateDataSource;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object pricesCalculate(List<PricesCalculateProduct> list, List<VoucherRequest> list2, CardResponse cardResponse, Continuation<? super PricesCalculateData> continuation) throws NoWhenBranchMatchedException, CustomError {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object profileA2SAccessToken = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            anonymousClass2.L$0 = list;
            anonymousClass2.L$1 = list2;
            anonymousClass2.L$2 = cardResponse;
            anonymousClass2.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, anonymousClass2);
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
        cardResponse = (CardResponse) anonymousClass2.L$2;
        list2 = (List) anonymousClass2.L$1;
        list = (List) anonymousClass2.L$0;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        List<PricesCalculateProduct> list3 = list;
        List<VoucherRequest> list4 = list2;
        CardResponse cardResponse2 = cardResponse;
        String str = (String) profileA2SAccessToken;
        if (str == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        RemotePricesCalculateDataSource remotePricesCalculateDataSource = this.remotePricesCalculateDataSource;
        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(list3);
        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(list4);
        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(cardResponse2);
        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(str);
        anonymousClass2.label = 2;
        Object objPricesCalculate = remotePricesCalculateDataSource.pricesCalculate(str, list3, list4, cardResponse2, anonymousClass2);
        return objPricesCalculate == coroutine_suspended ? coroutine_suspended : objPricesCalculate;
    }
}
