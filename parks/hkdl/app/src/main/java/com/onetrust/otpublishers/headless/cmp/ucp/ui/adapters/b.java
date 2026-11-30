package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.c0;
import com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.h;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b extends RecyclerView.h<a> implements com.onetrust.otpublishers.headless.UI.a {
    public final Context a;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> b;
    public final String c;
    public final String d;
    public final String e;
    public final p f;
    public final boolean g;
    public final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d h;
    public final c0 i;

    public static final class a extends RecyclerView.f0 {
        public final TextView a;
        public final TextView b;
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(nh0.d.v2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(nh0.d.w2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(nh0.d.I2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }
    }

    public b(Context context, ArrayList arrayList, String str, String str2, String str3, com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d dVar, p pVar, boolean z) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(arrayList, "otUCPurposesCustomPreferencesModelArrayList");
        Intrinsics.checkNotNullParameter(str, "itemLabel");
        Intrinsics.checkNotNullParameter(str2, "itemDescription");
        Intrinsics.checkNotNullParameter(str3, "descTextColor");
        Intrinsics.checkNotNullParameter(pVar, "otucPurposesDataUtils");
        this.a = context;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = pVar;
        this.g = z;
        this.h = dVar;
        try {
            new com.onetrust.otpublishers.headless.cmp.e(m.a(context, null), context);
            this.i = com.onetrust.otpublishers.headless.cmp.e.c(context);
        } catch (Exception e) {
            OTLogger.g("OneTrust", "error in parsing ucp data " + e.getMessage());
        }
    }

    public static final void J(h hVar, b bVar, a aVar, View view) {
        Intrinsics.checkNotNullParameter(hVar, "$otUcPurposesOptionsFragment");
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        if (hVar.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", bVar.b);
        bundle.putString("ITEM_LABEL", bVar.c);
        bundle.putString("ITEM_DESC", bVar.d);
        bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", bVar.e);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", bVar.g);
        hVar.setArguments(bundle);
        hVar.o = bVar.f;
        r rVar = bVar.a;
        Intrinsics.checkNotNull(rVar, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        r rVar2 = rVar;
        Objects.requireNonNull(rVar2);
        hVar.show(rVar2.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    public final void I(final a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "holder");
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar = this.b.get(aVar.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
        aVar.b.setText(bVar.b);
        TextView textView = aVar.a;
        c0 c0Var = this.i;
        textView.setText(c0Var != null ? c0Var.b : null);
        aVar.b.setTextColor(-12303292);
        aVar.a.setTextColor(-12303292);
        int i = h.r;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG, "fragmentTag");
        final h hVar = new h();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        hVar.setArguments(bundle);
        aVar.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.J(hVar, this, aVar, view);
            }
        });
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.d dVar = this.h;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    public final int getItemCount() {
        return this.b.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
        I((a) f0Var);
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nh0.e.R, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }
}
