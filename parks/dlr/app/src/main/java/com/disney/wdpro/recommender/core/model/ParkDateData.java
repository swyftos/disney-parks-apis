package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.recommender.core.QueryParametersConstants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/ParkDateData;", "", "parkDate", "Ljava/util/Date;", "<init>", "(Ljava/util/Date;)V", QueryParametersConstants.TAB_DAY, "getDay", "()Ljava/util/Date;", "isSelected", "", "()Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkDateData {
    public static final int $stable = 8;

    @NotNull
    private final Date day;
    private final boolean isSelected;

    public ParkDateData(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "parkDate");
        this.day = date;
    }

    @NotNull
    public final Date getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }
}
