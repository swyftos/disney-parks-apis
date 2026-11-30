package il;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.model.OnePlatformMobileOrder;
import com.disney.hkdlcore.data.model.OnePlatformProjectRalph;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlfulfillment.data.model.FulfillmentImage;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderCharge;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderDiscount;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProduct;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProductDetails;
import com.disney.hkdlfulfillment.data.model.FulfillmentOrderProductItem;
import com.disney.hkdlfulfillment.data.model.FulfillmentQRCode;
import com.disney.hkdlfulfillment.data.model.OrderDetailResponse;
import com.disney.hkdlfulfillment.data.model.OrderStatus;
import com.disney.hkdluilib.view.labelcontent.LabelContentDisplayModel;
import com.disney.hkdluilib.view.labelcontent.LabelContentListDisplayModel;
import com.disney.hkdluilib.view.noticebar.NoticeBarDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import jl.OrderDetailModel;
import jl.OrderProduct;
import jl.OrderProductDetails;
import jl.OrderProductItem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J6\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00170\u00162\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J6\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00170\u00162\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001a\u0010\u0019Jt\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00122\u001a\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00170\u00162\u001a\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00170\u00162\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0082@¢\u0006\u0004\b$\u0010%J2\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00162\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020*2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0016¢\u0006\u0004\b.\u0010/J<\u00100\u001a\u00020#2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b0\u00101J \u00102\u001a\u0004\u0018\u00010\u0010*\u00020\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010<¨\u0006="}, d2 = {"Lil/q;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "Lil/a0;", "translationUseCase", "Lfl/g;", "profileSessionRepository", "Lfl/c;", "orderDetailRepository", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lil/a0;Lfl/g;Lfl/c;)V", "Lkotlin/coroutines/CoroutineContext;", "dispatcher", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "g", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orderDetailResponse", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "o", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", C4Constants.LogDomain.DEFAULT, "decimalPlace", "tncList", "cancelPolicyList", "Ljs/m;", "facilityRepository", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "hkdlCommonResourceManager", "Ljl/f;", "k", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Integer;Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;Ljava/util/List;Ljava/util/List;Ljs/m;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "m", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeCode", C4Constants.LogDomain.DEFAULT, "s", "(Ljava/lang/String;)Z", "storeCodes", "t", "(Ljava/util/List;)Z", "i", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/String;Ljava/lang/Integer;Ljs/m;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "c", "Lil/a0;", "d", "Lfl/g;", "Lfl/c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nOrderDetailUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,410:1\n1761#2,3:411\n*S KotlinDebug\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase\n*L\n53#1:411,3\n*E\n"})
public final class q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final UiConfigUseCase uiConfigUseCase;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final fl.g profileSessionRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final fl.c orderDetailRepository;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderCancelPolicyList$2", f = "OrderDetailUseCase.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int j;
        final /* synthetic */ OrderDetailResponse l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(OrderDetailResponse orderDetailResponse, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = orderDetailResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new a(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            fl.c cVar = q.this.orderDetailRepository;
            OrderDetailResponse orderDetailResponse = this.l;
            this.j = 1;
            Object objA = cVar.a(orderDetailResponse, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<Pair<String, String>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/hkdlfulfillment/data/model/OrderDetailResponse;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderDetail$2", f = "OrderDetailUseCase.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super OrderDetailResponse>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.l = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new b(this.l, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, CustomError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            fl.c cVar = q.this.orderDetailRepository;
            String str = this.l;
            this.j = 1;
            Object objB = cVar.b(str, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object invoke(p0 p0Var, Continuation<? super OrderDetailResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljl/f;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljl/f;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderDetailDisplayModel$2", f = "OrderDetailUseCase.kt", i = {1, 2, 3}, l = {63, 67, 68, 64}, m = "invokeSuspend", n = {"response", "response", "response"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super OrderDetailModel>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        int o;
        final /* synthetic */ String q;
        final /* synthetic */ Integer r;
        final /* synthetic */ js.m s;
        final /* synthetic */ HKDLCommonResourceManager t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Integer num, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = str;
            this.r = num;
            this.s = mVar;
            this.t = hKDLCommonResourceManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new c(this.q, this.r, this.s, this.t, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:29:0x00dc A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            Object objH;
            OrderDetailResponse orderDetailResponse;
            Integer num;
            Object objP;
            q qVar;
            OrderDetailResponse orderDetailResponse2;
            List list;
            Object objF;
            OrderDetailResponse orderDetailResponse3;
            OrderDetailResponse orderDetailResponse4;
            Integer num2;
            List list2;
            Object objL;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                q qVar2 = q.this;
                String str = this.q;
                this.o = 1;
                objH = q.h(qVar2, null, str, this, 1, null);
                if (objH != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objH = obj;
            } else {
                if (i == 2) {
                    OrderDetailResponse orderDetailResponse5 = (OrderDetailResponse) this.m;
                    Integer num3 = (Integer) this.l;
                    q qVar3 = (q) this.k;
                    OrderDetailResponse orderDetailResponse6 = (OrderDetailResponse) this.j;
                    ResultKt.throwOnFailure(obj);
                    orderDetailResponse2 = orderDetailResponse5;
                    num = num3;
                    qVar = qVar3;
                    orderDetailResponse = orderDetailResponse6;
                    objP = obj;
                    list = (List) objP;
                    q qVar4 = q.this;
                    this.j = SpillingKt.nullOutSpilledVariable(orderDetailResponse);
                    this.k = qVar;
                    this.l = num;
                    this.m = orderDetailResponse2;
                    this.n = list;
                    this.o = 3;
                    objF = q.f(qVar4, null, orderDetailResponse, this, 1, null);
                    if (objF != coroutine_suspended) {
                        orderDetailResponse3 = orderDetailResponse;
                        orderDetailResponse4 = orderDetailResponse2;
                        num2 = num;
                        list2 = list;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                List list3 = (List) this.n;
                orderDetailResponse4 = (OrderDetailResponse) this.m;
                num2 = (Integer) this.l;
                q qVar5 = (q) this.k;
                orderDetailResponse3 = (OrderDetailResponse) this.j;
                ResultKt.throwOnFailure(obj);
                qVar = qVar5;
                list2 = list3;
                objF = obj;
            }
            List list4 = (List) objF;
            js.m mVar = this.s;
            HKDLCommonResourceManager hKDLCommonResourceManager = this.t;
            this.j = SpillingKt.nullOutSpilledVariable(orderDetailResponse3);
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.o = 4;
            objL = q.l(qVar, null, num2, orderDetailResponse4, list2, list4, mVar, hKDLCommonResourceManager, this, 1, null);
            if (objL != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objL;
            orderDetailResponse = (OrderDetailResponse) objH;
            q qVar6 = q.this;
            num = this.r;
            this.j = orderDetailResponse;
            this.k = qVar6;
            this.l = num;
            this.m = orderDetailResponse;
            this.o = 2;
            objP = q.p(qVar6, null, orderDetailResponse, this, 1, null);
            if (objP != coroutine_suspended) {
                qVar = qVar6;
                orderDetailResponse2 = orderDetailResponse;
                list = (List) objP;
                q qVar7 = q.this;
                this.j = SpillingKt.nullOutSpilledVariable(orderDetailResponse);
                this.k = qVar;
                this.l = num;
                this.m = orderDetailResponse2;
                this.n = list;
                this.o = 3;
                objF = q.f(qVar7, null, orderDetailResponse, this, 1, null);
                if (objF != coroutine_suspended) {
                    orderDetailResponse3 = orderDetailResponse;
                    orderDetailResponse4 = orderDetailResponse2;
                    num2 = num;
                    list2 = list;
                    List list5 = (List) objF;
                    js.m mVar2 = this.s;
                    HKDLCommonResourceManager hKDLCommonResourceManager2 = this.t;
                    this.j = SpillingKt.nullOutSpilledVariable(orderDetailResponse3);
                    this.k = null;
                    this.l = null;
                    this.m = null;
                    this.n = null;
                    this.o = 4;
                    objL = q.l(qVar, null, num2, orderDetailResponse4, list2, list5, mVar2, hKDLCommonResourceManager2, this, 1, null);
                    if (objL != coroutine_suspended) {
                        return objL;
                    }
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super OrderDetailModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljl/f;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljl/f;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderDetailModel$2", f = "OrderDetailUseCase.kt", i = {0, 1, 1}, l = {117, 120}, m = "invokeSuspend", n = {"storeCodesFromConfig", "storeCodesFromConfig", "storeCode"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nOrderDetailUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase$getOrderDetailModel$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1563#2:411\n1634#2,2:412\n1563#2:414\n1634#2,3:415\n1636#2:418\n1617#2,9:419\n1869#2:428\n1870#2:430\n1626#2:431\n1617#2,9:432\n1869#2:441\n1870#2:443\n1626#2:444\n1#3:429\n1#3:442\n*S KotlinDebug\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase$getOrderDetailModel$2\n*L\n223#1:411\n223#1:412,2\n259#1:414\n259#1:415,3\n223#1:418\n294#1:419,9\n294#1:428\n294#1:430\n294#1:431\n308#1:432,9\n308#1:441\n308#1:443\n308#1:444\n294#1:429\n308#1:442\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super OrderDetailModel>, Object> {
        Object j;
        Object k;
        int l;
        final /* synthetic */ OrderDetailResponse n;
        final /* synthetic */ Integer o;
        final /* synthetic */ List<Pair<String, String>> p;
        final /* synthetic */ List<Pair<String, String>> q;
        final /* synthetic */ js.m r;
        final /* synthetic */ HKDLCommonResourceManager s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(OrderDetailResponse orderDetailResponse, Integer num, List<Pair<String, String>> list, List<Pair<String, String>> list2, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super d> continuation) {
            super(2, continuation);
            this.n = orderDetailResponse;
            this.o = num;
            this.p = list;
            this.q = list2;
            this.r = mVar;
            this.s = hKDLCommonResourceManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new d(this.n, this.o, this.p, this.q, this.r, this.s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:107:0x05e4  */
        /* JADX WARN: Code duplicated, block: B:114:0x0533 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:117:0x05b5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x008f  */
        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:34:0x016b  */
        /* JADX WARN: Code duplicated, block: B:37:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:43:0x026a  */
        /* JADX WARN: Code duplicated, block: B:46:0x027e  */
        /* JADX WARN: Code duplicated, block: B:47:0x0281  */
        /* JADX WARN: Code duplicated, block: B:50:0x0295  */
        /* JADX WARN: Code duplicated, block: B:51:0x0298  */
        /* JADX WARN: Code duplicated, block: B:55:0x0309  */
        /* JADX WARN: Code duplicated, block: B:57:0x0333  */
        /* JADX WARN: Code duplicated, block: B:58:0x0336  */
        /* JADX WARN: Code duplicated, block: B:60:0x033a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0361  */
        /* JADX WARN: Code duplicated, block: B:69:0x036b  */
        /* JADX WARN: Code duplicated, block: B:73:0x03d3 A[LOOP:1: B:71:0x03cd->B:73:0x03d3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x048e  */
        /* JADX WARN: Code duplicated, block: B:84:0x04f7  */
        /* JADX WARN: Code duplicated, block: B:86:0x0517  */
        /* JADX WARN: Code duplicated, block: B:87:0x0529  */
        /* JADX WARN: Code duplicated, block: B:89:0x0530  */
        /* JADX WARN: Code duplicated, block: B:94:0x057d  */
        /* JADX WARN: Code duplicated, block: B:96:0x0599  */
        /* JADX WARN: Code duplicated, block: B:97:0x05ab  */
        /* JADX WARN: Code duplicated, block: B:99:0x05b2  */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x036b, please report this as an issue */
        public final Object invokeSuspend(Object obj) {
            List<String> storeCodes;
            Object objR;
            OnePlatformMobileOrder mobileOrder;
            String str;
            Object objN;
            List<String> list;
            String strH;
            List listMutableListOf;
            String galaxyOrderId;
            String orderCode;
            String strA;
            NoticeBarDisplayModel noticeBarDisplayModel;
            String strA2;
            String str2;
            String strA3;
            String str3;
            String orderId;
            String orderCode2;
            js.m mVar;
            HKDLCommonResourceManager hKDLCommonResourceManager;
            Integer num;
            boolean z;
            q qVar;
            List<String> list2;
            ArrayList arrayList;
            Iterator it;
            String referenceNo;
            Date createdDatetime;
            FulfillmentQRCode qrCode;
            String png;
            q qVar2;
            ArrayList arrayList2;
            Iterator<T> it2;
            String strA4;
            q qVar3;
            ArrayList arrayList3;
            Iterator it3;
            boolean z2;
            String str4;
            String str5;
            Triple triple;
            String str6;
            String str7;
            Triple triple2;
            FulfillmentImage images;
            String strA5;
            String strB;
            String str8;
            String str9;
            String str10;
            ArrayList arrayList4;
            boolean z3;
            FulfillmentOrderProduct fulfillmentOrderProduct;
            Date validUntil;
            d dVar = this;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = dVar.l;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformUiConfig uiConfig = q.this.uiConfigUseCase.getUiConfig();
                storeCodes = (uiConfig == null || (mobileOrder = uiConfig.getMobileOrder()) == null) ? null : mobileOrder.getStoreCodes();
                q qVar4 = q.this;
                OrderDetailResponse orderDetailResponse = dVar.n;
                dVar.j = storeCodes;
                dVar.l = 1;
                objR = q.r(qVar4, orderDetailResponse, null, dVar, 1, null);
                if (objR != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                List<String> list3 = (List) dVar.j;
                ResultKt.throwOnFailure(obj);
                storeCodes = list3;
                objR = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str11 = (String) dVar.k;
                list = (List) dVar.j;
                ResultKt.throwOnFailure(obj);
                str = str11;
                objN = obj;
            }
            List list4 = (List) objN;
            if (dVar.n.k().isEmpty()) {
                strH = null;
            } else {
                fulfillmentOrderProduct = (FulfillmentOrderProduct) CollectionsKt.firstOrNull(dVar.n.k());
                if (fulfillmentOrderProduct != null) {
                    validUntil = fulfillmentOrderProduct.getValidUntil();
                } else {
                    validUntil = null;
                }
                if (validUntil != null) {
                    strH = kl.g.h(validUntil);
                } else {
                    strH = null;
                }
            }
            listMutableListOf = CollectionsKt.mutableListOf(new LabelContentDisplayModel[]{new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_NAME.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_NAME_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.contactinfo.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getLastName() + " " + dVar.n.getFirstName(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null), new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_EMAIL.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_EMAIL_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.email.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getEmail(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null), new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_TXN_ID.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_TXN_ID_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.transaction_id.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getReferenceNo(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)});
            galaxyOrderId = dVar.n.getGalaxyOrderId();
            if (galaxyOrderId != null) {
                Boxing.boxBoolean(listMutableListOf.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_ID.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_ID_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.galaxyorderid.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, galaxyOrderId, 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)));
            }
            orderCode = dVar.n.getOrderCode();
            if (orderCode != null) {
                Boxing.boxBoolean(listMutableListOf.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_CODE.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_CODE_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.galaxyrefno.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, orderCode, 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)));
            }
            strA = q.this.translationUseCase.a("store_confirm.text.alert_msg.text");
            if (!StringsKt.isBlank(strA) || Intrinsics.areEqual(strA, "store_confirm.text.alert_msg.text")) {
                noticeBarDisplayModel = null;
            } else {
                noticeBarDisplayModel = new NoticeBarDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_STATUS_LBL_ALERT.getValue(), (String) null, (String) null, (String) null, (String) null, ViewKt.getDrawableOrNull(q.this.applicationContext, zk.b.b), Boxing.boxInt(R.color.hyperion_violet_200), (String) null, strA, (CharSequence) null, (CharSequence) null, (CharSequence) null, (Integer) null, R.dimen.font_size_14, 0, R.font.twdc_font_heavy, 0, 0, 0, 0, 0, 0, 8305981, (DefaultConstructorMarker) null);
            }
            strA2 = q.this.translationUseCase.a("store_confirm_bottom.title.note.text");
            if (Intrinsics.areEqual(strA2, "store_confirm_bottom.title.note.text")) {
                str2 = null;
            } else {
                str2 = strA2;
            }
            strA3 = q.this.translationUseCase.a("store_confirm_bottom.text.note.text");
            if (Intrinsics.areEqual(strA3, "store_confirm_bottom.text.note.text")) {
                str3 = null;
            } else {
                str3 = strA3;
            }
            String salesChannel = dVar.n.getSalesChannel();
            orderId = dVar.n.getOrderId();
            orderCode2 = dVar.n.getOrderCode();
            String galaxyOrderId2 = dVar.n.getGalaxyOrderId();
            OrderStatus status = dVar.n.getStatus();
            String strT = kl.g.t(dVar.n.getPrice(), dVar.o);
            int itemCount = dVar.n.getItemCount();
            String firstName = dVar.n.getFirstName();
            String lastName = dVar.n.getLastName();
            String email = dVar.n.getEmail();
            List<FulfillmentOrderProduct> listK = dVar.n.k();
            mVar = dVar.r;
            hKDLCommonResourceManager = dVar.s;
            num = dVar.o;
            z = true;
            qVar = q.this;
            list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listK, 10));
            it = listK.iterator();
            while (it.hasNext()) {
                FulfillmentOrderProduct fulfillmentOrderProduct2 = (FulfillmentOrderProduct) it.next();
                tl.g.Companion aVar = tl.g.INSTANCE;
                Iterator it4 = it;
                strA5 = aVar.a(fulfillmentOrderProduct2.getDetail().c());
                strB = aVar.b(fulfillmentOrderProduct2.getDetail().c(), mVar, hKDLCommonResourceManager);
                if (ya.m.b(strA5)) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                }
                if (strA5 != null) {
                    str9 = orderId;
                    str10 = orderCode2;
                    z3 = z;
                    if ((!StringsKt.isBlank(strA5)) == z3 && strB != null && (StringsKt.isBlank(strB) ^ z3) == z3) {
                        str8 = str8 + " ";
                    }
                } else {
                    str8 = strA5;
                    str9 = orderId;
                    str10 = orderCode2;
                }
                str8 = strA5;
                if (ya.m.b(strB)) {
                    str8 = str8 + strB;
                }
                String str12 = str8;
                String id = fulfillmentOrderProduct2.getId();
                String productCode = fulfillmentOrderProduct2.getProductCode();
                String productId = fulfillmentOrderProduct2.getProductId();
                String productType = fulfillmentOrderProduct2.getProductType();
                String productSubType = fulfillmentOrderProduct2.getProductSubType();
                String productName = fulfillmentOrderProduct2.getProductName();
                String productDescription = fulfillmentOrderProduct2.getProductDescription();
                String thumbnailUrl = fulfillmentOrderProduct2.getThumbnailUrl();
                Date validFrom = fulfillmentOrderProduct2.getValidFrom();
                Date validUntil2 = fulfillmentOrderProduct2.getValidUntil();
                int quantity = fulfillmentOrderProduct2.getQuantity();
                double unitPrice = fulfillmentOrderProduct2.getUnitPrice();
                String strT2 = kl.g.t(fulfillmentOrderProduct2.getTotalPrice(), num);
                List<FulfillmentOrderProductItem> listC = fulfillmentOrderProduct2.getDetail().c();
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
                for (FulfillmentOrderProductItem fulfillmentOrderProductItem : listC) {
                    arrayList4.add(new OrderProductItem(fulfillmentOrderProductItem.getProductType(), fulfillmentOrderProductItem.getProductSubType(), fulfillmentOrderProductItem.getItemName(), fulfillmentOrderProductItem.getProductCode(), fulfillmentOrderProductItem.getUnitPriceAdjustment(), fulfillmentOrderProductItem.getIsOptional()));
                }
                arrayList.add(new OrderProduct(id, productCode, productId, productType, productSubType, productName, productDescription, thumbnailUrl, validFrom, validUntil2, quantity, unitPrice, strT2, new OrderProductDetails(arrayList4, fulfillmentOrderProduct2.getDetail().getPoiCode(), fulfillmentOrderProduct2.getDetail().getTicketAlias()), str12, qVar.s(fulfillmentOrderProduct2.getDetail().getPoiCode())));
                it = it4;
                orderId = str9;
                orderCode2 = str10;
                z = true;
            }
            String str13 = orderId;
            String str14 = orderCode2;
            referenceNo = dVar.n.getReferenceNo();
            createdDatetime = dVar.n.getCreatedDatetime();
            String strA6 = q.this.translationUseCase.a("page_confirm.text.redeem_poi.text");
            String strA7 = q.this.translationUseCase.a("store_listing.title.storename.text");
            String str15 = q.this.translationUseCase.a("detail.label.valid_till.text") + " " + strH;
            qrCode = dVar.n.getQrCode();
            if (qrCode != null || (images = qrCode.getImages()) == null) {
                png = null;
            } else {
                png = images.getPng();
            }
            LabelContentListDisplayModel labelContentListDisplayModel = new LabelContentListDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE.getValue(), list4, (Function1) null, R.dimen.zero_dimen, 9, (DefaultConstructorMarker) null);
            LabelContentListDisplayModel labelContentListDisplayModel2 = new LabelContentListDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT.getValue(), listMutableListOf, (Function1) null, 0, 25, (DefaultConstructorMarker) null);
            String strA8 = q.this.translationUseCase.a("product.title.tnc.text");
            Drawable drawableOrNull = ViewKt.getDrawableOrNull(q.this.applicationContext, R.drawable.next);
            String strA9 = q.this.translationUseCase.a("page_header.title.products_tnc.text");
            List<Pair<String, String>> list5 = dVar.p;
            qVar2 = q.this;
            arrayList2 = new ArrayList();
            it2 = list5.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                ArrayList arrayList5 = arrayList;
                str6 = (String) pair.component1();
                String str16 = png;
                str7 = (String) pair.component2();
                if (ya.m.b(str7)) {
                    triple2 = new Triple(qVar2.translationUseCase.a("product.title.tnc.text"), str6, str7);
                } else {
                    triple2 = null;
                }
                if (triple2 != null) {
                    arrayList2.add(triple2);
                }
                png = str16;
                arrayList = arrayList5;
                referenceNo = referenceNo;
                createdDatetime = createdDatetime;
            }
            ArrayList arrayList6 = arrayList;
            String str17 = png;
            String str18 = referenceNo;
            Date date = createdDatetime;
            strA4 = q.this.translationUseCase.a("product.title.cancel_policy.text");
            Drawable drawableOrNull2 = ViewKt.getDrawableOrNull(q.this.applicationContext, R.drawable.next);
            String strA10 = q.this.translationUseCase.a("page_header.title.products_cancel_policy.text");
            List<Pair<String, String>> list6 = dVar.q;
            qVar3 = q.this;
            arrayList3 = new ArrayList();
            for (it3 = list6.iterator(); it3.hasNext(); it3 = it3) {
                Pair pair2 = (Pair) it3.next();
                ArrayList arrayList7 = arrayList2;
                str4 = (String) pair2.component1();
                str5 = (String) pair2.component2();
                if (ya.m.b(str5)) {
                    triple = new Triple(qVar3.translationUseCase.a("product.title.cancel_policy.text"), str4, str5);
                } else {
                    triple = null;
                }
                if (triple != null) {
                    arrayList3.add(triple);
                }
                strA4 = strA4;
                arrayList2 = arrayList7;
            }
            ArrayList arrayList8 = arrayList2;
            String str19 = strA4;
            List<FulfillmentOrderDiscount> listC2 = dVar.n.c();
            double originalPrice = dVar.n.getOriginalPrice();
            if (list2 == null && CollectionsKt.contains(list2, str)) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new OrderDetailModel(salesChannel, str13, str14, galaxyOrderId2, status, strT, itemCount, firstName, lastName, email, arrayList6, str18, date, noticeBarDisplayModel, str17, str15, strA6, strA7, labelContentListDisplayModel, labelContentListDisplayModel2, strA8, drawableOrNull, strA9, arrayList8, str19, drawableOrNull2, strA10, arrayList3, str2, str3, listC2, originalPrice, z2, str);
            str = (String) objR;
            q qVar5 = q.this;
            OrderDetailResponse orderDetailResponse2 = dVar.n;
            Integer num2 = dVar.o;
            dVar.j = storeCodes;
            dVar.k = str;
            dVar.l = 2;
            objN = q.n(qVar5, null, orderDetailResponse2, num2, this, 1, null);
            dVar = this;
            if (objN != coroutine_suspended) {
                list = storeCodes;
                List list7 = (List) objN;
                if (dVar.n.k().isEmpty()) {
                    strH = null;
                } else {
                    fulfillmentOrderProduct = (FulfillmentOrderProduct) CollectionsKt.firstOrNull(dVar.n.k());
                    if (fulfillmentOrderProduct != null) {
                        validUntil = fulfillmentOrderProduct.getValidUntil();
                    } else {
                        validUntil = null;
                    }
                    if (validUntil != null) {
                        strH = kl.g.h(validUntil);
                    } else {
                        strH = null;
                    }
                }
                listMutableListOf = CollectionsKt.mutableListOf(new LabelContentDisplayModel[]{new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_NAME.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_NAME_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.contactinfo.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getLastName() + " " + dVar.n.getFirstName(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null), new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_EMAIL.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_CONTACT_EMAIL_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.email.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getEmail(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null), new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_TXN_ID.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_TXN_ID_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.transaction_id.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, dVar.n.getReferenceNo(), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)});
                galaxyOrderId = dVar.n.getGalaxyOrderId();
                if (galaxyOrderId != null) {
                    Boxing.boxBoolean(listMutableListOf.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_ID.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_ID_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.galaxyorderid.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, galaxyOrderId, 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)));
                }
                orderCode = dVar.n.getOrderCode();
                if (orderCode != null) {
                    Boxing.boxBoolean(listMutableListOf.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_CODE.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT_LBL_GALAXY_ORDER_CODE_VALUE.getValue(), (Function0) null, q.this.translationUseCase.a("order_summary.label.galaxyrefno.text"), (Drawable) null, 0, 0, j70.c.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, orderCode, 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null)));
                }
                strA = q.this.translationUseCase.a("store_confirm.text.alert_msg.text");
                if (StringsKt.isBlank(strA)) {
                    noticeBarDisplayModel = null;
                } else {
                    noticeBarDisplayModel = null;
                }
                strA2 = q.this.translationUseCase.a("store_confirm_bottom.title.note.text");
                if (Intrinsics.areEqual(strA2, "store_confirm_bottom.title.note.text")) {
                    str2 = null;
                } else {
                    str2 = strA2;
                }
                strA3 = q.this.translationUseCase.a("store_confirm_bottom.text.note.text");
                if (Intrinsics.areEqual(strA3, "store_confirm_bottom.text.note.text")) {
                    str3 = null;
                } else {
                    str3 = strA3;
                }
                String salesChannel2 = dVar.n.getSalesChannel();
                orderId = dVar.n.getOrderId();
                orderCode2 = dVar.n.getOrderCode();
                String galaxyOrderId3 = dVar.n.getGalaxyOrderId();
                OrderStatus status2 = dVar.n.getStatus();
                String strT3 = kl.g.t(dVar.n.getPrice(), dVar.o);
                int itemCount2 = dVar.n.getItemCount();
                String firstName2 = dVar.n.getFirstName();
                String lastName2 = dVar.n.getLastName();
                String email2 = dVar.n.getEmail();
                List<FulfillmentOrderProduct> listK2 = dVar.n.k();
                mVar = dVar.r;
                hKDLCommonResourceManager = dVar.s;
                num = dVar.o;
                z = true;
                qVar = q.this;
                list2 = list;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listK2, 10));
                it = listK2.iterator();
                while (it.hasNext()) {
                    FulfillmentOrderProduct fulfillmentOrderProduct3 = (FulfillmentOrderProduct) it.next();
                    tl.g.Companion aVar2 = tl.g.INSTANCE;
                    Iterator it5 = it;
                    strA5 = aVar2.a(fulfillmentOrderProduct3.getDetail().c());
                    strB = aVar2.b(fulfillmentOrderProduct3.getDetail().c(), mVar, hKDLCommonResourceManager);
                    if (ya.m.b(strA5)) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    }
                    if (strA5 != null) {
                        str9 = orderId;
                        str10 = orderCode2;
                        z3 = z;
                        if ((!StringsKt.isBlank(strA5)) == z3) {
                            str8 = str8 + " ";
                        }
                    } else {
                        str8 = strA5;
                        str9 = orderId;
                        str10 = orderCode2;
                    }
                    str8 = strA5;
                    if (ya.m.b(strB)) {
                        str8 = str8 + strB;
                    }
                    String str110 = str8;
                    String id2 = fulfillmentOrderProduct3.getId();
                    String productCode2 = fulfillmentOrderProduct3.getProductCode();
                    String productId2 = fulfillmentOrderProduct3.getProductId();
                    String productType2 = fulfillmentOrderProduct3.getProductType();
                    String productSubType2 = fulfillmentOrderProduct3.getProductSubType();
                    String productName2 = fulfillmentOrderProduct3.getProductName();
                    String productDescription2 = fulfillmentOrderProduct3.getProductDescription();
                    String thumbnailUrl2 = fulfillmentOrderProduct3.getThumbnailUrl();
                    Date validFrom2 = fulfillmentOrderProduct3.getValidFrom();
                    Date validUntil3 = fulfillmentOrderProduct3.getValidUntil();
                    int quantity2 = fulfillmentOrderProduct3.getQuantity();
                    double unitPrice2 = fulfillmentOrderProduct3.getUnitPrice();
                    String strT4 = kl.g.t(fulfillmentOrderProduct3.getTotalPrice(), num);
                    List<FulfillmentOrderProductItem> listC3 = fulfillmentOrderProduct3.getDetail().c();
                    arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC3, 10));
                    while (r4.hasNext()) {
                        arrayList4.add(new OrderProductItem(fulfillmentOrderProductItem.getProductType(), fulfillmentOrderProductItem.getProductSubType(), fulfillmentOrderProductItem.getItemName(), fulfillmentOrderProductItem.getProductCode(), fulfillmentOrderProductItem.getUnitPriceAdjustment(), fulfillmentOrderProductItem.getIsOptional()));
                    }
                    arrayList.add(new OrderProduct(id2, productCode2, productId2, productType2, productSubType2, productName2, productDescription2, thumbnailUrl2, validFrom2, validUntil3, quantity2, unitPrice2, strT4, new OrderProductDetails(arrayList4, fulfillmentOrderProduct3.getDetail().getPoiCode(), fulfillmentOrderProduct3.getDetail().getTicketAlias()), str110, qVar.s(fulfillmentOrderProduct3.getDetail().getPoiCode())));
                    it = it5;
                    orderId = str9;
                    orderCode2 = str10;
                    z = true;
                }
                String str111 = orderId;
                String str112 = orderCode2;
                referenceNo = dVar.n.getReferenceNo();
                createdDatetime = dVar.n.getCreatedDatetime();
                String strA11 = q.this.translationUseCase.a("page_confirm.text.redeem_poi.text");
                String strA12 = q.this.translationUseCase.a("store_listing.title.storename.text");
                String str113 = q.this.translationUseCase.a("detail.label.valid_till.text") + " " + strH;
                qrCode = dVar.n.getQrCode();
                if (qrCode != null) {
                    png = null;
                } else {
                    png = null;
                }
                LabelContentListDisplayModel labelContentListDisplayModel3 = new LabelContentListDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE.getValue(), list7, (Function1) null, R.dimen.zero_dimen, 9, (DefaultConstructorMarker) null);
                LabelContentListDisplayModel labelContentListDisplayModel4 = new LabelContentListDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_CONTACT.getValue(), listMutableListOf, (Function1) null, 0, 25, (DefaultConstructorMarker) null);
                String strA13 = q.this.translationUseCase.a("product.title.tnc.text");
                Drawable drawableOrNull3 = ViewKt.getDrawableOrNull(q.this.applicationContext, R.drawable.next);
                String strA14 = q.this.translationUseCase.a("page_header.title.products_tnc.text");
                List<Pair<String, String>> list8 = dVar.p;
                qVar2 = q.this;
                arrayList2 = new ArrayList();
                it2 = list8.iterator();
                while (it2.hasNext()) {
                    Pair pair3 = (Pair) it2.next();
                    ArrayList arrayList9 = arrayList;
                    str6 = (String) pair3.component1();
                    String str114 = png;
                    str7 = (String) pair3.component2();
                    if (ya.m.b(str7)) {
                        triple2 = new Triple(qVar2.translationUseCase.a("product.title.tnc.text"), str6, str7);
                    } else {
                        triple2 = null;
                    }
                    if (triple2 != null) {
                        arrayList2.add(triple2);
                    }
                    png = str114;
                    arrayList = arrayList9;
                    referenceNo = referenceNo;
                    createdDatetime = createdDatetime;
                }
                ArrayList arrayList10 = arrayList;
                String str115 = png;
                String str116 = referenceNo;
                Date date2 = createdDatetime;
                strA4 = q.this.translationUseCase.a("product.title.cancel_policy.text");
                Drawable drawableOrNull4 = ViewKt.getDrawableOrNull(q.this.applicationContext, R.drawable.next);
                String strA15 = q.this.translationUseCase.a("page_header.title.products_cancel_policy.text");
                List<Pair<String, String>> list9 = dVar.q;
                qVar3 = q.this;
                arrayList3 = new ArrayList();
                while (it3.hasNext()) {
                    Pair pair4 = (Pair) it3.next();
                    ArrayList arrayList11 = arrayList2;
                    str4 = (String) pair4.component1();
                    str5 = (String) pair4.component2();
                    if (ya.m.b(str5)) {
                        triple = new Triple(qVar3.translationUseCase.a("product.title.cancel_policy.text"), str4, str5);
                    } else {
                        triple = null;
                    }
                    if (triple != null) {
                        arrayList3.add(triple);
                    }
                    strA4 = strA4;
                    arrayList2 = arrayList11;
                }
                ArrayList arrayList12 = arrayList2;
                String str117 = strA4;
                List<FulfillmentOrderDiscount> listC4 = dVar.n.c();
                double originalPrice2 = dVar.n.getOriginalPrice();
                if (list2 == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                return new OrderDetailModel(salesChannel2, str111, str112, galaxyOrderId3, status2, strT3, itemCount2, firstName2, lastName2, email2, arrayList10, str116, date2, noticeBarDisplayModel, str115, str113, strA11, strA12, labelContentListDisplayModel3, labelContentListDisplayModel4, strA13, drawableOrNull3, strA14, arrayList12, str117, drawableOrNull4, strA15, arrayList3, str2, str3, listC4, originalPrice2, z2, str);
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super OrderDetailModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderItemDisplayList$2", f = "OrderDetailUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrderDetailUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase$getOrderItemDisplayList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1869#2,2:411\n1869#2,2:414\n1#3:413\n*S KotlinDebug\n*F\n+ 1 OrderDetailUseCase.kt\ncom/disney/hkdlfulfillment/domain/OrderDetailUseCase$getOrderItemDisplayList$2\n*L\n354#1:411,2\n376#1:414,2\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super List<LabelContentDisplayModel>>, Object> {
        int j;
        final /* synthetic */ OrderDetailResponse k;
        final /* synthetic */ q l;
        final /* synthetic */ Integer m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(OrderDetailResponse orderDetailResponse, q qVar, Integer num, Continuation<? super e> continuation) {
            super(2, continuation);
            this.k = orderDetailResponse;
            this.l = qVar;
            this.m = num;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            List<FulfillmentOrderCharge> list;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.k.k().iterator();
            while (true) {
                list = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<FulfillmentOrderDiscount> listB = ((FulfillmentOrderProduct) next).getDetail().b();
                if (listB != null && (!listB.isEmpty())) {
                    break;
                }
            }
            boolean z = next != null;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_SUBTOTAL.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_SUBTOTAL_PRICE.getValue(), (Function0) null, this.l.translationUseCase.a("sticky_summary.label.subtotal.text"), (Drawable) null, 0, 0, R.color.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, this.l.translationUseCase.a("page_detail.label.hkd.text") + kl.g.t(this.k.getOriginalPrice(), this.m), 0, 0, 0, 0, 507625, (DefaultConstructorMarker) null));
            if (z) {
                List<FulfillmentOrderDiscount> listC = this.k.c();
                q qVar = this.l;
                Integer num = this.m;
                for (FulfillmentOrderDiscount fulfillmentOrderDiscount : listC) {
                    Double discountAmount = fulfillmentOrderDiscount.getDiscountAmount();
                    double dDoubleValue = discountAmount != null ? discountAmount.doubleValue() : 0.0d;
                    Boolean maRelated = fulfillmentOrderDiscount.getMaRelated();
                    boolean zBooleanValue = maRelated != null ? maRelated.booleanValue() : false;
                    String discountName = fulfillmentOrderDiscount.getDiscountName();
                    int i = R.array.discount_colors;
                    Drawable drawableOrNull = zBooleanValue ? ViewKt.getDrawableOrNull(qVar.applicationContext, R.drawable.discount) : null;
                    arrayList.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_DISCOUNT.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_DISCOUNT_PRICE.getValue(), (Function0) null, discountName, drawableOrNull, 0, 0, i, 0.55f, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, "- " + qVar.translationUseCase.a("page_detail.label.hkd.text") + kl.g.t(dDoubleValue, num), 0, 0, R.array.discount_colors, 0, 376009, (DefaultConstructorMarker) null));
                }
            }
            List<FulfillmentOrderCharge> listA = this.k.a();
            if (listA != null && !listA.isEmpty()) {
                list = listA;
            }
            if (list != null) {
                q qVar2 = this.l;
                Integer num2 = this.m;
                for (FulfillmentOrderCharge fulfillmentOrderCharge : list) {
                    if (fulfillmentOrderCharge.getChargeAmount() != null) {
                        arrayList.add(new LabelContentDisplayModel((String) null, (String) null, (String) null, (Function0) null, fulfillmentOrderCharge.getChargeName(), (Drawable) null, 0, 0, R.color.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, qVar2.translationUseCase.a("page_detail.label.hkd.text") + kl.g.t(fulfillmentOrderCharge.getChargeAmount().doubleValue(), num2), 0, R.font.twdc_font_heavy, 0, 0, 442095, (DefaultConstructorMarker) null));
                    }
                }
            }
            arrayList.add(new LabelContentDisplayModel((String) null, bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_TOTAL.getValue(), bl.a.GENERAL_CON_ORDER_SUMMARY_CON_PRICE_LBL_TOTAL_PRICE.getValue(), (Function0) null, this.l.translationUseCase.a("sticky_summary.label.total.text"), (Drawable) null, 0, 0, R.color.hyperion_cool_gray_700, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, this.l.translationUseCase.a("page_detail.label.hkd.text") + kl.g.t(this.k.getPrice(), this.m), 0, R.font.twdc_font_heavy, 0, 0, 442089, (DefaultConstructorMarker) null));
            return arrayList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<LabelContentDisplayModel>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getOrderTncList$2", f = "OrderDetailUseCase.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int j;
        final /* synthetic */ OrderDetailResponse l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(OrderDetailResponse orderDetailResponse, Continuation<? super f> continuation) {
            super(2, continuation);
            this.l = orderDetailResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return q.this.new f(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            fl.c cVar = q.this.orderDetailRepository;
            OrderDetailResponse orderDetailResponse = this.l;
            this.j = 1;
            Object objC = cVar.c(orderDetailResponse, this);
            return objC == coroutine_suspended ? coroutine_suspended : objC;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<Pair<String, String>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.OrderDetailUseCase$getStoreCode$2", f = "OrderDetailUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int j;
        final /* synthetic */ OrderDetailResponse k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(OrderDetailResponse orderDetailResponse, Continuation<? super g> continuation) {
            super(2, continuation);
            this.k = orderDetailResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            FulfillmentOrderProductDetails detail;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FulfillmentOrderProduct fulfillmentOrderProduct = (FulfillmentOrderProduct) CollectionsKt.firstOrNull(this.k.k());
            if (fulfillmentOrderProduct == null || (detail = fulfillmentOrderProduct.getDetail()) == null) {
                return null;
            }
            return detail.getPoiCode();
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public q(Context context, UiConfigUseCase uiConfigUseCase, a0 a0Var, fl.g gVar, fl.c cVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(gVar, "profileSessionRepository");
        Intrinsics.checkNotNullParameter(cVar, "orderDetailRepository");
        this.applicationContext = context;
        this.uiConfigUseCase = uiConfigUseCase;
        this.translationUseCase = a0Var;
        this.profileSessionRepository = gVar;
        this.orderDetailRepository = cVar;
    }

    private final Object e(CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Continuation<? super List<Pair<String, String>>> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new a(orderDetailResponse, null), continuation);
    }

    static /* synthetic */ Object f(q qVar, CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.e(coroutineContext, orderDetailResponse, continuation);
    }

    private final Object g(CoroutineContext coroutineContext, String str, Continuation<? super OrderDetailResponse> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new b(str, null), continuation);
    }

    static /* synthetic */ Object h(q qVar, CoroutineContext coroutineContext, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.g(coroutineContext, str, continuation);
    }

    public static /* synthetic */ Object j(q qVar, CoroutineContext coroutineContext, String str, Integer num, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.i(coroutineContext, str, num, mVar, hKDLCommonResourceManager, continuation);
    }

    private final Object k(CoroutineContext coroutineContext, Integer num, OrderDetailResponse orderDetailResponse, List<Pair<String, String>> list, List<Pair<String, String>> list2, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super OrderDetailModel> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new d(orderDetailResponse, num, list, list2, mVar, hKDLCommonResourceManager, null), continuation);
    }

    static /* synthetic */ Object l(q qVar, CoroutineContext coroutineContext, Integer num, OrderDetailResponse orderDetailResponse, List list, List list2, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.k(coroutineContext, num, orderDetailResponse, list, list2, mVar, hKDLCommonResourceManager, continuation);
    }

    private final Object m(CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Integer num, Continuation<? super List<LabelContentDisplayModel>> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new e(orderDetailResponse, this, num, null), continuation);
    }

    static /* synthetic */ Object n(q qVar, CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Integer num, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.m(coroutineContext, orderDetailResponse, num, continuation);
    }

    private final Object o(CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Continuation<? super List<Pair<String, String>>> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new f(orderDetailResponse, null), continuation);
    }

    static /* synthetic */ Object p(q qVar, CoroutineContext coroutineContext, OrderDetailResponse orderDetailResponse, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.o(coroutineContext, orderDetailResponse, continuation);
    }

    public static /* synthetic */ Object r(q qVar, OrderDetailResponse orderDetailResponse, CoroutineContext coroutineContext, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = g1.b();
        }
        return qVar.q(orderDetailResponse, coroutineContext, continuation);
    }

    public final Object i(CoroutineContext coroutineContext, String str, Integer num, js.m mVar, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super OrderDetailModel> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new c(str, num, mVar, hKDLCommonResourceManager, null), continuation);
    }

    public final Object q(OrderDetailResponse orderDetailResponse, CoroutineContext coroutineContext, Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(coroutineContext, new g(orderDetailResponse, null), continuation);
    }

    public final boolean s(String storeCode) {
        OnePlatformProjectRalph projectRalph;
        List<String> storeCodes;
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        return (uiConfig == null || (projectRalph = uiConfig.getProjectRalph()) == null || (storeCodes = projectRalph.getStoreCodes()) == null || !CollectionsKt.contains(storeCodes, storeCode)) ? false : true;
    }

    public final boolean t(List<String> storeCodes) {
        OnePlatformProjectRalph projectRalph;
        List<String> storeCodes2;
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        if (uiConfig != null && (projectRalph = uiConfig.getProjectRalph()) != null && (storeCodes2 = projectRalph.getStoreCodes()) != null && storeCodes != null) {
            List<String> list = storeCodes;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (storeCodes2.contains((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
