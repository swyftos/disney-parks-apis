package com.disney.wdpro.support.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dashboard.countdown.CountdownDigits;
import com.disney.wdpro.support.dashboard.countdown.Digit;
import com.disney.wdpro.support.util.ImageUtils;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class CountdownClockView extends LinearLayout {
    private static final int COUNTDOWN_CLOCK_DELAY = 1500;
    private static final int COUNTDOWN_CLOCK_NO_DELAY = 0;
    private static final long COUNTDOWN_CLOCK_TICK_MILLIS = 1000;
    private static final int DATE_TYPE = 0;
    private static final int HUNDRED = 0;
    private static final int TEN = 1;
    private static final int TIME_TYPE = 1;
    private static final int UNIT = 2;
    private AccessibilityCountdownTimerListener accessibilityCountdownTimerListener;
    private int[] days;
    private final FlipTickerView daysHundreds;
    private final View daysHundredsCardView;
    private int[] daysOld;
    private final FlipTickerView daysTens;
    private final FlipTickerView daysUnits;
    private CountdownDigits digits;
    private boolean firstFlip;
    private int[] hours;
    private int[] hoursOld;
    private final FlipTickerView hoursTens;
    private final FlipTickerView hoursUnits;
    private CountdownTimerListener listener;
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

    public interface AccessibilityCountdownTimerListener {
        void countdownUpdated();
    }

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
        inflate(context, R.layout.countdown_clock_view, this);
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

    public void init(final long parkDateTime, final CountdownTimerListener countdownTimerListener, boolean withDelay, CountdownDigits digits) {
        this.firstFlip = true;
        this.listener = countdownTimerListener;
        long jCurrentTimeMillis = parkDateTime - System.currentTimeMillis();
        this.millisLeft = jCurrentTimeMillis;
        this.digits = digits;
        if (jCurrentTimeMillis >= 0 && splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toDays(this.millisLeft), 3)[0] == 0) {
            this.daysHundredsCardView.setVisibility(8);
        }
        this.daysUnits.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 2));
        this.daysTens.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 1));
        this.daysHundreds.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 0));
        this.secondsTens.flipToView(inflateViewForDigit(0, 1, digits.getSeconds(), 1));
        this.secondsUnits.flipToView(inflateViewForDigit(0, 1, digits.getSeconds(), 2));
        this.minutesUnits.flipToView(inflateViewForDigit(0, 1, digits.getMinutes(), 2));
        this.minutesTens.flipToView(inflateViewForDigit(0, 1, digits.getMinutes(), 1));
        this.hoursUnits.flipToView(inflateViewForDigit(0, 1, digits.getHours(), 2));
        this.hoursTens.flipToView(inflateViewForDigit(0, 1, digits.getHours(), 1));
        this.timer.schedule(new TimerTask() { // from class: com.disney.wdpro.support.views.CountdownClockView.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                CountdownClockView.this.millisLeft -= 1000;
                CountdownClockView.this.onClockTick();
            }
        }, withDelay ? 1500L : 0L, 1000L);
    }

    public void init(final long parkDateTime, final CountdownTimerListener countdownTimerListener, final AccessibilityCountdownTimerListener accessibilityCountdownTimerListener, boolean withDelay, CountdownDigits digits) {
        this.firstFlip = true;
        this.listener = countdownTimerListener;
        this.digits = digits;
        this.accessibilityCountdownTimerListener = accessibilityCountdownTimerListener;
        long jCurrentTimeMillis = parkDateTime - System.currentTimeMillis();
        this.millisLeft = jCurrentTimeMillis;
        if (jCurrentTimeMillis >= 0 && splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toDays(this.millisLeft), 3)[0] == 0) {
            this.daysHundredsCardView.setVisibility(8);
        }
        this.daysUnits.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 2));
        this.daysTens.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 1));
        this.daysHundreds.flipToView(inflateViewForDigit(0, 0, digits.getDays(), 0));
        this.secondsTens.flipToView(inflateViewForDigit(0, 1, digits.getSeconds(), 1));
        this.secondsUnits.flipToView(inflateViewForDigit(0, 1, digits.getSeconds(), 2));
        this.minutesUnits.flipToView(inflateViewForDigit(0, 1, digits.getMinutes(), 2));
        this.minutesTens.flipToView(inflateViewForDigit(0, 1, digits.getMinutes(), 1));
        this.hoursUnits.flipToView(inflateViewForDigit(0, 1, digits.getHours(), 2));
        this.hoursTens.flipToView(inflateViewForDigit(0, 1, digits.getHours(), 1));
        this.timer.schedule(new TimerTask() { // from class: com.disney.wdpro.support.views.CountdownClockView.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                CountdownClockView.this.millisLeft -= 1000;
                CountdownClockView.this.onClockTick();
            }
        }, withDelay ? 1500L : 0L, 1000L);
    }

    public void initZeroState() {
        this.daysUnits.flipToView(inflateViewForDigit(0, 0, this.digits.getDays(), 2));
        this.daysTens.flipToView(inflateViewForDigit(0, 0, this.digits.getDays(), 1));
        this.daysHundreds.flipToView(inflateViewForDigit(0, 0, this.digits.getDays(), 0));
        this.secondsTens.flipToView(inflateViewForDigit(0, 1, this.digits.getSeconds(), 1));
        this.secondsUnits.flipToView(inflateViewForDigit(0, 1, this.digits.getSeconds(), 2));
        this.minutesUnits.flipToView(inflateViewForDigit(0, 1, this.digits.getMinutes(), 2));
        this.minutesTens.flipToView(inflateViewForDigit(0, 1, this.digits.getMinutes(), 1));
        this.hoursUnits.flipToView(inflateViewForDigit(0, 1, this.digits.getHours(), 2));
        this.hoursTens.flipToView(inflateViewForDigit(0, 1, this.digits.getHours(), 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClockTick() {
        long j = this.millisLeft;
        if (j > 1000) {
            setTimeLeft();
            updateCountdownClock();
            return;
        }
        if (j >= 0) {
            setTimeLeft();
            updateCountdownClock();
        }
        if (this.listener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.views.CountdownClockView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m148xfc051330();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onClockTick$0$com-disney-wdpro-support-views-CountdownClockView, reason: not valid java name */
    /* synthetic */ void m148xfc051330() {
        this.listener.countdownFinished();
    }

    private void updateCountdownClock() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.support.views.CountdownClockView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m149x9019f6e5();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateCountdownClock$1$com-disney-wdpro-support-views-CountdownClockView, reason: not valid java name */
    /* synthetic */ void m149x9019f6e5() {
        setClockTicker();
        AccessibilityCountdownTimerListener accessibilityCountdownTimerListener = this.accessibilityCountdownTimerListener;
        if (accessibilityCountdownTimerListener != null) {
            accessibilityCountdownTimerListener.countdownUpdated();
        }
    }

    private void setTimeLeft() {
        long j = this.millisLeft;
        if (j < 0) {
            j = 0;
        }
        this.daysOld = this.days;
        this.hoursOld = this.hours;
        this.minutesOld = this.minutes;
        this.secondsOld = this.seconds;
        this.days = splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toDays(j), 3);
        this.hours = splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toHours(j) - TimeUnit.DAYS.toHours(TimeUnit.MILLISECONDS.toDays(j)), 2);
        this.minutes = splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toMinutes(j) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(j)), 2);
        this.seconds = splitNumberIntoNdigits(TimeUnit.MILLISECONDS.toSeconds(j) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(j)), 2);
    }

    private void setClockTicker() {
        if (this.days.length >= 3 && this.digits.getDays() != null) {
            setClockTickerDays();
        }
        if (this.hours.length >= 2) {
            setClockTickerHours();
        }
        if (this.minutes.length >= 2) {
            setClockTickerMinutes();
        }
        if (this.seconds.length >= 2) {
            setClockTickerSeconds();
        }
        if (this.firstFlip) {
            this.firstFlip = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    private void setClockTickerDays() {
        CountdownClockView countdownClockView;
        int i;
        int i2;
        this.daysHundredsCardView.setVisibility(0);
        if (this.digits.getDays().getHideNonSignificantZeros() != null && this.digits.getDays().getHideNonSignificantZeros().booleanValue() && this.days[0] == 0) {
            this.daysHundreds.setVisibility(8);
        } else {
            if (this.daysOld[0] != this.days[0] || this.firstFlip) {
                this.daysHundreds.setVisibility(0);
                flip(this.daysHundreds, this.days[0], 0, this.digits.getDays(), 0);
                countdownClockView = this;
            }
            if (countdownClockView.digits.getDays().getHideNonSignificantZeros() == null && countdownClockView.digits.getDays().getHideNonSignificantZeros().booleanValue()) {
                int[] iArr = countdownClockView.days;
                if (iArr[1] == 0 && iArr[0] == 0) {
                    countdownClockView.daysTens.setVisibility(8);
                } else if (countdownClockView.daysOld[1] == countdownClockView.days[1]) {
                    countdownClockView.daysTens.setVisibility(0);
                    countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
                } else {
                    countdownClockView.daysTens.setVisibility(0);
                    countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
                }
            } else if (countdownClockView.daysOld[1] == countdownClockView.days[1] || countdownClockView.firstFlip) {
                countdownClockView.daysTens.setVisibility(0);
                countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
            }
            i = countdownClockView.daysOld[2];
            i2 = countdownClockView.days[2];
            if (i == i2 || countdownClockView.firstFlip) {
                countdownClockView.flip(countdownClockView.daysUnits, i2, 0, countdownClockView.digits.getDays(), 2);
            }
            return;
        }
        countdownClockView = this;
        if (countdownClockView.digits.getDays().getHideNonSignificantZeros() == null) {
            if (countdownClockView.daysOld[1] == countdownClockView.days[1]) {
                countdownClockView.daysTens.setVisibility(0);
                countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
            } else {
                countdownClockView.daysTens.setVisibility(0);
                countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
            }
        } else if (countdownClockView.daysOld[1] == countdownClockView.days[1]) {
            countdownClockView.daysTens.setVisibility(0);
            countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
        } else {
            countdownClockView.daysTens.setVisibility(0);
            countdownClockView.flip(countdownClockView.daysTens, countdownClockView.days[1], 0, countdownClockView.digits.getDays(), 1);
        }
        i = countdownClockView.daysOld[2];
        i2 = countdownClockView.days[2];
        if (i == i2) {
        }
        countdownClockView.flip(countdownClockView.daysUnits, i2, 0, countdownClockView.digits.getDays(), 2);
    }

    private void setClockTickerHours() {
        CountdownClockView countdownClockView;
        int i = this.hoursOld[0];
        int i2 = this.hours[0];
        if (i != i2 || this.firstFlip) {
            countdownClockView = this;
            countdownClockView.flip(this.hoursTens, i2, 1, this.digits.getHours(), 1);
        } else {
            countdownClockView = this;
        }
        int i3 = countdownClockView.hoursOld[1];
        int i4 = countdownClockView.hours[1];
        if (i3 != i4 || countdownClockView.firstFlip) {
            countdownClockView.flip(countdownClockView.hoursUnits, i4, 1, countdownClockView.digits.getHours(), 2);
        }
    }

    private void setClockTickerMinutes() {
        CountdownClockView countdownClockView;
        int i = this.minutesOld[0];
        int i2 = this.minutes[0];
        if (i != i2 || this.firstFlip) {
            countdownClockView = this;
            countdownClockView.flip(this.minutesTens, i2, 1, this.digits.getMinutes(), 1);
        } else {
            countdownClockView = this;
        }
        int i3 = countdownClockView.minutesOld[1];
        int i4 = countdownClockView.minutes[1];
        if (i3 != i4 || countdownClockView.firstFlip) {
            countdownClockView.flip(countdownClockView.minutesUnits, i4, 1, countdownClockView.digits.getMinutes(), 2);
        }
    }

    private void setClockTickerSeconds() {
        CountdownClockView countdownClockView;
        int i = this.secondsOld[0];
        int i2 = this.seconds[0];
        if (i != i2 || this.firstFlip) {
            countdownClockView = this;
            countdownClockView.flip(this.secondsTens, i2, 1, this.digits.getSeconds(), 1);
        } else {
            countdownClockView = this;
        }
        countdownClockView.flip(countdownClockView.secondsUnits, countdownClockView.seconds[1], 1, countdownClockView.digits.getSeconds(), 2);
    }

    private void flip(FlipTickerView flipTickerView, int flipTo, int type, Digit digit, int dayType) {
        if (this.firstFlip) {
            flipTickerView.flipToView(inflateViewForDigit(flipTo, type, digit, dayType));
        } else {
            flipTickerView.smoothFlipToView(inflateViewForDigit(flipTo, type, digit, dayType));
        }
    }

    private View inflateViewForDigit(int digit, int type, Digit digitConfig, int dayType) {
        String str;
        boolean zInflateViewForDigitHasSubstituteForZero;
        CountdownDigits countdownDigits;
        String zeroImage = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(type == 0 ? R.layout.countdown_date_ticker_digit : R.layout.countdown_time_ticker_digit, (ViewGroup) null);
        viewInflate.setImportantForAccessibility(4);
        if (digitConfig != null) {
            String color = digitConfig.getColor();
            zInflateViewForDigitHasSubstituteForZero = inflateViewForDigitHasSubstituteForZero(digitConfig);
            zeroImage = inflateViewForDigitGetZeroImage(digitConfig, type, dayType);
            str = color;
        } else {
            str = null;
            zInflateViewForDigitHasSubstituteForZero = false;
        }
        if (zeroImage == null && (countdownDigits = this.digits) != null) {
            zeroImage = countdownDigits.getZeroImage();
        }
        String str2 = zeroImage;
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.emoji_icon);
        TextView textView = (TextView) viewInflate.findViewById(R.id.position_in_line_digit);
        textView.setText(String.valueOf(digit));
        textView.setTextColor(ViewUtil.computeEffectiveColor(getContext(), str, R.color.countdown_ticker_default_text_color));
        int dimension = (int) (getResources().getDimension(R.dimen.countdown_clock_emoji_padding) / getResources().getDisplayMetrics().density);
        if (digit == 0 && zInflateViewForDigitHasSubstituteForZero && str2 != null && !str2.isEmpty()) {
            ImageUtils.loadImage(getContext(), str2, imageView, null, null, false);
            imageView.setPadding(dimension, 0, dimension, 0);
            textView.setVisibility(4);
            imageView.setVisibility(0);
        } else {
            textView.setVisibility(0);
            imageView.setVisibility(4);
        }
        viewInflate.setTag(String.valueOf(digit));
        return viewInflate;
    }

    private boolean inflateViewForDigitHasSubstituteForZero(Digit digitConfig) {
        if (digitConfig.getHasSubstituteForZero() != null) {
            return digitConfig.getHasSubstituteForZero().booleanValue();
        }
        return false;
    }

    private String inflateViewForDigitGetZeroImage(Digit digitConfig, int type, int dayType) {
        if (digitConfig.getZeroImages() == null) {
            return null;
        }
        if (type == 0 && dayType == 0) {
            return digitConfig.getZeroImages().getHundredsImage();
        }
        if (type == 0 || (type == 1 && dayType == 1)) {
            return digitConfig.getZeroImages().getTensImage();
        }
        if (type == 1 && dayType == 2) {
            return digitConfig.getZeroImages().getOnesImage();
        }
        return null;
    }

    private int[] splitNumberIntoNdigits(long number, int digits) {
        String[] strArrSplit = String.format("%0" + digits + "d", Long.valueOf(number)).split("(?<=.)");
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            iArr[i] = Integer.parseInt(strArrSplit[i]);
        }
        return iArr;
    }

    public void removeCallbacks() {
        this.timer.cancel();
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
            int days = (int) TimeUnit.MILLISECONDS.toDays(CountdownClockView.this.millisLeft);
            int hours = (int) (TimeUnit.MILLISECONDS.toHours(CountdownClockView.this.millisLeft) - TimeUnit.DAYS.toHours(TimeUnit.MILLISECONDS.toDays(CountdownClockView.this.millisLeft)));
            int minutes = (int) (TimeUnit.MILLISECONDS.toMinutes(CountdownClockView.this.millisLeft) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(CountdownClockView.this.millisLeft)));
            int seconds = (int) (TimeUnit.MILLISECONDS.toSeconds(CountdownClockView.this.millisLeft) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(CountdownClockView.this.millisLeft)));
            CountdownClockView.this.announceForAccessibility(CountdownClockView.this.getResources().getString(R.string.accessibility_countdown_clock, CountdownClockView.this.getResources().getQuantityString(R.plurals.days_number, days, Integer.valueOf(days)), CountdownClockView.this.getResources().getQuantityString(R.plurals.hours_number, hours, Integer.valueOf(hours)), CountdownClockView.this.getResources().getQuantityString(R.plurals.minutes_number, minutes, Integer.valueOf(minutes)), CountdownClockView.this.getResources().getQuantityString(R.plurals.seconds_number, seconds, Integer.valueOf(seconds))));
        }
    }
}
