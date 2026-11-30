package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import hy.c;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b\n\u0010!R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b\u000b\u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\"\u0010\u0019¨\u0006#"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/seatingarea/adapter/SeatingAreaCategoryRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", c.CATEGORY, "", "Lcom/disney/wdpro/facility/model/Facility$PricingGroup;", "pricingGroups", "", "prices", "", "isAvailable", "isEligible", "info", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ZZLjava/lang/String;)V", "", "getViewType", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "Ljava/util/List;", "getPricingGroups", "()Ljava/util/List;", "Ljava/util/Map;", "getPrices", "()Ljava/util/Map;", "Z", "()Z", "getInfo", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SeatingAreaCategoryRecyclerModel implements g {

    @NotNull
    private final String category;

    @Nullable
    private final String info;
    private final boolean isAvailable;
    private final boolean isEligible;

    @Nullable
    private final Map<String, String> prices;

    @Nullable
    private final List<Facility.PricingGroup> pricingGroups;

    public SeatingAreaCategoryRecyclerModel(@NotNull String str, @Nullable List<? extends Facility.PricingGroup> list, @Nullable Map<String, String> map, boolean z, boolean z2, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, c.CATEGORY);
        this.category = str;
        this.pricingGroups = list;
        this.prices = map;
        this.isAvailable = z;
        this.isEligible = z2;
        this.info = str2;
    }

    public boolean equals(@Nullable Object other) {
        return (other instanceof SeatingAreaCategoryRecyclerModel) && hashCode() == ((SeatingAreaCategoryRecyclerModel) other).hashCode();
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getInfo() {
        return this.info;
    }

    @Nullable
    public final Map<String, String> getPrices() {
        return this.prices;
    }

    @Nullable
    public final List<Facility.PricingGroup> getPricingGroups() {
        return this.pricingGroups;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 1601;
    }

    public int hashCode() {
        return Objects.hash(this.category, this.pricingGroups, this.prices, Boolean.valueOf(this.isAvailable), Boolean.valueOf(this.isEligible), this.info);
    }

    /* JADX INFO: renamed from: isAvailable, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public final boolean getIsEligible() {
        return this.isEligible;
    }

    public /* synthetic */ SeatingAreaCategoryRecyclerModel(String str, List list, Map map, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : map, z, z2, (i & 32) != 0 ? null : str2);
    }
}
