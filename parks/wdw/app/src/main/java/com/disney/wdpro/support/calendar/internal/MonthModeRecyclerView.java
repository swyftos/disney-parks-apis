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
import com.disney.wdpro.facility.flex.f0;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes12.dex */
public class MonthModeRecyclerView extends PeekingRecyclerView implements com.disney.wdpro.support.calendar.internal.a, DisneyCalendarView.d, DisneyCalendarView.c {
    private static final int HEIGHT_ANIMATION_DURATION = 200;
    private static final int SCROLL_DURATION = 500;
    private SimpleDateFormat accessibleMonthFormatter;
    private m adapter;
    private com.disney.wdpro.support.calendar.configurations.e configuration;
    private t monthsViewAccessibilityDelegate;
    private DisneyCalendarView.e onDateSelectedListener;
    private com.disney.wdpro.support.calendar.g onMonthChangeListener;
    private int position;
    private Runnable scrollToDateRunnable;
    private d selectionManager;

    class a extends com.disney.wdpro.support.anim.a {
        final /* synthetic */ Runnable val$callback;

        a(Runnable runnable) {
            this.val$callback = runnable;
        }

        @Override // com.disney.wdpro.support.anim.a, android.view.animation.Animation.AnimationListener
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
                MonthModeRecyclerView.this.H();
            }
        }
    }

    public interface c {
        void a(n80.c cVar);
    }

    public class d {
        private c legendViewSelectionListener;
        private int oldPosition;
        private Calendar selectedDate;

        public d() {
        }

        private void f(Calendar calendar) {
            MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewX = monthModeRecyclerView.x(monthModeRecyclerView.y());
            if (monthCellRecyclerViewX != null) {
                monthCellRecyclerViewX.getAdapter().notifyDataSetChanged();
                monthCellRecyclerViewX.t(calendar.get(5), 500);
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
                MonthModeRecyclerView.this.onDateSelectedListener.onSelectionCleared();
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
            MonthModeRecyclerView.this.onDateSelectedListener.onNonSelectableDateTapped();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:17:0x004f  */
        /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.support.calendar.internal.MonthModeRecyclerView] */
        void e(Calendar calendar, boolean z) {
            boolean zOnDateSelected;
            c cVar;
            ?? r0 = MonthModeRecyclerView.this;
            r0.removeCallbacks(((MonthModeRecyclerView) r0).scrollToDateRunnable);
            n80.a aVarE0 = MonthModeRecyclerView.this.adapter.e0(calendar);
            n80.c cVarB = aVarE0 != null ? aVarE0.b() : null;
            if (z) {
                zOnDateSelected = MonthModeRecyclerView.this.onDateSelectedListener != null ? MonthModeRecyclerView.this.onDateSelectedListener.onDateSelected(calendar, cVarB) : true;
                if (zOnDateSelected) {
                    this.selectedDate = calendar;
                    cVar = this.legendViewSelectionListener;
                    if (cVar != null) {
                        cVar.a(cVarB);
                    }
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                    MonthModeRecyclerView monthModeRecyclerView = MonthModeRecyclerView.this;
                    int childAdapterPosition = monthModeRecyclerView.getChildAdapterPosition(monthModeRecyclerView.y());
                    MonthModeRecyclerView.this.adapter.notifyItemChanged(childAdapterPosition);
                    this.oldPosition = childAdapterPosition;
                }
            }
            MonthModeRecyclerView monthModeRecyclerView2 = MonthModeRecyclerView.this;
            MonthCellRecyclerView monthCellRecyclerViewX = monthModeRecyclerView2.x(monthModeRecyclerView2.y());
            if (monthCellRecyclerViewX != null) {
                monthCellRecyclerViewX.t(calendar.get(5), 500);
            }
            if (zOnDateSelected) {
                this.selectedDate = calendar;
                cVar = this.legendViewSelectionListener;
                if (cVar != null) {
                    cVar.a(cVarB);
                }
                MonthModeRecyclerView.this.adapter.notifyItemChanged(this.oldPosition);
                MonthModeRecyclerView monthModeRecyclerView3 = MonthModeRecyclerView.this;
                int childAdapterPosition2 = monthModeRecyclerView3.getChildAdapterPosition(monthModeRecyclerView3.y());
                MonthModeRecyclerView.this.adapter.notifyItemChanged(childAdapterPosition2);
                this.oldPosition = childAdapterPosition2;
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
    public /* synthetic */ void B(Calendar calendar) {
        Object obj;
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(this.position);
        if (g0VarFindViewHolderForAdapterPosition == null || (obj = g0VarFindViewHolderForAdapterPosition.itemView) == null || !this.adapter.i0(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).e(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void C() {
        View viewY = y();
        if (viewY == null) {
            viewY = getChildAt(0);
        }
        v(viewY, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Runnable runnable) {
        H();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Calendar calendar, boolean z) {
        Object obj;
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(this.position);
        if (g0VarFindViewHolderForAdapterPosition == null || (obj = g0VarFindViewHolderForAdapterPosition.itemView) == null || !this.adapter.i0(this.position)) {
            return;
        }
        ((MonthCellRecyclerView) obj).w(calendar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void F() {
        N(getChildAt(0), 0, null);
    }

    private void I(Runnable runnable) {
        View viewY = y();
        if (viewY != null) {
            int childAdapterPosition = getChildAdapterPosition(viewY);
            if (!this.configuration.isEndOfCalendarOn() || childAdapterPosition != this.adapter.getItemCount() - 1) {
                N(viewY, childAdapterPosition, runnable);
            }
            this.onMonthChangeListener.onMonthChanged(getFirstVisibleDate());
        }
    }

    private void J(Calendar calendar, Runnable runnable) {
        int iF0 = this.adapter.f0(calendar);
        this.position = iF0;
        super.scrollToPosition(iF0);
        K(iF0, runnable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K(int i, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.D(runnable);
            }
        };
        this.scrollToDateRunnable = runnable2;
        postDelayed(runnable2, 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N(View view, int i, Runnable runnable) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int iP = f0.p(view);
        if (measuredHeight == iP || getVisibility() != 0) {
            return;
        }
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(O((View) getParent(), measuredHeight, iP));
        animationSet.addAnimation(O(this, measuredHeight, iP));
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            m mVar = this.adapter;
            if (mVar != null && i2 > -1 && i2 < mVar.getItemCount() && (g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i2)) != null) {
                animationSet.addAnimation(O(g0VarFindViewHolderForAdapterPosition.itemView, measuredHeight, iP));
            }
        }
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new a(runnable));
        startAnimation(animationSet);
    }

    private Animation O(View view, int i, int i2) {
        return new com.disney.wdpro.support.anim.b(view, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(View view, int i) {
        RecyclerView.g0 g0VarFindViewHolderForAdapterPosition;
        int measuredHeight = getMeasuredHeight();
        int iP = f0.p(view);
        if (measuredHeight == iP || getVisibility() != 0) {
            return;
        }
        w((View) getParent(), measuredHeight, iP);
        w(this, measuredHeight, iP);
        for (int i2 = i - 1; i2 <= i + 1; i2++) {
            m mVar = this.adapter;
            if (mVar != null && i2 > -1 && i2 < mVar.getItemCount() && (g0VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(i2)) != null) {
                w(g0VarFindViewHolderForAdapterPosition.itemView, measuredHeight, iP);
            }
        }
        requestLayout();
    }

    private void w(View view, int i, int i2) {
        view.getLayoutParams().height = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public MonthCellRecyclerView x(View view) {
        int childAdapterPosition = getChildAdapterPosition(view);
        if (childAdapterPosition == -1 || !this.adapter.i0(childAdapterPosition)) {
            return null;
        }
        return (MonthCellRecyclerView) view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void z() {
        setImportantForAccessibility(1);
        setFocusable(false);
        setVerticalScrollBarEnabled(false);
        addOnScrollListener(new b());
        this.monthsViewAccessibilityDelegate = new t(this);
    }

    public boolean A(View view) {
        return getChildAdapterPosition(view) == 0;
    }

    public boolean G(int i) {
        if (i == h80.g.action_next_month) {
            smoothScrollToPosition(Math.min(getChildAdapterPosition(y()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (i != h80.g.action_previous_month) {
            return false;
        }
        smoothScrollToPosition(Math.max(getChildAdapterPosition(y()) - 1, 0));
        return true;
    }

    public void H() {
        I(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m L(n80.e eVar, com.disney.wdpro.support.calendar.g gVar, com.disney.wdpro.support.calendar.configurations.e eVar2, FrameLayout frameLayout) {
        this.onMonthChangeListener = gVar;
        this.configuration = eVar2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getResources().getString(eVar2.getAccessibleMonthFormatId()), eVar2.getLocale());
        this.accessibleMonthFormatter = simpleDateFormat;
        simpleDateFormat.setTimeZone(eVar2.getTimeZone());
        d dVar = new d();
        this.selectionManager = dVar;
        m mVar = new m(eVar, dVar, eVar2, this);
        this.adapter = mVar;
        setAdapter(mVar);
        this.adapter.notifyDataSetChanged();
        gVar.onMonthChanged(eVar.b());
        setAccessibilityDelegateCompat(this.monthsViewAccessibilityDelegate);
        if (eVar2.getShowLegend()) {
            LegendView legendView = new LegendView(getContext(), eVar2.getCalendarCategoryList(), eVar2.getLegendStyle(), eVar2.getLegendNote(), eVar2.geMaxLegendsPerLine());
            frameLayout.addView(legendView);
            this.selectionManager.g(legendView);
        }
        return this.adapter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void M() {
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.F();
            }
        }, 500L);
    }

    public void P() {
        this.adapter.j0();
        this.adapter.notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void a(Calendar calendar) {
        if (calendar != null) {
            super.scrollToPosition(this.adapter.f0(calendar));
            K(this.adapter.f0(calendar), null);
        }
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView, com.disney.wdpro.support.calendar.internal.u
    public /* bridge */ /* synthetic */ ViewGroup.MarginLayoutParams b(int i, int i2) {
        return super.b(i, i2);
    }

    @Override // com.disney.wdpro.support.calendar.internal.a
    public boolean d(int i) {
        if (i == h80.g.action_next_month) {
            scrollToPosition(Math.min(getChildAdapterPosition(y()) + 1, getAdapter().getItemCount() - 1));
            return true;
        }
        if (i != h80.g.action_previous_month) {
            return false;
        }
        scrollToPosition(Math.max(getChildAdapterPosition(y()) - 1, 0));
        return true;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.c
    public void e(final Calendar calendar) {
        if (calendar != null) {
            J(calendar, new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.B(calendar);
                }
            });
        }
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void f(final Calendar calendar, final boolean z) {
        if (calendar != null) {
            J(calendar, new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.E(calendar, z);
                }
            });
        }
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public /* bridge */ /* synthetic */ View findFocus() {
        return super.findFocus();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean fling(int i, int i2) {
        LinearLayoutManager layoutManager = getLayoutManager();
        int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
        View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.findFirstVisibleItemPosition());
        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        int width = (getWidth() - viewFindViewByPosition2.getWidth()) / 2;
        int width2 = ((getWidth() - viewFindViewByPosition.getWidth()) / 2) + viewFindViewByPosition.getWidth();
        int left = viewFindViewByPosition2.getLeft() - width;
        int right = width2 - viewFindViewByPosition.getRight();
        if (i > 0) {
            smoothScrollBy(left, 0);
            return true;
        }
        smoothScrollBy(-right, 0);
        return true;
    }

    public SimpleDateFormat getAccessibleMonthFormatter() {
        return this.accessibleMonthFormatter;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getFirstVisibleDate() {
        MonthCellRecyclerView monthCellRecyclerViewX = x(y());
        if (monthCellRecyclerViewX != null) {
            return monthCellRecyclerViewX.getFirstDayOfMonth();
        }
        return null;
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public int getPeekDimension() {
        return h80.d.calendar_month_peek;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getSelectedDate() {
        return this.selectionManager.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.calendar.internal.a
    public void h(y4.j jVar) {
        y4.j.a aVar = new y4.j.a(h80.g.action_previous_month, com.disney.wdpro.commons.utils.m.a(getResources().getString(h80.l.calendar_accessibility_previous_month)));
        y4.j.a aVar2 = new y4.j.a(h80.g.action_next_month, com.disney.wdpro.commons.utils.m.a(getResources().getString(h80.l.calendar_accessibility_next_month)));
        int childAdapterPosition = getChildAdapterPosition(y());
        if (childAdapterPosition == 0) {
            if (jVar.g().contains(aVar)) {
                jVar.h0(aVar);
            }
            jVar.b(aVar2);
        } else if (childAdapterPosition != getAdapter().getItemCount() - 1) {
            jVar.b(aVar);
            jVar.b(aVar2);
        } else {
            if (jVar.g().contains(aVar2)) {
                jVar.h0(aVar2);
            }
            jVar.b(aVar);
        }
    }

    @Override // com.disney.wdpro.support.calendar.internal.PeekingRecyclerView
    public boolean k(View view) {
        return getChildAdapterPosition(view) == getAdapter().getItemCount() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.C();
            }
        }, 500L);
    }

    public void scrollToPosition(int i) {
        super.scrollToPosition(i);
        K(i, null);
    }

    public void setOnDateSelectedListener(DisneyCalendarView.e eVar) {
        this.onDateSelectedListener = eVar;
    }

    public void smoothScrollToPosition(int i) {
        super.smoothScrollToPosition(i);
        K(i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View y() {
        return findChildViewUnder(getWidth() / 2, 0.0f);
    }

    public MonthModeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.position = -1;
        z();
    }
}
