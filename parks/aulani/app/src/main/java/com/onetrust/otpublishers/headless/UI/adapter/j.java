package com.onetrust.otpublishers.headless.UI.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.digital_key_core.utils.ConstantsKt;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class j extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final com.onetrust.otpublishers.headless.UI.fragment.s a;
    public String b;
    public String c;
    public final Context d;
    public final String e;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> f;
    public final O g;
    public final u h;

    public static class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final SwitchCompat c;
        public final RecyclerView d;
        public final RecyclerView e;
        public final View f;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.purpose_name);
            this.a = (TextView) view.findViewById(R.id.purpose_description);
            this.e = view.findViewById(R.id.consent_preferences_list_child);
            this.d = view.findViewById(R.id.consent_preferences_list_topic);
            this.c = view.findViewById(R.id.purpose_toggle);
            this.f = view.findViewById(R.id.purpose_divider);
        }
    }

    public j(Context context, x xVar, u uVar, String str, com.onetrust.otpublishers.headless.UI.fragment.s sVar, O o) {
        this.d = context;
        this.h = uVar;
        this.f = xVar.h;
        this.e = str;
        this.a = sVar;
        this.g = o;
    }

    public final void a(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        final com.onetrust.otpublishers.headless.UI.DataModels.c cVar = this.f.get(adapterPosition);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.e.getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount(cVar.j.size());
        aVar.e.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.d.getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount(cVar.i.size());
        aVar.d.setLayoutManager(linearLayoutManager2);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.b)) {
            this.b = cVar.b;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.d(cVar.c)) {
            this.c = cVar.c;
        }
        OTLogger.a("OTConsentPreferencesAdapter", 3, "error in setting subgroup consent parent " + cVar.i.size());
        aVar.e.setRecycledViewPool((RecyclerView.RecycledViewPool) null);
        aVar.d.setRecycledViewPool((RecyclerView.RecycledViewPool) null);
        boolean z = this.g.d(cVar.a) == 1;
        aVar.c.setChecked(z);
        String str = this.h.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            aVar.f.setBackgroundColor(Color.parseColor(str));
        }
        if (z) {
            b(aVar.c);
        } else {
            a(aVar.c);
        }
        TextView textView = aVar.b;
        C c = this.h.I;
        String str2 = this.b;
        String str3 = c.c;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            str3 = this.e;
        }
        textView.setTextColor(Color.parseColor(str3));
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.d, textView, str2);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c.a.b)) {
            textView.setTextSize(Float.parseFloat(c.a.b));
        }
        TextView textView2 = aVar.a;
        C c2 = this.h.I;
        String str4 = this.c;
        String str5 = c2.c;
        if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
            str5 = this.e;
        }
        textView2.setTextColor(Color.parseColor(str5));
        com.onetrust.otpublishers.headless.UI.Helper.n.b(this.d, textView2, str4);
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c2.a.b)) {
            textView2.setTextSize(Float.parseFloat(c2.a.b));
        }
        TextView textView3 = aVar.a;
        C c3 = this.h.A;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(c3.a.b)) {
            textView3.setTextSize(Float.parseFloat(c3.a.b));
        }
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.j$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(cVar, aVar, adapterPosition, view);
            }
        });
        a(aVar, cVar, aVar.c.isChecked());
    }

    public final int getItemCount() {
        return this.f.size();
    }

    public final long getItemId(int i) {
        return i;
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_uc_purposes_list, viewGroup, false));
    }

    public final void b(SwitchCompat switchCompat) {
        switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(this.d, R.color.light_greyOT));
        if (com.onetrust.otpublishers.headless.Internal.d.d(this.h.c)) {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(this.d, R.color.colorPrimaryOT));
        } else {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.h.c));
        }
    }

    public final void a(com.onetrust.otpublishers.headless.UI.DataModels.c cVar, a aVar, int i, View view) {
        this.g.a(cVar.a, aVar.c.isChecked());
        if (aVar.c.isChecked()) {
            b(aVar.c);
            this.f.get(i).k = ConstantsKt.DEVICE_STATUS_ACTIVE;
            a(aVar, cVar, true);
            return;
        }
        a(aVar.c);
        this.f.get(i).k = "OPT_OUT";
        a(aVar, cVar, false);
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

    public final void a(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.c cVar, boolean z) {
        m mVar = new m(this.d, cVar.i, this.b, this.c, this.h, this.e, this.a, this.g, z);
        k kVar = new k(this.d, cVar.j, this.b, this.c, this.h, this.e, this.a, this.g, z);
        aVar.d.setAdapter(mVar);
        aVar.e.setAdapter(kVar);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.UI.fragment.s sVar = this.a;
        if (sVar != null) {
            sVar.a(i);
        }
    }

    public final void a(SwitchCompat switchCompat) {
        switchCompat.getTrackDrawable().setTint(ContextCompat.getColor(this.d, R.color.light_greyOT));
        if (!com.onetrust.otpublishers.headless.Internal.d.d(this.h.d)) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(this.h.d));
        } else {
            switchCompat.getThumbDrawable().setTint(ContextCompat.getColor(this.d, R.color.contentTextColorOT));
        }
    }
}
