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
import com.onetrust.otpublishers.headless.Internal.Helper.O;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.Helper.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.x;
import com.onetrust.otpublishers.headless.cmp.e;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class a extends RecyclerView.Adapter<C0032a> implements com.onetrust.otpublishers.headless.UI.a {
    public final Context a;
    public final ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.b> b;
    public final String c;
    public final String d;
    public final String e;
    public final O f;
    public final boolean g;
    public final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a h;
    public final x i;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a$a, reason: collision with other inner class name */
    public static final class C0032a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final TextView b;
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0032a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.item_status);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.main_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }
    }

    public a(Context context, ArrayList arrayList, String str, String str2, String str3, com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar, O o, boolean z) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        Intrinsics.checkNotNullParameter(arrayList, "otUCPurposesCustomPreferencesModelArrayList");
        Intrinsics.checkNotNullParameter(str, "itemLabel");
        Intrinsics.checkNotNullParameter(str2, "itemDescription");
        Intrinsics.checkNotNullParameter(str3, "descTextColor");
        Intrinsics.checkNotNullParameter(o, "otucPurposesDataUtils");
        this.a = context;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = o;
        this.g = z;
        this.h = aVar;
        try {
            new e(n.a(context, (OTConfiguration) null), context);
            this.i = e.a(context);
        } catch (Exception e) {
            OTLogger.c("OneTrust", "error in parsing ucp data " + e.getMessage());
        }
    }

    public final void a(final C0032a c0032a) {
        Intrinsics.checkNotNullParameter(c0032a, "holder");
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar = this.b.get(c0032a.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(bVar, "get(...)");
        c0032a.b.setText(bVar.b);
        TextView textView = c0032a.a;
        x xVar = this.i;
        textView.setText(xVar != null ? xVar.b : null);
        c0032a.b.setTextColor(-12303292);
        c0032a.a.setTextColor(-12303292);
        int i = com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b.r;
        Intrinsics.checkNotNullParameter(OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG, "fragmentTag");
        final com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b bVar2 = new com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        bVar2.setArguments(bundle);
        c0032a.c.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.a(bVar2, this, c0032a, view);
            }
        });
    }

    public final int getItemCount() {
        return this.b.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((C0032a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_uc_purposes_item_list, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new C0032a(viewInflate);
    }

    public static final void a(com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b bVar, a aVar, C0032a c0032a, View view) {
        Intrinsics.checkNotNullParameter(bVar, "$otUcPurposesOptionsFragment");
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(c0032a, "$holder");
        if (bVar.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", aVar.b);
        bundle.putString("ITEM_LABEL", aVar.c);
        bundle.putString("ITEM_DESC", aVar.d);
        bundle.putInt("ITEM_POSITION", c0032a.getAdapterPosition());
        bundle.putString("DESC_TEXT_COLOR", aVar.e);
        bundle.putBoolean("PURPOSE_TOGGLE_STATE", aVar.g);
        bVar.setArguments(bundle);
        bVar.o = aVar.f;
        FragmentActivity fragmentActivity = aVar.a;
        Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        bVar.show(((FragmentActivity) Objects.requireNonNull(fragmentActivity)).getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a aVar = this.h;
        if (aVar != null) {
            aVar.a(i);
        }
    }
}
