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

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DayModeRecyclerView extends RecyclerView implements c.a, DisneyCalendarView.d, DisneyCalendarView.c {
    private c adapter;
    private Calendar firstVisibleDate;
    private boolean initialAccessibilityFocusSelectedDate;
    private t70.f onMonthChangeListener;

    class a extends RecyclerView.v {
        a() {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            DayModeRecyclerView.this.g2();
        }
    }

    public DayModeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialAccessibilityFocusSelectedDate = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(int i) {
        View viewFindViewByPosition = getLayoutManager().findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            j(viewFindViewByPosition);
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
            K1(iK);
            postDelayed(new Runnable() { // from class: w70.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f2(iK);
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e2(c cVar, t70.f fVar) {
        this.adapter = cVar;
        this.onMonthChangeListener = fVar;
        cVar.S(this);
        setHasFixedSize(true);
        setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setAdapter(this.adapter);
        w(new a());
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.c
    public void g(Calendar calendar) {
        i(calendar, true);
    }

    public void g2() {
        c.b bVar = (c.b) z0(i0(0.0f, 0.0f));
        Calendar calendarF = bVar.f();
        this.firstVisibleDate = calendarF;
        if (calendarF.get(5) == this.firstVisibleDate.getActualMaximum(5)) {
            Rect rect = new Rect();
            ((RecyclerView.f0) bVar).itemView.getGlobalVisibleRect(rect);
            if (rect.width() <= ((RecyclerView.f0) bVar).itemView.getWidth() / 2) {
                this.firstVisibleDate.add(5, 1);
            }
        }
        this.onMonthChangeListener.a(this.firstVisibleDate);
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getFirstVisibleDate() {
        return this.firstVisibleDate;
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public Calendar getSelectedDate() {
        return this.adapter.N();
    }

    @Override // com.disney.wdpro.support.calendar.DisneyCalendarView.d
    public void i(Calendar calendar, boolean z) {
        this.adapter.U(calendar, z);
        this.onMonthChangeListener.a(calendar);
    }

    @Override // com.disney.wdpro.support.calendar.internal.c.a
    public void j(View view) {
        P1(view.getLeft(), 0);
    }
}
