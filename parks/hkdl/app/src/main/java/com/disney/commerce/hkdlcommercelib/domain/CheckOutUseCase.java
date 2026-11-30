package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.CheckOutRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.PricesCalculateRepository;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductBasketRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketItem;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemData;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreationData;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.PricesCalculateProduct;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.ProductDetail;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.SelectedItemOptionList;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.VoucherRequest;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Product;
import com.disney.commerce.hkdlcommercelib.domain.mapper.BasketMapper;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckOutItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutItemType;
import com.disney.commerce.hkdlcommercelib.features.checkout.mapper.CheckoutMapper;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemWithItemOptionGroupEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateOrderOption;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.requests.BasketCreateVoucher;
import com.disney.commerce.hkdlcommercelib.models.requests.OrderCreateRequest;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.utilities.LocaleUtility;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001VBQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J:\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ6\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00192\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00192\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00192\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%J\u0018\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J4\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u00100Jt\u00101\u001a\u0002022\u0006\u00103\u001a\u00020(2\f\u00104\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020(2\n\b\u0002\u00107\u001a\u0004\u0018\u00010(2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\u00192\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u001e2\b\u0010:\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u0010<J\u0018\u0010=\u001a\u0004\u0018\u00010%2\u0006\u00103\u001a\u00020(H\u0086@¢\u0006\u0002\u0010>J\u0016\u0010?\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0019H\u0086@¢\u0006\u0002\u0010@J>\u0010A\u001a\b\u0012\u0004\u0012\u00020*0\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020!0\u00192\f\u0010B\u001a\b\u0012\u0004\u0012\u00020*0\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020*0\u00192\u0006\u0010D\u001a\u00020\u0017J\"\u0010E\u001a\u00020F2\f\u00104\u001a\b\u0012\u0004\u0012\u00020*0\u00192\f\u0010C\u001a\b\u0012\u0004\u0012\u00020G0\u0019J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020!0\u0019H\u0002J*\u0010J\u001a\b\u0012\u0004\u0012\u00020*0\u00192\f\u0010B\u001a\b\u0012\u0004\u0012\u00020*0\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020!0\u0019H\u0002J_\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u00192\u0006\u0010M\u001a\u00020N2\u0006\u00103\u001a\u00020(2\u0006\u0010O\u001a\u00020I2\u0006\u0010P\u001a\u00020I2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020*0\u00192\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00172\b\u0010Q\u001a\u0004\u0018\u00010I2\b\b\u0002\u0010R\u001a\u00020S¢\u0006\u0002\u0010TJ_\u0010U\u001a\b\u0012\u0004\u0012\u00020L0\u00192\u0006\u0010M\u001a\u00020N2\u0006\u00103\u001a\u00020(2\u0006\u0010O\u001a\u00020I2\u0006\u0010P\u001a\u00020I2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020*0\u00192\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u00172\b\u0010Q\u001a\u0004\u0018\u00010I2\b\b\u0002\u0010R\u001a\u00020S¢\u0006\u0002\u0010TR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;", C4Constants.LogDomain.DEFAULT, "pricesCalculateRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/PricesCalculateRepository;", "profileSessionUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", "checkOutRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/CheckOutRepository;", "configProductListUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;", "productBasketRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductBasketRepository;", "productBasketUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", "productDiscountPriceUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase;", "availabilityUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase;", "basketRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/PricesCalculateRepository;Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;Lcom/disney/commerce/hkdlcommercelib/data/repository/CheckOutRepository;Lcom/disney/commerce/hkdlcommercelib/domain/ConfigProductListUseCase;Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductBasketRepository;Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductDiscountPriceUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase;Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;)V", "pricesCalculate", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "productList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/PricesCalculateProduct;", "vouchers", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/request/VoucherRequest;", "card", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "(Ljava/util/List;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkOutProductList", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "pricing", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "productAvailability", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "mapPricesCalculateProduct", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "item", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "constructBasketCreateOrderOption", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;", "numOfGuest", "pickupMethod", "serveMethod", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkout", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", "listingsId", "items", "firstName", "lastName", "email", "Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateVoucher;", "cardResponse", "orderOptions", "tableNumber", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Lcom/disney/commerce/hkdlcommercelib/models/requests/BasketCreateOrderOption;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvailability", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPricing", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncBasketItemsWithPriceCalculateData", "basketItems", "unavailableItems", "pricesCalculateData", "updateUnavailable", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemData;", "mapAllBasketItemIdsWithoutProduct", C4Constants.LogDomain.DEFAULT, "mapBasketWithProductList", "mapAvailableItemList", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", "context", "Landroid/content/Context;", "maxItemToBuyByTnx", "basketTotalSize", "decimalPlace", "isDimmed", C4Constants.LogDomain.DEFAULT, "(Landroid/content/Context;Ljava/lang/String;IILjava/util/List;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;Ljava/lang/Integer;Z)Ljava/util/List;", "mapUpdatedItemList", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCheckOutUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckOutUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,385:1\n1563#2:386\n1634#2,2:387\n1563#2:389\n1634#2,3:390\n1636#2:393\n1563#2:394\n1634#2,3:395\n1563#2:399\n1634#2,3:400\n1617#2,9:403\n1869#2:412\n1870#2:414\n1626#2:415\n827#2:416\n855#2,2:417\n1563#2:419\n1634#2,3:420\n774#2:423\n865#2,2:424\n1374#2:426\n1460#2,5:427\n1563#2:432\n1634#2,3:433\n1617#2,9:436\n1869#2:445\n1870#2:447\n1626#2:448\n1563#2:449\n1634#2,3:450\n1563#2:453\n1634#2,3:454\n1563#2:457\n1634#2,3:458\n1573#2:461\n1604#2,4:462\n1563#2:466\n1634#2,3:467\n1573#2:470\n1604#2,4:471\n1#3:398\n1#3:413\n1#3:446\n*S KotlinDebug\n*F\n+ 1 CheckOutUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase\n*L\n99#1:386\n99#1:387,2\n103#1:389\n103#1:390,3\n99#1:393\n114#1:394\n114#1:395,3\n217#1:399\n217#1:400,3\n230#1:403,9\n230#1:412\n230#1:414\n230#1:415\n232#1:416\n232#1:417,2\n248#1:419\n248#1:420,3\n252#1:423\n252#1:424,2\n254#1:426\n254#1:427,5\n256#1:432\n256#1:433,3\n269#1:436,9\n269#1:445\n269#1:447\n269#1:448\n276#1:449\n276#1:450,3\n286#1:453\n286#1:454,3\n322#1:457\n322#1:458,3\n332#1:461\n332#1:462,4\n361#1:466\n361#1:467,3\n371#1:470\n371#1:471,4\n230#1:413\n269#1:446\n*E\n"})
public final class CheckOutUseCase {
    public static final String SALES_CHANNEL_MOBILE_APP = "MOBILE_APP";
    private final ProductAvailabilityUseCase availabilityUseCase;
    private final BasketRepository basketRepository;
    private final CheckOutRepository checkOutRepository;
    private final ConfigProductListUseCase configProductListUseCase;
    private final PricesCalculateRepository pricesCalculateRepository;
    private final ProductBasketRepository productBasketRepository;
    private final ProductBasketUseCase productBasketUseCase;
    private final ProductDiscountPriceUseCase productDiscountPriceUseCase;
    private final ProfileSessionUseCase profileSessionUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$checkout$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreationData;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$checkout$2", f = "CheckOutUseCase.kt", i = {0, 1, 1}, l = {157, 169}, m = "invokeSuspend", n = {"config", "config", "basketId"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super OrderCreationData>, Object> {
        final /* synthetic */ CardResponse $cardResponse;
        final /* synthetic */ String $email;
        final /* synthetic */ String $firstName;
        final /* synthetic */ List<BasketItem> $items;
        final /* synthetic */ String $lastName;
        final /* synthetic */ String $listingsId;
        final /* synthetic */ BasketCreateOrderOption $orderOptions;
        final /* synthetic */ String $tableNumber;
        final /* synthetic */ List<BasketCreateVoucher> $vouchers;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<BasketItem> list, List<BasketCreateVoucher> list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str2, String str3, String str4, String str5, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listingsId = str;
            this.$items = list;
            this.$vouchers = list2;
            this.$cardResponse = cardResponse;
            this.$orderOptions = basketCreateOrderOption;
            this.$tableNumber = str2;
            this.$firstName = str3;
            this.$lastName = str4;
            this.$email = str5;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckOutUseCase.this.new AnonymousClass2(this.$listingsId, this.$items, this.$vouchers, this.$cardResponse, this.$orderOptions, this.$tableNumber, this.$firstName, this.$lastName, this.$email, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0090, code lost:
        
            if (r12 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, CustomError {
            OnePlatformListing onePlatformListing;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListing localConfig = CheckOutUseCase.this.configProductListUseCase.getLocalConfig(this.$listingsId);
                if (localConfig == null) {
                    throw new GenericError(null, null, "Config not found", null, 11, null);
                }
                CheckOutRepository checkOutRepository = CheckOutUseCase.this.checkOutRepository;
                BasketCreateRequest basketCreateRequestBasketItemToCreateBasketRequest = BasketMapper.INSTANCE.basketItemToCreateBasketRequest(this.$items, localConfig, this.$vouchers, this.$cardResponse, this.$orderOptions, this.$tableNumber);
                this.L$0 = SpillingKt.nullOutSpilledVariable(localConfig);
                this.label = 1;
                obj = checkOutRepository.createBasket(basketCreateRequestBasketItemToCreateBasketRequest, this);
                if (obj != coroutine_suspended) {
                    onePlatformListing = localConfig;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                onePlatformListing = (OnePlatformListing) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OrderCreationData orderCreationData = (OrderCreationData) obj;
            Objects.toString(orderCreationData);
            if (orderCreationData.getUnavailableItems().isEmpty() && orderCreationData.getUpdatedItems().isEmpty()) {
                z = false;
            }
            orderCreationData.setOrderUpdateNeeded(Boxing.boxBoolean(z));
            CheckOutUseCase.this.updateUnavailable(this.$items, orderCreationData.getUnavailableItems());
            return orderCreationData;
            String str = (String) obj;
            CheckOutRepository checkOutRepository2 = CheckOutUseCase.this.checkOutRepository;
            OrderCreateRequest orderCreateRequest = new OrderCreateRequest(LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall), this.$firstName, this.$lastName, str, this.$email);
            this.L$0 = SpillingKt.nullOutSpilledVariable(onePlatformListing);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
            obj = checkOutRepository2.createOrder(orderCreateRequest, this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super OrderCreationData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$getAvailability$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase", f = "CheckOutUseCase.kt", i = {0, 0, 0, 0, 0}, l = {198}, m = "getAvailability", n = {"listingsId", "it", "$this$getAvailability_u24lambda_u240_u240", "$i$a$-let-CheckOutUseCase$getAvailability$2", "$i$a$-runCatching-CheckOutUseCase$getAvailability$2$1"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckOutUseCase.this.getAvailability(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$getPricing$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase", f = "CheckOutUseCase.kt", i = {0, 0}, l = {205}, m = "getPricing", n = {"$this$getPricing_u24lambda_u240", "$i$a$-runCatching-CheckOutUseCase$getPricing$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class C01751 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01751(Continuation<? super C01751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckOutUseCase.this.getPricing(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$pricesCalculate$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.CheckOutUseCase$pricesCalculate$2", f = "CheckOutUseCase.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C01762 extends SuspendLambda implements Function2<p0, Continuation<? super PricesCalculateData>, Object> {
        final /* synthetic */ CardResponse $card;
        final /* synthetic */ List<PricesCalculateProduct> $productList;
        final /* synthetic */ List<VoucherRequest> $vouchers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01762(List<PricesCalculateProduct> list, List<VoucherRequest> list2, CardResponse cardResponse, Continuation<? super C01762> continuation) {
            super(2, continuation);
            this.$productList = list;
            this.$vouchers = list2;
            this.$card = cardResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckOutUseCase.this.new C01762(this.$productList, this.$vouchers, this.$card, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException, CustomError {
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
            PricesCalculateRepository pricesCalculateRepository = CheckOutUseCase.this.pricesCalculateRepository;
            List<PricesCalculateProduct> list = this.$productList;
            List<VoucherRequest> list2 = this.$vouchers;
            CardResponse cardResponse = this.$card;
            this.label = 1;
            Object objPricesCalculate = pricesCalculateRepository.pricesCalculate(list, list2, cardResponse, this);
            return objPricesCalculate == coroutine_suspended ? coroutine_suspended : objPricesCalculate;
        }

        public final Object invoke(p0 p0Var, Continuation<? super PricesCalculateData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckOutUseCase(PricesCalculateRepository pricesCalculateRepository, ProfileSessionUseCase profileSessionUseCase, CheckOutRepository checkOutRepository, ConfigProductListUseCase configProductListUseCase, ProductBasketRepository productBasketRepository, ProductBasketUseCase productBasketUseCase, ProductDiscountPriceUseCase productDiscountPriceUseCase, ProductAvailabilityUseCase productAvailabilityUseCase, BasketRepository basketRepository) {
        Intrinsics.checkNotNullParameter(pricesCalculateRepository, "pricesCalculateRepository");
        Intrinsics.checkNotNullParameter(profileSessionUseCase, "profileSessionUseCase");
        Intrinsics.checkNotNullParameter(checkOutRepository, "checkOutRepository");
        Intrinsics.checkNotNullParameter(configProductListUseCase, "configProductListUseCase");
        Intrinsics.checkNotNullParameter(productBasketRepository, "productBasketRepository");
        Intrinsics.checkNotNullParameter(productBasketUseCase, "productBasketUseCase");
        Intrinsics.checkNotNullParameter(productDiscountPriceUseCase, "productDiscountPriceUseCase");
        Intrinsics.checkNotNullParameter(productAvailabilityUseCase, "availabilityUseCase");
        Intrinsics.checkNotNullParameter(basketRepository, "basketRepository");
        this.pricesCalculateRepository = pricesCalculateRepository;
        this.profileSessionUseCase = profileSessionUseCase;
        this.checkOutRepository = checkOutRepository;
        this.configProductListUseCase = configProductListUseCase;
        this.productBasketRepository = productBasketRepository;
        this.productBasketUseCase = productBasketUseCase;
        this.productDiscountPriceUseCase = productDiscountPriceUseCase;
        this.availabilityUseCase = productAvailabilityUseCase;
        this.basketRepository = basketRepository;
    }

    public static /* synthetic */ List checkOutProductList$default(CheckOutUseCase checkOutUseCase, List list, List list2, AvailabilityData availabilityData, int i, Object obj) {
        if ((i & 4) != 0) {
            availabilityData = null;
        }
        return checkOutUseCase.checkOutProductList(list, list2, availabilityData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object checkout$default(CheckOutUseCase checkOutUseCase, String str, List list, String str2, String str3, String str4, List list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str5, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            cardResponse = null;
        }
        if ((i & 256) != 0) {
            str5 = null;
        }
        return checkOutUseCase.checkout(str, list, str2, str3, str4, list2, cardResponse, basketCreateOrderOption, str5, continuation);
    }

    public static /* synthetic */ Object constructBasketCreateOrderOption$default(CheckOutUseCase checkOutUseCase, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return checkOutUseCase.constructBasketCreateOrderOption(str, str2, str3, continuation);
    }

    private final List<Integer> mapAllBasketItemIdsWithoutProduct(List<HKDLProductCatalog> productList) {
        Object next;
        List<BasketItemEntity> allBasketProductList = this.basketRepository.getAllBasketProductList();
        ArrayList arrayList = new ArrayList();
        for (BasketItemEntity basketItemEntity : allBasketProductList) {
            Iterator<T> it = productList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), basketItemEntity.getProductId()));
            if (((HKDLProductCatalog) next) != null) {
                basketItemEntity = null;
            }
            if (basketItemEntity != null) {
                arrayList.add(basketItemEntity);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((BasketItemEntity) it2.next()).getId()));
        }
        return arrayList2;
    }

    private final List<BasketItem> mapBasketWithProductList(List<BasketItem> basketItems, List<HKDLProductCatalog> productList) {
        Object next;
        List<BasketItem> list = basketItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BasketItem basketItem : list) {
            int basketItemId = basketItem.getBasketItemId();
            String listingsId = basketItem.getListingsId();
            String productId = basketItem.getProductId();
            Iterator<T> it = productList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), basketItem.getProductId()));
            arrayList.add(new BasketItem(basketItemId, listingsId, productId, (HKDLProductCatalog) next, basketItem.getQuantity(), basketItem.getPoi(), basketItem.getEventId(), basketItem.getShowtime(), basketItem.getShowtimeTo(), basketItem.isAvailable(), basketItem.getBasketEntityIds(), basketItem.getItemOptionGroupEntities(), basketItem.getOptionDisplayStr(), basketItem.getBasketItems(), basketItem.getDiffKey(), basketItem.getExistingReferenceId(), null, null, 196608, null));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object pricesCalculate$default(CheckOutUseCase checkOutUseCase, List list, List list2, CardResponse cardResponse, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            cardResponse = null;
        }
        return checkOutUseCase.pricesCalculate(list, list2, cardResponse, continuation);
    }

    public final List<HKDLProductCatalog> checkOutProductList(List<HKDLProductCatalog> productList, List<ProductDiscountPrice> pricing, AvailabilityData productAvailability) {
        Intrinsics.checkNotNullParameter(pricing, "pricing");
        List<HKDLProductCatalog> list = productList;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        if (productAvailability != null) {
            productList = this.availabilityUseCase.filterProductWithAvailability(productAvailability, productList);
        }
        ProductDiscountPriceUseCase productDiscountPriceUseCase = this.productDiscountPriceUseCase;
        if (productList == null) {
            productList = CollectionsKt.emptyList();
        }
        return productDiscountPriceUseCase.mapProductListWithPricing(productList, pricing);
    }

    public final Object checkout(String str, List<BasketItem> list, String str2, String str3, String str4, List<BasketCreateVoucher> list2, CardResponse cardResponse, BasketCreateOrderOption basketCreateOrderOption, String str5, Continuation<? super OrderCreationData> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, list, list2, cardResponse, basketCreateOrderOption, str5, str2, str3, str4, null), continuation);
    }

    public final Object constructBasketCreateOrderOption(String str, String str2, String str3, Continuation<? super BasketCreateOrderOption> continuation) {
        if (str == null && str2 == null && str3 == null) {
            return null;
        }
        return new BasketCreateOrderOption(str3 != null ? CollectionsKt.listOf(str3) : null, str2 != null ? CollectionsKt.listOf(str2) : null, str != null ? Boxing.boxInt(Integer.parseInt(str)) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAvailability(String str, Continuation<? super AvailabilityData> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        String withItemOptionAvailabilityUrl;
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
        Object availability = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(availability);
                OnePlatformListing localConfig = this.configProductListUseCase.getLocalConfig(str);
                if (localConfig == null || (withItemOptionAvailabilityUrl = localConfig.getWithItemOptionAvailabilityUrl()) == null) {
                    return null;
                }
                Result.Companion companion = Result.Companion;
                ProductAvailabilityUseCase productAvailabilityUseCase = this.availabilityUseCase;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(withItemOptionAvailabilityUrl);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.I$1 = 0;
                anonymousClass1.label = 1;
                availability = productAvailabilityUseCase.getAvailability(withItemOptionAvailabilityUrl, anonymousClass1);
                if (availability == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(availability);
            }
            obj = Result.constructor-impl((AvailabilityData) availability);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (AvailabilityData) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPricing(Continuation<? super List<ProductDiscountPrice>> continuation) {
        C01751 c01751;
        Object obj;
        if (continuation instanceof C01751) {
            c01751 = (C01751) continuation;
            int i = c01751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01751.label = i - Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(continuation);
            }
        } else {
            c01751 = new C01751(continuation);
        }
        Object productDiscountPrice = c01751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01751.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(productDiscountPrice);
                Result.Companion companion = Result.Companion;
                ProductDiscountPriceUseCase productDiscountPriceUseCase = this.productDiscountPriceUseCase;
                Date date = new Date();
                c01751.L$0 = SpillingKt.nullOutSpilledVariable(this);
                c01751.I$0 = 0;
                c01751.label = 1;
                productDiscountPrice = productDiscountPriceUseCase.getProductDiscountPrice(date, c01751);
                if (productDiscountPrice == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(productDiscountPrice);
            }
            obj = Result.constructor-impl((List) productDiscountPrice);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isFailure-impl(obj) ? CollectionsKt.emptyList() : obj;
    }

    public final List<CheckOutItemDisplayModel> mapAvailableItemList(Context context, String listingsId, int maxItemToBuyByTnx, int basketTotalSize, List<BasketItem> basketItems, PricesCalculateData pricesCalculateData, Integer decimalPlace, boolean isDimmed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(basketItems, "basketItems");
        List<BasketItem> listFilterAvailableItems = CheckoutMapper.INSTANCE.filterAvailableItems(basketItems, pricesCalculateData);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterAvailableItems, 10));
        for (BasketItem basketItem : listFilterAvailableItems) {
            arrayList.add(new Pair(basketItem, Integer.valueOf(this.productBasketUseCase.getBasketItemCountForProduct(listingsId, basketItem.getProductId()))));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            arrayList2.add(CheckoutMapper.INSTANCE.basketToDisplay(CheckoutItemType.AVAILABLE, i, Integer.valueOf(maxItemToBuyByTnx), Integer.valueOf(basketTotalSize), (BasketItem) pair.component1(), ((Number) pair.component2()).intValue(), decimalPlace, isDimmed, context));
            i = i2;
        }
        return arrayList2;
    }

    public final PricesCalculateProduct mapPricesCalculateProduct(String listingId, BasketItem item) {
        String signature;
        BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity;
        Intrinsics.checkNotNullParameter(listingId, VoucherFragmentV2.BUNDLE_KEY_LISTING_ID);
        Intrinsics.checkNotNullParameter(item, "item");
        HKDLProductCatalog product = item.getProduct();
        if (product == null || (signature = product.getSignature()) == null || (basketItemWithItemOptionGroupEntity = (BasketItemWithItemOptionGroupEntity) CollectionsKt.firstOrNull(item.getBasketItems())) == null) {
            return null;
        }
        int quantity = item.getQuantity();
        String existingReferenceId = item.getExistingReferenceId();
        List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroups = basketItemWithItemOptionGroupEntity.getItemOptionGroups();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptionGroups, 10));
        for (ItemOptionGroupEntityWithItemOptionEntity itemOptionGroupEntityWithItemOptionEntity : itemOptionGroups) {
            String parentItemId = itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemId();
            String parentItemOptionGroupId = itemOptionGroupEntityWithItemOptionEntity.getItemOptionGroup().getParentItemOptionGroupId();
            List<ItemOptionEntity> itemOptions = itemOptionGroupEntityWithItemOptionEntity.getItemOptions();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(itemOptions, 10));
            Iterator<T> it = itemOptions.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ItemOptionEntity) it.next()).getItemOptionId());
            }
            arrayList.add(new SelectedItemOptionList(arrayList2, parentItemOptionGroupId, parentItemId));
        }
        OnePlatformListing localConfig = this.configProductListUseCase.getLocalConfig(listingId);
        String storeCode = localConfig != null ? localConfig.getStoreCode() : null;
        List<BasketItemWithItemOptionGroupEntity> basketItems = item.getBasketItems();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(basketItems, 10));
        for (BasketItemWithItemOptionGroupEntity basketItemWithItemOptionGroupEntity2 : basketItems) {
            arrayList3.add(new ProductDetail(storeCode, null, arrayList, 2, null));
        }
        return new PricesCalculateProduct(existingReferenceId, signature, arrayList3, quantity);
    }

    public final List<CheckOutItemDisplayModel> mapUpdatedItemList(Context context, String listingsId, int maxItemToBuyByTnx, int basketTotalSize, List<BasketItem> basketItems, PricesCalculateData pricesCalculateData, Integer decimalPlace, boolean isDimmed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        Intrinsics.checkNotNullParameter(basketItems, "basketItems");
        List<BasketItem> listFilterUpdatedItems = CheckoutMapper.INSTANCE.filterUpdatedItems(basketItems, pricesCalculateData);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterUpdatedItems, 10));
        for (BasketItem basketItem : listFilterUpdatedItems) {
            arrayList.add(new Pair(basketItem, Integer.valueOf(this.productBasketUseCase.getBasketItemCountForProduct(listingsId, basketItem.getProductId()))));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            arrayList2.add(CheckoutMapper.INSTANCE.basketToDisplay(CheckoutItemType.UPDATED, i, Integer.valueOf(maxItemToBuyByTnx), Integer.valueOf(basketTotalSize), (BasketItem) pair.component1(), ((Number) pair.component2()).intValue(), decimalPlace, isDimmed, context));
            i = i2;
        }
        return arrayList2;
    }

    public final Object pricesCalculate(List<PricesCalculateProduct> list, List<VoucherRequest> list2, CardResponse cardResponse, Continuation<? super PricesCalculateData> continuation) {
        return i.g(g1.b(), new C01762(list, list2, cardResponse, null), continuation);
    }

    public final List<BasketItem> syncBasketItemsWithPriceCalculateData(List<HKDLProductCatalog> productList, List<BasketItem> basketItems, List<BasketItem> unavailableItems, PricesCalculateData pricesCalculateData) {
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(basketItems, "basketItems");
        Intrinsics.checkNotNullParameter(unavailableItems, "unavailableItems");
        Intrinsics.checkNotNullParameter(pricesCalculateData, "pricesCalculateData");
        List<BasketItem> list = unavailableItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BasketItem) it.next()).getBasketEntityIds());
        }
        this.productBasketUseCase.removeItems(CollectionsKt.toList(CollectionsKt.union(CollectionsKt.flatten(arrayList), mapAllBasketItemIdsWithoutProduct(productList))));
        List<Product> unavailableItems2 = pricesCalculateData.getUnavailableItems();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = unavailableItems2.iterator();
        while (it2.hasNext()) {
            String referenceId = ((Product) it2.next()).getReferenceId();
            if (referenceId != null) {
                arrayList2.add(referenceId);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : basketItems) {
            if (!CollectionsKt.contains(arrayList2, ((BasketItem) obj).getExistingReferenceId())) {
                arrayList3.add(obj);
            }
        }
        return mapBasketWithProductList(arrayList3, productList);
    }

    public final void updateUnavailable(List<BasketItem> items, List<OrderCreateProductItemData> unavailableItems) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(unavailableItems, "unavailableItems");
        List<OrderCreateProductItemData> list = unavailableItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((OrderCreateProductItemData) it.next()).getReferenceId());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            if (CollectionsKt.contains(arrayList, ((BasketItem) obj).getExistingReferenceId())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList3, ((BasketItem) it2.next()).getBasketItems());
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Integer.valueOf(((BasketItemWithItemOptionGroupEntity) it3.next()).getBasketItem().getId()));
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        this.productBasketRepository.updateUnavailableEntities(arrayList4);
    }
}
