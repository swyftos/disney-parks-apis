package com.disney.wdpro.sag.purchases.factory;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.adapter.ScanAndGoSectionNoticeDelegateAdapter;
import com.disney.wdpro.sag.data.datasource.database.orders.Order;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.purchases.adapter.ScanAndGoPastOrderDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory;", "Lcom/disney/wdpro/sag/purchases/factory/OrderListViewFactory;", "<init>", "()V", "Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;", ScanAndGoApiPathConstants.PATH_ORDER, "", "index", "total", "", "viewDetailsCta", "Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "mapOrderToViewData", "(Lcom/disney/wdpro/sag/data/datasource/database/orders/Order;IILjava/lang/String;)Lcom/disney/wdpro/sag/purchases/adapter/ScanAndGoPastOrderDelegateAdapter$Model;", "", "orders", "footerMessage", "Lcom/disney/wdpro/commons/adapter/g;", "createOrderViews", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderListViewDelegateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderListViewDelegateFactory.kt\ncom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1056#2:51\n1573#2:53\n1604#2,4:54\n1#3:52\n*S KotlinDebug\n*F\n+ 1 OrderListViewDelegateFactory.kt\ncom/disney/wdpro/sag/purchases/factory/OrderListViewDelegateFactory\n*L\n23#1:51\n24#1:53\n24#1:54,4\n*E\n"})
public final class OrderListViewDelegateFactory implements OrderListViewFactory {
    public static final int $stable = 0;

    @Inject
    public OrderListViewDelegateFactory() {
    }

    private final ScanAndGoPastOrderDelegateAdapter.Model mapOrderToViewData(Order order, int index, int total, String viewDetailsCta) {
        return new ScanAndGoPastOrderDelegateAdapter.Model(order.getOrderId(), order.getTotal(), order.getPurchaseDate(), order.getOrderStore().getFacilityId(), order.getItems(), order.getOrderStore().getName(), order.getOrderStore().getAncestorName(), order.getOrderStore().getAncestorLand(), index, total, viewDetailsCta);
    }

    @Override // com.disney.wdpro.sag.purchases.factory.OrderListViewFactory
    @Nullable
    public Object createOrderViews(@NotNull List<Order> list, @NotNull String str, @Nullable String str2, @NotNull Continuation<? super List<? extends g>> continuation) {
        ArrayList arrayList = new ArrayList();
        List<Order> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.disney.wdpro.sag.purchases.factory.OrderListViewDelegateFactory$createOrderViews$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((Order) t).getPurchaseDate()), Long.valueOf(((Order) t2).getPurchaseDate()));
            }
        }));
        CollectionsKt.reverse(mutableList);
        List list3 = mutableList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        int i = 0;
        for (Object obj : list3) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(mapOrderToViewData((Order) obj, i, list.size(), str));
            i = i2;
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new ScanAndGoSectionNoticeDelegateAdapter.Model(str2));
        return arrayList;
    }
}
