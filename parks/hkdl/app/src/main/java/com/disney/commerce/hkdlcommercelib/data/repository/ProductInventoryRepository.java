package com.disney.commerce.hkdlcommercelib.data.repository;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteProductInventoryDataSource;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslot;
import com.disney.commerce.hkdlcommercelib.features.productdetail.entity.ProductTimeslotGroup;
import com.disney.commerce.hkdlcommercelib.features.productdetail.model.POIInventory;
import com.disney.commerce.hkdlcommercelib.features.productdetail.model.POIShowtime;
import com.disney.commerce.hkdlcommercelib.features.productdetail.model.ProductInventoryResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.di.managers.NetworkManager;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/ProductInventoryRepository;", C4Constants.LogDomain.DEFAULT, "remoteProductInventoryDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductInventoryDataSource;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteProductInventoryDataSource;)V", "getProductTimeslotGroupList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslotGroup;", "productId", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductInventoryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInventoryRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/ProductInventoryRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n1563#2:28\n1634#2,2:29\n1563#2:31\n1634#2,3:32\n1636#2:35\n*S KotlinDebug\n*F\n+ 1 ProductInventoryRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/ProductInventoryRepository\n*L\n14#1:28\n14#1:29,2\n17#1:31\n17#1:32,3\n14#1:35\n*E\n"})
public final class ProductInventoryRepository {
    public static final int $stable = NetworkManager.$stable;
    private final RemoteProductInventoryDataSource remoteProductInventoryDataSource;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.ProductInventoryRepository$getProductTimeslotGroupList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.ProductInventoryRepository", f = "ProductInventoryRepository.kt", i = {0}, l = {12}, m = "getProductTimeslotGroupList", n = {"productId"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProductInventoryRepository.this.getProductTimeslotGroupList(null, this);
        }
    }

    @Inject
    public ProductInventoryRepository(RemoteProductInventoryDataSource remoteProductInventoryDataSource) {
        Intrinsics.checkNotNullParameter(remoteProductInventoryDataSource, "remoteProductInventoryDataSource");
        this.remoteProductInventoryDataSource = remoteProductInventoryDataSource;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getProductTimeslotGroupList(String str, Continuation<? super List<ProductTimeslotGroup>> continuation) throws NoWhenBranchMatchedException, CustomError {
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
        Object objInventory = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInventory);
            RemoteProductInventoryDataSource remoteProductInventoryDataSource = this.remoteProductInventoryDataSource;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            objInventory = remoteProductInventoryDataSource.inventory(str, anonymousClass1);
            if (objInventory == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInventory);
        }
        ProductInventoryResponse productInventoryResponse = (ProductInventoryResponse) objInventory;
        if (!productInventoryResponse.getAvailable()) {
            return CollectionsKt.emptyList();
        }
        List<POIInventory> poiList = productInventoryResponse.getPoiList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(poiList, 10));
        for (POIInventory pOIInventory : poiList) {
            String poiCode = pOIInventory.getPoiCode();
            List<POIShowtime> timeslots = pOIInventory.getTimeslots();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(timeslots, 10));
            for (POIShowtime pOIShowtime : timeslots) {
                arrayList2.add(new ProductTimeslot(String.valueOf(pOIShowtime.getEventId()), pOIShowtime.getFrom(), pOIShowtime.getTo()));
            }
            arrayList.add(new ProductTimeslotGroup(poiCode, arrayList2));
        }
        return arrayList;
    }
}
