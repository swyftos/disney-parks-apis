package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bp.m;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class MonthModeRecyclerView extends PeekingRecyclerView implements com.disney.wdpro.support.calendar.internal.a, DisneyCalendarView.d, DisneyCalendarView.c {
    private SimpleDateFormat accessibleMonthFormatter;
    private i adapter;
    private u70.c configuration;
    private k monthsViewAccessibilityDelegate;
    private DisneyCalendarView.e onDateSelectedListener;
    private t70.f onMonthChangeListener;
    private int position;
    private Runnable scrollToDateRunnable;
    private d selectionManager;

    class a extends p70.a {
        final /* synthetic */ Runnable val$callback;

        a(Runnable runnable) {
            this.val$callback = runnable;
        }

        @Override // p70.a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MonthModeRecyclerView.this.requestLayout();
            Runnable runnable = this.val$callback;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    class b extends RecyclerView.v {
        b() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                MonthModeRecyclerView.this.C2();
            }
        }
    }

    public interface c {
        void a(x70.c cVar);
    }

    public class d {
        private c legendViewSelectionListener;
        private int oldPosition;
        private Calendar selectedDate;

        public d() {
        }

        private void f(Calendar calendar) {
            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewS2 = monthModeRecyclerView.s2(monthModeRecyclerView.t2());
            if (monthCellRecyclerViewS2 != null) {
                monthCellRecyclerViewS2.getAdapter().notifyDataSetChanged();
                monthCellRecyclerViewS2.o2(calendar.get(5), 500);
            }
        }

        void a(boolean z) {
            this.selectedDate = null;
            if (z) {
                MonthModeRecyclerView.this.adapter.notifyDataSetChanged();
            }
            c cVar = this.legendViewSelectionListener;
            if (cVar != null) {
                cVar.a(null);
            }
            if (MonthModeRecyclerView.this.onDateSelectedListener != null) {
                MonthModeRecyclerView.this.onDateSelectedListener.e();
            }
        }

        Calendar b() {
            return this.selectedDate;
        }

        void c(Calendar calendar) {
            this.selectedDate = calendar;
            f(calendar);
        }

        void d() {
            MonthModeRecyclerView.this.onDateSelectedListener.b();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView] */
        void e(Calendar calendar, boolean z) {
            boolean zC;
            c cVar;
            ?? r0 = MonthModeRecyclerView.this;
            r0.removeCallbacks(((MonthModeRecyclerView) r0).scrollToDateRunnable);
            x70.a aVarL = MonthModeRecyclerView.this.adapter.L(calendar);
            x70.c cVarB = aVarL != null ? aVarL.b() : null;
            if (z) {
                zC = MonthModeRecyclerView.this.onDateSelectedListener != null ? MonthModeRecyclerView.this.onDateSelectedListener.c(calendar, cVarB) : true;
                if (zC) {
                    this.selectedDate = calendar;
                    cVar = this.legendViewSelectionListener;
                    if (cVar != null) {
                        cVar.a(cVarB);
                    }
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                    MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
                    int iX0 = monthModeRecyclerView.x0(monthModeRecyclerView.t2());
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(iX0);
                    this.oldPosition = iX0;
                }
            }
            MonthModeRecyclerView monthModeRecyclerView2 = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewS2 = monthModeRecyclerView2.s2(monthModeRecyclerView2.t2());
            if (monthCellRecyclerViewS2 != null) {
                monthCellRecyclerViewS2.o2(calendar.get(5), 500);
            }
            if (zC) {
                this.selectedDate = calendar;
                cVar = this.legendViewSelectionListener;
                if (cVar != null) {
                    cVar.a(cVarB);
                }
                MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                MonthModeRecyclerView monthModeRecyclerView3 = MonthModeRecyclerView.this;
                int iX1 = monthModeRecyclerView3.x0(monthModeRecyclerView3.t2());
                MonthModeRecyclerView.this.adapter.notifyItemChanged(iX1);
                this.oldPosition = iX1;
            }
        }

        void g(c cVar) {
            this.legendViewSelectionListener = cVar;
        }
    }

    public MonthModeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void A2() {
        I2(getChildAt(0), 0, null);
    }

    private void D2(Runnable runnable) {
        View viewT2 = t2();
        if (viewT2 != null) {
            int iX0 = x0(viewT2);
            if (!this.configuration.h() || iX0 != this.adapter.getItemCount() - 1) {
                I2(viewT2, iX0, runnable);
            }
            this.onMonthChangeListener.a(getFirstVisibleDate());
        }
    }

    private void E2(Calendar calendar, Runnable runnable) {
        int iM = this.adapter.M(calendar);
        this.position = iM;
        super.K1(iM);
        F2(iM, runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F2(int i, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: w70.e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.y2(runnable);
            }
        };
        this.scrollToDateRunnable = runnable2;
        postDelayed(runnable2, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void I2(View view, int i, Runnable runnable) {
        RecyclerView.f0 f0VarP0;
        int measuredHeight = getMeasuredHeight();
        int iL = b0.l(view);
        if (measuredHeight == iL || getVisibility() != 0) {
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(J2((View) getParent(), measuredHeight, iL));
        animationSet.addAnimation(J2(this, measuredHeight, iL));
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            i iVar = this.adapter;
            if (iVar != null && i2 > -1 && i2 < iVar.getItemCount() && (f0VarP0 = p0(i2)) != null) {
                animationSet.addAnimation(J2(f0VarP0.itemView, measuredHeight, iL));
            }
        }
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new a(runnable));
        startAnimation(animationSet);
    }

    private Animation J2(View view, int i, int i2) {
        return new p70.b(view, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void q2(View view, int i) {
        RecyclerView.f0 f0VarP0;
        int measuredHeight = getMeasuredHeight();
        int iL = b0.l(view);
        if (measuredHeight == iL || getVisibility() != 0) {
            return;
        }
        r2((View) getParent(), measuredHeight, iL);
        r2(this, measuredHeight, iL);
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            i iVar = this.adapter;
            if (iVar != null && i2 > -1 && i2 < iVar.getItemCount() && (f0VarP0 = p0(i2)) != null) {
                r2(f0VarP0.itemView, measuredHeight, iL);
            }
        }
        requestLayout();
    }

    private void r2(View view, int i, int i2) {
        view.getLayoutParams().height = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public MonthCellRecyclerView s2(View view) {
        int iX0 = x0(view);
        if (iX0 == -1 || !this.adapter.P(iX0)) {
            return null;
        }
        return (MonthCellRecyclerView) view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u2() {
        setImportantForAccessibility(1);
        setFocusable(false);
        setVerticalScrollBarEnabled(false);
        w(new b());
        this.monthsViewAccessibilityDelegate = new k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w2(Calendar calendar) {
        Object obj;
        RecyclerView.f0 f0VarP0 = p0(this.position);
        if (f0VarP0 == null || (obj = f0VarP0.itemView) == null || !this.adapter.P(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).g(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void x2() {
        View viewT2 = t2();
        if (viewT2 == null) {
            viewT2 = getChildAt(0);
        }
        q2(viewT2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(Runnable runnable) {
        C2();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2(Calendar calendar, boolean z) {
        Object obj;
        RecyclerView.f0 f0VarP0 = p0(this.position);
        if (f0VarP0 == null || (obj = f0VarP0.itemView) == null || !this.adapter.P(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).r2(calendar, z);
    }

    public boolean B2(int i) {
        if (i == j70.g.action_next_month) {
            T1(Math.min(x0(t2()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (i != j70.g.action_previous_month) {
            return false;
        }
        T1(Math.max(x0(t2()) - 1, 0));
        return true;
    }

    public void C2() {
        D2(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i G2(x70.e eVar, t70.f fVar, u70.c cVar, FrameLayout frameLayout) {
        this.onMonthChangeListener = fVar;
        this.configuration = cVar;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(cVar.n()), cVar.getLocale());
        this.accessibleMonthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(cVar.o());
        d dVar = new d();
        this.selectionManager = dVar;
        i iVar = new i(eVar, dVar, cVar, this);
        this.adapter = iVar;
        setAdapter(iVar);
        this.adapter.notifyDataSetChanged();
        fVar.a(eVar.b());
        setAccessibilityDelegateCompat(this.monthsViewAccessibilityDelegate);
        if (cVar.C()) {
            LegendView legendView = new LegendView(getContext(), cVar.c(), cVar.x(), cVar.b(), cVar.g());
            frameLayout.addView(legendView);
            this.selectionManager.g(legendView);
        }
        return this.adapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H2() {
        postDelayed(new Runnable() { // from class: w70.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.A2();
            }
        }, 500L);
    }

    public void K1(int i) {
        super.K1(i);
        F2(i, null);
    }

    public void K2() {
        this.adapter.Q();
        this.adapter.notifyDataSetChanged();
    }

    public void T1(int i) {
        super.T1(i);
        F2(i, null);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void a(Calendar calendar) {
        if (calendar != null) {
            super.K1(this.adapter.M(calendar));
            F2(this.adapter.M(calendar), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.calendar.internal.a
    public void b(u4.j jVar) {
        u4.j.a aVar = new u4.j.a(j70.g.action_previous_month, m.a(getResources().getString(j70.l.calendar_accessibility_previous_month)));
        u4.j.a aVar2 = new u4.j.a(j70.g.action_next_month, m.a(getResources().getString(j70.l.calendar_accessibility_next_month)));
        int iX0 = x0(t2());
        if (iX0 == 0) {
            if (jVar.g().contains(aVar)) {
                jVar.f0(aVar);
            }
            jVar.b(aVar2);
        } else if (iX0 != getAdapter().getItemCount() - 1) {
            jVar.b(aVar);
            jVar.b(aVar2);
        } else {
            if (jVar.g().contains(aVar2)) {
                jVar.f0(aVar2);
            }
            jVar.b(aVar);
        }
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, com.disney.wdpro.support.calendar.internal.l
    public /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams d(int i, int i2) {
        return super.d(i, i2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.a
    public boolean f(int i) {
        if (i == j70.g.action_next_month) {
            K1(Math.min(x0(t2()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (i != j70.g.action_previous_month) {
            return false;
        }
        K1(Math.max(x0(t2()) - 1, 0));
        return true;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public boolean f2(View view) {
        return x0(view) == getAdapter().getItemCount() - 1;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public /* bridge */ /* synthetic */ View findFocus() {
        return super.findFocus();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.c
    public void g(final Calendar calendar) {
        if (calendar != null) {
            E2(calendar, new Runnable() { // from class: w70.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.w2(calendar);
                }
            });
        }
    }

    public SimpleDateFormat getAccessibleMonthFormatter() {
        return this.accessibleMonthFormatter;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getFirstVisibleDate() {
        MonthCellRecyclerView monthCellRecyclerViewS2 = s2(t2());
        if (monthCellRecyclerViewS2 != null) {
            return monthCellRecyclerViewS2.getFirstDayOfMonth();
        }
        return null;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public int getPeekDimension() {
        return j70.d.calendar_month_peek;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getSelectedDate() {
        return this.selectionManager.b();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void i(final Calendar calendar, final boolean z) {
        if (calendar != null) {
            E2(calendar, new Runnable() { // from class: w70.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.z2(calendar, z);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: w70.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x2();
            }
        }, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean s0(int i, int i2) {
        LinearLayoutManager layoutManager = getLayoutManager();
        int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.findFirstVisibleItemPosition());
        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        int width = (getWidth() - viewFindViewByPosition2.getWidth()) / 2;
        int width2 = ((getWidth() - viewFindViewByPosition.getWidth()) / 2) + viewFindViewByPosition.getWidth();
        int left = viewFindViewByPosition2.getLeft() - width;
        int right = width2 - viewFindViewByPosition.getRight();
        if (i > 0) {
            P1(left, 0);
            return true;
        }
        P1(-right, 0);
        return true;
    }

    public void setOnDateSelectedListener(DisneyCalendarView.e eVar) {
        this.onDateSelectedListener = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View t2() {
        return i0(getWidth() / 2, 0.0f);
    }

    public boolean v2(View view) {
        return x0(view) == 0;
    }

    public MonthModeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.position = -1;
        u2();
    }
}
