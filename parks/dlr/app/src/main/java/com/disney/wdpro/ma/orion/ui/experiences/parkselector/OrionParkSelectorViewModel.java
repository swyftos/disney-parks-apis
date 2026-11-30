package com.disney.wdpro.ma.orion.ui.experiences.parkselector;

import androidx.lifecycle.r1;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/OrionParkSelectorViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "trackBackButtonAnalytics", "", "setTrackBackButtonAnalytics", "(Z)V", "isTrackBackButtonAnalytics", "()Z", "Z", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionParkSelectorViewModel extends r1 {
    public static final int $stable = 8;
    private boolean trackBackButtonAnalytics = true;

    /* JADX INFO: renamed from: isTrackBackButtonAnalytics, reason: from getter */
    public final boolean getTrackBackButtonAnalytics() {
        return this.trackBackButtonAnalytics;
    }

    public final void setTrackBackButtonAnalytics(boolean trackBackButtonAnalytics) {
        this.trackBackButtonAnalytics = trackBackButtonAnalytics;
    }
}
