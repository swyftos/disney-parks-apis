package com.disney.wdpro.sag.common.viewmodel;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.livedata.b;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.common.domain.usecase.DeleteSavedCartUseCase;
import com.disney.wdpro.sag.common.domain.usecase.GetItemBySkuUseCases;
import com.disney.wdpro.sag.common.domain.usecase.GetSavedCartUseCase;
import com.disney.wdpro.sag.common.domain.usecase.model.GetSavedCartUseCaseModel;
import com.disney.wdpro.sag.common.domain.usecase.model.RestoredCartCopyModel;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.common.ext.SessionExtKt;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.ServiceError;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.price_checker.data.api.ext.PriceCheckerExtKt;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerProduct;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerProductResponse;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001:\u0003tuvBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010\"\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\u0006\u0010\"\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u0010 J\u001f\u00103\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020,2\u0006\u00102\u001a\u0002012\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b5\u00104J\u0017\u00108\u001a\u00020\u001e2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b<\u0010;J'\u0010>\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00102\u001a\u0002012\u0006\u0010=\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b@\u0010;J\u0015\u0010A\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\bA\u0010 J\u000f\u0010B\u001a\u00020,H\u0004¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010D\u001a\u0004\u0018\u00010(¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020,2\u0006\u0010\"\u001a\u00020+¢\u0006\u0004\bG\u0010.J\u0017\u0010I\u001a\u00020,2\u0006\u0010H\u001a\u00020+H&¢\u0006\u0004\bI\u0010.J\r\u0010J\u001a\u00020,¢\u0006\u0004\bJ\u0010CJ\u000f\u0010K\u001a\u00020,H\u0016¢\u0006\u0004\bK\u0010CJ\u0017\u0010M\u001a\u00020,2\b\b\u0002\u0010L\u001a\u00020#¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020,2\u0006\u00107\u001a\u000206¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020,¢\u0006\u0004\bQ\u0010CR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010XR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ZR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010[R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\\R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010]R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010^R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020d0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u0014\u0010h\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0017\u0010l\u001a\b\u0012\u0004\u0012\u00020a0i8F¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020d0i8F¢\u0006\u0006\u001a\u0004\bm\u0010kR\u0014\u0010q\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\br\u0010g¨\u0006w"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "shoppingBagRepository", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "priceCheckerApiClient", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "priceCheckerSession", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "scanAndGoAnalyticsHelper", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "priceCheckerAnalyticsHelper", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "bagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "scannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "priceCheckerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;", "useCases", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;)V", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "Lkotlinx/coroutines/f2;", "getProductDetails", "(Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;", "product", "", "shouldShowAddToBagCTA", "(Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProductResponse;)Z", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ErrorType;", "getErrorTypeForProduct", "(Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerProduct;)Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ErrorType;", "Lcom/disney/wdpro/sag/data/model/BagItem;", "", "addItemToCartFromMMCFlow", "(Lcom/disney/wdpro/sag/data/model/BagItem;)V", "addItemToCartFromPriceCheckerFlow", "getCartSession", "", "throwable", "handleGetProductDetailsError", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "handleGetItemError", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "cartSession", "checkRestrictions", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;)Lkotlinx/coroutines/f2;", "recordBeginGetProductDetails", "(Ljava/lang/String;)V", "recordSuccessGetProductDetails", "typeError", "recordFailureGetProductDetails", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "scannerAddItemBeginEvent", "getItemBySku", "checkForValidations", "()V", "errorType", "contentErrorEventLog", "(Ljava/lang/String;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder$ErrorType;)V", "addItemToMMCBag", "bagItem", "recordAnalyticsAddedToCartSuccess", "recordAnalyticsDismissPriceCheckerDialog", "recordGoToShoppingBag", "refreshCartWhenReturn", "setResultToCartScreen", "(Z)V", "keepBagAndGoToBagScreen", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;)V", "discardBagAndContinueScanning", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "getSession$scan_and_go_lib_release", "()Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "mutableGetItemBySkuEventsLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates;", "mutableGetItemBySkuStatesLiveData", "getMakeValidationsForTutorialAndSavedCart", "()Z", "makeValidationsForTutorialAndSavedCart", "Landroidx/lifecycle/m0;", "getGetItemBySkuEventsLiveData", "()Landroidx/lifecycle/m0;", "getItemBySkuEventsLiveData", "getGetItemBySKuStatesLiveData", "getItemBySKuStatesLiveData", "getEventRecorderSection", "()Ljava/lang/String;", "eventRecorderSection", "isPriceChecker$scan_and_go_lib_release", "isPriceChecker", "GetItemBySkuStates", "GetItemBySkuEvents", "ProductRestrictions", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class GetItemBySkuParentViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final MobileCheckoutShoppingBagEventRecorder bagEventRecorder;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final MobileCheckoutEventRecorderResourceWrapper eventRecorderResourceWrapper;

    @NotNull
    private final b<GetItemBySkuEvents> mutableGetItemBySkuEventsLiveData;

    @NotNull
    private final b<GetItemBySkuStates> mutableGetItemBySkuStatesLiveData;

    @NotNull
    private final PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper;

    @NotNull
    private final PriceCheckerApiClient priceCheckerApiClient;

    @NotNull
    private final MobileCheckoutPriceCheckScannerEventRecorder priceCheckerEventRecorder;

    @NotNull
    private final PriceCheckerSession priceCheckerSession;

    @NotNull
    private final ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper;

    @NotNull
    private final MobileCheckoutScannerEventRecorder scannerEventRecorder;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final ShoppingBagRepository shoppingBagRepository;

    @NotNull
    private final GetItemBySkuUseCases useCases;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "", "<init>", "()V", "ErrorNoConnection", "ErrorLoadingProduct", "UpdateNumberOfItems", "PriceCheckerProductSuccessful", "ErrorCheckingPriceProduct", "ProductRestriction", "AddItemToMMCBag", "SetResultToCartScreen", "LaunchTutorial", "RestoreSavedCart", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$AddItemToMMCBag;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorCheckingPriceProduct;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorLoadingProduct;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorNoConnection;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$LaunchTutorial;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$PriceCheckerProductSuccessful;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ProductRestriction;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$RestoreSavedCart;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$SetResultToCartScreen;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class GetItemBySkuEvents {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$AddItemToMMCBag;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "", "facilityId", "storeSettings", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "isPriceCheck", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/StoreSettings;Z)V", "getSku", "()Ljava/lang/String;", "getFacilityId", "getStoreSettings", "()Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class AddItemToMMCBag extends GetItemBySkuEvents {
            public static final int $stable = 8;

            @NotNull
            private final String facilityId;
            private final boolean isPriceCheck;

            @NotNull
            private final String sku;

            @Nullable
            private final StoreSettings storeSettings;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddItemToMMCBag(@NotNull String str, @NotNull String str2, @Nullable StoreSettings storeSettings, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
                Intrinsics.checkNotNullParameter(str2, "facilityId");
                this.sku = str;
                this.facilityId = str2;
                this.storeSettings = storeSettings;
                this.isPriceCheck = z;
            }

            @NotNull
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final String getSku() {
                return this.sku;
            }

            @Nullable
            public final StoreSettings getStoreSettings() {
                return this.storeSettings;
            }

            /* JADX INFO: renamed from: isPriceCheck, reason: from getter */
            public final boolean getIsPriceCheck() {
                return this.isPriceCheck;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorCheckingPriceProduct;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "", "titleError", "messageError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSku", "()Ljava/lang/String;", "getTitleError", "getMessageError", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorCheckingPriceProduct extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @NotNull
            private final String messageError;

            @NotNull
            private final String sku;

            @NotNull
            private final String titleError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorCheckingPriceProduct(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
                Intrinsics.checkNotNullParameter(str2, "titleError");
                Intrinsics.checkNotNullParameter(str3, "messageError");
                this.sku = str;
                this.titleError = str2;
                this.messageError = str3;
            }

            @NotNull
            public final String getMessageError() {
                return this.messageError;
            }

            @NotNull
            public final String getSku() {
                return this.sku;
            }

            @NotNull
            public final String getTitleError() {
                return this.titleError;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorLoadingProduct;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "title", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "messageError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSku", "getMessageError", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorLoadingProduct extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @NotNull
            private final String messageError;

            @NotNull
            private final String sku;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorLoadingProduct(@NotNull String str, @NotNull String str2, @NotNull String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
                Intrinsics.checkNotNullParameter(str3, "messageError");
                this.title = str;
                this.sku = str2;
                this.messageError = str3;
            }

            @NotNull
            public final String getMessageError() {
                return this.messageError;
            }

            @NotNull
            public final String getSku() {
                return this.sku;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ErrorNoConnection;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "titleError", "", "messageError", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitleError", "()Ljava/lang/String;", "getMessageError", "getSku", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorNoConnection extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @NotNull
            private final String messageError;

            @Nullable
            private final String sku;

            @NotNull
            private final String titleError;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorNoConnection(@NotNull String str, @NotNull String str2, @Nullable String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "titleError");
                Intrinsics.checkNotNullParameter(str2, "messageError");
                this.titleError = str;
                this.messageError = str2;
                this.sku = str3;
            }

            @NotNull
            public final String getMessageError() {
                return this.messageError;
            }

            @Nullable
            public final String getSku() {
                return this.sku;
            }

            @NotNull
            public final String getTitleError() {
                return this.titleError;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$LaunchTutorial;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LaunchTutorial extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @NotNull
            public static final LaunchTutorial INSTANCE = new LaunchTutorial();

            private LaunchTutorial() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$PriceCheckerProductSuccessful;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "product", "Lcom/disney/wdpro/sag/data/model/BagItem;", "showAddToBagCTA", "", "isPriceCheckerFlow", "<init>", "(Lcom/disney/wdpro/sag/data/model/BagItem;ZZ)V", "getProduct", "()Lcom/disney/wdpro/sag/data/model/BagItem;", "getShowAddToBagCTA", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class PriceCheckerProductSuccessful extends GetItemBySkuEvents {
            public static final int $stable = 8;
            private final boolean isPriceCheckerFlow;

            @NotNull
            private final BagItem product;
            private final boolean showAddToBagCTA;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PriceCheckerProductSuccessful(@NotNull BagItem bagItem, boolean z, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(bagItem, "product");
                this.product = bagItem;
                this.showAddToBagCTA = z;
                this.isPriceCheckerFlow = z2;
            }

            @NotNull
            public final BagItem getProduct() {
                return this.product;
            }

            public final boolean getShowAddToBagCTA() {
                return this.showAddToBagCTA;
            }

            /* JADX INFO: renamed from: isPriceCheckerFlow, reason: from getter */
            public final boolean getIsPriceCheckerFlow() {
                return this.isPriceCheckerFlow;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$ProductRestriction;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "restrictions", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "message", "", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "<init>", "(Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;Ljava/lang/String;Ljava/lang/String;)V", "getRestrictions", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "getMessage", "()Ljava/lang/String;", "getSku", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ProductRestriction extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final ProductRestrictions restrictions;

            @NotNull
            private final String sku;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProductRestriction(@NotNull ProductRestrictions productRestrictions, @NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(productRestrictions, "restrictions");
                Intrinsics.checkNotNullParameter(str, "message");
                Intrinsics.checkNotNullParameter(str2, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
                this.restrictions = productRestrictions;
                this.message = str;
                this.sku = str2;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final ProductRestrictions getRestrictions() {
                return this.restrictions;
            }

            @NotNull
            public final String getSku() {
                return this.sku;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$RestoreSavedCart;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "cartSession", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "copyModel", "Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;)V", "getCartSession", "()Lcom/disney/wdpro/sag/checkout/model/CartSession;", "getCopyModel", "()Lcom/disney/wdpro/sag/common/domain/usecase/model/RestoredCartCopyModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RestoreSavedCart extends GetItemBySkuEvents {
            public static final int $stable = 8;

            @NotNull
            private final CartSession cartSession;

            @NotNull
            private final RestoredCartCopyModel copyModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RestoreSavedCart(@NotNull CartSession cartSession, @NotNull RestoredCartCopyModel restoredCartCopyModel) {
                super(null);
                Intrinsics.checkNotNullParameter(cartSession, "cartSession");
                Intrinsics.checkNotNullParameter(restoredCartCopyModel, "copyModel");
                this.cartSession = cartSession;
                this.copyModel = restoredCartCopyModel;
            }

            @NotNull
            public final CartSession getCartSession() {
                return this.cartSession;
            }

            @NotNull
            public final RestoredCartCopyModel getCopyModel() {
                return this.copyModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$UpdateNumberOfItems;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "totalOfItems", "", "accessibilityIcon", "", "accessibilityRoleIcon", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getTotalOfItems", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAccessibilityIcon", "()Ljava/lang/String;", "getAccessibilityRoleIcon", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class UpdateNumberOfItems extends GetItemBySkuEvents {
            public static final int $stable = 0;

            @Nullable
            private final String accessibilityIcon;

            @Nullable
            private final String accessibilityRoleIcon;

            @Nullable
            private final Integer totalOfItems;

            public UpdateNumberOfItems(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
                super(null);
                this.totalOfItems = num;
                this.accessibilityIcon = str;
                this.accessibilityRoleIcon = str2;
            }

            @Nullable
            public final String getAccessibilityIcon() {
                return this.accessibilityIcon;
            }

            @Nullable
            public final String getAccessibilityRoleIcon() {
                return this.accessibilityRoleIcon;
            }

            @Nullable
            public final Integer getTotalOfItems() {
                return this.totalOfItems;
            }
        }

        public /* synthetic */ GetItemBySkuEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GetItemBySkuEvents() {
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents$SetResultToCartScreen;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuEvents;", "cartSession", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "refreshCartWhenReturn", "", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Z)V", "getCartSession", "()Lcom/disney/wdpro/sag/checkout/model/CartSession;", "getRefreshCartWhenReturn", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class SetResultToCartScreen extends GetItemBySkuEvents {
            public static final int $stable = 8;

            @Nullable
            private final CartSession cartSession;
            private final boolean refreshCartWhenReturn;

            public SetResultToCartScreen(@Nullable CartSession cartSession, boolean z) {
                super(null);
                this.cartSession = cartSession;
                this.refreshCartWhenReturn = z;
            }

            @Nullable
            public final CartSession getCartSession() {
                return this.cartSession;
            }

            public final boolean getRefreshCartWhenReturn() {
                return this.refreshCartWhenReturn;
            }

            public /* synthetic */ SetResultToCartScreen(CartSession cartSession, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(cartSession, (i & 2) != 0 ? false : z);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates;", "", "<init>", "()V", "LoadingDataState", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates$LoadingDataState;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class GetItemBySkuStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates$LoadingDataState;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$GetItemBySkuStates;", "copyLoading", "", "<init>", "(Ljava/lang/String;)V", "getCopyLoading", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class LoadingDataState extends GetItemBySkuStates {
            public static final int $stable = 0;

            @Nullable
            private final String copyLoading;

            /* JADX WARN: Illegal instructions before constructor call */
            public LoadingDataState() {
                String str = null;
                this(str, 1, str);
            }

            @Nullable
            public final String getCopyLoading() {
                return this.copyLoading;
            }

            public LoadingDataState(@Nullable String str) {
                super(null);
                this.copyLoading = str;
            }

            public /* synthetic */ LoadingDataState(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        public /* synthetic */ GetItemBySkuStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private GetItemBySkuStates() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel$ProductRestrictions;", "", "<init>", "(Ljava/lang/String;I)V", "ALCOHOL", "MAX_QUANTITY", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum ProductRestrictions {
        ALCOHOL,
        MAX_QUANTITY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProductRestrictions> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$checkForValidations$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$checkForValidations$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:18:0x005d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x005f  */
        public final Object invokeSuspend(Object obj) {
            GetSavedCartUseCaseModel getSavedCartUseCaseModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (GetItemBySkuParentViewModel.this.getSession().getShoppingBag().isEmpty()) {
                    GetSavedCartUseCase getSavedCart = GetItemBySkuParentViewModel.this.useCases.getGetSavedCart();
                    this.label = 1;
                    obj = getSavedCart.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    getSavedCartUseCaseModel = null;
                }
                if (!GetItemBySkuParentViewModel.this.useCases.isTutorialAlreadySeen().invoke()) {
                    GetItemBySkuParentViewModel.this.mutableGetItemBySkuEventsLiveData.postValue(GetItemBySkuEvents.LaunchTutorial.INSTANCE);
                } else if (getSavedCartUseCaseModel != null) {
                    GetItemBySkuParentViewModel.this.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.RestoreSavedCart(getSavedCartUseCaseModel.getCartSession(), getSavedCartUseCaseModel.getRestoredCartCopyModel()));
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            getSavedCartUseCaseModel = (GetSavedCartUseCaseModel) obj;
            if (!GetItemBySkuParentViewModel.this.useCases.isTutorialAlreadySeen().invoke()) {
                GetItemBySkuParentViewModel.this.mutableGetItemBySkuEventsLiveData.postValue(GetItemBySkuEvents.LaunchTutorial.INSTANCE);
            } else if (getSavedCartUseCaseModel != null) {
                GetItemBySkuParentViewModel.this.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.RestoreSavedCart(getSavedCartUseCaseModel.getCartSession(), getSavedCartUseCaseModel.getRestoredCartCopyModel()));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$checkRestrictions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$checkRestrictions$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00521 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CartSession $cartSession;
        int label;
        final /* synthetic */ GetItemBySkuParentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00521(CartSession cartSession, GetItemBySkuParentViewModel getItemBySkuParentViewModel, Continuation<? super C00521> continuation) {
            super(2, continuation);
            this.$cartSession = cartSession;
            this.this$0 = getItemBySkuParentViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00521(this.$cartSession, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CartItemWithDiscounts cartItemWithDiscounts = (CartItemWithDiscounts) CollectionsKt.first(this.$cartSession.getCart().getCartItems());
            int quantityBySku = this.this$0.getSession().getShoppingBag().getQuantityBySku(cartItemWithDiscounts.getSku());
            if (cartItemWithDiscounts.getAlcohol()) {
                this.this$0.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.ProductRestriction(ProductRestrictions.ALCOHOL, this.this$0.copyProvider.getAlcoholTobaccoError(), cartItemWithDiscounts.getSku()));
                return Unit.INSTANCE;
            }
            IntRange intRange = new IntRange(1, quantityBySku);
            Integer maxQuantity = cartItemWithDiscounts.getMaxQuantity();
            if (maxQuantity != null && intRange.contains(maxQuantity.intValue())) {
                this.this$0.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.ProductRestriction(ProductRestrictions.MAX_QUANTITY, this.this$0.copyProvider.getMaxQuantityError(), cartItemWithDiscounts.getSku()));
                return Unit.INSTANCE;
            }
            this.this$0.bagEventRecorder.addToCart(new MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Success(null, null, SessionExtKt.getFacilityId(this.this$0.getSession()), ScanAndGoExtensionsKt.getCartItemsSku$default(this.$cartSession, null, 1, null), BagItemsExtKt.toBagItem(cartItemWithDiscounts), 3, null));
            this.this$0.recordAnalyticsAddedToCartSuccess(BagItemsExtKt.toBagItem(cartItemWithDiscounts));
            this.this$0.getSession().setCartSession(this.$cartSession);
            int i = this.this$0.getSession().getShoppingBag().totalQuantityOfItems();
            this.this$0.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.UpdateNumberOfItems(Boxing.boxInt(i), this.this$0.copyProvider.getAccessibilityBubbleBag(i), this.this$0.copyProvider.getAccessibilityBubbleBagIconRole()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$discardBagAndContinueScanning$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$discardBagAndContinueScanning$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00531 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00531(Continuation<? super C00531> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new C00531(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeleteSavedCartUseCase deleteSavedCart = GetItemBySkuParentViewModel.this.useCases.getDeleteSavedCart();
                this.label = 1;
                if (deleteSavedCart.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GetItemBySkuParentViewModel.this.getSession().clearBag();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getCartSession$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getCartSession$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00541 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00541(String str, Continuation<? super C00541> continuation) {
            super(2, continuation);
            this.$sku = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new C00541(this.$sku, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GetItemBySkuParentViewModel.this.bagEventRecorder.addToCart(new MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Begin(null, null, SessionExtKt.getFacilityId(GetItemBySkuParentViewModel.this.getSession()), this.$sku, SessionExtKt.getBagItemsSku$default(GetItemBySkuParentViewModel.this.getSession(), null, 1, null), 3, null));
                    GetItemBySkuParentViewModel.this.mutableGetItemBySkuStatesLiveData.postValue(new GetItemBySkuStates.LoadingDataState(GetItemBySkuParentViewModel.this.copyProvider.getAddingToBag()));
                    ShoppingBagRepository shoppingBagRepository = GetItemBySkuParentViewModel.this.shoppingBagRepository;
                    String str = this.$sku;
                    this.label = 1;
                    obj = shoppingBagRepository.addToCart(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                CartSession cartSession = (CartSession) obj;
                if (cartSession != null) {
                    GetItemBySkuParentViewModel.this.checkRestrictions(cartSession);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                GetItemBySkuParentViewModel.this.handleGetItemError(th, this.$sku);
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getItemBySku$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getItemBySku$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00551 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00551(String str, Continuation<? super C00551> continuation) {
            super(2, continuation);
            this.$sku = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new C00551(this.$sku, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GetItemBySkuParentViewModel.this.getProductDetails(this.$sku);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getProductDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$getProductDetails$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00561 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $sku;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00561(String str, Continuation<? super C00561> continuation) {
            super(2, continuation);
            this.$sku = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new C00561(this.$sku, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String oneSourceId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GetItemBySkuParentViewModel.this.recordBeginGetProductDetails(this.$sku);
                    GetItemBySkuParentViewModel.this.mutableGetItemBySkuStatesLiveData.postValue(new GetItemBySkuStates.LoadingDataState(GetItemBySkuParentViewModel.this.copyProvider.loadingProductDetails(GetItemBySkuParentViewModel.this.isPriceChecker$scan_and_go_lib_release())));
                    PriceCheckerApiClient priceCheckerApiClient = GetItemBySkuParentViewModel.this.priceCheckerApiClient;
                    String str = this.$sku;
                    Facility facility = GetItemBySkuParentViewModel.this.priceCheckerSession.getFacility();
                    if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                        Facility facility2 = GetItemBySkuParentViewModel.this.getSession().getFacility();
                        oneSourceId = facility2 != null ? FacilityExtensionsKt.getOneSourceId(facility2) : "";
                    }
                    this.label = 1;
                    obj = priceCheckerApiClient.getPriceCheckerProduct(str, oneSourceId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PriceCheckerProductResponse priceCheckerProductResponse = (PriceCheckerProductResponse) obj;
                GetItemBySkuParentViewModel.this.recordSuccessGetProductDetails(this.$sku);
                if (priceCheckerProductResponse != null) {
                    GetItemBySkuParentViewModel getItemBySkuParentViewModel = GetItemBySkuParentViewModel.this;
                    String str2 = this.$sku;
                    if (!priceCheckerProductResponse.getItem().isAlcoholOrTobacco() || getItemBySkuParentViewModel.isPriceChecker$scan_and_go_lib_release()) {
                        getItemBySkuParentViewModel.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.PriceCheckerProductSuccessful(priceCheckerProductResponse.getBagItem(), getItemBySkuParentViewModel.shouldShowAddToBagCTA(priceCheckerProductResponse), getItemBySkuParentViewModel.isPriceChecker$scan_and_go_lib_release()));
                    } else {
                        getItemBySkuParentViewModel.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.ProductRestriction(ProductRestrictions.ALCOHOL, getItemBySkuParentViewModel.copyProvider.getAlcoholTobaccoError(), str2));
                    }
                    getItemBySkuParentViewModel.contentErrorEventLog(str2, getItemBySkuParentViewModel.getErrorTypeForProduct(priceCheckerProductResponse.getItem()));
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                GetItemBySkuParentViewModel.this.handleGetProductDetailsError(th, this.$sku);
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$keepBagAndGoToBagScreen$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel$keepBagAndGoToBagScreen$1", f = "GetItemBySkuParentViewModel.kt", i = {}, l = {534}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00571 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CartSession $cartSession;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00571(CartSession cartSession, Continuation<? super C00571> continuation) {
            super(2, continuation);
            this.$cartSession = cartSession;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetItemBySkuParentViewModel.this.new C00571(this.$cartSession, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeleteSavedCartUseCase deleteSavedCart = GetItemBySkuParentViewModel.this.useCases.getDeleteSavedCart();
                this.label = 1;
                if (deleteSavedCart.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GetItemBySkuParentViewModel.this.getSession().setCartSession(this.$cartSession);
            GetItemBySkuParentViewModel.this.setResultToCartScreen(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GetItemBySkuParentViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ShoppingBagRepository shoppingBagRepository, @NotNull PriceCheckerApiClient priceCheckerApiClient, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull PriceCheckerSession priceCheckerSession, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper, @NotNull MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, @NotNull MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, @NotNull MobileCheckoutPriceCheckScannerEventRecorder mobileCheckoutPriceCheckScannerEventRecorder, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull GetItemBySkuUseCases getItemBySkuUseCases) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(priceCheckerApiClient, "priceCheckerApiClient");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(priceCheckerSession, "priceCheckerSession");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "scanAndGoAnalyticsHelper");
        Intrinsics.checkNotNullParameter(priceCheckerAnalyticsHelper, "priceCheckerAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileCheckoutShoppingBagEventRecorder, "bagEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutScannerEventRecorder, "scannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutPriceCheckScannerEventRecorder, "priceCheckerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        Intrinsics.checkNotNullParameter(getItemBySkuUseCases, "useCases");
        this.session = scanAndGoSession;
        this.shoppingBagRepository = shoppingBagRepository;
        this.priceCheckerApiClient = priceCheckerApiClient;
        this.copyProvider = scanAndGoCopyProvider;
        this.priceCheckerSession = priceCheckerSession;
        this.scanAndGoAnalyticsHelper = scanAndGoAnalyticsHelper;
        this.priceCheckerAnalyticsHelper = priceCheckerAnalyticsHelper;
        this.bagEventRecorder = mobileCheckoutShoppingBagEventRecorder;
        this.scannerEventRecorder = mobileCheckoutScannerEventRecorder;
        this.priceCheckerEventRecorder = mobileCheckoutPriceCheckScannerEventRecorder;
        this.eventRecorderResourceWrapper = mobileCheckoutEventRecorderResourceWrapper;
        this.useCases = getItemBySkuUseCases;
        this.mutableGetItemBySkuEventsLiveData = new b<>();
        this.mutableGetItemBySkuStatesLiveData = new b<>();
    }

    private final void addItemToCartFromMMCFlow(BagItem product) {
        this.scanAndGoAnalyticsHelper.trackActionSuccessfulAddToCart(this.session.getFacility(), product, this.session.getShoppingBag().totalQuantityOfItems());
        getCartSession(product.getSku());
    }

    private final void addItemToCartFromPriceCheckerFlow(BagItem product) {
        Facility facility = this.priceCheckerSession.getFacility();
        if (facility != null) {
            PriceCheckerSettings settings = this.priceCheckerSession.getSettings();
            this.priceCheckerAnalyticsHelper.trackActionAddToCart(facility, product);
            b<GetItemBySkuEvents> bVar = this.mutableGetItemBySkuEventsLiveData;
            String sku = product.getSku();
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            bVar.postValue(new GetItemBySkuEvents.AddItemToMMCBag(sku, id, (settings == null || !settings.isStoreSettingsCompleted()) ? null : PriceCheckerExtKt.toStoreSettings(settings), true));
            scannerAddItemBeginEvent(product.getSku());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 checkRestrictions(CartSession cartSession) {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00521(cartSession, this, null), 3, (Object) null);
    }

    private final f2 getCartSession(String sku) {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00541(sku, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MobileCheckoutScannerEventRecorder.ErrorType getErrorTypeForProduct(PriceCheckerProduct item) {
        if (StringsKt.isBlank(item.getSku())) {
            return MobileCheckoutScannerEventRecorder.ErrorType.ContentNoSku;
        }
        if (StringsKt.isBlank(item.getName())) {
            return MobileCheckoutScannerEventRecorder.ErrorType.ContentNoName;
        }
        if (item.getCost() == 0.0f) {
            return MobileCheckoutScannerEventRecorder.ErrorType.ContentNoCost;
        }
        String image = item.getImage();
        if (image == null || StringsKt.isBlank(image)) {
            return MobileCheckoutScannerEventRecorder.ErrorType.ContentNoImage;
        }
        return null;
    }

    private final boolean getMakeValidationsForTutorialAndSavedCart() {
        return this.session.getNavigateDirectToScannerFromStoreList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2 getProductDetails(String sku) {
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00561(sku, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGetItemError(Throwable throwable, String sku) {
        Object productRestriction;
        ServiceError serviceError = new ServiceError(throwable);
        MobileCheckoutShoppingBagEventRecorder.ErrorType errorType = MobileCheckoutShoppingBagEventRecorder.ErrorType.service;
        b<GetItemBySkuEvents> bVar = this.mutableGetItemBySkuEventsLiveData;
        if (serviceError.isNotFound()) {
            errorType = MobileCheckoutShoppingBagEventRecorder.ErrorType.notFound;
            productRestriction = new GetItemBySkuEvents.ErrorLoadingProduct(this.copyProvider.getAddItemErrorsTitle(), sku, this.copyProvider.getAddItemBarcodeNotFound());
        } else if (serviceError.isMaxQuantityReachedError()) {
            errorType = MobileCheckoutShoppingBagEventRecorder.ErrorType.maxQuantityReached;
            productRestriction = new GetItemBySkuEvents.ProductRestriction(ProductRestrictions.MAX_QUANTITY, this.copyProvider.getMaxQuantityError(), sku);
        } else if (serviceError.isAlcoholError() || serviceError.isTobaccoError()) {
            errorType = MobileCheckoutShoppingBagEventRecorder.ErrorType.alcoholOrTobacco;
            productRestriction = new GetItemBySkuEvents.ProductRestriction(ProductRestrictions.ALCOHOL, this.copyProvider.getAlcoholTobaccoError(), sku);
        } else {
            productRestriction = new GetItemBySkuEvents.ErrorNoConnection(this.copyProvider.getAddItemErrorsTitle(), this.copyProvider.getAddItemConnectivityError(), sku);
        }
        bVar.postValue(productRestriction);
        this.bagEventRecorder.addToCart(new MobileCheckoutShoppingBagEventRecorder.AddToCartParams.Failure(null, null, errorType.name(), SessionExtKt.getFacilityId(this.session), sku, ScanAndGoUtilsKt.toStringOrEmpty(serviceError.getStatusCode()), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleGetProductDetailsError(Throwable throwable, String sku) {
        Object errorNoConnection;
        ServiceError serviceError = new ServiceError(throwable);
        MobileCheckoutPriceCheckScannerEventRecorder.ErrorType errorType = MobileCheckoutPriceCheckScannerEventRecorder.ErrorType.Unknown;
        b<GetItemBySkuEvents> bVar = this.mutableGetItemBySkuEventsLiveData;
        if (serviceError.isNotFound()) {
            errorType = MobileCheckoutPriceCheckScannerEventRecorder.ErrorType.NotFound;
            errorNoConnection = new GetItemBySkuEvents.ErrorCheckingPriceProduct(sku, this.copyProvider.getPriceCheckerErrorGettingPriceTitle(), this.copyProvider.getPriceCheckerErrorGettingPriceMessage());
        } else {
            errorNoConnection = new GetItemBySkuEvents.ErrorNoConnection(this.copyProvider.getPriceCheckerErrorGettingPriceTitle(), this.copyProvider.getPriceCheckerErrorConnectivity(), sku);
        }
        bVar.postValue(errorNoConnection);
        recordFailureGetProductDetails(sku, throwable, errorType.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordBeginGetProductDetails(String sku) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Begin(null, null, this.priceCheckerSession.getFacilityId(), sku, this.eventRecorderResourceWrapper.priceCheckerGetProductDetailsBeginDescription(this.priceCheckerSession.getFacilityName()), 3, null));
        } else {
            this.scannerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Begin(null, null, SessionExtKt.getFacilityId(this.session), sku, this.eventRecorderResourceWrapper.scannerGetProductDetailsBeginDescription(SessionExtKt.getFacilityName(this.session)), 3, null));
        }
    }

    private final void recordFailureGetProductDetails(String sku, Throwable throwable, String typeError) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Failure(null, null, this.priceCheckerSession.getFacilityId(), MobileCheckoutPriceCheckScannerEventRecorder.ErrorType.valueOf(typeError), sku, z.a(throwable), this.eventRecorderResourceWrapper.priceCheckerGetProductDetailsFailureDescription(this.priceCheckerSession.getFacilityName()), 3, null));
            return;
        }
        this.scannerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Failure(null, null, SessionExtKt.getFacilityId(this.session), MobileCheckoutScannerEventRecorder.ErrorType.valueOf(typeError), sku, z.a(throwable), this.eventRecorderResourceWrapper.scannerGetProductDetailsFailureDescription(SessionExtKt.getFacilityName(this.session)), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSuccessGetProductDetails(String sku) {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutPriceCheckScannerEventRecorder.GetProductDetailsParams.Success(null, null, this.priceCheckerSession.getFacilityId(), sku, this.eventRecorderResourceWrapper.priceCheckerGetProductDetailsSuccessDescription(this.priceCheckerSession.getFacilityName()), 3, null));
        } else {
            this.scanAndGoAnalyticsHelper.trackStateProductDetailsToast(this.session.getFacility(), sku);
            this.scannerEventRecorder.getProductDetails(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.GetProductDetailsParams.Success(null, null, SessionExtKt.getFacilityId(this.session), sku, this.eventRecorderResourceWrapper.scannerGetProductDetailsSuccessDescription(SessionExtKt.getFacilityName(this.session)), 3, null));
        }
    }

    private final void scannerAddItemBeginEvent(String sku) {
        this.scannerEventRecorder.addItem(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.AddItem.Begin(null, null, SessionExtKt.getFacilityId(this.session), sku, this.eventRecorderResourceWrapper.scannerAddItemLog(sku), 3, null));
    }

    public static /* synthetic */ void setResultToCartScreen$default(GetItemBySkuParentViewModel getItemBySkuParentViewModel, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setResultToCartScreen");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        getItemBySkuParentViewModel.setResultToCartScreen(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowAddToBagCTA(PriceCheckerProductResponse product) {
        PriceCheckerSettings settings;
        PriceCheckerSettings.PriceChecker priceChecker;
        if (!product.getStore().getOpen() || product.getItem().isAlcoholOrTobacco()) {
            return false;
        }
        return (isPriceChecker$scan_and_go_lib_release() && ((settings = this.priceCheckerSession.getSettings()) == null || (priceChecker = settings.getPriceChecker()) == null || !priceChecker.getEnableCTA())) ? false : true;
    }

    public final void addItemToMMCBag(@NotNull BagItem product) {
        Intrinsics.checkNotNullParameter(product, "product");
        if (isPriceChecker$scan_and_go_lib_release()) {
            addItemToCartFromPriceCheckerFlow(product);
        } else {
            addItemToCartFromMMCFlow(product);
        }
    }

    protected final void checkForValidations() {
        if (getMakeValidationsForTutorialAndSavedCart()) {
            i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    public final void contentErrorEventLog(@NotNull String sku, @Nullable MobileCheckoutScannerEventRecorder.ErrorType errorType) {
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        if (errorType != null) {
            this.scannerEventRecorder.contentError(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.ContentErrorParams.Failure(null, null, SessionExtKt.getFacilityId(this.session), errorType, sku, this.eventRecorderResourceWrapper.scannerErrorContentDescription(SessionExtKt.getFacilityName(this.session)), 3, null));
        }
    }

    public final void discardBagAndContinueScanning() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00531(null), 3, (Object) null);
    }

    @NotNull
    public abstract String getEventRecorderSection();

    @NotNull
    public final m0<GetItemBySkuStates> getGetItemBySKuStatesLiveData() {
        return this.mutableGetItemBySkuStatesLiveData;
    }

    @NotNull
    public final m0<GetItemBySkuEvents> getGetItemBySkuEventsLiveData() {
        return this.mutableGetItemBySkuEventsLiveData;
    }

    @NotNull
    public final f2 getItemBySku(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00551(sku, null), 3, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: getSession$scan_and_go_lib_release, reason: from getter */
    public final ScanAndGoSession getSession() {
        return this.session;
    }

    public final boolean isPriceChecker$scan_and_go_lib_release() {
        return this.priceCheckerSession.isInitialized();
    }

    public final void keepBagAndGoToBagScreen(@NotNull CartSession cartSession) {
        Intrinsics.checkNotNullParameter(cartSession, "cartSession");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00571(cartSession, null), 3, (Object) null);
    }

    public abstract void recordAnalyticsAddedToCartSuccess(@NotNull BagItem bagItem);

    public final void recordAnalyticsDismissPriceCheckerDialog() {
        if (!isPriceChecker$scan_and_go_lib_release()) {
            this.scanAndGoAnalyticsHelper.trackActionCloseProductDetailsToast(this.session.getFacility());
            return;
        }
        Facility facility = this.priceCheckerSession.getFacility();
        if (facility != null) {
            PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper = this.priceCheckerAnalyticsHelper;
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            priceCheckerAnalyticsHelper.trackActionCancelAddToBag(id, name);
        }
    }

    public void recordGoToShoppingBag() {
        if (isPriceChecker$scan_and_go_lib_release()) {
            return;
        }
        this.scannerEventRecorder.goToShoppingBag(getEventRecorderSection(), new MobileCheckoutScannerEventRecorder.GoToShoppingBag.Begin(null, null, SessionExtKt.getFacilityId(this.session), SessionExtKt.getFacilityName(this.session), this.session.getShoppingBag().totalQuantityOfItems(), 3, null));
    }

    public final void setResultToCartScreen(boolean refreshCartWhenReturn) {
        this.mutableGetItemBySkuEventsLiveData.postValue(new GetItemBySkuEvents.SetResultToCartScreen(this.session.getShoppingBag().getCartSession(), refreshCartWhenReturn));
    }
}
