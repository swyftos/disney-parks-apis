package com.disney.wdpro.sag.checkout;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.ext.PaymentExtKt;
import com.disney.wdpro.sag.checkout.model.AppSession;
import com.disney.wdpro.sag.checkout.model.CalculatedCart;
import com.disney.wdpro.sag.checkout.model.CalculatedCartResponse;
import com.disney.wdpro.sag.checkout.model.CheckoutItem;
import com.disney.wdpro.sag.checkout.model.CheckoutOrder;
import com.disney.wdpro.sag.checkout.model.Discount;
import com.disney.wdpro.sag.checkout.model.ErrorMessageCopies;
import com.disney.wdpro.sag.checkout.model.Fee;
import com.disney.wdpro.sag.checkout.model.InitCopiesCheckout;
import com.disney.wdpro.sag.checkout.model.OrderTotal;
import com.disney.wdpro.sag.checkout.model.PaymentSession;
import com.disney.wdpro.sag.checkout.model.ShoppingBag;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.checkout.model.StoredValueCard;
import com.disney.wdpro.sag.checkout.model.SubmitOrderModel;
import com.disney.wdpro.sag.checkout.model.TermsAndConditionsCopy;
import com.disney.wdpro.sag.checkout.util.DisneyVisaDiscountHelper;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.common.ext.SessionExtKt;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.confirmation.model.PaymentSummaryModel;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.repository.checkout.OrdersRepository;
import com.disney.wdpro.sag.data.service.APPPaymentError;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.ServiceError;
import com.disney.wdpro.sag.data.service.mapper.ShoppingBagMapper;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.monitoring.checkout.MobileCheckoutCheckoutEventRecorder;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelperErrorDesc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ¬\u00012\u00020\u0001:\n\u00ad\u0001®\u0001¯\u0001°\u0001¬\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020%2\u0006\u0010)\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\"2\u0006\u0010,\u001a\u00020\"H\u0002¢\u0006\u0004\b/\u0010.J\u0019\u00101\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b1\u00102J(\u00109\u001a\u00020\u001e2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0082@¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010!H\u0002¢\u0006\u0004\b<\u0010$J\u0017\u0010?\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u001eH\u0002¢\u0006\u0004\bA\u0010BJ\u0018\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0082@¢\u0006\u0004\bF\u0010GJ/\u0010M\u001a\u00020L2\u0006\u0010I\u001a\u00020H2\u0016\b\u0002\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010JH\u0002¢\u0006\u0004\bM\u0010NJ'\u0010Q\u001a\u00020L2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bQ\u0010RJ1\u0010U\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\"2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020S0!2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bU\u0010VJ\u0019\u0010W\u001a\u00020\u001e2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bW\u0010@J\r\u0010X\u001a\u00020\u001e¢\u0006\u0004\bX\u0010BJ\r\u0010Y\u001a\u00020L¢\u0006\u0004\bY\u0010ZJ'\u0010]\u001a\u00020L2\u0006\u0010&\u001a\u00020%2\u0010\u0010\\\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010[\u0018\u00010!¢\u0006\u0004\b]\u0010^J$\u0010b\u001a\u00020\u001e2\u0006\u0010_\u001a\u00020%2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010`H\u0087@¢\u0006\u0004\bb\u0010cJ)\u0010g\u001a\u00020L2\u0006\u0010d\u001a\u00020%2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\bg\u0010hJ!\u0010j\u001a\u00020\u001e2\u0006\u0010i\u001a\u00020%2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\bj\u0010kJ\r\u0010l\u001a\u00020L¢\u0006\u0004\bl\u0010ZJ\r\u0010m\u001a\u00020%¢\u0006\u0004\bm\u0010nJ\r\u0010o\u001a\u00020\u001e¢\u0006\u0004\bo\u0010BJ\r\u0010p\u001a\u00020\u001e¢\u0006\u0004\bp\u0010BJ\r\u0010q\u001a\u00020\u001e¢\u0006\u0004\bq\u0010BJ\r\u0010r\u001a\u00020\u001e¢\u0006\u0004\br\u0010BJ\r\u0010s\u001a\u00020L¢\u0006\u0004\bs\u0010ZJ\u0015\u0010u\u001a\u00020L2\u0006\u0010t\u001a\u00020`¢\u0006\u0004\bu\u0010vJ\u0015\u0010w\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bw\u0010xJ-\u0010y\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020H2\u0016\b\u0002\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010J¢\u0006\u0004\by\u0010zJ#\u0010{\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010\"2\b\u0010>\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\b{\u0010|J\u0015\u0010~\u001a\u00020\u001e2\u0006\u0010}\u001a\u00020%¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0082\u0001\u001a\u00020\u001e2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0084\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0085\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0086\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0087\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0088\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0089\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u008a\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u008b\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u008c\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u008d\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u008e\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u008f\u0001R\u001f\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R#\u0010\u0097\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010[\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u0002030\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0096\u0001R\u0019\u0010\u009a\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u0010\u009c\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009b\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020S0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u0098\u0001R\u0019\u0010£\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u009b\u0001R\u001c\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010¤\u00018F¢\u0006\b\u001a\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0¤\u00018F¢\u0006\b\u001a\u0006\b¨\u0001\u0010¦\u0001R\u001b\u0010«\u0001\u001a\t\u0012\u0004\u0012\u0002030¤\u00018F¢\u0006\b\u001a\u0006\bª\u0001\u0010¦\u0001¨\u0006±\u0001"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "ordersRepository", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "shoppingBagRepository", "Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "shoppingBagMapper", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "configuration", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "crashHelper", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/sag/checkout/util/DisneyVisaDiscountHelper;", "disneyVisaDiscountHelper", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;Lyp/b;Lcom/disney/wdpro/sag/checkout/util/DisneyVisaDiscountHelper;Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;)V", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "errorState", "", "loadCheckoutStateError", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;)V", "", "", "getPaymentMethodTypes", "()Ljava/util/List;", "", "ready", "callOrderTotal", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newSessionToken", "needToReloadPaymentFragment", "(Ljava/lang/String;)Z", "errorKey", "processingCardErrorText", "(Ljava/lang/String;)Ljava/lang/String;", "mapKeyErrorToPaymentMethod", "errorDescription", "recordSubmitOrderFailure", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", "checkoutOrder", "", OrderConfirmationFragment.PURCHASE_DATE, "saveOrderInDatabase", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;", "findStoreValueCards", "", "throwable", "handleCheckoutErrors", "(Ljava/lang/Throwable;)V", "validateCheckoutReady", "()V", "Lcom/disney/wdpro/sag/checkout/model/AppSession;", "appSession", "Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "getPaymentSession", "(Lcom/disney/wdpro/sag/checkout/model/AppSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "contextMap", "Lkotlinx/coroutines/f2;", "handlePaymentAnalytics", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)Lkotlinx/coroutines/f2;", "alertTitle", "alertMessage", "trackCheckoutStateAnalytic", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItems", "handleAPPPaymentErrors", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Throwable;)Ljava/lang/String;", "handleAPPWidgetError", "initializeCheckoutItems", "loadCalculatedCart", "()Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "basicCardDetailsListProcessed", "cardsAreReadyToBeProcessed", "(ZLjava/util/List;)Lkotlinx/coroutines/f2;", "wasPaymentSheetAlreadyInitialized", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$AnalyticsStatesAndActions;", "analyticsStatesAndActions", "showCalculatedCart", "(ZLcom/disney/wdpro/sag/checkout/CheckoutViewModel$AnalyticsStatesAndActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "processedCards", "checkoutWithCards", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;)Lkotlinx/coroutines/f2;", "loaded", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "callCheckout", "disableBackButton", "()Z", "startCheckout", "updateStoreHeader", "openFAQDiscountsLink", "openTermsAndConditions", "cancelOrder", "analytic", "handleAnalytics", "(Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$AnalyticsStatesAndActions;)Lkotlinx/coroutines/f2;", "onUserPaymentSheetEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "trackPaymentSheetAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "trackCheckoutWhenPurchase", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "canModify", "onCanModifyAmount", "(Z)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "Lcom/disney/wdpro/sag/data/service/mapper/ShoppingBagMapper;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/util/crash_helper/ScanAndGoCrashHelper;", "Lyp/b;", "Lcom/disney/wdpro/sag/checkout/util/DisneyVisaDiscountHelper;", "Lcom/disney/wdpro/sag/monitoring/checkout/MobileCheckoutCheckoutEventRecorder;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "mutableCheckoutEventsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/r0;", "mutableCheckoutStatesLiveData", "Landroidx/lifecycle/r0;", "basicCardDetailsList", "Ljava/util/List;", "storeMutableLiveData", "paymentInformationComplete", "Z", "purchasedByApp", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCart;", "calculatedCart", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCart;", "Lcom/disney/wdpro/sag/checkout/model/ShoppingBag;", "shoppingBag", "Lcom/disney/wdpro/sag/checkout/model/ShoppingBag;", "appWidgetLoaded", "Landroidx/lifecycle/m0;", "getCheckoutEventsLiveData", "()Landroidx/lifecycle/m0;", "checkoutEventsLiveData", "getCheckoutStatesLiveData", "checkoutStatesLiveData", "getStoreLiveData", "storeLiveData", "Companion", "AnalyticsStatesAndActions", "States", "Events", "DisneyVisaDiscountDisclaimerState", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckoutViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutViewModel.kt\ncom/disney/wdpro/sag/checkout/CheckoutViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,820:1\n1617#2,9:821\n1869#2:830\n1870#2:832\n1626#2:833\n774#2:834\n865#2,2:835\n1617#2,9:837\n1869#2:846\n1870#2:848\n1626#2:849\n3106#2,5:850\n1#3:831\n1#3:847\n*S KotlinDebug\n*F\n+ 1 CheckoutViewModel.kt\ncom/disney/wdpro/sag/checkout/CheckoutViewModel\n*L\n155#1:821,9\n155#1:830\n155#1:832\n155#1:833\n544#1:834\n544#1:835,2\n546#1:837,9\n546#1:846\n546#1:848\n546#1:849\n575#1:850,5\n155#1:831\n546#1:847\n*E\n"})
public final class CheckoutViewModel extends r1 {

    @NotNull
    private static final String DECLINED_GIFT_CARD_KEY = "d_gift_card";

    @NotNull
    private static final String DECLINED_REWARDS_CARD_KEY = "d_rewards_card";

    @NotNull
    private static final String GIFT_CARD_TITLE = "GCProcessingError";

    @NotNull
    private static final String REWARDS_CARD_TITLE = "RCProcessingError";

    @NotNull
    private static final String THROWABLE_APP_NOT_INITIALIZED = "APP widget not initialized.";

    @NotNull
    private final ScanAndGoAnalyticsHelper analyticsHelper;
    private boolean appWidgetLoaded;

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private List<BagItem> bagItems;

    @Nullable
    private List<BasicCardDetails> basicCardDetailsList;

    @Nullable
    private CalculatedCart calculatedCart;

    @NotNull
    private final ScanAndGoConfiguration configuration;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final ScanAndGoCrashHelper crashHelper;

    @NotNull
    private final DisneyVisaDiscountHelper disneyVisaDiscountHelper;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final MobileCheckoutCheckoutEventRecorder eventRecorder;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> mutableCheckoutEventsLiveData;

    @NotNull
    private final r0<States> mutableCheckoutStatesLiveData;

    @NotNull
    private final OrdersRepository ordersRepository;
    private boolean paymentInformationComplete;
    private boolean purchasedByApp;

    @NotNull
    private final ScanAndGoSession session;

    @Nullable
    private ShoppingBag shoppingBag;

    @NotNull
    private final ShoppingBagMapper shoppingBagMapper;

    @NotNull
    private final ShoppingBagRepository shoppingBagRepository;

    @NotNull
    private r0<Facility> storeMutableLiveData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Nullable
    private static final String TAG = Reflection.getOrCreateKotlinClass(CheckoutViewModel.class).getSimpleName();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "EXIT_CHECKOUT", "DISCOUNT_HELP", "PURCHASE_BUTTON_CLICKED", "CHECKOUT_STATE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        EXIT_CHECKOUT,
        DISCOUNT_HELP,
        PURCHASE_BUTTON_CLICKED,
        CHECKOUT_STATE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Companion;", "", "<init>", "()V", "THROWABLE_APP_NOT_INITIALIZED", "", "DECLINED_GIFT_CARD_KEY", "DECLINED_REWARDS_CARD_KEY", "GIFT_CARD_TITLE", "REWARDS_CARD_TITLE", "TAG", "getTAG", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String getTAG() {
            return CheckoutViewModel.TAG;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "", "<init>", "()V", "Hide", "NoAction", "DiscountReminder", "DiscountRemoved", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$DiscountReminder;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$DiscountRemoved;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$Hide;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$NoAction;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class DisneyVisaDiscountDisclaimerState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$DiscountReminder;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DiscountReminder extends DisneyVisaDiscountDisclaimerState {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscountReminder(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$DiscountRemoved;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class DiscountRemoved extends DisneyVisaDiscountDisclaimerState {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DiscountRemoved(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$Hide;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Hide extends DisneyVisaDiscountDisclaimerState {
            public static final int $stable = 0;

            @NotNull
            public static final Hide INSTANCE = new Hide();

            private Hide() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState$NoAction;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NoAction extends DisneyVisaDiscountDisclaimerState {
            public static final int $stable = 0;

            @NotNull
            public static final NoAction INSTANCE = new NoAction();

            private NoAction() {
                super(null);
            }
        }

        public /* synthetic */ DisneyVisaDiscountDisclaimerState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private DisneyVisaDiscountDisclaimerState() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "", "<init>", "()V", "UpdateTotal", "ProcessingPayment", "CheckoutFailedCartExpired", "CheckoutFailed", "CheckoutLoading", "CheckoutFailedProcessingCards", "CheckoutSuccessful", "OpenLink", "AppWidgetLoaded", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$AppWidgetLoaded;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailed;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailedCartExpired;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailedProcessingCards;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutLoading;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutSuccessful;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$OpenLink;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$ProcessingPayment;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$UpdateTotal;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class Events {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$AppWidgetLoaded;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "loaded", "", "errorTexts", "Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "<init>", "(ZLcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;)V", "getLoaded", "()Z", "getErrorTexts", "()Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class AppWidgetLoaded extends Events {
            public static final int $stable = 8;

            @NotNull
            private final ErrorMessageCopies errorTexts;
            private final boolean loaded;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AppWidgetLoaded(boolean z, @NotNull ErrorMessageCopies errorMessageCopies) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessageCopies, "errorTexts");
                this.loaded = z;
                this.errorTexts = errorMessageCopies;
            }

            @NotNull
            public final ErrorMessageCopies getErrorTexts() {
                return this.errorTexts;
            }

            public final boolean getLoaded() {
                return this.loaded;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailed;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "errorMessage", "", "errorTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorTitle", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CheckoutFailed extends Events {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CheckoutFailed(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorMessage");
                Intrinsics.checkNotNullParameter(str2, "errorTitle");
                this.errorMessage = str;
                this.errorTitle = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailedCartExpired;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "errorTexts", "Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;)V", "getErrorTexts", "()Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CheckoutFailedCartExpired extends Events {
            public static final int $stable = 8;

            @NotNull
            private final ErrorMessageCopies errorTexts;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CheckoutFailedCartExpired(@NotNull ErrorMessageCopies errorMessageCopies) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessageCopies, "errorTexts");
                this.errorTexts = errorMessageCopies;
            }

            @NotNull
            public final ErrorMessageCopies getErrorTexts() {
                return this.errorTexts;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutFailedProcessingCards;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "errorKey", "", "errorTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorKey", "()Ljava/lang/String;", "getErrorTitle", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CheckoutFailedProcessingCards extends Events {
            public static final int $stable = 0;

            @NotNull
            private final String errorKey;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CheckoutFailedProcessingCards(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorKey");
                Intrinsics.checkNotNullParameter(str2, "errorTitle");
                this.errorKey = str;
                this.errorTitle = str2;
            }

            @NotNull
            public final String getErrorKey() {
                return this.errorKey;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutLoading;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CheckoutLoading extends Events {
            public static final int $stable = 0;

            @NotNull
            public static final CheckoutLoading INSTANCE = new CheckoutLoading();

            private CheckoutLoading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$CheckoutSuccessful;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "orderId", "", OrderConfirmationFragment.PURCHASE_DATE, "", "<init>", "(Ljava/lang/String;J)V", "getOrderId", "()Ljava/lang/String;", "getPurchaseDate", "()J", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class CheckoutSuccessful extends Events {
            public static final int $stable = 0;

            @NotNull
            private final String orderId;
            private final long purchaseDate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CheckoutSuccessful(@NotNull String str, long j) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "orderId");
                this.orderId = str;
                this.purchaseDate = j;
            }

            @NotNull
            public final String getOrderId() {
                return this.orderId;
            }

            public final long getPurchaseDate() {
                return this.purchaseDate;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$OpenLink;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "title", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OpenLink extends Events {
            public static final int $stable = 0;

            @NotNull
            private final String title;

            @NotNull
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenLink(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "url");
                this.title = str;
                this.url = str2;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$ProcessingPayment;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ProcessingPayment extends Events {
            public static final int $stable = 0;

            @NotNull
            public static final ProcessingPayment INSTANCE = new ProcessingPayment();

            private ProcessingPayment() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events$UpdateTotal;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$Events;", "readyForCheckout", "", "storedValueCards", "", "Lcom/disney/wdpro/sag/checkout/model/StoredValueCard;", "newTotal", "", "<init>", "(ZLjava/util/List;Ljava/lang/Float;)V", "getReadyForCheckout", "()Z", "getStoredValueCards", "()Ljava/util/List;", "getNewTotal", "()Ljava/lang/Float;", "Ljava/lang/Float;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class UpdateTotal extends Events {
            public static final int $stable = 8;

            @Nullable
            private final Float newTotal;
            private final boolean readyForCheckout;

            @Nullable
            private final List<StoredValueCard> storedValueCards;

            public UpdateTotal(boolean z, @Nullable List<StoredValueCard> list, @Nullable Float f) {
                super(null);
                this.readyForCheckout = z;
                this.storedValueCards = list;
                this.newTotal = f;
            }

            @Nullable
            public final Float getNewTotal() {
                return this.newTotal;
            }

            public final boolean getReadyForCheckout() {
                return this.readyForCheckout;
            }

            @Nullable
            public final List<StoredValueCard> getStoredValueCards() {
                return this.storedValueCards;
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "", "<init>", "()V", "LoadingCheckoutData", "Error", "OrderTotalError", "SuccessfullyInitialized", "SessionTokenChanged", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$Error;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$LoadingCheckoutData;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$OrderTotalError;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SessionTokenChanged;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SuccessfullyInitialized;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class States {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$Error;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "errorMessage", "", "errorTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorTitle", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Error extends States {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorMessage");
                Intrinsics.checkNotNullParameter(str2, "errorTitle");
                this.errorMessage = str;
                this.errorTitle = str2;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$LoadingCheckoutData;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadingCheckoutData extends States {
            public static final int $stable = 0;

            @NotNull
            public static final LoadingCheckoutData INSTANCE = new LoadingCheckoutData();

            private LoadingCheckoutData() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$OrderTotalError;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "errorMessages", "Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "errorTitle", "", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;Ljava/lang/String;)V", "getErrorMessages", "()Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "getErrorTitle", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class OrderTotalError extends States {
            public static final int $stable = 8;

            @NotNull
            private final ErrorMessageCopies errorMessages;

            @NotNull
            private final String errorTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrderTotalError(@NotNull ErrorMessageCopies errorMessageCopies, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessageCopies, "errorMessages");
                Intrinsics.checkNotNullParameter(str, "errorTitle");
                this.errorMessages = errorMessageCopies;
                this.errorTitle = str;
            }

            @NotNull
            public final ErrorMessageCopies getErrorMessages() {
                return this.errorMessages;
            }

            @NotNull
            public final String getErrorTitle() {
                return this.errorTitle;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SessionTokenChanged;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "sessionChangeErrorCopy", "Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;)V", "getSessionChangeErrorCopy", "()Lcom/disney/wdpro/sag/checkout/model/ErrorMessageCopies;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class SessionTokenChanged extends States {
            public static final int $stable = 8;

            @NotNull
            private final ErrorMessageCopies sessionChangeErrorCopy;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SessionTokenChanged(@NotNull ErrorMessageCopies errorMessageCopies) {
                super(null);
                Intrinsics.checkNotNullParameter(errorMessageCopies, "sessionChangeErrorCopy");
                this.sessionChangeErrorCopy = errorMessageCopies;
            }

            @NotNull
            public final ErrorMessageCopies getSessionChangeErrorCopy() {
                return this.sessionChangeErrorCopy;
            }
        }

        public /* synthetic */ States(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private States() {
        }

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001a¨\u0006'"}, d2 = {"Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States$SuccessfullyInitialized;", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$States;", "paymentSession", "Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "checkoutItems", "", "Lcom/disney/wdpro/sag/checkout/model/CheckoutItem;", "total", "Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "discounts", "Lcom/disney/wdpro/sag/checkout/model/Discount;", "disneyVisaDiscountState", "Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "summaryCopies", "Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "initializedCopy", "Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;", "termsAndConditionsCopies", "Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;", "miscFees", "Lcom/disney/wdpro/sag/checkout/model/Fee;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/PaymentSession;Ljava/util/List;Lcom/disney/wdpro/sag/checkout/model/OrderTotal;Ljava/util/List;Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;Ljava/util/List;)V", "getPaymentSession", "()Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "getCheckoutItems", "()Ljava/util/List;", "getTotal", "()Lcom/disney/wdpro/sag/checkout/model/OrderTotal;", "getDiscounts", "getDisneyVisaDiscountState", "()Lcom/disney/wdpro/sag/checkout/CheckoutViewModel$DisneyVisaDiscountDisclaimerState;", "getSummaryCopies", "()Lcom/disney/wdpro/sag/confirmation/model/PaymentSummaryModel;", "getInitializedCopy", "()Lcom/disney/wdpro/sag/checkout/model/InitCopiesCheckout;", "getTermsAndConditionsCopies", "()Lcom/disney/wdpro/sag/checkout/model/TermsAndConditionsCopy;", "getMiscFees", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class SuccessfullyInitialized extends States {
            public static final int $stable = 8;

            @Nullable
            private final List<CheckoutItem> checkoutItems;

            @Nullable
            private final List<Discount> discounts;

            @NotNull
            private final DisneyVisaDiscountDisclaimerState disneyVisaDiscountState;

            @NotNull
            private final InitCopiesCheckout initializedCopy;

            @Nullable
            private final List<Fee> miscFees;

            @Nullable
            private final PaymentSession paymentSession;

            @NotNull
            private final PaymentSummaryModel summaryCopies;

            @NotNull
            private final TermsAndConditionsCopy termsAndConditionsCopies;

            @Nullable
            private final OrderTotal total;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessfullyInitialized(@Nullable PaymentSession paymentSession, @Nullable List<CheckoutItem> list, @Nullable OrderTotal orderTotal, @Nullable List<Discount> list2, @NotNull DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, @NotNull PaymentSummaryModel paymentSummaryModel, @NotNull InitCopiesCheckout initCopiesCheckout, @NotNull TermsAndConditionsCopy termsAndConditionsCopy, @Nullable List<Fee> list3) {
                super(null);
                Intrinsics.checkNotNullParameter(disneyVisaDiscountDisclaimerState, "disneyVisaDiscountState");
                Intrinsics.checkNotNullParameter(paymentSummaryModel, "summaryCopies");
                Intrinsics.checkNotNullParameter(initCopiesCheckout, "initializedCopy");
                Intrinsics.checkNotNullParameter(termsAndConditionsCopy, "termsAndConditionsCopies");
                this.paymentSession = paymentSession;
                this.checkoutItems = list;
                this.total = orderTotal;
                this.discounts = list2;
                this.disneyVisaDiscountState = disneyVisaDiscountDisclaimerState;
                this.summaryCopies = paymentSummaryModel;
                this.initializedCopy = initCopiesCheckout;
                this.termsAndConditionsCopies = termsAndConditionsCopy;
                this.miscFees = list3;
            }

            @Nullable
            public final List<CheckoutItem> getCheckoutItems() {
                return this.checkoutItems;
            }

            @Nullable
            public final List<Discount> getDiscounts() {
                return this.discounts;
            }

            @NotNull
            public final DisneyVisaDiscountDisclaimerState getDisneyVisaDiscountState() {
                return this.disneyVisaDiscountState;
            }

            @NotNull
            public final InitCopiesCheckout getInitializedCopy() {
                return this.initializedCopy;
            }

            @Nullable
            public final List<Fee> getMiscFees() {
                return this.miscFees;
            }

            @Nullable
            public final PaymentSession getPaymentSession() {
                return this.paymentSession;
            }

            @NotNull
            public final PaymentSummaryModel getSummaryCopies() {
                return this.summaryCopies;
            }

            @NotNull
            public final TermsAndConditionsCopy getTermsAndConditionsCopies() {
                return this.termsAndConditionsCopies;
            }

            @Nullable
            public final OrderTotal getTotal() {
                return this.total;
            }

            public /* synthetic */ SuccessfullyInitialized(PaymentSession paymentSession, List list, OrderTotal orderTotal, List list2, DisneyVisaDiscountDisclaimerState disneyVisaDiscountDisclaimerState, PaymentSummaryModel paymentSummaryModel, InitCopiesCheckout initCopiesCheckout, TermsAndConditionsCopy termsAndConditionsCopy, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : paymentSession, list, orderTotal, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? DisneyVisaDiscountDisclaimerState.NoAction.INSTANCE : disneyVisaDiscountDisclaimerState, paymentSummaryModel, initCopiesCheckout, termsAndConditionsCopy, (i & 256) != 0 ? null : list3);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$callCheckout$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$callCheckout$1", f = "CheckoutViewModel.kt", i = {0, 0, 0, 0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS}, l = {434, 454, 459}, m = "invokeSuspend", n = {ScanAndGoApiPathConstants.PATH_FACILITY, "cartItems", "appetizeSignedCart", "appSessionId", "paymentTypes", "submitOrderModel", ScanAndGoApiPathConstants.PATH_FACILITY, "cartItems", "appetizeSignedCart", "appSessionId", "paymentTypes", "submitOrderModel", "checkoutOrder", OrderConfirmationFragment.PURCHASE_DATE, ScanAndGoApiPathConstants.PATH_FACILITY, "cartItems", "appetizeSignedCart", "appSessionId", "paymentTypes", "submitOrderModel", "checkoutOrder", OrderConfirmationFragment.PURCHASE_DATE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:63:0x0234, code lost:
        
            if (r13.deleteCart(r26) == r6) goto L64;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Facility facility;
            List<CartItemWithDiscounts> cartItems;
            List paymentMethodTypes;
            SubmitOrderModel submitOrderModel;
            Object objSubmitOrder;
            String str;
            String str2;
            SignedCart signedCart;
            CheckoutOrder checkoutOrder;
            Facility facility2;
            long j;
            SubmitOrderModel submitOrderModel2;
            List<CartItemWithDiscounts> list;
            List list2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    facility = CheckoutViewModel.this.session.getFacility();
                    CalculatedCart calculatedCart = CheckoutViewModel.this.calculatedCart;
                    cartItems = (calculatedCart == null || (signedCart = calculatedCart.getSignedCart()) == null) ? null : signedCart.getCartItems();
                    CalculatedCart calculatedCart2 = CheckoutViewModel.this.calculatedCart;
                    String appetizeSignedCart = calculatedCart2 != null ? calculatedCart2.getAppetizeSignedCart() : null;
                    CalculatedCart calculatedCart3 = CheckoutViewModel.this.calculatedCart;
                    String appSessionId = calculatedCart3 != null ? calculatedCart3.getAppSessionId() : null;
                    paymentMethodTypes = CheckoutViewModel.this.getPaymentMethodTypes();
                    if (cartItems != null && facility != null && appSessionId != null && appetizeSignedCart != null) {
                        CheckoutViewModel.this.mutableCheckoutEventsLiveData.postValue(Events.CheckoutLoading.INSTANCE);
                        String orderId = CheckoutViewModel.this.session.getOrderId();
                        submitOrderModel = new SubmitOrderModel(appSessionId, orderId == null ? "" : orderId, cartItems, appetizeSignedCart, paymentMethodTypes);
                        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = CheckoutViewModel.this.eventRecorder;
                        String facilityId = SessionExtKt.getFacilityId(CheckoutViewModel.this.session);
                        CalculatedCart calculatedCart4 = CheckoutViewModel.this.calculatedCart;
                        mobileCheckoutCheckoutEventRecorder.submitOrder(new MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Begin(null, null, facilityId, calculatedCart4 != null ? calculatedCart4.getAppSessionId() : null, 3, null));
                        OrdersRepository ordersRepository = CheckoutViewModel.this.ordersRepository;
                        this.L$0 = facility;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(cartItems);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(appetizeSignedCart);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(appSessionId);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(paymentMethodTypes);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(submitOrderModel);
                        this.label = 1;
                        objSubmitOrder = ordersRepository.submitOrder(submitOrderModel, this);
                        if (objSubmitOrder != coroutine_suspended) {
                            str = appSessionId;
                            str2 = appetizeSignedCart;
                        }
                        return coroutine_suspended;
                    }
                    CheckoutViewModel.this.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(CheckoutViewModel.this.copyProvider.getCheckoutErrorOrderError(), CheckoutViewModel.this.copyProvider.getCheckoutErrorTitle()));
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    SubmitOrderModel submitOrderModel3 = (SubmitOrderModel) this.L$5;
                    List list3 = (List) this.L$4;
                    String str3 = (String) this.L$3;
                    String str4 = (String) this.L$2;
                    List<CartItemWithDiscounts> list4 = (List) this.L$1;
                    facility = (Facility) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    submitOrderModel = submitOrderModel3;
                    paymentMethodTypes = list3;
                    cartItems = list4;
                    objSubmitOrder = obj;
                    str2 = str4;
                    str = str3;
                } else if (i == 2) {
                    j = this.J$0;
                    checkoutOrder = (CheckoutOrder) this.L$6;
                    submitOrderModel2 = (SubmitOrderModel) this.L$5;
                    list2 = (List) this.L$4;
                    str = (String) this.L$3;
                    str2 = (String) this.L$2;
                    list = (List) this.L$1;
                    facility2 = (Facility) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ShoppingBagRepository shoppingBagRepository = CheckoutViewModel.this.shoppingBagRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(submitOrderModel2);
                    this.L$6 = checkoutOrder;
                    this.J$0 = j;
                    this.label = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    checkoutOrder = (CheckoutOrder) this.L$6;
                    ResultKt.throwOnFailure(obj);
                }
                CheckoutViewModel.INSTANCE.getTAG();
                String confirmationId = checkoutOrder.getConfirmationId();
                StringBuilder sb = new StringBuilder();
                sb.append("The ConfirmationID is is: ");
                sb.append(confirmationId);
                com.disney.wdpro.commons.livedata.b bVar = CheckoutViewModel.this.mutableCheckoutEventsLiveData;
                String orderId2 = checkoutOrder.getSignedCart().getOrderId();
                bVar.postValue(new Events.CheckoutSuccessful(orderId2 != null ? orderId2 : "", j));
                return Unit.INSTANCE;
                CheckoutOrder checkoutOrder2 = (CheckoutOrder) objSubmitOrder;
                if (checkoutOrder2 != null) {
                    checkoutOrder2.setPaymentMethods(PaymentExtKt.orderAndCompletePaymentMethods(checkoutOrder2.getPaymentMethods(), CheckoutViewModel.this.basicCardDetailsList));
                    checkoutOrder = checkoutOrder2;
                } else {
                    checkoutOrder = null;
                }
                long time = x.v().getTime();
                if (checkoutOrder != null) {
                    MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder2 = CheckoutViewModel.this.eventRecorder;
                    String facilityId2 = SessionExtKt.getFacilityId(CheckoutViewModel.this.session);
                    CalculatedCart calculatedCart5 = CheckoutViewModel.this.calculatedCart;
                    mobileCheckoutCheckoutEventRecorder2.submitOrder(new MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Success(null, null, facilityId2, calculatedCart5 != null ? calculatedCart5.getAppSessionId() : null, checkoutOrder.getConfirmationId(), 3, null));
                    CheckoutViewModel.this.session.getShoppingBag().clear();
                    CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(facility);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(cartItems);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(paymentMethodTypes);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(submitOrderModel);
                    this.L$6 = checkoutOrder;
                    this.J$0 = time;
                    this.label = 2;
                    Facility facility3 = facility;
                    if (checkoutViewModel.saveOrderInDatabase(facility3, checkoutOrder, time, this) != coroutine_suspended) {
                        SubmitOrderModel submitOrderModel4 = submitOrderModel;
                        facility2 = facility3;
                        j = time;
                        submitOrderModel2 = submitOrderModel4;
                        list = cartItems;
                        list2 = paymentMethodTypes;
                        ShoppingBagRepository shoppingBagRepository2 = CheckoutViewModel.this.shoppingBagRepository;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(submitOrderModel2);
                        this.L$6 = checkoutOrder;
                        this.J$0 = j;
                        this.label = 3;
                    }
                    return coroutine_suspended;
                }
                CheckoutViewModel.INSTANCE.getTAG();
                CheckoutViewModel.this.recordSubmitOrderFailure("Checkout order response is null");
                CheckoutViewModel.this.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(CheckoutViewModel.this.copyProvider.getCheckoutErrorOrderError(), CheckoutViewModel.this.copyProvider.getCheckoutErrorTitle()));
                return Unit.INSTANCE;
            } catch (Exception e) {
                CheckoutViewModel.this.recordSubmitOrderFailure(z.a(e));
                CheckoutViewModel.this.handleCheckoutErrors(e);
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$callOrderTotal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", i = {0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {170, RecommenderServiceConstants.STATUS_CODE_202}, m = "callOrderTotal", n = {"orderId", "paymentMethods", "ready", "orderId", "paymentMethods", "orderTotalResponse", "orderTotal", "newSessionToken", "ready"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00421(Continuation<? super C00421> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckoutViewModel.this.callOrderTotal(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$cancelOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$cancelOrder$1", f = "CheckoutViewModel.kt", i = {0, 0}, l = {643}, m = "invokeSuspend", n = {"it", "$i$a$-let-CheckoutViewModel$cancelOrder$1$1"}, s = {"L$0", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00431 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C00431(Continuation<? super C00431> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00431(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CalculatedCart calculatedCart = CheckoutViewModel.this.calculatedCart;
                if (calculatedCart != null) {
                    CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                    OrdersRepository ordersRepository = checkoutViewModel.ordersRepository;
                    String orderId = checkoutViewModel.session.getOrderId();
                    if (orderId == null) {
                        orderId = "";
                    }
                    AppSession appSession = calculatedCart.getAppSession();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(calculatedCart);
                    this.I$0 = 0;
                    this.label = 1;
                    if (ordersRepository.cancelOrder(orderId, appSession, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$cardsAreReadyToBeProcessed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$cardsAreReadyToBeProcessed$1", f = "CheckoutViewModel.kt", i = {0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {146, 148}, m = "invokeSuspend", n = {"shouldCallOrderTotal", "shouldCallOrderTotal"}, s = {"Z$0", "Z$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00441 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<BasicCardDetails> $basicCardDetailsListProcessed;
        final /* synthetic */ boolean $ready;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00441(boolean z, List<BasicCardDetails> list, Continuation<? super C00441> continuation) {
            super(2, continuation);
            this.$ready = z;
            this.$basicCardDetailsListProcessed = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00441(this.$ready, this.$basicCardDetailsListProcessed, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
        
            if (r1.callOrderTotal(r2, r7) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x008f, code lost:
        
            if (com.disney.wdpro.sag.checkout.CheckoutViewModel.showCalculatedCart$default(r1, r2, null, r4, 2, null) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C00441 c00441;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(CheckoutViewModel.this.getCheckoutEventsLiveData().getValue(), Events.ProcessingPayment.INSTANCE) && CheckoutViewModel.this.disneyVisaDiscountHelper.getPaymentSessionLoaded()) {
                    CheckoutViewModel.this.paymentInformationComplete = this.$ready;
                    boolean zShouldCallOrderTotal = CheckoutViewModel.this.disneyVisaDiscountHelper.shouldCallOrderTotal(this.$basicCardDetailsListProcessed);
                    CheckoutViewModel.this.disneyVisaDiscountHelper.cardDetailsList(this.$basicCardDetailsListProcessed);
                    CheckoutViewModel.this.basicCardDetailsList = this.$basicCardDetailsListProcessed;
                    if (zShouldCallOrderTotal) {
                        CheckoutViewModel.this.disneyVisaDiscountHelper.guestInteraction();
                        CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                        boolean z = this.$ready;
                        this.Z$0 = zShouldCallOrderTotal;
                        this.label = 1;
                    } else {
                        CheckoutViewModel checkoutViewModel2 = CheckoutViewModel.this;
                        boolean z2 = checkoutViewModel2.appWidgetLoaded;
                        this.Z$0 = zShouldCallOrderTotal;
                        this.label = 2;
                        c00441 = this;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c00441 = this;
            CheckoutViewModel.this.validateCheckoutReady();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$checkoutWithCards$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$checkoutWithCards$1", f = "CheckoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00451 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProcessedCards $processedCards;
        final /* synthetic */ Throwable $throwable;
        int label;
        final /* synthetic */ CheckoutViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00451(ProcessedCards processedCards, CheckoutViewModel checkoutViewModel, Throwable th, Continuation<? super C00451> continuation) {
            super(2, continuation);
            this.$processedCards = processedCards;
            this.this$0 = checkoutViewModel;
            this.$throwable = th;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00451(this.$processedCards, this.this$0, this.$throwable, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:21:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:22:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:32:0x013e  */
        public final Object invokeSuspend(Object obj) {
            CalculatedCart calculatedCart;
            AppSession appSession;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProcessedCards processedCards = this.$processedCards;
            String str = null;
            if (processedCards == null) {
                CheckoutViewModel checkoutViewModel = this.this$0;
                String strHandleAPPPaymentErrors = checkoutViewModel.handleAPPPaymentErrors(null, checkoutViewModel.bagItems, this.$throwable);
                MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.this$0.eventRecorder;
                String facilityId = SessionExtKt.getFacilityId(this.this$0.session);
                CalculatedCart calculatedCart2 = this.this$0.calculatedCart;
                mobileCheckoutCheckoutEventRecorder.authorizePayment(new MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure(null, null, facilityId, calculatedCart2 != null ? calculatedCart2.getAppSessionId() : null, z.a(this.$throwable), strHandleAPPPaymentErrors, 3, null));
                this.this$0.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(this.this$0.copyProvider.getCheckoutErrorOrderError(), this.this$0.copyProvider.getCheckoutErrorTitle()));
            } else if (processedCards.getDeclined() != null) {
                Map declined = this.$processedCards.getDeclined();
                Intrinsics.checkNotNullExpressionValue(declined, "getDeclined(...)");
                if (declined.isEmpty()) {
                    this.this$0.purchasedByApp = true;
                    calculatedCart = this.this$0.calculatedCart;
                    if (calculatedCart != null) {
                        appSession = calculatedCart.getAppSession();
                    } else {
                        appSession = null;
                    }
                    List list = this.this$0.bagItems;
                    if (appSession != null || list.isEmpty()) {
                        CheckoutViewModel.INSTANCE.getTAG();
                        this.this$0.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(this.this$0.copyProvider.getCheckoutErrorOrderError(), this.this$0.copyProvider.getCheckoutErrorTitle()));
                    } else {
                        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder2 = this.this$0.eventRecorder;
                        String facilityId2 = SessionExtKt.getFacilityId(this.this$0.session);
                        CalculatedCart calculatedCart3 = this.this$0.calculatedCart;
                        mobileCheckoutCheckoutEventRecorder2.authorizePayment(new MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Success(null, null, facilityId2, calculatedCart3 != null ? calculatedCart3.getAppSessionId() : null, 3, null));
                        this.this$0.callCheckout();
                    }
                } else {
                    String suggestedErrorKey = this.$processedCards.getSuggestedErrorKey();
                    CheckoutViewModel checkoutViewModel2 = this.this$0;
                    String strHandleAPPPaymentErrors2 = checkoutViewModel2.handleAPPPaymentErrors(suggestedErrorKey, checkoutViewModel2.bagItems, this.$throwable);
                    MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder3 = this.this$0.eventRecorder;
                    String facilityId3 = SessionExtKt.getFacilityId(this.this$0.session);
                    CalculatedCart calculatedCart4 = this.this$0.calculatedCart;
                    mobileCheckoutCheckoutEventRecorder3.authorizePayment(new MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Failure(null, null, facilityId3, calculatedCart4 != null ? calculatedCart4.getAppSessionId() : null, z.a(this.$throwable), strHandleAPPPaymentErrors2, 3, null));
                    this.this$0.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailedProcessingCards(this.this$0.processingCardErrorText(suggestedErrorKey), this.this$0.copyProvider.getCheckoutErrorTitle()));
                    str = suggestedErrorKey;
                }
            } else {
                this.this$0.purchasedByApp = true;
                calculatedCart = this.this$0.calculatedCart;
                if (calculatedCart != null) {
                    appSession = calculatedCart.getAppSession();
                } else {
                    appSession = null;
                }
                List list2 = this.this$0.bagItems;
                if (appSession != null) {
                    CheckoutViewModel.INSTANCE.getTAG();
                    this.this$0.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(this.this$0.copyProvider.getCheckoutErrorOrderError(), this.this$0.copyProvider.getCheckoutErrorTitle()));
                } else {
                    CheckoutViewModel.INSTANCE.getTAG();
                    this.this$0.mutableCheckoutEventsLiveData.postValue(new Events.CheckoutFailed(this.this$0.copyProvider.getCheckoutErrorOrderError(), this.this$0.copyProvider.getCheckoutErrorTitle()));
                }
            }
            this.this$0.trackCheckoutWhenPurchase(str, this.$throwable);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$getPaymentSession$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/checkout/model/PaymentSession;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/checkout/model/PaymentSession;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$getPaymentSession$2", f = "CheckoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super PaymentSession>, Object> {
        final /* synthetic */ AppSession $appSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AppSession appSession, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$appSession = appSession;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new AnonymousClass2(this.$appSession, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = CheckoutViewModel.this.eventRecorder;
            String facilityId = SessionExtKt.getFacilityId(CheckoutViewModel.this.session);
            CalculatedCart calculatedCart = CheckoutViewModel.this.calculatedCart;
            mobileCheckoutCheckoutEventRecorder.paymentSheet(new MobileCheckoutCheckoutEventRecorder.PaymentSheet.Begin(null, null, facilityId, calculatedCart != null ? calculatedCart.getAppSessionId() : null, 3, null));
            String strI = CheckoutViewModel.this.authenticationManager.i("com.disney.android.guest", com.disney.wdpro.fnb.commons.util.a.a(CheckoutViewModel.this.authenticationManager), false);
            if (strI == null) {
                strI = "";
            }
            return new PaymentSession(strI, this.$appSession.getHmacHash(), this.$appSession.getSessionToken(), this.$appSession.getAppClientId());
        }

        public final Object invoke(p0 p0Var, Continuation<? super PaymentSession> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$handleAnalytics$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$handleAnalytics$1", f = "CheckoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00461 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsStatesAndActions $analytic;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$handleAnalytics$1$WhenMappings */
        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnalyticsStatesAndActions.values().length];
                try {
                    iArr[AnalyticsStatesAndActions.EXIT_CHECKOUT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.DISCOUNT_HELP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.PURCHASE_BUTTON_CLICKED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.CHECKOUT_STATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00461(AnalyticsStatesAndActions analyticsStatesAndActions, Continuation<? super C00461> continuation) {
            super(2, continuation);
            this.$analytic = analyticsStatesAndActions;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00461(this.$analytic, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Facility facility = CheckoutViewModel.this.session.getFacility();
            if (facility != null) {
                AnalyticsStatesAndActions analyticsStatesAndActions = this.$analytic;
                CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                int i = WhenMappings.$EnumSwitchMapping$0[analyticsStatesAndActions.ordinal()];
                if (i == 1) {
                    ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper = checkoutViewModel.analyticsHelper;
                    String id = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String name = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    scanAndGoAnalyticsHelper.trackActionExitCheckout(id, name);
                } else if (i == 2) {
                    ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper2 = checkoutViewModel.analyticsHelper;
                    String id2 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    String name2 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    scanAndGoAnalyticsHelper2.trackActionDiscountHelp(id2, name2);
                } else if (i == 3) {
                    ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper3 = checkoutViewModel.analyticsHelper;
                    String id3 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                    String name3 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    scanAndGoAnalyticsHelper3.trackActionPurchaseButtonClicked(id3, name3);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CheckoutViewModel.trackCheckoutStateAnalytic$default(checkoutViewModel, null, checkoutViewModel.disneyVisaDiscountHelper.getAnalyticsAlertMessage(), 1, null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$handlePaymentAnalytics$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$handlePaymentAnalytics$1", f = "CheckoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00471 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $contextMap;
        final /* synthetic */ PaymentsAnalyticsEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00471(PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map<String, String> map, Continuation<? super C00471> continuation) {
            super(2, continuation);
            this.$event = paymentsAnalyticsEvent;
            this.$contextMap = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00471(this.$event, this.$contextMap, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CheckoutViewModel.this.bagItems.isEmpty()) {
                CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                checkoutViewModel.bagItems = checkoutViewModel.session.getShoppingBag().getBagItems();
            }
            Facility facility = CheckoutViewModel.this.session.getFacility();
            if (facility != null) {
                CheckoutViewModel checkoutViewModel2 = CheckoutViewModel.this;
                PaymentsAnalyticsEvent paymentsAnalyticsEvent = this.$event;
                Map<String, String> map = this.$contextMap;
                ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper = checkoutViewModel2.analyticsHelper;
                List<BagItem> list = checkoutViewModel2.bagItems;
                List list2 = checkoutViewModel2.basicCardDetailsList;
                scanAndGoAnalyticsHelper.trackPaymentsEvent(paymentsAnalyticsEvent, map, facility, list, list2 != null ? CollectionsKt.filterNotNull(list2) : null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$loadCalculatedCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$loadCalculatedCart$1", f = "CheckoutViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00481 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00481(Continuation<? super C00481> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00481(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckoutViewModel.this.mutableCheckoutStatesLiveData.postValue(States.LoadingCheckoutData.INSTANCE);
                CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                checkoutViewModel.bagItems = checkoutViewModel.session.getShoppingBag().getBagItems();
                if (CheckoutViewModel.this.bagItems.isEmpty()) {
                    CheckoutViewModel.loadCheckoutStateError$default(CheckoutViewModel.this, null, 1, null);
                } else {
                    CheckoutViewModel checkoutViewModel2 = CheckoutViewModel.this;
                    this.label = 1;
                    if (CheckoutViewModel.callOrderTotal$default(checkoutViewModel2, false, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$saveOrderInDatabase$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", i = {0, 0, 0}, l = {520}, m = "saveOrderInDatabase", n = {ScanAndGoApiPathConstants.PATH_FACILITY, "checkoutOrder", OrderConfirmationFragment.PURCHASE_DATE}, s = {"L$0", "L$1", "J$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00491 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00491(Continuation<? super C00491> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckoutViewModel.this.saveOrderInDatabase(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$showCalculatedCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel", f = "CheckoutViewModel.kt", i = {0, 0, 0, 0}, l = {246}, m = "showCalculatedCart", n = {"analyticsStatesAndActions", "it", "wasPaymentSheetAlreadyInitialized", "$i$a$-let-CheckoutViewModel$showCalculatedCart$2"}, s = {"L$0", "L$1", "Z$0", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00501 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00501(Continuation<? super C00501> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckoutViewModel.this.showCalculatedCart(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.checkout.CheckoutViewModel$trackCheckoutStateAnalytic$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.checkout.CheckoutViewModel$trackCheckoutStateAnalytic$1", f = "CheckoutViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00511 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $alertMessage;
        final /* synthetic */ String $alertTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00511(String str, String str2, Continuation<? super C00511> continuation) {
            super(2, continuation);
            this.$alertTitle = str;
            this.$alertMessage = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00511(this.$alertTitle, this.$alertMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CalculatedCart calculatedCart = CheckoutViewModel.this.calculatedCart;
            if (calculatedCart != null) {
                CheckoutViewModel checkoutViewModel = CheckoutViewModel.this;
                checkoutViewModel.analyticsHelper.trackStateCheckout(calculatedCart.getSignedCart().getCartItems(), calculatedCart.getSignedCart().getSubtotal(), calculatedCart.getSignedCart().getTotalDiscount(), this.$alertTitle, this.$alertMessage);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckoutViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull OrdersRepository ordersRepository, @NotNull ShoppingBagRepository shoppingBagRepository, @NotNull ShoppingBagMapper shoppingBagMapper, @NotNull ScanAndGoConfiguration scanAndGoConfiguration, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull ScanAndGoCrashHelper scanAndGoCrashHelper, @NotNull yp.b bVar, @NotNull DisneyVisaDiscountHelper disneyVisaDiscountHelper, @NotNull MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(ordersRepository, "ordersRepository");
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(shoppingBagMapper, "shoppingBagMapper");
        Intrinsics.checkNotNullParameter(scanAndGoConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(scanAndGoCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(disneyVisaDiscountHelper, "disneyVisaDiscountHelper");
        Intrinsics.checkNotNullParameter(mobileCheckoutCheckoutEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        this.session = scanAndGoSession;
        this.authenticationManager = fVar;
        this.ordersRepository = ordersRepository;
        this.shoppingBagRepository = shoppingBagRepository;
        this.shoppingBagMapper = shoppingBagMapper;
        this.configuration = scanAndGoConfiguration;
        this.analyticsHelper = scanAndGoAnalyticsHelper;
        this.crashHelper = scanAndGoCrashHelper;
        this.dispatcherProvider = bVar;
        this.disneyVisaDiscountHelper = disneyVisaDiscountHelper;
        this.eventRecorder = mobileCheckoutCheckoutEventRecorder;
        this.copyProvider = scanAndGoCopyProvider;
        this.mutableCheckoutEventsLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.mutableCheckoutStatesLiveData = new r0<>();
        this.storeMutableLiveData = new r0<>();
        this.bagItems = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x016c, code lost:
    
        if (showCalculatedCart(r7, r9, r8) == r2) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object callOrderTotal(boolean z, Continuation<? super Unit> continuation) {
        C00421 c00421;
        boolean z2;
        String str;
        List<String> list;
        SignedCart signedCart;
        String strJoinToString$default;
        if (continuation instanceof C00421) {
            c00421 = (C00421) continuation;
            int i = c00421.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00421.label = i - Integer.MIN_VALUE;
            } else {
                c00421 = new C00421(continuation);
            }
        } else {
            c00421 = new C00421(continuation);
        }
        C00421 c00422 = c00421;
        Object orderTotal = c00422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00422.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = c00422.Z$0;
                list = (List) c00422.L$1;
                str = (String) c00422.L$0;
                ResultKt.throwOnFailure(orderTotal);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orderTotal);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(orderTotal);
        this.mutableCheckoutStatesLiveData.postValue(States.LoadingCheckoutData.INSTANCE);
        this.eventRecorder.getOrderTotal(new MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Begin(null, null, SessionExtKt.getFacilityId(this.session), 3, null));
        CalculatedCart calculatedCart = this.calculatedCart;
        String orderId = (calculatedCart == null || (signedCart = calculatedCart.getSignedCart()) == null) ? null : signedCart.getOrderId();
        List<String> paymentMethodTypes = getPaymentMethodTypes();
        OrdersRepository ordersRepository = this.ordersRepository;
        List<BagItem> list2 = this.bagItems;
        c00422.L$0 = SpillingKt.nullOutSpilledVariable(orderId);
        c00422.L$1 = SpillingKt.nullOutSpilledVariable(paymentMethodTypes);
        c00422.Z$0 = z;
        c00422.label = 1;
        String str2 = orderId;
        orderTotal = ordersRepository.getOrderTotal(str2, list2, paymentMethodTypes, z, c00422);
        if (orderTotal != coroutine_suspended) {
            z2 = z;
            str = str2;
            list = paymentMethodTypes;
        }
        return coroutine_suspended;
        CalculatedCartResponse calculatedCartResponse = (CalculatedCartResponse) orderTotal;
        if (calculatedCartResponse.getCalculatedCart() != null) {
            CalculatedCart calculatedCart2 = calculatedCartResponse.getCalculatedCart();
            String appSessionId = calculatedCart2.getAppSessionId();
            MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
            String facilityId = SessionExtKt.getFacilityId(this.session);
            List<Fee> fees = calculatedCart2.getSignedCart().getFees();
            mobileCheckoutCheckoutEventRecorder.getOrderTotal(new MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Success(null, null, facilityId, appSessionId, (fees == null || (strJoinToString$default = CollectionsKt.joinToString$default(fees, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.sag.checkout.p
                public final Object invoke(Object obj) {
                    return CheckoutViewModel.callOrderTotal$lambda$0((Fee) obj);
                }
            }, 30, (Object) null)) == null) ? "" : strJoinToString$default, 3, null));
            if (needToReloadPaymentFragment(appSessionId)) {
                this.mutableCheckoutStatesLiveData.postValue(new States.SessionTokenChanged(new ErrorMessageCopies(this.copyProvider.getCheckoutErrorTitle(), this.copyProvider.getCheckoutErrorMessage(), this.copyProvider.getCheckoutErrorSecondaryButton())));
            } else {
                this.disneyVisaDiscountHelper.setDiscountAppliedFlags(calculatedCart2.isDisneyVisaCardDiscountApplied());
                this.calculatedCart = calculatedCart2;
                this.disneyVisaDiscountHelper.setCalculatedCart(calculatedCart2);
                boolean z3 = this.appWidgetLoaded;
                AnalyticsStatesAndActions analyticsStatesAndActions = AnalyticsStatesAndActions.CHECKOUT_STATE;
                c00422.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c00422.L$1 = SpillingKt.nullOutSpilledVariable(list);
                c00422.L$2 = SpillingKt.nullOutSpilledVariable(calculatedCartResponse);
                c00422.L$3 = SpillingKt.nullOutSpilledVariable(calculatedCart2);
                c00422.L$4 = SpillingKt.nullOutSpilledVariable(appSessionId);
                c00422.Z$0 = z2;
                c00422.label = 2;
            }
        } else {
            MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder2 = this.eventRecorder;
            String facilityId2 = SessionExtKt.getFacilityId(this.session);
            CalculatedCart calculatedCart3 = this.calculatedCart;
            String appSessionId2 = calculatedCart3 != null ? calculatedCart3.getAppSessionId() : null;
            mobileCheckoutCheckoutEventRecorder2.getOrderTotal(new MobileCheckoutCheckoutEventRecorder.GetOrderTotalParams.Failure(null, null, facilityId2, appSessionId2 == null ? "" : appSessionId2, z.a(calculatedCartResponse.getError()), null, 35, null));
            loadCheckoutStateError(new States.OrderTotalError(new ErrorMessageCopies(this.copyProvider.getCheckoutErrorTitle(), this.copyProvider.getCheckoutErrorDescription(), this.copyProvider.getCheckoutRetryButton()), this.copyProvider.getCheckoutErrorTitle()));
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object callOrderTotal$default(CheckoutViewModel checkoutViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return checkoutViewModel.callOrderTotal(z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence callOrderTotal$lambda$0(Fee fee) {
        Intrinsics.checkNotNullParameter(fee, "fee");
        return fee.getName() + ScanAndGoConstantsKt.COLON_CHARACTER + fee.getAmount();
    }

    private final List<StoredValueCard> findStoreValueCards() {
        List<BasicCardDetails> list = this.basicCardDetailsList;
        if (list == null) {
            return null;
        }
        ArrayList<BasicCardDetails> arrayList = new ArrayList();
        for (Object obj : list) {
            BasicCardDetails basicCardDetails = (BasicCardDetails) obj;
            if ((basicCardDetails != null ? basicCardDetails.getCardType() : null) != CardTypeEnum.GIFT_CARD) {
                if ((basicCardDetails != null ? basicCardDetails.getCardType() : null) == CardTypeEnum.REWARDS_CARD) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (BasicCardDetails basicCardDetails2 : arrayList) {
            StoredValueCard storedValueCard = basicCardDetails2 != null ? PaymentExtKt.toStoredValueCard(basicCardDetails2) : null;
            if (storedValueCard != null) {
                arrayList2.add(storedValueCard);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getPaymentMethodTypes() {
        List<BasicCardDetails> list = this.basicCardDetailsList;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BasicCardDetails basicCardDetails : list) {
            String cardProductName = basicCardDetails != null ? basicCardDetails.getCardProductName() : null;
            if (cardProductName != null) {
                arrayList.add(cardProductName);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getPaymentSession(AppSession appSession, Continuation<? super PaymentSession> continuation) {
        return kotlinx.coroutines.i.g(this.dispatcherProvider.default(), new AnonymousClass2(appSession, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String handleAPPPaymentErrors(String errorKey, List<BagItem> bagItems, Throwable throwable) {
        String str;
        APPPaymentError aPPPaymentError = new APPPaymentError(throwable);
        if (errorKey != null && !StringsKt.isBlank(errorKey)) {
            str = ScanAndGoCrashHelperErrorDesc.PAYMENT_AUTH_NOT_AUTHORIZED;
        } else if (aPPPaymentError.isSocketTimeOutException()) {
            str = ScanAndGoCrashHelperErrorDesc.PAYMENT_AUTH_TIMEOUT;
        } else {
            str = aPPPaymentError.isUnSuccessStatusException() ? ScanAndGoCrashHelperErrorDesc.PAYMENT_AUTH_SERVICE_FAILED : ScanAndGoCrashHelperErrorDesc.PAYMENT_AUTH_FAILED_OTHER;
        }
        this.crashHelper.recordPaymentError(str, bagItems, throwable);
        return str;
    }

    private final void handleAPPWidgetError(Throwable throwable) {
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
        String facilityId = SessionExtKt.getFacilityId(this.session);
        CalculatedCart calculatedCart = this.calculatedCart;
        mobileCheckoutCheckoutEventRecorder.paymentSheet(new MobileCheckoutCheckoutEventRecorder.PaymentSheet.Failure(null, null, facilityId, calculatedCart != null ? calculatedCart.getAppSessionId() : null, MobileCheckoutCheckoutEventRecorder.ErrorType.PaymentSheetInitialization, throwable != null ? z.a(throwable) : null, 3, null));
        this.crashHelper.recordPaymentError(ScanAndGoCrashHelperErrorDesc.PAYMENT_AUTH_FAILED_OTHER, this.bagItems, new Throwable(THROWABLE_APP_NOT_INITIALIZED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCheckoutErrors(Throwable throwable) {
        ServiceError serviceError = new ServiceError(throwable);
        serviceError.isSessionExpired();
        this.mutableCheckoutEventsLiveData.postValue(serviceError.isSessionExpired() ? new Events.CheckoutFailedCartExpired(new ErrorMessageCopies(this.copyProvider.getCheckoutErrorSessionExpired(), this.copyProvider.getCheckoutErrorMessage(), this.copyProvider.getCheckoutErrorSecondaryButton())) : new Events.CheckoutFailed(this.copyProvider.getCheckoutErrorOrderError(), this.copyProvider.getCheckoutErrorTitle()));
    }

    private final f2 handlePaymentAnalytics(PaymentsAnalyticsEvent event, Map<String, String> contextMap) {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00471(event, contextMap, null), 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ f2 handlePaymentAnalytics$default(CheckoutViewModel checkoutViewModel, PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return checkoutViewModel.handlePaymentAnalytics(paymentsAnalyticsEvent, map);
    }

    private final void loadCheckoutStateError(States errorState) {
        this.mutableCheckoutStatesLiveData.postValue(errorState);
    }

    static /* synthetic */ void loadCheckoutStateError$default(CheckoutViewModel checkoutViewModel, States states, int i, Object obj) {
        if ((i & 1) != 0) {
            states = new States.Error(checkoutViewModel.copyProvider.getCheckoutErrorTryAgain(), checkoutViewModel.copyProvider.getCheckoutErrorTitle());
        }
        checkoutViewModel.loadCheckoutStateError(states);
    }

    private final String mapKeyErrorToPaymentMethod(String errorKey) {
        if (StringsKt.contains$default(errorKey, ScanAndGoConstantsKt.PAYMENT_KEY_ERROR_CREDIT_CARD, false, 2, (Object) null)) {
            return this.copyProvider.getCheckoutPaymentErrorCreditCard();
        }
        if (StringsKt.contains$default(errorKey, "d_gift_card", false, 2, (Object) null)) {
            return this.copyProvider.getCheckoutPaymentErrorDisneyGiftCard();
        }
        if (StringsKt.contains$default(errorKey, "d_rewards_card", false, 2, (Object) null)) {
            return this.copyProvider.getCheckoutPaymentErrorDisneyRewardRedemptionCard();
        }
        if (StringsKt.contains$default(errorKey, ScanAndGoConstantsKt.PAYMENT_KEY_ERROR_DEBIT_CARD, false, 2, (Object) null)) {
            return this.copyProvider.getCheckoutPaymentErrorDebitCard();
        }
        return StringsKt.contains$default(errorKey, ScanAndGoConstantsKt.PAYMENT_KEY_ERROR_DVIC, false, 2, (Object) null) ? this.copyProvider.getCheckoutPaymentErrorDisneyVisaCard() : this.copyProvider.getCheckoutPaymentTitle();
    }

    private final boolean needToReloadPaymentFragment(String newSessionToken) {
        CalculatedCart calculatedCart = this.calculatedCart;
        return calculatedCart != null && (Intrinsics.areEqual(calculatedCart.getAppSession().getSessionToken(), newSessionToken) ^ true);
    }

    public static /* synthetic */ void onSessionLoaded$default(CheckoutViewModel checkoutViewModel, boolean z, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        checkoutViewModel.onSessionLoaded(z, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String processingCardErrorText(String errorKey) {
        String strCheckoutErrorPayment;
        return (errorKey == null || (strCheckoutErrorPayment = this.copyProvider.checkoutErrorPayment(mapKeyErrorToPaymentMethod(errorKey))) == null) ? this.copyProvider.getCheckoutErrorOrderError() : strCheckoutErrorPayment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSubmitOrderFailure(String errorDescription) {
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
        String facilityId = SessionExtKt.getFacilityId(this.session);
        CalculatedCart calculatedCart = this.calculatedCart;
        mobileCheckoutCheckoutEventRecorder.submitOrder(new MobileCheckoutCheckoutEventRecorder.SubmitOrderParams.Failure(null, null, null, errorDescription, facilityId, calculatedCart != null ? calculatedCart.getAppSessionId() : null, 7, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object saveOrderInDatabase(Facility facility, CheckoutOrder checkoutOrder, long j, Continuation<? super Unit> continuation) {
        C00491 c00491;
        Facility facility2;
        CheckoutOrder checkoutOrder2;
        String id;
        String str;
        if (continuation instanceof C00491) {
            c00491 = (C00491) continuation;
            int i = c00491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00491.label = i - Integer.MIN_VALUE;
            } else {
                c00491 = new C00491(continuation);
            }
        } else {
            c00491 = new C00491(continuation);
        }
        C00491 c00492 = c00491;
        Object obj = c00492.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00492.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
            String id2 = facility.getId();
            String str2 = id2 == null ? "" : id2;
            CalculatedCart calculatedCart = this.calculatedCart;
            mobileCheckoutCheckoutEventRecorder.saveOrderLocally(new MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Begin(null, null, str2, calculatedCart != null ? calculatedCart.getAppSessionId() : null, checkoutOrder.getSignedCart().getOrderId(), 3, null));
            try {
                OrdersRepository ordersRepository = this.ordersRepository;
                c00492.L$0 = facility;
                c00492.L$1 = checkoutOrder;
                c00492.J$0 = j;
                c00492.label = 1;
                if (ordersRepository.saveOrder(facility, checkoutOrder, j, c00492) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                facility2 = facility;
                checkoutOrder2 = checkoutOrder;
            } catch (Exception e) {
                e = e;
                facility2 = facility;
                checkoutOrder2 = checkoutOrder;
                MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder2 = this.eventRecorder;
                id = facility2.getId();
                if (id == null) {
                    str = "";
                } else {
                    str = id;
                }
                CalculatedCart calculatedCart2 = this.calculatedCart;
                if (calculatedCart2 != null) {
                }
                mobileCheckoutCheckoutEventRecorder2.saveOrderLocally(new MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure(null, null, null, z.a(e), e.getMessage(), str, appSessionId, checkoutOrder2.getConfirmationId(), checkoutOrder2.getSignedCart().getOrderId(), 7, null));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            checkoutOrder2 = (CheckoutOrder) c00492.L$1;
            facility2 = (Facility) c00492.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder3 = this.eventRecorder;
                id = facility2.getId();
                if (id == null) {
                    str = "";
                } else {
                    str = id;
                }
                CalculatedCart calculatedCart3 = this.calculatedCart;
                String appSessionId = calculatedCart3 != null ? calculatedCart3.getAppSessionId() : null;
                mobileCheckoutCheckoutEventRecorder3.saveOrderLocally(new MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Failure(null, null, null, z.a(e), e.getMessage(), str, appSessionId, checkoutOrder2.getConfirmationId(), checkoutOrder2.getSignedCart().getOrderId(), 7, null));
            }
        }
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder4 = this.eventRecorder;
        String id3 = facility2.getId();
        String str3 = id3 == null ? "" : id3;
        CalculatedCart calculatedCart4 = this.calculatedCart;
        mobileCheckoutCheckoutEventRecorder4.saveOrderLocally(new MobileCheckoutCheckoutEventRecorder.SaveOrderLocallyParams.Success(null, null, str3, calculatedCart4 != null ? calculatedCart4.getAppSessionId() : null, checkoutOrder2.getConfirmationId(), checkoutOrder2.getSignedCart().getOrderId(), 3, null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object showCalculatedCart$default(CheckoutViewModel checkoutViewModel, boolean z, AnalyticsStatesAndActions analyticsStatesAndActions, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            analyticsStatesAndActions = null;
        }
        return checkoutViewModel.showCalculatedCart(z, analyticsStatesAndActions, continuation);
    }

    private final f2 trackCheckoutStateAnalytic(String alertTitle, String alertMessage) {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00511(alertTitle, alertMessage, null), 2, (Object) null);
    }

    static /* synthetic */ f2 trackCheckoutStateAnalytic$default(CheckoutViewModel checkoutViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return checkoutViewModel.trackCheckoutStateAnalytic(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackPaymentSheetAction$default(CheckoutViewModel checkoutViewModel, PaymentsAnalyticsEvent paymentsAnalyticsEvent, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        checkoutViewModel.trackPaymentSheetAction(paymentsAnalyticsEvent, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateCheckoutReady() {
        float f;
        SignedCart signedCart;
        CalculatedCart calculatedCart = this.calculatedCart;
        Float fValueOf = (calculatedCart == null || (signedCart = calculatedCart.getSignedCart()) == null) ? null : Float.valueOf(signedCart.getTotal());
        List<StoredValueCard> listFindStoreValueCards = findStoreValueCards();
        if (listFindStoreValueCards != null) {
            Iterator<T> it = listFindStoreValueCards.iterator();
            double chargedAmount = 0.0d;
            while (it.hasNext()) {
                chargedAmount += (double) ((StoredValueCard) it.next()).getChargedAmount();
            }
            f = (float) chargedAmount;
        } else {
            f = 0.0f;
        }
        this.mutableCheckoutEventsLiveData.postValue(new Events.UpdateTotal(this.paymentInformationComplete, listFindStoreValueCards, Float.valueOf(Math.max(fValueOf != null ? fValueOf.floatValue() - f : 0.0f, 0.0f))));
    }

    @NotNull
    public final f2 callCheckout() {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @NotNull
    public final f2 cancelOrder() {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00431(null), 2, (Object) null);
    }

    @NotNull
    public final f2 cardsAreReadyToBeProcessed(boolean ready, @Nullable List<BasicCardDetails> basicCardDetailsListProcessed) {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00441(ready, basicCardDetailsListProcessed, null), 2, (Object) null);
    }

    @NotNull
    public final f2 checkoutWithCards(boolean processed, @Nullable ProcessedCards processedCards, @Nullable Throwable throwable) {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00451(processedCards, this, throwable, null), 2, (Object) null);
    }

    public final boolean disableBackButton() {
        Events events = (Events) this.mutableCheckoutEventsLiveData.getValue();
        return Intrinsics.areEqual(events, Events.ProcessingPayment.INSTANCE) || Intrinsics.areEqual(events, Events.CheckoutLoading.INSTANCE);
    }

    @NotNull
    public final m0<Events> getCheckoutEventsLiveData() {
        return this.mutableCheckoutEventsLiveData;
    }

    @NotNull
    public final m0<States> getCheckoutStatesLiveData() {
        return this.mutableCheckoutStatesLiveData;
    }

    @NotNull
    public final m0<Facility> getStoreLiveData() {
        return this.storeMutableLiveData;
    }

    @NotNull
    public final f2 handleAnalytics(@NotNull AnalyticsStatesAndActions analytic) {
        Intrinsics.checkNotNullParameter(analytic, "analytic");
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00461(analytic, null), 2, (Object) null);
    }

    public final void initializeCheckoutItems() {
        if (this.mutableCheckoutStatesLiveData.getValue() != null) {
            return;
        }
        loadCalculatedCart();
    }

    @NotNull
    public final f2 loadCalculatedCart() {
        return kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new C00481(null), 2, (Object) null);
    }

    public final void onAppliedAmountChange(@NotNull DisplayCard card) {
        Object objJ;
        String maskedCardNumber;
        Intrinsics.checkNotNullParameter(card, "card");
        List<BasicCardDetails> list = this.basicCardDetailsList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                objJ = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                BasicCardDetails basicCardDetails = (BasicCardDetails) next;
                if (basicCardDetails != null && (maskedCardNumber = basicCardDetails.getMaskedCardNumber()) != null) {
                    objJ = y.j(maskedCardNumber);
                }
                if (Intrinsics.areEqual(objJ, y.j(card.getDisplayNumber()))) {
                    objJ = next;
                    break;
                }
            }
            BasicCardDetails basicCardDetails2 = (BasicCardDetails) objJ;
            if (basicCardDetails2 != null) {
                basicCardDetails2.setAppliedAmount(card.getAppliedAmount());
                basicCardDetails2.setBalance(card.getBalance());
            }
        }
        validateCheckoutReady();
    }

    public final void onCanModifyAmount(boolean canModify) {
        this.disneyVisaDiscountHelper.canModifyAmount(canModify);
    }

    public final void onSessionLoaded(boolean loaded, @Nullable Throwable throwable) {
        this.appWidgetLoaded = loaded;
        this.disneyVisaDiscountHelper.paymentSessionLoaded(loaded);
        this.mutableCheckoutEventsLiveData.setValue(new Events.AppWidgetLoaded(loaded, new ErrorMessageCopies(this.copyProvider.getCheckoutErrorTitle(), this.copyProvider.getCheckoutErrorDescription(), this.copyProvider.getCheckoutRetryButton())));
        if (!loaded) {
            handleAPPWidgetError(throwable);
            return;
        }
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
        String facilityId = SessionExtKt.getFacilityId(this.session);
        CalculatedCart calculatedCart = this.calculatedCart;
        String appSessionId = calculatedCart != null ? calculatedCart.getAppSessionId() : null;
        CalculatedCart calculatedCart2 = this.calculatedCart;
        mobileCheckoutCheckoutEventRecorder.paymentSheet(new MobileCheckoutCheckoutEventRecorder.PaymentSheet.Success(null, null, facilityId, appSessionId, calculatedCart2 != null ? calculatedCart2.isDisneyVisaCardDiscountApplied() : false, 3, null));
    }

    public final void onUserPaymentSheetEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.disneyVisaDiscountHelper.guestInteraction();
        handlePaymentAnalytics$default(this, event, null, 2, null);
    }

    public final void openFAQDiscountsLink() {
        this.mutableCheckoutEventsLiveData.postValue(new Events.OpenLink(this.copyProvider.getCheckoutDiscountTitle(), this.configuration.getDiscountFaqURL()));
    }

    public final void openTermsAndConditions() {
        this.mutableCheckoutEventsLiveData.postValue(new Events.OpenLink(this.copyProvider.getCheckoutGetTermsAndConditionsTitleTermsOfUse(), this.configuration.getTermsAndConditions()));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:37:0x012f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object showCalculatedCart(boolean z, @Nullable AnalyticsStatesAndActions analyticsStatesAndActions, @NotNull Continuation<? super Unit> continuation) {
        C00501 c00501;
        CalculatedCart calculatedCart;
        PaymentSession paymentSession;
        AnalyticsStatesAndActions analyticsStatesAndActions2;
        CalculatedCart calculatedCart2;
        ShoppingBag shoppingBag;
        List<CheckoutItem> items;
        ShoppingBag shoppingBag2;
        OrderTotal orderTotal;
        if (continuation instanceof C00501) {
            c00501 = (C00501) continuation;
            int i = c00501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00501.label = i - Integer.MIN_VALUE;
            } else {
                c00501 = new C00501(continuation);
            }
        } else {
            c00501 = new C00501(continuation);
        }
        Object obj = c00501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00501.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            calculatedCart = this.calculatedCart;
            if (calculatedCart != null) {
                this.shoppingBag = this.shoppingBagMapper.getShoppingBagFromSignedShoppingBag(calculatedCart.getSignedCart());
                if (z) {
                    paymentSession = null;
                    analyticsStatesAndActions2 = analyticsStatesAndActions;
                } else {
                    AppSession appSession = calculatedCart.getAppSession();
                    c00501.L$0 = analyticsStatesAndActions;
                    c00501.L$1 = calculatedCart;
                    c00501.Z$0 = z;
                    c00501.I$0 = 0;
                    c00501.label = 1;
                    Object paymentSession2 = getPaymentSession(appSession, c00501);
                    if (paymentSession2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = paymentSession2;
                    calculatedCart2 = calculatedCart;
                    analyticsStatesAndActions2 = analyticsStatesAndActions;
                }
                r0<States> r0Var = this.mutableCheckoutStatesLiveData;
                shoppingBag = this.shoppingBag;
                if (shoppingBag != null) {
                    items = shoppingBag.getItems();
                } else {
                    items = null;
                }
                shoppingBag2 = this.shoppingBag;
                if (shoppingBag2 != null) {
                    orderTotal = shoppingBag2.getOrderTotal();
                } else {
                    orderTotal = null;
                }
                List<Discount> discountSummary = calculatedCart.getSignedCart().getDiscountSummary();
                DisneyVisaDiscountDisclaimerState disneyVisaDiscountState = this.disneyVisaDiscountHelper.getDisneyVisaDiscountState();
                String checkoutItemTotalTitle = this.copyProvider.getCheckoutItemTotalTitle();
                String checkoutItemOriginalPrice = this.copyProvider.getCheckoutItemOriginalPrice();
                String checkoutItemTotalDiscount = this.copyProvider.getCheckoutItemTotalDiscount();
                String checkoutItemSubTotal = this.copyProvider.getCheckoutItemSubTotal();
                String checkoutItemTaxes = this.copyProvider.getCheckoutItemTaxes();
                String checkoutItemTotalTitle2 = this.copyProvider.getCheckoutItemTotalTitle();
                String checkoutItemPrices = this.copyProvider.getCheckoutItemPrices();
                ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
                ShoppingBag shoppingBag3 = this.shoppingBag;
                r0Var.postValue(new States.SuccessfullyInitialized(paymentSession, items, orderTotal, discountSummary, disneyVisaDiscountState, new PaymentSummaryModel(checkoutItemTotalTitle, checkoutItemOriginalPrice, checkoutItemTotalDiscount, checkoutItemSubTotal, checkoutItemTaxes, checkoutItemTotalTitle2, checkoutItemPrices, scanAndGoCopyProvider.checkoutConfirmationPaymentItemCount(BagItemsExtKt.getTotalQuantity(shoppingBag3 != null ? shoppingBag3.getItems() : null)), this.copyProvider.getCheckoutFeesSectionTitle()), new InitCopiesCheckout(this.copyProvider.getCheckoutPurchaseButton(), this.copyProvider.getCheckoutPaymentHeaderTitle(), this.copyProvider.getCheckoutOfficialCardTitle(), this.copyProvider.getCheckoutTitleScreen()), new TermsAndConditionsCopy(this.copyProvider.getCheckoutGetTermsAndConditions(), this.copyProvider.getCheckoutGetTermsAndConditionsTitleTermsOfUse(), this.copyProvider.getCheckoutDiscountTitle()), calculatedCart.getSignedCart().getFees()));
                if (analyticsStatesAndActions2 != null) {
                    handleAnalytics(analyticsStatesAndActions2);
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        calculatedCart2 = (CalculatedCart) c00501.L$1;
        analyticsStatesAndActions2 = (AnalyticsStatesAndActions) c00501.L$0;
        ResultKt.throwOnFailure(obj);
        paymentSession = (PaymentSession) obj;
        calculatedCart = calculatedCart2;
        r0<States> r0Var2 = this.mutableCheckoutStatesLiveData;
        shoppingBag = this.shoppingBag;
        if (shoppingBag != null) {
            items = shoppingBag.getItems();
        } else {
            items = null;
        }
        shoppingBag2 = this.shoppingBag;
        if (shoppingBag2 != null) {
            orderTotal = shoppingBag2.getOrderTotal();
        } else {
            orderTotal = null;
        }
        List<Discount> discountSummary2 = calculatedCart.getSignedCart().getDiscountSummary();
        DisneyVisaDiscountDisclaimerState disneyVisaDiscountState2 = this.disneyVisaDiscountHelper.getDisneyVisaDiscountState();
        String checkoutItemTotalTitle3 = this.copyProvider.getCheckoutItemTotalTitle();
        String checkoutItemOriginalPrice2 = this.copyProvider.getCheckoutItemOriginalPrice();
        String checkoutItemTotalDiscount2 = this.copyProvider.getCheckoutItemTotalDiscount();
        String checkoutItemSubTotal2 = this.copyProvider.getCheckoutItemSubTotal();
        String checkoutItemTaxes2 = this.copyProvider.getCheckoutItemTaxes();
        String checkoutItemTotalTitle4 = this.copyProvider.getCheckoutItemTotalTitle();
        String checkoutItemPrices2 = this.copyProvider.getCheckoutItemPrices();
        ScanAndGoCopyProvider scanAndGoCopyProvider2 = this.copyProvider;
        ShoppingBag shoppingBag4 = this.shoppingBag;
        r0Var2.postValue(new States.SuccessfullyInitialized(paymentSession, items, orderTotal, discountSummary2, disneyVisaDiscountState2, new PaymentSummaryModel(checkoutItemTotalTitle3, checkoutItemOriginalPrice2, checkoutItemTotalDiscount2, checkoutItemSubTotal2, checkoutItemTaxes2, checkoutItemTotalTitle4, checkoutItemPrices2, scanAndGoCopyProvider2.checkoutConfirmationPaymentItemCount(BagItemsExtKt.getTotalQuantity(shoppingBag4 != null ? shoppingBag4.getItems() : null)), this.copyProvider.getCheckoutFeesSectionTitle()), new InitCopiesCheckout(this.copyProvider.getCheckoutPurchaseButton(), this.copyProvider.getCheckoutPaymentHeaderTitle(), this.copyProvider.getCheckoutOfficialCardTitle(), this.copyProvider.getCheckoutTitleScreen()), new TermsAndConditionsCopy(this.copyProvider.getCheckoutGetTermsAndConditions(), this.copyProvider.getCheckoutGetTermsAndConditionsTitleTermsOfUse(), this.copyProvider.getCheckoutDiscountTitle()), calculatedCart.getSignedCart().getFees()));
        if (analyticsStatesAndActions2 != null) {
            handleAnalytics(analyticsStatesAndActions2);
        }
        return Unit.INSTANCE;
    }

    public final void startCheckout() {
        if (this.purchasedByApp) {
            callCheckout();
            return;
        }
        MobileCheckoutCheckoutEventRecorder mobileCheckoutCheckoutEventRecorder = this.eventRecorder;
        String facilityId = SessionExtKt.getFacilityId(this.session);
        CalculatedCart calculatedCart = this.calculatedCart;
        mobileCheckoutCheckoutEventRecorder.authorizePayment(new MobileCheckoutCheckoutEventRecorder.AuthorizePaymentParams.Begin(null, null, facilityId, calculatedCart != null ? calculatedCart.getAppSessionId() : null, 3, null));
        this.mutableCheckoutEventsLiveData.postValue(Events.ProcessingPayment.INSTANCE);
    }

    public final void trackCheckoutWhenPurchase(@Nullable String errorKey, @Nullable Throwable throwable) {
        if (errorKey != null && StringsKt.contains$default(errorKey, "d_gift_card", false, 2, (Object) null)) {
            trackCheckoutStateAnalytic(GIFT_CARD_TITLE, throwable != null ? throwable.getLocalizedMessage() : null);
        } else {
            if (errorKey == null || !StringsKt.contains$default(errorKey, "d_rewards_card", false, 2, (Object) null)) {
                return;
            }
            trackCheckoutStateAnalytic(REWARDS_CARD_TITLE, throwable != null ? throwable.getLocalizedMessage() : null);
        }
    }

    public final void trackPaymentSheetAction(@NotNull PaymentsAnalyticsEvent event, @Nullable Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        handlePaymentAnalytics(event, contextMap);
    }

    public final void updateStoreHeader() {
        Facility facility = this.session.getFacility();
        if (facility != null) {
            this.storeMutableLiveData.postValue(facility);
        }
    }
}
