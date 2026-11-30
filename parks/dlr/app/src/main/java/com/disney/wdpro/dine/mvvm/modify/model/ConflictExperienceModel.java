package com.disney.wdpro.dine.mvvm.modify.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dine.mvvm.common.KParcelable;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "Lcom/disney/wdpro/dine/mvvm/common/KParcelable;", "originalReservationExperience", "", "newReservationExperience", "hasConflict", "", "createDineOrderModel", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getOriginalReservationExperience", "()Ljava/lang/String;", "getNewReservationExperience", "getHasConflict", "()Z", "getCreateDineOrderModel", "()Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "getConflictResolutionModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "writeToParcel", "", "flags", "", "describeContents", "CREATOR", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictExperienceModel implements KParcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final ConflictResolutionModel conflictResolutionModel;

    @NotNull
    private final CreateDineOrderModel createDineOrderModel;
    private final boolean hasConflict;

    @NotNull
    private final String newReservationExperience;

    @NotNull
    private final String originalReservationExperience;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.modify.model.ConflictExperienceModel$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ConflictExperienceModel> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ConflictExperienceModel createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConflictExperienceModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ConflictExperienceModel[] newArray(int size) {
            return new ConflictExperienceModel[size];
        }
    }

    public ConflictExperienceModel(@NotNull String str, @NotNull String str2, boolean z, @NotNull CreateDineOrderModel createDineOrderModel, @Nullable ConflictResolutionModel conflictResolutionModel) {
        Intrinsics.checkNotNullParameter(str, "originalReservationExperience");
        Intrinsics.checkNotNullParameter(str2, "newReservationExperience");
        Intrinsics.checkNotNullParameter(createDineOrderModel, "createDineOrderModel");
        this.originalReservationExperience = str;
        this.newReservationExperience = str2;
        this.hasConflict = z;
        this.createDineOrderModel = createDineOrderModel;
        this.conflictResolutionModel = conflictResolutionModel;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final ConflictResolutionModel getConflictResolutionModel() {
        return this.conflictResolutionModel;
    }

    @NotNull
    public final CreateDineOrderModel getCreateDineOrderModel() {
        return this.createDineOrderModel;
    }

    public final boolean getHasConflict() {
        return this.hasConflict;
    }

    @NotNull
    public final String getNewReservationExperience() {
        return this.newReservationExperience;
    }

    @NotNull
    public final String getOriginalReservationExperience() {
        return this.originalReservationExperience;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.KParcelable, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.originalReservationExperience);
        parcel.writeString(this.newReservationExperience);
        parcel.writeByte(this.hasConflict ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.createDineOrderModel, flags);
        parcel.writeParcelable(this.conflictResolutionModel, flags);
    }

    public /* synthetic */ ConflictExperienceModel(String str, String str2, boolean z, CreateDineOrderModel createDineOrderModel, ConflictResolutionModel conflictResolutionModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, createDineOrderModel, (i & 16) != 0 ? null : conflictResolutionModel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConflictExperienceModel(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        boolean z = parcel.readByte() == 1;
        Parcelable parcelable = parcel.readParcelable(CreateDineOrderModel.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this(str, str2, z, (CreateDineOrderModel) parcelable, (ConflictResolutionModel) parcel.readParcelable(ConflictResolutionModel.class.getClassLoader()));
    }
}
