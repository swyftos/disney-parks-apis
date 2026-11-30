package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import au.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import cy.ArrivalWindowOffer;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u001a\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b0\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b1\u0010$R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b2\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b3\u0010\u001c¨\u00064"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "Landroid/os/Parcelable;", "", "freezeArrivalWindowErrorMode", "", "parentClassName", "Lau/x;", "finderItem", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "expiredOffer", "Lcy/b;", "recommendedOffer", "requestId", "nowBrickSelected", "handleNavigation", "completionDeepLink", "<init>", "(ZLjava/lang/String;Lau/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;Lcy/b;Ljava/lang/String;ZZLjava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getFreezeArrivalWindowErrorMode", "()Z", "Ljava/lang/String;", "getParentClassName", "Lau/x;", "getFinderItem", "()Lau/x;", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "getExpiredOffer", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "Lcy/b;", "getRecommendedOffer", "()Lcy/b;", "getRequestId", "getNowBrickSelected", "getHandleNavigation", "getCompletionDeepLink", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowErrorModel implements Parcelable {
    private final String completionDeepLink;
    private final Offer expiredOffer;
    private final x finderItem;
    private final boolean freezeArrivalWindowErrorMode;
    private final boolean handleNavigation;
    private final boolean nowBrickSelected;
    private final String parentClassName;
    private final ArrivalWindowOffer recommendedOffer;
    private final String requestId;
    public static final Parcelable.Creator<ArrivalWindowErrorModel> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ArrivalWindowErrorModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrivalWindowErrorModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            String string = parcel.readString();
            x serializable = parcel.readSerializable();
            Offer offerCreateFromParcel = parcel.readInt() == 0 ? null : Offer.CREATOR.createFromParcel(parcel);
            ArrivalWindowOffer arrivalWindowOffer = (ArrivalWindowOffer) parcel.readSerializable();
            boolean z3 = z;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new ArrivalWindowErrorModel(z2, string, serializable, offerCreateFromParcel, arrivalWindowOffer, string2, z3, z3, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ArrivalWindowErrorModel[] newArray(int i) {
            return new ArrivalWindowErrorModel[i];
        }
    }

    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, String str, x xVar, Offer offer, ArrivalWindowOffer arrivalWindowOffer, String str2, boolean z2, boolean z3, String str3) {
        Intrinsics.checkNotNullParameter(str, "parentClassName");
        Intrinsics.checkNotNullParameter(str2, "requestId");
        this.freezeArrivalWindowErrorMode = z;
        this.parentClassName = str;
        this.finderItem = xVar;
        this.expiredOffer = offer;
        this.recommendedOffer = arrivalWindowOffer;
        this.requestId = str2;
        this.nowBrickSelected = z2;
        this.handleNavigation = z3;
        this.completionDeepLink = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowErrorModel)) {
            return false;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel = (ArrivalWindowErrorModel) other;
        return this.freezeArrivalWindowErrorMode == arrivalWindowErrorModel.freezeArrivalWindowErrorMode && Intrinsics.areEqual(this.parentClassName, arrivalWindowErrorModel.parentClassName) && Intrinsics.areEqual(this.finderItem, arrivalWindowErrorModel.finderItem) && Intrinsics.areEqual(this.expiredOffer, arrivalWindowErrorModel.expiredOffer) && Intrinsics.areEqual(this.recommendedOffer, arrivalWindowErrorModel.recommendedOffer) && Intrinsics.areEqual(this.requestId, arrivalWindowErrorModel.requestId) && this.nowBrickSelected == arrivalWindowErrorModel.nowBrickSelected && this.handleNavigation == arrivalWindowErrorModel.handleNavigation && Intrinsics.areEqual(this.completionDeepLink, arrivalWindowErrorModel.completionDeepLink);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.freezeArrivalWindowErrorMode) * 31) + this.parentClassName.hashCode()) * 31;
        x xVar = this.finderItem;
        int iHashCode2 = (iHashCode + (xVar == null ? 0 : xVar.hashCode())) * 31;
        Offer offer = this.expiredOffer;
        int iHashCode3 = (iHashCode2 + (offer == null ? 0 : offer.hashCode())) * 31;
        ArrivalWindowOffer arrivalWindowOffer = this.recommendedOffer;
        int iHashCode4 = (((((((iHashCode3 + (arrivalWindowOffer == null ? 0 : arrivalWindowOffer.hashCode())) * 31) + this.requestId.hashCode()) * 31) + Boolean.hashCode(this.nowBrickSelected)) * 31) + Boolean.hashCode(this.handleNavigation)) * 31;
        String str = this.completionDeepLink;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ArrivalWindowErrorModel(freezeArrivalWindowErrorMode=" + this.freezeArrivalWindowErrorMode + ", parentClassName=" + this.parentClassName + ", finderItem=" + this.finderItem + ", expiredOffer=" + this.expiredOffer + ", recommendedOffer=" + this.recommendedOffer + ", requestId=" + this.requestId + ", nowBrickSelected=" + this.nowBrickSelected + ", handleNavigation=" + this.handleNavigation + ", completionDeepLink=" + this.completionDeepLink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.freezeArrivalWindowErrorMode ? 1 : 0);
        dest.writeString(this.parentClassName);
        dest.writeSerializable(this.finderItem);
        Offer offer = this.expiredOffer;
        if (offer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offer.writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.recommendedOffer);
        dest.writeString(this.requestId);
        dest.writeInt(this.nowBrickSelected ? 1 : 0);
        dest.writeInt(this.handleNavigation ? 1 : 0);
        dest.writeString(this.completionDeepLink);
    }
}
