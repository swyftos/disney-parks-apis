package com.disney.wdpro.facialpass.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.facialpass.R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u000fR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/CountdownTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "countdownTimer", "Landroid/os/CountDownTimer;", "countdownFormat", "", "listener", "Lcom/disney/wdpro/facialpass/ui/views/CountdownTextView$OnCountDownViewClickListener;", "startCountdown", "", "setOnCountDownViewClickListener", "cancel", "OnCountDownViewClickListener", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CountdownTextView extends AppCompatTextView {
    private final String countdownFormat;
    private CountDownTimer countdownTimer;
    private OnCountDownViewClickListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facialpass/ui/views/CountdownTextView$OnCountDownViewClickListener;", "", "onCountDownViewClick", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnCountDownViewClickListener {
        void onCountDownViewClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.CountdownTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.CountdownTextView_countdownText);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.CountdownTextView_countdownFormat);
        if (string2 == null) {
            string2 = context.getString(R.string.countdown_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        this.countdownFormat = string2;
        typedArrayObtainStyledAttributes.recycle();
        if (string == null) {
            string = context.getString(R.string.countdown_initial_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        setText(spannableString);
        setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facialpass.ui.views.CountdownTextView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CountdownTextView._init_$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$0(CountdownTextView countdownTextView, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        countdownTextView.startCountdown();
        OnCountDownViewClickListener onCountDownViewClickListener = countdownTextView.listener;
        if (onCountDownViewClickListener != null) {
            onCountDownViewClickListener.onCountDownViewClick();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void startCountdown() {
        setClickable(false);
        setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.text_gray));
        this.countdownTimer = new CountDownTimer() { // from class: com.disney.wdpro.facialpass.ui.views.CountdownTextView.startCountdown.1
            {
                super(60000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                SpannableString spannableString = new SpannableString(CountdownTextView.this.getContext().getString(R.string.countdown_initial_text));
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
                CountdownTextView.this.setText(spannableString);
                CountdownTextView countdownTextView = CountdownTextView.this;
                countdownTextView.setTextColor(countdownTextView.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
                CountdownTextView.this.setClickable(true);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(CountdownTextView.this.countdownFormat, Arrays.copyOf(new Object[]{Long.valueOf(millisUntilFinished / ((long) 1000))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
                CountdownTextView.this.setText(spannableString);
            }
        }.start();
    }

    public final void cancel() {
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void setOnCountDownViewClickListener(OnCountDownViewClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
