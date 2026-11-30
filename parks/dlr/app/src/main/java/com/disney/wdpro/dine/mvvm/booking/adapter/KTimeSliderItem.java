package com.disney.wdpro.dine.mvvm.booking.adapter;

import com.disney.wdpro.dine.model.DineTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "", "dineTime", "Lcom/disney/wdpro/dine/model/DineTime;", "timeLabel", "", "isSelected", "", "<init>", "(Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/String;Z)V", "getDineTime", "()Lcom/disney/wdpro/dine/model/DineTime;", "getTimeLabel", "()Ljava/lang/String;", "()Z", "setSelected", "(Z)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTimeSliderItem {

    @NotNull
    private final DineTime dineTime;
    private boolean isSelected;

    @NotNull
    private final String timeLabel;

    public KTimeSliderItem(@NotNull DineTime dineTime, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(dineTime, "dineTime");
        Intrinsics.checkNotNullParameter(str, "timeLabel");
        this.dineTime = dineTime;
        this.timeLabel = str;
        this.isSelected = z;
    }

    @NotNull
    public final DineTime getDineTime() {
        return this.dineTime;
    }

    @NotNull
    public final String getTimeLabel() {
        return this.timeLabel;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public /* synthetic */ KTimeSliderItem(DineTime dineTime, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dineTime, str, (i & 4) != 0 ? false : z);
    }
}
