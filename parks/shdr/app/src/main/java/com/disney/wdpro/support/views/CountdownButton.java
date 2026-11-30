package com.disney.wdpro.support.views;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import com.disney.wdpro.support.R;
import com.google.android.material.button.MaterialButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\b\u0010\u0016\u001a\u00020\u0012H\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/views/CountdownButton;", "Lcom/google/android/material/button/MaterialButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "countdownTimer", "Landroid/os/CountDownTimer;", "countdownSeconds", "isCountingDown", "", "originalText", "", "setCountdownSeconds", "", "seconds", "startCountdown", "stopCountdown", "onDetachedFromWindow", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CountdownButton extends MaterialButton {
    private int countdownSeconds;
    private CountDownTimer countdownTimer;
    private boolean isCountingDown;
    private final String originalText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.refresh);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.originalText = string;
        setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.CountdownButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CountdownButton._init_$lambda$0(this.f$0, view);
            }
        });
    }

    public /* synthetic */ CountdownButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.style.Mulan_Button : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$0(CountdownButton countdownButton, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!countdownButton.isCountingDown) {
            countdownButton.startCountdown();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void setCountdownSeconds(int seconds) {
        this.countdownSeconds = seconds;
    }

    public final void startCountdown() {
        if (this.countdownSeconds <= 0) {
            return;
        }
        this.isCountingDown = true;
        setEnabled(false);
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = new CountDownTimer(((long) this.countdownSeconds) * 1000) { // from class: com.disney.wdpro.support.views.CountdownButton.startCountdown.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
                CountdownButton.this.isCountingDown = false;
                CountdownButton.this.setEnabled(true);
                CountdownButton countdownButton = CountdownButton.this;
                countdownButton.setText(countdownButton.originalText);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                CountdownButton countdownButton = CountdownButton.this;
                countdownButton.setText(countdownButton.getContext().getString(R.string.offline_retry, String.valueOf(millisUntilFinished / ((long) 1000))));
            }
        }.start();
    }

    public final void stopCountdown() {
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.isCountingDown = false;
        setEnabled(true);
        setText(this.originalText);
    }
}
