package com.disney.wdpro.ma.das.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasGuestConflict;", "Landroid/os/Parcelable;", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "component1", "component2", "copy", "describeContents", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "toString", "writeToParcel", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dest", "Landroid/os/Parcel;", "flags", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasGuestConflict implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DasGuestConflict> CREATOR = new Creator();

    @NotNull
    private final String id;

    @NotNull
    private final DasEligibilityRule.Type type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DasGuestConflict> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestConflict createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DasGuestConflict(parcel.readString(), DasEligibilityRule.Type.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DasGuestConflict[] newArray(int i) {
            return new DasGuestConflict[i];
        }
    }

    public DasGuestConflict(@NotNull String str, @NotNull DasEligibilityRule.Type type) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = str;
        this.type = type;
    }

    public static /* synthetic */ DasGuestConflict copy$default(DasGuestConflict dasGuestConflict, String str, DasEligibilityRule.Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasGuestConflict.id;
        }
        if ((i & 2) != 0) {
            type = dasGuestConflict.type;
        }
        return dasGuestConflict.copy(str, type);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DasEligibilityRule.Type getType() {
        return this.type;
    }

    @NotNull
    public final DasGuestConflict copy(@NotNull String id, @NotNull DasEligibilityRule.Type type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new DasGuestConflict(id, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasGuestConflict)) {
            return false;
        }
        DasGuestConflict dasGuestConflict = (DasGuestConflict) other;
        return Intrinsics.areEqual(this.id, dasGuestConflict.id) && this.type == dasGuestConflict.type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final DasEligibilityRule.Type getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasGuestConflict(id=" + this.id + ", type=" + this.type + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type.name());
    }
}
