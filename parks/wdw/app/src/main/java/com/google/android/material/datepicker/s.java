package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes30.dex */
class s extends RecyclerView.h<b> {
    private final e<?> a;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.this.a.F0(s.this.a.w0().f(Month.c(this.a, s.this.a.y0().b)));
            s.this.a.G0(e.l.DAY);
            s.this.a.E0();
        }
    }

    public static class b extends RecyclerView.g0 {
        final TextView a;

        b(TextView textView) {
            super(textView);
            this.a = textView;
        }
    }

    s(e<?> eVar) {
        this.a = eVar;
    }

    private View.OnClickListener c0(int i) {
        return new a(i);
    }

    int d0(int i) {
        return i - this.a.w0().l().c;
    }

    int e0(int i) {
        return this.a.w0().l().c + i;
    }

    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        int iE0 = e0(i);
        bVar.a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iE0)));
        TextView textView = bVar.a;
        textView.setContentDescription(c.e(textView.getContext(), iE0));
        com.google.android.material.datepicker.b bVarX0 = this.a.x0();
        Calendar calendarG = r.g();
        com.google.android.material.datepicker.a aVar = calendarG.get(1) == iE0 ? bVarX0.f : bVarX0.d;
        Iterator<Long> it = this.a.z0().q0().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iE0) {
                aVar = bVarX0.e;
            }
        }
        aVar.d(bVar.a);
        bVar.a.setSelected(aVar == bVarX0.e);
        bVar.a.setOnClickListener(c0(iE0));
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(qa0.i.mtrl_calendar_year, viewGroup, false));
    }

    public int getItemCount() {
        return this.a.w0().m();
    }
}
