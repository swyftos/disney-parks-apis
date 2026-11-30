package com.disney.wdpro.recommender.core.model;

import com.disney.wdpro.facility.model.Facility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/ExperienceAnalyticsItem;", "", "experienceItem", "Lcom/disney/wdpro/facility/model/Facility;", "selected", "", "isVQCapable", "isAvailable", "sList", "Lcom/disney/wdpro/recommender/core/model/SList1;", "<init>", "(Lcom/disney/wdpro/facility/model/Facility;ZZZLcom/disney/wdpro/recommender/core/model/SList1;)V", "getExperienceItem", "()Lcom/disney/wdpro/facility/model/Facility;", "getSelected", "()Z", "getSList", "()Lcom/disney/wdpro/recommender/core/model/SList1;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExperienceAnalyticsItem {
    public static final int $stable = 8;

    @NotNull
    private final Facility experienceItem;
    private final boolean isAvailable;
    private final boolean isVQCapable;

    @Nullable
    private final SList1 sList;
    private final boolean selected;

    public ExperienceAnalyticsItem(@NotNull Facility facility, boolean z, boolean z2, boolean z3, @Nullable SList1 sList1) {
        Intrinsics.checkNotNullParameter(facility, "experienceItem");
        this.experienceItem = facility;
        this.selected = z;
        this.isVQCapable = z2;
        this.isAvailable = z3;
        this.sList = sList1;
    }

    @NotNull
    public final Facility getExperienceItem() {
        return this.experienceItem;
    }

    @Nullable
    public final SList1 getSList() {
        return this.sList;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: isAvailable, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: isVQCapable, reason: from getter */
    public final boolean getIsVQCapable() {
        return this.isVQCapable;
    }

    public /* synthetic */ ExperienceAnalyticsItem(Facility facility, boolean z, boolean z2, boolean z3, SList1 sList1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(facility, z, z2, z3, (i & 16) != 0 ? null : sList1);
    }
}
