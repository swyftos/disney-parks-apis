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
import androidx.core.view.r0;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.calendar.internal.DayModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.m;
import com.disney.wdpro.support.views.n;
import h70.i;
import h70.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DisneyCalendarView extends FrameLayout implements com.disney.wdpro.support.calendar.g, com.disney.wdpro.support.calendar.c {
    private static final int TOGGLE_INTERVAL = 600;
    private static final int TRANSITION_TIME = 200;
    private final View calendarContainer;
    private com.disney.wdpro.support.calendar.configurations.g configuration;
    private com.disney.wdpro.support.calendar.internal.c dayModeAdapter;
    private boolean dayModeOn;
    private final DayModeRecyclerView dayModeRecyclerView;
    private Animation fadeIn;
    private Animation fadeOut;
    private final ImageButton forwardButton;
    private final FrameLayout legendsContainer;
    private SimpleDateFormat monthFormatter;
    private final TextView monthHeader;
    private m monthModeAdapter;
    private final MonthModeRecyclerView monthModeRecyclerView;
    private final LinearLayout monthYearHeader;
    private f onEndOfCalendarDisplayedListener;
    private g onMonthChangedListener;
    private final ImageButton previousButton;
    private final LinearLayout rootLinearLayout;
    private final TextView secondaryHeader;
    private final ImageButton toggleButton;
    private boolean toggleModeOn;
    private SimpleDateFormat yearFormatter;
    private final TextView yearHeader;

    class a extends n {

        /* JADX INFO: renamed from: com.disney.wdpro.support.calendar.DisneyCalendarView$a$a, reason: collision with other inner class name */
        class AnimationAnimationListenerC0007a implements Animation.AnimationListener {
            AnimationAnimationListenerC0007a() {
            }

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
        }

        a(long j) {
            super(j);
        }

        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View view) {
            DisneyCalendarView disneyCalendarView = DisneyCalendarView.this;
            disneyCalendarView.dayModeOn = disneyCalendarView.monthModeRecyclerView.getVisibility() == 0;
            DisneyCalendarView.this.updateSwitchButtonState();
            DisneyCalendarView.this.smoothToggleCalendarMode(new AnimationAnimationListenerC0007a());
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ Animation.AnimationListener val$animationEndListener;

        class a implements Animation.AnimationListener {
            a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                b bVar = b.this;
                DisneyCalendarView.this.smoothShowRecyclerViews(bVar.val$animationEndListener);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        b(Animation.AnimationListener animationListener) {
            this.val$animationEndListener = animationListener;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DisneyCalendarView.this.smoothResizeContainer(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public interface c {
        void e(Calendar calendar);
    }

    public interface d {
        void a(Calendar calendar);

        void f(Calendar calendar, boolean z);

        Calendar getFirstVisibleDate();

        Calendar getSelectedDate();
    }

    public interface e {
        boolean onDateSelected(Calendar calendar, n70.c cVar);

        void onNonSelectableDateTapped();

        void onSelectionCleared();
    }

    public interface f {
        void a();
    }

    public interface g {
        void a(Calendar calendar);
    }

    public DisneyCalendarView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void announceModeChanged() {
        String string = getResources().getString(l.calendar_accessibility_mode_month);
        String string2 = getResources().getString(l.calendar_accessibility_mode_day);
        if (this.dayModeOn) {
            string = string2;
        }
        this.toggleButton.announceForAccessibility(com.disney.wdpro.commons.utils.m.c(getResources().getString(l.calendar_accessibility_mode_switch_announce), com.disney.wdpro.commons.utils.m.a(string)));
    }

    private void initAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.fadeIn = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.fadeOut = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
    }

    private void initializeCalendars() {
        TimeZone timeZone = this.configuration.getTimeZone();
        int firstDayOfWeek = this.configuration.getFirstDayOfWeek();
        n70.e eVar = new n70.e(com.disney.wdpro.support.calendar.d.f(this.configuration.getStartDate(), timeZone, firstDayOfWeek), com.disney.wdpro.support.calendar.d.f(this.configuration.getEndDate(), timeZone, firstDayOfWeek));
        this.configuration.getAdapter().bindDataObserver(this);
        if (this.configuration.getMonthCellViewAdapter() != null) {
            this.configuration.getMonthCellViewAdapter().bindDataObserver(this);
        }
        if (this.dayModeOn || this.toggleModeOn) {
            com.disney.wdpro.support.calendar.internal.c cVar = new com.disney.wdpro.support.calendar.internal.c(getContext(), eVar, this.configuration);
            this.dayModeAdapter = cVar;
            this.dayModeRecyclerView.j(cVar, this);
            if (this.configuration.getMainHeaderLabel() != null) {
                TextView textView = (TextView) findViewById(h70.g.calendar_day_mode_main_header);
                textView.setText(this.configuration.getMainHeaderLabel());
                textView.setVisibility(0);
                e0.w(textView, h70.m.CalendarMonthHeader);
                this.monthYearHeader.setGravity(8388613);
            }
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.secondaryHeader.setVisibility(this.configuration.hasMainHeader() ? 0 : 8);
            e0.w(this.secondaryHeader, this.configuration.getMainHeaderStyle());
            this.secondaryHeader.setText(this.configuration.getMainHeaderLabel());
            r0.n0(this.monthYearHeader, new com.disney.wdpro.support.calendar.internal.f(getContext(), this.monthModeRecyclerView, l.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.L(eVar, this, this.configuration, this.legendsContainer);
        }
        if (this.configuration.isPreviousForwardButtonOn() && !this.dayModeOn && !this.toggleModeOn) {
            r0.n0(this.monthYearHeader, new com.disney.wdpro.support.calendar.internal.f(getContext(), this.monthModeRecyclerView, l.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.L(eVar, this, this.configuration, this.legendsContainer);
            this.previousButton.setVisibility(0);
            this.forwardButton.setVisibility(0);
            this.previousButton.setEnabled(false);
            this.monthYearHeader.setGravity(17);
        }
        toggleCalendarMode();
    }

    private boolean isDateWithinRange(Calendar calendar) {
        Calendar calendarF = com.disney.wdpro.support.calendar.d.f(this.configuration.getStartDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        Calendar calendarF2 = com.disney.wdpro.support.calendar.d.f(this.configuration.getEndDate(), this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        return (calendarF.before(calendar) && calendarF2.after(calendar)) || calendarF.equals(calendar) || calendarF2.equals(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        this.monthModeRecyclerView.G(h70.g.action_previous_month);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        this.monthModeRecyclerView.G(h70.g.action_next_month);
    }

    private void notifyAdapterDataChange(boolean z) {
        if (z) {
            clearSelection(false);
        }
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.notifyDataSetChanged();
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.P();
        }
    }

    private void refreshHeaderFocus() {
        if (com.disney.wdpro.facility.flex.b.r(getContext()).w()) {
            this.monthYearHeader.sendAccessibilityEvent(8);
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
        int iL;
        int iL2;
        if (this.dayModeOn) {
            this.monthModeRecyclerView.setVisibility(8);
        } else {
            this.dayModeRecyclerView.setVisibility(8);
        }
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setInterpolator(new DecelerateInterpolator());
        View viewY = this.monthModeRecyclerView.y();
        if (this.dayModeOn) {
            iL2 = e0.l(viewY);
            iL = e0.l(this.dayModeRecyclerView);
        } else {
            int iL3 = e0.l(this.dayModeRecyclerView);
            iL = e0.l(viewY);
            iL2 = iL3;
        }
        com.disney.wdpro.support.anim.b bVar = new com.disney.wdpro.support.anim.b(this.calendarContainer, iL2, iL);
        bVar.setDuration(200L);
        animationSet.addAnimation(bVar);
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
    public void smoothToggleCalendarMode(Animation.AnimationListener animationListener) {
        smoothHideRecyclerViews(new b(animationListener));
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
        d dVar = z ? this.monthModeRecyclerView : this.dayModeRecyclerView;
        d dVar2 = z ? this.dayModeRecyclerView : this.monthModeRecyclerView;
        Calendar selectedDate = dVar.getSelectedDate();
        if (selectedDate != null) {
            dVar2.f(selectedDate, false);
        } else {
            dVar2.a(dVar.getFirstVisibleDate());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSwitchButtonState() {
        int i = this.dayModeOn ? h70.e.icon_calendar_month_mode : h70.e.icon_calendar_day_mode;
        String string = getResources().getString(l.calendar_accessibility_mode_month);
        String string2 = getResources().getString(l.calendar_accessibility_mode_day);
        this.toggleButton.setImageDrawable(e0.h(getContext(), i));
        if (this.dayModeOn) {
            string = string2;
        }
        this.toggleButton.setContentDescription(com.disney.wdpro.commons.utils.m.c(getResources().getString(l.calendar_accessibility_mode_switch), com.disney.wdpro.commons.utils.m.a(string)));
    }

    public void clearSelection(boolean z) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.J(z);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeAdapter.K(z);
        }
    }

    public void configure(com.disney.wdpro.support.calendar.configurations.g gVar) {
        this.configuration = gVar;
        Locale locale = gVar.getLocale();
        TimeZone timeZone = gVar.getTimeZone();
        this.monthHeader.setVisibility(gVar.hasMonthHeader() ? 0 : 8);
        e0.w(this.monthHeader, gVar.getMonthHeaderStyle());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(gVar.getMonthHeaderFormatId()), locale);
        this.monthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZone);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(gVar.getYearHeaderFormatId()), locale);
        this.yearFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZone);
        this.yearHeader.setVisibility(gVar.hasMonthHeader() ? 0 : 8);
        e0.w(this.yearHeader, gVar.getYearHeaderStyle());
        this.dayModeOn = gVar.isDayModeOn();
        boolean zIsToggleModeOn = gVar.isToggleModeOn();
        this.toggleModeOn = zIsToggleModeOn;
        this.toggleButton.setVisibility(zIsToggleModeOn ? 0 : 8);
        initAnimation();
        initializeCalendars();
        updateSwitchButtonState();
    }

    @Override // com.disney.wdpro.support.calendar.c
    public void onDataSetChange() {
        notifyAdapterDataChange(this.configuration.isClearCalendarSelectionEnabled());
    }

    @Override // com.disney.wdpro.support.calendar.g
    public void onMonthChanged(Calendar calendar) {
        if (calendar == null) {
            f fVar = this.onEndOfCalendarDisplayedListener;
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        String str = this.monthFormatter.format(calendar.getTime());
        String str2 = this.yearFormatter.format(calendar.getTime());
        if (!str2.contentEquals(this.yearHeader.getText())) {
            this.yearHeader.setText(str2);
        }
        if (!str.contentEquals(this.monthHeader.getText())) {
            this.monthHeader.setText(str);
            refreshHeaderFocus();
        }
        g gVar = this.onMonthChangedListener;
        if (gVar != null) {
            gVar.a(calendar);
        }
        if (!this.configuration.isPreviousForwardButtonOn() || this.dayModeOn || this.toggleModeOn) {
            return;
        }
        ImageButton imageButton = this.previousButton;
        MonthModeRecyclerView monthModeRecyclerView = this.monthModeRecyclerView;
        imageButton.setEnabled(!monthModeRecyclerView.A(monthModeRecyclerView.y()));
        ImageButton imageButton2 = this.forwardButton;
        MonthModeRecyclerView monthModeRecyclerView2 = this.monthModeRecyclerView;
        imageButton2.setEnabled(!monthModeRecyclerView2.k(monthModeRecyclerView2.y()));
    }

    public void setEndDate(Calendar calendar) {
        clearSelection(false);
        this.configuration.setEndDate(calendar);
        TimeZone timeZone = this.configuration.getTimeZone();
        int firstDayOfWeek = this.configuration.getFirstDayOfWeek();
        this.monthModeAdapter = this.monthModeRecyclerView.L(new n70.e(com.disney.wdpro.support.calendar.d.f(this.configuration.getStartDate(), timeZone, firstDayOfWeek), com.disney.wdpro.support.calendar.d.f(this.configuration.getEndDate(), timeZone, firstDayOfWeek)), this, this.configuration, this.legendsContainer);
        this.monthModeRecyclerView.M();
    }

    public void setOnDateSelectedListener(e eVar) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.T(eVar);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.setOnDateSelectedListener(eVar);
        }
    }

    public void setOnEndOfCalendarDisplayedListener(f fVar) {
        this.onEndOfCalendarDisplayedListener = fVar;
    }

    public void setOnMonthChangedListener(g gVar) {
        this.onMonthChangedListener = gVar;
    }

    public void setRootLayoutPadding(int i, int i2, int i3, int i4) {
        this.rootLinearLayout.setPadding(i, i2, i3, i4);
    }

    public void setSelectedDate(Calendar calendar) {
        Calendar calendarF = com.disney.wdpro.support.calendar.d.f(calendar, this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        if (isDateWithinRange(calendarF)) {
            (this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView).f(calendarF, true);
        }
    }

    public void updateSelectedDate(Calendar calendar) {
        Calendar calendarF = com.disney.wdpro.support.calendar.d.f(calendar, this.configuration.getTimeZone(), this.configuration.getFirstDayOfWeek());
        if (isDateWithinRange(calendarF)) {
            c cVar = this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView;
            if (cVar != null) {
                cVar.e(calendarF);
            }
        }
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.dayModeOn = false;
        this.toggleModeOn = false;
        LayoutInflater.from(getContext()).inflate(i.disney_calendar_view, this);
        this.rootLinearLayout = (LinearLayout) findViewById(h70.g.lin_root_calendar_container);
        this.monthHeader = (TextView) findViewById(h70.g.calendar_month_header);
        this.yearHeader = (TextView) findViewById(h70.g.calendar_year_header);
        this.secondaryHeader = (TextView) findViewById(h70.g.calendar_secondary_header);
        this.monthModeRecyclerView = (MonthModeRecyclerView) findViewById(h70.g.calendar_month_mode_recycler);
        this.dayModeRecyclerView = (DayModeRecyclerView) findViewById(h70.g.calendar_day_mode_recycler);
        this.legendsContainer = (FrameLayout) findViewById(h70.g.calendar_legends_container);
        this.monthYearHeader = (LinearLayout) findViewById(h70.g.calendar_month_year_header);
        this.calendarContainer = findViewById(h70.g.calendar_container);
        ImageButton imageButton = (ImageButton) findViewById(h70.g.calendar_mode_toggle);
        this.toggleButton = imageButton;
        imageButton.setOnClickListener(new a(600L));
        ImageButton imageButton2 = (ImageButton) findViewById(h70.g.calender_previous_btn);
        this.previousButton = imageButton2;
        ImageButton imageButton3 = (ImageButton) findViewById(h70.g.calender_forward_btn);
        this.forwardButton = imageButton3;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(com.disney.wdpro.commons.utils.m.a(getResources().getString(l.calendar_accessibility_previous_month))).f(getResources().getString(l.accessibility_button_suffix));
        imageButton2.setContentDescription(dVar.toString());
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(context);
        dVar2.f(com.disney.wdpro.commons.utils.m.a(getResources().getString(l.calendar_accessibility_next_month))).f(getResources().getString(l.accessibility_button_suffix));
        imageButton3.setContentDescription(dVar2.toString());
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(view);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.calendar.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$1(view);
            }
        });
    }

    public void clearSelection() {
        clearSelection(true);
    }
}
