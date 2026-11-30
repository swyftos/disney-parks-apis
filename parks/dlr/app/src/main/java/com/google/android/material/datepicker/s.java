package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
class s extends RecyclerView.h<b> {
    private final e<?> a;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.this.a.q0(s.this.a.h0().f(Month.c(this.a, s.this.a.j0().b)));
            s.this.a.r0(e.l.DAY);
            s.this.a.p0();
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

    private View.OnClickListener J(int i) {
        return new a(i);
    }

    int K(int i) {
        return i - this.a.h0().l().c;
    }

    int L(int i) {
        return this.a.h0().l().c + i;
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        int iL = L(i);
        bVar.a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iL)));
        TextView textView = bVar.a;
        textView.setContentDescription(c.e(textView.getContext(), iL));
        com.google.android.material.datepicker.b bVarI0 = this.a.i0();
        Calendar calendarG = r.g();
        com.google.android.material.datepicker.a aVar = calendarG.get(1) == iL ? bVarI0.f : bVarI0.d;
        Iterator<Long> it = this.a.k0().r0().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iL) {
                aVar = bVarI0.e;
            }
        }
        aVar.d(bVar.a);
        bVar.a.setSelected(aVar == bVarI0.e);
        bVar.a.setOnClickListener(J(iL));
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(i90.i.u, viewGroup, false));
    }

    public int getItemCount() {
        return this.a.h0().m();
    }
}
