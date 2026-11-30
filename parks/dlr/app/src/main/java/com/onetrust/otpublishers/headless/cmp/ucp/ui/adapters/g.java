package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class g extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {

    @NotNull
    public final ArrayList a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final p d;
    public final boolean e;
    public int f;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final CheckBox a;

        @NotNull
        public final RadioButton b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(tg0.d.L2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (CheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(tg0.d.u5);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (RadioButton) viewFindViewById2;
        }
    }

    public g(@NotNull ArrayList arrayList, @NotNull String str, @NotNull p pVar, boolean z) {
        Intrinsics.checkNotNullParameter(arrayList, "otUcPurposesOptionsModelArrayList");
        Intrinsics.checkNotNullParameter("customPrefOptionType", EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str, "selectionType");
        Intrinsics.checkNotNullParameter(pVar, "ucPurposesDataHandler");
        this.a = arrayList;
        this.b = "customPrefOptionType";
        this.c = str;
        this.d = pVar;
        this.e = z;
        this.f = -1;
    }

    public static final void K(a aVar, g gVar, int i, View view) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        aVar.b.setChecked(true);
        gVar.getClass();
        gVar.f = i;
        p pVar = gVar.d;
        String str = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).j;
        String str2 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).k;
        pVar.g(str, ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).a, true);
        int size = gVar.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != i) {
                p pVar2 = gVar.d;
                String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i2)).j;
                String str4 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i2)).k;
                pVar2.g(str3, ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i2)).a, false);
            }
        }
        ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).h = "OPT_IN";
        gVar.notifyDataSetChanged();
    }

    public static final void L(a aVar, g gVar, int i, View view) {
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(gVar, "this$0");
        if (aVar.a.isChecked()) {
            p pVar = gVar.d;
            String str = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).j;
            String str2 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).k;
            pVar.g(str, ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).a, true);
            ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).h = "OPT_IN";
            return;
        }
        p pVar2 = gVar.d;
        String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).j;
        String str4 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).k;
        pVar2.g(str3, ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).a, false);
        ((com.onetrust.otpublishers.headless.UI.DataModels.d) gVar.a.get(i)).h = "OPT_OUT";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    public final void I(@NotNull final a aVar) {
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
                aVar.a.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).e);
                CheckBox checkBox = aVar.a;
                String str3 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).a;
                if (str3 != null) {
                    String str4 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).j;
                    if (str4 != null && (str2 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).k) != null) {
                        numValueOf = Integer.valueOf(this.d.b(str3, str4, str2));
                    }
                    z = numValueOf != null && numValueOf.intValue() == 1;
                }
                checkBox.setChecked(z);
                J(aVar, adapterPosition);
            } else if (Intrinsics.areEqual("BUTTONS", this.c)) {
                aVar.b.setText(((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).e);
                aVar.b.setTag(Integer.valueOf(adapterPosition));
                aVar.a.setVisibility(8);
                aVar.b.setVisibility(0);
                int i = this.f;
                if (i == -1) {
                    RadioButton radioButton = aVar.b;
                    String str5 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).a;
                    if (str5 != null) {
                        String str6 = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).j;
                        if (str6 != null && (str = ((com.onetrust.otpublishers.headless.UI.DataModels.d) this.a.get(adapterPosition)).k) != null) {
                            numValueOf = Integer.valueOf(this.d.b(str5, str6, str));
                        }
                        z = numValueOf != null && numValueOf.intValue() == 1;
                    }
                    radioButton.setChecked(z);
                } else {
                    aVar.b.setChecked(adapterPosition == i);
                }
            }
            aVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g.K(aVar, this, adapterPosition, view);
                }
            });
        }
    }

    public final void J(final a aVar, final int i) {
        aVar.a.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.L(aVar, this, i, view);
            }
        });
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 4) {
            notifyDataSetChanged();
        }
    }

    public final int getItemCount() {
        return this.a.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        I((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(tg0.e.T, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
