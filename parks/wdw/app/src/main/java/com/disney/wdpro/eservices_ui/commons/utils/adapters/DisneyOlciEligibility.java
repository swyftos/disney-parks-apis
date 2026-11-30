package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0097\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J<\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "Ljava/io/Serializable;", EventConstantsKt.CHECK_IN_STATUS, "", "leadTime", "", "startTime", "startDate", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getLeadTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStartTime", "getStartDate", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "equals", "", "other", "", "hashCode", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class DisneyOlciEligibility implements Serializable {

    @Nullable
    private final Integer leadTime;

    @Nullable
    private final String startDate;

    @Nullable
    private final String startTime;

    @NotNull
    private final String status;

    public DisneyOlciEligibility(@NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, EventConstantsKt.CHECK_IN_STATUS);
        this.status = str;
        this.leadTime = num;
        this.startTime = str2;
        this.startDate = str3;
    }

    public static /* synthetic */ DisneyOlciEligibility copy$default(DisneyOlciEligibility disneyOlciEligibility, String str, Integer num, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = disneyOlciEligibility.getStatus();
        }
        if ((i & 2) != 0) {
            num = disneyOlciEligibility.getLeadTime();
        }
        if ((i & 4) != 0) {
            str2 = disneyOlciEligibility.getStartTime();
        }
        if ((i & 8) != 0) {
            str3 = disneyOlciEligibility.getStartDate();
        }
        return disneyOlciEligibility.copy(str, num, str2, str3);
    }

    @NotNull
    public final String component1() {
        return getStatus();
    }

    @Nullable
    public final Integer component2() {
        return getLeadTime();
    }

    @Nullable
    public final String component3() {
        return getStartTime();
    }

    @Nullable
    public final String component4() {
        return getStartDate();
    }

    @NotNull
    public final DisneyOlciEligibility copy(@NotNull String status, @Nullable Integer leadTime, @Nullable String startTime, @Nullable String startDate) {
        Intrinsics.checkNotNullParameter(status, EventConstantsKt.CHECK_IN_STATUS);
        return new DisneyOlciEligibility(status, leadTime, startTime, startDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisneyOlciEligibility)) {
            return false;
        }
        DisneyOlciEligibility disneyOlciEligibility = (DisneyOlciEligibility) other;
        return Intrinsics.areEqual(getStatus(), disneyOlciEligibility.getStatus()) && Intrinsics.areEqual(getLeadTime(), disneyOlciEligibility.getLeadTime()) && Intrinsics.areEqual(getStartTime(), disneyOlciEligibility.getStartTime()) && Intrinsics.areEqual(getStartDate(), disneyOlciEligibility.getStartDate());
    }

    @Nullable
    public Integer getLeadTime() {
        return this.leadTime;
    }

    @Nullable
    public String getStartDate() {
        return this.startDate;
    }

    @Nullable
    public String getStartTime() {
        return this.startTime;
    }

    @NotNull
    public String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (((((getStatus().hashCode() * 31) + (getLeadTime() == null ? 0 : getLeadTime().hashCode())) * 31) + (getStartTime() == null ? 0 : getStartTime().hashCode())) * 31) + (getStartDate() != null ? getStartDate().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DisneyOlciEligibility(status=" + getStatus() + ", leadTime=" + getLeadTime() + ", startTime=" + getStartTime() + ", startDate=" + getStartDate() + ")";
    }

    public /* synthetic */ DisneyOlciEligibility(String str, Integer num, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
