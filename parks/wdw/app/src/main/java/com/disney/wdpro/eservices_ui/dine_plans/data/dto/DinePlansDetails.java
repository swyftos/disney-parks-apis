package com.disney.wdpro.eservices_ui.dine_plans.data.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "Ljava/io/Serializable;", "generalInfo", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/GeneralInfo;", "entitlements", "", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/Entitlement;", "historyDetails", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansHistoryDetails;", "<init>", "(Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/GeneralInfo;Ljava/util/List;Ljava/util/List;)V", "getGeneralInfo", "()Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/GeneralInfo;", "getEntitlements", "()Ljava/util/List;", "getHistoryDetails", "entitlementsWithNoZeroIssuedValue", "getEntitlementsWithNoZeroIssuedValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePlansDetails.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlansDetails.kt\ncom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n774#2:93\n865#2,2:94\n*S KotlinDebug\n*F\n+ 1 DinePlansDetails.kt\ncom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails\n*L\n28#1:93\n28#1:94,2\n*E\n"})
public /* data */ class DinePlansDetails implements Serializable {

    @SerializedName("couponDetails")
    @Nullable
    private final List<Entitlement> entitlements;

    @Nullable
    private final GeneralInfo generalInfo;

    @SerializedName("couponHistory")
    @Nullable
    private final List<DinePlansHistoryDetails> historyDetails;

    public DinePlansDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DinePlansDetails copy$default(DinePlansDetails dinePlansDetails, GeneralInfo generalInfo, List list, List list2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            generalInfo = dinePlansDetails.getGeneralInfo();
        }
        if ((i & 2) != 0) {
            list = dinePlansDetails.getEntitlements();
        }
        if ((i & 4) != 0) {
            list2 = dinePlansDetails.getHistoryDetails();
        }
        return dinePlansDetails.copy(generalInfo, list, list2);
    }

    @Nullable
    public final GeneralInfo component1() {
        return getGeneralInfo();
    }

    @Nullable
    public final List<Entitlement> component2() {
        return getEntitlements();
    }

    @Nullable
    public final List<DinePlansHistoryDetails> component3() {
        return getHistoryDetails();
    }

    @NotNull
    public final DinePlansDetails copy(@Nullable GeneralInfo generalInfo, @Nullable List<? extends Entitlement> entitlements, @Nullable List<? extends DinePlansHistoryDetails> historyDetails) {
        return new DinePlansDetails(generalInfo, entitlements, historyDetails);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DinePlansDetails)) {
            return false;
        }
        DinePlansDetails dinePlansDetails = (DinePlansDetails) other;
        return Intrinsics.areEqual(getGeneralInfo(), dinePlansDetails.getGeneralInfo()) && Intrinsics.areEqual(getEntitlements(), dinePlansDetails.getEntitlements()) && Intrinsics.areEqual(getHistoryDetails(), dinePlansDetails.getHistoryDetails());
    }

    @Nullable
    public List<Entitlement> getEntitlements() {
        return this.entitlements;
    }

    @NotNull
    public List<Entitlement> getEntitlementsWithNoZeroIssuedValue() {
        List<Entitlement> entitlements = getEntitlements();
        if (entitlements == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : entitlements) {
            if (((Entitlement) obj).getIssued() != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public GeneralInfo getGeneralInfo() {
        return this.generalInfo;
    }

    @Nullable
    public List<DinePlansHistoryDetails> getHistoryDetails() {
        return this.historyDetails;
    }

    public int hashCode() {
        return ((((getGeneralInfo() == null ? 0 : getGeneralInfo().hashCode()) * 31) + (getEntitlements() == null ? 0 : getEntitlements().hashCode())) * 31) + (getHistoryDetails() != null ? getHistoryDetails().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DinePlansDetails(generalInfo=" + getGeneralInfo() + ", entitlements=" + getEntitlements() + ", historyDetails=" + getHistoryDetails() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DinePlansDetails(@Nullable GeneralInfo generalInfo, @Nullable List<? extends Entitlement> list, @Nullable List<? extends DinePlansHistoryDetails> list2) {
        this.generalInfo = generalInfo;
        this.entitlements = list;
        this.historyDetails = list2;
    }

    public /* synthetic */ DinePlansDetails(GeneralInfo generalInfo, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : generalInfo, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2);
    }
}
