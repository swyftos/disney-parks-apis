package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.resort.utils.CountdownAnalyticsUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccommodationPeriod;", "", "endDate", "Ljava/util/Date;", CountdownAnalyticsUtils.START_DATE_KEY, "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "getEndDate", "()Ljava/util/Date;", "setEndDate", "(Ljava/util/Date;)V", "getStartDate", "setStartDate", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class AccommodationPeriod {
    public static final int $stable = 8;

    @Nullable
    private Date endDate;

    @Nullable
    private Date startDate;

    /* JADX WARN: Illegal instructions before constructor call */
    public AccommodationPeriod() {
        Date date = null;
        this(date, date, 3, date);
    }

    public static /* synthetic */ AccommodationPeriod copy$default(AccommodationPeriod accommodationPeriod, Date date, Date date2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            date = accommodationPeriod.getEndDate();
        }
        if ((i & 2) != 0) {
            date2 = accommodationPeriod.getStartDate();
        }
        return accommodationPeriod.copy(date, date2);
    }

    @Nullable
    public final Date component1() {
        return getEndDate();
    }

    @Nullable
    public final Date component2() {
        return getStartDate();
    }

    @NotNull
    public final AccommodationPeriod copy(@Nullable Date endDate, @Nullable Date startDate) {
        return new AccommodationPeriod(endDate, startDate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccommodationPeriod)) {
            return false;
        }
        AccommodationPeriod accommodationPeriod = (AccommodationPeriod) other;
        return Intrinsics.areEqual(getEndDate(), accommodationPeriod.getEndDate()) && Intrinsics.areEqual(getStartDate(), accommodationPeriod.getStartDate());
    }

    @Nullable
    public Date getEndDate() {
        return this.endDate;
    }

    @Nullable
    public Date getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return ((getEndDate() == null ? 0 : getEndDate().hashCode()) * 31) + (getStartDate() != null ? getStartDate().hashCode() : 0);
    }

    public void setEndDate(@Nullable Date date) {
        this.endDate = date;
    }

    public void setStartDate(@Nullable Date date) {
        this.startDate = date;
    }

    @NotNull
    public String toString() {
        return "AccommodationPeriod(endDate=" + getEndDate() + ", startDate=" + getStartDate() + ")";
    }

    public AccommodationPeriod(@Nullable Date date, @Nullable Date date2) {
        this.endDate = date;
        this.startDate = date2;
    }

    public /* synthetic */ AccommodationPeriod(Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : date, (i & 2) != 0 ? null : date2);
    }
}
