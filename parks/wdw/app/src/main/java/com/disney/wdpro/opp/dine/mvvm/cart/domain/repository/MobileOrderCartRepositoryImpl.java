package com.disney.wdpro.opp.dine.mvvm.cart.domain.repository;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.wrapper.VNErrorWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.Product;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.ProductModifier;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total.OrderTotalApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.di.MobileOrderCartSharedModule;
import com.disney.wdpro.opp.dine.mvvm.cart_shared.domain.repository.MobileOrderBaseCartRepository;
import com.disney.wdpro.opp.dine.mvvm.commons.entity.FacilityData;
import com.disney.wdpro.opp.dine.service.manager.OppProfileManager;
import com.disney.wdpro.opp.dine.service.manager.OppTrustDefenderManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.google.common.base.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001FBU\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020-0&H\u0096@¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u0004\u0018\u00010\u00172\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u0004\u0018\u00010\u00172\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J\u0019\u00106\u001a\u0004\u0018\u0001052\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b6\u00107J\u0010\u00109\u001a\u000208H\u0096@¢\u0006\u0004\b9\u0010/J\u001b\u0010;\u001a\u0004\u0018\u00010\u001b2\b\u0010:\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010?R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010AR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010BR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/domain/repository/MobileOrderBaseCartRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "session", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "cartUpsellApi", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", "orderTotalApi", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;", "oppTrustDefenderManager", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "profileManager", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/opp/dine/service/manager/OppTrustDefenderManager;Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "product", "cloneCartEntry", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getLinkedCartEntry", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getLinkedProduct", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "modifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/ProductModifier;", "getModifiersForProduct", "(Ljava/util/Collection;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "getFacilityData", "()Lcom/disney/wdpro/opp/dine/mvvm/commons/entity/FacilityData;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/Product;", "getCartItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuid", "removeCartItem", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", "getCartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "cloneAndAddCartItem", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/wrapper/VNErrorWrapper;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "getCartUpsell", "productId", "getExistingUpsellProduct", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFacilityMaxTotalPrice", "()I", "getGifLoopCount", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/service/manager/OppProfileManager;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "upsell", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderCartRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderCartRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,223:1\n1563#2:224\n1634#2,3:225\n1374#2:228\n1460#2,2:229\n1462#2,3:235\n295#2,2:238\n126#3:231\n153#3,3:232\n*S KotlinDebug\n*F\n+ 1 MobileOrderCartRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl\n*L\n72#1:224\n72#1:225,3\n157#1:228\n157#1:229,2\n157#1:235,3\n207#1:238,2\n176#1:231\n176#1:232,3\n*E\n"})
public final class MobileOrderCartRepositoryImpl extends MobileOrderBaseCartRepository implements MobileOrderCartRepository {
    private static final int CART_ENTRY_SINGLE_QUANTITY = 1;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppProfileManager profileManager;

    @NotNull
    private final OppSession session;

    @Nullable
    private MenuProduct upsell;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepositoryImpl$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "CART_ENTRY_SINGLE_QUANTITY", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepositoryImpl$getCartUpsell$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepositoryImpl", f = "MobileOrderCartRepositoryImpl.kt", i = {}, l = {188}, m = "getCartUpsell", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderCartRepositoryImpl.this.getCartUpsell(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MobileOrderCartRepositoryImpl(@NotNull OppSession oppSession, @NotNull CartUpsellApi cartUpsellApi, @NotNull OrderTotalApi orderTotalApi, @NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @Named(MobileOrderCartSharedModule.CART_OPP_TRUST_DEFENDER) @NotNull OppTrustDefenderManager oppTrustDefenderManager, @Named("MOBILE_ORDER_SYNCHRONOUS_OPP_PROFILE_MANAGER") @NotNull OppProfileManager oppProfileManager, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        super(oppProfileManager, oppSession, orderTotalApi, xVar, authenticationManager, oppTrustDefenderManager, mobileOrderLiveConfigurations, cartUpsellApi);
        Intrinsics.checkNotNullParameter(oppSession, "session");
        Intrinsics.checkNotNullParameter(cartUpsellApi, "cartUpsellApi");
        Intrinsics.checkNotNullParameter(orderTotalApi, "orderTotalApi");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(oppTrustDefenderManager, "oppTrustDefenderManager");
        Intrinsics.checkNotNullParameter(oppProfileManager, "profileManager");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.session = oppSession;
        this.profileManager = oppProfileManager;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final CartEntry cloneCartEntry(CartEntry cartEntry, Cart cart, MenuProduct product) {
        CartEntry.Builder builder = new CartEntry.Builder(cart);
        if (product == null) {
            product = cartEntry.getProduct();
        }
        CartEntry cartEntryBuild = builder.setMenuProduct(product).setModifierMap(cartEntry.getModifierHashMap()).setPaymentType(cartEntry.getPaymentType()).setPromoMap(cartEntry.getPromoHashMap()).setLinkedUpsellCartEntryId(cartEntry.getLinkedUpsellCartEntryId()).setLinkedParentCartEntryId(cartEntry.getLinkedParentCartEntryId()).setCategoryId(cartEntry.getCategoryId()).setFeaturedItem(cartEntry.isFeaturedItem()).build();
        Intrinsics.checkNotNullExpressionValue(cartEntryBuild, "build(...)");
        return cartEntryBuild;
    }

    static /* synthetic */ CartEntry cloneCartEntry$default(MobileOrderCartRepositoryImpl mobileOrderCartRepositoryImpl, CartEntry cartEntry, Cart cart, MenuProduct menuProduct, int i, Object obj) {
        if ((i & 4) != 0) {
            menuProduct = null;
        }
        return mobileOrderCartRepositoryImpl.cloneCartEntry(cartEntry, cart, menuProduct);
    }

    private final CartEntry getLinkedCartEntry(MenuProduct product, CartEntry cartEntry, Cart cart) {
        if (getLinkedProduct(product) == null || cartEntry == null) {
            return null;
        }
        return cloneCartEntry(cartEntry, cart, product);
    }

    private final MenuProduct getLinkedProduct(MenuProduct product) {
        String linkedMenuItemUuid = product != null ? product.getLinkedMenuItemUuid() : null;
        if (linkedMenuItemUuid == null || StringsKt.isBlank(linkedMenuItemUuid)) {
            return null;
        }
        return this.session.getFacility().getFacilityMenu().getProductById(linkedMenuItemUuid);
    }

    private final List<ProductModifier> getModifiersForProduct(Collection<CartEntryModifier> modifiers) {
        ArrayList arrayList = new ArrayList();
        for (CartEntryModifier cartEntryModifier : modifiers) {
            String name = cartEntryModifier.getName();
            String strCartItemModifierName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            if (name == null) {
                name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            MenuProduct product = cartEntryModifier.getProduct();
            String name2 = product != null ? product.getName() : null;
            if (name2 != null) {
                strCartItemModifierName = name2;
            }
            MenuProduct product2 = cartEntryModifier.getProduct();
            Integer numValueOf = product2 != null ? Integer.valueOf(product2.getPrice()) : null;
            String name3 = cartEntryModifier.getName();
            if (name3 != null && name3.length() != 0 && !cartEntryModifier.getProduct().isComboMeal() && !cartEntryModifier.isRequired()) {
                strCartItemModifierName = this.copyProvider.cartItemModifierName(name, strCartItemModifierName);
            }
            ProductModifier productModifier = new ProductModifier(name, strCartItemModifierName, numValueOf);
            HashMap modifiers2 = cartEntryModifier.getModifiers();
            Intrinsics.checkNotNullExpressionValue(modifiers2, "getModifiers(...)");
            ArrayList arrayList2 = new ArrayList(modifiers2.size());
            for (Map.Entry entry : modifiers2.entrySet()) {
                arrayList2.add(new ProductModifier(null, ((CartEntryModifier) entry.getValue()).getName() + " - " + ((CartEntryModifier) entry.getValue()).getProduct().getName(), Integer.valueOf(((CartEntryModifier) entry.getValue()).getProduct().getPrice()), 1, null));
            }
            CollectionsKt.addAll(arrayList, CollectionsKt.plus(CollectionsKt.listOf(productModifier), arrayList2));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public VNErrorWrapper cloneAndAddCartItem(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Cart cart = this.session.getCart();
        CartEntry cartEntry = cart.getCartEntry(uuid);
        if (cartEntry != null) {
            Intrinsics.checkNotNull(cart);
            p pVarAddEntry = cart.addEntry(cloneCartEntry$default(this, cartEntry, cart, null, 4, null), getLinkedCartEntry(getLinkedProduct(cartEntry.getProduct()), cartEntry, cart), 1);
            if (pVarAddEntry.d()) {
                return (VNErrorWrapper) pVarAddEntry.c();
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public CartEntry getCartEntry(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Cart cart = this.session.getCart();
        if (cart != null) {
            return cart.getCartEntry(uuid);
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public Object getCartItems(@NotNull Continuation<? super List<Product>> continuation) {
        Cart cart = this.session.getCart();
        if (cart.getTotalItemCount() == 0) {
            return CollectionsKt.emptyList();
        }
        Collection cartEntryList = cart.getCartEntryList();
        Intrinsics.checkNotNullExpressionValue(cartEntryList, "getCartEntryList(...)");
        Collection<CartEntry> collection = cartEntryList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        for (CartEntry cartEntry : collection) {
            MenuProduct product = cartEntry.getProduct();
            String id = cartEntry.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name = product.getName();
            Integer numBoxInt = Boxing.boxInt(product.getPrice());
            String detailImageUrl = product.getDetailImageUrl();
            Collection<CartEntryModifier> modifiersCollection = cartEntry.getModifiersCollection();
            Intrinsics.checkNotNullExpressionValue(modifiersCollection, "getModifiersCollection(...)");
            arrayList.add(new Product(id, name, numBoxInt, detailImageUrl, getModifiersForProduct(modifiersCollection), product.isComboMeal()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public Object getCartUpsell(@NotNull Continuation<? super CartUpsellWrapper> continuation) {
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
        Object upsellProduct = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(upsellProduct);
            anonymousClass1.label = 1;
            upsellProduct = getUpsellProduct(anonymousClass1);
            if (upsellProduct == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(upsellProduct);
        }
        CartUpsellWrapper cartUpsellWrapper = (CartUpsellWrapper) upsellProduct;
        MenuProduct upsellProduct2 = cartUpsellWrapper.getUpsellProduct();
        if (upsellProduct2 != null) {
            this.upsell = upsellProduct2;
        }
        return cartUpsellWrapper;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public MenuProduct getExistingUpsellProduct(@Nullable String productId) {
        Collection cartEntryList;
        Object next;
        if (productId == null || productId.length() == 0 || this.upsell != null) {
            return this.upsell;
        }
        Cart cart = this.session.getCart();
        if (cart != null && (cartEntryList = cart.getCartEntryList()) != null) {
            Iterator it = cartEntryList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((CartEntry) next).getProduct().getId(), productId));
            CartEntry cartEntry = (CartEntry) next;
            if (cartEntry != null) {
                return cartEntry.getProduct();
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @NotNull
    public FacilityData getFacilityData() {
        Facility facility = this.session.getFacility();
        String name = facility.getName();
        String locationParkResort = facility.getLocationParkResort();
        String locationLandArea = facility.getLocationLandArea();
        FacilityMenu facilityMenu = facility.getFacilityMenu();
        String mealPeriodName = facilityMenu != null ? facilityMenu.getMealPeriodName() : null;
        if (mealPeriodName == null) {
            mealPeriodName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        return new FacilityData(name, locationParkResort, locationLandArea, mealPeriodName);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    public int getFacilityMaxTotalPrice() {
        FacilityMenu facilityMenu;
        Facility facility = this.session.getFacility();
        if (facility == null || (facilityMenu = facility.getFacilityMenu()) == null) {
            return 0;
        }
        return facilityMenu.getMaxTotalPrice();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    public int getGifLoopCount() {
        return this.session.getGifLoopCount();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository
    @Nullable
    public CartEntry removeCartItem(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.session.getCart().removeCartEntry(uuid);
    }
}
