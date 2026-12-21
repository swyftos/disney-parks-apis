package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import p159m0.Q;

/* JADX INFO: compiled from: MonthsPagerAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class n extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.datepicker.a f31001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d<?> f31002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.l f31003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f31004d;

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f31005a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f31005a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f31005a.getAdapter().n(i10)) {
                n.this.f31003c.a(this.f31005a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: MonthsPagerAdapter.java */
    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f31007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final MaterialCalendarGridView f31008b;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R$id.month_title);
            this.f31007a = textView;
            Q.l0(textView, true);
            this.f31008b = (MaterialCalendarGridView) linearLayout.findViewById(R$id.month_grid);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    n(Context context, d<?> dVar, com.google.android.material.datepicker.a aVar, h.l lVar) {
        l lVarO = aVar.o();
        l lVarH = aVar.h();
        l lVarM = aVar.m();
        if (lVarO.compareTo(lVarM) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (lVarM.compareTo(lVarH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f31004d = (m.f30995f * h.J(context)) + (i.h0(context) ? h.J(context) : 0);
        this.f31001a = aVar;
        this.f31002b = dVar;
        this.f31003c = lVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.f31001a.l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i10) {
        return this.f31001a.o().X(i10).G();
    }

    l k(int i10) {
        return this.f31001a.o().X(i10);
    }

    CharSequence l(int i10) {
        return k(i10).F();
    }

    int m(l lVar) {
        return this.f31001a.o().Y(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        l lVarX = this.f31001a.o().X(i10);
        bVar.f31007a.setText(lVarX.F());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f31008b.findViewById(R$id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !lVarX.equals(materialCalendarGridView.getAdapter().f30996a)) {
            m mVar = new m(lVarX, this.f31002b, this.f31001a);
            materialCalendarGridView.setNumColumns(lVarX.f30991d);
            materialCalendarGridView.setAdapter((ListAdapter) mVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!i.h0(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.q(-1, this.f31004d));
        return new b(linearLayout, true);
    }
}
