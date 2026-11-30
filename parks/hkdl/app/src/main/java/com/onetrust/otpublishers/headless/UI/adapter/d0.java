package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class d0 extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final String a;
    public final String b;
    public final int c = -1;
    public RadioButton d;
    public final ArrayList e;
    public final com.onetrust.otpublishers.headless.Internal.Helper.p f;
    public final boolean g;
    public final String h;
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z i;

    public static class a extends RecyclerView.f0 {
        public final CheckBox a;
        public final RadioButton b;

        public a(View view) {
            super(view);
            this.a = (CheckBox) view.findViewById(nh0.d.L2);
            this.b = (RadioButton) view.findViewById(nh0.d.u5);
        }
    }

    public d0(ArrayList arrayList, String str, String str2, com.onetrust.otpublishers.headless.Internal.Helper.p pVar, boolean z, String str3, com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        this.e = arrayList;
        this.b = str;
        this.a = str2;
        this.f = pVar;
        this.g = z;
        this.i = zVar;
        this.h = str3;
    }

    public final void I(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.a.setEnabled(this.g);
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = this.i.A;
        String str = this.h;
        CheckBox checkBox = aVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str)) {
            checkBox.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str2)) {
            checkBox.setTextSize(Float.parseFloat(str2));
        }
        String str3 = this.h;
        RadioButton radioButton = aVar.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str3)) {
            radioButton.setTextColor(Color.parseColor(str3));
        }
        String str4 = cVar.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
            radioButton.setTextSize(Float.parseFloat(str4));
        }
        if (this.g) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.a, Color.parseColor(this.h), Color.parseColor(this.h));
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.c(aVar.b, Color.parseColor(this.h), Color.parseColor(this.h));
        if (!this.b.equals("customPrefOptionType")) {
            if (this.b.equals("topicOptionType") && this.a.equals(SafeJsonPrimitive.NULL_STRING)) {
                aVar.b.setVisibility(8);
                aVar.a.setVisibility(0);
                aVar.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).c);
                aVar.a.setChecked(this.f.a(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).a, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).j) == 1);
                aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.b0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.a.K(aVar, adapterPosition, view);
                    }
                });
                return;
            }
            return;
        }
        if ("MULTI_CHOICE".equals(this.a)) {
            aVar.b.setVisibility(8);
            aVar.a.setVisibility(0);
            aVar.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).e);
            aVar.a.setChecked(this.f.b(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).a, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).j, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).k) == 1);
            J(aVar, adapterPosition);
        } else if ("SINGLE_CHOICE".equals(this.a)) {
            aVar.b.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).e);
            aVar.b.setTag(Integer.valueOf(adapterPosition));
            aVar.b.setChecked(adapterPosition == this.c);
            aVar.a.setVisibility(8);
            aVar.b.setVisibility(0);
            if (this.d == null) {
                aVar.b.setChecked(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).h.equals("OPT_IN"));
                this.d = aVar.b;
            }
        }
        aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.L(aVar, view);
            }
        });
    }

    public final void J(final a aVar, final int i) {
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.M(aVar, i, view);
            }
        });
    }

    public final void K(a aVar, int i, View view) {
        if (aVar.a.isChecked()) {
            com.onetrust.otpublishers.headless.Internal.Helper.p pVar = this.f;
            String str = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).l;
            String str2 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a;
            Objects.requireNonNull(str2);
            pVar.w(str, str2, true);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_IN";
            return;
        }
        com.onetrust.otpublishers.headless.Internal.Helper.p pVar2 = this.f;
        String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).l;
        String str4 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a;
        Objects.requireNonNull(str4);
        pVar2.w(str3, str4, false);
        ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_OUT";
    }

    public final /* synthetic */ void L(a aVar, View view) {
        RadioButton radioButton = this.d;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.b.setChecked(true);
        this.d = aVar.b;
    }

    public final void M(a aVar, int i, View view) {
        if (aVar.a.isChecked()) {
            this.f.f(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).k, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).i, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a, true);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_IN";
        } else {
            this.f.f(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).k, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).i, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a, false);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_OUT";
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyDataSetChanged();
        }
    }

    public final int getItemCount() {
        return this.e.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        I((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.T, viewGroup, false));
    }
}
