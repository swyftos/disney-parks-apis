package com.disney.wdpro.facilityui.model.finderfilter;

import com.disney.wdpro.facility.model.FeaturedFilter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.disney.wdpro.facilityui.model.finderfilter.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/model/finderfilter/g;", "", "", "Le80/c;", "filterGroups", "", "nonCollapsibleGroups", "Lcom/disney/wdpro/facility/model/FeaturedFilter;", "featuredFilters", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FiltersQueryEvent {
    private final List<FeaturedFilter> featuredFilters;
    private final List<e80.c> filterGroups;
    private final List<String> nonCollapsibleGroups;

    public FiltersQueryEvent(List<? extends e80.c> list, List<String> list2, List<FeaturedFilter> list3) {
        Intrinsics.checkNotNullParameter(list, "filterGroups");
        Intrinsics.checkNotNullParameter(list2, "nonCollapsibleGroups");
        Intrinsics.checkNotNullParameter(list3, "featuredFilters");
        this.filterGroups = list;
        this.nonCollapsibleGroups = list2;
        this.featuredFilters = list3;
    }

    public final List<FeaturedFilter> a() {
        return this.featuredFilters;
    }

    public final List<e80.c> b() {
        return this.filterGroups;
    }

    public final List<String> c() {
        return this.nonCollapsibleGroups;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FiltersQueryEvent)) {
            return false;
        }
        FiltersQueryEvent filtersQueryEvent = (FiltersQueryEvent) other;
        return Intrinsics.areEqual(this.filterGroups, filtersQueryEvent.filterGroups) && Intrinsics.areEqual(this.nonCollapsibleGroups, filtersQueryEvent.nonCollapsibleGroups) && Intrinsics.areEqual(this.featuredFilters, filtersQueryEvent.featuredFilters);
    }

    public int hashCode() {
        return (((this.filterGroups.hashCode() * 31) + this.nonCollapsibleGroups.hashCode()) * 31) + this.featuredFilters.hashCode();
    }

    public String toString() {
        return "FiltersQueryEvent(filterGroups=" + this.filterGroups + ", nonCollapsibleGroups=" + this.nonCollapsibleGroups + ", featuredFilters=" + this.featuredFilters + ")";
    }
}
