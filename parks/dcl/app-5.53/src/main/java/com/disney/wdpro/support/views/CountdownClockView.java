package com.disney.wdpro.support.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$plurals;
import com.disney.wdpro.support.R$string;
import java.util.Timer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class CountdownClockView extends LinearLayout {
    private int[] days;
    private final FlipTickerView daysHundreds;
    private final View daysHundredsCardView;
    private int[] daysOld;
    private final FlipTickerView daysTens;
    private final FlipTickerView daysUnits;
    private boolean firstFlip;
    private int[] hours;
    private int[] hoursOld;
    private final FlipTickerView hoursTens;
    private final FlipTickerView hoursUnits;
    private long millisLeft;
    private int[] minutes;
    private int[] minutesOld;
    private final FlipTickerView minutesTens;
    private final FlipTickerView minutesUnits;
    private int[] seconds;
    private int[] secondsOld;
    private final FlipTickerView secondsTens;
    private final FlipTickerView secondsUnits;
    private Timer timer;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return true;
    }

    public CountdownClockView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CountdownClockView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.timer = new Timer();
        this.firstFlip = true;
        this.millisLeft = 0L;
        this.days = new int[]{0, 0, 0};
        this.hours = new int[]{0, 0};
        this.minutes = new int[]{0, 0};
        this.seconds = new int[]{0, 0};
        this.daysOld = new int[]{0, 0, 0};
        this.hoursOld = new int[]{0, 0};
        this.minutesOld = new int[]{0, 0};
        this.secondsOld = new int[]{0, 0};
        View.inflate(context, R$layout.countdown_clock_view, this);
        this.daysUnits = (FlipTickerView) findViewById(R$id.days_units);
        this.daysTens = (FlipTickerView) findViewById(R$id.days_tens);
        this.daysHundreds = (FlipTickerView) findViewById(R$id.days_hundreds);
        this.secondsUnits = (FlipTickerView) findViewById(R$id.seconds_units);
        this.secondsTens = (FlipTickerView) findViewById(R$id.seconds_tens);
        this.minutesUnits = (FlipTickerView) findViewById(R$id.minutes_units);
        this.minutesTens = (FlipTickerView) findViewById(R$id.minutes_tens);
        this.hoursUnits = (FlipTickerView) findViewById(R$id.hours_units);
        this.hoursTens = (FlipTickerView) findViewById(R$id.hours_tens);
        this.daysHundredsCardView = findViewById(R$id.days_hundreds_card_view);
        setAccessibilityDelegate(new AccessibilityDelegate());
    }

    public class AccessibilityDelegate extends View.AccessibilityDelegate {
        public AccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View child, AccessibilityEvent event) {
            if (event.getEventType() != 32768) {
                return false;
            }
            setAccessibilityDescription();
            return false;
        }

        private void setAccessibilityDescription() {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            int days = (int) timeUnit.toDays(CountdownClockView.this.millisLeft);
            int hours = (int) (timeUnit.toHours(CountdownClockView.this.millisLeft) - TimeUnit.DAYS.toHours(timeUnit.toDays(CountdownClockView.this.millisLeft)));
            int minutes = (int) (timeUnit.toMinutes(CountdownClockView.this.millisLeft) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(CountdownClockView.this.millisLeft)));
            int seconds = (int) (timeUnit.toSeconds(CountdownClockView.this.millisLeft) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(CountdownClockView.this.millisLeft)));
            CountdownClockView.this.announceForAccessibility(GlueTextUtilKt.asGlueTextFormatted(CountdownClockView.this.getResources().getString(R$string.accessibility_countdown_clock), CountdownClockView.this.getResources().getQuantityString(R$plurals.days_number, days, Integer.valueOf(days)), CountdownClockView.this.getResources().getQuantityString(R$plurals.hours_number, hours, Integer.valueOf(hours)), CountdownClockView.this.getResources().getQuantityString(R$plurals.minutes_number, minutes, Integer.valueOf(minutes)), CountdownClockView.this.getResources().getQuantityString(R$plurals.seconds_number, seconds, Integer.valueOf(seconds))));
        }
    }
}
