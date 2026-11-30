package com.disney.wdpro.opp.dine.restaurant.list.activity;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/opp/dine/restaurant/list/activity/ArrivalWindowErrorStateSession;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isRefreshTimesRequested", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Z)V", "()Z", "setRefreshTimesRequested", "getAndResetRefreshTimesRequested", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ArrivalWindowErrorStateSession {
    public static final int $stable = 8;
    private boolean isRefreshTimesRequested;

    @JvmOverloads
    public ArrivalWindowErrorStateSession() {
        this(false, 1, null);
    }

    public final boolean getAndResetRefreshTimesRequested() {
        boolean isRefreshTimesRequested = getIsRefreshTimesRequested();
        setRefreshTimesRequested(false);
        return isRefreshTimesRequested;
    }

    /* JADX INFO: renamed from: isRefreshTimesRequested, reason: from getter */
    public boolean getIsRefreshTimesRequested() {
        return this.isRefreshTimesRequested;
    }

    public void setRefreshTimesRequested(boolean z) {
        this.isRefreshTimesRequested = z;
    }

    @JvmOverloads
    public ArrivalWindowErrorStateSession(boolean z) {
        this.isRefreshTimesRequested = z;
    }

    public /* synthetic */ ArrivalWindowErrorStateSession(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
