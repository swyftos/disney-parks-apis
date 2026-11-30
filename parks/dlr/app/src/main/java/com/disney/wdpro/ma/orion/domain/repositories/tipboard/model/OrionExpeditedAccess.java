package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001JB\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010)J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0003J¶\u0001\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010=J\u0006\u0010>\u001a\u00020?J\u0013\u0010@\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010BHÖ\u0003J\t\u0010C\u001a\u00020?HÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001J\u0016\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020?R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010*\u001a\u0004\b+\u0010)R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006K"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "Landroid/os/Parcelable;", "productId", "", "isAvailable", "", "price", "preExistingPlan", "availableTime", "Ljava/time/LocalTime;", "enrollmentStartTime", "displayEnrollmentStartTime", "nextAvailableTime", "displayNextAvailableTime", "statusInfo", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "preexistingPlanData", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess$EAPreexistingPlanData;", "canModify", "canRedeem", "modifiableOrders", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/DomainOrder;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess$EAPreexistingPlanData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)V", "getProductId", "()Ljava/lang/String;", "()Z", "getPrice", "getPreExistingPlan", "getAvailableTime", "()Ljava/time/LocalTime;", "getEnrollmentStartTime", "getDisplayEnrollmentStartTime", "getNextAvailableTime", "getDisplayNextAvailableTime", "getStatusInfo", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;", "getPreexistingPlanData", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess$EAPreexistingPlanData;", "getCanModify", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCanRedeem", "getModifiableOrders", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;ZLjava/lang/String;ZLjava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/ProductStatusInfoDomainModel;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess$EAPreexistingPlanData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "EAPreexistingPlanData", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionExpeditedAccess implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionExpeditedAccess> CREATOR = new Creator();

    @Nullable
    private final LocalTime availableTime;

    @Nullable
    private final Boolean canModify;

    @Nullable
    private final Boolean canRedeem;

    @Nullable
    private final String displayEnrollmentStartTime;

    @Nullable
    private final String displayNextAvailableTime;

    @Nullable
    private final LocalTime enrollmentStartTime;
    private final boolean isAvailable;

    @Nullable
    private final List<DomainOrder> modifiableOrders;

    @Nullable
    private final LocalTime nextAvailableTime;
    private final boolean preExistingPlan;

    @Nullable
    private final EAPreexistingPlanData preexistingPlanData;

    @Nullable
    private final String price;

    @Nullable
    private final String productId;

    @NotNull
    private final ProductStatusInfoDomainModel statusInfo;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionExpeditedAccess> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionExpeditedAccess createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            String string2 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            LocalTime localTime = (LocalTime) parcel.readSerializable();
            LocalTime localTime2 = (LocalTime) parcel.readSerializable();
            String string3 = parcel.readString();
            LocalTime localTime3 = (LocalTime) parcel.readSerializable();
            String string4 = parcel.readString();
            ProductStatusInfoDomainModel productStatusInfoDomainModelCreateFromParcel = ProductStatusInfoDomainModel.CREATOR.createFromParcel(parcel);
            ArrayList arrayList = null;
            EAPreexistingPlanData eAPreexistingPlanDataCreateFromParcel = parcel.readInt() == 0 ? null : EAPreexistingPlanData.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0 ? z : false);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(DomainOrder.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new OrionExpeditedAccess(string, z, string2, z2, localTime, localTime2, string3, localTime3, string4, productStatusInfoDomainModelCreateFromParcel, eAPreexistingPlanDataCreateFromParcel, boolValueOf, boolValueOf2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionExpeditedAccess[] newArray(int i) {
            return new OrionExpeditedAccess[i];
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess$EAPreexistingPlanData;", "Landroid/os/Parcelable;", EADetailsManagerImpl.ENTITLEMENT_ID, "", "<init>", "(Ljava/lang/String;)V", "getEntitlementId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EAPreexistingPlanData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<EAPreexistingPlanData> CREATOR = new Creator();

        @NotNull
        private final String entitlementId;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<EAPreexistingPlanData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EAPreexistingPlanData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EAPreexistingPlanData(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EAPreexistingPlanData[] newArray(int i) {
                return new EAPreexistingPlanData[i];
            }
        }

        public EAPreexistingPlanData(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ENTITLEMENT_ID);
            this.entitlementId = str;
        }

        public static /* synthetic */ EAPreexistingPlanData copy$default(EAPreexistingPlanData eAPreexistingPlanData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = eAPreexistingPlanData.entitlementId;
            }
            return eAPreexistingPlanData.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        @NotNull
        public final EAPreexistingPlanData copy(@NotNull String entitlementId) {
            Intrinsics.checkNotNullParameter(entitlementId, EADetailsManagerImpl.ENTITLEMENT_ID);
            return new EAPreexistingPlanData(entitlementId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EAPreexistingPlanData) && Intrinsics.areEqual(this.entitlementId, ((EAPreexistingPlanData) other).entitlementId);
        }

        @NotNull
        public final String getEntitlementId() {
            return this.entitlementId;
        }

        public int hashCode() {
            return this.entitlementId.hashCode();
        }

        @NotNull
        public String toString() {
            return "EAPreexistingPlanData(entitlementId=" + this.entitlementId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.entitlementId);
        }
    }

    public OrionExpeditedAccess(@Nullable String str, boolean z, @Nullable String str2, boolean z2, @Nullable LocalTime localTime, @Nullable LocalTime localTime2, @Nullable String str3, @Nullable LocalTime localTime3, @Nullable String str4, @NotNull ProductStatusInfoDomainModel productStatusInfoDomainModel, @Nullable EAPreexistingPlanData eAPreexistingPlanData, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable List<DomainOrder> list) {
        Intrinsics.checkNotNullParameter(productStatusInfoDomainModel, "statusInfo");
        this.productId = str;
        this.isAvailable = z;
        this.price = str2;
        this.preExistingPlan = z2;
        this.availableTime = localTime;
        this.enrollmentStartTime = localTime2;
        this.displayEnrollmentStartTime = str3;
        this.nextAvailableTime = localTime3;
        this.displayNextAvailableTime = str4;
        this.statusInfo = productStatusInfoDomainModel;
        this.preexistingPlanData = eAPreexistingPlanData;
        this.canModify = bool;
        this.canRedeem = bool2;
        this.modifiableOrders = list;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final EAPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getCanRedeem() {
        return this.canRedeem;
    }

    @Nullable
    public final List<DomainOrder> component14() {
        return this.modifiableOrders;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @NotNull
    public final OrionExpeditedAccess copy(@Nullable String productId, boolean isAvailable, @Nullable String price, boolean preExistingPlan, @Nullable LocalTime availableTime, @Nullable LocalTime enrollmentStartTime, @Nullable String displayEnrollmentStartTime, @Nullable LocalTime nextAvailableTime, @Nullable String displayNextAvailableTime, @NotNull ProductStatusInfoDomainModel statusInfo, @Nullable EAPreexistingPlanData preexistingPlanData, @Nullable Boolean canModify, @Nullable Boolean canRedeem, @Nullable List<DomainOrder> modifiableOrders) {
        Intrinsics.checkNotNullParameter(statusInfo, "statusInfo");
        return new OrionExpeditedAccess(productId, isAvailable, price, preExistingPlan, availableTime, enrollmentStartTime, displayEnrollmentStartTime, nextAvailableTime, displayNextAvailableTime, statusInfo, preexistingPlanData, canModify, canRedeem, modifiableOrders);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionExpeditedAccess)) {
            return false;
        }
        OrionExpeditedAccess orionExpeditedAccess = (OrionExpeditedAccess) other;
        return Intrinsics.areEqual(this.productId, orionExpeditedAccess.productId) && this.isAvailable == orionExpeditedAccess.isAvailable && Intrinsics.areEqual(this.price, orionExpeditedAccess.price) && this.preExistingPlan == orionExpeditedAccess.preExistingPlan && Intrinsics.areEqual(this.availableTime, orionExpeditedAccess.availableTime) && Intrinsics.areEqual(this.enrollmentStartTime, orionExpeditedAccess.enrollmentStartTime) && Intrinsics.areEqual(this.displayEnrollmentStartTime, orionExpeditedAccess.displayEnrollmentStartTime) && Intrinsics.areEqual(this.nextAvailableTime, orionExpeditedAccess.nextAvailableTime) && Intrinsics.areEqual(this.displayNextAvailableTime, orionExpeditedAccess.displayNextAvailableTime) && Intrinsics.areEqual(this.statusInfo, orionExpeditedAccess.statusInfo) && Intrinsics.areEqual(this.preexistingPlanData, orionExpeditedAccess.preexistingPlanData) && Intrinsics.areEqual(this.canModify, orionExpeditedAccess.canModify) && Intrinsics.areEqual(this.canRedeem, orionExpeditedAccess.canRedeem) && Intrinsics.areEqual(this.modifiableOrders, orionExpeditedAccess.modifiableOrders);
    }

    @Nullable
    public final LocalTime getAvailableTime() {
        return this.availableTime;
    }

    @Nullable
    public final Boolean getCanModify() {
        return this.canModify;
    }

    @Nullable
    public final Boolean getCanRedeem() {
        return this.canRedeem;
    }

    @Nullable
    public final String getDisplayEnrollmentStartTime() {
        return this.displayEnrollmentStartTime;
    }

    @Nullable
    public final String getDisplayNextAvailableTime() {
        return this.displayNextAvailableTime;
    }

    @Nullable
    public final LocalTime getEnrollmentStartTime() {
        return this.enrollmentStartTime;
    }

    @Nullable
    public final List<DomainOrder> getModifiableOrders() {
        return this.modifiableOrders;
    }

    @Nullable
    public final LocalTime getNextAvailableTime() {
        return this.nextAvailableTime;
    }

    public final boolean getPreExistingPlan() {
        return this.preExistingPlan;
    }

    @Nullable
    public final EAPreexistingPlanData getPreexistingPlanData() {
        return this.preexistingPlanData;
    }

    @Nullable
    public final String getPrice() {
        return this.price;
    }

    @Nullable
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final ProductStatusInfoDomainModel getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isAvailable)) * 31;
        String str2 = this.price;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.preExistingPlan)) * 31;
        LocalTime localTime = this.availableTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        LocalTime localTime2 = this.enrollmentStartTime;
        int iHashCode4 = (iHashCode3 + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        String str3 = this.displayEnrollmentStartTime;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LocalTime localTime3 = this.nextAvailableTime;
        int iHashCode6 = (iHashCode5 + (localTime3 == null ? 0 : localTime3.hashCode())) * 31;
        String str4 = this.displayNextAvailableTime;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.statusInfo.hashCode()) * 31;
        EAPreexistingPlanData eAPreexistingPlanData = this.preexistingPlanData;
        int iHashCode8 = (iHashCode7 + (eAPreexistingPlanData == null ? 0 : eAPreexistingPlanData.hashCode())) * 31;
        Boolean bool = this.canModify;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canRedeem;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<DomainOrder> list = this.modifiableOrders;
        return iHashCode10 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    @NotNull
    public String toString() {
        return "OrionExpeditedAccess(productId=" + this.productId + ", isAvailable=" + this.isAvailable + ", price=" + this.price + ", preExistingPlan=" + this.preExistingPlan + ", availableTime=" + this.availableTime + ", enrollmentStartTime=" + this.enrollmentStartTime + ", displayEnrollmentStartTime=" + this.displayEnrollmentStartTime + ", nextAvailableTime=" + this.nextAvailableTime + ", displayNextAvailableTime=" + this.displayNextAvailableTime + ", statusInfo=" + this.statusInfo + ", preexistingPlanData=" + this.preexistingPlanData + ", canModify=" + this.canModify + ", canRedeem=" + this.canRedeem + ", modifiableOrders=" + this.modifiableOrders + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeString(this.price);
        dest.writeInt(this.preExistingPlan ? 1 : 0);
        dest.writeSerializable(this.availableTime);
        dest.writeSerializable(this.enrollmentStartTime);
        dest.writeString(this.displayEnrollmentStartTime);
        dest.writeSerializable(this.nextAvailableTime);
        dest.writeString(this.displayNextAvailableTime);
        this.statusInfo.writeToParcel(dest, flags);
        EAPreexistingPlanData eAPreexistingPlanData = this.preexistingPlanData;
        if (eAPreexistingPlanData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            eAPreexistingPlanData.writeToParcel(dest, flags);
        }
        Boolean bool = this.canModify;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.canRedeem;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        List<DomainOrder> list = this.modifiableOrders;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<DomainOrder> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
