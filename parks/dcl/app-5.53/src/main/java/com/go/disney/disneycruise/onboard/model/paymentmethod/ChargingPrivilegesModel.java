package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChargingPrivilegesModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/ChargingPrivilegesModel;", "", "coveredPeople", "", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/CoveredPeopleModel;", "titleLink", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/TitleLinkModel;", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/onboard/model/paymentmethod/TitleLinkModel;)V", "getCoveredPeople", "()Ljava/util/List;", "getTitleLink", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/TitleLinkModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ChargingPrivilegesModel {
    private final List<CoveredPeopleModel> coveredPeople;
    private final TitleLinkModel titleLink;

    /* JADX WARN: Multi-variable type inference failed */
    public ChargingPrivilegesModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChargingPrivilegesModel copy$default(ChargingPrivilegesModel chargingPrivilegesModel, List list, TitleLinkModel titleLinkModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chargingPrivilegesModel.coveredPeople;
        }
        if ((i & 2) != 0) {
            titleLinkModel = chargingPrivilegesModel.titleLink;
        }
        return chargingPrivilegesModel.copy(list, titleLinkModel);
    }

    public final List<CoveredPeopleModel> component1() {
        return this.coveredPeople;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TitleLinkModel getTitleLink() {
        return this.titleLink;
    }

    public final ChargingPrivilegesModel copy(List<CoveredPeopleModel> coveredPeople, TitleLinkModel titleLink) {
        return new ChargingPrivilegesModel(coveredPeople, titleLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargingPrivilegesModel)) {
            return false;
        }
        ChargingPrivilegesModel chargingPrivilegesModel = (ChargingPrivilegesModel) other;
        return Intrinsics.areEqual(this.coveredPeople, chargingPrivilegesModel.coveredPeople) && Intrinsics.areEqual(this.titleLink, chargingPrivilegesModel.titleLink);
    }

    public int hashCode() {
        List<CoveredPeopleModel> list = this.coveredPeople;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        TitleLinkModel titleLinkModel = this.titleLink;
        return iHashCode + (titleLinkModel != null ? titleLinkModel.hashCode() : 0);
    }

    public String toString() {
        return "ChargingPrivilegesModel(coveredPeople=" + this.coveredPeople + ", titleLink=" + this.titleLink + ")";
    }

    public ChargingPrivilegesModel(List<CoveredPeopleModel> list, TitleLinkModel titleLinkModel) {
        this.coveredPeople = list;
        this.titleLink = titleLinkModel;
    }

    public /* synthetic */ ChargingPrivilegesModel(List list, TitleLinkModel titleLinkModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : titleLinkModel);
    }

    public final List<CoveredPeopleModel> getCoveredPeople() {
        return this.coveredPeople;
    }

    public final TitleLinkModel getTitleLink() {
        return this.titleLink;
    }
}
