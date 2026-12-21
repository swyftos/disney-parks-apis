package com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.f;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.x;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a extends RecyclerView.Adapter<C0066a> implements com.onetrust.otpublishers.headless.UI.a {
    public final Context a;
    public final ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.b> b;
    public final String c;
    public final String d;
    public final String e;
    public final n f;
    public final boolean g;
    public final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a h;
    public final x i;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a$a, reason: collision with other inner class name */
    public static final class C0066a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0066a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.item_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.main_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }
    }

    public a(Context context, ArrayList arrayList, String str, String str2, String str3, com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar, n nVar, boolean z) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(arrayList, "otUCPurposesCustomPreferencesModelArrayList");
        Intrinsics.checkNotNullParameter(str, "itemLabel");
        Intrinsics.checkNotNullParameter(str2, "itemDescription");
        Intrinsics.checkNotNullParameter(str3, "descTextColor");
        Intrinsics.checkNotNullParameter(nVar, "otucPurposesDataUtils");
        this.a = context;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = nVar;
        this.g = z;
        this.h = aVar;
        try {
            new f(l.a(context, (OTConfiguration) null), context);
            this.i = f.a(context);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error in parsing ucp data " + e.getMessage());
        }
    }

    public final void a(final C0066a c0066a) {
        Intrinsics.checkNotNullParameter(c0066a, "holder");
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar = this.b.get(c0066a.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
        c0066a.b.setText(bVar.b);
        TextView textView = c0066a.a;
        x xVar = this.i;
        textView.setText(xVar != null ? xVar.b : null);
        c0066a.b.setTextColor(-12303292);
        c0066a.a.setTextColor(-12303292);
        int i = com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b.$r8$clinit;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG, "fragmentTag");
        final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b bVar2 = new com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        bVar2.setArguments(bundle);
        c0066a.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.a(bVar2, this, c0066a, view);
            }
        });
    }

    public final int getItemCount() {
        return this.b.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((C0066a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_uc_purposes_item_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0066a(viewInflate);
    }

    public static final void a(com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b bVar, a aVar, C0066a c0066a, View view) {
        Intrinsics.checkNotNullParameter(bVar, "$otUcPurposesOptionsFragment");
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(c0066a, "$holder");
        if (bVar.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", aVar.b);
        bundle.putString("ITEM_LABEL", aVar.c);
        bundle.putString("ITEM_DESC", aVar.d);
        bundle.putInt("ITEM_POSITION", c0066a.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", aVar.e);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", aVar.g);
        bVar.setArguments(bundle);
        bVar.o = aVar.f;
        FragmentActivity fragmentActivity = aVar.a;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Objects.requireNonNull(fragmentActivity2);
        bVar.show(fragmentActivity2.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar = this.h;
        if (aVar != null) {
            aVar.a(i);
        }
    }
}
