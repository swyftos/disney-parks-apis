package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.data.repository.BasketRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityProduct;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedItemDisplayModelAccessibility;
import com.disney.commerce.hkdlcommercelib.features.checkout.recommended.displaymodel.RecommendedListDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntity;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJx\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00112\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase;", C4Constants.LogDomain.DEFAULT, "poiLocationConfigRepository", "Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", "checkOutUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;", "basketRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;", "productBasketUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "<init>", "(Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;Lcom/disney/commerce/hkdlcommercelib/domain/CheckOutUseCase;Lcom/disney/commerce/hkdlcommercelib/data/repository/BasketRepository;Lcom/disney/commerce/hkdlcommercelib/domain/ProductBasketUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;)V", "getRecommendedListDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/recommended/displaymodel/RecommendedListDisplayModel;", "productList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "decimalPlace", C4Constants.LogDomain.DEFAULT, "maxQuantityPerTransaction", "isAppliedVoucher", C4Constants.LogDomain.DEFAULT, "poiLocationConfigUrl", "availabilityData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "pricingData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "productTagList", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRecommendedListUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendedListUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1563#2:170\n1634#2,3:171\n1563#2:174\n1634#2,3:175\n774#2:178\n865#2,2:179\n1563#2:181\n1634#2,3:182\n774#2:185\n865#2:186\n295#2,2:187\n295#2,2:189\n295#2,2:191\n866#2:193\n1583#2,11:194\n1878#2,2:205\n295#2,2:207\n1761#2,3:209\n1880#2:213\n1594#2:214\n1#3:212\n*S KotlinDebug\n*F\n+ 1 RecommendedListUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/RecommendedListUseCase\n*L\n56#1:170\n56#1:171,3\n61#1:174\n61#1:175,3\n66#1:178\n66#1:179,2\n67#1:181\n67#1:182,3\n79#1:185\n79#1:186\n80#1:187,2\n81#1:189,2\n82#1:191,2\n79#1:193\n85#1:194,11\n85#1:205,2\n88#1:207,2\n108#1:209,3\n85#1:213\n85#1:214\n85#1:212\n*E\n"})
public final class RecommendedListUseCase {
    public static final int MAX_RECOMMENDED_LIST_ITEM = 5;
    private final BasketRepository basketRepository;
    private final CheckOutUseCase checkOutUseCase;
    private final PoiLocationConfigRepository poiLocationConfigRepository;
    private final ProductBasketUseCase productBasketUseCase;
    private final TranslationUseCase translationUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.RecommendedListUseCase$getRecommendedListDisplayModel$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.RecommendedListUseCase", f = "RecommendedListUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {71}, m = "getRecommendedListDisplayModel", n = {"productList", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, "decimalPlace", "maxQuantityPerTransaction", "poiLocationConfigUrl", "availabilityData", "pricingData", "productTagList", "productList", "listOfProductId", "listOfBasketItemId", "listOfAvailableProductId", "$this$getRecommendedListDisplayModel_u24lambda_u245", "isAppliedVoucher", "$i$a$-runCatching-RecommendedListUseCase$getRecommendedListDisplayModel$poiLocationConfig$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecommendedListUseCase.this.getRecommendedListDisplayModel(null, null, null, null, false, null, null, null, null, this);
        }
    }

    @Inject
    public RecommendedListUseCase(PoiLocationConfigRepository poiLocationConfigRepository, CheckOutUseCase checkOutUseCase, BasketRepository basketRepository, ProductBasketUseCase productBasketUseCase, TranslationUseCase translationUseCase) {
        Intrinsics.checkNotNullParameter(poiLocationConfigRepository, "poiLocationConfigRepository");
        Intrinsics.checkNotNullParameter(checkOutUseCase, "checkOutUseCase");
        Intrinsics.checkNotNullParameter(basketRepository, "basketRepository");
        Intrinsics.checkNotNullParameter(productBasketUseCase, "productBasketUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        this.poiLocationConfigRepository = poiLocationConfigRepository;
        this.checkOutUseCase = checkOutUseCase;
        this.basketRepository = basketRepository;
        this.productBasketUseCase = productBasketUseCase;
        this.translationUseCase = translationUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0225  */
    /* JADX WARN: Code duplicated, block: B:106:0x0239  */
    /* JADX WARN: Code duplicated, block: B:109:0x0246  */
    /* JADX WARN: Code duplicated, block: B:114:0x0258  */
    /* JADX WARN: Code duplicated, block: B:117:0x0265  */
    /* JADX WARN: Code duplicated, block: B:122:0x0277  */
    /* JADX WARN: Code duplicated, block: B:127:0x028c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:139:0x02be  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x030a A[EDGE_INSN: B:154:0x030a->B:166:0x0334 BREAK  A[LOOP:6: B:156:0x0312->B:165:0x0331], PHI: r2
  0x030a: PHI (r2v10 java.util.Iterator) = (r2v6 java.util.Iterator), (r2v6 java.util.Iterator), (r2v26 java.util.Iterator), (r2v6 java.util.Iterator) binds: [B:146:0x02f1, B:148:0x02f7, B:227:0x030a, B:153:0x0308] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0336 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:181:0x03df  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:209:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01eb A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:97:0x0211  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getRecommendedListDisplayModel(List<HKDLProductCatalog> list, String str, Integer num, Integer num2, boolean z, String str2, AvailabilityData availabilityData, List<ProductDiscountPrice> list2, List<String> list3, Continuation<? super RecommendedListDisplayModel> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        List arrayList;
        String str3;
        Integer num3;
        Double d;
        List<String> list4;
        List list5;
        List list6;
        List list7;
        List<String> list8;
        Integer num4;
        List list9;
        Object obj2;
        PoiLocationConfig poiLocationConfig;
        SalesConfig salesConfig;
        List<String> recommendedProductIds;
        List listFilterNotNull;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it;
        int i;
        String str4;
        Iterator it2;
        Object next;
        HKDLProductCatalog hKDLProductCatalog;
        Double dBoxDouble;
        Object objBoxBoolean;
        List<String> list10;
        Iterator it3;
        boolean z2;
        Object recommendedItemDisplayModel;
        List<String> productTag;
        String str5;
        Iterator it4;
        Object next2;
        Iterator it5;
        Object next3;
        Iterator it6;
        Object next4;
        Integer num5 = num2;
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
        Object localPoiLocationConfigWithException = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(localPoiLocationConfigWithException);
            if (z || list2 == null || availabilityData == null || str2 == null || num5 == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(CheckOutUseCase.checkOutProductList$default(this.checkOutUseCase, list, list2, null, 4, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            List list11 = (List) obj;
            if (list11 == null) {
                return null;
            }
            List list12 = list11;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
            Iterator it7 = list12.iterator();
            while (it7.hasNext()) {
                arrayList4.add(((HKDLProductCatalog) it7.next()).getProductId());
            }
            List<BasketItemEntity> allBasketProductList = this.basketRepository.getAllBasketProductList();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(allBasketProductList, 10));
            Iterator<T> it8 = allBasketProductList.iterator();
            while (it8.hasNext()) {
                arrayList5.add(((BasketItemEntity) it8.next()).getProductId());
            }
            List<AvailabilityProduct> products = availabilityData.getProducts();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : products) {
                AvailabilityProduct availabilityProduct = (AvailabilityProduct) obj3;
                if (availabilityProduct.getCurrentDate().getAvailableForDisplay() && availabilityProduct.getCurrentDate().getAvailableForSale()) {
                    arrayList6.add(obj3);
                }
            }
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it9 = arrayList6.iterator();
            while (it9.hasNext()) {
                arrayList.add(((AvailabilityProduct) it9.next()).getProductId());
            }
            try {
                Result.Companion companion3 = Result.Companion;
                PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                str3 = str;
                try {
                    anonymousClass1.L$1 = str3;
                    num3 = num;
                    try {
                        anonymousClass1.L$2 = num3;
                        anonymousClass1.L$3 = num5;
                        d = null;
                        try {
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(availabilityData);
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(list2);
                            list4 = list3;
                            try {
                                anonymousClass1.L$7 = list4;
                                anonymousClass1.L$8 = list11;
                                anonymousClass1.L$9 = arrayList4;
                                anonymousClass1.L$10 = arrayList5;
                                anonymousClass1.L$11 = arrayList;
                                anonymousClass1.L$12 = SpillingKt.nullOutSpilledVariable(this);
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                localPoiLocationConfigWithException = poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str2, anonymousClass1);
                                if (localPoiLocationConfigWithException == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list5 = list11;
                                list8 = list4;
                                list6 = arrayList4;
                                list7 = arrayList5;
                                num4 = num5;
                                list9 = arrayList;
                                obj2 = Result.constructor-impl((PoiLocationConfig) localPoiLocationConfigWithException);
                            } catch (Throwable th2) {
                                th = th2;
                                list5 = list11;
                                list6 = arrayList4;
                                list7 = arrayList5;
                                Result.Companion companion4 = Result.Companion;
                                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                num4 = num5;
                                list8 = list4;
                                list9 = arrayList;
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = d;
                                }
                                poiLocationConfig = (PoiLocationConfig) obj2;
                                if (poiLocationConfig != null) {
                                    return d;
                                }
                                arrayList2 = new ArrayList();
                                for (Object obj4 : listFilterNotNull) {
                                    str5 = (String) obj4;
                                    it4 = list6.iterator();
                                    do {
                                        if (it4.hasNext()) {
                                            next2 = d;
                                            break;
                                        }
                                        next2 = it4.next();
                                    } while (!Intrinsics.areEqual((String) next2, str5));
                                    if (next2 != null) {
                                        it5 = list7.iterator();
                                        do {
                                            if (it5.hasNext()) {
                                                next3 = d;
                                                break;
                                            }
                                            next3 = it5.next();
                                        } while (!Intrinsics.areEqual((String) next3, str5));
                                        if (next3 == null) {
                                            it6 = list9.iterator();
                                            do {
                                                if (it6.hasNext()) {
                                                    next4 = d;
                                                    break;
                                                }
                                                next4 = it6.next();
                                            } while (!Intrinsics.areEqual((String) next4, str5));
                                            if (next4 != null) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                    }
                                }
                                arrayList3 = new ArrayList();
                                it = arrayList2.iterator();
                                i = 0;
                                while (it.hasNext()) {
                                    Object next5 = it.next();
                                    int i4 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    str4 = (String) next5;
                                    it2 = list5.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next = d;
                                            break;
                                        }
                                        next = it2.next();
                                    } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
                                    hKDLProductCatalog = (HKDLProductCatalog) next;
                                    if (hKDLProductCatalog != null) {
                                        dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
                                    } else {
                                        dBoxDouble = d;
                                    }
                                    Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
                                    if (hKDLProductCatalog != null) {
                                        objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
                                    } else {
                                        objBoxBoolean = d;
                                    }
                                    list10 = list8;
                                    if (list10 != null) {
                                        it3 = it;
                                        z2 = false;
                                        break;
                                    }
                                    it3 = it;
                                    z2 = false;
                                    break;
                                    if (hKDLProductCatalog == null) {
                                        recommendedItemDisplayModel = d;
                                    } else {
                                        recommendedItemDisplayModel = d;
                                    }
                                    if (recommendedItemDisplayModel != null) {
                                        arrayList3.add(recommendedItemDisplayModel);
                                    }
                                    i = i4;
                                    it = it3;
                                }
                                List listTake = CollectionsKt.take(arrayList3, 5);
                                if (listTake == null) {
                                    return d;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            list4 = list3;
                            list5 = list11;
                            list6 = arrayList4;
                            list7 = arrayList5;
                            Result.Companion companion5 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                            num4 = num5;
                            list8 = list4;
                            list9 = arrayList;
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = d;
                            }
                            poiLocationConfig = (PoiLocationConfig) obj2;
                            if (poiLocationConfig != null) {
                                return d;
                            }
                            arrayList2 = new ArrayList();
                            while (r0.hasNext()) {
                                str5 = (String) obj4;
                                it4 = list6.iterator();
                                do {
                                    if (it4.hasNext()) {
                                        next2 = d;
                                        break;
                                    }
                                    next2 = it4.next();
                                } while (!Intrinsics.areEqual((String) next2, str5));
                                if (next2 != null) {
                                    it5 = list7.iterator();
                                    do {
                                        if (it5.hasNext()) {
                                            next3 = d;
                                            break;
                                        }
                                        next3 = it5.next();
                                    } while (!Intrinsics.areEqual((String) next3, str5));
                                    if (next3 == null) {
                                        it6 = list9.iterator();
                                        do {
                                            if (it6.hasNext()) {
                                                next4 = d;
                                                break;
                                            }
                                            next4 = it6.next();
                                        } while (!Intrinsics.areEqual((String) next4, str5));
                                        if (next4 != null) {
                                            arrayList2.add(obj4);
                                        }
                                    }
                                }
                            }
                            arrayList3 = new ArrayList();
                            it = arrayList2.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                Object next6 = it.next();
                                int i5 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                str4 = (String) next6;
                                it2 = list5.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next = d;
                                        break;
                                    }
                                    next = it2.next();
                                } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
                                hKDLProductCatalog = (HKDLProductCatalog) next;
                                if (hKDLProductCatalog != null) {
                                    dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
                                } else {
                                    dBoxDouble = d;
                                }
                                Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
                                if (hKDLProductCatalog != null) {
                                    objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
                                } else {
                                    objBoxBoolean = d;
                                }
                                list10 = list8;
                                if (list10 != null) {
                                    it3 = it;
                                    z2 = false;
                                    break;
                                }
                                it3 = it;
                                z2 = false;
                                break;
                                if (hKDLProductCatalog == null) {
                                    recommendedItemDisplayModel = d;
                                } else {
                                    recommendedItemDisplayModel = d;
                                }
                                if (recommendedItemDisplayModel != null) {
                                    arrayList3.add(recommendedItemDisplayModel);
                                }
                                i = i5;
                                it = it3;
                            }
                            List listTake2 = CollectionsKt.take(arrayList3, 5);
                            if (listTake2 == null) {
                                return d;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        d = null;
                        list4 = list3;
                        list5 = list11;
                        list6 = arrayList4;
                        list7 = arrayList5;
                        Result.Companion companion6 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        num4 = num5;
                        list8 = list4;
                        list9 = arrayList;
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = d;
                        }
                        poiLocationConfig = (PoiLocationConfig) obj2;
                        if (poiLocationConfig != null) {
                            return d;
                        }
                        arrayList2 = new ArrayList();
                        while (r0.hasNext()) {
                            str5 = (String) obj4;
                            it4 = list6.iterator();
                            do {
                                if (it4.hasNext()) {
                                    next2 = d;
                                    break;
                                }
                                next2 = it4.next();
                            } while (!Intrinsics.areEqual((String) next2, str5));
                            if (next2 != null) {
                                it5 = list7.iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next3 = d;
                                        break;
                                    }
                                    next3 = it5.next();
                                } while (!Intrinsics.areEqual((String) next3, str5));
                                if (next3 == null) {
                                    it6 = list9.iterator();
                                    do {
                                        if (it6.hasNext()) {
                                            next4 = d;
                                            break;
                                        }
                                        next4 = it6.next();
                                    } while (!Intrinsics.areEqual((String) next4, str5));
                                    if (next4 != null) {
                                        arrayList2.add(obj4);
                                    }
                                }
                            }
                        }
                        arrayList3 = new ArrayList();
                        it = arrayList2.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            Object next7 = it.next();
                            int i6 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            str4 = (String) next7;
                            it2 = list5.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = d;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
                            hKDLProductCatalog = (HKDLProductCatalog) next;
                            if (hKDLProductCatalog != null) {
                                dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
                            } else {
                                dBoxDouble = d;
                            }
                            Map mapMapOf3 = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
                            if (hKDLProductCatalog != null) {
                                objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
                            } else {
                                objBoxBoolean = d;
                            }
                            list10 = list8;
                            if (list10 != null) {
                                it3 = it;
                                z2 = false;
                                break;
                            }
                            it3 = it;
                            z2 = false;
                            break;
                            if (hKDLProductCatalog == null) {
                                recommendedItemDisplayModel = d;
                            } else {
                                recommendedItemDisplayModel = d;
                            }
                            if (recommendedItemDisplayModel != null) {
                                arrayList3.add(recommendedItemDisplayModel);
                            }
                            i = i6;
                            it = it3;
                        }
                        List listTake3 = CollectionsKt.take(arrayList3, 5);
                        if (listTake3 == null) {
                            return d;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    num3 = num;
                    d = null;
                    list4 = list3;
                    list5 = list11;
                    list6 = arrayList4;
                    list7 = arrayList5;
                    Result.Companion companion7 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    num4 = num5;
                    list8 = list4;
                    list9 = arrayList;
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = d;
                    }
                    poiLocationConfig = (PoiLocationConfig) obj2;
                    if (poiLocationConfig != null) {
                        return d;
                    }
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        str5 = (String) obj4;
                        it4 = list6.iterator();
                        do {
                            if (it4.hasNext()) {
                                next2 = d;
                                break;
                            }
                            next2 = it4.next();
                        } while (!Intrinsics.areEqual((String) next2, str5));
                        if (next2 != null) {
                            it5 = list7.iterator();
                            do {
                                if (it5.hasNext()) {
                                    next3 = d;
                                    break;
                                }
                                next3 = it5.next();
                            } while (!Intrinsics.areEqual((String) next3, str5));
                            if (next3 == null) {
                                it6 = list9.iterator();
                                do {
                                    if (it6.hasNext()) {
                                        next4 = d;
                                        break;
                                    }
                                    next4 = it6.next();
                                } while (!Intrinsics.areEqual((String) next4, str5));
                                if (next4 != null) {
                                    arrayList2.add(obj4);
                                }
                            }
                        }
                    }
                    arrayList3 = new ArrayList();
                    it = arrayList2.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        Object next8 = it.next();
                        int i7 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        str4 = (String) next8;
                        it2 = list5.iterator();
                        do {
                            if (it2.hasNext()) {
                                next = d;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
                        hKDLProductCatalog = (HKDLProductCatalog) next;
                        if (hKDLProductCatalog != null) {
                            dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
                        } else {
                            dBoxDouble = d;
                        }
                        Map mapMapOf4 = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
                        if (hKDLProductCatalog != null) {
                            objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
                        } else {
                            objBoxBoolean = d;
                        }
                        list10 = list8;
                        if (list10 != null) {
                            it3 = it;
                            z2 = false;
                            break;
                        }
                        it3 = it;
                        z2 = false;
                        break;
                        if (hKDLProductCatalog == null) {
                            recommendedItemDisplayModel = d;
                        } else {
                            recommendedItemDisplayModel = d;
                        }
                        if (recommendedItemDisplayModel != null) {
                            arrayList3.add(recommendedItemDisplayModel);
                        }
                        i = i7;
                        it = it3;
                    }
                    List listTake4 = CollectionsKt.take(arrayList3, 5);
                    if (listTake4 == null) {
                        return d;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                str3 = str;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list9 = (List) anonymousClass1.L$11;
            list7 = (List) anonymousClass1.L$10;
            list6 = (List) anonymousClass1.L$9;
            list5 = (List) anonymousClass1.L$8;
            list8 = (List) anonymousClass1.L$7;
            num4 = (Integer) anonymousClass1.L$3;
            Integer num6 = (Integer) anonymousClass1.L$2;
            String str6 = (String) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
                d = null;
                num3 = num6;
                str3 = str6;
                try {
                    obj2 = Result.constructor-impl((PoiLocationConfig) localPoiLocationConfigWithException);
                } catch (Throwable th7) {
                    th = th7;
                    arrayList = list9;
                    list4 = list8;
                    num5 = num4;
                    Result.Companion companion8 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    num4 = num5;
                    list8 = list4;
                    list9 = arrayList;
                }
            } catch (Throwable th8) {
                th = th8;
                arrayList = list9;
                d = null;
                num5 = num4;
                num3 = num6;
                str3 = str6;
                list4 = list8;
                Result.Companion companion9 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                num4 = num5;
                list8 = list4;
                list9 = arrayList;
                if (Result.isFailure-impl(obj2)) {
                    obj2 = d;
                }
                poiLocationConfig = (PoiLocationConfig) obj2;
                if (poiLocationConfig != null) {
                    return d;
                }
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    str5 = (String) obj4;
                    it4 = list6.iterator();
                    do {
                        if (it4.hasNext()) {
                            next2 = d;
                            break;
                        }
                        next2 = it4.next();
                    } while (!Intrinsics.areEqual((String) next2, str5));
                    if (next2 != null) {
                        it5 = list7.iterator();
                        do {
                            if (it5.hasNext()) {
                                next3 = d;
                                break;
                            }
                            next3 = it5.next();
                        } while (!Intrinsics.areEqual((String) next3, str5));
                        if (next3 == null) {
                            it6 = list9.iterator();
                            do {
                                if (it6.hasNext()) {
                                    next4 = d;
                                    break;
                                }
                                next4 = it6.next();
                            } while (!Intrinsics.areEqual((String) next4, str5));
                            if (next4 != null) {
                                arrayList2.add(obj4);
                            }
                        }
                    }
                }
                arrayList3 = new ArrayList();
                it = arrayList2.iterator();
                i = 0;
                while (it.hasNext()) {
                    Object next9 = it.next();
                    int i8 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    str4 = (String) next9;
                    it2 = list5.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = d;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
                    hKDLProductCatalog = (HKDLProductCatalog) next;
                    if (hKDLProductCatalog != null) {
                        dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
                    } else {
                        dBoxDouble = d;
                    }
                    Map mapMapOf5 = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
                    if (hKDLProductCatalog != null) {
                        objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
                    } else {
                        objBoxBoolean = d;
                    }
                    list10 = list8;
                    if (list10 != null) {
                        it3 = it;
                        z2 = false;
                        break;
                    }
                    it3 = it;
                    z2 = false;
                    break;
                    if (hKDLProductCatalog == null) {
                        recommendedItemDisplayModel = d;
                    } else {
                        recommendedItemDisplayModel = d;
                    }
                    if (recommendedItemDisplayModel != null) {
                        arrayList3.add(recommendedItemDisplayModel);
                    }
                    i = i8;
                    it = it3;
                }
                List listTake5 = CollectionsKt.take(arrayList3, 5);
                if (listTake5 == null) {
                    return d;
                }
            }
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = d;
        }
        poiLocationConfig = (PoiLocationConfig) obj2;
        if (poiLocationConfig != null || (salesConfig = poiLocationConfig.getSalesConfig()) == null || (recommendedProductIds = salesConfig.getRecommendedProductIds()) == null || (listFilterNotNull = CollectionsKt.filterNotNull(recommendedProductIds)) == null) {
            return d;
        }
        arrayList2 = new ArrayList();
        while (r0.hasNext()) {
            str5 = (String) obj4;
            it4 = list6.iterator();
            do {
                if (it4.hasNext()) {
                    next2 = d;
                    break;
                }
                next2 = it4.next();
            } while (!Intrinsics.areEqual((String) next2, str5));
            if (next2 != null) {
                it5 = list7.iterator();
                do {
                    if (it5.hasNext()) {
                        next3 = d;
                        break;
                    }
                    next3 = it5.next();
                } while (!Intrinsics.areEqual((String) next3, str5));
                if (next3 == null) {
                    it6 = list9.iterator();
                    do {
                        if (it6.hasNext()) {
                            next4 = d;
                            break;
                        }
                        next4 = it6.next();
                    } while (!Intrinsics.areEqual((String) next4, str5));
                    if (next4 != null) {
                        arrayList2.add(obj4);
                    }
                }
            }
        }
        arrayList3 = new ArrayList();
        it = arrayList2.iterator();
        i = 0;
        while (it.hasNext()) {
            Object next10 = it.next();
            int i9 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            str4 = (String) next10;
            it2 = list5.iterator();
            do {
                if (it2.hasNext()) {
                    next = d;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((HKDLProductCatalog) next).getProductId(), str4));
            hKDLProductCatalog = (HKDLProductCatalog) next;
            if (hKDLProductCatalog != null) {
                dBoxDouble = Boxing.boxDouble(hKDLProductCatalog.getDisplayPrice());
            } else {
                dBoxDouble = d;
            }
            Map mapMapOf6 = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
            if (hKDLProductCatalog != null) {
                objBoxBoolean = Boxing.boxBoolean(this.productBasketUseCase.isReachedProductMaxLimit(str3, hKDLProductCatalog.getProductId(), hKDLProductCatalog.getMaxQtyAllowedPerOrder(), num4));
            } else {
                objBoxBoolean = d;
            }
            list10 = list8;
            if (list10 != null && !list10.isEmpty()) {
                List<String> list13 = list8;
                if ((list13 instanceof Collection) && list13.isEmpty()) {
                    it3 = it;
                    z2 = false;
                    break;
                }
                Iterator<T> it10 = list13.iterator();
                while (true) {
                    if (!it10.hasNext()) {
                        it3 = it;
                        z2 = false;
                        break;
                    }
                    String str7 = (String) it10.next();
                    it3 = it;
                    if (hKDLProductCatalog != null && (productTag = hKDLProductCatalog.getProductTag()) != null && productTag.contains(str7)) {
                        z2 = true;
                        break;
                    }
                    it = it3;
                }
            } else {
                it3 = it;
                z2 = false;
                break;
            }
            if (hKDLProductCatalog == null && dBoxDouble != null && z2) {
                recommendedItemDisplayModel = new RecommendedItemDisplayModel(str4, hKDLProductCatalog.getProductName(), this.translationUseCase.localize("page_detail.label.hkd.text") + CoreXKt.toHKD(hKDLProductCatalog.getDisplayPrice(), num3), hKDLProductCatalog.getImageURL(), hKDLProductCatalog.isItemOptionGroupNotEmpty() ? d : Boxing.boxInt(R.drawable.plus_icon_48), hKDLProductCatalog.isItemOptionGroupNotEmpty() ? this.translationUseCase.localize("page.btn.select.text") : d, Intrinsics.areEqual(objBoxBoolean, Boxing.boxBoolean(true)), new RecommendedItemDisplayModelAccessibility(ViewXKt.applyValue(AutomationID.CHECKOUT_RECOMMENDED_PRODUCT_CONTAINER, mapMapOf6), ViewXKt.applyValue(AutomationID.CHECKOUT_RECOMMENDED_PRODUCT_IMAGE, mapMapOf6), ViewXKt.applyValue(AutomationID.CHECKOUT_RECOMMENDED_PRODUCT_TEXT_PRODUCT_NAME, mapMapOf6), ViewXKt.applyValue(AutomationID.CHECKOUT_RECOMMENDED_PRODUCT_TEXT_PRICE, mapMapOf6), ViewXKt.applyValue(AutomationID.CHECKOUT_RECOMMENDED_PRODUCT_CTA, mapMapOf6)));
            } else {
                recommendedItemDisplayModel = d;
            }
            if (recommendedItemDisplayModel != null) {
                arrayList3.add(recommendedItemDisplayModel);
            }
            i = i9;
            it = it3;
        }
        List listTake6 = CollectionsKt.take(arrayList3, 5);
        return (listTake6 == null || listTake6.isEmpty()) ? d : new RecommendedListDisplayModel(0, this.translationUseCase.localize("checkout.title.recommended.text"), AutomationID.CHECKOUT_RECOMMENDED_TITLE.getValue(), listTake6, 1, null);
    }
}
