package com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.o;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartDataWrapper;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.Product;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.ProductModifier;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.repository.MobileOrderCartRepository;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooterCopy;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartFooterModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemModifierModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartItemSummaryModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderCartStepperModel;
import com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.SwipeToRemoveCopy;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderPeptasiaCodesKt;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0002J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010#\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCase;", "repository", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/repository/MobileOrderCartRepository;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "increaseStepperBlockList", "Ljava/util/HashSet;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/collections/HashSet;", "swipeToRemove", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/SwipeToRemoveCopy;", "getProductList", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartDataWrapper;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockIncreaseStepperForProduct", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuid", "cleanIncreaseStepperBlockList", "getSwipeToRemoveCopy", "getStepperConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartStepperModel;", "size", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "itemName", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "increaseStepperEnabledForProductGroup", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appendDollarSign", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productPriceWithCount", "count", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuildProductListUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildProductListUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,136:1\n1491#2:137\n1516#2,3:138\n1519#2,3:148\n1563#2:154\n1634#2,3:155\n1563#2:159\n1634#2,2:160\n1563#2:162\n1634#2,3:163\n1636#2:166\n1761#2,3:167\n382#3,7:141\n126#4:151\n153#4,2:152\n155#4:158\n*S KotlinDebug\n*F\n+ 1 BuildProductListUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/domain/use_case/BuildProductListUseCaseImpl\n*L\n38#1:137\n38#1:138,3\n38#1:148,3\n39#1:154\n39#1:155,3\n40#1:159\n40#1:160,2\n53#1:162\n53#1:163,3\n40#1:166\n120#1:167,3\n38#1:141,7\n38#1:151\n38#1:152,2\n38#1:158\n*E\n"})
public final class BuildProductListUseCaseImpl implements BuildProductListUseCase {

    @NotNull
    private static final String DOLLAR_PRICE = "$";

    @NotNull
    private static final String TIMES = "x";

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final HashSet<String> increaseStepperBlockList;

    @NotNull
    private final MobileOrderCartRepository repository;

    @NotNull
    private final SwipeToRemoveCopy swipeToRemove;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCaseImpl$getProductList$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCaseImpl", f = "BuildProductListUseCaseImpl.kt", i = {0}, l = {38}, m = "getProductList", n = {"orderTotalPrice"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuildProductListUseCaseImpl.this.getProductList(this);
        }
    }

    @Inject
    public BuildProductListUseCaseImpl(@NotNull MobileOrderCartRepository mobileOrderCartRepository, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(mobileOrderCartRepository, "repository");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.repository = mobileOrderCartRepository;
        this.copyProvider = mobileOrderCopyProvider;
        this.increaseStepperBlockList = new HashSet<>();
        this.swipeToRemove = getSwipeToRemoveCopy();
    }

    private final String appendDollarSign(double price) {
        return DOLLAR_PRICE + o.a(Double.valueOf(price));
    }

    private final MobileOrderCartStepperModel getStepperConfiguration(int size, String itemName, List<String> uuids) {
        return new MobileOrderCartStepperModel(0, 0, size, Integer.valueOf(y.n(this.copyProvider.getCartSwipeToRemoveDeleteIcon(), MobileOrderPeptasiaCodesKt.TRASH_ICON)), itemName, increaseStepperEnabledForProductGroup(uuids), 2, null);
    }

    private final SwipeToRemoveCopy getSwipeToRemoveCopy() {
        return new SwipeToRemoveCopy(y.n(this.copyProvider.getCartSwipeToRemoveModifyIcon(), MobileOrderPeptasiaCodesKt.MODIFY_ICON), this.copyProvider.getCartSwipeToRemoveModifyText(), y.n(this.copyProvider.getCartSwipeToRemoveRemoveIcon(), MobileOrderPeptasiaCodesKt.REMOVE_ICON), this.copyProvider.getCartSwipeToRemoveRemoveText(), y.n(this.copyProvider.getCartSwipeToRemoveDeleteIcon(), MobileOrderPeptasiaCodesKt.TRASH_ICON));
    }

    private final boolean increaseStepperEnabledForProductGroup(List<String> uuids) {
        List<String> list = uuids;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.increaseStepperBlockList.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    private final String productPriceWithCount(double price, int count) {
        return appendDollarSign(price) + " x " + count;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase
    public void blockIncreaseStepperForProduct(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.increaseStepperBlockList.add(uuid);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase
    public void cleanIncreaseStepperBlockList() {
        this.increaseStepperBlockList.clear();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.wdpro.opp.dine.mvvm.cart.domain.use_case.BuildProductListUseCase
    @Nullable
    public Object getProductList(@NotNull Continuation<? super CartDataWrapper> continuation) {
        AnonymousClass1 anonymousClass1;
        Ref.IntRef intRef;
        int i;
        Iterator it;
        Pair pair;
        Product product;
        ArrayList arrayList;
        double d;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            MobileOrderCartRepository mobileOrderCartRepository = this.repository;
            anonymousClass1.L$0 = intRef2;
            anonymousClass1.label = 1;
            Object cartItems = mobileOrderCartRepository.getCartItems(anonymousClass1);
            if (cartItems == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
            obj = cartItems;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : (Iterable) obj) {
            Product product2 = (Product) obj2;
            Object arrayList2 = linkedHashMap.get(product2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(product2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            i = 10;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it3 = iterable.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((Product) it3.next()).getUuid());
            }
            arrayList3.add(TuplesKt.to(key, arrayList4));
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Pair pair2 = (Pair) it4.next();
            Product product3 = (Product) pair2.getFirst();
            int size = ((List) pair2.getSecond()).size();
            double priceInDollars = product3.getPriceInDollars();
            double d2 = size;
            double d3 = priceInDollars * d2;
            intRef.element += product3.getPriceInCents() * size;
            List list = (List) pair2.getSecond();
            String uuid = product3.getUuid();
            String name = product3.getName();
            String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            String str2 = name == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : name;
            String strProductPriceWithCount = productPriceWithCount(priceInDollars, size);
            String imageUrl = product3.getImageUrl();
            List<ProductModifier> modifiers = product3.getModifiers();
            if (modifiers != null) {
                List<ProductModifier> list2 = modifiers;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                d = 0.0d;
                for (ProductModifier productModifier : list2) {
                    Product product4 = product3;
                    double priceInDollars2 = productModifier.getPriceInDollars();
                    double d4 = priceInDollars2 * d2;
                    d += d4;
                    Iterator it5 = it4;
                    intRef.element += productModifier.getPriceInCents() * size;
                    Pair pair3 = pair2;
                    arrayList.add(new MobileOrderCartItemModifierModel(productModifier.getProduct(), productModifier.getName(), d4 > 0.0d ? productPriceWithCount(priceInDollars2, size) : FetchHomeLocationsUseCaseImpl.EMPTY_STRING));
                    product3 = product4;
                    pair2 = pair3;
                    it4 = it5;
                }
                it = it4;
                pair = pair2;
                product = product3;
            } else {
                it = it4;
                pair = pair2;
                product = product3;
                arrayList = null;
                d = 0.0d;
            }
            ArrayList arrayList6 = arrayList;
            MobileOrderCartItemSummaryModel mobileOrderCartItemSummaryModel = new MobileOrderCartItemSummaryModel(appendDollarSign(d + d3), null, null, 6, null);
            SwipeToRemoveCopy swipeToRemoveCopy = this.swipeToRemove;
            int size2 = ((List) pair.getSecond()).size();
            String name2 = product.getName();
            if (name2 != null) {
                str = name2;
            }
            arrayList5.add(new MobileOrderCartItemModel(list, uuid, str2, strProductPriceWithCount, imageUrl, arrayList6, null, null, mobileOrderCartItemSummaryModel, swipeToRemoveCopy, getStepperConfiguration(size2, str, (List) pair.getSecond()), this.copyProvider.cartItemPriceContentDescription(product.getPriceInCents(), size), product.isComboMeal(), 192, null));
            it4 = it;
            i = 10;
        }
        return new CartDataWrapper(arrayList5, new MobileOrderCartFooterModel(appendDollarSign(((double) intRef.element) / 100.0d), null, null, this.copyProvider.cartFooterPriceContentDescription(intRef.element), new MobileOrderCartFooterCopy(this.copyProvider.getCartFooterSubtotal(), this.copyProvider.getCartFooterReviewOrderSummaryCTA(), this.copyProvider.getCartFooterAddMoreItemsCTA()), 6, null));
    }
}
