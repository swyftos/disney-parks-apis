package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfileInfo;", "", "id", "", "code", "", ResortConfigurationModel.MB_DESC_KEY, "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCode", "()Ljava/lang/String;", "getDescription", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationProfileInfo;", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AccommodationProfileInfo {
    public static final int $stable = 0;

    @Nullable
    private final String code;

    @Nullable
    private final String description;

    @Nullable
    private final Long id;

    public AccommodationProfileInfo(@Nullable Long l, @Nullable String str, @Nullable String str2) {
        this.id = l;
        this.code = str;
        this.description = str2;
    }

    public static /* synthetic */ AccommodationProfileInfo copy$default(AccommodationProfileInfo accommodationProfileInfo, Long l, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            l = accommodationProfileInfo.getId();
        }
        if ((i & 2) != 0) {
            str = accommodationProfileInfo.getCode();
        }
        if ((i & 4) != 0) {
            str2 = accommodationProfileInfo.getDescription();
        }
        return accommodationProfileInfo.copy(l, str, str2);
    }

    @Nullable
    public final Long component1() {
        return getId();
    }

    @Nullable
    public final String component2() {
        return getCode();
    }

    @Nullable
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final AccommodationProfileInfo copy(@Nullable Long id, @Nullable String code, @Nullable String description) {
        return new AccommodationProfileInfo(id, code, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccommodationProfileInfo)) {
            return false;
        }
        AccommodationProfileInfo accommodationProfileInfo = (AccommodationProfileInfo) other;
        return Intrinsics.areEqual(getId(), accommodationProfileInfo.getId()) && Intrinsics.areEqual(getCode(), accommodationProfileInfo.getCode()) && Intrinsics.areEqual(getDescription(), accommodationProfileInfo.getDescription());
    }

    @Nullable
    public String getCode() {
        return this.code;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    @Nullable
    public Long getId() {
        return this.id;
    }

    public int hashCode() {
        return ((((getId() == null ? 0 : getId().hashCode()) * 31) + (getCode() == null ? 0 : getCode().hashCode())) * 31) + (getDescription() != null ? getDescription().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccommodationProfileInfo(id=" + getId() + ", code=" + getCode() + ", description=" + getDescription() + ")";
    }
}
