package com.disney.wdpro.recommender.core.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/InterestAnalyticsItem;", "", "preferenceInterest", "Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "selected", "", "<init>", "(Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;Z)V", "getPreferenceInterest", "()Lcom/disney/wdpro/recommender/core/model/PreferenceInterest;", "getSelected", "()Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InterestAnalyticsItem {
    public static final int $stable = 8;

    @NotNull
    private final PreferenceInterest preferenceInterest;
    private final boolean selected;

    public InterestAnalyticsItem(@NotNull PreferenceInterest preferenceInterest, boolean z) {
        Intrinsics.checkNotNullParameter(preferenceInterest, "preferenceInterest");
        this.preferenceInterest = preferenceInterest;
        this.selected = z;
    }

    @NotNull
    public final PreferenceInterest getPreferenceInterest() {
        return this.preferenceInterest;
    }

    public final boolean getSelected() {
        return this.selected;
    }
}
