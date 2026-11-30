package com.disney.wdpro.ticketcommerce.ui.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalItem;", "pricingModalItemList", "<init>", "(Ljava/util/List;)V", "", "getViewType", "()I", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/disney/wdpro/ticketcommerce/ui/model/KPricingModalListItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getPricingModalItemList", "viewType", "I", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class KPricingModalListItem implements g {

    @NotNull
    private final List<KPricingModalItem> pricingModalItemList;
    private final int viewType;

    public KPricingModalListItem(@NotNull List<KPricingModalItem> list) {
        Intrinsics.checkNotNullParameter(list, "pricingModalItemList");
        this.pricingModalItemList = list;
        this.viewType = RecyclerViewConstants.PRICE_CHANGE_ITEM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KPricingModalListItem copy$default(KPricingModalListItem kPricingModalListItem, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kPricingModalListItem.pricingModalItemList;
        }
        return kPricingModalListItem.copy(list);
    }

    @NotNull
    public final List<KPricingModalItem> component1() {
        return this.pricingModalItemList;
    }

    @NotNull
    public final KPricingModalListItem copy(@NotNull List<KPricingModalItem> pricingModalItemList) {
        Intrinsics.checkNotNullParameter(pricingModalItemList, "pricingModalItemList");
        return new KPricingModalListItem(pricingModalItemList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof KPricingModalListItem) && Intrinsics.areEqual(this.pricingModalItemList, ((KPricingModalListItem) other).pricingModalItemList);
    }

    @NotNull
    public final List<KPricingModalItem> getPricingModalItemList() {
        return this.pricingModalItemList;
    }

    public int getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return this.pricingModalItemList.hashCode();
    }

    @NotNull
    public String toString() {
        return "KPricingModalListItem(pricingModalItemList=" + this.pricingModalItemList + ")";
    }
}
