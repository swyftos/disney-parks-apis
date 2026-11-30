package fl;

import android.content.Context;
import cl.i;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProduct;
import com.disney.hkdlfulfillment.data.model.OrderDetailResponse;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0012\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00110\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00110\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lfl/c;", C4Constants.LogDomain.DEFAULT, "Lcl/i;", "remoteOrderDetailDataSource", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "loginTokenRepository", "Landroid/content/Context;", "applicationContext", "<init>", "(Lcl/i;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderDetailResponse", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "c", "(Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcl/i;", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "Landroid/content/Context;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailRepository.kt\ncom/disney/hkdlfulfillment/data/repo/OrderDetailRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1669#2,8:56\n1563#2:64\n1634#2,3:65\n1669#2,8:68\n1563#2:76\n1634#2,3:77\n*S KotlinDebug\n*F\n+ 1 OrderDetailRepository.kt\ncom/disney/hkdlfulfillment/data/repo/OrderDetailRepository\n*L\n33#1:56,8\n34#1:64\n34#1:65,3\n46#1:68,8\n47#1:76\n47#1:77,3\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final i remoteOrderDetailDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LoginTokenRepository loginTokenRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context applicationContext;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.repo.OrderDetailRepository", f = "OrderDetailRepository.kt", i = {0, 1, 1}, l = {19, 23}, m = "getOrderDetail", n = {WebPaymentActivity.INTENT_KEY_ORDER_ID, WebPaymentActivity.INTENT_KEY_ORDER_ID, C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c.this.b(null, this);
        }
    }

    @Inject
    public c(i iVar, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(iVar, "remoteOrderDetailDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteOrderDetailDataSource = iVar;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    public final Object a(OrderDetailResponse orderDetailResponse, Continuation<? super List<Pair<String, String>>> continuation) {
        List<FulfillmentOrderProduct> listK = orderDetailResponse.k();
        HashSet hashSet = new HashSet();
        ArrayList<FulfillmentOrderProduct> arrayList = new ArrayList();
        for (Object obj : listK) {
            if (hashSet.add(((FulfillmentOrderProduct) obj).getProductId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (FulfillmentOrderProduct fulfillmentOrderProduct : arrayList) {
            arrayList2.add(new Pair(fulfillmentOrderProduct.getProductName(), fulfillmentOrderProduct.getDetail().getCancelPolicyURL()));
        }
        return arrayList2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, Continuation<? super OrderDetailResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.n = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object profileA2SAccessToken = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            aVar.j = str;
            aVar.n = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, aVar);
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
        str = (String) aVar.j;
        ResultKt.throwOnFailure(profileA2SAccessToken);
        String str2 = (String) profileA2SAccessToken;
        if (str2 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        i iVar = this.remoteOrderDetailDataSource;
        aVar.j = SpillingKt.nullOutSpilledVariable(str);
        aVar.k = SpillingKt.nullOutSpilledVariable(str2);
        aVar.n = 2;
        Object objB = iVar.b(str2, str, aVar);
        return objB == coroutine_suspended ? coroutine_suspended : objB;
    }

    public final Object c(OrderDetailResponse orderDetailResponse, Continuation<? super List<Pair<String, String>>> continuation) {
        List<FulfillmentOrderProduct> listK = orderDetailResponse.k();
        HashSet hashSet = new HashSet();
        ArrayList<FulfillmentOrderProduct> arrayList = new ArrayList();
        for (Object obj : listK) {
            if (hashSet.add(((FulfillmentOrderProduct) obj).getProductId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (FulfillmentOrderProduct fulfillmentOrderProduct : arrayList) {
            arrayList2.add(new Pair(fulfillmentOrderProduct.getProductName(), fulfillmentOrderProduct.getDetail().getTncURL()));
        }
        return arrayList2;
    }
}
