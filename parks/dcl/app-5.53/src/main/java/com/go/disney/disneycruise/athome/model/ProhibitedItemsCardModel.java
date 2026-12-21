package com.go.disney.disneycruise.athome.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ProhibitedItemsCardModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/model/ProhibitedItemsCardModel;", "", "isProhibitedItemsAcknowledged", "", "isNextStepsScreen", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ProhibitedItemsCardModel {
    public static final int $stable = 0;
    private final boolean isNextStepsScreen;
    private final boolean isProhibitedItemsAcknowledged;

    /* JADX WARN: Illegal instructions before constructor call */
    public ProhibitedItemsCardModel() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public static /* synthetic */ ProhibitedItemsCardModel copy$default(ProhibitedItemsCardModel prohibitedItemsCardModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = prohibitedItemsCardModel.isProhibitedItemsAcknowledged;
        }
        if ((i & 2) != 0) {
            z2 = prohibitedItemsCardModel.isNextStepsScreen;
        }
        return prohibitedItemsCardModel.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsProhibitedItemsAcknowledged() {
        return this.isProhibitedItemsAcknowledged;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNextStepsScreen() {
        return this.isNextStepsScreen;
    }

    public final ProhibitedItemsCardModel copy(boolean isProhibitedItemsAcknowledged, boolean isNextStepsScreen) {
        return new ProhibitedItemsCardModel(isProhibitedItemsAcknowledged, isNextStepsScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProhibitedItemsCardModel)) {
            return false;
        }
        ProhibitedItemsCardModel prohibitedItemsCardModel = (ProhibitedItemsCardModel) other;
        return this.isProhibitedItemsAcknowledged == prohibitedItemsCardModel.isProhibitedItemsAcknowledged && this.isNextStepsScreen == prohibitedItemsCardModel.isNextStepsScreen;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isProhibitedItemsAcknowledged) * 31) + Boolean.hashCode(this.isNextStepsScreen);
    }

    public String toString() {
        return "ProhibitedItemsCardModel(isProhibitedItemsAcknowledged=" + this.isProhibitedItemsAcknowledged + ", isNextStepsScreen=" + this.isNextStepsScreen + ")";
    }

    public ProhibitedItemsCardModel(boolean z, boolean z2) {
        this.isProhibitedItemsAcknowledged = z;
        this.isNextStepsScreen = z2;
    }

    public /* synthetic */ ProhibitedItemsCardModel(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public final boolean isProhibitedItemsAcknowledged() {
        return this.isProhibitedItemsAcknowledged;
    }

    public final boolean isNextStepsScreen() {
        return this.isNextStepsScreen;
    }
}
