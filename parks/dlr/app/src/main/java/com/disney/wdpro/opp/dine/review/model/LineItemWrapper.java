package com.disney.wdpro.opp.dine.review.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotalLineItem;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.common.collect.n1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/model/LineItemWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parentLineItem", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;", "modifierLineItemList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;Ljava/util/List;)V", "getParentLineItem", "()Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotalLineItem;", "getModifierLineItemList", "()Ljava/util/List;", "hasPromotions", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLineItemWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineItemWrapper.kt\ncom/disney/wdpro/opp/dine/review/model/LineItemWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n295#2,2:25\n*S KotlinDebug\n*F\n+ 1 LineItemWrapper.kt\ncom/disney/wdpro/opp/dine/review/model/LineItemWrapper\n*L\n22#1:25,2\n*E\n"})
public final class LineItemWrapper {
    public static final int $stable = 8;

    @NotNull
    private final List<OrderTotalLineItem> modifierLineItemList;

    @NotNull
    private final OrderTotalLineItem parentLineItem;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public LineItemWrapper(@NotNull OrderTotalLineItem orderTotalLineItem) {
        Intrinsics.checkNotNullParameter(orderTotalLineItem, "parentLineItem");
        List list = null;
        this(orderTotalLineItem, list, 2, list);
    }

    @NotNull
    public final List<OrderTotalLineItem> getModifierLineItemList() {
        return this.modifierLineItemList;
    }

    @NotNull
    public final OrderTotalLineItem getParentLineItem() {
        return this.parentLineItem;
    }

    /* JADX WARN: Code duplicated, block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    public final boolean hasPromotions() {
        if (!CollectionUtils.isNullOrEmpty(this.parentLineItem.getPromotions())) {
            return true;
        }
        if (this.modifierLineItemList.isEmpty()) {
            return false;
        }
        for (Object obj : this.modifierLineItemList) {
            if (!CollectionUtils.isNullOrEmpty(((OrderTotalLineItem) obj).getPromotions())) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    @JvmOverloads
    public LineItemWrapper(@NotNull OrderTotalLineItem orderTotalLineItem, @NotNull List<OrderTotalLineItem> list) {
        Intrinsics.checkNotNullParameter(orderTotalLineItem, "parentLineItem");
        Intrinsics.checkNotNullParameter(list, "modifierLineItemList");
        this.parentLineItem = orderTotalLineItem;
        this.modifierLineItemList = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LineItemWrapper(OrderTotalLineItem orderTotalLineItem, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            list = n1.i();
            Intrinsics.checkNotNullExpressionValue(list, "newArrayList(...)");
        }
        this(orderTotalLineItem, list);
    }
}
