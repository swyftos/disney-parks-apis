package com.disney.wdpro.eservices_ui.commons.checkout.ui;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\n\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "", "viewType", "<init>", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/Integer;)V", "getViewType", "()I", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "setResortItem", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "Ljava/lang/String;", "getBalance", "()Ljava/lang/String;", "setBalance", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setViewType", "(Ljava/lang/Integer;)V", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutAdapterViewModel implements g {
    public static final int CHECKOUT_VIEW_TYPE = 8000;

    @Nullable
    private String balance;

    @Nullable
    private ResortItem resortItem;

    @Nullable
    private Integer viewType;

    public CheckoutAdapterViewModel() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final String getBalance() {
        return this.balance;
    }

    @Nullable
    public final ResortItem getResortItem() {
        return this.resortItem;
    }

    @Nullable
    public final Integer getViewType() {
        return this.viewType;
    }

    public final void setBalance(@Nullable String str) {
        this.balance = str;
    }

    public final void setResortItem(@Nullable ResortItem resortItem) {
        this.resortItem = resortItem;
    }

    public final void setViewType(@Nullable Integer num) {
        this.viewType = num;
    }

    public CheckoutAdapterViewModel(@Nullable ResortItem resortItem, @Nullable String str, @Nullable Integer num) {
        this.resortItem = resortItem;
        this.balance = str;
        this.viewType = num;
    }

    public int getViewType() {
        Integer num = this.viewType;
        return num != null ? num.intValue() : CHECKOUT_VIEW_TYPE;
    }

    public /* synthetic */ CheckoutAdapterViewModel(ResortItem resortItem, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : resortItem, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num);
    }
}
