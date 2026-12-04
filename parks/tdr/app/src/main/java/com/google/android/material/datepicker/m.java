package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class m extends BaseAdapter {
    static final int f = s.i().getMaximum(4);
    final l a;
    final d<?> b;
    private Collection<Long> c;
    c d;
    final a e;

    m(l lVar, d<?> dVar, a aVar) {
        this.a = lVar;
        this.b = dVar;
        this.e = aVar;
        this.c = dVar.O();
    }

    private void e(Context context) {
        if (this.d == null) {
            this.d = new c(context);
        }
    }

    private boolean h(long j) {
        Iterator<Long> it = this.b.O().iterator();
        while (it.hasNext()) {
            if (s.a(j) == s.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private void k(TextView textView, long j) {
        b bVar;
        if (textView == null) {
            return;
        }
        if (this.e.f().x(j)) {
            textView.setEnabled(true);
            if (h(j)) {
                bVar = this.d.b;
            } else {
                bVar = s.g().getTimeInMillis() == j ? this.d.c : this.d.a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.d.g;
        }
        bVar.d(textView);
    }

    private void l(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (l.l(j).equals(this.a)) {
            k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(this.a.q(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    int a(int i) {
        return b() + (i - 1);
    }

    int b() {
        return this.a.o();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.a.o() || i > i()) {
            return null;
        }
        return Long.valueOf(this.a.p(j(i)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            l lVar = this.a;
            if (iB >= lVar.e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i2 = iB + 1;
                textView.setTag(lVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                long jP = this.a.p(i2);
                if (this.a.c == l.m().c) {
                    textView.setContentDescription(e.a(jP));
                } else {
                    textView.setContentDescription(e.d(jP));
                }
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        k(textView, item.longValue());
        return textView;
    }

    boolean f(int i) {
        return i % this.a.d == 0;
    }

    boolean g(int i) {
        return (i + 1) % this.a.d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.e + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.a.d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i() {
        return (this.a.o() + this.a.e) - 1;
    }

    int j(int i) {
        return (i - this.a.o()) + 1;
    }

    public void m(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.c.iterator();
        while (it.hasNext()) {
            l(materialCalendarGridView, it.next().longValue());
        }
        d<?> dVar = this.b;
        if (dVar != null) {
            Iterator<Long> it2 = dVar.O().iterator();
            while (it2.hasNext()) {
                l(materialCalendarGridView, it2.next().longValue());
            }
            this.c = this.b.O();
        }
    }

    boolean n(int i) {
        return i >= b() && i <= i();
    }
}
