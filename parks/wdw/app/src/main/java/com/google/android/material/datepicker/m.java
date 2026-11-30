package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes30.dex */
class m extends RecyclerView.h<b> {
    private final CalendarConstraints a;
    private final DateSelector<?> b;
    private final DayViewDecorator c;
    private final e.m d;
    private final int e;

    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ MaterialCalendarGridView a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.a.getAdapter().r(i)) {
                m.this.d.a(this.a.getAdapter().getItem(i).longValue());
            }
        }
    }

    public static class b extends RecyclerView.g0 {
        final TextView a;
        final MaterialCalendarGridView b;

        b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(qa0.g.month_title);
            this.a = textView;
            r0.o0(textView, true);
            this.b = (MaterialCalendarGridView) linearLayout.findViewById(qa0.g.month_grid);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    m(Context context, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, e.m mVar) {
        Month monthL = calendarConstraints.l();
        Month monthH = calendarConstraints.h();
        Month monthK = calendarConstraints.k();
        if (monthL.compareTo(monthK) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthK.compareTo(monthH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.e = (l.g * e.A0(context)) + (i.v0(context) ? e.A0(context) : 0);
        this.a = calendarConstraints;
        this.b = dateSelector;
        this.c = dayViewDecorator;
        this.d = mVar;
        setHasStableIds(true);
    }

    Month c0(int i) {
        return this.a.l().k(i);
    }

    CharSequence d0(int i) {
        return c0(i).i();
    }

    int e0(Month month) {
        return this.a.l().n(month);
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        Month monthK = this.a.l().k(i);
        bVar.a.setText(monthK.i());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.b.findViewById(qa0.g.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthK.equals(materialCalendarGridView.getAdapter().a)) {
            l lVar = new l(monthK, this.b, this.a, this.c);
            materialCalendarGridView.setNumColumns(monthK.d);
            materialCalendarGridView.setAdapter((ListAdapter) lVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(qa0.i.mtrl_calendar_month_labeled, viewGroup, false);
        if (!i.v0(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.r(-1, this.e));
        return new b(linearLayout, true);
    }

    public int getItemCount() {
        return this.a.j();
    }

    public long getItemId(int i) {
        return this.a.l().k(i).j();
    }
}
