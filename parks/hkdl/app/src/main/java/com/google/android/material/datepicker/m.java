package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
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

    public static class b extends RecyclerView.f0 {
        final TextView a;
        final MaterialCalendarGridView b;

        b(LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(z90.g.w);
            this.a = textView;
            q0.m0(textView, true);
            this.b = (MaterialCalendarGridView) linearLayout.findViewById(z90.g.s);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    m(Context context, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, e.m mVar) {
        Month monthM = calendarConstraints.m();
        Month monthI = calendarConstraints.i();
        Month monthL = calendarConstraints.l();
        if (monthM.compareTo(monthL) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthL.compareTo(monthI) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.e = (l.g * e.G2(context)) + (i.C2(context) ? e.G2(context) : 0);
        this.a = calendarConstraints;
        this.b = dateSelector;
        this.c = dayViewDecorator;
        this.d = mVar;
        setHasStableIds(true);
    }

    Month J(int i) {
        return this.a.m().n(i);
    }

    CharSequence K(int i) {
        return J(i).l();
    }

    int L(Month month) {
        return this.a.m().o(month);
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        Month monthN = this.a.m().n(i);
        bVar.a.setText(monthN.l());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.b.findViewById(z90.g.s);
        if (materialCalendarGridView.getAdapter() == null || !monthN.equals(materialCalendarGridView.getAdapter().a)) {
            l lVar = new l(monthN, this.b, this.a, this.c);
            materialCalendarGridView.setNumColumns(monthN.d);
            materialCalendarGridView.setAdapter((ListAdapter) lVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(z90.i.s, viewGroup, false);
        if (!i.C2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.r(-1, this.e));
        return new b(linearLayout, true);
    }

    public int getItemCount() {
        return this.a.k();
    }

    public long getItemId(int i) {
        return this.a.m().n(i).m();
    }
}
