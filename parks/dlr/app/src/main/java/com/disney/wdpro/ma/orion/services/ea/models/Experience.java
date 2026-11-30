package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/Experience;", "", "facilityId", "", "isAvailable", "", "isMustDo", "guestsBooked", "", "<init>", "(Ljava/lang/String;ZZLjava/util/List;)V", "getFacilityId", "()Ljava/lang/String;", "()Z", "getGuestsBooked", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Experience {

    @NotNull
    private final String facilityId;

    @NotNull
    private final List<String> guestsBooked;
    private final boolean isAvailable;
    private final boolean isMustDo;

    public Experience(@NotNull String str, boolean z, boolean z2, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "facilityId");
        Intrinsics.checkNotNullParameter(list, "guestsBooked");
        this.facilityId = str;
        this.isAvailable = z;
        this.isMustDo = z2;
        this.guestsBooked = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Experience copy$default(Experience experience, String str, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experience.facilityId;
        }
        if ((i & 2) != 0) {
            z = experience.isAvailable;
        }
        if ((i & 4) != 0) {
            z2 = experience.isMustDo;
        }
        if ((i & 8) != 0) {
            list = experience.guestsBooked;
        }
        return experience.copy(str, z, z2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public final List<String> component4() {
        return this.guestsBooked;
    }

    @NotNull
    public final Experience copy(@NotNull String facilityId, boolean isAvailable, boolean isMustDo, @NotNull List<String> guestsBooked) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(guestsBooked, "guestsBooked");
        return new Experience(facilityId, isAvailable, isMustDo, guestsBooked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.areEqual(this.facilityId, experience.facilityId) && this.isAvailable == experience.isAvailable && this.isMustDo == experience.isMustDo && Intrinsics.areEqual(this.guestsBooked, experience.guestsBooked);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<String> getGuestsBooked() {
        return this.guestsBooked;
    }

    public int hashCode() {
        return (((((this.facilityId.hashCode() * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isMustDo)) * 31) + this.guestsBooked.hashCode();
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isMustDo() {
        return this.isMustDo;
    }

    @NotNull
    public String toString() {
        return "Experience(facilityId=" + this.facilityId + ", isAvailable=" + this.isAvailable + ", isMustDo=" + this.isMustDo + ", guestsBooked=" + this.guestsBooked + ")";
    }
}
