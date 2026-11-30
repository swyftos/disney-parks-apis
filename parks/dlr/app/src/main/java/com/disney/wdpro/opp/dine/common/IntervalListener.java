package com.disney.wdpro.opp.dine.common;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/IntervalListener;", OppStringUtils.EMPTY_STRING, "intervalInMilliseconds", OppStringUtils.EMPTY_STRING, "<init>", "(I)V", "lastTimeClicked", OppStringUtils.EMPTY_STRING, "isValidInterval", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IntervalListener {
    public static final int $stable = 8;
    private final int intervalInMilliseconds;
    private long lastTimeClicked = 0;

    public IntervalListener(int i) {
        this.intervalInMilliseconds = i;
    }

    public final boolean isValidInterval() {
        if (SystemClock.elapsedRealtime() - this.lastTimeClicked < this.intervalInMilliseconds) {
            return false;
        }
        this.lastTimeClicked = SystemClock.elapsedRealtime();
        return true;
    }
}
