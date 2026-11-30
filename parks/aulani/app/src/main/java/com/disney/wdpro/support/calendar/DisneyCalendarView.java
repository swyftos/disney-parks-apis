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
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.anim.ResizeHeightAnimation;
import com.disney.wdpro.support.calendar.configurations.CalendarConfiguration;
import com.disney.wdpro.support.calendar.internal.DayModeAdapter;
import com.disney.wdpro.support.calendar.internal.DayModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.HeaderAccessibilityDelegate;
import com.disney.wdpro.support.calendar.internal.MonthModeAdapter;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;
import com.disney.wdpro.support.calendar.model.CalendarCategoryInformation;
import com.disney.wdpro.support.calendar.model.DateRange;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyCalendarView extends FrameLayout implements OnMonthChangeListener, DataObserver {
    private static final int TOGGLE_INTERVAL = 600;
    private static final int TRANSITION_TIME = 200;
    private final View calendarContainer;
    private CalendarConfiguration configuration;
    private DayModeAdapter dayModeAdapter;
    private boolean dayModeOn;
    private final DayModeRecyclerView dayModeRecyclerView;
    private Animation fadeIn;
    private Animation fadeOut;
    private final ImageButton forwardButton;
    private final FrameLayout legendsContainer;
    private SimpleDateFormat monthFormatter;
    private final TextView monthHeader;
    private MonthModeAdapter monthModeAdapter;
    private final MonthModeRecyclerView monthModeRecyclerView;
    private final LinearLayout monthYearHeader;
    private OnEndOfCalendarDisplayedListener onEndOfCalendarDisplayedListener;
    private OnMonthChangedListener onMonthChangedListener;
    private final ImageButton previousButton;
    private final LinearLayout rootLinearLayout;
    private final TextView secondaryHeader;
    private final ImageButton toggleButton;
    private boolean toggleModeOn;
    private SimpleDateFormat yearFormatter;
    private final TextView yearHeader;

    public interface CalendarDaySelectorHandler {
        void markDateOnCalendar(Calendar selectedDate);
    }

    public interface CalendarModeSelectionHandler {
        Calendar getFirstVisibleDate();

        Calendar getSelectedDate();

        void scrollToDate(Calendar date);

        void setSelectedDate(Calendar selectedDate, boolean callOnDateSelectedListener);
    }

    public interface OnDateSelectedListener {
        boolean onDateSelected(Calendar calendar, CalendarCategoryInformation calendarCategoryInformation);

        void onNonSelectableDateTapped();

        void onSelectionCleared();
    }

    public interface OnEndOfCalendarDisplayedListener {
        void onEndOfCalendarDisplayed();
    }

    public interface OnMonthChangedListener {
        void onChangedMonth(Calendar currentDate);
    }

    public DisneyCalendarView(Context context) {
        this(context, null);
    }

    public DisneyCalendarView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DisneyCalendarView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, 0);
        this.dayModeOn = false;
        this.toggleModeOn = false;
        LayoutInflater.from(getContext()).inflate(R.layout.disney_calendar_view, this);
        this.rootLinearLayout = (LinearLayout) findViewById(R.id.lin_root_calendar_container);
        this.monthHeader = (TextView) findViewById(R.id.calendar_month_header);
        this.yearHeader = (TextView) findViewById(R.id.calendar_year_header);
        this.secondaryHeader = (TextView) findViewById(R.id.calendar_secondary_header);
        this.monthModeRecyclerView = (MonthModeRecyclerView) findViewById(R.id.calendar_month_mode_recycler);
        this.dayModeRecyclerView = (DayModeRecyclerView) findViewById(R.id.calendar_day_mode_recycler);
        this.legendsContainer = (FrameLayout) findViewById(R.id.calendar_legends_container);
        this.monthYearHeader = (LinearLayout) findViewById(R.id.calendar_month_year_header);
        this.calendarContainer = findViewById(R.id.calendar_container);
        ImageButton imageButton = (ImageButton) findViewById(R.id.calendar_mode_toggle);
        this.toggleButton = imageButton;
        imageButton.setOnClickListener(new DebouncedOnClickListener(600L) { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                DisneyCalendarView disneyCalendarView = DisneyCalendarView.this;
                disneyCalendarView.dayModeOn = disneyCalendarView.monthModeRecyclerView.getVisibility() == 0;
                DisneyCalendarView.this.updateSwitchButtonState();
                DisneyCalendarView.this.smoothToggleCalendarMode(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        DisneyCalendarView.this.toggleCalendarMode();
                        DisneyCalendarView.this.transferSelectedDate();
                        DisneyCalendarView.this.announceModeChanged();
                    }
                });
            }
        });
        ImageButton imageButton2 = (ImageButton) findViewById(R.id.calender_previous_btn);
        this.previousButton = imageButton2;
        ImageButton imageButton3 = (ImageButton) findViewById(R.id.calender_forward_btn);
        this.forwardButton = imageButton3;
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        contentDescriptionBuilder.append(getResources().getString(R.string.calendar_accessibility_previous_month)).append(getResources().getString(R.string.accessibility_button_suffix));
        imageButton2.setContentDescription(contentDescriptionBuilder.toString());
        ContentDescriptionBuilder contentDescriptionBuilder2 = new ContentDescriptionBuilder(context);
        contentDescriptionBuilder2.append(getResources().getString(R.string.calendar_accessibility_next_month)).append(getResources().getString(R.string.accessibility_button_suffix));
        imageButton3.setContentDescription(contentDescriptionBuilder2.toString());
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m32x72dd5403(view);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m33x8cf8d2a2(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$new$0$com-disney-wdpro-support-calendar-DisneyCalendarView, reason: not valid java name */
    /* synthetic */ void m32x72dd5403(View view) {
        this.monthModeRecyclerView.performSmoothScrollAction(R.id.action_previous_month);
    }

    /* JADX INFO: renamed from: lambda$new$1$com-disney-wdpro-support-calendar-DisneyCalendarView, reason: not valid java name */
    /* synthetic */ void m33x8cf8d2a2(View view) {
        this.monthModeRecyclerView.performSmoothScrollAction(R.id.action_next_month);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceModeChanged() {
        this.toggleButton.announceForAccessibility(getResources().getString(R.string.calendar_accessibility_mode_switch_announce, getResources().getString(this.dayModeOn ? R.string.calendar_accessibility_mode_day : R.string.calendar_accessibility_mode_month)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSwitchButtonState() {
        this.toggleButton.setImageDrawable(ViewUtil.getDrawable(getContext(), this.dayModeOn ? R.drawable.icon_calendar_month_mode : R.drawable.icon_calendar_day_mode));
        this.toggleButton.setContentDescription(getResources().getString(R.string.calendar_accessibility_mode_switch, getResources().getString(this.dayModeOn ? R.string.calendar_accessibility_mode_month : R.string.calendar_accessibility_mode_day)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transferSelectedDate() {
        boolean z = this.dayModeOn;
        CalendarModeSelectionHandler calendarModeSelectionHandler = z ? this.monthModeRecyclerView : this.dayModeRecyclerView;
        CalendarModeSelectionHandler calendarModeSelectionHandler2 = z ? this.dayModeRecyclerView : this.monthModeRecyclerView;
        Calendar selectedDate = calendarModeSelectionHandler.getSelectedDate();
        if (selectedDate != null) {
            calendarModeSelectionHandler2.setSelectedDate(selectedDate, false);
        } else {
            calendarModeSelectionHandler2.scrollToDate(calendarModeSelectionHandler.getFirstVisibleDate());
        }
    }

    private void initAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.fadeIn = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.fadeOut = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleCalendarMode() {
        if (this.dayModeOn) {
            this.dayModeRecyclerView.setVisibility(0);
            this.dayModeAdapter.notifyDataSetChanged();
            this.monthModeRecyclerView.setVisibility(8);
        } else {
            this.monthModeRecyclerView.setVisibility(0);
            this.dayModeRecyclerView.setVisibility(8);
        }
    }

    private void smoothHideRecyclerViews(Animation.AnimationListener animationEndListener) {
        this.fadeOut.setAnimationListener(animationEndListener);
        if (this.dayModeOn) {
            this.monthModeRecyclerView.startAnimation(this.fadeOut);
        } else {
            this.dayModeRecyclerView.startAnimation(this.fadeOut);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothResizeContainer(Animation.AnimationListener animationEndListener) {
        int realHeight;
        int realHeight2;
        if (this.dayModeOn) {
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
        animationSet.setAnimationListener(animationEndListener);
        this.calendarContainer.startAnimation(animationSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothShowRecyclerViews(Animation.AnimationListener animationEndListener) {
        if (this.dayModeOn) {
            this.dayModeRecyclerView.setVisibility(4);
            this.dayModeRecyclerView.startAnimation(this.fadeIn);
        } else {
            this.monthModeRecyclerView.setVisibility(4);
            this.monthModeRecyclerView.startAnimation(this.fadeIn);
        }
        this.fadeIn.setAnimationListener(animationEndListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothToggleCalendarMode(final Animation.AnimationListener animationEndListener) {
        smoothHideRecyclerViews(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                DisneyCalendarView.this.smoothResizeContainer(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.calendar.DisneyCalendarView.2.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation2) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation2) {
                        DisneyCalendarView.this.smoothShowRecyclerViews(animationEndListener);
                    }
                });
            }
        });
    }

    private void initializeCalendars() {
        TimeZone timeZone = this.configuration.getTimeZone();
        int firstDayOfWeek = this.configuration.getFirstDayOfWeek();
        DateRange dateRange = new DateRange(DisneyCalendarUtils.sanitizeDate(this.configuration.getStartDate(), timeZone, firstDayOfWeek), DisneyCalendarUtils.sanitizeDate(this.configuration.getEndDate(), timeZone, firstDayOfWeek));
        this.configuration.getAdapter().bindDataObserver(this);
        if (this.configuration.getMonthCellViewAdapter() != null) {
            this.configuration.getMonthCellViewAdapter().bindDataObserver(this);
        }
        if (this.dayModeOn || this.toggleModeOn) {
            DayModeAdapter dayModeAdapter = new DayModeAdapter(getContext(), dateRange, this.configuration);
            this.dayModeAdapter = dayModeAdapter;
            this.dayModeRecyclerView.init(dayModeAdapter, this);
            if (this.configuration.getMainHeaderLabel() != null) {
                TextView textView = (TextView) findViewById(R.id.calendar_day_mode_main_header);
                textView.setText(this.configuration.getMainHeaderLabel());
                textView.setVisibility(0);
                ViewUtil.setTextAppearance(textView, R.style.CalendarMonthHeader);
                this.monthYearHeader.setGravity(8388613);
            }
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.secondaryHeader.setVisibility(this.configuration.hasMainHeader() ? 0 : 8);
            ViewUtil.setTextAppearance(this.secondaryHeader, this.configuration.getMainHeaderStyle());
            this.secondaryHeader.setText(this.configuration.getMainHeaderLabel());
            ViewCompat.setAccessibilityDelegate(this.monthYearHeader, new HeaderAccessibilityDelegate(getContext(), this.monthModeRecyclerView, R.string.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.setUpAdapter(dateRange, this, this.configuration, this.legendsContainer);
        }
        if (this.configuration.isPreviousForwardButtonOn() && !this.dayModeOn && !this.toggleModeOn) {
            ViewCompat.setAccessibilityDelegate(this.monthYearHeader, new HeaderAccessibilityDelegate(getContext(), this.monthModeRecyclerView, R.string.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.setUpAdapter(dateRange, this, this.configuration, this.legendsContainer);
            this.previousButton.setVisibility(0);
            this.forwardButton.setVisibility(0);
            this.previousButton.setEnabled(false);
            this.monthYearHeader.setGravity(17);
        }
        toggleCalendarMode();
    }

    private void notifyAdapterDataChange(boolean clearSelection) {
        if (clearSelection) {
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
        if (AccessibilityUtil.getInstance(getContext()).isVoiceOverEnabled()) {
            this.monthYearHeader.sendAccessibilityEvent(8);
            this.monthYearHeader.sendAccessibilityEvent(DecoderReuseEvaluation.DISCARD_REASON_AUDIO_BYPASS_POSSIBLE);
        }
    }

    public void configure(CalendarConfiguration configuration) {
        this.configuration = configuration;
        Locale locale = configuration.getLocale();
        TimeZone timeZone = configuration.getTimeZone();
        this.monthHeader.setVisibility(configuration.hasMonthHeader() ? 0 : 8);
        ViewUtil.setTextAppearance(this.monthHeader, configuration.getMonthHeaderStyle());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(configuration.getMonthHeaderFormatId()), locale);
        this.monthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(configuration.getYearHeaderFormatId()), locale);
        this.yearFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        this.yearHeader.setVisibility(configuration.hasMonthHeader() ? 0 : 8);
        ViewUtil.setTextAppearance(this.yearHeader, configuration.getYearHeaderStyle());
        this.dayModeOn = configuration.isDayModeOn();
        boolean zIsToggleModeOn = configuration.isToggleModeOn();
        this.toggleModeOn = zIsToggleModeOn;
        this.toggleButton.setVisibility(zIsToggleModeOn ? 0 : 8);
        initAnimation();
        initializeCalendars();
        updateSwitchButtonState();
    }

    @Override // com.disney.wdpro.support.calendar.OnMonthChangeListener
    public void onMonthChanged(Calendar currentDate) {
        if (currentDate != null) {
            String str = this.monthFormatter.format(currentDate.getTime());
            String str2 = this.yearFormatter.format(currentDate.getTime());
            if (!str2.contentEquals(this.yearHeader.getText())) {
                this.yearHeader.setText(str2);
            }
            if (!str.contentEquals(this.monthHeader.getText())) {
                this.monthHeader.setText(str);
                refreshHeaderFocus();
            }
            OnMonthChangedListener onMonthChangedListener = this.onMonthChangedListener;
            if (onMonthChangedListener != null) {
                onMonthChangedListener.onChangedMonth(currentDate);
            }
            if (!this.configuration.isPreviousForwardButtonOn() || this.dayModeOn || this.toggleModeOn) {
                return;
            }
            ImageButton imageButton = this.previousButton;
            MonthModeRecyclerView monthModeRecyclerView = this.monthModeRecyclerView;
            imageButton.setEnabled(!monthModeRecyclerView.isFirstChild(monthModeRecyclerView.findSelectedView()));
            ImageButton imageButton2 = this.forwardButton;
            MonthModeRecyclerView monthModeRecyclerView2 = this.monthModeRecyclerView;
            imageButton2.setEnabled(!monthModeRecyclerView2.isLastChild(monthModeRecyclerView2.findSelectedView()));
            return;
        }
        OnEndOfCalendarDisplayedListener onEndOfCalendarDisplayedListener = this.onEndOfCalendarDisplayedListener;
        if (onEndOfCalendarDisplayedListener != null) {
            onEndOfCalendarDisplayedListener.onEndOfCalendarDisplayed();
        }
    }

    @Override // com.disney.wdpro.support.calendar.DataObserver
    public void onDataSetChange() {
        notifyAdapterDataChange(this.configuration.isClearCalendarSelectionEnabled());
    }

    private boolean isDateWithinRange(Calendar date) {
        Calendar calendarSanitizeDate = DisneyCalendarUtils.sanitizeDate(this.configuration.getStartDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        Calendar calendarSanitizeDate2 = DisneyCalendarUtils.sanitizeDate(this.configuration.getEndDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        return (calendarSanitizeDate.before(date) && calendarSanitizeDate2.after(date)) || calendarSanitizeDate.equals(date) || calendarSanitizeDate2.equals(date);
    }

    public void setSelectedDate(Calendar selectedDate) {
        Calendar calendarSanitizeDate = DisneyCalendarUtils.sanitizeDate(selectedDate, this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        if (isDateWithinRange(calendarSanitizeDate)) {
            (this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView).setSelectedDate(calendarSanitizeDate, true);
        }
    }

    public void updateSelectedDate(Calendar selectedDate) {
        Calendar calendarSanitizeDate = DisneyCalendarUtils.sanitizeDate(selectedDate, this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        if (isDateWithinRange(calendarSanitizeDate)) {
            CalendarDaySelectorHandler calendarDaySelectorHandler = this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView;
            if (calendarDaySelectorHandler instanceof CalendarDaySelectorHandler) {
                calendarDaySelectorHandler.markDateOnCalendar(calendarSanitizeDate);
            }
        }
    }

    public void clearSelection(boolean shouldNotifyDataSetChanged) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.clearSelection(shouldNotifyDataSetChanged);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeAdapter.clearSelection(shouldNotifyDataSetChanged);
        }
    }

    public void clearSelection() {
        clearSelection(true);
    }

    public void setOnDateSelectedListener(OnDateSelectedListener onDateSelectedListener) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.setOnDateSelectedListener(onDateSelectedListener);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.setOnDateSelectedListener(onDateSelectedListener);
        }
    }

    public void setOnMonthChangedListener(OnMonthChangedListener onMonthChangedListener) {
        this.onMonthChangedListener = onMonthChangedListener;
    }

    public void setOnEndOfCalendarDisplayedListener(OnEndOfCalendarDisplayedListener onEndOfCalendarDisplayedListener) {
        this.onEndOfCalendarDisplayedListener = onEndOfCalendarDisplayedListener;
    }

    public void setEndDate(Calendar endDate) {
        clearSelection(false);
        this.configuration.setEndDate(endDate);
        TimeZone timeZone = this.configuration.getTimeZone();
        int firstDayOfWeek = this.configuration.getFirstDayOfWeek();
        this.monthModeAdapter = this.monthModeRecyclerView.setUpAdapter(new DateRange(DisneyCalendarUtils.sanitizeDate(this.configuration.getStartDate(), timeZone, firstDayOfWeek), DisneyCalendarUtils.sanitizeDate(this.configuration.getEndDate(), timeZone, firstDayOfWeek)), this, this.configuration, this.legendsContainer);
        this.monthModeRecyclerView.smoothAdjustComponentHeight();
    }

    public void setRootLayoutPadding(int left, int top, int right, int bottom) {
        this.rootLinearLayout.setPadding(left, top, right, bottom);
    }
}
