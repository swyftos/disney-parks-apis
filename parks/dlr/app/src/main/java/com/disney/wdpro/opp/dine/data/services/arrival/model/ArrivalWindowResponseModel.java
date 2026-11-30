package com.disney.wdpro.opp.dine.data.services.arrival.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowBaseModel;", "facilities", "", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowFacility;", "<init>", "(Ljava/util/List;)V", "getFacilities", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowResponseModel extends ArrivalWindowBaseModel {
    private static final long serialVersionUID = 1;

    @Nullable
    private final List<ArrivalWindowFacility> facilities;
    public static final int $stable = 8;

    public ArrivalWindowResponseModel(@Nullable List<ArrivalWindowFacility> list) {
        this.facilities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrivalWindowResponseModel copy$default(ArrivalWindowResponseModel arrivalWindowResponseModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = arrivalWindowResponseModel.facilities;
        }
        return arrivalWindowResponseModel.copy(list);
    }

    @Nullable
    public final List<ArrivalWindowFacility> component1() {
        return this.facilities;
    }

    @NotNull
    public final ArrivalWindowResponseModel copy(@Nullable List<ArrivalWindowFacility> facilities) {
        return new ArrivalWindowResponseModel(facilities);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ArrivalWindowResponseModel) && Intrinsics.areEqual(this.facilities, ((ArrivalWindowResponseModel) other).facilities);
    }

    @Nullable
    public final List<ArrivalWindowFacility> getFacilities() {
        return this.facilities;
    }

    public int hashCode() {
        List<ArrivalWindowFacility> list = this.facilities;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ArrivalWindowResponseModel(facilities=" + this.facilities + ")";
    }
}
