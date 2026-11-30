package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.c0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {

    @NotNull
    public final Context a;

    @NotNull
    public final String b;

    @NotNull
    public final p c;

    @Nullable
    public final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d d;

    @Nullable
    public String e;

    @Nullable
    public String f;

    @Nullable
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> g;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final TextView b;

        @NotNull
        public final SwitchCompat c;

        @NotNull
        public final RecyclerView d;

        @NotNull
        public final RecyclerView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.purpose_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.purpose_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            SwitchCompat switchCompatFindViewById = view.findViewById(mi0.d.purpose_toggle);
            Intrinsics.checkNotNullExpressionValue(switchCompatFindViewById, "findViewById(...)");
            this.c = switchCompatFindViewById;
            RecyclerView recyclerViewFindViewById = view.findViewById(mi0.d.consent_preferences_list_topic);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.d = recyclerViewFindViewById;
            RecyclerView recyclerViewFindViewById2 = view.findViewById(mi0.d.consent_preferences_list_child);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById2, "findViewById(...)");
            this.e = recyclerViewFindViewById2;
            Intrinsics.checkNotNullExpressionValue(view.findViewById(mi0.d.purpose_divider), "findViewById(...)");
        }

        @NotNull
        public final RecyclerView c() {
            return this.e;
        }

        @NotNull
        public final SwitchCompat d() {
            return this.c;
        }

        @NotNull
        public final TextView e() {
            return this.a;
        }

        @NotNull
        public final TextView f() {
            return this.b;
        }

        @NotNull
        public final RecyclerView g() {
            return this.d;
        }
    }

    public d(@NotNull Context context, @Nullable c0 c0Var, @NotNull com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d dVar, @NotNull p pVar) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter("#00ff00", "titleTextColor");
        Intrinsics.checkNotNullParameter(dVar, "interactionListener");
        Intrinsics.checkNotNullParameter(pVar, "otucPurposesDataUtils");
        this.a = context;
        this.b = "#00ff00";
        this.c = pVar;
        this.d = dVar;
        this.g = c0Var != null ? c0Var.h : null;
    }

    public static final void b0(com.onetrust.otpublishers.headless.UI.DataModels.c cVar, a aVar, d dVar, int i, View view) {
        com.onetrust.otpublishers.headless.UI.DataModels.c cVar2;
        com.onetrust.otpublishers.headless.UI.DataModels.c cVar3;
        String str;
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        if (cVar != null && (str = cVar.a) != null) {
            dVar.c.j(str, aVar.c.isChecked());
        }
        if (aVar.c.isChecked()) {
            ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList = dVar.g;
            if (arrayList != null && (cVar3 = arrayList.get(i)) != null) {
                cVar3.k = "ACTIVE";
            }
            if (cVar != null) {
                dVar.d0(aVar, cVar, true);
                return;
            }
            return;
        }
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList2 = dVar.g;
        if (arrayList2 != null && (cVar2 = arrayList2.get(i)) != null) {
            cVar2.k = "OPT_OUT";
        }
        if (cVar != null) {
            dVar.d0(aVar, cVar, false);
            ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> arrayList3 = cVar.i;
            if (arrayList3 != null) {
                int size = arrayList3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList4 = arrayList3.get(i2).b;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            arrayList4.get(i3).h = "OPT_OUT";
                        }
                    }
                }
            }
            ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayList5 = cVar.j;
            if (arrayList5 != null) {
                int size3 = arrayList5.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList6 = arrayList5.get(i4).f;
                    if (arrayList6 != null) {
                        int size4 = arrayList6.size();
                        for (int i5 = 0; i5 < size4; i5++) {
                            arrayList6.get(i5).h = "OPT_OUT";
                        }
                    }
                }
            }
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d dVar = this.d;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    public final void c0(@NotNull final a aVar) {
        String strD;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> arrayListJ;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.e> arrayListJ2;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayListH;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList = this.g;
        Integer numValueOf = null;
        final com.onetrust.otpublishers.headless.UI.DataModels.c cVar = arrayList != null ? arrayList.get(adapterPosition) : null;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.c().getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount((cVar == null || (arrayListH = cVar.h()) == null) ? 0 : arrayListH.size());
        aVar.c().setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.g().getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount((cVar == null || (arrayListJ2 = cVar.j()) == null) ? 0 : arrayListJ2.size());
        aVar.g().setLayoutManager(linearLayoutManager2);
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar != null ? cVar.f() : null)) {
            this.e = cVar != null ? cVar.f() : null;
        }
        if (!com.onetrust.otpublishers.headless.Internal.d.v(cVar != null ? cVar.a() : null)) {
            this.f = cVar != null ? cVar.a() : null;
        }
        if (cVar != null && (arrayListJ = cVar.j()) != null) {
            numValueOf = Integer.valueOf(arrayListJ.size());
        }
        OTLogger.c("OTConsentPreferencesAdapter", "error in setting subgroup consent parent " + numValueOf);
        aVar.d().setChecked((cVar == null || (strD = cVar.d()) == null || this.c.v(strD) != 1) ? false : true);
        m.z(this.a, aVar.f(), this.e);
        m.z(this.a, aVar.e(), this.f);
        aVar.f().setTextColor(-12303292);
        aVar.f().setTextColor(-12303292);
        aVar.d().setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.b0(cVar, aVar, this, adapterPosition, view);
            }
        });
        if (cVar != null) {
            d0(aVar, cVar, aVar.d().isChecked());
        }
    }

    public final void d0(a aVar, com.onetrust.otpublishers.headless.UI.DataModels.c cVar, boolean z) {
        b bVar;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> arrayList = cVar.j;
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
            bVar = new b(context, arrayList, str, str2, this.b, this.d, this.c, z);
        } else {
            bVar = null;
        }
        aVar.e.setAdapter(bVar);
    }

    public final int getItemCount() {
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList = this.g;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final long getItemId(int i) {
        return i;
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_uc_purposes_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
