package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: YearGridAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class t extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h<?> f31015a;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f31016a;

        a(int i10) {
            this.f31016a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t.this.f31015a.O(t.this.f31015a.F().e(l.b(this.f31016a, t.this.f31015a.H().f30989b)));
            t.this.f31015a.Q(h.k.DAY);
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TextView f31018a;

        b(TextView textView) {
            super(textView);
            this.f31018a = textView;
        }
    }

    t(h<?> hVar) {
        this.f31015a = hVar;
    }

    private View.OnClickListener k(int i10) {
        return new a(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.f31015a.F().p();
    }

    int l(int i10) {
        return i10 - this.f31015a.F().o().f30990c;
    }

    int m(int i10) {
        return this.f31015a.F().o().f30990c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        int iM = m(i10);
        String string = bVar.f31018a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        bVar.f31018a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM)));
        bVar.f31018a.setContentDescription(String.format(string, Integer.valueOf(iM)));
        c cVarG = this.f31015a.G();
        Calendar calendarG = s.g();
        com.google.android.material.datepicker.b bVar2 = calendarG.get(1) == iM ? cVarG.f30908f : cVarG.f30906d;
        Iterator<Long> it = this.f31015a.I().P().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iM) {
                bVar2 = cVarG.f30907e;
            }
        }
        bVar2.d(bVar.f31018a);
        bVar.f31018a.setOnClickListener(k(iM));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
