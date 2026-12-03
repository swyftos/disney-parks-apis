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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class t extends RecyclerView.h<b> {
    private final h<?> a;

    /* JADX INFO: compiled from: YearGridAdapter.java */
    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t.this.a.Q(t.this.a.G().e(l.b(this.a, t.this.a.J().b)));
            t.this.a.R(h.k.DAY);
        }
    }

    /* JADX INFO: compiled from: YearGridAdapter.java */
    public static class b extends RecyclerView.F {
        final TextView a;

        b(TextView textView) {
            super(textView);
            this.a = textView;
        }
    }

    t(h<?> hVar) {
        this.a = hVar;
    }

    private View.OnClickListener k(int i) {
        return new a(i);
    }

    public int getItemCount() {
        return this.a.G().p();
    }

    int l(int i) {
        return i - this.a.G().o().c;
    }

    int m(int i) {
        return this.a.G().o().c + i;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        int iM = m(i);
        String string = bVar.a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        bVar.a.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM)));
        bVar.a.setContentDescription(String.format(string, Integer.valueOf(iM)));
        c cVarH = this.a.H();
        Calendar calendarG = s.g();
        com.google.android.material.datepicker.b bVar2 = calendarG.get(1) == iM ? cVarH.f : cVarH.d;
        Iterator<Long> it = this.a.K().O().iterator();
        while (it.hasNext()) {
            calendarG.setTimeInMillis(it.next().longValue());
            if (calendarG.get(1) == iM) {
                bVar2 = cVarH.e;
            }
        }
        bVar2.d(bVar.a);
        bVar.a.setOnClickListener(k(iM));
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
