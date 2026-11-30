package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J$\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "facilityId", "<init>", "(Ljava/lang/Long;J)V", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFacilityId", "()J", "setFacilityId", "(J)V", "component1", "component2", "copy", "(Ljava/lang/Long;J)Lcom/disney/wdpro/eservices_ui/commons/dto/ResortCardEntity;", "equals", "", "other", "hashCode", "", "toString", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResortCardEntity {
    private long facilityId;

    @Nullable
    private Long id;

    public ResortCardEntity(@Nullable Long l, long j) {
        this.id = l;
        this.facilityId = j;
    }

    public static /* synthetic */ ResortCardEntity copy$default(ResortCardEntity resortCardEntity, Long l, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = resortCardEntity.id;
        }
        if ((i & 2) != 0) {
            j = resortCardEntity.facilityId;
        }
        return resortCardEntity.copy(l, j);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final ResortCardEntity copy(@Nullable Long id, long facilityId) {
        return new ResortCardEntity(id, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortCardEntity)) {
            return false;
        }
        ResortCardEntity resortCardEntity = (ResortCardEntity) other;
        return Intrinsics.areEqual(this.id, resortCardEntity.id) && this.facilityId == resortCardEntity.facilityId;
    }

    public final long getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    public int hashCode() {
        Long l = this.id;
        return ((l == null ? 0 : l.hashCode()) * 31) + Long.hashCode(this.facilityId);
    }

    public final void setFacilityId(long j) {
        this.facilityId = j;
    }

    public final void setId(@Nullable Long l) {
        this.id = l;
    }

    @NotNull
    public String toString() {
        return "ResortCardEntity(id=" + this.id + ", facilityId=" + this.facilityId + ")";
    }

    public /* synthetic */ ResortCardEntity(Long l, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, j);
    }
}
