package com.disney.commerce.hkdlcommercelib.features.mypurchase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.models.responses.BaseServiceListResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.repos.services.MyPurchaseService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/BaseServiceListResponse;", "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel$reduce$response$1", f = "MyPurchaseViewModel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class MyPurchaseViewModel$reduce$response$1 extends SuspendLambda implements Function1<Continuation<? super Response<BaseServiceListResponse<MyPurchaseResponse>>>, Object> {
    final /* synthetic */ String $token;
    int label;
    final /* synthetic */ MyPurchaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MyPurchaseViewModel$reduce$response$1(MyPurchaseViewModel myPurchaseViewModel, String str, Continuation<? super MyPurchaseViewModel$reduce$response$1> continuation) {
        super(1, continuation);
        this.this$0 = myPurchaseViewModel;
        this.$token = str;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MyPurchaseViewModel$reduce$response$1(this.this$0, this.$token, continuation);
    }

    public final Object invokeSuspend(Object obj) {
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
        MyPurchaseService myPurchase = CommerceXKt.commerceService(this.this$0).getMyPurchase();
        String str = this.$token;
        this.label = 1;
        Object objPurchaseList = myPurchase.purchaseList(str, this);
        return objPurchaseList == coroutine_suspended ? coroutine_suspended : objPurchaseList;
    }

    public final Object invoke(Continuation<? super Response<BaseServiceListResponse<MyPurchaseResponse>>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
