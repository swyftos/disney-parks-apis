package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.DataModels.d;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class c extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final ArrayList a;
    public final String b;
    public final String c;
    public final O d;
    public final boolean e;
    public int f;

    public static final class a extends RecyclerView.ViewHolder {
        public final CheckBox a;
        public final RadioButton b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.multi_selection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (CheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.single_selection);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RadioButton) viewFindViewById2;
        }
    }

    public c(ArrayList arrayList, String str, O o, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "otUcPurposesOptionsModelArrayList");
        Intrinsics.checkNotNullParameter("customPrefOptionType", "type");
        Intrinsics.checkNotNullParameter(str, "selectionType");
        Intrinsics.checkNotNullParameter(o, "ucPurposesDataHandler");
        this.a = arrayList;
        this.b = "customPrefOptionType";
        this.c = str;
        this.d = o;
        this.e = z;
        this.f = -1;
    }

    public static final void b(a aVar, c cVar, int i, View view) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(cVar, "this$0");
        if (aVar.a.isChecked()) {
            O o = cVar.d;
            String str = ((d) cVar.a.get(i)).j;
            String str2 = ((d) cVar.a.get(i)).k;
            o.a(str, ((d) cVar.a.get(i)).a, true);
            ((d) cVar.a.get(i)).h = "OPT_IN";
            return;
        }
        O o2 = cVar.d;
        String str3 = ((d) cVar.a.get(i)).j;
        String str4 = ((d) cVar.a.get(i)).k;
        o2.a(str3, ((d) cVar.a.get(i)).a, false);
        ((d) cVar.a.get(i)).h = "OPT_OUT";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    public final void a(final a aVar) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        aVar.a.setEnabled(this.e);
        aVar.b.setEnabled(this.e);
        if (Intrinsics.areEqual(this.b, "customPrefOptionType")) {
            Integer numValueOf = null;
            if (Intrinsics.areEqual("CHECKBOXES", this.c)) {
                aVar.b.setVisibility(8);
                aVar.a.setVisibility(0);
                aVar.a.setText(((d) this.a.get(adapterPosition)).e);
                CheckBox checkBox = aVar.a;
                String str3 = ((d) this.a.get(adapterPosition)).a;
                if (str3 != null) {
                    String str4 = ((d) this.a.get(adapterPosition)).j;
                    if (str4 != null && (str2 = ((d) this.a.get(adapterPosition)).k) != null) {
                        numValueOf = Integer.valueOf(this.d.a(str3, str4, str2));
                    }
                    z = numValueOf != null && numValueOf.intValue() == 1;
                }
                checkBox.setChecked(z);
                a(aVar, adapterPosition);
            } else if (Intrinsics.areEqual("BUTTONS", this.c)) {
                aVar.b.setText(((d) this.a.get(adapterPosition)).e);
                aVar.b.setTag(Integer.valueOf(adapterPosition));
                aVar.a.setVisibility(8);
                aVar.b.setVisibility(0);
                int i = this.f;
                if (i == -1) {
                    RadioButton radioButton = aVar.b;
                    String str5 = ((d) this.a.get(adapterPosition)).a;
                    if (str5 != null) {
                        String str6 = ((d) this.a.get(adapterPosition)).j;
                        if (str6 != null && (str = ((d) this.a.get(adapterPosition)).k) != null) {
                            numValueOf = Integer.valueOf(this.d.a(str5, str6, str));
                        }
                        z = numValueOf != null && numValueOf.intValue() == 1;
                    }
                    radioButton.setChecked(z);
                } else {
                    aVar.b.setChecked(adapterPosition == i);
                }
            }
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c$$ExternalSyntheticLambda1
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
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_uc_purposes_options_item, viewGroup, false);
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
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c$$ExternalSyntheticLambda0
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
        O o = cVar.d;
        String str = ((d) cVar.a.get(i)).j;
        String str2 = ((d) cVar.a.get(i)).k;
        o.a(str, ((d) cVar.a.get(i)).a, true);
        int size = cVar.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != i) {
                O o2 = cVar.d;
                String str3 = ((d) cVar.a.get(i2)).j;
                String str4 = ((d) cVar.a.get(i2)).k;
                o2.a(str3, ((d) cVar.a.get(i2)).a, false);
            }
        }
        ((d) cVar.a.get(i)).h = "OPT_IN";
        cVar.notifyDataSetChanged();
    }
}
