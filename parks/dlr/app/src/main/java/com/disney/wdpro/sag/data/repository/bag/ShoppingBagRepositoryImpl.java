package com.disney.wdpro.sag.data.repository.bag;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionDao;
import com.disney.wdpro.sag.data.datasource.database.bag.CartSessionRoom;
import com.disney.wdpro.sag.data.datasource.database.mapper.BagItemMapper;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.model.ShoppingBag;
import com.disney.wdpro.sag.data.service.ScanAndGoApiClient;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.mapper.SignedShoppingBagMapper;
import com.disney.wdpro.sag.data.service.model.AddToCartRequest;
import com.disney.wdpro.sag.data.service.model.AddToCartResponse;
import com.disney.wdpro.sag.data.service.model.DviBannerPage;
import com.disney.wdpro.sag.data.service.model.DvicBannerContent;
import com.disney.wdpro.sag.data.service.model.DvicBannerResponse;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0018\u0010\u0016J$\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\"\u0010\u001eJ\"\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010.R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepositoryImpl;", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "scanAndGoApiClient", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "cartSessionDao", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "bagItemMapper", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "signedShoppingBagMapper", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/commons/x;)V", "", "newSkuItem", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "addToCart", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uuid", "removeFromCart", "", "newQuantity", "changeQuantity", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCart", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "saveCart", "getSavedCart", "deleteCart", "storeId", "Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;", "bannerPage", "Lcom/disney/wdpro/sag/data/service/model/DvicBannerContent;", "getDvicBannerContent", "(Ljava/lang/String;Lcom/disney/wdpro/sag/data/service/model/DviBannerPage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "Lcom/disney/wdpro/sag/data/service/ScanAndGoApiClient;", "Lcom/disney/wdpro/sag/data/datasource/database/bag/CartSessionDao;", "Lcom/disney/wdpro/sag/data/datasource/database/mapper/BagItemMapper;", "Lcom/disney/wdpro/sag/data/service/mapper/SignedShoppingBagMapper;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/sag/data/model/ShoppingBag;", ScanAndGoApiPathConstants.PATH_CART, "Lcom/disney/wdpro/sag/data/model/ShoppingBag;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShoppingBagRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShoppingBagRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n774#2:137\n865#2,2:138\n1563#2:140\n1634#2,3:141\n*S KotlinDebug\n*F\n+ 1 ShoppingBagRepositoryImpl.kt\ncom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepositoryImpl\n*L\n46#1:137\n46#1:138,2\n59#1:140\n59#1:141,3\n*E\n"})
public final class ShoppingBagRepositoryImpl implements ShoppingBagRepository {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final BagItemMapper bagItemMapper;

    @NotNull
    private final ShoppingBag cart;

    @NotNull
    private final CartSessionDao cartSessionDao;

    @NotNull
    private final ScanAndGoApiClient scanAndGoApiClient;

    @NotNull
    private final ScanAndGoSession session;

    @NotNull
    private final SignedShoppingBagMapper signedShoppingBagMapper;

    @NotNull
    private final x time;
    public static final int $stable = 8;
    private static final long TIME_WINDOW_TO_PERSIST_CART_IN_MILLIS = x.I(4);

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$addToCart$1, reason: invalid class name */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {0, 0}, l = {39}, m = "addToCart", n = {"newSkuItem", "addToCartRequest"}, s = {"L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.addToCart(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$changeQuantity$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {0, 0, 0, 0}, l = {71}, m = "changeQuantity", n = {"uuid", "items", "cartRequest", "newQuantity"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00611 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00611(Continuation<? super C00611> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.changeQuantity(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$getDvicBannerContent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {0, 0}, l = {130}, m = "getDvicBannerContent", n = {"storeId", "bannerPage"}, s = {"L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00621 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00621(Continuation<? super C00621> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.getDvicBannerContent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$getSavedCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {}, l = {109}, m = "getSavedCart", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00631(Continuation<? super C00631> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.getSavedCart(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$refreshCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {0, 0}, l = {84}, m = "refreshCart", n = {"items", "addToCartRequest"}, s = {"L$0", "L$1"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00641(Continuation<? super C00641> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.refreshCart(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl$removeFromCart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepositoryImpl", f = "ShoppingBagRepositoryImpl.kt", i = {0, 0, 0}, l = {52}, m = "removeFromCart", n = {"uuid", "items", "addToCartRequest"}, s = {"L$0", "L$1", "L$2"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class C00651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00651(Continuation<? super C00651> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShoppingBagRepositoryImpl.this.removeFromCart(null, this);
        }
    }

    @Inject
    public ShoppingBagRepositoryImpl(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ScanAndGoApiClient scanAndGoApiClient, @NotNull CartSessionDao cartSessionDao, @NotNull BagItemMapper bagItemMapper, @NotNull SignedShoppingBagMapper signedShoppingBagMapper, @NotNull f fVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(scanAndGoApiClient, "scanAndGoApiClient");
        Intrinsics.checkNotNullParameter(cartSessionDao, "cartSessionDao");
        Intrinsics.checkNotNullParameter(bagItemMapper, "bagItemMapper");
        Intrinsics.checkNotNullParameter(signedShoppingBagMapper, "signedShoppingBagMapper");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.session = scanAndGoSession;
        this.scanAndGoApiClient = scanAndGoApiClient;
        this.cartSessionDao = cartSessionDao;
        this.bagItemMapper = bagItemMapper;
        this.signedShoppingBagMapper = signedShoppingBagMapper;
        this.authenticationManager = fVar;
        this.time = xVar;
        this.cart = scanAndGoSession.getShoppingBag();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object addToCart(@Nullable String str, @NotNull Continuation<? super CartSession> continuation) {
        AnonymousClass1 anonymousClass1;
        String oneSourceId;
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
        Object objAddToCart = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAddToCart);
            Facility facility = this.session.getFacility();
            if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                oneSourceId = "";
            }
            AddToCartRequest addToCartRequest = new AddToCartRequest(oneSourceId, str, this.bagItemMapper.getCartItemsFromBagItems(this.cart.getBagItems()), this.session.getEnableDiscountsInCart());
            ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(addToCartRequest);
            anonymousClass1.label = 1;
            objAddToCart = scanAndGoApiClient.addToCart(addToCartRequest, anonymousClass1);
            if (objAddToCart == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAddToCart);
        }
        AddToCartResponse addToCartResponse = (AddToCartResponse) objAddToCart;
        if (addToCartResponse != null) {
            return this.signedShoppingBagMapper.getCartSessionFromAddToCartResponse(addToCartResponse);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object changeQuantity(@Nullable String str, int i, @NotNull Continuation<? super CartSession> continuation) {
        C00611 c00611;
        String oneSourceId;
        if (continuation instanceof C00611) {
            c00611 = (C00611) continuation;
            int i2 = c00611.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00611.label = i2 - Integer.MIN_VALUE;
            } else {
                c00611 = new C00611(continuation);
            }
        } else {
            c00611 = new C00611(continuation);
        }
        Object objAddToCart = c00611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00611.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objAddToCart);
            List<BagItem> bagItems = this.cart.getBagItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bagItems, 10));
            for (BagItem bagItem : bagItems) {
                arrayList.add(Intrinsics.areEqual(bagItem.getUuid(), str) ? BagItem.copy$default(bagItem, null, null, 0.0f, null, null, i, null, false, false, null, null, 2015, null) : BagItem.copy$default(bagItem, null, null, 0.0f, null, null, 0, null, false, false, null, null, 2047, null));
            }
            Facility facility = this.session.getFacility();
            if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                oneSourceId = "";
            }
            AddToCartRequest addToCartRequest = new AddToCartRequest(oneSourceId, null, this.bagItemMapper.getCartItemsFromBagItems(arrayList), this.session.getEnableDiscountsInCart(), 2, null);
            ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
            c00611.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00611.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            c00611.L$2 = SpillingKt.nullOutSpilledVariable(addToCartRequest);
            c00611.I$0 = i;
            c00611.label = 1;
            objAddToCart = scanAndGoApiClient.addToCart(addToCartRequest, c00611);
            if (objAddToCart == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAddToCart);
        }
        AddToCartResponse addToCartResponse = (AddToCartResponse) objAddToCart;
        if (addToCartResponse != null) {
            return this.signedShoppingBagMapper.getCartSessionFromAddToCartResponse(addToCartResponse);
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object deleteCart(@NotNull Continuation<? super Integer> continuation) {
        CartSessionDao cartSessionDao = this.cartSessionDao;
        String strA = a.a(this.authenticationManager);
        Facility facility = this.session.getFacility();
        return cartSessionDao.deleteCartSession(strA, facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object getDvicBannerContent(@NotNull String str, @NotNull DviBannerPage dviBannerPage, @NotNull Continuation<? super DvicBannerContent> continuation) {
        C00621 c00621;
        if (continuation instanceof C00621) {
            c00621 = (C00621) continuation;
            int i = c00621.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00621.label = i - Integer.MIN_VALUE;
            } else {
                c00621 = new C00621(continuation);
            }
        } else {
            c00621 = new C00621(continuation);
        }
        Object dvicBanner = c00621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00621.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(dvicBanner);
            ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
            c00621.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00621.L$1 = SpillingKt.nullOutSpilledVariable(dviBannerPage);
            c00621.label = 1;
            dvicBanner = scanAndGoApiClient.getDvicBanner(str, dviBannerPage, c00621);
            if (dvicBanner == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(dvicBanner);
        }
        return ((DvicBannerResponse) dvicBanner).getDvicContent();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object getSavedCart(@NotNull Continuation<? super CartSession> continuation) {
        C00631 c00631;
        if (continuation instanceof C00631) {
            c00631 = (C00631) continuation;
            int i = c00631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00631.label = i - Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(continuation);
            }
        } else {
            c00631 = new C00631(continuation);
        }
        C00631 c00632 = c00631;
        Object savedCartSessionInTime = c00632.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00632.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(savedCartSessionInTime);
            CartSessionDao cartSessionDao = this.cartSessionDao;
            String strA = a.a(this.authenticationManager);
            Facility facility = this.session.getFacility();
            String oneSourceId = facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null;
            long timeInMillis = this.time.i().getTimeInMillis();
            long j = TIME_WINDOW_TO_PERSIST_CART_IN_MILLIS;
            c00632.label = 1;
            savedCartSessionInTime = cartSessionDao.getSavedCartSessionInTime(strA, oneSourceId, timeInMillis, j, c00632);
            if (savedCartSessionInTime == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(savedCartSessionInTime);
        }
        CartSessionRoom cartSessionRoom = (CartSessionRoom) savedCartSessionInTime;
        if (cartSessionRoom != null) {
            return new CartSession(cartSessionRoom.getSignedCart(), cartSessionRoom.isDisneyVisaCardDiscountApplied(), cartSessionRoom.isDisneyVisaCardAffiliation());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object refreshCart(@NotNull Continuation<? super CartSession> continuation) {
        C00641 c00641;
        String oneSourceId;
        if (continuation instanceof C00641) {
            c00641 = (C00641) continuation;
            int i = c00641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00641.label = i - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(continuation);
            }
        } else {
            c00641 = new C00641(continuation);
        }
        Object objAddToCart = c00641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00641.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAddToCart);
            List<BagItem> bagItems = this.cart.getBagItems();
            Facility facility = this.session.getFacility();
            if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                oneSourceId = "";
            }
            AddToCartRequest addToCartRequest = new AddToCartRequest(oneSourceId, null, this.bagItemMapper.getCartItemsFromBagItems(bagItems), this.session.getEnableDiscountsInCart(), 2, null);
            ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
            c00641.L$0 = SpillingKt.nullOutSpilledVariable(bagItems);
            c00641.L$1 = SpillingKt.nullOutSpilledVariable(addToCartRequest);
            c00641.label = 1;
            objAddToCart = scanAndGoApiClient.addToCart(addToCartRequest, c00641);
            if (objAddToCart == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAddToCart);
        }
        AddToCartResponse addToCartResponse = (AddToCartResponse) objAddToCart;
        if (addToCartResponse != null) {
            return this.signedShoppingBagMapper.getCartSessionFromAddToCartResponse(addToCartResponse);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object removeFromCart(@Nullable String str, @NotNull Continuation<? super CartSession> continuation) {
        C00651 c00651;
        String oneSourceId;
        if (continuation instanceof C00651) {
            c00651 = (C00651) continuation;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
            } else {
                c00651 = new C00651(continuation);
            }
        } else {
            c00651 = new C00651(continuation);
        }
        Object objAddToCart = c00651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00651.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAddToCart);
            List<BagItem> bagItems = this.cart.getBagItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : bagItems) {
                if (!Intrinsics.areEqual(((BagItem) obj).getUuid(), str)) {
                    arrayList.add(obj);
                }
            }
            Facility facility = this.session.getFacility();
            if (facility == null || (oneSourceId = FacilityExtensionsKt.getOneSourceId(facility)) == null) {
                oneSourceId = "";
            }
            AddToCartRequest addToCartRequest = new AddToCartRequest(oneSourceId, null, this.bagItemMapper.getCartItemsFromBagItems(arrayList), this.session.getEnableDiscountsInCart(), 2, null);
            ScanAndGoApiClient scanAndGoApiClient = this.scanAndGoApiClient;
            c00651.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c00651.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            c00651.L$2 = SpillingKt.nullOutSpilledVariable(addToCartRequest);
            c00651.label = 1;
            objAddToCart = scanAndGoApiClient.addToCart(addToCartRequest, c00651);
            if (objAddToCart == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAddToCart);
        }
        AddToCartResponse addToCartResponse = (AddToCartResponse) objAddToCart;
        if (addToCartResponse != null) {
            return this.signedShoppingBagMapper.getCartSessionFromAddToCartResponse(addToCartResponse);
        }
        return null;
    }

    @Override // com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository
    @Nullable
    public Object saveCart(@NotNull Continuation<? super Unit> continuation) {
        if (this.session.getShoppingBag().isEmpty()) {
            Object objDeleteCart = deleteCart(continuation);
            return objDeleteCart == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCart : Unit.INSTANCE;
        }
        CartSession cartSession = this.session.getShoppingBag().getCartSession();
        if (cartSession != null) {
            Facility facility = this.session.getFacility();
            Object objClearAndSaveCartSession = this.cartSessionDao.clearAndSaveCartSession(new CartSessionRoom(0, facility != null ? FacilityExtensionsKt.getOneSourceId(facility) : null, a.a(this.authenticationManager), cartSession.getCart(), cartSession.isDisneyVisaCardDiscountApplied(), cartSession.isDisneyVisaCardAffiliation(), this.time.i().getTimeInMillis(), 1, null), continuation);
            if (objClearAndSaveCartSession == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objClearAndSaveCartSession;
            }
        }
        return Unit.INSTANCE;
    }
}
