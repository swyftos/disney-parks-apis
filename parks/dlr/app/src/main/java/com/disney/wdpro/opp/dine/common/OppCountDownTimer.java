package com.disney.wdpro.opp.dine.common;

import android.os.CountDownTimer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\tJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0003H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer;", "Landroid/os/CountDownTimer;", "millisInFuture", OppStringUtils.EMPTY_STRING, "countDownInterval", "listener", "Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;", "<init>", "(JJLcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;)V", "(JLcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;)V", "getListener", "()Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;", "cancelled", OppStringUtils.EMPTY_STRING, "isCancelled", "cancelTimer", OppStringUtils.EMPTY_STRING, "onFinish", "onTick", "millisUntilFinished", "Listener", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppCountDownTimer extends CountDownTimer {
    private static final long DEFAULT_INTERVAL = 1000;
    private boolean cancelled;

    @NotNull
    private final Listener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/OppCountDownTimer$Listener;", OppStringUtils.EMPTY_STRING, "onTimerOver", OppStringUtils.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onTimerOver();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OppCountDownTimer(long j, long j2, @NotNull Listener listener) {
        super(j, j2);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void cancelTimer() {
        this.cancelled = true;
        super.cancel();
    }

    @NotNull
    public final Listener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: isCancelled, reason: from getter */
    public final boolean getCancelled() {
        return this.cancelled;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        this.cancelled = true;
        this.listener.onTimerOver();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OppCountDownTimer(long j, @NotNull Listener listener) {
        this(j, 1000L, listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
