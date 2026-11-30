package com.disney.wdpro.sag.data.repository.checkout;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.fnb.commons.util.w;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.AppSession;
import com.disney.wdpro.sag.checkout.model.CalculatedCart;
import com.disney.wdpro.sag.checkout.model.CalculatedCartResponse;
import com.disney.wdpro.sag.checkout.model.CheckoutOrder;
import com.disney.wdpro.sag.checkout.model.SubmitOrderModel;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.confirmation.OrderConfirmationFragment;
import com.disney.wdpro.sag.data.configuration.ScanAndGoFeatureToggles;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.datasource.database.mapper.OrderMapper;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.datasource.database.orders.OrdersDao;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.model.ShoppingBag;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.mapper.CheckoutItemMapper;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import com.disney.wdpro.sag.data.service.metadata.GuestMetadataWrapper;
import com.disney.wdpro.sag.data.service.metadata.ScanAndGoCheckoutRequestUtilsKt;
import com.disney.wdpro.sag.data.service.metadata.manager.ScanAndGoTrustDefenderManager;
import com.disney.wdpro.sag.data.service.model.CalculatedCartRequest;
import com.disney.wdpro.sag.data.service.model.CalculatedCartResponseWithError;
import com.disney.wdpro.sag.data.service.model.CancelOrderRequest;
import com.disney.wdpro.sag.data.service.model.CartItem;
import com.disney.wdpro.sag.data.service.model.CheckoutCartRequest;
import com.disney.wdpro.sag.data.service.model.CheckoutResponse;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.data.service.model.PaymentType;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.ProfileEnvironment;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^By\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b#\u0010$J@\u0010-\u001a\u00020,2\b\u0010%\u001a\u0004\u0018\u00010 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010&2\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0004\b-\u0010.J\u001c\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010/H\u0096@¢\u0006\u0004\b2\u00103J(\u0010:\u001a\u0002092\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002012\u0006\u00108\u001a\u000207H\u0096@¢\u0006\u0004\b:\u0010;J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020<0&H\u0096@¢\u0006\u0004\b=\u0010>J\u0018\u0010@\u001a\u00020<2\u0006\u0010?\u001a\u00020 H\u0096@¢\u0006\u0004\b@\u0010$J\u0010\u0010B\u001a\u00020AH\u0096@¢\u0006\u0004\bB\u0010>J\"\u0010E\u001a\u0004\u0018\u00010*2\u0006\u0010!\u001a\u00020 2\u0006\u0010D\u001a\u00020CH\u0096@¢\u0006\u0004\bE\u0010FJ \u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020 2\u0006\u0010I\u001a\u00020HH\u0096@¢\u0006\u0004\bK\u0010LR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010QR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010RR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010TR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010UR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010VR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010XR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010YR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl;", "Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepository;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "scanAndGoApiClient", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "ordersDao", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "bagItemMapper", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "checkoutItemMapper", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "orderMapper", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "signedShoppingBagMapper", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "scanAndGoTrustDefenderManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/commons/x;", "time", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "scanAndGoFeatureToggles", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/commons/x;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;)V", "", "orderId", "Lcom/google/gson/JsonObject;", "generateGuestMetadata", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOrderId", "", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItems", "paymentTypes", "", "paymentMethodsCoverFullBalance", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCartResponse;", "getOrderTotal", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/checkout/model/SubmitOrderModel;", "submitOrderModel", "Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;", "submitOrder", "(Lcom/disney/wdpro/sag/checkout/model/SubmitOrderModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "checkoutOrder", "", OrderConfirmationFragment.PURCHASE_DATE, "", "saveOrder", "(Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/sag/checkout/model/CheckoutOrder;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", "getAllUserOrders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oderId", "getOrderById", "", "deleteAllOrders", "Lcom/disney/wdpro/sag/checkout/model/AppSession;", "appSession", "cancelOrder", "(Ljava/lang/String;Lcom/disney/wdpro/sag/checkout/model/AppSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeId", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "bannerPage", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerResponse;", "getDvicBannerContent", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "Lcom/disney/wdpro/sag/data/datasource/database/orders/OrdersDao;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/CheckoutItemMapper;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/OrderMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "Lcom/disney/wdpro/sag/data/service/metadata/manager/ScanAndGoTrustDefenderManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/commons/x;", "Lkotlinx/coroutines/l0;", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoFeatureToggles;", "Lcom/disney/wdpro/sag/data/model/ShoppingBag;", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/data/model/ShoppingBag;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrdersRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrdersRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n1563#2:225\n1634#2,3:226\n*S KotlinDebug\n*F\n+ 1 OrdersRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl\n*L\n137#1:225\n137#1:226,3\n*E\n"})
public final class OrdersRepositoryImpl implements OrdersRepository {

    @NotNull
    private static final String GUEST_METADATA_NULL_MESSAGE = "GuestMetadata is null";

    @NotNull
    private static final String STORE_NULL_MESSAGE = "Store is null";

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final BagItemMapper bagItemMapper;

    @NotNull
    private final ShoppingBag cart;

    @NotNull
    private final CheckoutItemMapper checkoutItemMapper;

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final OrderMapper orderMapper;

    @NotNull
    private final OrdersDao ordersDao;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @NotNull
    private final ProfileManager profileManager;

    @NotNull
    private final ScanAndGoApiClient scanAndGoApiClient;

    @NotNull
    private final ScanAndGoFeatureToggles scanAndGoFeatureToggles;

    @NotNull
    private final ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final SignedShoppingBagMapper signedShoppingBagMapper;

    @NotNull
    private final x time;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl$Companion;", "", "<init>", "()V", "STORE_NULL_MESSAGE", "", "GUEST_METADATA_NULL_MESSAGE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$generateGuestMetadata$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/google/gson/JsonObject;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/google/gson/JsonObject;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$generateGuestMetadata$2", f = "OrdersRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ String $orderId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$orderId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrdersRepositoryImpl.this.new AnonymousClass2(this.$orderId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            a.a(OrdersRepositoryImpl.this.authenticationManager);
            Profile profile = OrdersRepositoryImpl.this.session.getProfile();
            if (profile == null) {
                OrdersRepositoryImpl ordersRepositoryImpl = OrdersRepositoryImpl.this;
                ordersRepositoryImpl.session.setProfile(ordersRepositoryImpl.profileManager.getProfile());
                profile = ordersRepositoryImpl.session.getProfile();
            }
            Profile profile2 = profile;
            List<CartItem> cartItemsFromBagItems = OrdersRepositoryImpl.this.bagItemMapper.getCartItemsFromBagItems(OrdersRepositoryImpl.this.cart.getBagItems());
            Facility facility = OrdersRepositoryImpl.this.session.getFacility();
            if (facility == null) {
                return null;
            }
            OrdersRepositoryImpl ordersRepositoryImpl2 = OrdersRepositoryImpl.this;
            return ScanAndGoCheckoutRequestUtilsKt.buildGuestMetaData(new GuestMetadataWrapper(this.$orderId, facility, profile2, cartItemsFromBagItems, ordersRepositoryImpl2.time, ordersRepositoryImpl2.authenticationManager, ordersRepositoryImpl2.scanAndGoTrustDefenderManager), ordersRepositoryImpl2.scanAndGoFeatureToggles, w.d(profile2), w.b(profile2, ordersRepositoryImpl2.time)).toJsonObject(ordersRepositoryImpl2.profileEnvironment);
        }

        public final Object invoke(p0 p0Var, Continuation<? super JsonObject> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$getOrderTotal$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/sag/checkout/model/CalculatedCartResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/sag/checkout/model/CalculatedCartResponse;"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$getOrderTotal$2", f = "OrdersRepositoryImpl.kt", i = {0, 0, 0, 0, 0, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX}, l = {83, 102}, m = "invokeSuspend", n = {"$this$withContext", "store", "orderId", "bagItemsRequest", "facilityId", "$this$withContext", "store", "orderId", "bagItemsRequest", "facilityId", "guestMetadata", "calculatedCartRequest"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nOrdersRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrdersRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl$getOrderTotal$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n1563#2:225\n1634#2,3:226\n*S KotlinDebug\n*F\n+ 1 OrdersRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/checkout/OrdersRepositoryImpl$getOrderTotal$2\n*L\n97#1:225\n97#1:226,3\n*E\n"})
    static final class C00662 extends SuspendLambda implements Function2<p0, Continuation<? super CalculatedCartResponse>, Object> {
        final /* synthetic */ List<BagItem> $bagItems;
        final /* synthetic */ String $currentOrderId;
        final /* synthetic */ boolean $paymentMethodsCoverFullBalance;
        final /* synthetic */ List<String> $paymentTypes;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00662(String str, List<BagItem> list, List<String> list2, boolean z, Continuation<? super C00662> continuation) {
            super(2, continuation);
            this.$currentOrderId = str;
            this.$bagItems = list;
            this.$paymentTypes = list2;
            this.$paymentMethodsCoverFullBalance = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00662 c00662 = OrdersRepositoryImpl.this.new C00662(this.$currentOrderId, this.$bagItems, this.$paymentTypes, this.$paymentMethodsCoverFullBalance, continuation);
            c00662.L$0 = obj;
            return c00662;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x012a, code lost:
        
            if (r1 == r2) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Facility facility;
            String str;
            String oneSourceId;
            Object objGenerateGuestMetadata;
            List<CartItem> list;
            ArrayList arrayList;
            Object objCalculateCart;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                facility = OrdersRepositoryImpl.this.session.getFacility();
                if (facility == null) {
                    return new CalculatedCartResponse(null, new Exception(OrdersRepositoryImpl.STORE_NULL_MESSAGE));
                }
                String strGenerateOrderId = this.$currentOrderId;
                if (strGenerateOrderId == null) {
                    strGenerateOrderId = OrdersRepositoryImpl.this.session.generateOrderId();
                }
                str = strGenerateOrderId;
                List<CartItem> cartItemsFromBagItems = OrdersRepositoryImpl.this.bagItemMapper.getCartItemsFromBagItems(this.$bagItems);
                oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
                OrdersRepositoryImpl ordersRepositoryImpl = OrdersRepositoryImpl.this;
                this.L$0 = p0Var;
                this.L$1 = SpillingKt.nullOutSpilledVariable(facility);
                this.L$2 = str;
                this.L$3 = cartItemsFromBagItems;
                this.L$4 = oneSourceId;
                this.label = 1;
                objGenerateGuestMetadata = ordersRepositoryImpl.generateGuestMetadata(str, this);
                if (objGenerateGuestMetadata != coroutine_suspended) {
                    list = cartItemsFromBagItems;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                String str2 = (String) this.L$4;
                List<CartItem> list2 = (List) this.L$3;
                str = (String) this.L$2;
                facility = (Facility) this.L$1;
                ResultKt.throwOnFailure(obj);
                oneSourceId = str2;
                list = list2;
                objGenerateGuestMetadata = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objCalculateCart = obj;
            }
            CalculatedCartResponseWithError calculatedCartResponseWithError = (CalculatedCartResponseWithError) objCalculateCart;
            com.disney.wdpro.sag.data.service.model.CalculatedCartResponse calculatedCart = calculatedCartResponseWithError.getCalculatedCart();
            if (calculatedCart == null) {
                return new CalculatedCartResponse(null, calculatedCartResponseWithError.getError());
            }
            return new CalculatedCartResponse(new CalculatedCart(new AppSession(calculatedCart.getAppSession().getAppHash(), calculatedCart.getAppSession().getAppSessionId(), calculatedCart.getAppSession().getAppClientId()), OrdersRepositoryImpl.this.signedShoppingBagMapper.getSignedShoppingBag(calculatedCart.getCart()), calculatedCart.getAppetizeSignedCart(), calculatedCart.isDisneyVisaCardDefaultPayment(), calculatedCart.isDisneyVisaCardDiscountApplied(), calculatedCart.isDisneyVisaCardAffiliation(), calculatedCart.isDisneyVisaEligible()), null);
            Facility facility2 = facility;
            String str3 = str;
            JsonObject jsonObject = (JsonObject) objGenerateGuestMetadata;
            if (jsonObject == null) {
                return new CalculatedCartResponse(null, new Exception(OrdersRepositoryImpl.GUEST_METADATA_NULL_MESSAGE));
            }
            List<String> list3 = this.$paymentTypes;
            if (list3 != null) {
                List<String> list4 = list3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new PaymentType((String) it.next()));
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            CalculatedCartRequest calculatedCartRequest = new CalculatedCartRequest(str3, oneSourceId, list, jsonObject, arrayList, null, this.$paymentMethodsCoverFullBalance, 32, null);
            ScanAndGoApiClient scanAndGoApiClient = OrdersRepositoryImpl.this.scanAndGoApiClient;
            this.L$0 = p0Var;
            this.L$1 = SpillingKt.nullOutSpilledVariable(facility2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(str3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(list);
            this.L$4 = SpillingKt.nullOutSpilledVariable(oneSourceId);
            this.L$5 = SpillingKt.nullOutSpilledVariable(jsonObject);
            this.L$6 = SpillingKt.nullOutSpilledVariable(calculatedCartRequest);
            this.label = 2;
            objCalculateCart = scanAndGoApiClient.calculateCart(calculatedCartRequest, this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super CalculatedCartResponse> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$saveOrder$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl", f = "OrdersRepositoryImpl.kt", i = {0, 0, 0, 0, 0}, l = {147}, m = "saveOrder", n = {ScanAndGoApiPathConstants.PATH_FACILITY, "checkoutOrder", "$this$saveOrder_u24lambda_u240", OrderConfirmationFragment.PURCHASE_DATE, "$i$a$-with-OrdersRepositoryImpl$saveOrder$2"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrdersRepositoryImpl.this.saveOrder(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl$submitOrder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.checkout.OrdersRepositoryImpl", f = "OrdersRepositoryImpl.kt", i = {0, 0, 0}, l = {139}, m = "submitOrder", n = {"submitOrderModel", "store", "checkoutCartRequest"}, s = {"L$0", "L$1", "L$2"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00671 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00671(Continuation<? super C00671> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrdersRepositoryImpl.this.submitOrder(null, this);
        }
    }

    @Inject
    public OrdersRepositoryImpl(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ScanAndGoApiClient scanAndGoApiClient, @NotNull OrdersDao ordersDao, @NotNull BagItemMapper bagItemMapper, @NotNull CheckoutItemMapper checkoutItemMapper, @NotNull OrderMapper orderMapper, @NotNull SignedShoppingBagMapper signedShoppingBagMapper, @NotNull ScanAndGoTrustDefenderManager scanAndGoTrustDefenderManager, @NotNull f fVar, @NotNull ProfileManager profileManager, @NotNull ProfileEnvironment profileEnvironment, @NotNull x xVar, @NotNull l0 l0Var, @NotNull ScanAndGoFeatureToggles scanAndGoFeatureToggles) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(scanAndGoApiClient, "scanAndGoApiClient");
        Intrinsics.checkNotNullParameter(ordersDao, "ordersDao");
        Intrinsics.checkNotNullParameter(bagItemMapper, "bagItemMapper");
        Intrinsics.checkNotNullParameter(checkoutItemMapper, "checkoutItemMapper");
        Intrinsics.checkNotNullParameter(orderMapper, "orderMapper");
        Intrinsics.checkNotNullParameter(signedShoppingBagMapper, "signedShoppingBagMapper");
        Intrinsics.checkNotNullParameter(scanAndGoTrustDefenderManager, "scanAndGoTrustDefenderManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        Intrinsics.checkNotNullParameter(scanAndGoFeatureToggles, "scanAndGoFeatureToggles");
        this.session = scanAndGoSession;
        this.scanAndGoApiClient = scanAndGoApiClient;
        this.ordersDao = ordersDao;
        this.bagItemMapper = bagItemMapper;
        this.checkoutItemMapper = checkoutItemMapper;
        this.orderMapper = orderMapper;
        this.signedShoppingBagMapper = signedShoppingBagMapper;
        this.scanAndGoTrustDefenderManager = scanAndGoTrustDefenderManager;
        this.authenticationManager = fVar;
        this.profileManager = profileManager;
        this.profileEnvironment = profileEnvironment;
        this.time = xVar;
        this.coroutineDispatcher = l0Var;
        this.scanAndGoFeatureToggles = scanAndGoFeatureToggles;
        this.cart = scanAndGoSession.getShoppingBag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateGuestMetadata(String str, Continuation<? super JsonObject> continuation) {
        return i.g(g1.c(), new AnonymousClass2(str, null), continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object cancelOrder(@NotNull String str, @NotNull AppSession appSession, @NotNull Continuation<? super Boolean> continuation) {
        return this.scanAndGoApiClient.cancelOrder(new CancelOrderRequest(str, appSession.getSessionToken(), appSession.getAppClientId()), continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object deleteAllOrders(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.ordersDao.deleteAll());
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object getAllUserOrders(@NotNull Continuation<? super List<Order>> continuation) {
        return this.ordersDao.getAllUserOrders(a.a(this.authenticationManager), continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object getDvicBannerContent(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerResponse> continuation) {
        return this.scanAndGoApiClient.getDvicBanner(str, dviBannerPage, continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object getOrderById(@NotNull String str, @NotNull Continuation<? super Order> continuation) {
        return this.ordersDao.getOrderById(str, continuation);
    }

    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object getOrderTotal(@Nullable String str, @NotNull List<BagItem> list, @Nullable List<String> list2, boolean z, @NotNull Continuation<? super CalculatedCartResponse> continuation) {
        return i.g(this.coroutineDispatcher, new C00662(str, list, list2, z, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object saveOrder(@NotNull Facility facility, @NotNull CheckoutOrder checkoutOrder, long j, @NotNull Continuation<? super Unit> continuation) {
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
        Object objInsert = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInsert);
            OrdersDao ordersDao = this.ordersDao;
            String orderId = checkoutOrder.getSignedCart().getOrderId();
            if (orderId == null) {
                orderId = "";
            }
            Order order = new Order(orderId, checkoutOrder.getSignedCart().getTotal(), checkoutOrder.getSignedCart().getSubtotal(), checkoutOrder.getSignedCart().getTaxes(), j, this.orderMapper.getOrderItemsFromCartWithDiscounts(checkoutOrder.getConfirmationId(), checkoutOrder.getSignedCart().getCartItems()), checkoutOrder.getSignedCart().getTotalDiscount(), checkoutOrder.getSignedCart().getOriginalPrice(), this.orderMapper.getOrderPaymentMethodsFromPaymentMethods(checkoutOrder.getPaymentMethods()), checkoutOrder.getConfirmationId(), this.orderMapper.getOrderStoreFromFinderItem(facility), a.a(this.authenticationManager), this.orderMapper.getOrderDiscountFromDiscounts(checkoutOrder.getSignedCart().getDiscountSummary()), this.orderMapper.getOrderFeesFromCart(checkoutOrder.getSignedCart().getFees()));
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(facility);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(checkoutOrder);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(checkoutOrder);
            anonymousClass1.J$0 = j;
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            objInsert = ordersDao.insert(order, anonymousClass1);
            if (objInsert == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInsert);
        }
        ((Number) objInsert).longValue();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.data.repository.checkout.OrdersRepository
    @Nullable
    public Object submitOrder(@Nullable SubmitOrderModel submitOrderModel, @NotNull Continuation<? super CheckoutOrder> continuation) {
        C00671 c00671;
        ArrayList arrayList;
        if (continuation instanceof C00671) {
            c00671 = (C00671) continuation;
            int i = c00671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00671.label = i - Integer.MIN_VALUE;
            } else {
                c00671 = new C00671(continuation);
            }
        } else {
            c00671 = new C00671(continuation);
        }
        Object objCheckoutProducts = c00671.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00671.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCheckoutProducts);
            Facility facility = this.session.getFacility();
            if (facility != null && submitOrderModel != null) {
                String appSessionId = submitOrderModel.getAppSessionId();
                String orderId = submitOrderModel.getOrderId();
                String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
                List<CartItem> cartItemsFromCartItemWithDiscounts = this.bagItemMapper.getCartItemsFromCartItemWithDiscounts(submitOrderModel.getCartItemsWithDiscounts());
                String appetizeSignedCart = submitOrderModel.getAppetizeSignedCart();
                List<String> paymentTypes = submitOrderModel.getPaymentTypes();
                if (paymentTypes != null) {
                    List<String> list = paymentTypes;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new PaymentType((String) it.next()));
                    }
                    arrayList = arrayList2;
                } else {
                    arrayList = null;
                }
                CheckoutCartRequest checkoutCartRequest = new CheckoutCartRequest(appSessionId, orderId, oneSourceId, cartItemsFromCartItemWithDiscounts, appetizeSignedCart, arrayList);
                ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
                c00671.L$0 = SpillingKt.nullOutSpilledVariable(submitOrderModel);
                c00671.L$1 = SpillingKt.nullOutSpilledVariable(facility);
                c00671.L$2 = SpillingKt.nullOutSpilledVariable(checkoutCartRequest);
                c00671.label = 1;
                objCheckoutProducts = scanAndGoApiClient.checkoutProducts(checkoutCartRequest, c00671);
                if (objCheckoutProducts == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objCheckoutProducts);
        CheckoutResponse checkoutResponse = (CheckoutResponse) objCheckoutProducts;
        if (checkoutResponse != null) {
            return this.checkoutItemMapper.getCheckoutOrderFromCheckoutResponse(checkoutResponse);
        }
        return null;
    }
}
