package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes30.dex */
class l extends BaseAdapter {
    static final int g = r.i().getMaximum(4);
    private static final int h = (r.i().getMaximum(5) + r.i().getMaximum(7)) - 1;
    final Month a;
    final DateSelector<?> b;
    private Collection<Long> c;
    b d;
    final CalendarConstraints e;
    final DayViewDecorator f;

    l(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.f = dayViewDecorator;
        this.c = dateSelector.q0();
    }

    private String c(Context context, long j) {
        return c.a(context, j, l(j), k(j), g(j));
    }

    private void f(Context context) {
        if (this.d == null) {
            this.d = new b(context);
        }
    }

    private boolean j(long j) {
        Iterator<Long> it = this.b.q0().iterator();
        while (it.hasNext()) {
            if (r.a(j) == r.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j) {
        return r.g().getTimeInMillis() == j;
    }

    private void o(TextView textView, long j, int i) {
        boolean zJ;
        a aVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strC = c(context, j);
        textView.setContentDescription(strC);
        boolean zF = this.e.g().F(j);
        if (zF) {
            textView.setEnabled(true);
            zJ = j(j);
            textView.setSelected(zJ);
            if (zJ) {
                aVar = this.d.b;
            } else {
                aVar = l(j) ? this.d.c : this.d.a;
            }
        } else {
            zJ = false;
            textView.setEnabled(false);
            aVar = this.d.g;
        }
        boolean z = zJ;
        DayViewDecorator dayViewDecorator = this.f;
        if (dayViewDecorator == null || i == -1) {
            aVar.d(textView);
            return;
        }
        Month month = this.a;
        int i2 = month.c;
        int i3 = month.b;
        aVar.e(textView, dayViewDecorator.a(context, i2, i3, i, zF, z), this.f.g(context, i2, i3, i, zF, z));
        textView.setCompoundDrawables(this.f.c(context, i2, i3, i, zF, z), this.f.e(context, i2, i3, i, zF, z), this.f.d(context, i2, i3, i, zF, z), this.f.b(context, i2, i3, i, zF, z));
        textView.setContentDescription(this.f.f(context, i2, i3, i, zF, z, strC));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.d(j).equals(this.a)) {
            int iH = this.a.h(j);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iH) - materialCalendarGridView.getFirstVisiblePosition()), j, iH);
        }
    }

    int a(int i) {
        return b() + (i - 1);
    }

    int b() {
        return this.a.f(this.e.i());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < b() || i > m()) {
            return null;
        }
        return Long.valueOf(this.a.g(n(i)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(qa0.i.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            Month month = this.a;
            if (iB >= month.e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iB + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i2 = -1;
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        o(textView, item.longValue(), i2);
        return textView;
    }

    boolean g(long j) {
        Iterator<x4.e<Long, Long>> it = this.b.v1().iterator();
        while (it.hasNext()) {
            Object obj = it.next().b;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.a.d;
    }

    boolean h(int i) {
        return i % this.a.d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i) {
        return (i + 1) % this.a.d == 0;
    }

    boolean k(long j) {
        Iterator<x4.e<Long, Long>> it = this.b.v1().iterator();
        while (it.hasNext()) {
            Object obj = it.next().a;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.a.e) - 1;
    }

    int n(int i) {
        return (i - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.c.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.b;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.q0().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, it2.next().longValue());
            }
            this.c = this.b.q0();
        }
    }

    boolean r(int i) {
        return i >= b() && i <= m();
    }
}
