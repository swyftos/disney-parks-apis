package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowBaseModel;", "requestId", "", OrionCommonAnalyticsConstants.KEY_STATUS, "unfreezeArrivalWindow", "", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "freezeArrivalWindow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;)V", "getRequestId", "()Ljava/lang/String;", "getStatus", "getUnfreezeArrivalWindow", "()Ljava/util/List;", "getFreezeArrivalWindow", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ThawArrivalWindowResponseModel extends ArrivalWindowBaseModel {
    private static final long serialVersionUID = 1;

    @Nullable
    private final ArrivalWindowOffer freezeArrivalWindow;

    @Nullable
    private final String requestId;

    @Nullable
    private final String status;

    @Nullable
    private final List<ArrivalWindowOffer> unfreezeArrivalWindow;
    public static final int $stable = 8;

    public ThawArrivalWindowResponseModel(@Nullable String str, @Nullable String str2, @Nullable List<ArrivalWindowOffer> list, @Nullable ArrivalWindowOffer arrivalWindowOffer) {
        this.requestId = str;
        this.status = str2;
        this.unfreezeArrivalWindow = list;
        this.freezeArrivalWindow = arrivalWindowOffer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ThawArrivalWindowResponseModel copy$default(ThawArrivalWindowResponseModel thawArrivalWindowResponseModel, String str, String str2, List list, ArrivalWindowOffer arrivalWindowOffer, int i, Object obj) {
        if ((i & 1) != 0) {
            str = thawArrivalWindowResponseModel.requestId;
        }
        if ((i & 2) != 0) {
            str2 = thawArrivalWindowResponseModel.status;
        }
        if ((i & 4) != 0) {
            list = thawArrivalWindowResponseModel.unfreezeArrivalWindow;
        }
        if ((i & 8) != 0) {
            arrivalWindowOffer = thawArrivalWindowResponseModel.freezeArrivalWindow;
        }
        return thawArrivalWindowResponseModel.copy(str, str2, list, arrivalWindowOffer);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final List<ArrivalWindowOffer> component3() {
        return this.unfreezeArrivalWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ArrivalWindowOffer getFreezeArrivalWindow() {
        return this.freezeArrivalWindow;
    }

    @NotNull
    public final ThawArrivalWindowResponseModel copy(@Nullable String requestId, @Nullable String status, @Nullable List<ArrivalWindowOffer> unfreezeArrivalWindow, @Nullable ArrivalWindowOffer freezeArrivalWindow) {
        return new ThawArrivalWindowResponseModel(requestId, status, unfreezeArrivalWindow, freezeArrivalWindow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThawArrivalWindowResponseModel)) {
            return false;
        }
        ThawArrivalWindowResponseModel thawArrivalWindowResponseModel = (ThawArrivalWindowResponseModel) other;
        return Intrinsics.areEqual(this.requestId, thawArrivalWindowResponseModel.requestId) && Intrinsics.areEqual(this.status, thawArrivalWindowResponseModel.status) && Intrinsics.areEqual(this.unfreezeArrivalWindow, thawArrivalWindowResponseModel.unfreezeArrivalWindow) && Intrinsics.areEqual(this.freezeArrivalWindow, thawArrivalWindowResponseModel.freezeArrivalWindow);
    }

    @Nullable
    public final ArrivalWindowOffer getFreezeArrivalWindow() {
        return this.freezeArrivalWindow;
    }

    @Nullable
    public final String getRequestId() {
        return this.requestId;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final List<ArrivalWindowOffer> getUnfreezeArrivalWindow() {
        return this.unfreezeArrivalWindow;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ArrivalWindowOffer> list = this.unfreezeArrivalWindow;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ArrivalWindowOffer arrivalWindowOffer = this.freezeArrivalWindow;
        return iHashCode3 + (arrivalWindowOffer != null ? arrivalWindowOffer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ThawArrivalWindowResponseModel(requestId=" + this.requestId + ", status=" + this.status + ", unfreezeArrivalWindow=" + this.unfreezeArrivalWindow + ", freezeArrivalWindow=" + this.freezeArrivalWindow + ")";
    }
}
