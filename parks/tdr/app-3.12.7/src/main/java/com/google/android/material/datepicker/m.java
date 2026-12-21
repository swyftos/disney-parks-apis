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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class m extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f30995f = s.i().getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l f30996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d<?> f30997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection<Long> f30998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    c f30999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a f31000e;

    m(l lVar, d<?> dVar, a aVar) {
        this.f30996a = lVar;
        this.f30997b = dVar;
        this.f31000e = aVar;
        this.f30998c = dVar.P();
    }

    private void e(Context context) {
        if (this.f30999d == null) {
            this.f30999d = new c(context);
        }
    }

    private boolean h(long j10) {
        Iterator<Long> it = this.f30997b.P().iterator();
        while (it.hasNext()) {
            if (s.a(j10) == s.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private void k(TextView textView, long j10) {
        b bVar;
        if (textView == null) {
            return;
        }
        if (this.f31000e.f().w(j10)) {
            textView.setEnabled(true);
            if (h(j10)) {
                bVar = this.f30999d.f30904b;
            } else {
                bVar = s.g().getTimeInMillis() == j10 ? this.f30999d.f30905c : this.f30999d.f30903a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f30999d.f30909g;
        }
        bVar.d(textView);
    }

    private void l(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (l.l(j10).equals(this.f30996a)) {
            k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(this.f30996a.q(j10)) - materialCalendarGridView.getFirstVisiblePosition()), j10);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f30996a.o();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < this.f30996a.o() || i10 > i()) {
            return null;
        }
        return Long.valueOf(this.f30996a.p(j(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            l lVar = this.f30996a;
            if (iB >= lVar.f30992e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i11 = iB + 1;
                textView.setTag(lVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                long jP = this.f30996a.p(i11);
                if (this.f30996a.f30990c == l.m().f30990c) {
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
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        k(textView, item.longValue());
        return textView;
    }

    boolean f(int i10) {
        return i10 % this.f30996a.f30991d == 0;
    }

    boolean g(int i10) {
        return (i10 + 1) % this.f30996a.f30991d == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f30996a.f30992e + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f30996a.f30991d;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i() {
        return (this.f30996a.o() + this.f30996a.f30992e) - 1;
    }

    int j(int i10) {
        return (i10 - this.f30996a.o()) + 1;
    }

    public void m(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f30998c.iterator();
        while (it.hasNext()) {
            l(materialCalendarGridView, it.next().longValue());
        }
        d<?> dVar = this.f30997b;
        if (dVar != null) {
            Iterator<Long> it2 = dVar.P().iterator();
            while (it2.hasNext()) {
                l(materialCalendarGridView, it2.next().longValue());
            }
            this.f30998c = this.f30997b.P();
        }
    }

    boolean n(int i10) {
        return i10 >= b() && i10 <= i();
    }
}
