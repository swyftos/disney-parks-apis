package com.disney.wdpro.support.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.anim.ResizeHeightAnimation;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.internal.DayModeAdapter;
import com.disney.wdpro.support.calendar.internal.DayModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.HeaderAccessibilityDelegate;
import com.disney.wdpro.support.calendar.internal.MonthModeAdapter;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyCalendarView extends FrameLayout implements OnMonthChangeListener, CalendarCategoryAdapter.DataObserver {
    private static final int TRANSITION_TIME = 200;
    private static int debounceInterval;
    private final View calendarContainer;
    private CalendarConfiguration configuration;
    private DayModeAdapter dayModeAdapter;
    private boolean dayModeOn;
    private final DayModeRecyclerView dayModeRecyclerView;
    private Animation fadeIn;
    private Animation fadeOut;
    private final FrameLayout legendsContainer;
    private SimpleDateFormat monthFormatter;
    private final TextView monthHeader;
    private MonthModeAdapter monthModeAdapter;
    private final MonthModeRecyclerView monthModeRecyclerView;
    private View monthYearHeader;
    private final TextView secondaryHeader;
    private final TextView toggleButton;
    private boolean toggleModeOn;
    private SimpleDateFormat yearFormatter;
    private final TextView yearHeader;

    public interface CalendarModeSelectionHandler {
        Calendar getFirstVisibleDate();

        Calendar getSelectedDate();

        void scrollToDate(Calendar calendar);

        void setSelectedDate(Calendar calendar, boolean z);
    }

    public interface OnDateSelectedListener {
        boolean onDateSelected(Calendar calendar, CalendarCategoryInformation calendarCategoryInformation);

        void onNonSelectableDateTapped();

        void onSelectionCleared();
    }

    public DisneyCalendarView(Context context) {
        this(context, null);
        initBounceInterval(context);
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        initBounceInterval(context);
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.dayModeOn = false;
        this.toggleModeOn = false;
        initBounceInterval(context);
        LayoutInflater.from(getContext()).inflate(R.layout.calendar_view, this);
        this.monthHeader = (TextView) findViewById(R.id.calendar_month_header);
        this.yearHeader = (TextView) findViewById(R.id.calendar_year_header);
        this.secondaryHeader = (TextView) findViewById(R.id.calendar_secondary_header);
        this.monthModeRecyclerView = (MonthModeRecyclerView) findViewById(R.id.calendar_month_mode_recycler);
        this.dayModeRecyclerView = (DayModeRecyclerView) findViewById(R.id.calendar_day_mode_recycler);
        this.legendsContainer = (FrameLayout) findViewById(R.id.calendar_legends_container);
        this.monthYearHeader = findViewById(R.id.calendar_month_year_header);
        this.calendarContainer = findViewById(R.id.calendar_container);
        TextView textView = (TextView) findViewById(R.id.calendar_mode_toggle);
        this.toggleButton = textView;
        textView.setOnClickListener(new DebouncedOnClickListener(debounceInterval) { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                DisneyCalendarView disneyCalendarView = DisneyCalendarView.this;
                disneyCalendarView.dayModeOn = disneyCalendarView.monthModeRecyclerView.getVisibility() == 0;
                DisneyCalendarView.this.updateSwitchButtonState();
                DisneyCalendarView.this.smoothToggleCalendarMode(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        DisneyCalendarView.this.toggleCalendarMode();
                        DisneyCalendarView.this.transferSelectedDate();
                        DisneyCalendarView.this.announceModeChanged();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceModeChanged() {
        this.toggleButton.announceForAccessibility(getResources().getString(R.string.calendar_accessibility_mode_switch_announce, getResources().getString(this.dayModeOn ? R.string.calendar_accessibility_mode_day : R.string.calendar_accessibility_mode_month)));
    }

    private void initAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.fadeIn = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.fadeOut = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
    }

    private void initBounceInterval(Context context) {
        debounceInterval = context.getResources().getInteger(R.integer.debounce_interval);
    }

    private void initializeCalendars() {
        TimeZone timeZone = this.configuration.getTimeZone();
        int firstDayOfWeek = this.configuration.getFirstDayOfWeek();
        DateRange dateRange = new DateRange(DisneyCalendarUtils.sanitizeDate(this.configuration.getStartDate(), timeZone, firstDayOfWeek), DisneyCalendarUtils.sanitizeDate(this.configuration.getEndDate(), timeZone, firstDayOfWeek));
        this.configuration.getAdapter().bindDataObserver(this);
        if (this.dayModeOn || this.toggleModeOn) {
            DayModeAdapter dayModeAdapter = new DayModeAdapter(getContext(), dateRange, this.configuration);
            this.dayModeAdapter = dayModeAdapter;
            this.dayModeRecyclerView.init(dayModeAdapter, this);
            if (this.configuration.getMainHeaderLabel() != null) {
                TextView textView = (TextView) findViewById(R.id.calendar_day_mode_main_header);
                textView.setText(this.configuration.getMainHeaderLabel());
                textView.setVisibility(0);
                ViewUtil.setTextAppearance(textView, R.style.CalendarMonthHeader);
                ((LinearLayout) this.monthYearHeader).setGravity(8388613);
            }
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.secondaryHeader.setVisibility(this.configuration.hasMainHeader() ? 0 : 8);
            ViewUtil.setTextAppearance(this.secondaryHeader, this.configuration.getMainHeaderStyle());
            this.secondaryHeader.setText(this.configuration.getMainHeaderLabel());
            ViewCompat.setAccessibilityDelegate(this.monthYearHeader, new HeaderAccessibilityDelegate(getContext(), this.monthModeRecyclerView, R.string.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.setUpAdapter(dateRange, this, this.configuration, this.legendsContainer);
        }
        toggleCalendarMode();
    }

    private boolean isDateWithinRange(Calendar calendar) {
        Calendar calendarSanitizeDate = DisneyCalendarUtils.sanitizeDate(this.configuration.getStartDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        Calendar calendarSanitizeDate2 = DisneyCalendarUtils.sanitizeDate(this.configuration.getEndDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        return (calendarSanitizeDate.before(calendar) && calendarSanitizeDate2.after(calendar)) || calendarSanitizeDate.equals(calendar) || calendarSanitizeDate2.equals(calendar);
    }

    private void notifyAdapterDataChange(boolean z) {
        if (z) {
            clearSelection(false);
        }
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.notifyDataSetChanged();
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.updateStyles();
        }
    }

    private void refreshHeaderFocus() {
        if (this.monthYearHeader.isAccessibilityFocused()) {
            this.monthYearHeader.sendAccessibilityEvent(32768);
        }
    }

    private void smoothHideRecyclerViews(Animation.AnimationListener animationListener) {
        this.fadeOut.setAnimationListener(animationListener);
        if (this.dayModeOn) {
            this.monthModeRecyclerView.startAnimation(this.fadeOut);
        } else {
            this.dayModeRecyclerView.startAnimation(this.fadeOut);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothResizeContainer(Animation.AnimationListener animationListener) {
        int realHeight;
        int realHeight2;
        if (this.dayModeOn) {
            this.monthModeRecyclerView.removeAllViews();
            this.monthModeRecyclerView.setVisibility(8);
        } else {
            this.dayModeRecyclerView.setVisibility(8);
        }
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setInterpolator(new DecelerateInterpolator());
        View viewFindSelectedView = this.monthModeRecyclerView.findSelectedView();
        if (this.dayModeOn) {
            realHeight2 = ViewUtil.getRealHeight(viewFindSelectedView);
            realHeight = ViewUtil.getRealHeight(this.dayModeRecyclerView);
        } else {
            int realHeight3 = ViewUtil.getRealHeight(this.dayModeRecyclerView);
            realHeight = ViewUtil.getRealHeight(viewFindSelectedView);
            realHeight2 = realHeight3;
        }
        ResizeHeightAnimation resizeHeightAnimation = new ResizeHeightAnimation(this.calendarContainer, realHeight2, realHeight);
        resizeHeightAnimation.setDuration(200L);
        animationSet.addAnimation(resizeHeightAnimation);
        animationSet.setAnimationListener(animationListener);
        this.calendarContainer.startAnimation(animationSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothShowRecyclerViews(Animation.AnimationListener animationListener) {
        if (this.dayModeOn) {
            this.dayModeRecyclerView.setVisibility(4);
            this.dayModeRecyclerView.startAnimation(this.fadeIn);
        } else {
            this.monthModeRecyclerView.setVisibility(4);
            this.monthModeRecyclerView.startAnimation(this.fadeIn);
        }
        this.fadeIn.setAnimationListener(animationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothToggleCalendarMode(final Animation.AnimationListener animationListener) {
        smoothHideRecyclerViews(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                DisneyCalendarView.this.smoothResizeContainer(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.2.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        DisneyCalendarView.this.smoothShowRecyclerViews(animationListener);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                    }
                });
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleCalendarMode() {
        if (!this.dayModeOn) {
            this.monthModeRecyclerView.setVisibility(0);
            this.dayModeRecyclerView.setVisibility(8);
        } else {
            this.dayModeRecyclerView.setVisibility(0);
            this.dayModeAdapter.notifyDataSetChanged();
            this.monthModeRecyclerView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transferSelectedDate() {
        boolean z = this.dayModeOn;
        CalendarModeSelectionHandler calendarModeSelectionHandler = z ? this.monthModeRecyclerView : this.dayModeRecyclerView;
        CalendarModeSelectionHandler calendarModeSelectionHandler2 = z ? this.dayModeRecyclerView : this.monthModeRecyclerView;
        Calendar selectedDate = calendarModeSelectionHandler.getSelectedDate();
        if (selectedDate == null) {
            calendarModeSelectionHandler2.scrollToDate(calendarModeSelectionHandler.getFirstVisibleDate());
            return;
        }
        if (this.dayModeOn) {
            this.dayModeRecyclerView.setUpdateDateNeeded(true);
        }
        calendarModeSelectionHandler2.setSelectedDate(selectedDate, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSwitchButtonState() {
        this.toggleButton.setText(this.dayModeOn ? R.string.icon_calendar_month : R.string.icon_calendar_day_view);
        this.toggleButton.setContentDescription(getResources().getString(R.string.calendar_accessibility_mode_switch, getResources().getString(this.dayModeOn ? R.string.calendar_accessibility_mode_month : R.string.calendar_accessibility_mode_day)));
    }

    public void clearSelection() {
        clearSelection(true);
    }

    public void clearSelection(boolean z) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.clearSelection(z);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeAdapter.clearSelection(z);
        }
    }

    public void configure(CalendarConfiguration calendarConfiguration) {
        this.configuration = calendarConfiguration;
        Locale locale = calendarConfiguration.getLocale();
        TimeZone timeZone = calendarConfiguration.getTimeZone();
        this.monthHeader.setVisibility(calendarConfiguration.hasMonthHeader() ? 0 : 8);
        ViewUtil.setTextAppearance(this.monthHeader, calendarConfiguration.getMonthHeaderStyle());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(calendarConfiguration.getMonthHeaderFormatId()), locale);
        this.monthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(calendarConfiguration.getYearHeaderFormatId()), locale);
        this.yearFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        this.yearHeader.setVisibility(calendarConfiguration.hasMonthHeader() ? 0 : 8);
        ViewUtil.setTextAppearance(this.yearHeader, calendarConfiguration.getYearHeaderStyle());
        this.dayModeOn = calendarConfiguration.isDayModeOn();
        boolean zIsToggleModeOn = calendarConfiguration.isToggleModeOn();
        this.toggleModeOn = zIsToggleModeOn;
        this.toggleButton.setVisibility(zIsToggleModeOn ? 0 : 8);
        initAnimation();
        initializeCalendars();
        updateSwitchButtonState();
    }

    @Override // com.disney.wdpro.support.calendar.CalendarCategoryAdapter.DataObserver
    public void onDataSetChange() {
        notifyAdapterDataChange(true);
    }

    @Override // com.disney.wdpro.support.calendar.OnMonthChangeListener
    public void onMonthChanged(Calendar calendar) {
        if (calendar != null) {
            this.monthHeader.setText(this.monthFormatter.format(calendar.getTime()));
            this.yearHeader.setText(this.yearFormatter.format(calendar.getTime()));
            refreshHeaderFocus();
        }
    }

    public void setOnDateSelectedListener(OnDateSelectedListener onDateSelectedListener) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.setOnDateSelectedListener(onDateSelectedListener);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.setOnDateSelectedListener(onDateSelectedListener);
        }
    }

    public void setSelectedDate(Calendar calendar) {
        Calendar calendarSanitizeDate = DisneyCalendarUtils.sanitizeDate(calendar, this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        if (isDateWithinRange(calendarSanitizeDate)) {
            (this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView).setSelectedDate(calendarSanitizeDate, true);
        }
    }
}
