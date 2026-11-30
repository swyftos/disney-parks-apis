package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.digital_key_core.utils.NewRelicUtils;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class l extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final String a;
    public final String b;
    public final int c = -1;
    public RadioButton d;
    public final ArrayList e;
    public final O f;
    public final boolean g;
    public final String h;
    public final u i;

    public static class a extends RecyclerView.ViewHolder {
        public final CheckBox a;
        public final RadioButton b;

        public a(View view) {
            super(view);
            this.a = (CheckBox) view.findViewById(R.id.multi_selection);
            this.b = (RadioButton) view.findViewById(R.id.single_selection);
        }
    }

    public l(ArrayList arrayList, String str, String str2, O o, boolean z, String str3, u uVar) {
        this.e = arrayList;
        this.b = str;
        this.a = str2;
        this.f = o;
        this.g = z;
        this.i = uVar;
        this.h = str3;
    }

    public final void a(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.a.setEnabled(this.g);
        C c = this.i.A;
        String str = this.h;
        CheckBox checkBox = aVar.a;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str)) {
            checkBox.setTextColor(Color.parseColor(str));
        }
        String str2 = c.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str2)) {
            checkBox.setTextSize(Float.parseFloat(str2));
        }
        String str3 = this.h;
        RadioButton radioButton = aVar.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str3)) {
            radioButton.setTextColor(Color.parseColor(str3));
        }
        String str4 = c.a.b;
        if (!com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
            radioButton.setTextSize(Float.parseFloat(str4));
        }
        if (this.g) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(aVar.a, Color.parseColor(this.h), Color.parseColor(this.h));
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a(aVar.b, Color.parseColor(this.h), Color.parseColor(this.h));
        if (!this.b.equals("customPrefOptionType")) {
            if (this.b.equals("topicOptionType") && this.a.equals(NewRelicUtils.NULL_STRING)) {
                aVar.b.setVisibility(8);
                aVar.a.setVisibility(0);
                aVar.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).c);
                aVar.a.setChecked(this.f.a(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).a, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).j) == 1);
                aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.a(aVar, adapterPosition, view);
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
            aVar.a.setChecked(this.f.a(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).a, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).j, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(adapterPosition)).k) == 1);
            a(aVar, adapterPosition);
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
        aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(aVar, view);
            }
        });
    }

    public final void b(a aVar, int i, View view) {
        if (aVar.a.isChecked()) {
            this.f.a(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).k, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).i, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a, true);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_IN";
        } else {
            this.f.a(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).k, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).i, ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a, false);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_OUT";
        }
    }

    public final int getItemCount() {
        return this.e.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_uc_purposes_options_item, viewGroup, false));
    }

    public final /* synthetic */ void a(a aVar, View view) {
        RadioButton radioButton = this.d;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.b.setChecked(true);
        this.d = aVar.b;
    }

    public final void a(a aVar, int i, View view) {
        if (aVar.a.isChecked()) {
            this.f.d(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).l, (String) Objects.requireNonNull(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a), true);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_IN";
        } else {
            this.f.d(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).l, (String) Objects.requireNonNull(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).a), false);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.e.get(i)).h = "OPT_OUT";
        }
    }

    public final void a(final a aVar, final int i) {
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(aVar, i, view);
            }
        });
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyDataSetChanged();
        }
    }
}
