package com.disney.hkdlcore.data.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010$\u001a\u00020\u0010HÆ\u0003JY\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", C4Constants.LogDomain.DEFAULT, "listings", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "importantDetails", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/OnePlatformImportantDetail;", "orders", "Lcom/disney/hkdlcore/data/model/OnePlatformOrders;", "mobileOrder", "Lcom/disney/hkdlcore/data/model/OnePlatformMobileOrder;", "projectRalph", "Lcom/disney/hkdlcore/data/model/OnePlatformProjectRalph;", "myExperience", "Lcom/disney/hkdlcore/data/model/MyExperience;", "<init>", "(Ljava/util/List;Ljava/util/Map;Lcom/disney/hkdlcore/data/model/OnePlatformOrders;Lcom/disney/hkdlcore/data/model/OnePlatformMobileOrder;Lcom/disney/hkdlcore/data/model/OnePlatformProjectRalph;Lcom/disney/hkdlcore/data/model/MyExperience;)V", "getListings", "()Ljava/util/List;", "getImportantDetails", "()Ljava/util/Map;", "getOrders", "()Lcom/disney/hkdlcore/data/model/OnePlatformOrders;", "getMobileOrder", "()Lcom/disney/hkdlcore/data/model/OnePlatformMobileOrder;", "getProjectRalph", "()Lcom/disney/hkdlcore/data/model/OnePlatformProjectRalph;", "getMyExperience", "()Lcom/disney/hkdlcore/data/model/MyExperience;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class OnePlatformUiConfig {
    public static final int $stable = 8;
    private final Map<String, OnePlatformImportantDetail> importantDetails;
    private final List<OnePlatformListing> listings;
    private final OnePlatformMobileOrder mobileOrder;
    private final MyExperience myExperience;
    private final OnePlatformOrders orders;
    private final OnePlatformProjectRalph projectRalph;

    public OnePlatformUiConfig(List<OnePlatformListing> list, Map<String, OnePlatformImportantDetail> map, OnePlatformOrders onePlatformOrders, OnePlatformMobileOrder onePlatformMobileOrder, OnePlatformProjectRalph onePlatformProjectRalph, MyExperience myExperience) {
        Intrinsics.checkNotNullParameter(list, "listings");
        Intrinsics.checkNotNullParameter(map, "importantDetails");
        Intrinsics.checkNotNullParameter(onePlatformOrders, "orders");
        Intrinsics.checkNotNullParameter(onePlatformMobileOrder, "mobileOrder");
        Intrinsics.checkNotNullParameter(myExperience, "myExperience");
        this.listings = list;
        this.importantDetails = map;
        this.orders = onePlatformOrders;
        this.mobileOrder = onePlatformMobileOrder;
        this.projectRalph = onePlatformProjectRalph;
        this.myExperience = myExperience;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnePlatformUiConfig copy$default(OnePlatformUiConfig onePlatformUiConfig, List list, Map map, OnePlatformOrders onePlatformOrders, OnePlatformMobileOrder onePlatformMobileOrder, OnePlatformProjectRalph onePlatformProjectRalph, MyExperience myExperience, int i, Object obj) {
        if ((i & 1) != 0) {
            list = onePlatformUiConfig.listings;
        }
        if ((i & 2) != 0) {
            map = onePlatformUiConfig.importantDetails;
        }
        if ((i & 4) != 0) {
            onePlatformOrders = onePlatformUiConfig.orders;
        }
        if ((i & 8) != 0) {
            onePlatformMobileOrder = onePlatformUiConfig.mobileOrder;
        }
        if ((i & 16) != 0) {
            onePlatformProjectRalph = onePlatformUiConfig.projectRalph;
        }
        if ((i & 32) != 0) {
            myExperience = onePlatformUiConfig.myExperience;
        }
        OnePlatformProjectRalph onePlatformProjectRalph2 = onePlatformProjectRalph;
        MyExperience myExperience2 = myExperience;
        return onePlatformUiConfig.copy(list, map, onePlatformOrders, onePlatformMobileOrder, onePlatformProjectRalph2, myExperience2);
    }

    public final List<OnePlatformListing> component1() {
        return this.listings;
    }

    public final Map<String, OnePlatformImportantDetail> component2() {
        return this.importantDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OnePlatformOrders getOrders() {
        return this.orders;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OnePlatformMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OnePlatformProjectRalph getProjectRalph() {
        return this.projectRalph;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MyExperience getMyExperience() {
        return this.myExperience;
    }

    public final OnePlatformUiConfig copy(List<OnePlatformListing> listings, Map<String, OnePlatformImportantDetail> importantDetails, OnePlatformOrders orders, OnePlatformMobileOrder mobileOrder, OnePlatformProjectRalph projectRalph, MyExperience myExperience) {
        Intrinsics.checkNotNullParameter(listings, "listings");
        Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
        Intrinsics.checkNotNullParameter(orders, "orders");
        Intrinsics.checkNotNullParameter(mobileOrder, "mobileOrder");
        Intrinsics.checkNotNullParameter(myExperience, "myExperience");
        return new OnePlatformUiConfig(listings, importantDetails, orders, mobileOrder, projectRalph, myExperience);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnePlatformUiConfig)) {
            return false;
        }
        OnePlatformUiConfig onePlatformUiConfig = (OnePlatformUiConfig) other;
        return Intrinsics.areEqual(this.listings, onePlatformUiConfig.listings) && Intrinsics.areEqual(this.importantDetails, onePlatformUiConfig.importantDetails) && Intrinsics.areEqual(this.orders, onePlatformUiConfig.orders) && Intrinsics.areEqual(this.mobileOrder, onePlatformUiConfig.mobileOrder) && Intrinsics.areEqual(this.projectRalph, onePlatformUiConfig.projectRalph) && Intrinsics.areEqual(this.myExperience, onePlatformUiConfig.myExperience);
    }

    public final Map<String, OnePlatformImportantDetail> getImportantDetails() {
        return this.importantDetails;
    }

    public final List<OnePlatformListing> getListings() {
        return this.listings;
    }

    public final OnePlatformMobileOrder getMobileOrder() {
        return this.mobileOrder;
    }

    public final MyExperience getMyExperience() {
        return this.myExperience;
    }

    public final OnePlatformOrders getOrders() {
        return this.orders;
    }

    public final OnePlatformProjectRalph getProjectRalph() {
        return this.projectRalph;
    }

    public int hashCode() {
        int iHashCode = ((((((this.listings.hashCode() * 31) + this.importantDetails.hashCode()) * 31) + this.orders.hashCode()) * 31) + this.mobileOrder.hashCode()) * 31;
        OnePlatformProjectRalph onePlatformProjectRalph = this.projectRalph;
        return ((iHashCode + (onePlatformProjectRalph == null ? 0 : onePlatformProjectRalph.hashCode())) * 31) + this.myExperience.hashCode();
    }

    public String toString() {
        return "OnePlatformUiConfig(listings=" + this.listings + ", importantDetails=" + this.importantDetails + ", orders=" + this.orders + ", mobileOrder=" + this.mobileOrder + ", projectRalph=" + this.projectRalph + ", myExperience=" + this.myExperience + ")";
    }
}
