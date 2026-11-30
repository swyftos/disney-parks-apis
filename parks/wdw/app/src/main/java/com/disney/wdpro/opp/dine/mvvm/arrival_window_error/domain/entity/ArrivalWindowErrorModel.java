package com.disney.wdpro.opp.dine.mvvm.arrival_window_error.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import gp.x;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011B?\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0012BG\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0013B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010!J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001fJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b+\u0010!Jr\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b.\u0010!J\u0010\u0010/\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b/\u0010\u0017J\u001a\u00102\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010'R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b>\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b?\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b@\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\bA\u0010!¨\u0006B"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "Landroid/os/Parcelable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "freezeArrivalWindowErrorMode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "parentClassName", "Lgp/x;", "finderItem", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "expiredOffer", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "recommendedOffer", "requestId", "nowBrickSelected", "handleNavigation", "completionDeepLink", "<init>", "(ZLjava/lang/String;Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Ljava/lang/String;ZZLjava/lang/String;)V", "(Ljava/lang/String;Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Ljava/lang/String;Z)V", "(ZLjava/lang/String;Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Ljava/lang/String;Z)V", "(ZLjava/lang/String;Lgp/x;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()Lgp/x;", "component4", "()Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "component5", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/String;Lgp/x;Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Ljava/lang/String;ZZLjava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/ArrivalWindowErrorModel;", "toString", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getFreezeArrivalWindowErrorMode", "Ljava/lang/String;", "getParentClassName", "Lgp/x;", "getFinderItem", "Lcom/disney/wdpro/opp/dine/mvvm/arrival_window_error/domain/entity/Offer;", "getExpiredOffer", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "getRecommendedOffer", "getRequestId", "getNowBrickSelected", "getHandleNavigation", "getCompletionDeepLink", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ArrivalWindowErrorModel implements Parcelable {

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private final Offer expiredOffer;

    @Nullable
    private final x finderItem;
    private final boolean freezeArrivalWindowErrorMode;
    private final boolean handleNavigation;
    private final boolean nowBrickSelected;

    @NotNull
    private final String parentClassName;

    @Nullable
    private final ArrivalWindowOffer recommendedOffer;

    @NotNull
    private final String requestId;

    @NotNull
    public static final Parcelable.Creator<ArrivalWindowErrorModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ArrivalWindowErrorModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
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
            ArrivalWindowOffer serializable2 = parcel.readSerializable();
            boolean z3 = z;
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = z2;
            }
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new ArrivalWindowErrorModel(z2, string, serializable, offerCreateFromParcel, serializable2, string2, z3, z3, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ArrivalWindowErrorModel[] newArray(int i) {
            return new ArrivalWindowErrorModel[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(@NotNull String str, @Nullable x xVar, @Nullable String str2) {
        this(false, str, xVar, null, null, null, false, false, str2, 249, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
    }

    public static /* synthetic */ ArrivalWindowErrorModel copy$default(ArrivalWindowErrorModel arrivalWindowErrorModel, boolean z, String str, x xVar, Offer offer, ArrivalWindowOffer arrivalWindowOffer, String str2, boolean z2, boolean z3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = arrivalWindowErrorModel.freezeArrivalWindowErrorMode;
        }
        if ((i & 2) != 0) {
            str = arrivalWindowErrorModel.parentClassName;
        }
        if ((i & 4) != 0) {
            xVar = arrivalWindowErrorModel.finderItem;
        }
        if ((i & 8) != 0) {
            offer = arrivalWindowErrorModel.expiredOffer;
        }
        if ((i & 16) != 0) {
            arrivalWindowOffer = arrivalWindowErrorModel.recommendedOffer;
        }
        if ((i & 32) != 0) {
            str2 = arrivalWindowErrorModel.requestId;
        }
        if ((i & 64) != 0) {
            z2 = arrivalWindowErrorModel.nowBrickSelected;
        }
        if ((i & 128) != 0) {
            z3 = arrivalWindowErrorModel.handleNavigation;
        }
        if ((i & 256) != 0) {
            str3 = arrivalWindowErrorModel.completionDeepLink;
        }
        boolean z4 = z3;
        String str4 = str3;
        String str5 = str2;
        boolean z5 = z2;
        ArrivalWindowOffer arrivalWindowOffer2 = arrivalWindowOffer;
        x xVar2 = xVar;
        return arrivalWindowErrorModel.copy(z, str, xVar2, offer, arrivalWindowOffer2, str5, z5, z4, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFreezeArrivalWindowErrorMode() {
        return this.freezeArrivalWindowErrorMode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentClassName() {
        return this.parentClassName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Offer getExpiredOffer() {
        return this.expiredOffer;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ArrivalWindowOffer getRecommendedOffer() {
        return this.recommendedOffer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNowBrickSelected() {
        return this.nowBrickSelected;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHandleNavigation() {
        return this.handleNavigation;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final ArrivalWindowErrorModel copy(boolean freezeArrivalWindowErrorMode, @NotNull String parentClassName, @Nullable x finderItem, @Nullable Offer expiredOffer, @Nullable ArrivalWindowOffer recommendedOffer, @NotNull String requestId, boolean nowBrickSelected, boolean handleNavigation, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(parentClassName, "parentClassName");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new ArrivalWindowErrorModel(freezeArrivalWindowErrorMode, parentClassName, finderItem, expiredOffer, recommendedOffer, requestId, nowBrickSelected, handleNavigation, completionDeepLink);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ArrivalWindowErrorModel)) {
            return false;
        }
        ArrivalWindowErrorModel arrivalWindowErrorModel = (ArrivalWindowErrorModel) other;
        return this.freezeArrivalWindowErrorMode == arrivalWindowErrorModel.freezeArrivalWindowErrorMode && Intrinsics.areEqual(this.parentClassName, arrivalWindowErrorModel.parentClassName) && Intrinsics.areEqual(this.finderItem, arrivalWindowErrorModel.finderItem) && Intrinsics.areEqual(this.expiredOffer, arrivalWindowErrorModel.expiredOffer) && Intrinsics.areEqual(this.recommendedOffer, arrivalWindowErrorModel.recommendedOffer) && Intrinsics.areEqual(this.requestId, arrivalWindowErrorModel.requestId) && this.nowBrickSelected == arrivalWindowErrorModel.nowBrickSelected && this.handleNavigation == arrivalWindowErrorModel.handleNavigation && Intrinsics.areEqual(this.completionDeepLink, arrivalWindowErrorModel.completionDeepLink);
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final Offer getExpiredOffer() {
        return this.expiredOffer;
    }

    @Nullable
    public final x getFinderItem() {
        return this.finderItem;
    }

    public final boolean getFreezeArrivalWindowErrorMode() {
        return this.freezeArrivalWindowErrorMode;
    }

    public final boolean getHandleNavigation() {
        return this.handleNavigation;
    }

    public final boolean getNowBrickSelected() {
        return this.nowBrickSelected;
    }

    @NotNull
    public final String getParentClassName() {
        return this.parentClassName;
    }

    @Nullable
    public final ArrivalWindowOffer getRecommendedOffer() {
        return this.recommendedOffer;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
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

    @NotNull
    public String toString() {
        return "ArrivalWindowErrorModel(freezeArrivalWindowErrorMode=" + this.freezeArrivalWindowErrorMode + ", parentClassName=" + this.parentClassName + ", finderItem=" + this.finderItem + ", expiredOffer=" + this.expiredOffer + ", recommendedOffer=" + this.recommendedOffer + ", requestId=" + this.requestId + ", nowBrickSelected=" + this.nowBrickSelected + ", handleNavigation=" + this.handleNavigation + ", completionDeepLink=" + this.completionDeepLink + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @Nullable String str2) {
        this(z, str, xVar, offer, arrivalWindowOffer, null, false, false, str2, 224, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String str2, @Nullable String str3) {
        this(z, str, xVar, offer, arrivalWindowOffer, str2, false, false, str3, 192, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
        Intrinsics.checkNotNullParameter(str2, "requestId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String str2, boolean z2, @Nullable String str3) {
        this(z, str, xVar, offer, arrivalWindowOffer, str2, z2, false, str3, 128, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
        Intrinsics.checkNotNullParameter(str2, "requestId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable String str2) {
        this(z, str, xVar, offer, null, null, false, false, str2, 240, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable String str2) {
        this(z, str, xVar, null, null, null, false, false, str2, 248, null);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
    }

    @JvmOverloads
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String str2, boolean z2, boolean z3, @Nullable String str3) {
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

    public /* synthetic */ ArrivalWindowErrorModel(boolean z, String str, x xVar, Offer offer, ArrivalWindowOffer arrivalWindowOffer, String str2, boolean z2, boolean z3, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, str, xVar, (i & 8) != 0 ? null : offer, (i & 16) != 0 ? null : arrivalWindowOffer, (i & 32) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? true : z3, str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArrivalWindowErrorModel(@NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String str2, boolean z) {
        this(false, str, xVar, offer, arrivalWindowOffer, str2, z, true, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
        Intrinsics.checkNotNullParameter(str2, "requestId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar, @Nullable Offer offer, @Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String str2, boolean z2) {
        this(z, str, xVar, offer, arrivalWindowOffer, str2, z2, true, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
        Intrinsics.checkNotNullParameter(str2, "requestId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArrivalWindowErrorModel(boolean z, @NotNull String str, @Nullable x xVar) {
        this(z, str, xVar, null, null, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, false, true, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(str, "parentClassName");
    }
}
