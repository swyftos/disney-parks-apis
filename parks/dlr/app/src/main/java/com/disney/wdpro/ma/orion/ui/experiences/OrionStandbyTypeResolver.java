package com.disney.wdpro.ma.orion.ui.experiences;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "", "<init>", "()V", "getStandbyState", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "standBy", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "OrionStandbyType", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionStandbyTypeResolver {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "", "<init>", "()V", "StandbyWaitTime", "NextShow", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType$NextShow;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType$StandbyWaitTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionStandbyType {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType$NextShow;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "Landroid/os/Parcelable;", "displayNextShowTime", "", "unavailableReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;)V", "getDisplayNextShowTime", "()Ljava/lang/String;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NextShow extends OrionStandbyType implements Parcelable {
            public static final int $stable = 0;

            @NotNull
            public static final Parcelable.Creator<NextShow> CREATOR = new Creator();

            @Nullable
            private final String displayNextShowTime;

            @Nullable
            private final OrionStandbyUnavailableReason unavailableReason;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<NextShow> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NextShow createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new NextShow(parcel.readString(), parcel.readInt() == 0 ? null : OrionStandbyUnavailableReason.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NextShow[] newArray(int i) {
                    return new NextShow[i];
                }
            }

            public NextShow(@Nullable String str, @Nullable OrionStandbyUnavailableReason orionStandbyUnavailableReason) {
                super(null);
                this.displayNextShowTime = str;
                this.unavailableReason = orionStandbyUnavailableReason;
            }

            public static /* synthetic */ NextShow copy$default(NextShow nextShow, String str, OrionStandbyUnavailableReason orionStandbyUnavailableReason, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nextShow.displayNextShowTime;
                }
                if ((i & 2) != 0) {
                    orionStandbyUnavailableReason = nextShow.unavailableReason;
                }
                return nextShow.copy(str, orionStandbyUnavailableReason);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDisplayNextShowTime() {
                return this.displayNextShowTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionStandbyUnavailableReason getUnavailableReason() {
                return this.unavailableReason;
            }

            @NotNull
            public final NextShow copy(@Nullable String displayNextShowTime, @Nullable OrionStandbyUnavailableReason unavailableReason) {
                return new NextShow(displayNextShowTime, unavailableReason);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NextShow)) {
                    return false;
                }
                NextShow nextShow = (NextShow) other;
                return Intrinsics.areEqual(this.displayNextShowTime, nextShow.displayNextShowTime) && this.unavailableReason == nextShow.unavailableReason;
            }

            @Nullable
            public final String getDisplayNextShowTime() {
                return this.displayNextShowTime;
            }

            @Nullable
            public final OrionStandbyUnavailableReason getUnavailableReason() {
                return this.unavailableReason;
            }

            public int hashCode() {
                String str = this.displayNextShowTime;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
                return iHashCode + (orionStandbyUnavailableReason != null ? orionStandbyUnavailableReason.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NextShow(displayNextShowTime=" + this.displayNextShowTime + ", unavailableReason=" + this.unavailableReason + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.displayNextShowTime);
                OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
                if (orionStandbyUnavailableReason == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(orionStandbyUnavailableReason.name());
                }
            }
        }

        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType$StandbyWaitTime;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver$OrionStandbyType;", "Landroid/os/Parcelable;", "waitTime", "", "unavailableReason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;)V", "getWaitTime", "()Ljava/lang/String;", "getUnavailableReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyUnavailableReason;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class StandbyWaitTime extends OrionStandbyType implements Parcelable {
            public static final int $stable = 0;

            @NotNull
            public static final Parcelable.Creator<StandbyWaitTime> CREATOR = new Creator();

            @Nullable
            private final OrionStandbyUnavailableReason unavailableReason;

            @Nullable
            private final String waitTime;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<StandbyWaitTime> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final StandbyWaitTime createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new StandbyWaitTime(parcel.readString(), parcel.readInt() == 0 ? null : OrionStandbyUnavailableReason.valueOf(parcel.readString()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final StandbyWaitTime[] newArray(int i) {
                    return new StandbyWaitTime[i];
                }
            }

            public StandbyWaitTime(@Nullable String str, @Nullable OrionStandbyUnavailableReason orionStandbyUnavailableReason) {
                super(null);
                this.waitTime = str;
                this.unavailableReason = orionStandbyUnavailableReason;
            }

            public static /* synthetic */ StandbyWaitTime copy$default(StandbyWaitTime standbyWaitTime, String str, OrionStandbyUnavailableReason orionStandbyUnavailableReason, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = standbyWaitTime.waitTime;
                }
                if ((i & 2) != 0) {
                    orionStandbyUnavailableReason = standbyWaitTime.unavailableReason;
                }
                return standbyWaitTime.copy(str, orionStandbyUnavailableReason);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getWaitTime() {
                return this.waitTime;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionStandbyUnavailableReason getUnavailableReason() {
                return this.unavailableReason;
            }

            @NotNull
            public final StandbyWaitTime copy(@Nullable String waitTime, @Nullable OrionStandbyUnavailableReason unavailableReason) {
                return new StandbyWaitTime(waitTime, unavailableReason);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StandbyWaitTime)) {
                    return false;
                }
                StandbyWaitTime standbyWaitTime = (StandbyWaitTime) other;
                return Intrinsics.areEqual(this.waitTime, standbyWaitTime.waitTime) && this.unavailableReason == standbyWaitTime.unavailableReason;
            }

            @Nullable
            public final OrionStandbyUnavailableReason getUnavailableReason() {
                return this.unavailableReason;
            }

            @Nullable
            public final String getWaitTime() {
                return this.waitTime;
            }

            public int hashCode() {
                String str = this.waitTime;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
                return iHashCode + (orionStandbyUnavailableReason != null ? orionStandbyUnavailableReason.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "StandbyWaitTime(waitTime=" + this.waitTime + ", unavailableReason=" + this.unavailableReason + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.waitTime);
                OrionStandbyUnavailableReason orionStandbyUnavailableReason = this.unavailableReason;
                if (orionStandbyUnavailableReason == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    dest.writeString(orionStandbyUnavailableReason.name());
                }
            }
        }

        public /* synthetic */ OrionStandbyType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionStandbyType() {
        }
    }

    @Inject
    public OrionStandbyTypeResolver() {
    }

    @NotNull
    public final OrionStandbyType getStandbyState(@NotNull OrionStandbyWait standBy) {
        String displayNextShowTime;
        Intrinsics.checkNotNullParameter(standBy, "standBy");
        if (standBy.getUnavailableReason() == OrionStandbyUnavailableReason.NO_MORE_SHOWS) {
            return new OrionStandbyType.NextShow(null, standBy.getUnavailableReason());
        }
        if (standBy.isAvailable() && standBy.getWaitTime() == null && standBy.getNextShowTime() == null) {
            return new OrionStandbyType.StandbyWaitTime(null, null);
        }
        if (standBy.isAvailable() && standBy.getWaitTime() != null) {
            return new OrionStandbyType.StandbyWaitTime(standBy.getWaitTime(), null);
        }
        if (standBy.isAvailable() && standBy.getNextShowTime() != null && (displayNextShowTime = standBy.getDisplayNextShowTime()) != null && displayNextShowTime.length() != 0) {
            return new OrionStandbyType.NextShow(standBy.getDisplayNextShowTime(), null);
        }
        OrionStandbyUnavailableReason unavailableReason = standBy.getUnavailableReason();
        if (unavailableReason == null) {
            unavailableReason = OrionStandbyUnavailableReason.UNKNOWN;
        }
        return new OrionStandbyType.StandbyWaitTime(null, unavailableReason);
    }
}
