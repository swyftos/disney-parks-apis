package com.disney.wdpro.dine.mvvm.modify.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.modify.addon.ModifyFlowAddOnsModel;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningReservationDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0002=<BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010\"JR\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b&\u0010\"J\u0010\u0010'\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010 \"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b8\u0010\"\"\u0004\b9\u0010:R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b;\u0010\"¨\u0006>"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "Lro/x;", "finderItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", CBDineDetailConstants.DINING_RESERVATION_DETAILS, "Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "addOnsModel", "", "diningAsset", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "<init>", "(Lro/x;Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lro/x;", "component2", "()Lcom/disney/wdpro/service/model/dining/DiningItem;", "component3", "()Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", "component4", "()Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "component5", "()Ljava/lang/String;", "component6", "copy", "(Lro/x;Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lro/x;", "getFinderItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningItem", "Lcom/disney/wdpro/service/model/dining/DiningReservationDetails;", "getDiningReservationDetails", "Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;", "getAddOnsModel", "setAddOnsModel", "(Lcom/disney/wdpro/dine/mvvm/modify/addon/ModifyFlowAddOnsModel;)V", "Ljava/lang/String;", "getDiningAsset", "setDiningAsset", "(Ljava/lang/String;)V", "getCompletionDeepLink", "CREATOR", "ModifySessionProvider", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModifySession implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private ModifyFlowAddOnsModel addOnsModel;

    @Nullable
    private final String completionDeepLink;

    @Nullable
    private String diningAsset;

    @NotNull
    private final DiningItem diningItem;

    @NotNull
    private final DiningReservationDetails diningReservationDetails;

    @NotNull
    private final x finderItem;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.modify.model.ModifySession$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ModifySession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ModifySession createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModifySession(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ModifySession[] newArray(int size) {
            return new ModifySession[size];
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession$ModifySessionProvider;", "", "getModifySession", "Lcom/disney/wdpro/dine/mvvm/modify/model/ModifySession;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ModifySessionProvider {
        @NotNull
        ModifySession getModifySession();
    }

    public ModifySession(@NotNull x xVar, @NotNull DiningItem diningItem, @NotNull DiningReservationDetails diningReservationDetails, @Nullable ModifyFlowAddOnsModel modifyFlowAddOnsModel, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(xVar, "finderItem");
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(diningReservationDetails, CBDineDetailConstants.DINING_RESERVATION_DETAILS);
        this.finderItem = xVar;
        this.diningItem = diningItem;
        this.diningReservationDetails = diningReservationDetails;
        this.addOnsModel = modifyFlowAddOnsModel;
        this.diningAsset = str;
        this.completionDeepLink = str2;
    }

    public static /* synthetic */ ModifySession copy$default(ModifySession modifySession, x xVar, DiningItem diningItem, DiningReservationDetails diningReservationDetails, ModifyFlowAddOnsModel modifyFlowAddOnsModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            xVar = modifySession.finderItem;
        }
        if ((i & 2) != 0) {
            diningItem = modifySession.diningItem;
        }
        if ((i & 4) != 0) {
            diningReservationDetails = modifySession.diningReservationDetails;
        }
        if ((i & 8) != 0) {
            modifyFlowAddOnsModel = modifySession.addOnsModel;
        }
        if ((i & 16) != 0) {
            str = modifySession.diningAsset;
        }
        if ((i & 32) != 0) {
            str2 = modifySession.completionDeepLink;
        }
        String str3 = str;
        String str4 = str2;
        return modifySession.copy(xVar, diningItem, diningReservationDetails, modifyFlowAddOnsModel, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final x getFinderItem() {
        return this.finderItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DiningItem getDiningItem() {
        return this.diningItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DiningReservationDetails getDiningReservationDetails() {
        return this.diningReservationDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ModifyFlowAddOnsModel getAddOnsModel() {
        return this.addOnsModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDiningAsset() {
        return this.diningAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @NotNull
    public final ModifySession copy(@NotNull x finderItem, @NotNull DiningItem diningItem, @NotNull DiningReservationDetails diningReservationDetails, @Nullable ModifyFlowAddOnsModel addOnsModel, @Nullable String diningAsset, @Nullable String completionDeepLink) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        Intrinsics.checkNotNullParameter(diningReservationDetails, CBDineDetailConstants.DINING_RESERVATION_DETAILS);
        return new ModifySession(finderItem, diningItem, diningReservationDetails, addOnsModel, diningAsset, completionDeepLink);
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifySession)) {
            return false;
        }
        ModifySession modifySession = (ModifySession) other;
        return Intrinsics.areEqual(this.finderItem, modifySession.finderItem) && Intrinsics.areEqual(this.diningItem, modifySession.diningItem) && Intrinsics.areEqual(this.diningReservationDetails, modifySession.diningReservationDetails) && Intrinsics.areEqual(this.addOnsModel, modifySession.addOnsModel) && Intrinsics.areEqual(this.diningAsset, modifySession.diningAsset) && Intrinsics.areEqual(this.completionDeepLink, modifySession.completionDeepLink);
    }

    @Nullable
    public final ModifyFlowAddOnsModel getAddOnsModel() {
        return this.addOnsModel;
    }

    @Nullable
    public final String getCompletionDeepLink() {
        return this.completionDeepLink;
    }

    @Nullable
    public final String getDiningAsset() {
        return this.diningAsset;
    }

    @NotNull
    public final DiningItem getDiningItem() {
        return this.diningItem;
    }

    @NotNull
    public final DiningReservationDetails getDiningReservationDetails() {
        return this.diningReservationDetails;
    }

    @NotNull
    public final x getFinderItem() {
        return this.finderItem;
    }

    public int hashCode() {
        int iHashCode = ((((this.finderItem.hashCode() * 31) + this.diningItem.hashCode()) * 31) + this.diningReservationDetails.hashCode()) * 31;
        ModifyFlowAddOnsModel modifyFlowAddOnsModel = this.addOnsModel;
        int iHashCode2 = (iHashCode + (modifyFlowAddOnsModel == null ? 0 : modifyFlowAddOnsModel.hashCode())) * 31;
        String str = this.diningAsset;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.completionDeepLink;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAddOnsModel(@Nullable ModifyFlowAddOnsModel modifyFlowAddOnsModel) {
        this.addOnsModel = modifyFlowAddOnsModel;
    }

    public final void setDiningAsset(@Nullable String str) {
        this.diningAsset = str;
    }

    @NotNull
    public String toString() {
        return "ModifySession(finderItem=" + this.finderItem + ", diningItem=" + this.diningItem + ", diningReservationDetails=" + this.diningReservationDetails + ", addOnsModel=" + this.addOnsModel + ", diningAsset=" + this.diningAsset + ", completionDeepLink=" + this.completionDeepLink + ")";
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.finderItem);
        parcel.writeSerializable(this.diningItem);
        parcel.writeSerializable(this.diningReservationDetails);
        parcel.writeParcelable(this.addOnsModel, flags);
        parcel.writeString(this.diningAsset);
        parcel.writeString(this.completionDeepLink);
    }

    public /* synthetic */ ModifySession(x xVar, DiningItem diningItem, DiningReservationDetails diningReservationDetails, ModifyFlowAddOnsModel modifyFlowAddOnsModel, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, diningItem, diningReservationDetails, modifyFlowAddOnsModel, (i & 16) != 0 ? null : str, (i & 32) != 0 ? null : str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ModifySession(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        x serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FinderItem");
        x xVar = serializable;
        DiningItem serializable2 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.disney.wdpro.service.model.dining.DiningItem");
        DiningItem diningItem = serializable2;
        DiningReservationDetails serializable3 = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.service.model.dining.DiningReservationDetails");
        this(xVar, diningItem, serializable3, (ModifyFlowAddOnsModel) parcel.readParcelable(ModifyFlowAddOnsModel.class.getClassLoader()), parcel.readString(), parcel.readString());
    }
}
