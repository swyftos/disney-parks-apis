package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.d;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.e;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.x;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class b extends RecyclerView.Adapter<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final Context a;
    public final String b;
    public final n c;
    public final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a d;
    public String e;
    public String f;
    public final ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> g;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final SwitchCompat c;
        public final RecyclerView d;
        public final RecyclerView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.purpose_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.purpose_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            SwitchCompat switchCompatFindViewById = view.findViewById(R$id.purpose_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.c = switchCompatFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.consent_preferences_list_topic);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.d = recyclerViewFindViewById;
            RecyclerView recyclerViewFindViewById2 = view.findViewById(R$id.consent_preferences_list_child);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
            this.e = recyclerViewFindViewById2;
            Intrinsics.checkNotNullExpressionValue(view.findViewById(R$id.purpose_divider), "findViewById(...)");
        }

        public final RecyclerView a() {
            return this.e;
        }

        public final SwitchCompat b() {
            return this.c;
        }

        public final TextView c() {
            return this.a;
        }

        public final TextView d() {
            return this.b;
        }

        public final RecyclerView e() {
            return this.d;
        }
    }

    public b(Context context, x xVar, com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar, n nVar) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter("#00ff00", "titleTextColor");
        Intrinsics.checkNotNullParameter(aVar, "interactionListener");
        Intrinsics.checkNotNullParameter(nVar, "otucPurposesDataUtils");
        this.a = context;
        this.b = "#00ff00";
        this.c = nVar;
        this.d = aVar;
        this.g = xVar != null ? xVar.g : null;
    }

    public static final void a(com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, a aVar, b bVar, int i, View view) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar3;
        String str;
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        if (cVar != null && (str = cVar.a) != null) {
            bVar.c.a(str, aVar.c.isChecked());
        }
        if (aVar.c.isChecked()) {
            ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList = bVar.g;
            if (arrayList != null && (cVar3 = arrayList.get(i)) != null) {
                cVar3.i = "ACTIVE";
            }
            if (cVar != null) {
                bVar.a(aVar, cVar, true);
                return;
            }
            return;
        }
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList2 = bVar.g;
        if (arrayList2 != null && (cVar2 = arrayList2.get(i)) != null) {
            cVar2.i = "OPT_OUT";
        }
        if (cVar != null) {
            bVar.a(aVar, cVar, false);
            ArrayList<e> arrayList3 = cVar.g;
            if (arrayList3 != null) {
                int size = arrayList3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ArrayList<d> arrayList4 = arrayList3.get(i2).b;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            arrayList4.get(i3).e = "OPT_OUT";
                        }
                    }
                }
            }
            ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.b> arrayList5 = cVar.h;
            if (arrayList5 != null) {
                int size3 = arrayList5.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ArrayList<d> arrayList6 = arrayList5.get(i4).f;
                    if (arrayList6 != null) {
                        int size4 = arrayList6.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            arrayList6.get(i5).e = "OPT_OUT";
                        }
                    }
                }
            }
        }
    }

    public final int getItemCount() {
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList = this.g;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final long getItemId(int i) {
        return i;
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_uc_purposes_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void a(final a aVar) {
        String strB;
        ArrayList<e> arrayListE;
        ArrayList<e> arrayListE2;
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.b> arrayListD;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList = this.g;
        Integer numValueOf = null;
        final com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar = arrayList != null ? arrayList.get(adapterPosition) : null;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.a().getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount((cVar == null || (arrayListD = cVar.d()) == null) ? 0 : arrayListD.size());
        aVar.a().setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.e().getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount((cVar == null || (arrayListE2 = cVar.e()) == null) ? 0 : arrayListE2.size());
        aVar.e().setLayoutManager(linearLayoutManager2);
        if (!com.onetrust.otpublishers.headless.Internal.d.a(cVar != null ? cVar.c() : null)) {
            this.e = cVar != null ? cVar.c() : null;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.a(cVar != null ? cVar.a() : null)) {
            this.f = cVar != null ? cVar.a() : null;
        }
        if (cVar != null && (arrayListE = cVar.e()) != null) {
            numValueOf = Integer.valueOf(arrayListE.size());
        }
        OTLogger.a("OTConsentPreferencesAdapter", "error in setting subgroup consent parent " + numValueOf);
        aVar.b().setChecked((cVar == null || (strB = cVar.b()) == null || this.c.a(strB) != 1) ? false : true);
        l.b(this.a, aVar.d(), this.e);
        l.b(this.a, aVar.c(), this.f);
        aVar.d().setTextColor(-12303292);
        aVar.d().setTextColor(-12303292);
        aVar.b().setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.b$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.a(cVar, aVar, this, adapterPosition, view);
            }
        });
        if (cVar != null) {
            a(aVar, cVar, aVar.b().isChecked());
        }
    }

    public final void a(a aVar, com.onetrust.otpublishers.headless.cmp.ui.datamodels.c cVar, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a aVar2;
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.b> arrayList = cVar.h;
        if (arrayList != null) {
            Context context = this.a;
            String str = this.e;
            if (str == null) {
                str = "";
            }
            String str2 = this.f;
            if (str2 == null) {
                str2 = "";
            }
            aVar2 = new com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a(context, arrayList, str, str2, this.b, this.d, this.c, z);
        } else {
            aVar2 = null;
        }
        aVar.e.setAdapter(aVar2);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar = this.d;
        if (aVar != null) {
            aVar.a(i);
        }
    }
}
