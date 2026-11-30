package com.disney.wdpro.eservices_ui.dine_plans.history.adapters.view;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.Coupon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B]\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B?\b\u0010\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R.\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R(\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b \u0010\u0018R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\"\u0010\u0018R\u0011\u0010$\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/history/adapters/view/DineHistoryViewModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "coupons", "", "time", "redeemedBy", "type", "restaurant", "contentDescription", "transactionContentDescription", "", "indexInSection", "totalItemsInSection", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getViewType", "()I", "I", "value", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getRestaurant", "getRedeemedBy", "Ljava/util/List;", "getCoupons", "()Ljava/util/List;", "getTime", "getContentDescription", "getTransactionContentDescription", "", "isLastItemOnSection", "()Z", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DineHistoryViewModel implements g {

    @NotNull
    private final String contentDescription;

    @NotNull
    private final List<Coupon> coupons;
    private final int indexInSection;

    @Nullable
    private String redeemedBy;

    @Nullable
    private String restaurant;

    @NotNull
    private final String time;
    private final int totalItemsInSection;

    @NotNull
    private final String transactionContentDescription;

    @Nullable
    private String type;

    /* JADX WARN: Multi-variable type inference failed */
    public DineHistoryViewModel(@NotNull List<? extends Coupon> list, @NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull String str6, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "coupons");
        Intrinsics.checkNotNullParameter(str, "time");
        Intrinsics.checkNotNullParameter(str5, "contentDescription");
        Intrinsics.checkNotNullParameter(str6, "transactionContentDescription");
        this.coupons = list;
        this.time = str;
        this.redeemedBy = str2;
        this.type = str3;
        this.restaurant = str4;
        this.contentDescription = str5;
        this.transactionContentDescription = str6;
        this.indexInSection = i;
        this.totalItemsInSection = i2;
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final List<Coupon> getCoupons() {
        return this.coupons;
    }

    @Nullable
    public final String getRedeemedBy() {
        return this.redeemedBy;
    }

    @Nullable
    public final String getRestaurant() {
        return this.restaurant;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final String getTransactionContentDescription() {
        return this.transactionContentDescription;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public abstract int getViewType();

    public final boolean isLastItemOnSection() {
        return this.totalItemsInSection == this.indexInSection + 1;
    }

    protected final void setType(@Nullable String str) {
        this.type = str;
    }

    public DineHistoryViewModel(@NotNull List<? extends Coupon> list, @NotNull String str, @NotNull String str2, @NotNull String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "coupons");
        Intrinsics.checkNotNullParameter(str, "time");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        Intrinsics.checkNotNullParameter(str3, "transactionContentDescription");
        this.coupons = CollectionsKt.sorted(list);
        this.time = str;
        this.contentDescription = str2;
        this.transactionContentDescription = str3;
        this.indexInSection = i;
        this.totalItemsInSection = i2;
    }
}
