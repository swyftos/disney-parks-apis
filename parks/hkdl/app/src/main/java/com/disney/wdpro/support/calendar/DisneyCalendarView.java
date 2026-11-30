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
import androidx.core.view.q0;
import bp.m;
import com.disney.wdpro.support.calendar.internal.DayModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView;
import com.disney.wdpro.support.calendar.internal.i;
import com.disney.wdpro.support.views.n;
import j70.l;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DisneyCalendarView extends FrameLayout implements t70.f, t70.b {
    private final View calendarContainer;
    private u70.c configuration;
    private com.disney.wdpro.support.calendar.internal.c dayModeAdapter;
    private boolean dayModeOn;
    private final DayModeRecyclerView dayModeRecyclerView;
    private Animation fadeIn;
    private Animation fadeOut;
    private final ImageButton forwardButton;
    private final FrameLayout legendsContainer;
    private SimpleDateFormat monthFormatter;
    private final TextView monthHeader;
    private i monthModeAdapter;
    private final MonthModeRecyclerView monthModeRecyclerView;
    private final LinearLayout monthYearHeader;
    private final ImageButton previousButton;
    private final LinearLayout rootLinearLayout;
    private final TextView secondaryHeader;
    private final ImageButton toggleButton;
    private boolean toggleModeOn;
    private SimpleDateFormat yearFormatter;
    private final TextView yearHeader;

    class a extends n {

        /* JADX INFO: renamed from: com.disney.wdpro.support.calendar.DisneyCalendarView$a$a, reason: collision with other inner class name */
        class AnimationAnimationListenerC0010a implements Animation.AnimationListener {
            AnimationAnimationListenerC0010a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                DisneyCalendarView.this.C();
                DisneyCalendarView.this.D();
                DisneyCalendarView.this.m();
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
            DisneyCalendarView.this.F();
            DisneyCalendarView.this.B(new AnimationAnimationListenerC0010a());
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
                DisneyCalendarView.this.A(bVar.val$animationEndListener);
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
            DisneyCalendarView.this.z(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public interface c {
        void g(Calendar calendar);
    }

    public interface d {
        void a(Calendar calendar);

        Calendar getFirstVisibleDate();

        Calendar getSelectedDate();

        void i(Calendar calendar, boolean z);
    }

    public interface e {
        void b();

        boolean c(Calendar calendar, x70.c cVar);

        void e();
    }

    public interface f {
    }

    public interface g {
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Animation.AnimationListener animationListener) {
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
    public void B(Animation.AnimationListener animationListener) {
        y(new b(animationListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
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
    public void D() {
        boolean z = this.dayModeOn;
        d dVar = z ? this.monthModeRecyclerView : this.dayModeRecyclerView;
        d dVar2 = z ? this.dayModeRecyclerView : this.monthModeRecyclerView;
        Calendar selectedDate = dVar.getSelectedDate();
        if (selectedDate != null) {
            dVar2.i(selectedDate, false);
        } else {
            dVar2.a(dVar.getFirstVisibleDate());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        int i = this.dayModeOn ? j70.e.icon_calendar_month_mode : j70.e.icon_calendar_day_mode;
        String string = getResources().getString(l.calendar_accessibility_mode_month);
        String string2 = getResources().getString(l.calendar_accessibility_mode_day);
        this.toggleButton.setImageDrawable(b0.h(getContext(), i));
        if (this.dayModeOn) {
            string = string2;
        }
        this.toggleButton.setContentDescription(m.c(getResources().getString(l.calendar_accessibility_mode_switch), m.a(string)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        String string = getResources().getString(l.calendar_accessibility_mode_month);
        String string2 = getResources().getString(l.calendar_accessibility_mode_day);
        if (this.dayModeOn) {
            string = string2;
        }
        this.toggleButton.announceForAccessibility(m.c(getResources().getString(l.calendar_accessibility_mode_switch_announce), m.a(string)));
    }

    private void p() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.fadeIn = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.fadeOut = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
    }

    private void q() {
        TimeZone timeZoneO = this.configuration.o();
        int iE = this.configuration.E();
        x70.e eVar = new x70.e(t70.c.f(this.configuration.L(), timeZoneO, iE), t70.c.f(this.configuration.A(), timeZoneO, iE));
        this.configuration.d().a(this);
        this.configuration.I();
        if (this.dayModeOn || this.toggleModeOn) {
            com.disney.wdpro.support.calendar.internal.c cVar = new com.disney.wdpro.support.calendar.internal.c(getContext(), eVar, this.configuration);
            this.dayModeAdapter = cVar;
            this.dayModeRecyclerView.e2(cVar, this);
            if (this.configuration.G() != null) {
                TextView textView = (TextView) findViewById(j70.g.calendar_day_mode_main_header);
                textView.setText(this.configuration.G());
                textView.setVisibility(0);
                b0.w(textView, j70.m.CalendarMonthHeader);
                this.monthYearHeader.setGravity(8388613);
            }
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.secondaryHeader.setVisibility(this.configuration.z() ? 0 : 8);
            b0.w(this.secondaryHeader, this.configuration.H());
            this.secondaryHeader.setText(this.configuration.G());
            q0.l0(this.monthYearHeader, new com.disney.wdpro.support.calendar.internal.e(getContext(), this.monthModeRecyclerView, l.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.G2(eVar, this, this.configuration, this.legendsContainer);
        }
        if (this.configuration.q() && !this.dayModeOn && !this.toggleModeOn) {
            q0.l0(this.monthYearHeader, new com.disney.wdpro.support.calendar.internal.e(getContext(), this.monthModeRecyclerView, l.calendar_accessibility_header_hint));
            this.monthModeAdapter = this.monthModeRecyclerView.G2(eVar, this, this.configuration, this.legendsContainer);
            this.previousButton.setVisibility(0);
            this.forwardButton.setVisibility(0);
            this.previousButton.setEnabled(false);
            this.monthYearHeader.setGravity(17);
        }
        C();
    }

    private boolean r(Calendar calendar) {
        Calendar calendarF = t70.c.f(this.configuration.L(), this.configuration.o(), this.configuration.E());
        Calendar calendarF2 = t70.c.f(this.configuration.A(), this.configuration.o(), this.configuration.E());
        return (calendarF.before(calendar) && calendarF2.after(calendar)) || calendarF.equals(calendar) || calendarF2.equals(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(View view) {
        this.monthModeRecyclerView.B2(j70.g.action_previous_month);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        this.monthModeRecyclerView.B2(j70.g.action_next_month);
    }

    private void u(boolean z) {
        if (z) {
            n(false);
        }
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.notifyDataSetChanged();
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeRecyclerView.K2();
        }
    }

    private void w() {
        if (v80.b.k(getContext()).o()) {
            this.monthYearHeader.sendAccessibilityEvent(8);
            this.monthYearHeader.sendAccessibilityEvent(32768);
        }
    }

    private void y(Animation.AnimationListener animationListener) {
        this.fadeOut.setAnimationListener(animationListener);
        if (this.dayModeOn) {
            this.monthModeRecyclerView.startAnimation(this.fadeOut);
        } else {
            this.dayModeRecyclerView.startAnimation(this.fadeOut);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(Animation.AnimationListener animationListener) {
        int iL;
        int iL2;
        if (this.dayModeOn) {
            this.monthModeRecyclerView.setVisibility(8);
        } else {
            this.dayModeRecyclerView.setVisibility(8);
        }
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.setInterpolator(new DecelerateInterpolator());
        View viewT2 = this.monthModeRecyclerView.t2();
        if (this.dayModeOn) {
            iL2 = b0.l(viewT2);
            iL = b0.l(this.dayModeRecyclerView);
        } else {
            int iL3 = b0.l(this.dayModeRecyclerView);
            iL = b0.l(viewT2);
            iL2 = iL3;
        }
        p70.b bVar = new p70.b(this.calendarContainer, iL2, iL);
        bVar.setDuration(200L);
        animationSet.addAnimation(bVar);
        animationSet.setAnimationListener(animationListener);
        this.calendarContainer.startAnimation(animationSet);
    }

    public void E(Calendar calendar) {
        Calendar calendarF = t70.c.f(calendar, this.configuration.o(), this.configuration.E());
        if (r(calendarF)) {
            c cVar = this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView;
            if (cVar != null) {
                cVar.g(calendarF);
            }
        }
    }

    @Override // t70.f
    public void a(Calendar calendar) {
        if (calendar != null) {
            String str = this.monthFormatter.format(calendar.getTime());
            String str2 = this.yearFormatter.format(calendar.getTime());
            if (!str2.contentEquals(this.yearHeader.getText())) {
                this.yearHeader.setText(str2);
            }
            if (!str.contentEquals(this.monthHeader.getText())) {
                this.monthHeader.setText(str);
                w();
            }
            if (!this.configuration.q() || this.dayModeOn || this.toggleModeOn) {
                return;
            }
            ImageButton imageButton = this.previousButton;
            MonthModeRecyclerView monthModeRecyclerView = this.monthModeRecyclerView;
            imageButton.setEnabled(!monthModeRecyclerView.v2(monthModeRecyclerView.t2()));
            ImageButton imageButton2 = this.forwardButton;
            MonthModeRecyclerView monthModeRecyclerView2 = this.monthModeRecyclerView;
            imageButton2.setEnabled(!monthModeRecyclerView2.f2(monthModeRecyclerView2.t2()));
        }
    }

    public void n(boolean z) {
        if (this.dayModeOn || this.toggleModeOn) {
            this.dayModeAdapter.J(z);
        }
        if (!this.dayModeOn || this.toggleModeOn) {
            this.monthModeAdapter.K(z);
        }
    }

    public void o(u70.c cVar) {
        this.configuration = cVar;
        Locale locale = cVar.getLocale();
        TimeZone timeZoneO = cVar.o();
        this.monthHeader.setVisibility(cVar.r() ? 0 : 8);
        b0.w(this.monthHeader, cVar.s());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(cVar.f()), locale);
        this.monthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(timeZoneO);
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(getResources().getString(cVar.t()), locale);
        this.yearFormatter = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(timeZoneO);
        this.yearHeader.setVisibility(cVar.r() ? 0 : 8);
        b0.w(this.yearHeader, cVar.m());
        this.dayModeOn = cVar.e();
        boolean zJ = cVar.j();
        this.toggleModeOn = zJ;
        this.toggleButton.setVisibility(zJ ? 0 : 8);
        p();
        q();
        F();
    }

    public void setEndDate(Calendar calendar) {
        n(false);
        this.configuration.K(calendar);
        TimeZone timeZoneO = this.configuration.o();
        int iE = this.configuration.E();
        this.monthModeAdapter = this.monthModeRecyclerView.G2(new x70.e(t70.c.f(this.configuration.L(), timeZoneO, iE), t70.c.f(this.configuration.A(), timeZoneO, iE)), this, this.configuration, this.legendsContainer);
        this.monthModeRecyclerView.H2();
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
    }

    public void setOnMonthChangedListener(g gVar) {
    }

    public void setSelectedDate(Calendar calendar) {
        Calendar calendarF = t70.c.f(calendar, this.configuration.o(), this.configuration.E());
        if (r(calendarF)) {
            (this.dayModeOn ? this.dayModeRecyclerView : this.monthModeRecyclerView).i(calendarF, true);
        }
    }

    public void v() {
        u(this.configuration.k());
    }

    public void x(int i, int i2, int i3, int i4) {
        this.rootLinearLayout.setPadding(i, i2, i3, i4);
    }

    public DisneyCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.dayModeOn = false;
        this.toggleModeOn = false;
        LayoutInflater.from(getContext()).inflate(j70.i.disney_calendar_view, this);
        this.rootLinearLayout = (LinearLayout) findViewById(j70.g.lin_root_calendar_container);
        this.monthHeader = (TextView) findViewById(j70.g.calendar_month_header);
        this.yearHeader = (TextView) findViewById(j70.g.calendar_year_header);
        this.secondaryHeader = (TextView) findViewById(j70.g.calendar_secondary_header);
        this.monthModeRecyclerView = (MonthModeRecyclerView) findViewById(j70.g.calendar_month_mode_recycler);
        this.dayModeRecyclerView = (DayModeRecyclerView) findViewById(j70.g.calendar_day_mode_recycler);
        this.legendsContainer = (FrameLayout) findViewById(j70.g.calendar_legends_container);
        this.monthYearHeader = (LinearLayout) findViewById(j70.g.calendar_month_year_header);
        this.calendarContainer = findViewById(j70.g.calendar_container);
        ImageButton imageButton = (ImageButton) findViewById(j70.g.calendar_mode_toggle);
        this.toggleButton = imageButton;
        imageButton.setOnClickListener(new a(600L));
        ImageButton imageButton2 = (ImageButton) findViewById(j70.g.calender_previous_btn);
        this.previousButton = imageButton2;
        ImageButton imageButton3 = (ImageButton) findViewById(j70.g.calender_forward_btn);
        this.forwardButton = imageButton3;
        k70.d dVar = new k70.d(context);
        dVar.e(m.a(getResources().getString(l.calendar_accessibility_previous_month))).e(getResources().getString(l.accessibility_button_suffix));
        imageButton2.setContentDescription(dVar.toString());
        k70.d dVar2 = new k70.d(context);
        dVar2.e(m.a(getResources().getString(l.calendar_accessibility_next_month))).e(getResources().getString(l.accessibility_button_suffix));
        imageButton3.setContentDescription(dVar2.toString());
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: t70.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.s(view);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: t70.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.t(view);
            }
        });
    }
}
