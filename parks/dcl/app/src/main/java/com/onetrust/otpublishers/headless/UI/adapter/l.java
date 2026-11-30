package com.onetrust.otpublishers.headless.UI.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.z;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.UI.UIProperty.b0;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class l extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public String a;
    public String b;
    public int c = -1;
    public RadioButton d;
    public List<com.onetrust.otpublishers.headless.UI.DataModels.d> e;
    public z f;
    public boolean g;
    public String h;
    public com.onetrust.otpublishers.headless.UI.UIProperty.t i;

    public static class a extends RecyclerView.ViewHolder {
        public CheckBox a;
        public RadioButton b;

        public a(View view) {
            super(view);
            this.a = (CheckBox) view.findViewById(R$id.multi_selection);
            this.b = (RadioButton) view.findViewById(R$id.single_selection);
        }
    }

    public l(List<com.onetrust.otpublishers.headless.UI.DataModels.d> list, String str, String str2, z zVar, boolean z, String str3, com.onetrust.otpublishers.headless.UI.UIProperty.t tVar) {
        this.e = list;
        this.b = str;
        this.a = str2;
        this.f = zVar;
        this.g = z;
        this.i = tVar;
        this.h = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(a aVar, View view) {
        RadioButton radioButton = this.d;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.b.setChecked(true);
        this.d = aVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar, int i, View view) {
        com.onetrust.otpublishers.headless.UI.DataModels.d dVar;
        String str;
        if (aVar.a.isChecked()) {
            this.f.a(this.e.get(i).k, this.e.get(i).i, true, this.e.get(i).a);
            dVar = this.e.get(i);
            str = "OPT_IN";
        } else {
            this.f.a(this.e.get(i).k, this.e.get(i).i, false, this.e.get(i).a);
            dVar = this.e.get(i);
            str = "OPT_OUT";
        }
        dVar.h = str;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public void a(int i) {
        if (i == 4) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_uc_purposes_options_item, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar, int i, View view) {
        com.onetrust.otpublishers.headless.UI.DataModels.d dVar;
        String str;
        if (aVar.a.isChecked()) {
            z zVar = this.f;
            String str2 = this.e.get(i).l;
            String str3 = this.e.get(i).a;
            Objects.requireNonNull(str3);
            zVar.c(str2, str3, true);
            dVar = this.e.get(i);
            str = "OPT_IN";
        } else {
            z zVar2 = this.f;
            String str4 = this.e.get(i).l;
            String str5 = this.e.get(i).a;
            Objects.requireNonNull(str5);
            zVar2.c(str4, str5, false);
            dVar = this.e.get(i);
            str = "OPT_OUT";
        }
        dVar.h = str;
    }

    public void a(final a aVar) {
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.a.setEnabled(this.g);
        b0 b0Var = this.i.l;
        a(b0Var, this.h, aVar.a);
        a(b0Var, this.h, aVar.b);
        if (this.g) {
            com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(aVar.a, Color.parseColor(this.h), Color.parseColor(this.h));
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.b.a(aVar.b, Color.parseColor(this.h), Color.parseColor(this.h));
        if (!this.b.equals("customPrefOptionType")) {
            if (this.b.equals("topicOptionType") && this.a.equals("null")) {
                aVar.b.setVisibility(8);
                aVar.a.setVisibility(0);
                aVar.a.setText(this.e.get(adapterPosition).c);
                aVar.a.setChecked(this.f.a(this.e.get(adapterPosition).a, this.e.get(adapterPosition).j) == 1);
                aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda1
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
            aVar.a.setText(this.e.get(adapterPosition).e);
            aVar.a.setChecked(this.f.a(this.e.get(adapterPosition).a, this.e.get(adapterPosition).j, this.e.get(adapterPosition).k) == 1);
            a(aVar, adapterPosition);
        } else if ("SINGLE_CHOICE".equals(this.a)) {
            aVar.b.setText(this.e.get(adapterPosition).e);
            aVar.b.setTag(Integer.valueOf(adapterPosition));
            aVar.b.setChecked(adapterPosition == this.c);
            aVar.a.setVisibility(8);
            aVar.b.setVisibility(0);
            if (this.d == null) {
                aVar.b.setChecked(this.e.get(adapterPosition).h.equals("OPT_IN"));
                this.d = aVar.b;
            }
        }
        aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.a(aVar, view);
            }
        });
    }

    public final void a(final a aVar, final int i) {
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.UI.adapter.l$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.b(aVar, i, view);
            }
        });
    }

    public static void a(b0 b0Var, String str, TextView textView) {
        if (!com.onetrust.otpublishers.headless.Internal.b.c(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = b0Var.a.b;
        if (com.onetrust.otpublishers.headless.Internal.b.c(str2)) {
            return;
        }
        textView.setTextSize(Float.parseFloat(str2));
    }
}
