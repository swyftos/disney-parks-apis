package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0006J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningShowTimeInfoDomainModel;", "Landroid/os/Parcelable;", "showStartTime", "Ljava/time/LocalTime;", "showEndTime", "showTimeDurationSeconds", "", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Integer;)V", "getShowStartTime", "()Ljava/time/LocalTime;", "getShowEndTime", "getShowTimeDurationSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningShowTimeInfoDomainModel;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningShowTimeInfoDomainModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlanningShowTimeInfoDomainModel> CREATOR = new Creator();

    @Nullable
    private final LocalTime showEndTime;

    @Nullable
    private final LocalTime showStartTime;

    @Nullable
    private final Integer showTimeDurationSeconds;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlanningShowTimeInfoDomainModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningShowTimeInfoDomainModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PlanningShowTimeInfoDomainModel((LocalTime) parcel.readSerializable(), (LocalTime) parcel.readSerializable(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningShowTimeInfoDomainModel[] newArray(int i) {
            return new PlanningShowTimeInfoDomainModel[i];
        }
    }

    public PlanningShowTimeInfoDomainModel(@Nullable LocalTime localTime, @Nullable LocalTime localTime2, @Nullable Integer num) {
        this.showStartTime = localTime;
        this.showEndTime = localTime2;
        this.showTimeDurationSeconds = num;
    }

    public static /* synthetic */ PlanningShowTimeInfoDomainModel copy$default(PlanningShowTimeInfoDomainModel planningShowTimeInfoDomainModel, LocalTime localTime, LocalTime localTime2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = planningShowTimeInfoDomainModel.showStartTime;
        }
        if ((i & 2) != 0) {
            localTime2 = planningShowTimeInfoDomainModel.showEndTime;
        }
        if ((i & 4) != 0) {
            num = planningShowTimeInfoDomainModel.showTimeDurationSeconds;
        }
        return planningShowTimeInfoDomainModel.copy(localTime, localTime2, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    @NotNull
    public final PlanningShowTimeInfoDomainModel copy(@Nullable LocalTime showStartTime, @Nullable LocalTime showEndTime, @Nullable Integer showTimeDurationSeconds) {
        return new PlanningShowTimeInfoDomainModel(showStartTime, showEndTime, showTimeDurationSeconds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningShowTimeInfoDomainModel)) {
            return false;
        }
        PlanningShowTimeInfoDomainModel planningShowTimeInfoDomainModel = (PlanningShowTimeInfoDomainModel) other;
        return Intrinsics.areEqual(this.showStartTime, planningShowTimeInfoDomainModel.showStartTime) && Intrinsics.areEqual(this.showEndTime, planningShowTimeInfoDomainModel.showEndTime) && Intrinsics.areEqual(this.showTimeDurationSeconds, planningShowTimeInfoDomainModel.showTimeDurationSeconds);
    }

    @Nullable
    public final LocalTime getShowEndTime() {
        return this.showEndTime;
    }

    @Nullable
    public final LocalTime getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    public final Integer getShowTimeDurationSeconds() {
        return this.showTimeDurationSeconds;
    }

    public int hashCode() {
        LocalTime localTime = this.showStartTime;
        int iHashCode = (localTime == null ? 0 : localTime.hashCode()) * 31;
        LocalTime localTime2 = this.showEndTime;
        int iHashCode2 = (iHashCode + (localTime2 == null ? 0 : localTime2.hashCode())) * 31;
        Integer num = this.showTimeDurationSeconds;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningShowTimeInfoDomainModel(showStartTime=" + this.showStartTime + ", showEndTime=" + this.showEndTime + ", showTimeDurationSeconds=" + this.showTimeDurationSeconds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.showStartTime);
        dest.writeSerializable(this.showEndTime);
        Integer num = this.showTimeDurationSeconds;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }
}
