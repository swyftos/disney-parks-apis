package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.d;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class c extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final ArrayList a;
    public final String b;
    public final String c;
    public final n d;
    public final boolean e;
    public int f;

    public static final class a extends RecyclerView.ViewHolder {
        public final CheckBox a;
        public final RadioButton b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.multi_selection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (CheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.single_selection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RadioButton) viewFindViewById2;
        }
    }

    public c(ArrayList arrayList, String str, n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "otUcPurposesOptionsModelArrayList");
        Intrinsics.checkNotNullParameter("customPrefOptionType", AnalyticsAttribute.TYPE_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str, "selectionType");
        Intrinsics.checkNotNullParameter(nVar, "ucPurposesDataHandler");
        this.a = arrayList;
        this.b = "customPrefOptionType";
        this.c = str;
        this.d = nVar;
        this.e = z;
        this.f = -1;
    }

    public static final void b(a aVar, c cVar, int i, View view) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        if (aVar.a.isChecked()) {
            n nVar = cVar.d;
            String str = ((d) cVar.a.get(i)).f;
            String str2 = ((d) cVar.a.get(i)).g;
            nVar.a(str, ((d) cVar.a.get(i)).a, true);
            ((d) cVar.a.get(i)).e = "OPT_IN";
            return;
        }
        n nVar2 = cVar.d;
        String str3 = ((d) cVar.a.get(i)).f;
        String str4 = ((d) cVar.a.get(i)).g;
        nVar2.a(str3, ((d) cVar.a.get(i)).a, false);
        ((d) cVar.a.get(i)).e = "OPT_OUT";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    public final void a(final a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.a.setEnabled(this.e);
        aVar.b.setEnabled(this.e);
        if (Intrinsics.areEqual(this.b, "customPrefOptionType")) {
            Integer numValueOf = null;
            if (Intrinsics.areEqual("CHECKBOXES", this.c)) {
                aVar.b.setVisibility(8);
                aVar.a.setVisibility(0);
                aVar.a.setText(((d) this.a.get(adapterPosition)).b);
                CheckBox checkBox = aVar.a;
                String str = ((d) this.a.get(adapterPosition)).a;
                if (str != null) {
                    String str2 = ((d) this.a.get(adapterPosition)).f;
                    if (str2 != null && ((d) this.a.get(adapterPosition)).g != null) {
                        numValueOf = Integer.valueOf(this.d.a(str, str2));
                    }
                    z = numValueOf != null && numValueOf.intValue() == 1;
                }
                checkBox.setChecked(z);
                a(aVar, adapterPosition);
            } else if (Intrinsics.areEqual("BUTTONS", this.c)) {
                aVar.b.setText(((d) this.a.get(adapterPosition)).b);
                aVar.b.setTag(Integer.valueOf(adapterPosition));
                aVar.a.setVisibility(8);
                aVar.b.setVisibility(0);
                int i = this.f;
                if (i == -1) {
                    RadioButton radioButton = aVar.b;
                    String str3 = ((d) this.a.get(adapterPosition)).a;
                    if (str3 != null) {
                        String str4 = ((d) this.a.get(adapterPosition)).f;
                        if (str4 != null && ((d) this.a.get(adapterPosition)).g != null) {
                            numValueOf = Integer.valueOf(this.d.a(str3, str4));
                        }
                        z = numValueOf != null && numValueOf.intValue() == 1;
                    }
                    radioButton.setChecked(z);
                } else {
                    aVar.b.setChecked(adapterPosition == i);
                }
            }
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c.a(aVar, this, adapterPosition, view);
                }
            });
        }
    }

    public final int getItemCount() {
        return this.a.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_uc_purposes_options_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyDataSetChanged();
        }
    }

    public final void a(final a aVar, final int i) {
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.b(aVar, this, i, view);
            }
        });
    }

    public static final void a(a aVar, c cVar, int i, View view) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        aVar.b.setChecked(true);
        cVar.getClass();
        cVar.f = i;
        n nVar = cVar.d;
        String str = ((d) cVar.a.get(i)).f;
        String str2 = ((d) cVar.a.get(i)).g;
        nVar.a(str, ((d) cVar.a.get(i)).a, true);
        int size = cVar.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != i) {
                n nVar2 = cVar.d;
                String str3 = ((d) cVar.a.get(i2)).f;
                String str4 = ((d) cVar.a.get(i2)).g;
                nVar2.a(str3, ((d) cVar.a.get(i2)).a, false);
            }
        }
        ((d) cVar.a.get(i)).e = "OPT_IN";
        cVar.notifyDataSetChanged();
    }
}
