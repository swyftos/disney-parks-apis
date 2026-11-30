package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.fragment.e2;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class x extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final e2 a;
    public String b;
    public String c;
    public final Context d;
    public final String e;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> f;
    public final com.onetrust.otpublishers.headless.Internal.Helper.p g;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z h;

    public static class a extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final SwitchCompat c;
        public final RecyclerView d;
        public final RecyclerView e;
        public final View f;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(nh0.d.G4);
            this.a = (TextView) view.findViewById(nh0.d.E4);
            this.e = view.findViewById(nh0.d.T0);
            this.d = view.findViewById(nh0.d.U0);
            this.c = view.findViewById(nh0.d.J4);
            this.f = view.findViewById(nh0.d.F4);
        }
    }

    public x(Context context, com.onetrust.otpublishers.headless.UI.UIProperty.c0 c0Var, com.onetrust.otpublishers.headless.UI.UIProperty.z zVar, String str, e2 e2Var, com.onetrust.otpublishers.headless.Internal.Helper.p pVar) {
        this.d = context;
        this.h = zVar;
        this.f = c0Var.h;
        this.e = str;
        this.a = e2Var;
        this.g = pVar;
    }

    public final void I(SwitchCompat switchCompat) {
        switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.d, nh0.a.e));
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.h.d)) {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(this.d, nh0.a.c));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.h.d));
        }
    }

    public final void J(com.onetrust.otpublishers.headless.UI.DataModels.c cVar, a aVar, int i, View view) {
        this.g.j(cVar.a, aVar.c.isChecked());
        if (aVar.c.isChecked()) {
            M(aVar.c);
            this.f.get(i).k = "ACTIVE";
            L(aVar, cVar, true);
            return;
        }
        I(aVar.c);
        this.f.get(i).k = "OPT_OUT";
        L(aVar, cVar, false);
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> arrayList = cVar.i;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList2 = arrayList.get(i2).b;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                arrayList2.get(i3).h = "OPT_OUT";
            }
        }
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayList3 = cVar.j;
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList4 = arrayList3.get(i4).f;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                arrayList4.get(i5).h = "OPT_OUT";
            }
        }
    }

    public final void K(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        final com.onetrust.otpublishers.headless.UI.DataModels.c cVar = this.f.get(adapterPosition);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.e.getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount(cVar.j.size());
        aVar.e.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.d.getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount(cVar.i.size());
        aVar.d.setLayoutManager(linearLayoutManager2);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.b)) {
            this.b = cVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar.c)) {
            this.c = cVar.c;
        }
        OTLogger.a("OTConsentPreferencesAdapter", 3, "error in setting subgroup consent parent " + cVar.i.size());
        aVar.e.setRecycledViewPool((RecyclerView.w) null);
        aVar.d.setRecycledViewPool((RecyclerView.w) null);
        boolean z = this.g.v(cVar.a) == 1;
        aVar.c.setChecked(z);
        String str = this.h.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            aVar.f.setBackgroundColor(Color.parseColor(str));
        }
        if (z) {
            M(aVar.c);
        } else {
            I(aVar.c);
        }
        TextView textView = aVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = this.h.I;
        String str2 = this.b;
        String str3 = cVar2.c;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            str3 = this.e;
        }
        textView.setTextColor(Color.parseColor(str3));
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.d, textView, str2);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar2.a.b)) {
            textView.setTextSize(Float.parseFloat(cVar2.a.b));
        }
        TextView textView2 = aVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar3 = this.h.I;
        String str4 = this.c;
        String str5 = cVar3.c;
        if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
            str5 = this.e;
        }
        textView2.setTextColor(Color.parseColor(str5));
        com.onetrust.otpublishers.headless.UI.Helper.m.z(this.d, textView2, str4);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar3.a.b)) {
            textView2.setTextSize(Float.parseFloat(cVar3.a.b));
        }
        TextView textView3 = aVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar4 = this.h.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar4.a.b)) {
            textView3.setTextSize(Float.parseFloat(cVar4.a.b));
        }
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.J(cVar, aVar, adapterPosition, view);
            }
        });
        L(aVar, cVar, aVar.c.isChecked());
    }

    public final void L(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.c cVar, boolean z) {
        f0 f0Var = new f0(this.d, cVar.i, this.b, this.c, this.h, this.e, this.a, this.g, z);
        z zVar = new z(this.d, cVar.j, this.b, this.c, this.h, this.e, this.a, this.g, z);
        aVar.d.setAdapter(f0Var);
        aVar.e.setAdapter(zVar);
    }

    public final void M(SwitchCompat switchCompat) {
        switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.d, nh0.a.e));
        if (com.onetrust.otpublishers.headless.Internal.d.v(this.h.c)) {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(this.d, nh0.a.b));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.h.c));
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        e2 e2Var = this.a;
        if (e2Var != null) {
            e2Var.a(i);
        }
    }

    public final int getItemCount() {
        return this.f.size();
    }

    public final long getItemId(int i) {
        return i;
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        K((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.S, viewGroup, false));
    }
}
