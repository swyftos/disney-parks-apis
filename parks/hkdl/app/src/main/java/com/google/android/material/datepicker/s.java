package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class s extends RecyclerView.h<b> {
    private final e<?> a;

    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.this.a.L2(s.this.a.C2().g(Month.c(this.a, s.this.a.E2().b)));
            s.this.a.M2(e.l.DAY);
            s.this.a.K2();
        }
    }

    public static class b extends RecyclerView.f0 {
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
        return i - this.a.C2().m().c;
    }

    int L(int i) {
        return this.a.C2().m().c + i;
    }

    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        int iL = L(i);
        bVar.a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iL)));
        TextView textView = bVar.a;
        textView.setContentDescription(c.e(textView.getContext(), iL));
        com.google.android.material.datepicker.b bVarD2 = this.a.D2();
        Calendar calendarG = r.g();
        com.google.android.material.datepicker.a aVar = calendarG.get(1) == iL ? bVarD2.f : bVarD2.d;
        Iterator<Long> it = this.a.F2().o0().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iL) {
                aVar = bVarD2.e;
            }
        }
        aVar.d(bVar.a);
        bVar.a.setSelected(aVar == bVarD2.e);
        bVar.a.setOnClickListener(J(iL));
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(z90.i.u, viewGroup, false));
    }

    public int getItemCount() {
        return this.a.C2().n();
    }
}
