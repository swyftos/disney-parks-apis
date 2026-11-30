package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.repository.ProductAvailabilityRepository;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityData;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityProduct;
import com.disney.commerce.hkdlcommercelib.domain.entity.AvailabilityStatus;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase;", C4Constants.LogDomain.DEFAULT, "availabilityRepository", "Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductAvailabilityRepository;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductAvailabilityRepository;)V", "getAvailability", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterProductWithAvailability", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "availability", "productList", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductAvailabilityUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductAvailabilityUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1617#2,9:50\n1869#2:59\n295#2,2:60\n1870#2:63\n1626#2:64\n1#3:62\n*S KotlinDebug\n*F\n+ 1 ProductAvailabilityUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/ProductAvailabilityUseCase\n*L\n30#1:50,9\n30#1:59\n33#1:60,2\n30#1:63\n30#1:64\n30#1:62\n*E\n"})
public final class ProductAvailabilityUseCase {
    public static final String STATUS_ENABLE = "enabled";
    private final ProductAvailabilityRepository availabilityRepository;
    public static final int $stable = NetworkManager.$stable;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase$getAvailability$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/domain/entity/AvailabilityData;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase$getAvailability$2", f = "ProductAvailabilityUseCase.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super AvailabilityData>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProductAvailabilityUseCase.this.new AnonymousClass2(this.$url, continuation);
        }

        public final Object invokeSuspend(Object obj) {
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
            ProductAvailabilityRepository productAvailabilityRepository = ProductAvailabilityUseCase.this.availabilityRepository;
            String str = this.$url;
            this.label = 1;
            Object availability = productAvailabilityRepository.getAvailability(str, this);
            return availability == coroutine_suspended ? coroutine_suspended : availability;
        }

        public final Object invoke(p0 p0Var, Continuation<? super AvailabilityData> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ProductAvailabilityUseCase(ProductAvailabilityRepository productAvailabilityRepository) {
        Intrinsics.checkNotNullParameter(productAvailabilityRepository, "availabilityRepository");
        this.availabilityRepository = productAvailabilityRepository;
    }

    public final List<HKDLProductCatalog> filterProductWithAvailability(AvailabilityData availability, List<HKDLProductCatalog> productList) {
        HKDLProductCatalog hKDLProductCatalogCopy$default;
        Object next;
        AvailabilityStatus currentDate;
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(productList, "productList");
        if (!Intrinsics.areEqual(availability.getStatus(), STATUS_ENABLE)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (HKDLProductCatalog hKDLProductCatalog : productList) {
            Iterator<T> it = availability.getProducts().iterator();
            do {
                hKDLProductCatalogCopy$default = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AvailabilityProduct) next).getProductId(), hKDLProductCatalog.getProductId()));
            AvailabilityProduct availabilityProduct = (AvailabilityProduct) next;
            if (availabilityProduct != null && (currentDate = availabilityProduct.getCurrentDate()) != null && currentDate.getAvailableForDisplay()) {
                hKDLProductCatalogCopy$default = HKDLProductCatalog.copy$default(hKDLProductCatalog, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0, 0, null, null, null, null, null, null, null, null, Boolean.valueOf(availabilityProduct.getCurrentDate().getAvailableForSale()), 8388607, null);
            }
            if (hKDLProductCatalogCopy$default != null) {
                arrayList.add(hKDLProductCatalogCopy$default);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase$filterProductWithAvailability$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Integer num = 1;
                Boolean availableForSale = ((HKDLProductCatalog) t).getAvailableForSale();
                Boolean bool = Boolean.TRUE;
                return ComparisonsKt.compareValues(Intrinsics.areEqual(availableForSale, bool) ? 0 : num, Intrinsics.areEqual(((HKDLProductCatalog) t2).getAvailableForSale(), bool) ? 0 : 1);
            }
        };
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.commerce.hkdlcommercelib.domain.ProductAvailabilityUseCase$filterProductWithAvailability$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                HKDLProductCatalog hKDLProductCatalog2 = (HKDLProductCatalog) t;
                Boolean availableForSale = hKDLProductCatalog2.getAvailableForSale();
                Boolean bool = Boolean.TRUE;
                HKDLProductCatalog hKDLProductCatalog3 = (HKDLProductCatalog) t2;
                return ComparisonsKt.compareValues(Intrinsics.areEqual(availableForSale, bool) ? Integer.valueOf(hKDLProductCatalog2.getDisplayOrder()) : 0, Intrinsics.areEqual(hKDLProductCatalog3.getAvailableForSale(), bool) ? Integer.valueOf(hKDLProductCatalog3.getDisplayOrder()) : 0);
            }
        });
    }

    public final Object getAvailability(String str, Continuation<? super AvailabilityData> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, null), continuation);
    }
}
