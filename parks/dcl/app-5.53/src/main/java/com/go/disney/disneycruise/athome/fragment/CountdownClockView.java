package com.go.disney.disneycruise.athome.fragment;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.RandomEmojiFactory;
import com.go.disney.disneycruise.widget.FlipTickerView;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class CountdownClockView extends LinearLayout {
    private static final int COUNTDOWN_CLOCK_DELAY = 1500;
    private static final int COUNTDOWN_CLOCK_NO_DELAY = 0;
    private static final long COUNTDOWN_CLOCK_TICK_MILLIS = 1000;
    private static final int DATE_TYPE = 0;
    private static final int TIME_TYPE = 1;
    private boolean callbacksAdded;
    private int[] days;
    private final FlipTickerView daysHundreds;
    private final View daysHundredsCardView;
    private final FlipTickerView daysTens;
    private final FlipTickerView daysUnits;
    private Handler delayHandler;
    private Runnable delayRunnable;
    private boolean firstFlip;
    private int[] hours;
    private final FlipTickerView hoursTens;
    private final FlipTickerView hoursUnits;
    private CountdownTimerListener listener;
    private long millisLeft;
    private int[] minutes;
    private final FlipTickerView minutesTens;
    private final FlipTickerView minutesUnits;
    private int[] seconds;
    private final FlipTickerView secondsTens;
    private final FlipTickerView secondsUnits;
    private Handler timeTickHandler;
    private Runnable timeTickRunnable;
    private boolean withDelay;

    public interface CountdownTimerListener {
        void countdownFinished();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return true;
    }

    public CountdownClockView(Context context) {
        this(context, null);
    }

    public CountdownClockView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CountdownClockView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.millisLeft = 0L;
        this.withDelay = false;
        this.callbacksAdded = false;
        View.inflate(context, R.layout.countdown_clock_view, this);
        this.daysUnits = (FlipTickerView) findViewById(R.id.days_units);
        this.daysTens = (FlipTickerView) findViewById(R.id.days_tens);
        this.daysHundreds = (FlipTickerView) findViewById(R.id.days_hundreds);
        this.secondsUnits = (FlipTickerView) findViewById(R.id.seconds_units);
        this.secondsTens = (FlipTickerView) findViewById(R.id.seconds_tens);
        this.minutesUnits = (FlipTickerView) findViewById(R.id.minutes_units);
        this.minutesTens = (FlipTickerView) findViewById(R.id.minutes_tens);
        this.hoursUnits = (FlipTickerView) findViewById(R.id.hours_units);
        this.hoursTens = (FlipTickerView) findViewById(R.id.hours_tens);
        this.daysHundredsCardView = findViewById(R.id.days_hundreds_card_view);
        setAccessibilityDelegate(new AccessibilityDelegate());
    }

    public void init(final long cruiseDateTime, final CountdownTimerListener countdownTimerListener, boolean withDelay) {
        this.firstFlip = true;
        this.listener = countdownTimerListener;
        setTimeInMillis(cruiseDateTime);
        this.withDelay = withDelay;
        if (splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toDays(this.millisLeft), 3)[0] == 0) {
            this.daysHundredsCardView.setVisibility(8);
        }
        this.daysUnits.flipToView(inflateViewForDigit(0, 0));
        this.daysTens.flipToView(inflateViewForDigit(0, 0));
        this.daysHundreds.flipToView(inflateViewForDigit(0, 0));
        this.secondsTens.flipToView(inflateViewForDigit(0, 1));
        this.secondsUnits.flipToView(inflateViewForDigit(0, 1));
        this.minutesUnits.flipToView(inflateViewForDigit(0, 1));
        this.minutesTens.flipToView(inflateViewForDigit(0, 1));
        this.hoursUnits.flipToView(inflateViewForDigit(0, 1));
        this.hoursTens.flipToView(inflateViewForDigit(0, 1));
        this.timeTickRunnable = new Runnable() { // from class: com.go.disney.disneycruise.athome.fragment.CountdownClockView.1
            @Override // java.lang.Runnable
            public void run() {
                long j = CountdownClockView.this.millisLeft - CountdownClockView.COUNTDOWN_CLOCK_TICK_MILLIS;
                if (j > 0) {
                    CountdownClockView.this.millisLeft = j;
                } else {
                    CountdownClockView.this.millisLeft = 0L;
                }
                CountdownClockView.this.onClockTick();
            }
        };
        this.timeTickHandler = new Handler();
        this.delayRunnable = new Runnable() { // from class: com.go.disney.disneycruise.athome.fragment.CountdownClockView.2
            @Override // java.lang.Runnable
            public void run() {
                CountdownClockView.this.onClockTick();
            }
        };
        Handler handler = new Handler();
        this.delayHandler = handler;
        handler.postDelayed(this.delayRunnable, withDelay ? 1500L : 0L);
        this.callbacksAdded = true;
    }

    public void setTimeInMillis(final long cruiseDateTime) {
        long jCurrentTimeMillis = (cruiseDateTime - System.currentTimeMillis()) + ((long) DateUtils.getDSTSubtractOfNow(cruiseDateTime));
        if (jCurrentTimeMillis > 0) {
            this.millisLeft = jCurrentTimeMillis;
        } else {
            this.millisLeft = 0L;
        }
    }

    public void initZeroState() {
        this.daysUnits.flipToView(inflateViewForDigit(0, 0));
        this.daysTens.flipToView(inflateViewForDigit(0, 0));
        this.daysHundreds.flipToView(inflateViewForDigit(0, 0));
        this.secondsTens.flipToView(inflateViewForDigit(0, 1));
        this.secondsUnits.flipToView(inflateViewForDigit(0, 1));
        this.minutesUnits.flipToView(inflateViewForDigit(0, 1));
        this.minutesTens.flipToView(inflateViewForDigit(0, 1));
        this.hoursUnits.flipToView(inflateViewForDigit(0, 1));
        this.hoursTens.flipToView(inflateViewForDigit(0, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClockTick() {
        if (this.millisLeft > COUNTDOWN_CLOCK_TICK_MILLIS) {
            updateCountdownClock();
            this.timeTickHandler.postDelayed(this.timeTickRunnable, COUNTDOWN_CLOCK_TICK_MILLIS);
            return;
        }
        updateCountdownClock();
        CountdownTimerListener countdownTimerListener = this.listener;
        if (countdownTimerListener != null) {
            countdownTimerListener.countdownFinished();
        }
    }

    private void updateCountdownClock() {
        setTimeLeft();
        setClockTicker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAccessibilityDescription() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int days = (int) timeUnit.toDays(this.millisLeft);
        int hours = (int) (timeUnit.toHours(this.millisLeft) - TimeUnit.DAYS.toHours(timeUnit.toDays(this.millisLeft)));
        int minutes = (int) (timeUnit.toMinutes(this.millisLeft) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(this.millisLeft)));
        int seconds = (int) (timeUnit.toSeconds(this.millisLeft) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(this.millisLeft)));
        announceForAccessibility(getResources().getString(com.disney.wdpro.R.string.accessibility_countdown_clock, getResources().getQuantityString(R.plurals.days_number, days, Integer.valueOf(days)), getResources().getQuantityString(R.plurals.hours_number, hours, Integer.valueOf(hours)), getResources().getQuantityString(R.plurals.minutes_number, minutes, Integer.valueOf(minutes)), getResources().getQuantityString(R.plurals.seconds_number, seconds, Integer.valueOf(seconds))));
    }

    private void setTimeLeft() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.days = splitNumberIntoNdigits(timeUnit.toDays(this.millisLeft), 3);
        this.hours = splitNumberIntoNdigits(timeUnit.toHours(this.millisLeft) - TimeUnit.DAYS.toHours(timeUnit.toDays(this.millisLeft)), 2);
        this.minutes = splitNumberIntoNdigits(timeUnit.toMinutes(this.millisLeft) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(this.millisLeft)), 2);
        this.seconds = splitNumberIntoNdigits(timeUnit.toSeconds(this.millisLeft) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(this.millisLeft)), 2);
    }

    private void setClockTicker() {
        if (this.days[0] == 0) {
            this.daysHundredsCardView.setVisibility(8);
        } else {
            this.daysHundredsCardView.setVisibility(0);
            flip(this.daysHundreds, this.days[0], 0);
        }
        flip(this.daysTens, this.days[1], 0);
        flip(this.daysUnits, this.days[2], 0);
        flip(this.hoursTens, this.hours[0], 1);
        flip(this.hoursUnits, this.hours[1], 1);
        flip(this.minutesTens, this.minutes[0], 1);
        flip(this.minutesUnits, this.minutes[1], 1);
        flip(this.secondsTens, this.seconds[0], 1);
        flip(this.secondsUnits, this.seconds[1], 1);
        if (this.firstFlip) {
            this.firstFlip = false;
        }
    }

    private void flip(FlipTickerView flipTickerView, int flipTo, int type) {
        if (this.firstFlip) {
            flipTickerView.flipToView(inflateViewForDigit(flipTo, type));
        } else {
            flipTickerView.smoothFlipToView(inflateViewForDigit(flipTo, type));
        }
    }

    private View inflateViewForDigit(int digit, int type) {
        View viewInflate;
        if (type == 0) {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.countdown_date_ticker_digit, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.countdown_time_ticker_digit, (ViewGroup) null);
        }
        viewInflate.setImportantForAccessibility(4);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.emoji_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.position_in_line_digit);
        textView.setText(String.valueOf(digit));
        if (digit == 0) {
            imageView.setImageResource(RandomEmojiFactory.generateRandomEmoji());
            textView.setVisibility(4);
            imageView.setVisibility(0);
        } else {
            textView.setVisibility(0);
            imageView.setVisibility(4);
        }
        viewInflate.setTag(String.valueOf(digit));
        return viewInflate;
    }

    private int[] splitNumberIntoNdigits(long number, int digits) {
        String[] strArrSplit = String.format("%0" + digits + "d", Long.valueOf(number)).split("(?<=.)");
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = Integer.valueOf(strArrSplit[i]).intValue();
        }
        return iArr;
    }

    public void removeCallbacks() {
        Handler handler = this.timeTickHandler;
        if (handler != null) {
            handler.removeCallbacks(this.timeTickRunnable);
        }
        Handler handler2 = this.delayHandler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.delayRunnable);
        }
        this.callbacksAdded = false;
    }

    public void addCallbacks() {
        if (this.callbacksAdded) {
            return;
        }
        this.delayHandler.postDelayed(this.delayRunnable, this.withDelay ? 1500L : 0L);
    }

    public class AccessibilityDelegate extends View.AccessibilityDelegate {
        public AccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View child, AccessibilityEvent event) {
            if (event.getEventType() != 32768) {
                return false;
            }
            CountdownClockView.this.setAccessibilityDescription();
            return false;
        }
    }
}
