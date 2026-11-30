package com.disney.wdpro.support.calendar.internal;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DayModeRecyclerView extends RecyclerView implements c.a, DisneyCalendarView.d, DisneyCalendarView.c {
    public static final int SELECTION_SCROLL_DELAY = 500;
    private c adapter;
    private Calendar firstVisibleDate;
    private boolean initialAccessibilityFocusSelectedDate;
    private com.disney.wdpro.support.calendar.g onMonthChangeListener;

    class a extends RecyclerView.v {
        a() {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            DayModeRecyclerView.this.l();
        }
    }

    public DayModeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(int i) {
        View viewFindViewByPosition = getLayoutManager().findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            g(viewFindViewByPosition);
            if (this.initialAccessibilityFocusSelectedDate) {
                viewFindViewByPosition.sendAccessibilityEvent(8);
            }
            this.initialAccessibilityFocusSelectedDate = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.calendar.internal.c.a, com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void a(Calendar calendar) {
        if (calendar != null) {
            final int iK = ((c) getAdapter()).K(calendar);
            scrollToPosition(iK);
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.calendar.internal.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k(iK);
                }
            }, 500L);
        }
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.c
    public void e(Calendar calendar) {
        f(calendar, true);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void f(Calendar calendar, boolean z) {
        this.adapter.U(calendar, z);
        this.onMonthChangeListener.onMonthChanged(calendar);
    }

    @Override // com.disney.wdpro.support.calendar.internal.c.a
    public void g(View view) {
        smoothScrollBy(view.getLeft(), 0);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getFirstVisibleDate() {
        return this.firstVisibleDate;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getSelectedDate() {
        return this.adapter.N();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(c cVar, com.disney.wdpro.support.calendar.g gVar) {
        this.adapter = cVar;
        this.onMonthChangeListener = gVar;
        cVar.S(this);
        setHasFixedSize(true);
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setAdapter(this.adapter);
        addOnScrollListener(new a());
    }

    public void l() {
        c.b bVar = (c.b) getChildViewHolder(findChildViewUnder(0.0f, 0.0f));
        Calendar calendarC = bVar.c();
        this.firstVisibleDate = calendarC;
        if (calendarC.get(5) == this.firstVisibleDate.getActualMaximum(5)) {
            Rect rect = new Rect();
            ((RecyclerView.g0) bVar).itemView.getGlobalVisibleRect(rect);
            if (rect.width() <= ((RecyclerView.g0) bVar).itemView.getWidth() / 2) {
                this.firstVisibleDate.add(5, 1);
            }
        }
        this.onMonthChangeListener.onMonthChanged(this.firstVisibleDate);
    }
}
