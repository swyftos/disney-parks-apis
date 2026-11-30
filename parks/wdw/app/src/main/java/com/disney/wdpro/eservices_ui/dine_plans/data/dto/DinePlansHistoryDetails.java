package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0097\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0015R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0017R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "Ljava/io/Serializable;", "", "", "location", "Ljava/util/Date;", "postingDate", "Lcom/google/common/base/p;", "chargedBy", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Coupon;", "coupons", "<init>", "(Ljava/lang/String;Ljava/util/Date;Lcom/google/common/base/p;Ljava/util/List;)V", "other", "", "compareTo", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;)I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Date;", "component3", "()Lcom/google/common/base/p;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/Date;Lcom/google/common/base/p;Ljava/util/List;)Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "toString", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLocation", "Ljava/util/Date;", "getPostingDate", "Lcom/google/common/base/p;", "getChargedBy", "Ljava/util/List;", "getCoupons", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DinePlansHistoryDetails implements Serializable, Comparable<DinePlansHistoryDetails> {

    @NotNull
    private final p<String> chargedBy;

    @Nullable
    private final List<Coupon> coupons;

    @Nullable
    private final String location;

    @Nullable
    private final Date postingDate;

    public DinePlansHistoryDetails() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinePlansHistoryDetails copy$default(DinePlansHistoryDetails dinePlansHistoryDetails, String str, Date date, p pVar, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = dinePlansHistoryDetails.getLocation();
        }
        if ((i & 2) != 0) {
            date = dinePlansHistoryDetails.getPostingDate();
        }
        if ((i & 4) != 0) {
            pVar = dinePlansHistoryDetails.getChargedBy();
        }
        if ((i & 8) != 0) {
            list = dinePlansHistoryDetails.getCoupons();
        }
        return dinePlansHistoryDetails.copy(str, date, pVar, list);
    }

    @Nullable
    public final String component1() {
        return getLocation();
    }

    @Nullable
    public final Date component2() {
        return getPostingDate();
    }

    @NotNull
    public final p<String> component3() {
        return getChargedBy();
    }

    @Nullable
    public final List<Coupon> component4() {
        return getCoupons();
    }

    @NotNull
    public final DinePlansHistoryDetails copy(@Nullable String location, @Nullable Date postingDate, @NotNull p<String> chargedBy, @Nullable List<? extends Coupon> coupons) {
        Intrinsics.checkNotNullParameter(chargedBy, "chargedBy");
        return new DinePlansHistoryDetails(location, postingDate, chargedBy, coupons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlansHistoryDetails)) {
            return false;
        }
        DinePlansHistoryDetails dinePlansHistoryDetails = (DinePlansHistoryDetails) other;
        return Intrinsics.areEqual(getLocation(), dinePlansHistoryDetails.getLocation()) && Intrinsics.areEqual(getPostingDate(), dinePlansHistoryDetails.getPostingDate()) && Intrinsics.areEqual(getChargedBy(), dinePlansHistoryDetails.getChargedBy()) && Intrinsics.areEqual(getCoupons(), dinePlansHistoryDetails.getCoupons());
    }

    @NotNull
    public p<String> getChargedBy() {
        return this.chargedBy;
    }

    @Nullable
    public List<Coupon> getCoupons() {
        return this.coupons;
    }

    @Nullable
    public String getLocation() {
        return this.location;
    }

    @Nullable
    public Date getPostingDate() {
        return this.postingDate;
    }

    public int hashCode() {
        return ((((((getLocation() == null ? 0 : getLocation().hashCode()) * 31) + (getPostingDate() == null ? 0 : getPostingDate().hashCode())) * 31) + getChargedBy().hashCode()) * 31) + (getCoupons() != null ? getCoupons().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DinePlansHistoryDetails(location=" + getLocation() + ", postingDate=" + getPostingDate() + ", chargedBy=" + getChargedBy() + ", coupons=" + getCoupons() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DinePlansHistoryDetails(@Nullable String str, @Nullable Date date, @NotNull p<String> pVar, @Nullable List<? extends Coupon> list) {
        Intrinsics.checkNotNullParameter(pVar, "chargedBy");
        this.location = str;
        this.postingDate = date;
        this.chargedBy = pVar;
        this.coupons = list;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull DinePlansHistoryDetails other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!Intrinsics.areEqual(getPostingDate(), other.getPostingDate())) {
            Date postingDate = getPostingDate();
            Intrinsics.checkNotNull(postingDate);
            return postingDate.compareTo(other.getPostingDate());
        }
        if (!Intrinsics.areEqual(getLocation(), other.getLocation())) {
            String location = getLocation();
            Intrinsics.checkNotNull(location);
            String location2 = other.getLocation();
            Intrinsics.checkNotNull(location2);
            return location.compareTo(location2);
        }
        if (!getChargedBy().d() || !other.getChargedBy().d()) {
            if (getChargedBy().d()) {
                return -1;
            }
            return !getChargedBy().d() ? 1 : 0;
        }
        String str = (String) getChargedBy().c();
        Object objC = other.getChargedBy().c();
        Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
        return str.compareTo((String) objC);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DinePlansHistoryDetails(String str, Date date, p pVar, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        date = (i & 2) != 0 ? null : date;
        if ((i & 4) != 0) {
            pVar = p.a();
            Intrinsics.checkNotNullExpressionValue(pVar, "absent(...)");
        }
        this(str, date, pVar, (i & 8) != 0 ? null : list);
    }
}
